package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.LightChainsEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Correntes de Luz: cada corrente é feita de elos 3D de ouro (um aro retangular de quatro barras,
 * cada elo girado 90° em relação ao anterior), com um halo de luz aditivo por cima e um círculo
 * de luz na âncora, de onde ela sai. Em volta do alvo giram dois aros de luz (as algemas).
 */
public class LightChainsRenderer extends EntityRenderer<LightChainsEntity>
{
    private static final float LINK_L = 0.36f, LINK_W = 0.2f, BAR = 0.05f, STEP = 0.27f;
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.LIGHT.glowColor());
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.LIGHT.coreColor());

    public LightChainsRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(LightChainsEntity chains, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        LivingEntity target = chains.target();
        if (target == null)
            return;
        float age = chains.tickCount + partialTick;
        Vec3 origin = chains.getPosition(partialTick);
        Vec3 body = target.getPosition(partialTick).subtract(origin);
        float width = target.getBbWidth(), height = target.getBbHeight();
        Vec3[] anchors = chains.anchors();
        float[] heights = chains.heights();
        TextureAtlasSprite gold = BoxDrawer.sprite("block/gold_block");
        VertexConsumer solid = buffers.getBuffer(BoxDrawer.renderType());
        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
        // Tranco quando todas se prendem.
        float shake = age > LightChainsEntity.BIND_TICKS && age < LightChainsEntity.BIND_TICKS + 6
                ? Mth.sin(age * 3f) * 0.04f * (1f - (age - LightChainsEntity.BIND_TICKS) / 6f) : 0f;

        for (int i = 0; i < LightChainsEntity.COUNT; i++)
        {
            float reach = chains.reach(i, age);
            if (reach <= 0f)
                continue;
            Vec3 from = anchors[i];
            // Cada corrente se prende num ponto diferente da superfície do alvo.
            double side = (i * 1.7) % (Math.PI * 2);
            Vec3 to = body.add(Math.cos(side) * width * 0.35, height * heights[i], Math.sin(side) * width * 0.35);
            Vec3 aim = to.subtract(from);
            float full = (float) aim.length();
            float length = full * reach;
            float yRot = (float) Mth.atan2(aim.x, aim.z);
            float xRot = (float) -Math.asin(aim.y / Math.max(1e-4, full));

            pose.pushPose();
            pose.translate(from.x, from.y, from.z);
            pose.mulPose(Axis.YP.rotation(yRot));
            pose.mulPose(Axis.XP.rotation(xRot));

            // Círculo de luz da âncora (no plano perpendicular à corrente).
            Matrix4f m = pose.last().pose();
            float open = Math.min(1f, reach * 3f);
            pose.pushPose();
            pose.mulPose(Axis.ZP.rotation(age * 0.15f + i));
            Matrix4f ring = pose.last().pose();
            EnergyShapes.ring(energy, ring, 0.42f * open, 0.06f, GLOW, 0.75f);
            EnergyShapes.ring(energy, ring, 0.28f * open, 0.03f, CORE, 0.9f);
            EnergyShapes.disc(energy, ring, 0.3f * open, GLOW, 0.2f);
            pose.popPose();

            // Elos.
            int links = Math.max(1, (int) (length / STEP));
            for (int k = 0; k < links; k++)
            {
                float z = k * STEP;
                float off = shake * Mth.sin(k * 0.7f + i);
                pose.pushPose();
                pose.translate(off, 0, z);
                pose.mulPose(Axis.ZP.rotationDegrees((k % 2) * 90f + i * 13f));
                link(pose, solid, gold);
                pose.popPose();
            }

            // Halo: duas faixas em cruz ao longo da corrente.
            float pulse = 0.8f + 0.2f * Mth.sin(age * 0.4f + i);
            for (int c = 0; c < 2; c++)
            {
                float dx = c == 0 ? 0.2f : 0f, dy = c == 0 ? 0f : 0.2f;
                energy.vertex(m, -dx, -dy, 0).color(GLOW[0], GLOW[1], GLOW[2], 0.25f * pulse).endVertex();
                energy.vertex(m, dx, dy, 0).color(GLOW[0], GLOW[1], GLOW[2], 0.25f * pulse).endVertex();
                energy.vertex(m, dx, dy, length).color(CORE[0], CORE[1], CORE[2], 0.35f * pulse).endVertex();
                energy.vertex(m, -dx, -dy, length).color(CORE[0], CORE[1], CORE[2], 0.35f * pulse).endVertex();
            }
            pose.popPose();
        }

        // Algemas: aros de luz girando em volta do alvo.
        float bound = Math.min(1f, Math.max(0f, (age - LightChainsEntity.BIND_TICKS + 4) / 6f)) * chains.reach(LightChainsEntity.COUNT - 1, age);
        if (bound > 0f)
            for (int r = 0; r < 3; r++)
            {
                pose.pushPose();
                pose.translate(body.x, body.y + height * (0.25f + r * 0.28f), body.z);
                pose.mulPose(Axis.XP.rotationDegrees(90f));
                pose.mulPose(Axis.ZP.rotation(age * (r % 2 == 0 ? 0.12f : -0.16f)));
                Matrix4f m = pose.last().pose();
                float radius = width * 0.6f + 0.25f;
                EnergyShapes.ring(energy, m, radius * bound, 0.09f, GLOW, 0.8f * bound);
                EnergyShapes.ring(energy, m, radius * bound, 0.03f, CORE, 0.95f * bound);
                pose.popPose();
            }
        super.render(chains, yaw, partialTick, pose, buffers, light);
    }

    /** Um elo: aro retangular de quatro barras, de z = 0 a z = LINK_L. */
    private static void link(PoseStack pose, VertexConsumer vc, TextureAtlasSprite gold)
    {
        float w = LINK_W / 2, t = BAR / 2;
        int light = LightTexture.FULL_BRIGHT;
        float r = 1f, g = 0.9f, b = 0.5f;
        BoxDrawer.box(pose, vc, -w, -t, 0, -w + BAR, t, LINK_L, gold, r, g, b, light);
        BoxDrawer.box(pose, vc, w - BAR, -t, 0, w, t, LINK_L, gold, r, g, b, light);
        BoxDrawer.box(pose, vc, -w, -t, 0, w, t, BAR, gold, r, g, b, light);
        BoxDrawer.box(pose, vc, -w, -t, LINK_L - BAR, w, t, LINK_L, gold, r, g, b, light);
    }

    @Override
    public ResourceLocation getTextureLocation(LightChainsEntity entity)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

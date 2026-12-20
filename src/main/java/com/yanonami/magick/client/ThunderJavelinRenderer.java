package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.ThunderJavelinEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import static com.yanonami.magick.entity.ThunderJavelinEntity.*;

/**
 * Lança do Trovão: haste de luz dourada com ponta, aletas atrás e dois raios finos se enrolando nela;
 * voando deixa um rastro de raio; cravada, solta arcos nos alvos, a marca no chão se fecha e o raio
 * do céu cai sobre ela.
 */
public class ThunderJavelinRenderer extends EntityRenderer<ThunderJavelinEntity>
{
    private static final float[] DEEP = EnergyShapes.rgb(0xB08A10), GLOW = EnergyShapes.rgb(0xFFD83A), PALE = EnergyShapes.rgb(0xFFFFE8);

    public ThunderJavelinRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(ThunderJavelinEntity spear, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(ThunderJavelinEntity spear, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = spear.tickCount + partialTick;
        int stuck = spear.stuckAt();
        float t = stuck < 0 ? -1 : age - stuck;
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        long seed = spear.getId() * 131L + spear.tickCount;
        float fade = t < 0 ? 1f : 1f - Mth.clamp((t - STAY) / 6f, 0f, 1f);

        // Lança, no próprio eixo (+Z = ponta).
        if (fade > 0f)
        {
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(-spear.getYRot()));
            pose.mulPose(Axis.XP.rotationDegrees(spear.getXRot()));
            Matrix4f m = pose.last().pose();
            float pulse = 0.85f + 0.15f * Mth.sin(age * 1.7f);
            TideSpearRenderer.prism(vc, m, -1.8f, 0.05f, 0.16f, 0.16f, 6, age * 0.2f, GLOW, 0.25f * fade, 0.25f * fade);
            TideSpearRenderer.prism(vc, m, -1.8f, 0.05f, 0.06f, 0.06f, 6, 0f, PALE, 0.95f * fade * pulse, 0.95f * fade * pulse);
            TideSpearRenderer.prism(vc, m, 0.05f, 0.65f, 0.17f, 0f, 4, Mth.PI / 4, PALE, 0.95f * fade, 0.95f * fade);   // ponta
            TideSpearRenderer.prism(vc, m, 0.0f, 0.75f, 0.3f, 0f, 4, Mth.PI / 4, GLOW, 0.35f * fade, 0.1f * fade);
            for (int k = 0; k < 4; k++)                                                                                // aletas
            {
                float a = k * Mth.HALF_PI + Mth.PI / 4;
                float cx = Mth.cos(a), cy = Mth.sin(a);
                TideSpearRenderer.quad(vc, m, cx * 0.06f, cy * 0.06f, -1.75f, cx * 0.34f, cy * 0.34f, -1.95f, cx * 0.3f, cy * 0.3f, -1.5f,
                        cx * 0.06f, cy * 0.06f, -1.25f, GLOW, 0.7f * fade);
            }
            // Dois raios finos enrolados na haste.
            for (int k = 0; k < 2; k++)
            {
                float ph = age * 0.9f + k * Mth.PI;
                Vec3 a = new Vec3(Mth.cos(ph) * 0.22f, Mth.sin(ph) * 0.22f, -1.7f), b = new Vec3(-Mth.cos(ph) * 0.18f, -Mth.sin(ph) * 0.18f, 0.4f);
                Bolts.bolt(vc, m, a, b, seed + k * 17, 0.025f, GLOW, 0.8f * fade, 1);
            }
            if (t < 0)
                Bolts.bolt(vc, m, new Vec3(0, 0, -1.8), new Vec3(0, 0, -5.5), seed + 3, 0.05f, GLOW, 0.6f, 2);  // rastro
            pose.popPose();
        }
        if (t < 0)
            return;

        Matrix4f world = pose.last().pose();
        Vec3 top = spear.top().subtract(spear.position());
        // Arcos para os alvos.
        float since = age - spear.arcAt();
        if (since >= 0 && since < 6 && fade > 0f)
        {
            float a = 1f - since / 6f;
            int i = 0;
            for (Vec3 r : spear.arcs())
                Bolts.bolt(vc, world, top, top.add(r), seed + 50 + i++ * 7, 0.05f, GLOW, a, 2);
        }
        // Marca no chão: aparece quando o raio do céu vai cair.
        float warn = Mth.clamp((t - (STAY - WARN)) / 4f, 0f, 1f) * (1f - Mth.clamp((t - STAY - 2) / 8f, 0f, 1f));
        if (warn > 0f)
        {
            pose.pushPose();
            pose.translate(0, 0.04, 0);
            RuneMark.draw(vc, pose.last().pose(), (float) STRIKE_RADIUS, age, warn, Mth.clamp((t - (STAY - WARN)) / WARN, 0f, 1f), DEEP, GLOW, PALE);
            pose.popPose();
        }
        // Raio do céu.
        float strike = t >= STAY - 1 ? 1f - Mth.clamp((t - STAY) / 9f, 0f, 1f) : 0f;
        if (strike > 0f)
        {
            if (spear.tickCount % 2 == 1)
                strike *= 0.6f;
            Bolts.bolt(vc, world, top.add(1.5, 32, -1), top, seed + 900, 0.22f, GLOW, strike, 6);
            Bolts.bolt(vc, world, top.add(-2, 26, 1.5), top, seed + 901, 0.1f, GLOW, strike * 0.6f, 3);
            pose.pushPose();
            pose.translate(0, 0.05, 0);
            float ring = (float) STRIKE_RADIUS * (0.3f + 0.7f * Mth.clamp((t - STAY + 1) / 5f, 0f, 1f));
            RuneMark.ring(vc, pose.last().pose(), ring, 0.3f, PALE, strike * 0.7f);
            RuneMark.disc(vc, pose.last().pose(), 2.2f, GLOW, strike * 0.8f);
            pose.popPose();
        }
        super.render(spear, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(ThunderJavelinEntity spear)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

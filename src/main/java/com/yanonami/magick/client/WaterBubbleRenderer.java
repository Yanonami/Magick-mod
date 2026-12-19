package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.entity.WaterBubbleEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

/**
 * Bolha d'Água: esfera de água grande e ondulante em cima da cabeça, com bolhinhas subindo dentro,
 * um reflexo claro e um "soluço" (encolhe e volta) a cada disparo. Nasce crescendo e pisca no fim.
 */
public class WaterBubbleRenderer extends EntityRenderer<WaterBubbleEntity>
{
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.WATER.coreColor());
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.WATER.glowColor());

    public WaterBubbleRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(WaterBubbleEntity bubble, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = bubble.tickCount + partialTick;
        pose.pushPose();
        Player owner = bubble.owner();
        if (owner != null)
        {
            // Segue o dono no próprio quadro, sem atraso.
            Vec3 offset = WaterBubbleEntity.hoverPosition(owner, partialTick, age).subtract(bubble.getPosition(partialTick));
            pose.translate(offset.x, offset.y, offset.z);
        }
        float grow = Mth.clamp(age / 10f, 0f, 1f);
        float pulse = bubble.shotPulse(partialTick);
        float ending = WaterBubbleEntity.LIFE - age;
        float alpha = ending < 60 && (int) (age / 4) % 2 == 0 ? 0.45f : 0.7f; // pisca nos últimos 3 s
        float radius = 0.42f * grow;
        int lit = LightTexture.pack(Math.max(LightTexture.block(light), 10), LightTexture.sky(light));

        pose.pushPose();
        pose.scale(1f + pulse * 0.15f, 1f - pulse * 0.2f, 1f + pulse * 0.15f);
        WaterSphere.draw(pose, buffers, radius, age, 1f, alpha, lit);
        // Bolhinhas subindo lá dentro.
        for (int i = 0; i < 4; i++)
        {
            float phase = (age * 0.03f + i / 4f) % 1f;
            float a = i * 1.7f;
            pose.pushPose();
            pose.translate(Mth.cos(a) * radius * 0.4f, (phase - 0.5f) * radius * 1.4f, Mth.sin(a) * radius * 0.4f);
            WaterSphere.draw(pose, buffers, radius * 0.1f * (0.6f + phase), age, 0f, 0.5f, lit);
            pose.popPose();
        }
        pose.popPose();

        // Reflexo e contorno de energia, virados para a câmera.
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        EnergyShapes.ring(vc, pose.last().pose(), radius * 1.02f, 0.025f, GLOW, 0.35f + pulse * 0.4f);
        pose.translate(-radius * 0.35f, radius * 0.4f, 0.01f);
        EnergyShapes.disc(vc, pose.last().pose(), radius * 0.13f, CORE, 0.55f);
        pose.popPose();
        super.render(bubble, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(WaterBubbleEntity bubble)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.BoilingFlameEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

/** Chama fervente: uma bola de caldo em chamas, borbulhando (discos de energia pulsando). */
public class BoilingFlameRenderer extends EntityRenderer<BoilingFlameEntity>
{
    private static final float[] OUTER = EnergyShapes.rgb(0xFF6A1A);
    private static final float[] SOUP = EnergyShapes.rgb(0xD9452A);
    private static final float[] CORE = EnergyShapes.rgb(0xFFE9A8);

    public BoilingFlameRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(BoilingFlameEntity flame, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int light)
    {
        float age = flame.tickCount + partialTick;
        pose.pushPose();
        pose.translate(0, 0.15, 0);
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        pose.mulPose(Axis.ZP.rotationDegrees(age * 20f));
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float wobble = 1f + 0.12f * Mth.sin(age * 1.3f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.34f * wobble, OUTER, 0.25f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.22f / wobble, SOUP, 0.7f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.1f * wobble, CORE, 0.95f);
        // Bolhas estourando em volta.
        for (int i = 0; i < 3; i++)
        {
            float phase = (age * 0.15f + i / 3f) % 1f;
            float a = i * Mth.TWO_PI / 3f + age * 0.1f;
            pose.pushPose();
            pose.translate(Mth.cos(a) * 0.2f, Mth.sin(a) * 0.2f, 0.01f);
            EnergyShapes.ring(vc, pose.last().pose(), 0.03f + phase * 0.07f, 0.02f, CORE, 1f - phase);
            pose.popPose();
        }
        pose.popPose();
        super.render(flame, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(BoilingFlameEntity flame)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

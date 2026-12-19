package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.FireboltEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

/** Projétil do Fogo: núcleo de fogo brilhante e pulsante, com velas acesas girando em volta. */
public class FireboltRenderer extends EntityRenderer<FireboltEntity>
{
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.FIRE.glowColor());
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.FIRE.coreColor());

    public FireboltRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(FireboltEntity bolt, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int light)
    {
        float age = bolt.tickCount + partialTick;
        pose.pushPose();
        pose.translate(0, 0.15, 0);

        // Núcleo (sempre virado para a câmera).
        pose.pushPose();
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float pulse = 1f + 0.15f * Mth.sin(age * 0.9f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.42f * pulse, GLOW, 0.15f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.26f * pulse, GLOW, 0.4f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.13f * pulse, CORE, 0.95f);
        EnergyShapes.ring(vc, pose.last().pose(), 0.32f * pulse, 0.03f, CORE, 0.6f);
        pose.popPose();

        // Velas girando em órbita.
        for (int i = 0; i < FireboltEntity.CANDLES; i++)
        {
            float a = age * 0.35f + i * Mth.TWO_PI / FireboltEntity.CANDLES;
            pose.pushPose();
            pose.translate(Mth.cos(a) * 0.38f, Mth.sin(age * 0.25f + i) * 0.08f - 0.12f, Mth.sin(a) * 0.38f);
            pose.mulPose(Axis.YP.rotationDegrees(-a * Mth.RAD_TO_DEG));
            pose.mulPose(Axis.ZP.rotationDegrees(15f));
            pose.scale(0.55f, 0.55f, 0.55f);
            CandleModel.draw(pose, buffers, i % 4, 0f, age + i * 7, 0f, LightTexture.FULL_BRIGHT);
            pose.popPose();
        }
        pose.popPose();
        super.render(bolt, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(FireboltEntity bolt)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

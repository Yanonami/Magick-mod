package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.MeltingCandleEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

/**
 * Vela do Fogo: girando no ar enquanto voa; no chão, "finca" com um quique, derrete, e no fim
 * treme, brilha e ganha um halo de calor pulsando antes de explodir.
 */
public class MeltingCandleRenderer extends EntityRenderer<MeltingCandleEntity>
{
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.FIRE.glowColor());
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.FIRE.coreColor());

    public MeltingCandleRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(MeltingCandleEntity candle, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int light)
    {
        float age = candle.tickCount + partialTick;
        float melt = candle.meltProgress(partialTick);
        float flash = Mth.clamp((melt - 0.8f) / 0.2f, 0f, 1f);
        pose.pushPose();
        if (!candle.isPlanted())
        {
            // No ar: girando de ponta-cabeça.
            pose.translate(0, 0.25, 0);
            pose.mulPose(Axis.XP.rotationDegrees(age * 25f));
            pose.mulPose(Axis.ZP.rotationDegrees(age * 13f));
            pose.translate(0, -0.25, 0);
        }
        else
        {
            // Quique ao fincar no chão e tremedeira perto de explodir.
            float sinceLanding = melt * MeltingCandleEntity.MELT_TICKS;
            float squash = sinceLanding < 6 ? 1f + 0.25f * Mth.sin(sinceLanding / 6f * Mth.PI) * (1f - sinceLanding / 6f) : 1f;
            if (flash > 0)
                pose.translate(Mth.sin(age * 9f) * 0.02f * flash, 0, Mth.cos(age * 11f) * 0.02f * flash);
            pose.scale(squash, 2f - squash, squash);
            pose.mulPose(Axis.YP.rotationDegrees(candle.getId() * 37f));
        }
        CandleModel.draw(pose, buffers, candle.colorIndex(), melt, age, flash, light);

        // Halo de calor em volta da chama, pulsando cada vez mais rápido.
        if (candle.isPlanted())
        {
            float top = CandleModel.FULL_HEIGHT * (1f - melt * 0.85f) + 0.1f;
            float pulse = 0.5f + 0.5f * Mth.sin(age * (0.3f + melt * 1.2f));
            pose.pushPose();
            pose.translate(0, top, 0);
            pose.mulPose(entityRenderDispatcher.cameraOrientation());
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            EnergyShapes.disc(vc, pose.last().pose(), 0.12f + flash * 0.2f, GLOW, 0.25f + 0.2f * pulse + flash * 0.3f);
            EnergyShapes.disc(vc, pose.last().pose(), 0.05f + flash * 0.1f, CORE, 0.5f + flash * 0.4f);
            if (flash > 0)
                EnergyShapes.ring(vc, pose.last().pose(), 0.25f + pulse * 0.2f, 0.04f, GLOW, flash);
            pose.popPose();
        }
        pose.popPose();
        super.render(candle, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(MeltingCandleEntity candle)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

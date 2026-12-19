package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.StoneSpikeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

import java.util.Random;

/** Espinho de pedra: blocos afinando até a ponta, levemente torto, com entulho na base. Sobe do chão e afunda de volta. */
public class StoneSpikeRenderer extends EntityRenderer<StoneSpikeEntity>
{
    /** Largura de cada segmento, de baixo para cima. */
    private static final float[] WIDTHS = {0.62f, 0.5f, 0.38f, 0.26f, 0.13f};

    public StoneSpikeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(StoneSpikeEntity spike, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        Random random = new Random(spike.getId() * 31L);
        float extension = spike.extension(partialTick);
        TextureAtlasSprite sprite = RockModel.sprite(spike.material());
        VertexConsumer buffer = buffers.getBuffer(BoxDrawer.renderType());

        // Entulho em volta da base (fica no chão o tempo todo).
        pose.pushPose();
        for (int i = 0; i < 4; i++)
        {
            float a = i * Mth.HALF_PI + random.nextFloat();
            float s = 0.18f + random.nextFloat() * 0.12f;
            pose.pushPose();
            pose.translate(Mth.cos(a) * 0.45f, s * 0.3f * Math.min(1f, extension * 2f), Mth.sin(a) * 0.45f);
            pose.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 90f));
            pose.mulPose(Axis.XP.rotationDegrees(random.nextFloat() * 40f));
            BoxDrawer.cube(pose, buffer, s * Math.min(1f, extension * 2f), sprite, 0.85f, 0.85f, 0.85f, light);
            pose.popPose();
        }
        pose.popPose();

        // O espinho, afundado no chão conforme a extensão.
        pose.pushPose();
        float height = StoneSpikeEntity.HEIGHT;
        pose.translate(0, -(1f - extension) * height, 0);
        pose.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360f));
        pose.mulPose(Axis.ZP.rotationDegrees(6f + random.nextFloat() * 10f));
        if (spike.tickCount < StoneSpikeEntity.RISE + 2)
            pose.translate(Mth.sin((spike.tickCount + partialTick) * 5f) * 0.03f, 0, 0);
        float segment = height / WIDTHS.length;
        for (int i = 0; i < WIDTHS.length; i++)
        {
            float w = WIDTHS[i] / 2;
            float shade = 1f - i * 0.04f;
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(i * 17f));
            BoxDrawer.box(pose, buffer, -w, i * segment, -w, w, (i + 1) * segment + 0.02f, w, sprite, shade, shade, shade, light);
            pose.popPose();
        }
        pose.popPose();
        super.render(spike, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(StoneSpikeEntity spike)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

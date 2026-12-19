package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.AvalancheEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

import java.util.Random;

/** Avalanche: uma frente de rochas de tamanhos variados rolando para a frente e quicando. */
public class AvalancheRenderer extends EntityRenderer<AvalancheEntity>
{
    private static final int ROCKS = 14;

    public AvalancheRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(AvalancheEntity avalanche, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = avalanche.tickCount + partialTick;
        float grow = Math.min(1f, age / 5f);
        Random random = new Random(avalanche.getId() * 131L);
        TextureAtlasSprite sprite = RockModel.sprite(avalanche.material());
        VertexConsumer buffer = buffers.getBuffer(BoxDrawer.renderType());

        pose.pushPose();
        // Eixo local: +Z para a frente, X para o lado.
        pose.mulPose(Axis.YP.rotationDegrees(-avalanche.getYRot()));
        for (int i = 0; i < ROCKS; i++)
        {
            float side = (i / (float) (ROCKS - 1) * 2f - 1f) * AvalancheEntity.HALF_WIDTH + (random.nextFloat() - 0.5f) * 0.4f;
            boolean back = i % 2 == 1;
            float size = (back ? 0.75f : 0.5f) + random.nextFloat() * 0.35f;
            float forward = (back ? -0.6f : 0.3f) + (random.nextFloat() - 0.5f) * 0.4f;
            float phase = random.nextFloat() * Mth.TWO_PI;
            float bounce = Math.abs(Mth.sin(age * 0.5f + phase)) * 0.3f;
            float lift = back ? 0.35f : 0f; // a fileira de trás vem por cima, como uma onda
            pose.pushPose();
            pose.translate(side, (size / 2 + bounce + lift) * grow, forward);
            pose.mulPose(Axis.XP.rotationDegrees(age * (14f + random.nextFloat() * 10f) + phase * 57f));
            pose.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360f));
            RockModel.draw(pose, buffer, sprite, size * grow, avalanche.getId() * 17L + i, light);
            pose.popPose();
        }
        pose.popPose();
        super.render(avalanche, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(AvalancheEntity avalanche)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

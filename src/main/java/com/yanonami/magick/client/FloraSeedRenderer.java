package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.FloraSeedEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;

/** Semente 3D girando no ar: corpo marrom, casca mais escura em cima e um brotinho de folhas. */
public class FloraSeedRenderer extends EntityRenderer<FloraSeedEntity>
{
    public FloraSeedRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(FloraSeedEntity seed, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int light)
    {
        float age = seed.tickCount + partialTick;
        VertexConsumer buffer = buffers.getBuffer(BoxDrawer.renderType());
        TextureAtlasSprite body = BoxDrawer.sprite("block/white_concrete");
        TextureAtlasSprite cap = BoxDrawer.sprite("block/dark_oak_planks");
        TextureAtlasSprite leaf = BoxDrawer.sprite("block/azalea_leaves");

        pose.pushPose();
        pose.translate(0, 0.15, 0);
        pose.mulPose(Axis.YP.rotationDegrees(age * 25f));
        pose.mulPose(Axis.XP.rotationDegrees(age * 14f));
        // Corpo da semente (marrom) e a ponta mais fina embaixo.
        BoxDrawer.box(pose, buffer, -0.08f, -0.1f, -0.08f, 0.08f, 0.08f, 0.08f, body, 0.55f, 0.36f, 0.2f, light);
        BoxDrawer.box(pose, buffer, -0.045f, -0.16f, -0.045f, 0.045f, -0.1f, 0.045f, body, 0.48f, 0.3f, 0.16f, light);
        // Casca/chapéu.
        BoxDrawer.box(pose, buffer, -0.1f, 0.06f, -0.1f, 0.1f, 0.12f, 0.1f, cap, 1f, 1f, 1f, light);
        // Brotinho: haste e duas folhinhas.
        BoxDrawer.box(pose, buffer, -0.015f, 0.12f, -0.015f, 0.015f, 0.2f, 0.015f, leaf, 0.7f, 1f, 0.6f, light);
        BoxDrawer.box(pose, buffer, 0.0f, 0.17f, -0.03f, 0.09f, 0.2f, 0.03f, leaf, 1f, 1f, 1f, light);
        BoxDrawer.box(pose, buffer, -0.09f, 0.18f, -0.03f, 0.0f, 0.21f, 0.03f, leaf, 1f, 1f, 1f, light);
        pose.popPose();
        super.render(seed, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(FloraSeedEntity seed)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

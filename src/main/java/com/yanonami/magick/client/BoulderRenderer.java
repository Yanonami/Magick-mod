package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.BoulderEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

/** Rocha Arremessada: gira devagar subindo do chão, treme ao flutuar e capota rápido em voo. */
public class BoulderRenderer extends EntityRenderer<BoulderEntity>
{
    public BoulderRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(BoulderEntity boulder, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = boulder.tickCount + partialTick;
        pose.pushPose();
        pose.translate(0, BoulderEntity.SIZE / 2, 0);
        if (boulder.isFlying())
        {
            pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, boulder.yRotO, boulder.getYRot())));
            pose.mulPose(Axis.XP.rotationDegrees(age * 25f));
        }
        else
        {
            if (age > BoulderEntity.RISE_TICKS)
                pose.translate(Mth.sin(age * 3.1f) * 0.02f, 0, Mth.cos(age * 2.7f) * 0.02f);
            pose.mulPose(Axis.YP.rotationDegrees(age * 6f));
            pose.mulPose(Axis.XP.rotationDegrees(Mth.sin(age * 0.3f) * 10f));
        }
        RockModel.draw(pose, buffers.getBuffer(BoxDrawer.renderType()), RockModel.sprite(boulder.material()),
                BoulderEntity.SIZE, boulder.getId() * 7919L, light);
        pose.popPose();
        super.render(boulder, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(BoulderEntity boulder)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

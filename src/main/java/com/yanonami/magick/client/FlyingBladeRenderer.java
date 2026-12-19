package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.FlyingBladeMesh;
import com.yanonami.magick.entity.FlyingBladeEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** A espada do Penitente voando em 3D: a ponta vai na frente, girando em torno do próprio eixo. */
public class FlyingBladeRenderer extends EntityRenderer<FlyingBladeEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "flying_blade"), "main");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/flying_blade.png");

    private final ModelPart sword;

    public FlyingBladeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        sword = FlyingBladeMesh.get(context.bakeLayer(LAYER), "sword");
    }

    @Override
    public void render(FlyingBladeEntity blade, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, blade.yRotO, blade.getYRot()) - 90f));
        pose.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, blade.xRotO, blade.getXRot())));
        pose.mulPose(Axis.XP.rotationDegrees((blade.tickCount + partialTick) * 40f));
        pose.mulPose(Axis.ZP.rotationDegrees(90f));
        pose.scale(-1f, -1f, 1f);
        pose.translate(0, -5f / 16f, 0);
        sword.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), light, OverlayTexture.NO_OVERLAY);
        pose.popPose();
        super.render(blade, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(FlyingBladeEntity blade)
    {
        return TEXTURE;
    }
}

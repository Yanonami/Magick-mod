package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.ThornWhipEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Chicote de Espinhos: a vinha (tubo de musgo afinando até a ponta), ondulando enquanto estica, reta
 * no estalo, com espinhos de madeira alternados e folhas de azaleia pelo caminho.
 */
public class ThornWhipRenderer extends EntityRenderer<ThornWhipEntity>
{
    private static final int N = 24;
    private static final float[] GREEN = {0.75f, 1f, 0.7f}, WOOD = {0.9f, 0.8f, 0.7f}, WHITE = {1f, 1f, 1f};

    public ThornWhipRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(ThornWhipEntity whip, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(ThornWhipEntity whip, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = whip.tickCount + partialTick;
        float ext = ThornWhipEntity.extension(age);
        if (ext <= 0.01f)
            return;
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-whip.getYRot()));
        pose.mulPose(Axis.XP.rotationDegrees(whip.getXRot()));
        float len = ThornWhipEntity.REACH * ext;
        // Ondula enquanto estica; fica reta no estalo; balança um pouco ao recolher.
        float wave = age < ThornWhipEntity.CRACK ? 1f - age / ThornWhipEntity.CRACK : 0.3f;
        List<Vec3> pts = new ArrayList<>();
        float[] radii = new float[N + 1];
        for (int i = 0; i <= N; i++)
        {
            float t = i / (float) N;
            float sway = Mth.sin(t * 9f - age * 1.8f) * 0.45f * wave * t;
            float lift = Mth.sin(t * 6f - age * 1.3f) * 0.25f * wave * t;
            pts.add(new Vec3(sway, lift, t * len));
            radii[i] = 0.13f * (1f - t * 0.7f);
        }
        PoseStack.Pose p = pose.last();
        VertexConsumer vine = buffers.getBuffer(SolidShapes.solid(SolidShapes.VINE));
        SolidShapes.tube(vine, p, pts, radii, 6, light, GREEN, 1.5f);
        VertexConsumer wood = buffers.getBuffer(SolidShapes.solid(SolidShapes.BARK));
        for (int i = 2; i < N; i += 2)
        {
            float a = i * 2.1f;
            Vec3 out = new Vec3(Mth.cos(a), Mth.sin(a), 0.6);
            SolidShapes.cone(wood, p, pts.get(i), out, radii[i] * 0.6f, 0.12f + radii[i] * 1.2f, light, WOOD);
        }
        VertexConsumer leaves = buffers.getBuffer(SolidShapes.cutout(SolidShapes.LEAVES));
        for (int i = 3; i < N; i += 4)
        {
            float a = i * 1.3f;
            Vec3 side = new Vec3(Mth.cos(a), Mth.sin(a), 0).scale(0.22);
            Vec3 c = pts.get(i).add(side.scale(1.4));
            SolidShapes.leaf(leaves, p, c, side, new Vec3(0, 0, 0.2), light, WHITE);
        }
        pose.popPose();
        super.render(whip, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(ThornWhipEntity whip)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

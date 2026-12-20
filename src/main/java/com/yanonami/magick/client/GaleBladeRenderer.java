package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.GaleBladeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

/**
 * Ventania Cortante: meia-lua de vento (fina nas pontas, grossa no meio, borda da frente mais clara),
 * duas meias-luas mais fracas atrás e riscos de vento correndo para trás; tremula levemente.
 */
public class GaleBladeRenderer extends EntityRenderer<GaleBladeEntity>
{
    private static final float[] DEEP = EnergyShapes.rgb(0x5FC8B4), WIND = EnergyShapes.rgb(0x9FF0DC), PALE = EnergyShapes.rgb(0xF4FFFC);

    public GaleBladeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(GaleBladeEntity blade, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(GaleBladeEntity blade, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = blade.tickCount + partialTick;
        float grow = Mth.clamp(age / 3f, 0f, 1f), fade = 1f - Mth.clamp((age - GaleBladeEntity.LIFE + 5) / 5f, 0f, 1f);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.translate(0, 0.2, 0);
        pose.mulPose(Axis.YP.rotationDegrees(-blade.getYRot()));
        pose.mulPose(Axis.XP.rotationDegrees(blade.getXRot()));
        pose.mulPose(Axis.ZP.rotationDegrees(blade.roll() + Mth.sin(age * 1.3f) * 3f));
        Matrix4f m = pose.last().pose();
        float r = 1.3f * grow;
        crescent(m, vc, r, 0.38f, 0f, WIND, PALE, 0.85f * fade);
        crescent(m, vc, r * 0.92f, 0.22f, -0.55f, DEEP, WIND, 0.45f * fade);
        crescent(m, vc, r * 0.84f, 0.14f, -1.1f, DEEP, DEEP, 0.25f * fade);
        // Riscos de vento.
        for (int k = 0; k < 7; k++)
        {
            float x = (k - 3) * 0.32f * grow, y = Mth.sin(k * 2.3f) * 0.12f;
            float len = 0.8f + (k * 37 % 5) * 0.25f, z0 = -0.3f - ((age * 0.6f + k * 0.37f) % 1f) * 0.6f;
            TideSpearRenderer.quad(vc, m, x - 0.03f, y, z0, x + 0.03f, y, z0, x + 0.01f, y, z0 - len, x - 0.01f, y, z0 - len, PALE, 0.35f * fade);
        }
        pose.popPose();
        super.render(blade, yaw, partialTick, pose, buffers, light);
    }

    /** Meia-lua no plano XZ, com a borda de fora na frente (+Z), de raio r e espessura máxima w, recuada em dz. */
    private static void crescent(Matrix4f m, VertexConsumer vc, float r, float w, float dz, float[] in, float[] out, float a)
    {
        int n = 16;
        float span = 1.25f;
        for (int i = 0; i < n; i++)
        {
            float t0 = -span + 2 * span * i / n, t1 = -span + 2 * span * (i + 1) / n;
            float th0 = w * Mth.cos(t0 / span * Mth.HALF_PI), th1 = w * Mth.cos(t1 / span * Mth.HALF_PI);
            float ox0 = Mth.sin(t0) * r, oz0 = Mth.cos(t0) * r - r + dz, ox1 = Mth.sin(t1) * r, oz1 = Mth.cos(t1) * r - r + dz;
            float ix0 = Mth.sin(t0) * (r - th0), iz0 = Mth.cos(t0) * (r - th0) - r + dz, ix1 = Mth.sin(t1) * (r - th1), iz1 = Mth.cos(t1) * (r - th1) - r + dz;
            vc.vertex(m, ix0, 0, iz0).color(in[0], in[1], in[2], a * 0.4f).endVertex();
            vc.vertex(m, ox0, 0, oz0).color(out[0], out[1], out[2], a).endVertex();
            vc.vertex(m, ox1, 0, oz1).color(out[0], out[1], out[2], a).endVertex();
            vc.vertex(m, ix1, 0, iz1).color(in[0], in[1], in[2], a * 0.4f).endVertex();
        }
    }

    @Override
    public ResourceLocation getTextureLocation(GaleBladeEntity blade)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.GravityWraithEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

import static com.yanonami.magick.client.VoidSkullRenderer.*;

/**
 * Espírito da procissão: o modelo translúcido com uma esteira roxa ondulando atrás da cauda; ao possuir
 * alguém, correntes de luz roxa descem até o alvo; e some aos poucos no fim.
 */
public class GravityWraithRenderer extends SpellBeastRenderer<GravityWraithEntity>
{
    public GravityWraithRenderer(EntityRendererProvider.Context context)
    {
        super(context, new GravityWraithModel(context.bakeLayer(GravityWraithModel.LAYER)), "gravity_wraith", GravityWraithEntity.SCALE, 0.8f, 0.5f);
    }

    @Override
    public boolean shouldRender(GravityWraithEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(GravityWraithEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        float fade = e.phase() == GravityWraithEntity.FADE ? 1f - Mth.clamp((age - e.phaseAt()) / GravityWraithEntity.FADE_TIME, 0f, 1f) : 1f;
        float appear = Mth.clamp(age / 6f, 0f, 1f);
        if (fade * appear <= 0.02f)
            return;
        pose.pushPose();
        float s = appear * (0.6f + 0.4f * fade);
        pose.scale(s, s, s);
        super.render(e, yaw, partialTick, pose, buffers, light);
        pose.popPose();
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(partialTick, e.yRotO, e.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(Mth.lerp(partialTick, e.xRotO, e.getXRot())));
        Matrix4f m = pose.last().pose();
        // Esteira atrás (-Z), ondulando.
        for (int k = 0; k < 7; k++)
        {
            float z0 = -0.3f - k * 0.35f, z1 = z0 - 0.35f;
            float y0 = -0.4f + Mth.sin(age * 0.4f - k * 0.8f) * 0.12f * k, y1 = -0.4f + Mth.sin(age * 0.4f - (k + 1) * 0.8f) * 0.12f * (k + 1);
            float w0 = 0.3f * (1 - k / 7f), w1 = 0.3f * (1 - (k + 1) / 7f);
            float a = 0.5f * fade * appear * (1 - k / 7f);
            TideSpearRenderer.quad(vc, m, -w0, y0, z0, w0, y0, z0, w1, y1, z1, -w1, y1, z1, k < 2 ? GLOW : DEEP, a);
            TideSpearRenderer.quad(vc, m, 0, y0 - w0, z0, 0, y0 + w0, z0, 0, y1 + w1, z1, 0, y1 - w1, z1, k < 2 ? GLOW : DEEP, a);
        }
        pose.popPose();
        if (e.phase() == GravityWraithEntity.POSSESS)
        {
            // Fios de luz descendo até o alvo (embaixo do espírito).
            for (int k = 0; k < 4; k++)
            {
                float a = k * Mth.HALF_PI + age * 0.2f;
                net.minecraft.world.phys.Vec3 top = new net.minecraft.world.phys.Vec3(Mth.cos(a) * 0.3, 0, Mth.sin(a) * 0.3);
                net.minecraft.world.phys.Vec3 bottom = new net.minecraft.world.phys.Vec3(Mth.cos(a) * 0.7, -2.2, Mth.sin(a) * 0.7);
                Bolts.bolt(vc, pose.last().pose(), top, bottom, e.getId() * 13L + e.tickCount / 2 + k, 0.03f, GLOW, 0.7f, 0);
            }
        }
    }
}

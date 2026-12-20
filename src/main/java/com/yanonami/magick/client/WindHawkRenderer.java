package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.WindHawkEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

/** O gavião translúcido e brilhante, com rastros de vento saindo das pontas das asas; some aos poucos ao ir embora. */
public class WindHawkRenderer extends SpellBeastRenderer<WindHawkEntity>
{
    private static final float[] WIND = EnergyShapes.rgb(0x9FF0DC), PALE = EnergyShapes.rgb(0xF4FFFC);

    public WindHawkRenderer(EntityRendererProvider.Context context)
    {
        super(context, new WindHawkModel(context.bakeLayer(WindHawkModel.LAYER)), "wind_hawk", WindHawkEntity.SCALE, 0.85f, 1.0f);
    }

    @Override
    public boolean shouldRender(WindHawkEntity hawk, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(WindHawkEntity hawk, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        super.render(hawk, yaw, partialTick, pose, buffers, light);
        float age = hawk.tickCount + partialTick;
        float fade = hawk.phase() == WindHawkEntity.LEAVE ? 1f - Mth.clamp((age - hawk.phaseAt()) / WindHawkEntity.LEAVE_TIME, 0f, 1f) : 1f;
        // Rastros: fitas que se estreitam para trás, das pontas das asas e da cauda.
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(partialTick, hawk.yRotO, hawk.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(Mth.lerp(partialTick, hawk.xRotO, hawk.getXRot())));
        Matrix4f m = pose.last().pose();
        float span = hawk.phase() == WindHawkEntity.FLY && age > 10 ? 1.2f : 2.6f;
        for (int s = -1; s <= 1; s++)
        {
            float x = s * span, w = s == 0 ? 0.12f : 0.08f;
            float a = 0.55f * fade * (s == 0 ? 0.6f : 1f);
            for (int k = 0; k < 6; k++)
            {
                float z0 = -0.2f - k * 0.7f, z1 = z0 - 0.7f;
                float wave0 = Mth.sin(age * 0.6f - k * 0.9f) * 0.08f * k, wave1 = Mth.sin(age * 0.6f - (k + 1) * 0.9f) * 0.08f * (k + 1);
                float a0 = a * (1f - k / 6f), a1 = a * (1f - (k + 1) / 6f);
                float w0 = w * (1f - k / 7f), w1 = w * (1f - (k + 1) / 7f);
                TideSpearRenderer.quad(vc, m, x - w0, wave0, z0, x + w0, wave0, z0, x + w1, wave1, z1, x - w1, wave1, z1, k == 0 ? PALE : WIND, (a0 + a1) / 2);
            }
        }
        pose.popPose();
    }
}

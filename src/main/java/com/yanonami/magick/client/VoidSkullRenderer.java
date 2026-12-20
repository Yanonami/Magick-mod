package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.VoidSkullEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

import static com.yanonami.magick.entity.VoidSkullEntity.*;

/**
 * Caveira do Abismo: a caveira translúcida mordendo, com uma cauda de fumaça roxa; no poço, gira devagar
 * de boca aberta enquanto anéis e riscos roxos se fecham em volta dela, e no esmagamento cai e some.
 */
public class VoidSkullRenderer extends SpellBeastRenderer<VoidSkullEntity>
{
    static final float[] DEEP = EnergyShapes.rgb(0x6A2AA8), GLOW = EnergyShapes.rgb(0xC060FF), PALE = EnergyShapes.rgb(0xFFD8FF);
    private final VoidSkullModel<VoidSkullEntity> skull;

    public VoidSkullRenderer(EntityRendererProvider.Context context)
    {
        this(context, new VoidSkullModel<>(context.bakeLayer(VoidSkullModel.LAYER)));
    }

    private VoidSkullRenderer(EntityRendererProvider.Context context, VoidSkullModel<VoidSkullEntity> model)
    {
        super(context, model, "void_skull", 1.3f, 0.85f, 1.03f);
        skull = model;
    }

    @Override
    public boolean shouldRender(VoidSkullEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(VoidSkullEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        int well = e.wellAt();
        float t = well < 0 ? -1 : age - well;
        VertexConsumer vc;
        if (t < 0)
        {
            skull.bite = 0.9f;
            super.render(e, yaw, partialTick, pose, buffers, light);
            // Cauda de fumaça para trás.
            vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(-e.getYRot()));
            pose.mulPose(Axis.XP.rotationDegrees(e.getXRot()));
            Matrix4f m = pose.last().pose();
            for (int k = 0; k < 5; k++)
            {
                float z0 = -0.3f - k * 0.45f, z1 = z0 - 0.45f, r0 = 0.35f * (1 - k / 5f), r1 = 0.35f * (1 - (k + 1) / 5f);
                TideSpearRenderer.prism(vc, m, z0, z1, r0, r1, 6, age * 0.4f + k, k == 0 ? GLOW : DEEP, 0.5f * (1 - k / 5f), 0.5f * (1 - (k + 1) / 5f));
            }
            pose.popPose();
            return;
        }
        // Poço: caveira gira de boca aberta e cai no fim.
        float drop = t > WELL ? Mth.clamp((t - WELL) / 3f, 0f, 1f) : 0f;
        float fade = 1f - Mth.clamp((t - WELL) / GONE, 0f, 1f);
        if (fade > 0f)
        {
            skull.bite = t < WELL ? 0.3f : 0f;
            pose.pushPose();
            pose.translate(0, -drop * 1.2f, 0);
            pose.mulPose(Axis.YP.rotationDegrees(age * 6f));
            super.render(e, 0, partialTick, pose, buffers, light);
            pose.popPose();
        }
        vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float open = Mth.clamp(t / 5f, 0f, 1f) * fade;
        for (int k = 0; k < 3; k++)
        {
            float p = ((age * 0.05f + k / 3f) % 1f);
            float r = RADIUS * (1f - p);
            pose.pushPose();
            pose.mulPose(Axis.YP.rotation(age * 0.1f + k));
            pose.mulPose(Axis.XP.rotationDegrees(70f + k * 20f));
            RuneMark.ring(vc, pose.last().pose(), r, 0.08f + 0.06f * p, k == 0 ? PALE : GLOW, 0.6f * p * open);
            pose.popPose();
        }
        // Riscos sendo sugados para o centro.
        java.util.Random rnd = new java.util.Random(e.getId());
        Matrix4f m = pose.last().pose();
        for (int k = 0; k < 14; k++)
        {
            double a = rnd.nextDouble() * Math.PI * 2, b = (rnd.nextDouble() - 0.5) * 2;
            float p = (float) ((age * 0.07 + rnd.nextDouble()) % 1.0);
            float r0 = RADIUS * (1 - p), r1 = r0 - 0.7f;
            if (r1 < 0.2f)
                continue;
            float cx = (float) (Math.cos(a) * Math.sqrt(1 - b * b * 0.5)), cy = (float) b * 0.7f, cz = (float) (Math.sin(a) * Math.sqrt(1 - b * b * 0.5));
            TideSpearRenderer.quad(vc, m, cx * r0, cy * r0 - 0.03f, cz * r0, cx * r0, cy * r0 + 0.03f, cz * r0, cx * r1, cy * r1 + 0.03f, cz * r1,
                    cx * r1, cy * r1 - 0.03f, cz * r1, PALE, 0.6f * open * p);
        }
        pose.pushPose();
        RuneMark.disc(vc, pose.last().pose(), 1.2f + 0.3f * Mth.sin(age * 0.6f), GLOW, 0.6f * open);
        pose.popPose();
        if (t >= WELL - 1)
        {
            float slam = 1f - Mth.clamp((t - WELL) / 8f, 0f, 1f);
            pose.pushPose();
            pose.translate(0, -1.2, 0);
            RuneMark.ring(vc, pose.last().pose(), SLAM_RADIUS * (0.4f + 0.8f * (1 - slam)), 0.3f, PALE, slam);
            RuneMark.disc(vc, pose.last().pose(), SLAM_RADIUS, GLOW, 0.7f * slam);
            pose.popPose();
        }
    }
}

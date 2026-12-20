package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.SkyVortexEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

import static com.yanonami.magick.entity.SkyVortexEntity.*;

/**
 * Vórtice Celeste: funil de vento feito de faixas em espiral (cada camada gira mais rápido embaixo),
 * anéis de poeira no chão sendo sugados, meias-luas cortantes girando em volta durante a órbita, núcleo
 * claro pulsando que se contrai antes de explodir numa casca que se expande.
 */
public class SkyVortexRenderer extends EntityRenderer<SkyVortexEntity>
{
    private static final float[] DEEP = EnergyShapes.rgb(0x5FC8B4), WIND = EnergyShapes.rgb(0x9FF0DC), PALE = EnergyShapes.rgb(0xF4FFFC);
    private static final int LAYERS = 14;

    public SkyVortexRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(SkyVortexEntity vortex, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    @Override
    public void render(SkyVortexEntity vortex, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = vortex.tickCount + partialTick;
        float form = ease(age / FORM), charge = Mth.clamp((age - (BURST - 12)) / 12f, 0f, 1f);
        float alive = age < BURST ? form * (1f - charge * 0.6f) : 0f;
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f base = pose.last().pose();

        if (alive > 0f)
        {
            // Funil: camadas de faixas em espiral.
            for (int j = 0; j < LAYERS; j++)
            {
                float h0 = j * 0.5f, h1 = h0 + 0.5f;
                float r0 = (0.5f + h0 * 0.55f + 0.3f * Mth.sin(age * 0.2f + j)) * alive, r1 = (0.5f + h1 * 0.55f + 0.3f * Mth.sin(age * 0.2f + j + 1)) * alive;
                float spin = age * (0.55f - j * 0.025f);
                for (int arm = 0; arm < 3; arm++)
                {
                    float a0 = spin + arm * Mth.TWO_PI / 3 + j * 0.35f;
                    int seg = 7;
                    for (int s = 0; s < seg; s++)
                    {
                        float t0 = a0 + s * 0.28f, t1 = a0 + (s + 1) * 0.28f;
                        float fade = (1f - s / (float) seg) * alive * (0.35f + 0.25f * (j % 2));
                        float[] c = s == 0 ? PALE : j % 3 == 0 ? DEEP : WIND;
                        TideSpearRenderer.quad(vc, base, Mth.cos(t0) * r0, h0, Mth.sin(t0) * r0, Mth.cos(t1) * r0, h0, Mth.sin(t1) * r0,
                                Mth.cos(t1 + 0.12f) * r1, h1, Mth.sin(t1 + 0.12f) * r1, Mth.cos(t0 + 0.12f) * r1, h1, Mth.sin(t0 + 0.12f) * r1, c, fade);
                    }
                }
            }
            // Anéis de poeira no chão encolhendo (sugados).
            for (int k = 0; k < 4; k++)
            {
                float p = ((age * 0.04f + k * 0.25f) % 1f);
                float r = PULL_RADIUS * (1f - p) * form;
                pose.pushPose();
                pose.translate(0, 0.05 + k * 0.01, 0);
                RuneMark.ring(vc, pose.last().pose(), r, 0.12f + 0.15f * p, WIND, 0.35f * p * (age >= PULL ? 1f : form));
                pose.popPose();
            }
            // Meias-luas cortantes girando em volta durante a órbita.
            if (age >= ORBIT)
            {
                float on = Mth.clamp((age - ORBIT) / 6f, 0f, 1f);
                for (int b = 0; b < 4; b++)
                {
                    pose.pushPose();
                    pose.translate(0, 1.3f + b * 0.6f, 0);
                    pose.mulPose(Axis.YP.rotation(-age * 0.45f - b * Mth.HALF_PI));
                    pose.translate(3.0f, 0, 0);
                    pose.mulPose(Axis.ZP.rotationDegrees(25f * (b % 2 == 0 ? 1 : -1)));
                    crescentArc(vc, pose.last().pose(), 0.9f, 0.25f, PALE, WIND, 0.7f * on * alive);
                    pose.popPose();
                }
            }
            // Núcleo: pulsa e encolhe antes de explodir.
            float core = (0.6f + 0.15f * Mth.sin(age * 0.8f)) * (1f - charge * 0.6f) * form + charge * 0.3f;
            pose.pushPose();
            pose.translate(0, 1.6, 0);
            pose.mulPose(Axis.YP.rotation(age * 0.3f));
            for (int k = 0; k < 3; k++)
            {
                pose.mulPose(Axis.XP.rotationDegrees(60));
                RuneMark.ring(vc, pose.last().pose(), core * 1.1f, 0.06f, PALE, 0.8f * form);
            }
            RuneMark.disc(vc, pose.last().pose(), core * 1.6f, PALE, (0.6f + charge * 0.4f) * form);
            pose.popPose();
        }

        // Explosão: casca de vento e anel no chão se expandindo.
        float since = age - BURST;
        if (since >= 0 && since < LIFE - BURST)
        {
            float p = since / (LIFE - BURST), a = 1f - p;
            float r = 1f + ease(p * 1.6f) * 8f;
            pose.pushPose();
            pose.translate(0, 1.6, 0);
            for (int k = 0; k < 6; k++)
            {
                pose.pushPose();
                pose.mulPose(Axis.YP.rotationDegrees(k * 30f + age * 4f));
                pose.mulPose(Axis.XP.rotationDegrees(90));
                RuneMark.ring(vc, pose.last().pose(), r, 0.25f * a + 0.05f, k % 2 == 0 ? PALE : WIND, 0.6f * a);
                pose.popPose();
            }
            RuneMark.ring(vc, pose.last().pose(), r, 0.3f, PALE, 0.8f * a);
            RuneMark.disc(vc, pose.last().pose(), 3.5f * (1f - p), PALE, a);
            pose.popPose();
            pose.pushPose();
            pose.translate(0, 0.06, 0);
            RuneMark.ring(vc, pose.last().pose(), r * 1.2f, 0.5f * a, WIND, 0.7f * a);
            pose.popPose();
        }
        super.render(vortex, yaw, partialTick, pose, buffers, light);
    }

    /** Meia-lua no plano XZ (borda de fora em +Z). */
    private static void crescentArc(VertexConsumer vc, Matrix4f m, float r, float w, float[] out, float[] in, float a)
    {
        int n = 12;
        float span = 1.2f;
        for (int i = 0; i < n; i++)
        {
            float t0 = -span + 2 * span * i / n, t1 = -span + 2 * span * (i + 1) / n;
            float th0 = w * Mth.cos(t0 / span * Mth.HALF_PI), th1 = w * Mth.cos(t1 / span * Mth.HALF_PI);
            vc.vertex(m, Mth.sin(t0) * (r - th0), 0, Mth.cos(t0) * (r - th0) - r).color(in[0], in[1], in[2], a * 0.4f).endVertex();
            vc.vertex(m, Mth.sin(t0) * r, 0, Mth.cos(t0) * r - r).color(out[0], out[1], out[2], a).endVertex();
            vc.vertex(m, Mth.sin(t1) * r, 0, Mth.cos(t1) * r - r).color(out[0], out[1], out[2], a).endVertex();
            vc.vertex(m, Mth.sin(t1) * (r - th1), 0, Mth.cos(t1) * (r - th1) - r).color(in[0], in[1], in[2], a * 0.4f).endVertex();
        }
    }

    @Override
    public ResourceLocation getTextureLocation(SkyVortexEntity vortex)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

/**
 * Marca de runas no chão (onde uma magia vai cair): anéis, estrela de seis pontas girando, runas entre os
 * anéis, um anel que se fecha até o centro conforme o impacto chega, brilho no meio e um feixe fino subindo.
 * Desenhada em {@link MagickRenderTypes#ENERGY} no plano y = 0 da pose.
 */
public final class RuneMark
{
    private RuneMark() {}

    /** appear 0..1 (surgindo), urgency 0..1 (quanto falta para o impacto: 1 = agora). */
    public static void draw(VertexConsumer vc, Matrix4f m, float radius, float age, float appear, float urgency,
                            float[] deep, float[] mid, float[] bright)
    {
        float pulse = 0.75f + 0.25f * Mth.sin(age * (0.3f + 0.5f * urgency));
        float a = appear * pulse, r = radius * appear;
        float spin = age * (0.03f + 0.08f * urgency);
        ring(vc, m, r, 0.22f, deep, 0.6f * a);
        ring(vc, m, r - 0.35f, 0.08f, bright, 0.8f * a);
        ring(vc, m, r * 0.62f, 0.1f, mid, 0.7f * a);
        ring(vc, m, radius * (1f - 0.85f * Mth.clamp(urgency, 0f, 1f)), 0.14f, bright, 0.9f * appear);
        triangle(vc, m, r * 0.62f, spin, mid, 0.75f * a);
        triangle(vc, m, r * 0.62f, -spin + Mth.PI, mid, 0.75f * a);
        for (int i = 0; i < 12; i++)
        {
            float t = -spin * 0.7f + i * Mth.TWO_PI / 12;
            float r0 = r * 0.72f, r1 = r - 0.6f * appear;
            bar(vc, m, Mth.cos(t) * r0, Mth.sin(t) * r0, Mth.cos(t) * r1, Mth.sin(t) * r1, 0.07f, bright, 0.8f * a);
            float tb = t + 0.13f;
            bar(vc, m, Mth.cos(t) * r1, Mth.sin(t) * r1, Mth.cos(tb) * r1, Mth.sin(tb) * r1, 0.07f, bright, 0.8f * a);
        }
        disc(vc, m, 0.8f + 0.3f * pulse, mid, 0.5f * a);
        float beam = 0.05f + 0.06f * urgency;
        for (int k = 0; k < 2; k++)
        {
            float bx = k == 0 ? beam : 0, bz = k == 0 ? 0 : beam;
            vc.vertex(m, -bx, 0, -bz).color(bright[0], bright[1], bright[2], 0.7f * a).endVertex();
            vc.vertex(m, bx, 0, bz).color(bright[0], bright[1], bright[2], 0.7f * a).endVertex();
            vc.vertex(m, bx, 6, bz).color(bright[0], bright[1], bright[2], 0f).endVertex();
            vc.vertex(m, -bx, 6, -bz).color(bright[0], bright[1], bright[2], 0f).endVertex();
        }
    }

    public static void ring(VertexConsumer vc, Matrix4f m, float r, float w, float[] c, float a)
    {
        int n = 48;
        for (int i = 0; i < n; i++)
        {
            float t0 = i * Mth.TWO_PI / n, t1 = (i + 1) * Mth.TWO_PI / n;
            vc.vertex(m, Mth.cos(t0) * (r - w), 0, Mth.sin(t0) * (r - w)).color(c[0], c[1], c[2], a).endVertex();
            vc.vertex(m, Mth.cos(t0) * (r + w), 0, Mth.sin(t0) * (r + w)).color(c[0], c[1], c[2], a).endVertex();
            vc.vertex(m, Mth.cos(t1) * (r + w), 0, Mth.sin(t1) * (r + w)).color(c[0], c[1], c[2], a).endVertex();
            vc.vertex(m, Mth.cos(t1) * (r - w), 0, Mth.sin(t1) * (r - w)).color(c[0], c[1], c[2], a).endVertex();
        }
    }

    private static void triangle(VertexConsumer vc, Matrix4f m, float r, float rot, float[] c, float a)
    {
        for (int i = 0; i < 3; i++)
        {
            float t0 = rot + i * Mth.TWO_PI / 3, t1 = rot + (i + 1) * Mth.TWO_PI / 3;
            bar(vc, m, Mth.cos(t0) * r, Mth.sin(t0) * r, Mth.cos(t1) * r, Mth.sin(t1) * r, 0.08f, c, a);
        }
    }

    public static void bar(VertexConsumer vc, Matrix4f m, float x0, float z0, float x1, float z1, float w, float[] c, float a)
    {
        float len = Mth.sqrt((x1 - x0) * (x1 - x0) + (z1 - z0) * (z1 - z0));
        if (len < 1e-4f)
            return;
        float nx = -(z1 - z0) / len * w, nz = (x1 - x0) / len * w;
        vc.vertex(m, x0 - nx, 0, z0 - nz).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x0 + nx, 0, z0 + nz).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x1 + nx, 0, z1 + nz).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x1 - nx, 0, z1 - nz).color(c[0], c[1], c[2], a).endVertex();
    }

    public static void disc(VertexConsumer vc, Matrix4f m, float r, float[] c, float a)
    {
        int n = 24;
        for (int i = 0; i < n; i++)
        {
            float t0 = i * Mth.TWO_PI / n, t1 = (i + 1) * Mth.TWO_PI / n;
            vc.vertex(m, 0, 0, 0).color(c[0], c[1], c[2], a).endVertex();
            vc.vertex(m, Mth.cos(t0) * r, 0, Mth.sin(t0) * r).color(c[0], c[1], c[2], 0f).endVertex();
            vc.vertex(m, Mth.cos(t1) * r, 0, Mth.sin(t1) * r).color(c[0], c[1], c[2], 0f).endVertex();
            vc.vertex(m, 0, 0, 0).color(c[0], c[1], c[2], a).endVertex();
        }
    }
}

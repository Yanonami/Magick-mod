package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

/** Formas de energia (só cor, aditivas: {@link MagickRenderTypes#ENERGY}) no plano XY do PoseStack atual. */
public final class EnergyShapes
{
    private EnergyShapes() {}

    public static float[] rgb(int color)
    {
        return new float[]{(color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f};
    }

    /** Disco cheio de raio r. */
    public static void disc(VertexConsumer vc, Matrix4f m, float r, float[] c, float alpha)
    {
        int segments = 16;
        for (int k = 0; k < segments; k++)
        {
            float a0 = k * Mth.TWO_PI / segments, a1 = (k + 1) * Mth.TWO_PI / segments;
            vertex(vc, m, 0, 0, c, alpha);
            vertex(vc, m, Mth.cos(a0) * r, Mth.sin(a0) * r, c, alpha);
            vertex(vc, m, Mth.cos(a1) * r, Mth.sin(a1) * r, c, alpha);
            vertex(vc, m, 0, 0, c, alpha);
        }
    }

    /** Anel de raio r e espessura w. */
    public static void ring(VertexConsumer vc, Matrix4f m, float r, float w, float[] c, float alpha)
    {
        int segments = 20;
        float in = Math.max(0, r - w / 2), out = r + w / 2;
        for (int k = 0; k < segments; k++)
        {
            float a0 = k * Mth.TWO_PI / segments, a1 = (k + 1) * Mth.TWO_PI / segments;
            vertex(vc, m, Mth.cos(a0) * in, Mth.sin(a0) * in, c, alpha);
            vertex(vc, m, Mth.cos(a0) * out, Mth.sin(a0) * out, c, alpha);
            vertex(vc, m, Mth.cos(a1) * out, Mth.sin(a1) * out, c, alpha);
            vertex(vc, m, Mth.cos(a1) * in, Mth.sin(a1) * in, c, alpha);
        }
    }

    private static void vertex(VertexConsumer vc, Matrix4f m, float x, float y, float[] c, float alpha)
    {
        vc.vertex(m, x, y, 0).color(c[0], c[1], c[2], alpha).endVertex();
    }
}

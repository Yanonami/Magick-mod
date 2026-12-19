package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/** Esfera de água translúcida e ondulante (textura de água do Minecraft, tingida de azul). */
public final class WaterSphere
{
    private static final int RINGS = 8, SEGMENTS = 12;
    private static final float R = 0.25f, G = 0.55f, B = 1f;

    private WaterSphere() {}

    public static RenderType renderType()
    {
        return RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS);
    }

    /**
     * Esfera de raio "radius" centrada na origem. "wobble" (0..1) deforma a superfície em ondas
     * que andam com "time"; alpha é a transparência.
     */
    public static void draw(PoseStack pose, MultiBufferSource buffers, float radius, float time, float wobble, float alpha, int light)
    {
        VertexConsumer vc = buffers.getBuffer(renderType());
        TextureAtlasSprite sprite = BoxDrawer.sprite("block/water_still");
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        for (int i = 0; i < RINGS; i++)
        {
            float t0 = i * Mth.PI / RINGS, t1 = (i + 1) * Mth.PI / RINGS;
            for (int j = 0; j < SEGMENTS; j++)
            {
                float p0 = j * Mth.TWO_PI / SEGMENTS, p1 = (j + 1) * Mth.TWO_PI / SEGMENTS;
                float u0 = Mth.lerp(j / (float) SEGMENTS, sprite.getU0(), sprite.getU1());
                float u1 = Mth.lerp((j + 1) / (float) SEGMENTS, sprite.getU0(), sprite.getU1());
                float v0 = Mth.lerp(i / (float) RINGS, sprite.getV0(), sprite.getV1());
                float v1 = Mth.lerp((i + 1) / (float) RINGS, sprite.getV0(), sprite.getV1());
                point(vc, m, n, t0, p0, radius, time, wobble, u0, v0, alpha, light);
                point(vc, m, n, t1, p0, radius, time, wobble, u0, v1, alpha, light);
                point(vc, m, n, t1, p1, radius, time, wobble, u1, v1, alpha, light);
                point(vc, m, n, t0, p1, radius, time, wobble, u1, v0, alpha, light);
            }
        }
    }

    private static void point(VertexConsumer vc, Matrix4f m, Matrix3f n, float theta, float phi, float radius,
                              float time, float wobble, float u, float v, float alpha, int light)
    {
        float nx = Mth.sin(theta) * Mth.cos(phi), ny = Mth.cos(theta), nz = Mth.sin(theta) * Mth.sin(phi);
        float r = radius * (1f + wobble * 0.12f * Mth.sin(time * 0.35f + theta * 3f + phi * 2f));
        // Os polos ficam um pouco mais claros: parece reflexo.
        float light01 = 0.85f + 0.15f * ny;
        vc.vertex(m, nx * r, ny * r, nz * r).color(R * light01, G * light01, B, alpha).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(n, nx, ny, nz).endVertex();
    }
}

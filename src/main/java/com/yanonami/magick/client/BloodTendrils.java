package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Tentáculos de sangue (magias de Morte): tubo sólido com textura de carne (bloco de verruga do Nether
 * tingido de vermelho-sangue) que sai do chão em base, curva para cima (bendUp) e vai até tip,
 * serpenteando de leve; afina até uma ponta com espinho. Também as cores de sangue para os efeitos.
 */
public final class BloodTendrils
{
    public static final ResourceLocation FLESH = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/nether_wart_block.png");
    public static final float[] TINT = {0.9f, 0.22f, 0.22f}, DARK_TINT = {0.55f, 0.08f, 0.1f};
    public static final float[] DEEP = EnergyShapes.rgb(0x6A0010), BLOOD = EnergyShapes.rgb(0xD01828), BRIGHT = EnergyShapes.rgb(0xFF6A5A);

    private BloodTendrils() {}

    public static RenderType type()
    {
        return SolidShapes.solid(FLESH);
    }

    /** Pontos do tentáculo (n + 1), de base até tip. */
    public static List<Vec3> points(Vec3 base, Vec3 tip, Vec3 bendUp, float phase, float wobble, int n)
    {
        List<Vec3> pts = new ArrayList<>();
        Vec3 ctrl = base.add(bendUp);
        Vec3 along = tip.subtract(base);
        Vec3 side = along.cross(new Vec3(0, 1, 0));
        if (side.lengthSqr() < 1e-4)
            side = new Vec3(1, 0, 0);
        side = side.normalize();
        Vec3 side2 = along.cross(side).normalize();
        double len = along.length();
        for (int i = 0; i <= n; i++)
        {
            float t = i / (float) n;
            Vec3 a = base.scale((1 - t) * (1 - t)).add(ctrl.scale(2 * t * (1 - t))).add(tip.scale(t * t));
            double w = Mth.sin(t * 9f + phase) * wobble * t * (1 - t) * len * 0.35;
            double w2 = Mth.cos(t * 7f + phase * 1.3f) * wobble * t * (1 - t) * len * 0.25;
            pts.add(a.add(side.scale(w)).add(side2.scale(w2)));
        }
        return pts;
    }

    /** Desenha um tentáculo de raio r na base. */
    public static void draw(VertexConsumer vc, PoseStack pose, Vec3 base, Vec3 tip, Vec3 bendUp, float r, float phase, float wobble, int light, boolean dark)
    {
        int n = 16;
        List<Vec3> pts = points(base, tip, bendUp, phase, wobble, n);
        float[] radii = new float[n + 1];
        for (int i = 0; i <= n; i++)
        {
            float t = i / (float) n;
            radii[i] = Math.max(0.02f, r * (1f - t * 0.8f) * (1f + 0.12f * Mth.sin(t * 20f + phase * 2f)));
        }
        SolidShapes.tube(vc, pose.last(), pts, radii, 7, light, dark ? DARK_TINT : TINT, 0.6f);
        Vec3 end = pts.get(n), dir = end.subtract(pts.get(n - 1));
        if (dir.lengthSqr() > 1e-6)
            SolidShapes.cone(vc, pose.last(), end, dir.normalize(), radii[n] * 1.6f, r * 1.6f, light, DARK_TINT);
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Raios em zigue-zague (em {@link MagickRenderTypes#ENERGY}): o caminho de a até b é quebrado por
 * deslocamento do ponto médio com uma semente (mude a semente a cada 1-2 ticks para o raio "tremer");
 * cada trecho é desenhado como duas fitas cruzadas (visíveis de qualquer ângulo), um halo largo e
 * fraco e um miolo fino e branco; galhos menores saem de pontos ao acaso.
 */
public final class Bolts
{
    public static final float[] CORE = {1f, 1f, 0.94f};

    private Bolts() {}

    /** Pontos do caminho (2^depth + 1 pontos), desviados até jitter vezes o comprimento de cada trecho. */
    public static List<Vec3> path(Vec3 a, Vec3 b, long seed, int depth, float jitter)
    {
        Random r = new Random(seed);
        List<Vec3> pts = new ArrayList<>();
        pts.add(a);
        pts.add(b);
        for (int d = 0; d < depth; d++)
        {
            List<Vec3> next = new ArrayList<>();
            for (int i = 0; i < pts.size() - 1; i++)
            {
                Vec3 p = pts.get(i), q = pts.get(i + 1);
                double len = p.distanceTo(q);
                Vec3 mid = p.add(q).scale(0.5).add((r.nextDouble() - 0.5) * 2 * len * jitter,
                        (r.nextDouble() - 0.5) * 2 * len * jitter, (r.nextDouble() - 0.5) * 2 * len * jitter);
                next.add(p);
                next.add(mid);
            }
            next.add(pts.get(pts.size() - 1));
            pts = next;
        }
        return pts;
    }

    /** Raio completo com halo da cor glow; width é a largura do miolo; branches galhos (0 = nenhum). */
    public static void bolt(VertexConsumer vc, Matrix4f m, Vec3 a, Vec3 b, long seed, float width, float[] glow, float alpha, int branches)
    {
        int depth = a.distanceTo(b) > 6 ? 5 : 4;
        List<Vec3> pts = path(a, b, seed, depth, 0.22f);
        strip(vc, m, pts, width * 4.5f, glow, alpha * 0.35f);
        strip(vc, m, pts, width * 2f, glow, alpha * 0.7f);
        strip(vc, m, pts, width, CORE, alpha);
        Random r = new Random(seed * 31 + 7);
        for (int k = 0; k < branches; k++)
        {
            Vec3 from = pts.get(1 + r.nextInt(pts.size() - 2));
            double len = a.distanceTo(b) * (0.15 + r.nextDouble() * 0.2);
            Vec3 dir = b.subtract(a).normalize().add((r.nextDouble() - 0.5) * 1.6, (r.nextDouble() - 0.5) * 1.6, (r.nextDouble() - 0.5) * 1.6)
                    .normalize();
            List<Vec3> br = path(from, from.add(dir.scale(len)), seed + k * 101, 3, 0.25f);
            strip(vc, m, br, width * 2.2f, glow, alpha * 0.45f);
            strip(vc, m, br, width * 0.6f, CORE, alpha * 0.8f);
        }
    }

    /** Fitas cruzadas ao longo dos pontos. */
    public static void strip(VertexConsumer vc, Matrix4f m, List<Vec3> pts, float width, float[] c, float a)
    {
        for (int i = 0; i < pts.size() - 1; i++)
        {
            Vec3 p = pts.get(i), q = pts.get(i + 1), d = q.subtract(p);
            if (d.lengthSqr() < 1e-6)
                continue;
            Vec3 up = Math.abs(d.normalize().y) > 0.9 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);
            Vec3 s1 = d.cross(up).normalize().scale(width / 2), s2 = d.cross(s1).normalize().scale(width / 2);
            ribbon(vc, m, p, q, s1, c, a);
            ribbon(vc, m, p, q, s2, c, a);
        }
    }

    private static void ribbon(VertexConsumer vc, Matrix4f m, Vec3 p, Vec3 q, Vec3 s, float[] c, float a)
    {
        v(vc, m, p.subtract(s), c, a);
        v(vc, m, p.add(s), c, a);
        v(vc, m, q.add(s), c, a);
        v(vc, m, q.subtract(s), c, a);
    }

    private static void v(VertexConsumer vc, Matrix4f m, Vec3 p, float[] c, float a)
    {
        vc.vertex(m, (float) p.x, (float) p.y, (float) p.z).color(c[0], c[1], c[2], a).endVertex();
    }
}

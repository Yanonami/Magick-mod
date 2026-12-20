package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.List;

/**
 * Formas sólidas (com textura, luz e sombra) para magias feitas de coisas "de verdade" (madeira, pedra,
 * folhas): tubos ao longo de pontos, cones, cubos e folhas. Usa texturas de bloco do próprio jogo,
 * ligadas direto (sem atlas), nos tipos de render de entidade.
 */
public final class SolidShapes
{
    public static final ResourceLocation BARK = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/dark_oak_log.png"),
            VINE = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/moss_block.png"),
            MOSSY_STONE = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/mossy_cobblestone.png"),
            MOSS = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/moss_block.png"),
            LEAVES = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/azalea_leaves.png"),
            FLOWERING = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/flowering_azalea_leaves.png");

    private SolidShapes() {}

    public static RenderType solid(ResourceLocation texture)
    {
        return RenderType.entitySolid(texture);
    }

    public static RenderType cutout(ResourceLocation texture)
    {
        return RenderType.entityCutoutNoCull(texture);
    }

    /** Tubo ao longo dos pontos, com um raio por ponto; v segue o comprimento (vScale voltas de textura por bloco). */
    public static void tube(VertexConsumer vc, PoseStack.Pose pose, List<Vec3> pts, float[] radii, int sides, int light, float[] tint, float vScale)
    {
        int n = pts.size();
        if (n < 2)
            return;
        Vec3[][] off = new Vec3[n][sides];
        Vec3 prevRight = null;
        for (int i = 0; i < n; i++)
        {
            Vec3 d = pts.get(Math.min(n - 1, i + 1)).subtract(pts.get(Math.max(0, i - 1)));
            if (d.lengthSqr() < 1e-8)
                d = new Vec3(0, 1, 0);
            d = d.normalize();
            Vec3 right = prevRight != null ? prevRight.subtract(d.scale(prevRight.dot(d))) : d.cross(Math.abs(d.y) > 0.9 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0));
            if (right.lengthSqr() < 1e-8)
                right = d.cross(new Vec3(0, 0, 1));
            right = right.normalize();
            prevRight = right;
            Vec3 up = right.cross(d).normalize();
            for (int k = 0; k < sides; k++)
            {
                double t = k * Math.PI * 2 / sides;
                off[i][k] = right.scale(Math.cos(t)).add(up.scale(Math.sin(t)));
            }
        }
        float v = 0;
        for (int i = 0; i < n - 1; i++)
        {
            Vec3 a = pts.get(i), b = pts.get(i + 1);
            float v1 = v + (float) a.distanceTo(b) * vScale;
            for (int k = 0; k < sides; k++)
            {
                int k1 = (k + 1) % sides;
                float u0 = k / (float) sides, u1 = (k + 1) / (float) sides;
                vert(vc, pose, a.add(off[i][k].scale(radii[i])), off[i][k], u0, v, light, tint);
                vert(vc, pose, b.add(off[i + 1][k].scale(radii[i + 1])), off[i + 1][k], u0, v1, light, tint);
                vert(vc, pose, b.add(off[i + 1][k1].scale(radii[i + 1])), off[i + 1][k1], u1, v1, light, tint);
                vert(vc, pose, a.add(off[i][k1].scale(radii[i])), off[i][k1], u1, v, light, tint);
            }
            v = v1;
        }
    }

    /** Cone (espinho, chifre) de base em base, apontando para dir, com raio r e altura h. */
    public static void cone(VertexConsumer vc, PoseStack.Pose pose, Vec3 base, Vec3 dir, float r, float h, int light, float[] tint)
    {
        if (h <= 0.01f)
            return;
        tube(vc, pose, List.of(base, base.add(dir.normalize().scale(h))), new float[] {r, 0.001f}, 5, light, tint, 1f);
    }

    /** Cubo unitário (-0.5..0.5), textura inteira em cada face; posicione com a pose. */
    public static void cube(VertexConsumer vc, PoseStack.Pose pose, int light, float[] tint)
    {
        float[][] faces = {
                {0, 1, 0}, {0, -1, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}};
        for (float[] f : faces)
        {
            Vec3 n = new Vec3(f[0], f[1], f[2]);
            Vec3 a = Math.abs(n.y) > 0.5 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);
            Vec3 b = n.cross(a);
            Vec3 c = n.scale(0.5);
            Vec3 p0 = c.add(a.scale(-0.5)).add(b.scale(-0.5)), p1 = c.add(a.scale(0.5)).add(b.scale(-0.5)),
                    p2 = c.add(a.scale(0.5)).add(b.scale(0.5)), p3 = c.add(a.scale(-0.5)).add(b.scale(0.5));
            vert(vc, pose, p0, n, 0, 1, light, tint);
            vert(vc, pose, p1, n, 1, 1, light, tint);
            vert(vc, pose, p2, n, 1, 0, light, tint);
            vert(vc, pose, p3, n, 0, 0, light, tint);
        }
    }

    /** Folha: quadrado com a textura inteira, centrado em c, no plano (a, b) (já com o tamanho). Use um tipo cutout sem culling. */
    public static void leaf(VertexConsumer vc, PoseStack.Pose pose, Vec3 c, Vec3 a, Vec3 b, int light, float[] tint)
    {
        Vec3 n = a.cross(b).normalize();
        vert(vc, pose, c.subtract(a).subtract(b), n, 0, 1, light, tint);
        vert(vc, pose, c.add(a).subtract(b), n, 1, 1, light, tint);
        vert(vc, pose, c.add(a).add(b), n, 1, 0, light, tint);
        vert(vc, pose, c.subtract(a).add(b), n, 0, 0, light, tint);
    }

    private static void vert(VertexConsumer vc, PoseStack.Pose pose, Vec3 p, Vec3 n, float u, float v, int light, float[] tint)
    {
        Matrix4f m = pose.pose();
        Matrix3f nm = pose.normal();
        Vector3f nn = nm.transform(new Vector3f((float) n.x, (float) n.y, (float) n.z));
        vc.vertex(m, (float) p.x, (float) p.y, (float) p.z).color(tint[0], tint[1], tint[2], 1f).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(nn.x(), nn.y(), nn.z()).endVertex();
    }
}

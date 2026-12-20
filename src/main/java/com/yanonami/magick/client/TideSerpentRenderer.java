package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.TideSerpentEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

import static com.yanonami.magick.client.TideSpearRenderer.*;

/**
 * Serpente das Marés: corpo em tubo d'água seguindo o rastro da cabeça (casca translúcida e miolo de
 * espuma, afinando até a cauda, com anéis claros correndo da cabeça para trás) e uma cabeça 3D com
 * focinho, mandíbula que abre e fecha, chifres-barbatana para trás e olhos brilhantes.
 */
public class TideSerpentRenderer extends EntityRenderer<TideSerpentEntity>
{
    private static final int SIDES = 8;

    public TideSerpentRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(TideSerpentEntity serpent, Frustum frustum, double x, double y, double z)
    {
        return true;                                                                      // o corpo passa da caixa da cabeça
    }

    @Override
    public void render(TideSerpentEntity serpent, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = serpent.tickCount + partialTick;
        Vec3 head = new Vec3(Mth.lerp(partialTick, serpent.xo, serpent.getX()), Mth.lerp(partialTick, serpent.yo, serpent.getY()),
                Mth.lerp(partialTick, serpent.zo, serpent.getZ()));
        List<Vec3> pts = new ArrayList<>();
        pts.add(Vec3.ZERO);
        for (int i = 1; i < serpent.trail.size(); i++)
            pts.add(serpent.trail.get(i).subtract(head));
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        if (pts.size() >= 2)
        {
            body(vc, m, pts, age, 1f, WATER, 0.32f);
            body(vc, m, pts, age, 0.45f, FOAM, 0.6f);
        }

        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp(partialTick, serpent.yRotO, serpent.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(-Mth.lerp(partialTick, serpent.xRotO, serpent.getXRot())));
        float grow = Math.min(1f, age / 5f);
        pose.scale(grow, grow, grow);
        head(vc, pose.last().pose(), age);
        pose.popPose();
        super.render(serpent, yaw, partialTick, pose, buffers, light);
    }

    private static float radius(int i, int n)
    {
        float t = i / (float) Math.max(1, n - 1);
        return 0.42f * (1f - t * 0.85f);
    }

    /** Tubo ao longo dos pontos (cabeça no índice 0). */
    private static void body(VertexConsumer vc, Matrix4f m, List<Vec3> pts, float age, float scale, float[] base, float alpha)
    {
        int n = pts.size();
        Vec3[][] rings = new Vec3[n][SIDES];
        for (int i = 0; i < n; i++)
        {
            Vec3 a = pts.get(Math.max(0, i - 1)), b = pts.get(Math.min(n - 1, i + 1));
            Vec3 d = a.subtract(b);
            if (d.lengthSqr() < 1e-6)
                d = new Vec3(0, 0, 1);
            d = d.normalize();
            Vec3 right = d.cross(new Vec3(0, 1, 0));
            if (right.lengthSqr() < 1e-4)
                right = new Vec3(1, 0, 0);
            right = right.normalize();
            Vec3 up = right.cross(d).normalize();
            float r = radius(i, n) * scale * (1f + 0.12f * Mth.sin(i * 0.9f - age * 0.6f));
            for (int k = 0; k < SIDES; k++)
            {
                float t = k * Mth.TWO_PI / SIDES;
                rings[i][k] = pts.get(i).add(right.scale(Mth.cos(t) * r)).add(up.scale(Mth.sin(t) * r));
            }
        }
        for (int i = 0; i < n - 1; i++)
        {
            float fade0 = alpha * (1f - i / (float) n), fade1 = alpha * (1f - (i + 1) / (float) n);
            // Anéis de espuma correndo para trás.
            float band = Mth.sin(i * 0.8f - age * 0.7f);
            float[] c = band > 0.85f ? FOAM : base;
            float boost = band > 0.85f ? 1.4f : 1f;
            for (int k = 0; k < SIDES; k++)
            {
                Vec3 p0 = rings[i][k], p1 = rings[i][(k + 1) % SIDES], p2 = rings[i + 1][(k + 1) % SIDES], p3 = rings[i + 1][k];
                vc.vertex(m, (float) p0.x, (float) p0.y, (float) p0.z).color(c[0], c[1], c[2], Math.min(1f, fade0 * boost)).endVertex();
                vc.vertex(m, (float) p1.x, (float) p1.y, (float) p1.z).color(c[0], c[1], c[2], Math.min(1f, fade0 * boost)).endVertex();
                vc.vertex(m, (float) p2.x, (float) p2.y, (float) p2.z).color(c[0], c[1], c[2], Math.min(1f, fade1 * boost)).endVertex();
                vc.vertex(m, (float) p3.x, (float) p3.y, (float) p3.z).color(c[0], c[1], c[2], Math.min(1f, fade1 * boost)).endVertex();
            }
        }
    }

    /** Cabeça apontando para +Z, na origem. */
    private static void head(VertexConsumer vc, Matrix4f m, float age)
    {
        float bite = Math.max(0f, Mth.sin(age * 0.45f)) * 0.35f;
        // Crânio: do pescoço (raio do corpo) ao focinho.
        prism(vc, m, -0.3f, 0.25f, 0.42f, 0.44f, 8, 0, WATER, 0.4f, 0.4f);
        prism(vc, m, 0.25f, 0.95f, 0.44f, 0.12f, 8, 0, WATER, 0.45f, 0.45f);
        prism(vc, m, -0.3f, 0.85f, 0.2f, 0.06f, 6, 0, FOAM, 0.7f, 0.7f);
        // Mandíbula: cunha embaixo, abrindo em volta da dobradiça.
        float jy = -0.18f, jz = 0.15f;
        float cy = Mth.cos(bite), sy = Mth.sin(bite);
        float[][] jaw = {{-0.3f, 0f, 0f}, {0.3f, 0f, 0f}, {0.1f, -0.12f, 0.75f}, {-0.1f, -0.12f, 0.75f}};
        float[][] p = new float[4][3];
        for (int i = 0; i < 4; i++)
        {
            float y = jaw[i][1], z = jaw[i][2];
            p[i][0] = jaw[i][0];
            p[i][1] = jy + y * cy - z * sy;
            p[i][2] = jz + y * sy + z * cy;
        }
        quad(vc, m, p[0][0], p[0][1], p[0][2], p[1][0], p[1][1], p[1][2], p[2][0], p[2][1], p[2][2], p[3][0], p[3][1], p[3][2], TEAL, 0.75f);
        // Presas: duas fileiras de espuma na boca.
        for (int side = -1; side <= 1; side += 2)
            for (int k = 0; k < 3; k++)
            {
                float z = 0.35f + k * 0.18f, x = side * (0.2f - k * 0.04f);
                quad(vc, m, x - 0.03f, -0.12f, z, x + 0.03f, -0.12f, z, x, -0.28f, z + 0.04f, x, -0.28f, z + 0.04f, FOAM, 0.9f);
            }
        // Chifres-barbatana, varridos para trás, balançando.
        float sway = Mth.sin(age * 0.3f) * 0.08f;
        for (int side = -1; side <= 1; side += 2)
        {
            float x = side * 0.3f;
            quad(vc, m, x, 0.3f, 0.3f, x, 0.35f, -0.05f, x + side * (0.35f + sway), 0.75f, -0.8f, x + side * (0.35f + sway), 0.75f, -0.8f, FOAM, 0.8f);
            quad(vc, m, x * 0.6f, 0.35f, 0.1f, x * 0.6f, 0.4f, -0.25f, x * 0.8f + side * sway, 0.85f, -0.95f, x * 0.8f + side * sway, 0.85f, -0.95f,
                    TEAL, 0.6f);
        }
        // Crista no topo.
        for (int k = 0; k < 4; k++)
        {
            float z = 0.2f - k * 0.3f, h = 0.3f - k * 0.05f + Mth.sin(age * 0.5f + k) * 0.04f;
            quad(vc, m, 0, 0.4f, z + 0.12f, 0, 0.4f, z - 0.12f, 0, 0.4f + h, z - 0.2f, 0, 0.4f + h, z - 0.2f, TEAL, 0.7f);
        }
        // Olhos.
        for (int side = -1; side <= 1; side += 2)
        {
            float x = side * 0.33f;
            quad(vc, m, x, 0.12f, 0.45f, x, 0.2f, 0.45f, x, 0.2f, 0.62f, x, 0.12f, 0.62f, FOAM, 1f);
        }
    }

    @Override
    public ResourceLocation getTextureLocation(TideSerpentEntity serpent)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

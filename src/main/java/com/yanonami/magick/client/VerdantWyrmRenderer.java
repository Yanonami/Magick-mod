package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.VerdantWyrmEntity;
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

import static com.yanonami.magick.entity.VerdantWyrmEntity.*;

/**
 * Serpe Verdejante, toda sólida: corpo de tronco escuro (curva saindo do chão até a cabeça) com vinhas
 * enroladas e folhas, cabeça de madeira (crânio, focinho, mandíbula que abre, chifres, musgo, babado de
 * folhas e olhos brilhando), raízes se espalhando pelo chão e a marca verde no ponto. As poses da cabeça
 * seguem as fases da entidade: sai, se ergue rugindo, paira, recua, despenca e afunda.
 */
public class VerdantWyrmRenderer extends EntityRenderer<VerdantWyrmEntity>
{
    private static final float[] WHITE = {1f, 1f, 1f}, GREEN = {0.75f, 1f, 0.7f}, PALE = {1f, 0.95f, 0.85f},
            GLOW = EnergyShapes.rgb(0x30D880), GOLD = EnergyShapes.rgb(0xFFE58A), DEEP = EnergyShapes.rgb(0x1E7A40);
    private static final int N = 22;

    public VerdantWyrmRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(VerdantWyrmEntity wyrm, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    @Override
    public void render(VerdantWyrmEntity wyrm, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = wyrm.tickCount + partialTick;
        heldRoots(wyrm, partialTick, age, pose, buffers, light);
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-wyrm.getYRot()));

        // Marca no chão (no centro) e rachadura na base.
        pose.pushPose();
        pose.translate(0, 0.03, 0);
        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float markIn = ease(age / 10f) * (1f - ease((age - SINK) / 15f));
        RuneMark.draw(energy, pose.last().pose(), RADIUS, age, markIn, Mth.clamp((age - ROOTS) / (HIT - ROOTS), 0f, 1f), DEEP, GLOW, GOLD);
        pose.translate(0, 0, -BACK);
        RuneMark.ring(energy, pose.last().pose(), 1.6f * ease(age / RISE), 0.15f, GLOW, 0.7f * markIn);
        RuneMark.disc(energy, pose.last().pose(), 1.8f * ease(age / RISE), DEEP, 0.4f * markIn);
        pose.popPose();

        // Raízes no chão, saindo do centro.
        float roots = ease((age - ROOTS) / 12f) * (1f - ease((age - SINK) / 14f));
        if (roots > 0f)
        {
            VertexConsumer bark = buffers.getBuffer(SolidShapes.solid(SolidShapes.BARK));
            for (int r = 0; r < 10; r++)
            {
                double a = r * Math.PI * 2 / 10 + 0.3;
                List<Vec3> pts = new ArrayList<>();
                float[] radii = new float[7];
                for (int i = 0; i < 7; i++)
                {
                    float t = i / 6f * roots;
                    double d = 0.6 + t * (RADIUS - 0.8);
                    double bend = Math.sin(t * 5 + r) * 0.5;
                    pts.add(new Vec3(Math.cos(a) * d - Math.sin(a) * bend, 0.06 + Math.sin(t * 7 + r) * 0.06, Math.sin(a) * d + Math.cos(a) * bend));
                    radii[i] = 0.16f * (1f - i / 7f) + 0.02f;
                }
                SolidShapes.tube(bark, pose.last(), pts, radii, 5, light, PALE, 1f);
            }
        }

        // Pose da cabeça pelas fases.
        Vec3 head;
        float pitch, jaw;
        Vec3 hidden = new Vec3(0, -2, -BACK), up = new Vec3(0, 7, -2.5), rear = new Vec3(0, 8.5, -4.2), down = new Vec3(0, 1.0, 0.3);
        if (age < RISE)
        {
            head = hidden;
            pitch = -80;
            jaw = 0;
        }
        else if (age < ROOTS)
        {
            float e = ease((age - RISE) / (ROOTS - RISE));
            head = new Vec3(0, -1, -BACK).lerp(up, e);
            pitch = Mth.lerp(e, -80f, 40f);
            jaw = 0.7f * Mth.sin(e * Mth.PI);
        }
        else if (age < REAR)
        {
            head = up.add(0, Mth.sin(age * 0.15f) * 0.3, 0);
            pitch = 40 + Mth.sin(age * 0.2f) * 5;
            jaw = 0.2f + 0.1f * Mth.sin(age * 0.3f);
        }
        else if (age < SLAM)
        {
            float e = ease((age - REAR) / (SLAM - REAR));
            head = up.lerp(rear, e);
            pitch = Mth.lerp(e, 40f, -15f);
            jaw = Mth.lerp(e, 0.2f, 0.9f);
        }
        else if (age < HIT)
        {
            float e = Mth.clamp((age - SLAM) / (HIT - SLAM), 0f, 1f);
            e = e * e;
            head = rear.lerp(down, e);
            pitch = Mth.lerp(e, -15f, 75f);
            jaw = Mth.lerp(e, 0.9f, 0f);
        }
        else
        {
            head = down;
            pitch = 75;
            jaw = 0;
        }
        float sink = ease((age - SINK) / (LIFE - SINK - 4));
        if (age >= RISE && sink < 1f)
        {
            pose.pushPose();
            pose.translate(0, -9 * sink, 0);
            body(pose, buffers, head, pitch, age, light);
            head(pose, buffers, head, pitch, jaw, light);
            pose.popPose();
        }
        pose.popPose();
        super.render(wyrm, yaw, partialTick, pose, buffers, light);
    }

    /** Raízes enroladas subindo em cada criatura presa, e uma raiz grossa pelo chão puxando até o centro. */
    private static void heldRoots(VerdantWyrmEntity wyrm, float partialTick, float age, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float grab = ease((age - ROOTS - 4) / 6f) * (1f - ease((age - HIT) / 4f));
        if (grab <= 0f)
            return;
        Vec3 center = wyrm.getPosition(partialTick);
        VertexConsumer bark = buffers.getBuffer(SolidShapes.solid(SolidShapes.BARK));
        VertexConsumer vine = buffers.getBuffer(SolidShapes.solid(SolidShapes.VINE));
        PoseStack.Pose p = pose.last();
        for (net.minecraft.world.entity.Entity e : wyrm.held())
        {
            Vec3 at = e.getPosition(partialTick).subtract(center);
            float w = e.getBbWidth() * 0.5f + 0.12f, h = e.getBbHeight() * 0.85f * grab;
            for (int s = 0; s < 3; s++)
            {
                List<Vec3> pts = new ArrayList<>();
                float[] radii = new float[13];
                for (int i = 0; i <= 12; i++)
                {
                    float t = i / 12f;
                    double a = s * Math.PI * 2 / 3 + t * 7 + age * 0.05;
                    float rr = w * (1.15f - 0.25f * t);
                    pts.add(at.add(Math.cos(a) * rr, t * h, Math.sin(a) * rr));
                    radii[i] = 0.11f * (1f - t * 0.7f);
                }
                SolidShapes.tube(s == 0 ? vine : bark, p, pts, radii, 5, light, s == 0 ? GREEN : PALE, 1f);
            }
            // Raiz de arrasto, do centro até a criatura, rente ao chão.
            List<Vec3> drag = new ArrayList<>();
            for (int i = 0; i <= 8; i++)
            {
                float t = i / 8f;
                Vec3 q = at.scale(t);
                drag.add(new Vec3(q.x, 0.08 + Math.sin(t * Math.PI) * 0.25, q.z));
            }
            SolidShapes.tube(bark, p, drag, new float[] {0.22f, 0.21f, 0.2f, 0.19f, 0.18f, 0.17f, 0.16f, 0.15f, 0.14f}, 6, light, PALE, 1f);
        }
    }

    private static Vec3 headDir(float pitch)
    {
        float p = pitch * Mth.DEG_TO_RAD;
        return new Vec3(0, -Mth.sin(p), Mth.cos(p));
    }

    private static Vec3 bezier(Vec3 a, Vec3 b, Vec3 c, Vec3 d, double t)
    {
        double u = 1 - t;
        return a.scale(u * u * u).add(b.scale(3 * u * u * t)).add(c.scale(3 * u * t * t)).add(d.scale(t * t * t));
    }

    private static void body(PoseStack pose, MultiBufferSource buffers, Vec3 head, float pitch, float age, int light)
    {
        Vec3 dir = headDir(pitch);
        Vec3 p0 = new Vec3(0, -1.5, -BACK), p1 = new Vec3(0, 3, -BACK - 1.3), p2 = head.subtract(dir.scale(3)), p3 = head.subtract(dir.scale(0.9));
        List<Vec3> pts = new ArrayList<>();
        float[] radii = new float[N + 1];
        for (int i = 0; i <= N; i++)
        {
            float t = i / (float) N;
            Vec3 p = bezier(p0, p1, p2, p3, t);
            p = p.add(Mth.sin(t * 7f + age * 0.15f) * 0.15f * t, 0, 0);
            pts.add(p);
            radii[i] = 0.95f - 0.4f * t + 0.06f * Mth.sin(t * 20f);
        }
        PoseStack.Pose ps = pose.last();
        SolidShapes.tube(buffers.getBuffer(SolidShapes.solid(SolidShapes.BARK)), ps, pts, radii, 8, light, WHITE, 0.6f);
        // Vinhas enroladas e folhas.
        VertexConsumer vine = buffers.getBuffer(SolidShapes.solid(SolidShapes.VINE));
        VertexConsumer leaves = buffers.getBuffer(SolidShapes.cutout(SolidShapes.LEAVES));
        VertexConsumer flowers = buffers.getBuffer(SolidShapes.cutout(SolidShapes.FLOWERING));
        for (int v = 0; v < 2; v++)
        {
            List<Vec3> spiral = new ArrayList<>();
            float[] vr = new float[N + 1];
            for (int i = 0; i <= N; i++)
            {
                Vec3 t = pts.get(Math.min(N, i + 1)).subtract(pts.get(Math.max(0, i - 1))).normalize();
                Vec3 right = t.cross(new Vec3(1, 0, 0));
                if (right.lengthSqr() < 1e-4)
                    right = t.cross(new Vec3(0, 0, 1));
                right = right.normalize();
                Vec3 upv = right.cross(t).normalize();
                double a = i * 0.9 + v * Math.PI;
                spiral.add(pts.get(i).add(right.scale(Math.cos(a) * radii[i] * 1.02)).add(upv.scale(Math.sin(a) * radii[i] * 1.02)));
                vr[i] = 0.12f;
                if (i % 3 == 1 && i < N)
                {
                    Vec3 out = right.scale(Math.cos(a)).add(upv.scale(Math.sin(a)));
                    Vec3 c = spiral.get(i).add(out.scale(0.25));
                    SolidShapes.leaf(i % 2 == 0 ? flowers : leaves, ps, c, out.scale(0.3), t.scale(0.3), light, WHITE);
                }
            }
            SolidShapes.tube(vine, ps, spiral, vr, 5, light, GREEN, 1f);
        }
    }

    private static void head(PoseStack pose, MultiBufferSource buffers, Vec3 at, float pitch, float jaw, int light)
    {
        pose.pushPose();
        pose.translate(at.x, at.y, at.z);
        pose.mulPose(Axis.XP.rotationDegrees(pitch));
        VertexConsumer bark = buffers.getBuffer(SolidShapes.solid(SolidShapes.BARK));
        box(pose, bark, 0, 0.15f, -0.1f, 1.15f, 0.85f, 1.3f, light);                          // crânio
        box(pose, bark, 0, 0.05f, 0.9f, 0.78f, 0.5f, 0.95f, light);                           // focinho
        pose.pushPose();
        pose.translate(0, -0.25f, 0.2f);
        pose.mulPose(Axis.XP.rotation(jaw));
        box(pose, bark, 0, -0.12f, 0.6f, 0.68f, 0.25f, 1.15f, light);                         // mandíbula
        pose.popPose();
        pose.pushPose();
        pose.translate(0, 0.6f, -0.05f);
        pose.scale(1.0f, 0.12f, 1.1f);
        SolidShapes.cube(buffers.getBuffer(SolidShapes.solid(SolidShapes.MOSS)), pose.last(), light, WHITE);
        pose.popPose();
        PoseStack.Pose p = pose.last();
        // Chifres e dentes.
        for (int s = -1; s <= 1; s += 2)
        {
            SolidShapes.cone(bark, p, new Vec3(s * 0.4, 0.45, -0.45), new Vec3(s * 0.35, 0.75, -0.9), 0.13f, 1.1f, light, PALE);
            SolidShapes.cone(bark, p, new Vec3(s * 0.5, 0.2, -0.6), new Vec3(s * 0.6, 0.3, -1), 0.09f, 0.7f, light, PALE);
            for (int k = 0; k < 3; k++)
                SolidShapes.cone(bark, p, new Vec3(s * 0.3, -0.2, 0.6 + k * 0.32), new Vec3(0, -1, 0.1), 0.05f, 0.18f, light, PALE);
        }
        // Babado de folhas atrás da cabeça.
        VertexConsumer leaves = buffers.getBuffer(SolidShapes.cutout(SolidShapes.LEAVES));
        for (int i = 0; i < 10; i++)
        {
            double a = i * Math.PI * 2 / 10;
            Vec3 out = new Vec3(Math.cos(a), Math.sin(a), -0.3).normalize();
            SolidShapes.leaf(leaves, p, new Vec3(0, 0.1, -0.75).add(out.scale(0.85)), out.scale(0.42), new Vec3(-Math.sin(a), Math.cos(a), 0).scale(0.3),
                    light, WHITE);
        }
        // Olhos brilhando.
        Matrix4f m = p.pose();
        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
        for (int s = -1; s <= 1; s += 2)
        {
            float x = s * 0.585f;
            energy.vertex(m, x, 0.2f, 0.2f).color(GOLD[0], GOLD[1], GOLD[2], 1f).endVertex();
            energy.vertex(m, x, 0.36f, 0.2f).color(GOLD[0], GOLD[1], GOLD[2], 1f).endVertex();
            energy.vertex(m, x, 0.36f, 0.45f).color(GLOW[0], GLOW[1], GLOW[2], 1f).endVertex();
            energy.vertex(m, x, 0.2f, 0.45f).color(GLOW[0], GLOW[1], GLOW[2], 1f).endVertex();
        }
        pose.popPose();
    }

    private static void box(PoseStack pose, VertexConsumer vc, float x, float y, float z, float sx, float sy, float sz, int light)
    {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.scale(sx, sy, sz);
        SolidShapes.cube(vc, pose.last(), light, WHITE);
        pose.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(VerdantWyrmEntity wyrm)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

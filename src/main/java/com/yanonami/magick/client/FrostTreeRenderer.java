package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.entity.FrostTreeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.Random;

import static com.yanonami.magick.client.GlacialClawRenderer.*;

/**
 * Árvore de Gelo, toda em cristal: tronco torcido, galhos que brotam em sequência com cachos de
 * cristais nas pontas, um círculo de geada no chão com uma onda a cada pulso; no fim a árvore se
 * desfaz e três anéis de espinhos de gelo rompem do chão, um depois do outro, e voltam a afundar.
 * A forma é sorteada a partir do id da entidade (igual para todos os jogadores).
 */
public class FrostTreeRenderer extends EntityRenderer<FrostTreeEntity>
{
    public FrostTreeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(FrostTreeEntity tree, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(FrostTreeEntity tree, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = tree.tickCount + partialTick;
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        Random rng = new Random(tree.getId() * 7919L);
        float grow = Mth.clamp(age / FrostTreeEntity.GROW, 0f, 1f);
        float gone = Mth.clamp((age - FrostTreeEntity.SHATTER) / 6f, 0f, 1f);
        float alive = 1f - gone;

        // Geada no chão e a onda de cada pulso.
        pose.pushPose();
        pose.translate(0, 0.04, 0);
        Matrix4f g = pose.last().pose();
        float r = FrostTreeEntity.RADIUS * grow;
        RuneMark.disc(vc, g, r, ICE, 0.25f * alive);
        RuneMark.ring(vc, g, r, 0.12f, PALE, 0.6f * alive);
        RuneMark.ring(vc, g, r * 0.55f, 0.06f, WHITE, 0.45f * alive);
        if (age > FrostTreeEntity.GROW && age < FrostTreeEntity.SHATTER)
        {
            float p = ((age - FrostTreeEntity.GROW) % FrostTreeEntity.PULSE) / FrostTreeEntity.PULSE;
            RuneMark.ring(vc, g, FrostTreeEntity.RADIUS * p, 0.2f * (1f - p), WHITE, 0.8f * (1f - p));
        }
        pose.popPose();

        if (alive > 0f)
        {
            float twist = rng.nextFloat() * Mth.TWO_PI;
            // Tronco: 5 gomos torcidos, mais finos para cima.
            Vec3 prev = Vec3.ZERO;
            Vec3[] trunk = new Vec3[6];
            trunk[0] = prev;
            for (int i = 1; i <= 5; i++)
            {
                double a = twist + i * 0.9;
                trunk[i] = new Vec3(Math.cos(a) * 0.25 * Math.min(i, 3) / 3, i * 0.9, Math.sin(a) * 0.25 * Math.min(i, 3) / 3);
            }
            float th = grow * 5f;
            for (int i = 0; i < 5; i++)
            {
                float k = Mth.clamp(th - i, 0f, 1f) * alive;
                if (k <= 0f)
                    break;
                Vec3 to = trunk[i].lerp(trunk[i + 1], k);
                float r0 = 0.5f - i * 0.07f, r1 = 0.5f - (i + 1) * 0.07f;
                crystal(vc, m, trunk[i], to, r0, r1, 6, DEEP, 0.55f);
                crystal(vc, m, trunk[i], to, r0 * 0.5f, r1 * 0.5f, 6, WHITE, 0.6f);
            }
            // Galhos e cachos de cristal.
            for (int b = 0; b < 8; b++)
            {
                Random br = new Random(tree.getId() * 7919L + 31L * b);
                int seg = 1 + br.nextInt(4);
                Vec3 base = trunk[seg].lerp(trunk[seg + 1], br.nextDouble());
                double a = br.nextDouble() * Math.PI * 2, up = 0.4 + br.nextDouble() * 0.7, len = 1.3 + br.nextDouble() * 1.3;
                Vec3 dir = new Vec3(Math.cos(a), up, Math.sin(a)).normalize();
                float start = 0.35f + b * 0.07f;
                float k = Mth.clamp((grow - start) / (1f - start + 0.001f) * 1.6f, 0f, 1f) * alive;
                if (k <= 0f)
                    continue;
                Vec3 tip = base.add(dir.scale(len * k));
                crystal(vc, m, base, tip, 0.16f, 0.05f, 6, ICE, 0.7f);
                point(vc, m, tip, dir, 0.12f, 0.45f * k, PALE, 0.85f);
                for (int c = 0; c < 3; c++)
                {
                    Vec3 cd = dir.add(br.nextDouble() - 0.5, br.nextDouble() * 0.6, br.nextDouble() - 0.5).normalize();
                    point(vc, m, tip, cd, 0.08f, (0.3f + br.nextFloat() * 0.35f) * k, WHITE, 0.8f);
                }
            }
            // Coroa: cristais grandes no topo.
            float topK = Mth.clamp((grow - 0.8f) * 5f, 0f, 1f) * alive;
            for (int c = 0; c < 5; c++)
            {
                Vec3 cd = new Vec3(rng.nextDouble() - 0.5, 1.2, rng.nextDouble() - 0.5).normalize();
                point(vc, m, trunk[5], cd, 0.15f, (0.8f + rng.nextFloat() * 0.6f) * topK, PALE, 0.85f);
            }
        }

        // Anéis de espinhos no estilhaço.
        if (age >= FrostTreeEntity.SHATTER)
            for (int ringI = 0; ringI < 3; ringI++)
            {
                float t = age - FrostTreeEntity.SHATTER - ringI * 2.5f;
                if (t <= 0f)
                    continue;
                float up = Mth.clamp(t / 3f, 0f, 1f) * (1f - Mth.clamp((t - 12f) / 6f, 0f, 1f));
                if (up <= 0f)
                    continue;
                float rad = 2f + ringI * 2.1f;
                int count = 8 + ringI * 5;
                for (int s = 0; s < count; s++)
                {
                    Random sr = new Random(tree.getId() * 7919L + 1000L * ringI + s);
                    double a = s * Math.PI * 2 / count + ringI * 0.3 + sr.nextDouble() * 0.2;
                    Vec3 base = new Vec3(Math.cos(a) * rad, 0, Math.sin(a) * rad);
                    Vec3 dir = new Vec3(Math.cos(a) * 0.45, 1, Math.sin(a) * 0.45).normalize();
                    float h = (1.4f + sr.nextFloat() * 1.2f - ringI * 0.2f) * up;
                    point(vc, m, base, dir, 0.32f, h, ICE, 0.7f);
                    point(vc, m, base, dir, 0.15f, h * 1.05f, WHITE, 0.8f);
                }
            }
        super.render(tree, yaw, partialTick, pose, buffers, light);
    }

    /** Prisma de cristal entre dois pontos. */
    static void crystal(VertexConsumer vc, Matrix4f m, Vec3 a, Vec3 b, float r0, float r1, int sides, float[] c, float alpha)
    {
        Vec3 d = b.subtract(a);
        if (d.lengthSqr() < 1e-6)
            return;
        d = d.normalize();
        Vec3 u = Math.abs(d.y) > 0.9 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);
        Vec3 x = d.cross(u).normalize(), y = x.cross(d).normalize();
        for (int i = 0; i < sides; i++)
        {
            double t0 = i * Math.PI * 2 / sides, t1 = (i + 1) * Math.PI * 2 / sides;
            Vec3 o0 = x.scale(Math.cos(t0)).add(y.scale(Math.sin(t0))), o1 = x.scale(Math.cos(t1)).add(y.scale(Math.sin(t1)));
            float shade = 0.75f + 0.25f * (float) Math.cos(t0 * 2);
            v(vc, m, a.add(o0.scale(r0)), c, alpha * shade);
            v(vc, m, a.add(o1.scale(r0)), c, alpha * shade);
            v(vc, m, b.add(o1.scale(r1)), c, alpha * shade);
            v(vc, m, b.add(o0.scale(r1)), c, alpha * shade);
        }
    }

    /** Ponta de cristal: prisma curto e um bico, saindo de base na direção dir, com altura h. */
    static void point(VertexConsumer vc, Matrix4f m, Vec3 base, Vec3 dir, float r, float h, float[] c, float alpha)
    {
        if (h <= 0.01f)
            return;
        Vec3 mid = base.add(dir.scale(h * 0.6)), tip = base.add(dir.scale(h));
        crystal(vc, m, base, mid, r, r, 6, c, alpha);
        crystal(vc, m, mid, tip, r, 0f, 6, c, alpha);
    }

    private static void v(VertexConsumer vc, Matrix4f m, Vec3 p, float[] c, float a)
    {
        vc.vertex(m, (float) p.x, (float) p.y, (float) p.z).color(c[0], c[1], c[2], a).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(FrostTreeEntity tree)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

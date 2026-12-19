package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.LightningCrescentEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

import java.util.Random;

/**
 * Meia-lua de raio: uma lâmina em arco, grossa no meio e fina nas pontas, com halo, miolo branco
 * e raios em zigue-zague correndo por ela (mudam a cada tick). Curvada para a frente, girada
 * na inclinação sorteada no lançamento.
 */
public class LightningCrescentRenderer extends EntityRenderer<LightningCrescentEntity>
{
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.LIGHTNING.glowColor());
    private static final float[] CORE = EnergyShapes.rgb(SpellElement.LIGHTNING.coreColor());
    private static final float[] BLUE = EnergyShapes.rgb(0x9FD8FF);
    private static final float SPAN = 78f * Mth.DEG_TO_RAD;
    private static final int STEPS = 18;

    public LightningCrescentRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(LightningCrescentEntity crescent, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = crescent.tickCount + partialTick;
        pose.pushPose();
        pose.translate(0, crescent.getBbHeight() / 2, 0);
        pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, crescent.yRotO, crescent.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(-Mth.lerp(partialTick, crescent.xRotO, crescent.getXRot())));
        pose.mulPose(Axis.ZP.rotationDegrees(crescent.roll()));
        float grow = Math.min(1f, age / 3f);
        pose.scale(grow, grow, grow);

        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        float r = LightningCrescentEntity.ARC_RADIUS;
        float flicker = 0.85f + 0.15f * Mth.sin(age * 5f);
        // Lâmina com volume: halo, corpo e miolo, cada um com espessura.
        blade(vc, m, r + 0.1f, 0.55f, 0.2f, GLOW, 0.16f * flicker);
        blade(vc, m, r, 0.32f, 0.11f, GLOW, 0.45f * flicker);
        blade(vc, m, r - 0.04f, 0.13f, 0.05f, CORE, 0.9f);

        // Raios correndo pela lâmina.
        Random random = new Random(crescent.getId() * 97L + crescent.tickCount);
        for (int bolt = 0; bolt < 2; bolt++)
        {
            float prevX = 0, prevZ = 0;
            for (int i = 0; i <= STEPS; i++)
            {
                float t = -SPAN + 2 * SPAN * i / STEPS;
                float rr = r - 0.12f + (random.nextFloat() - 0.5f) * 0.22f;
                float x = Mth.sin(t) * rr, z = Mth.cos(t) * rr - r * 0.45f;
                if (i > 0)
                {
                    ribbon(vc, m, prevX, prevZ, x, z, 0.025f, bolt == 0 ? CORE : BLUE, 0.9f);
                    // A mesma fita em pé: o raio tem volume visto de qualquer lado.
                    standing(vc, m, prevX, prevZ, x, z, 0.04f + random.nextFloat() * 0.04f, bolt == 0 ? CORE : BLUE, 0.7f);
                }
                prevX = x;
                prevZ = z;
            }
        }
        pose.popPose();
        super.render(crescent, yaw, partialTick, pose, buffers, light);
    }

    /**
     * Lâmina 3D: o arco com espessura "thickness" (afinando nas pontas como a largura): faces de cima
     * e de baixo, parede de fora e parede de dentro.
     */
    private static void blade(VertexConsumer vc, Matrix4f m, float radius, float width, float thickness, float[] c, float alpha)
    {
        for (int i = 0; i < STEPS; i++)
        {
            float t0 = -SPAN + 2 * SPAN * i / STEPS, t1 = -SPAN + 2 * SPAN * (i + 1) / STEPS;
            float k0 = taper(t0), k1 = taper(t1);
            float in0 = radius - width * k0, in1 = radius - width * k1;
            float h0 = thickness * k0 / 2, h1 = thickness * k1 / 2;
            for (float s : new float[]{1f, -1f})
            {
                // cima e baixo
                point(vc, m, t0, radius, s * h0, alpha, c);
                point(vc, m, t0, in0, s * h0, alpha, c);
                point(vc, m, t1, in1, s * h1, alpha, c);
                point(vc, m, t1, radius, s * h1, alpha, c);
            }
            for (float rr : new float[]{0f, 1f})
            {
                // paredes de fora (rr = 0) e de dentro (rr = 1)
                float r0 = rr == 0f ? radius : in0, r1 = rr == 0f ? radius : in1;
                point(vc, m, t0, r0, h0, alpha, c);
                point(vc, m, t0, r0, -h0, alpha, c);
                point(vc, m, t1, r1, -h1, alpha, c);
                point(vc, m, t1, r1, h1, alpha, c);
            }
        }
    }

    private static void point(VertexConsumer vc, Matrix4f m, float t, float rr, float y, float alpha, float[] c)
    {
        float r = LightningCrescentEntity.ARC_RADIUS;
        vc.vertex(m, Mth.sin(t) * rr, y, Mth.cos(t) * rr - r * 0.45f).color(c[0], c[1], c[2], alpha).endVertex();
    }

    /** Fita em pé (no eixo Y) de (x0, z0) a (x1, z1), com altura total 2 * h. */
    private static void standing(VertexConsumer vc, Matrix4f m, float x0, float z0, float x1, float z1, float h, float[] c, float alpha)
    {
        vc.vertex(m, x0, h, z0).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, x0, -h, z0).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, x1, -h, z1).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, x1, h, z1).color(c[0], c[1], c[2], alpha).endVertex();
    }

    /** Arco no plano XZ, bojo para a frente (+Z), largura "width" no meio afinando até as pontas. */
    private static void arc(VertexConsumer vc, Matrix4f m, float radius, float width, float[] c, float alpha)
    {
        for (int i = 0; i < STEPS; i++)
        {
            float t0 = -SPAN + 2 * SPAN * i / STEPS, t1 = -SPAN + 2 * SPAN * (i + 1) / STEPS;
            float w0 = width * taper(t0), w1 = width * taper(t1);
            vertex(vc, m, t0, radius, alpha, c);
            vertex(vc, m, t0, radius - w0, alpha, c);
            vertex(vc, m, t1, radius - w1, alpha, c);
            vertex(vc, m, t1, radius, alpha, c);
        }
    }

    private static float taper(float t)
    {
        return (float) Math.pow(Math.max(0f, Mth.cos(t / SPAN * Mth.HALF_PI)), 0.7);
    }

    private static void vertex(VertexConsumer vc, Matrix4f m, float t, float rr, float alpha, float[] c)
    {
        float r = LightningCrescentEntity.ARC_RADIUS;
        vc.vertex(m, Mth.sin(t) * rr, 0, Mth.cos(t) * rr - r * 0.45f).color(c[0], c[1], c[2], alpha).endVertex();
    }

    /** Fita fina de (x0, z0) a (x1, z1) no plano XZ. */
    private static void ribbon(VertexConsumer vc, Matrix4f m, float x0, float z0, float x1, float z1, float w, float[] c, float alpha)
    {
        float dx = x1 - x0, dz = z1 - z0;
        float len = Mth.sqrt(dx * dx + dz * dz);
        if (len < 1e-5f)
            return;
        float nx = -dz / len * w, nz = dx / len * w;
        vc.vertex(m, x0 + nx, 0.001f, z0 + nz).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, x0 - nx, 0.001f, z0 - nz).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, x1 - nx, 0.001f, z1 - nz).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, x1 + nx, 0.001f, z1 + nz).color(c[0], c[1], c[2], alpha).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(LightningCrescentEntity crescent)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

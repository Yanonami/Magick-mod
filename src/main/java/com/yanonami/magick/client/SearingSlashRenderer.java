package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.SearingSlashEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

/**
 * Corte Escaldante: meia-lua deitada em três camadas de fogo (vermelho por fora, laranja, miolo
 * amarelo-branco), com espessura, e línguas de chama tremulando para trás ao longo do fio.
 */
public class SearingSlashRenderer extends EntityRenderer<SearingSlashEntity>
{
    private static final float[] DEEP = EnergyShapes.rgb(0xC8300C), ORANGE = EnergyShapes.rgb(0xFF7A1A),
            GOLD = EnergyShapes.rgb(0xFFC84A), WHITE = EnergyShapes.rgb(0xFFF2C8);
    private static final float SPAN = 80f * Mth.DEG_TO_RAD;
    private static final int STEPS = 22;

    public SearingSlashRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(SearingSlashEntity slash, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = slash.tickCount + partialTick;
        pose.pushPose();
        pose.translate(0, slash.getBbHeight() / 2, 0);
        pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, slash.yRotO, slash.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(-Mth.lerp(partialTick, slash.xRotO, slash.getXRot())));
        float grow = Math.min(1f, age / 3f);
        pose.scale(grow, grow, grow);

        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        float r = SearingSlashEntity.ARC_RADIUS;
        float flicker = 0.85f + 0.15f * Mth.sin(age * 4.3f);
        blade(vc, m, r + 0.14f, 0.75f, 0.26f, DEEP, 0.28f * flicker);
        blade(vc, m, r, 0.5f, 0.16f, ORANGE, 0.55f * flicker);
        blade(vc, m, r - 0.06f, 0.24f, 0.08f, GOLD, 0.85f);
        blade(vc, m, r - 0.08f, 0.09f, 0.04f, WHITE, 0.95f);

        // Línguas de fogo: triângulos em pé saindo do fio e se curvando para trás, cada uma no seu ritmo.
        for (int i = 1; i < STEPS; i += 2)
        {
            float t = -SPAN + 2 * SPAN * i / STEPS;
            float k = taper(t);
            float wave = Mth.sin(age * 0.9f + i * 1.7f);
            float h = (0.25f + 0.2f * wave) * k + 0.05f;
            float back = 0.35f * k;
            float x = Mth.sin(t) * r, z = Mth.cos(t) * r - r * 0.45f;
            float half = 0.07f + 0.05f * k;
            float dx = Mth.cos(t) * half, dz = -Mth.sin(t) * half;
            tongue(vc, m, x - dx, z - dz, x + dx, z + dz, x - Mth.sin(t) * back * 0.3f, h, z - back, ORANGE, 0.55f);
            tongue(vc, m, x - dx * 0.5f, z - dz * 0.5f, x + dx * 0.5f, z + dz * 0.5f, x - Mth.sin(t) * back * 0.2f, h * 0.6f, z - back * 0.7f, GOLD, 0.8f);
        }
        pose.popPose();
        super.render(slash, yaw, partialTick, pose, buffers, light);
    }

    /** Arco com espessura (cima, baixo, parede de fora e de dentro), afinando nas pontas. */
    private static void blade(VertexConsumer vc, Matrix4f m, float radius, float width, float thickness, float[] c, float alpha)
    {
        for (int i = 0; i < STEPS; i++)
        {
            float t0 = -SPAN + 2 * SPAN * i / STEPS, t1 = -SPAN + 2 * SPAN * (i + 1) / STEPS;
            float k0 = taper(t0), k1 = taper(t1);
            float in0 = radius - width * k0, in1 = radius - width * k1;
            float h0 = thickness * k0 / 2, h1 = thickness * k1 / 2;
            for (float s : new float[] {1f, -1f})
            {
                point(vc, m, t0, radius, s * h0, alpha, c);
                point(vc, m, t0, in0, s * h0, alpha, c);
                point(vc, m, t1, in1, s * h1, alpha, c);
                point(vc, m, t1, radius, s * h1, alpha, c);
            }
            for (int wall = 0; wall < 2; wall++)
            {
                float r0 = wall == 0 ? radius : in0, r1 = wall == 0 ? radius : in1;
                point(vc, m, t0, r0, h0, alpha, c);
                point(vc, m, t0, r0, -h0, alpha, c);
                point(vc, m, t1, r1, -h1, alpha, c);
                point(vc, m, t1, r1, h1, alpha, c);
            }
        }
    }

    /** Língua de fogo: base (ax,az)-(bx,bz) no plano da lâmina, ponta em (tx, ty, tz); desenhada dos dois lados. */
    private static void tongue(VertexConsumer vc, Matrix4f m, float ax, float az, float bx, float bz, float tx, float ty, float tz, float[] c, float alpha)
    {
        vc.vertex(m, ax, 0, az).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, bx, 0, bz).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, tx, ty, tz).color(c[0], c[1], c[2], 0f).endVertex();
        vc.vertex(m, tx, ty, tz).color(c[0], c[1], c[2], 0f).endVertex();
        vc.vertex(m, bx, 0, bz).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, ax, 0, az).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, tx, -ty * 0.4f, tz).color(c[0], c[1], c[2], 0f).endVertex();
        vc.vertex(m, tx, -ty * 0.4f, tz).color(c[0], c[1], c[2], 0f).endVertex();
    }

    private static void point(VertexConsumer vc, Matrix4f m, float t, float rr, float y, float alpha, float[] c)
    {
        float r = SearingSlashEntity.ARC_RADIUS;
        vc.vertex(m, Mth.sin(t) * rr, y, Mth.cos(t) * rr - r * 0.45f).color(c[0], c[1], c[2], alpha).endVertex();
    }

    private static float taper(float t)
    {
        return (float) Math.pow(Math.max(0f, Mth.cos(t / SPAN * Mth.HALF_PI)), 0.7);
    }

    @Override
    public ResourceLocation getTextureLocation(SearingSlashEntity slash)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

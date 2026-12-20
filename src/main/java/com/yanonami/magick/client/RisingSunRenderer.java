package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.RisingSunEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

import static com.yanonami.magick.client.RadiantFeatherRenderer.*;
import static com.yanonami.magick.entity.RisingSunEntity.*;

/**
 * Sol Nascente: esfera de luz em camadas (casca alaranjada, corpo dourado, miolo branco) com manchas
 * passando, raios longos girando em volta, dois anéis de coroa em eixos diferentes e a marca no chão;
 * ao se concentrar pulsa cada vez mais rápido, e no estouro vira uma coluna de luz que some aos poucos.
 */
public class RisingSunRenderer extends EntityRenderer<RisingSunEntity>
{
    private static final float[] ORANGE = EnergyShapes.rgb(0xFF8A1A);

    public RisingSunRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(RisingSunEntity sun, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(RisingSunEntity sun, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = sun.tickCount + partialTick;
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float charge = Mth.clamp((age - GROWN) / (BURST - GROWN), 0f, 1f);
        float pulse = 0.85f + 0.15f * Mth.sin(age * (0.3f + charge * 1.5f));

        pose.pushPose();
        pose.translate(0, 0.03, 0);
        float markIn = Mth.clamp(age / 10f, 0f, 1f) * (1f - Mth.clamp((age - BURST) / 10f, 0f, 1f));
        RuneMark.draw(vc, pose.last().pose(), PULL_RADIUS, age, markIn, Mth.clamp(age / BURST, 0f, 1f), DEEP, GOLD, WHITE);
        pose.popPose();

        float r = radius(age);
        if (r > 0.01f)
        {
            pose.pushPose();
            pose.translate(0, lift(age), 0);
            pose.mulPose(Axis.YP.rotation(age * 0.04f));
            Matrix4f m = pose.last().pose();
            sphere(vc, m, r * 1.35f * pulse, ORANGE, 0.25f, age, 0f);
            sphere(vc, m, r * pulse, GOLD, 0.55f, age, 0.25f);
            sphere(vc, m, r * 0.6f, WHITE, 0.9f, age, 0f);
            // Raios girando.
            for (int i = 0; i < 16; i++)
            {
                float a = i * Mth.TWO_PI / 16 + age * 0.03f;
                float tilt = Mth.sin(i * 2.4f) * 0.6f;
                float len = r * (1.8f + 0.6f * Mth.sin(age * 0.2f + i)) * (1f + charge * 0.6f);
                float dx = Mth.cos(a) * Mth.cos(tilt), dy = Mth.sin(tilt), dz = Mth.sin(a) * Mth.cos(tilt);
                ray(vc, m, dx, dy, dz, r * 0.8f, r * 0.8f + len, 0.12f * r, i % 2 == 0 ? GOLD : WHITE, 0.6f * pulse);
            }
            // Coroa: dois anéis em eixos diferentes.
            for (int k = 0; k < 2; k++)
            {
                pose.pushPose();
                pose.mulPose(Axis.XP.rotation(1.1f + k * 0.9f));
                pose.mulPose(Axis.ZP.rotation(age * (k == 0 ? 0.05f : -0.07f)));
                RuneMark.ring(vc, pose.last().pose(), r * 1.7f, 0.06f * r, k == 0 ? GOLD : WHITE, 0.6f * pulse);
                pose.popPose();
            }
            pose.popPose();
        }

        // Coluna de luz do estouro.
        if (age >= BURST)
        {
            float t = (age - BURST) / (LIFE - BURST);
            float a = 1f - t;
            float w = BURST_RADIUS * 0.45f * (0.6f + 0.4f * Mth.clamp((age - BURST) / 3f, 0f, 1f));
            pose.pushPose();
            pose.mulPose(Axis.XP.rotationDegrees(-90));
            Matrix4f m = pose.last().pose();
            TideSpearRenderer.prism(vc, m, -0.5f, 40f, w, w * 0.6f, 16, age * 0.1f, GOLD, 0.6f * a, 0f);
            TideSpearRenderer.prism(vc, m, -0.5f, 40f, w * 0.5f, w * 0.3f, 12, -age * 0.15f, WHITE, 0.9f * a, 0f);
            pose.popPose();
        }
        super.render(sun, yaw, partialTick, pose, buffers, light);
    }

    /** Esfera de latitude e longitude; spots mistura manchas mais escuras que passam pela superfície. */
    private static void sphere(VertexConsumer vc, Matrix4f m, float r, float[] c, float alpha, float age, float spots)
    {
        int lat = 10, lon = 16;
        for (int i = 0; i < lat; i++)
        {
            float p0 = -Mth.HALF_PI + Mth.PI * i / lat, p1 = -Mth.HALF_PI + Mth.PI * (i + 1) / lat;
            for (int j = 0; j < lon; j++)
            {
                float t0 = Mth.TWO_PI * j / lon, t1 = Mth.TWO_PI * (j + 1) / lon;
                float k = spots > 0 ? 1f - spots * Math.max(0f, Mth.sin(t0 * 3 + age * 0.15f) * Mth.cos(p0 * 4 - age * 0.1f)) : 1f;
                float a = alpha * k;
                vtx(vc, m, r, p0, t0, c, a);
                vtx(vc, m, r, p1, t0, c, a);
                vtx(vc, m, r, p1, t1, c, a);
                vtx(vc, m, r, p0, t1, c, a);
            }
        }
    }

    private static void vtx(VertexConsumer vc, Matrix4f m, float r, float p, float t, float[] c, float a)
    {
        vc.vertex(m, Mth.cos(p) * Mth.cos(t) * r, Mth.sin(p) * r, Mth.cos(p) * Mth.sin(t) * r).color(c[0], c[1], c[2], a).endVertex();
    }

    /** Raio: dois triângulos cruzados afinando da base (r0) até a ponta (r1) na direção (dx, dy, dz). */
    private static void ray(VertexConsumer vc, Matrix4f m, float dx, float dy, float dz, float r0, float r1, float w, float[] c, float a)
    {
        float ux = -dz, uz = dx;
        float ln = Mth.sqrt(ux * ux + uz * uz);
        if (ln < 1e-4f)
        {
            ux = 1;
            uz = 0;
            ln = 1;
        }
        ux /= ln;
        uz /= ln;
        float bx = dx * r0, by = dy * r0, bz = dz * r0, tx = dx * r1, ty = dy * r1, tz = dz * r1;
        vc.vertex(m, bx - ux * w, by, bz - uz * w).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, bx + ux * w, by, bz + uz * w).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, tx, ty, tz).color(c[0], c[1], c[2], 0f).endVertex();
        vc.vertex(m, tx, ty, tz).color(c[0], c[1], c[2], 0f).endVertex();
        vc.vertex(m, bx, by - w, bz).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, bx, by + w, bz).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, tx, ty, tz).color(c[0], c[1], c[2], 0f).endVertex();
        vc.vertex(m, tx, ty, tz).color(c[0], c[1], c[2], 0f).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(RisingSunEntity sun)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

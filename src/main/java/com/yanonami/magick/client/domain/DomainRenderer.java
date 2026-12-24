package com.yanonami.magick.client.domain;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.client.EnergyShapes;
import com.yanonami.magick.client.MagickRenderTypes;
import com.yanonami.magick.domain.DomainEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

/**
 * A cúpula do domínio: uma casca escura translúcida (de dentro, o mundo lá fora some na névoa, ver {@link DomainSky})
 * com o desenho de energia do elemento correndo por ela (chamas, ondas, rachaduras, raios, facetas de gelo, espiral,
 * olhos, vinhas, raios de sol, correntes de vento), um anel de luz na frente da cúpula enquanto ela abre e o círculo
 * de runas girando no chão.
 */
public class DomainRenderer extends EntityRenderer<DomainEntity>
{
    private static final int LAT = 14, LON = 40;

    public DomainRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(DomainEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(DomainEntity e)
    {
        return ResourceLocation.withDefaultNamespace("textures/misc/white.png");
    }

    @Override
    public void render(DomainEntity d, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float r = d.radius(partial);
        if (r < 0.2f)
            return;
        float t = d.tickCount + partial;
        SpellElement el = d.element();
        float[] glow = EnergyShapes.rgb(el.glowColor()), core = EnergyShapes.rgb(el.coreColor());
        float[] dark = {glow[0] * 0.12f, glow[1] * 0.12f, glow[2] * 0.12f};
        float open = Math.min(1f, t / DomainEntity.OPEN);
        Matrix4f m = pose.last().pose();
        DomainProps.render(d, t, partial, pose, buffers);
        DomainHazardRenderer.render(d, partial, pose, buffers);
        // Casca escura.
        VertexConsumer shell = buffers.getBuffer(MagickRenderTypes.SHELL);
        sphere(shell, m, r, (u, v) -> 0.55f + 0.25f * v, dark, el, t);
        // O desenho do elemento (aditivo).
        VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
        sphere(energy, m, r * 0.995f, (u, v) -> pattern(el, u, v, t) * 0.75f, glow, el, t);
        // Costuras: meridianos e paralelos fininhos, para a cúpula ler como uma estrutura.
        sphere(energy, m, r * 0.99f, (u, v) -> {
            float mer = Math.abs(Mth.sin(u * Mth.TWO_PI * 6)) < 0.04f ? 0.5f : 0f;
            float par = Math.abs(Mth.sin(v * Mth.PI * 4)) < 0.05f ? 0.35f : 0f;
            return Math.max(mer, par);
        }, core, el, t);
        // Frente de luz enquanto abre.
        if (open < 1f)
        {
            pose.pushPose();
            pose.mulPose(Axis.XP.rotationDegrees(90));
            EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), r, 1.2f, core, 1f - open);
            pose.popPose();
        }
        // O círculo de runas no chão, girando.
        pose.pushPose();
        pose.translate(0, 0.05, 0);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        VertexConsumer floor = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f fm = pose.last().pose();
        EnergyShapes.ring(floor, fm, r * 0.97f, 0.35f, glow, 0.9f);
        EnergyShapes.ring(floor, fm, r * 0.72f, 0.2f, glow, 0.7f);
        EnergyShapes.ring(floor, fm, r * 0.35f, 0.25f, core, 0.8f);
        pose.mulPose(Axis.ZP.rotationDegrees(t * 0.6f));
        fm = pose.last().pose();
        for (int k = 0; k < 24; k++)
        {
            float a = k * Mth.TWO_PI / 24, c = Mth.cos(a), s = Mth.sin(a);
            float in = r * 0.74f, out = r * 0.95f, w = k % 3 == 0 ? 0.35f : 0.15f;
            quad(floor, fm, c * in - s * w, s * in + c * w, c * out - s * w, s * out + c * w, c * out + s * w, s * out - c * w,
                    c * in + s * w, s * in - c * w, glow, 0.6f);
        }
        pose.mulPose(Axis.ZP.rotationDegrees(-t * 1.6f));
        fm = pose.last().pose();
        for (int k = 0; k < 6; k++)
        {
            // Hexagrama: seis traços ligando pontos do anel do meio.
            float a0 = k * Mth.TWO_PI / 6, a1 = a0 + Mth.TWO_PI / 3;
            line(floor, fm, Mth.cos(a0) * r * 0.7f, Mth.sin(a0) * r * 0.7f, Mth.cos(a1) * r * 0.7f, Mth.sin(a1) * r * 0.7f, 0.18f, core, 0.7f);
        }
        pose.popPose();
    }

    interface Bright
    {
        float at(float u, float v);
    }

    /** Uma cúpula (meia esfera) com o brilho de cada quadradinho dado por "bright". */
    private static void sphere(VertexConsumer vc, Matrix4f m, float r, Bright bright, float[] c, SpellElement el, float t)
    {
        for (int i = 0; i < LAT; i++)
            for (int j = 0; j < LON; j++)
            {
                float u0 = j / (float) LON, u1 = (j + 1) / (float) LON, v0 = i / (float) LAT, v1 = (i + 1) / (float) LAT;
                float a = Mth.clamp(bright.at((u0 + u1) / 2, (v0 + v1) / 2), 0f, 1f);
                if (a <= 0.01f)
                    continue;
                vertex(vc, m, r, u0, v0, c, a);
                vertex(vc, m, r, u1, v0, c, a);
                vertex(vc, m, r, u1, v1, c, a);
                vertex(vc, m, r, u0, v1, c, a);
            }
    }

    private static void vertex(VertexConsumer vc, Matrix4f m, float r, float u, float v, float[] c, float a)
    {
        float th = u * Mth.TWO_PI, ph = v * Mth.HALF_PI;
        vc.vertex(m, Mth.cos(th) * Mth.cos(ph) * r, Mth.sin(ph) * r, Mth.sin(th) * Mth.cos(ph) * r).color(c[0], c[1], c[2], a).endVertex();
    }

    /** O desenho de cada elemento na cúpula: u dá a volta (0..1), v sobe do chão (0) ao topo (1). */
    static float pattern(SpellElement el, float u, float v, float t)
    {
        float U = u * Mth.TWO_PI;
        return switch (el)
        {
            case FIRE -> {
                float f = 0.5f + 0.5f * Mth.sin(U * 10 + Mth.sin(v * 6 - t * 0.12f) * 1.4f);
                yield (float) Math.pow(f, 3) * (1.1f - v) * (0.75f + 0.25f * Mth.sin(t * 0.4f + U * 3));
            }
            case WATER -> 0.15f + 0.6f * (float) Math.pow(0.5f + 0.5f * Mth.sin(v * 20 + Mth.sin(U * 4 + t * 0.06f) * 2 - t * 0.1f), 4);
            case EARTH -> Math.abs(Mth.sin(U * 7 + v * 5 + Mth.sin(v * 9) * 0.6f)) < 0.12f || Math.abs(Mth.sin(v * 11 + U * 2)) < 0.07f ? 0.9f : 0.05f;
            case LIGHTNING -> {
                float zig = Mth.sin(U * 9 + Mth.sin(v * 30 + Mth.floor(t / 3f)) * 0.8f);
                yield Math.abs(zig) < 0.08f ? 1f : 0.03f + 0.05f * (Mth.floor(t / 2f) % 5 == 0 ? 1 : 0);
            }
            case ICE -> Math.abs(Mth.sin(U * 8 + v * 9)) < 0.07f || Math.abs(Mth.sin(U * 8 - v * 9)) < 0.07f
                    || Math.abs(Mth.sin(v * Mth.PI * 6)) < 0.05f ? 0.85f : 0.12f;
            case GRAVITY -> (float) Math.pow(0.5f + 0.5f * Mth.sin(U * 5 + v * 14 - t * 0.12f), 6) * (0.4f + v);
            case DEATH -> {
                // Fileiras de olhos: um anel com a pupila, piscando devagar.
                float cu = (u * 16) % 1f - 0.5f, cv = (v * 5) % 1f - 0.5f;
                float d = (float) Math.sqrt(cu * cu + cv * cv * 1.6f);
                float blink = Mth.sin(t * 0.05f + Mth.floor(u * 16) * 1.7f) > -0.9f ? 1 : 0;
                yield blink * (Math.abs(d - 0.32f) < 0.06f ? 0.9f : d < 0.12f ? 1f : 0.02f);
            }
            case NATURE -> Math.abs(Mth.sin(U * 6 + Mth.sin(v * 10 + t * 0.03f) * 0.9f + v * 3)) < 0.14f ? 0.85f
                    : Math.abs(Mth.sin(U * 6 - v * 7)) < 0.05f ? 0.4f : 0.05f;
            case LIGHT -> (float) Math.pow(0.5f + 0.5f * Mth.cos(U * 16 + t * 0.02f), 8) * (0.3f + v) + (v > 0.85f ? 0.6f : 0f);
            case AIR -> (float) Math.pow(0.5f + 0.5f * Mth.sin(U * 3 + v * 7 + t * 0.25f), 10) + 0.05f;
        };
    }

    private static void quad(VertexConsumer vc, Matrix4f m, float x0, float y0, float x1, float y1, float x2, float y2, float x3, float y3, float[] c, float a)
    {
        vc.vertex(m, x0, y0, 0).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x1, y1, 0).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x2, y2, 0).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x3, y3, 0).color(c[0], c[1], c[2], a).endVertex();
    }

    private static void line(VertexConsumer vc, Matrix4f m, float x0, float y0, float x1, float y1, float w, float[] c, float a)
    {
        float dx = x1 - x0, dy = y1 - y0, len = Mth.sqrt(dx * dx + dy * dy);
        float nx = -dy / len * w, ny = dx / len * w;
        quad(vc, m, x0 + nx, y0 + ny, x1 + nx, y1 + ny, x1 - nx, y1 - ny, x0 - nx, y0 - ny, c, a);
    }
}

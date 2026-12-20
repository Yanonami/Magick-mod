package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.JudgmentBladeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

import static com.yanonami.magick.client.RadiantFeatherRenderer.*;
import static com.yanonami.magick.entity.JudgmentBladeEntity.*;

/**
 * Lâmina do Julgamento: espada gigante de luz de ponta para baixo (lâmina losangular com camada dourada
 * e miolo branco, guarda larga com penas nas pontas, cabo e pomo de cristal), a marca no chão e as
 * ondas de cada pulso. Cai acelerando, fica cravada e se desfaz subindo.
 */
public class JudgmentBladeRenderer extends EntityRenderer<JudgmentBladeEntity>
{
    private static final float BLADE = 6f;

    public JudgmentBladeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(JudgmentBladeEntity blade, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(JudgmentBladeEntity blade, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = blade.tickCount + partialTick;
        float appear = Mth.clamp(age / APPEAR, 0f, 1f);
        float fade = 1f - Mth.clamp((age - STAY) / (LIFE - STAY), 0f, 1f);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);

        // Marca no chão e ondas.
        pose.pushPose();
        pose.translate(0, 0.03, 0);
        RuneMark.draw(vc, pose.last().pose(), RADIUS, age, appear * fade, Mth.clamp(age / IMPACT, 0f, 1f), DEEP, GOLD, WHITE);
        if (age > IMPACT && age < STAY)
        {
            float p = ((age - IMPACT) % PULSE) / PULSE;
            RuneMark.ring(vc, pose.last().pose(), RADIUS * p, 0.2f * (1 - p), WHITE, 0.8f * (1 - p));
        }
        pose.popPose();

        // Feixe do céu enquanto aparece.
        if (age < IMPACT)
        {
            Matrix4f m = pose.last().pose();
            float a = 0.25f * appear * (1f - Mth.clamp((age - APPEAR) / (IMPACT - APPEAR), 0f, 1f));
            for (int k = 0; k < 2; k++)
            {
                float bx = k == 0 ? 0.6f : 0, bz = k == 0 ? 0 : 0.6f;
                vc.vertex(m, -bx, 0, -bz).color(GOLD[0], GOLD[1], GOLD[2], a).endVertex();
                vc.vertex(m, bx, 0, bz).color(GOLD[0], GOLD[1], GOLD[2], a).endVertex();
                vc.vertex(m, bx, HEIGHT + 9, bz).color(GOLD[0], GOLD[1], GOLD[2], 0f).endVertex();
                vc.vertex(m, -bx, HEIGHT + 9, -bz).color(GOLD[0], GOLD[1], GOLD[2], 0f).endVertex();
            }
        }

        if (fade > 0f)
        {
            pose.pushPose();
            pose.translate(0, tipHeight(age), 0);
            pose.mulPose(Axis.YP.rotationDegrees(-blade.getYRot()));
            float s = appear;
            pose.scale(s, s, s);
            Matrix4f m = pose.last().pose();
            float shake = age > IMPACT && age < IMPACT + 6 ? Mth.sin(age * 5f) * 0.05f * (IMPACT + 6 - age) / 6f : 0f;
            pose.mulPose(Axis.ZP.rotation(shake));
            m = pose.last().pose();
            float a = fade;
            blade(vc, m, 1.3f, 0.2f, GOLD, 0.4f * a);
            blade(vc, m, 1.0f, 0.12f, WHITE, 0.85f * a);
            // Sulco central.
            for (int side = -1; side <= 1; side += 2)
                quad(vc, m, -0.05f, 1.2f, side * 0.125f, 0.05f, 1.2f, side * 0.125f, 0.05f, BLADE - 0.3f, side * 0.125f, -0.05f, BLADE - 0.3f, side * 0.125f, DEEP, 0.7f * a);
            // Guarda.
            box(vc, m, -1.3f, BLADE, -0.18f, 1.3f, BLADE + 0.3f, 0.18f, GOLD, 0.8f * a);
            box(vc, m, -0.35f, BLADE - 0.1f, -0.22f, 0.35f, BLADE + 0.4f, 0.22f, WHITE, 0.9f * a);
            for (int side = -1; side <= 1; side += 2)
                for (int f = 0; f < 3; f++)
                {
                    float ang = (25f + f * 25f) * Mth.DEG_TO_RAD;
                    float bx = side * 1.2f, by = BLADE + 0.15f;
                    float dx = side * Mth.sin(ang), dy = Mth.cos(ang);
                    float len = 1.1f - f * 0.2f, w = 0.18f;
                    float mx = bx + dx * len * 0.55f, my = by + dy * len * 0.55f, px = -dy * w, py = dx * w;
                    quad(vc, m, bx, by, 0, mx + px, my + py, 0, bx + dx * len, by + dy * len, 0, mx - px, my - py, 0, f == 1 ? WHITE : GOLD, 0.75f * a);
                }
            // Cabo e pomo.
            box(vc, m, -0.12f, BLADE + 0.3f, -0.12f, 0.12f, BLADE + 1.6f, 0.12f, DEEP, 0.85f * a);
            gem(vc, m, 0, BLADE + 1.9f, 0, 0.3f, WHITE, 0.95f * a, age);
            pose.popPose();
        }
        super.render(blade, yaw, partialTick, pose, buffers, light);
    }

    /** Lâmina de ponta em y = 0 até a guarda, seção em losango (largura e espessura escaladas). */
    private static void blade(VertexConsumer vc, Matrix4f m, float scale, float thick, float[] c, float a)
    {
        int n = 8;
        for (int i = 0; i < n; i++)
        {
            float y0 = BLADE * i / n, y1 = BLADE * (i + 1) / n;
            float w0 = width(y0) * scale, w1 = width(y1) * scale, t0 = thick * Math.min(1f, y0 / 1.2f + 0.1f), t1 = thick * Math.min(1f, y1 / 1.2f + 0.1f);
            for (int sx = -1; sx <= 1; sx += 2)
                for (int sz = -1; sz <= 1; sz += 2)
                    quad(vc, m, sx * w0, y0, 0, sx * w1, y1, 0, 0, y1, sz * t1, 0, y0, sz * t0, c, a);
        }
    }

    private static float width(float y)
    {
        return y < 1.2f ? 0.45f * (y / 1.2f) : 0.45f - (y - 1.2f) * 0.012f;
    }

    private static void box(VertexConsumer vc, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, float[] c, float a)
    {
        quad(vc, m, x0, y0, z0, x1, y0, z0, x1, y1, z0, x0, y1, z0, c, a);
        quad(vc, m, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, c, a);
        quad(vc, m, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, c, a);
        quad(vc, m, x1, y0, z0, x1, y0, z1, x1, y1, z1, x1, y1, z0, c, a);
        quad(vc, m, x0, y1, z0, x1, y1, z0, x1, y1, z1, x0, y1, z1, c, a);
        quad(vc, m, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, c, a);
    }

    /** Octaedro girando (o cristal do pomo). */
    private static void gem(VertexConsumer vc, Matrix4f m, float x, float y, float z, float r, float[] c, float a, float age)
    {
        float s = Mth.sin(age * 0.1f), co = Mth.cos(age * 0.1f);
        float[][] eq = {{co * r, 0, s * r}, {-s * r, 0, co * r}, {-co * r, 0, -s * r}, {s * r, 0, -co * r}};
        for (int i = 0; i < 4; i++)
        {
            float[] p = eq[i], q = eq[(i + 1) % 4];
            for (int v = -1; v <= 1; v += 2)
                quad(vc, m, x + p[0], y + p[1], z + p[2], x + q[0], y + q[1], z + q[2], x, y + v * r * 1.4f, z, x, y + v * r * 1.4f, z, c, a);
        }
    }

    private static void quad(VertexConsumer vc, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, float x2, float y2, float z2,
                             float x3, float y3, float z3, float[] c, float a)
    {
        TideSpearRenderer.quad(vc, m, x0, y0, z0, x1, y1, z1, x2, y2, z2, x3, y3, z3, c, a);
    }

    @Override
    public ResourceLocation getTextureLocation(JudgmentBladeEntity blade)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

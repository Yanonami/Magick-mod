package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.GlacialClawEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

/**
 * Garra Glacial: três lâminas curvas de cristal no plano de frente para o jogador, rasgando em
 * diagonal de cima-direita para baixo-esquerda, uma depois da outra. Cada lâmina tem camadas (borda
 * azul, miolo branco), afina nas pontas e tem lascas de gelo na borda de fora; o rastro some depois.
 */
public class GlacialClawRenderer extends EntityRenderer<GlacialClawEntity>
{
    static final float[] DEEP = EnergyShapes.rgb(0x2E6FA8), ICE = EnergyShapes.rgb(0x6FD3FF), PALE = EnergyShapes.rgb(0xBFE8FF),
            WHITE = EnergyShapes.rgb(0xEAFBFF);
    private static final int STEPS = 18;

    public GlacialClawRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(GlacialClawEntity claw, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = claw.tickCount + partialTick;
        float fade = 1f - Mth.clamp((age - GlacialClawEntity.HIT - 3) / 7f, 0f, 1f);
        if (fade <= 0f)
            return;
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-claw.getYRot()));
        pose.mulPose(Axis.XP.rotationDegrees(claw.getXRot()));
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        for (int k = 0; k < 3; k++)
        {
            float reveal = Mth.clamp((age - k * 0.7f) / 3f, 0f, 1f);
            if (reveal <= 0f)
                continue;
            float off = (k - 1) * 0.65f;
            blade(vc, m, off, reveal, 0.28f, 0.06f, DEEP, 0.35f * fade);
            blade(vc, m, off, reveal, 0.17f, 0.03f, ICE, 0.65f * fade);
            blade(vc, m, off, reveal, 0.07f, 0.0f, WHITE, 0.95f * fade);
            shards(vc, m, off, reveal, age, PALE, 0.8f * fade);
        }
        pose.popPose();
        super.render(claw, yaw, partialTick, pose, buffers, light);
    }

    /** Ponto da lâmina k no parâmetro t (0..1): arco em diagonal, deslocado de off para o lado. */
    private static float[] at(float off, float t)
    {
        float s = t * 2f - 1f;                                                  // -1..1
        float x = -s * 1.5f + off * 0.7071f, y = -s * 1.5f - off * 0.7071f;
        float bow = (1f - s * s) * 0.55f;                                       // curva para fora (para a direita-baixo)
        return new float[] {x + bow * 0.7071f, y - bow * 0.7071f, -bow * 0.6f};
    }

    private static float taper(float t)
    {
        return Mth.sin(t * Mth.PI);
    }

    private static void blade(VertexConsumer vc, Matrix4f m, float off, float reveal, float width, float depth, float[] c, float alpha)
    {
        int n = Math.max(1, (int) (STEPS * reveal));
        for (int i = 0; i < n; i++)
        {
            float t0 = i / (float) STEPS, t1 = (i + 1) / (float) STEPS;
            float[] p0 = at(off, t0), p1 = at(off, t1);
            float w0 = width * taper(t0), w1 = width * taper(t1);
            // A ponta que está surgindo brilha mais.
            float a0 = alpha * (0.5f + 0.5f * t0 / Math.max(0.01f, reveal)), a1 = alpha * (0.5f + 0.5f * t1 / Math.max(0.01f, reveal));
            for (float z : new float[] {depth, -depth})
            {
                vc.vertex(m, p0[0] - w0 * 0.7071f, p0[1] + w0 * 0.7071f, p0[2] + z).color(c[0], c[1], c[2], a0).endVertex();
                vc.vertex(m, p0[0] + w0 * 0.7071f, p0[1] - w0 * 0.7071f, p0[2] + z).color(c[0], c[1], c[2], a0).endVertex();
                vc.vertex(m, p1[0] + w1 * 0.7071f, p1[1] - w1 * 0.7071f, p1[2] + z).color(c[0], c[1], c[2], a1).endVertex();
                vc.vertex(m, p1[0] - w1 * 0.7071f, p1[1] + w1 * 0.7071f, p1[2] + z).color(c[0], c[1], c[2], a1).endVertex();
            }
        }
    }

    /** Lascas de cristal (triângulos) espetando da borda de fora da lâmina. */
    private static void shards(VertexConsumer vc, Matrix4f m, float off, float reveal, float age, float[] c, float alpha)
    {
        for (int i = 1; i < 9; i++)
        {
            float t = i / 9f;
            if (t > reveal)
                break;
            float[] p = at(off, t);
            float len = 0.18f + 0.22f * taper(t) * (0.6f + 0.4f * Mth.sin(i * 2.3f));
            float bx = p[0] + 0.2f * taper(t) * 0.7071f, by = p[1] - 0.2f * taper(t) * 0.7071f;
            float tx = bx + len * 0.7071f + 0.1f, ty = by - len * 0.7071f + 0.1f;
            vc.vertex(m, bx - 0.05f, by - 0.05f, p[2]).color(c[0], c[1], c[2], alpha).endVertex();
            vc.vertex(m, bx + 0.05f, by + 0.05f, p[2]).color(c[0], c[1], c[2], alpha).endVertex();
            vc.vertex(m, tx, ty, p[2] - 0.05f).color(c[0], c[1], c[2], alpha * 0.4f).endVertex();
            vc.vertex(m, tx, ty, p[2] - 0.05f).color(c[0], c[1], c[2], alpha * 0.4f).endVertex();
        }
    }

    @Override
    public ResourceLocation getTextureLocation(GlacialClawEntity claw)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.TideSpearEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

/**
 * Lança de Maré em 3D, apontando para +Z: haste de água (prisma de seis lados) dentro de uma casca
 * translúcida, ponta afiada com duas farpas, duas correntes em espiral girando em volta da haste e uma
 * esteira em cone atrás. Tudo escala com o tamanho da lança.
 */
public class TideSpearRenderer extends EntityRenderer<TideSpearEntity>
{
    static final float[] DEEP = EnergyShapes.rgb(0x1A4FBF), WATER = EnergyShapes.rgb(0x2F8CFF), FOAM = EnergyShapes.rgb(0xD6F0FF),
            TEAL = EnergyShapes.rgb(0x3FD0E0);

    public TideSpearRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(TideSpearEntity spear, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = spear.tickCount + partialTick;
        float s = spear.size();
        pose.pushPose();
        pose.translate(0, spear.getBbHeight() / 2, 0);
        pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, spear.yRotO, spear.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(-Mth.lerp(partialTick, spear.xRotO, spear.getXRot())));
        float grow = Math.min(1f, age / 3f);
        pose.scale(s * grow, s * grow, s * grow);
        draw(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), age);
        pose.popPose();
        super.render(spear, yaw, partialTick, pose, buffers, light);
    }

    /** A lança em tamanho 1 (cerca de 2,3 blocos), centrada na origem, ponta em +Z. */
    static void draw(VertexConsumer vc, Matrix4f m, float age)
    {
        float spin = age * 0.35f;
        // Esteira: cone se abrindo para trás e sumindo.
        prism(vc, m, -1.1f, -2.0f, 0.14f, 0.32f, 8, spin, DEEP, 0.35f, 0f);
        // Casca d'água e haste.
        prism(vc, m, -1.1f, 0.55f, 0.15f, 0.15f, 8, spin, WATER, 0.3f, 0.3f);
        prism(vc, m, -1.1f, 0.55f, 0.07f, 0.07f, 6, 0, FOAM, 0.85f, 0.85f);
        // Colar e ponta.
        prism(vc, m, 0.45f, 0.6f, 0.13f, 0.2f, 6, 0, TEAL, 0.8f, 0.8f);
        prism(vc, m, 0.6f, 1.25f, 0.2f, 0f, 6, 0, FOAM, 0.9f, 0.9f);
        prism(vc, m, 0.6f, 1.35f, 0.3f, 0f, 6, 0, WATER, 0.35f, 0.2f);
        // Farpas.
        for (int side = -1; side <= 1; side += 2)
        {
            float x = side * 0.32f;
            quad(vc, m, side * 0.12f, 0, 0.7f, side * 0.12f, 0, 0.95f, x, 0, 0.55f, x, 0, 0.55f, FOAM, 0.8f);
        }
        // Correntes em espiral (duas fitas, defasadas de meia volta).
        int steps = 28;
        for (int h = 0; h < 2; h++)
            for (int i = 0; i < steps; i++)
            {
                float z0 = -1.5f + 2f * i / steps, z1 = -1.5f + 2f * (i + 1) / steps;
                float t0 = z0 * 5f - spin * 2f + h * Mth.PI, t1 = z1 * 5f - spin * 2f + h * Mth.PI;
                float r0 = 0.22f + 0.06f * Mth.sin(z0 * 3f + age * 0.4f), r1 = 0.22f + 0.06f * Mth.sin(z1 * 3f + age * 0.4f);
                float a0 = Mth.clamp((z0 + 1.5f) / 0.8f, 0f, 1f) * 0.75f, a1 = Mth.clamp((z1 + 1.5f) / 0.8f, 0f, 1f) * 0.75f;
                float w = 0.05f;
                float[] c = h == 0 ? FOAM : TEAL;
                vc.vertex(m, Mth.cos(t0) * r0, Mth.sin(t0) * r0 - w, z0).color(c[0], c[1], c[2], a0).endVertex();
                vc.vertex(m, Mth.cos(t0) * r0, Mth.sin(t0) * r0 + w, z0).color(c[0], c[1], c[2], a0).endVertex();
                vc.vertex(m, Mth.cos(t1) * r1, Mth.sin(t1) * r1 + w, z1).color(c[0], c[1], c[2], a1).endVertex();
                vc.vertex(m, Mth.cos(t1) * r1, Mth.sin(t1) * r1 - w, z1).color(c[0], c[1], c[2], a1).endVertex();
            }
    }

    /** Prisma (ou cone, se um raio é 0) ao longo de Z, de z0 a z1, com raios r0 e r1 e alfas a0 e a1. */
    static void prism(VertexConsumer vc, Matrix4f m, float z0, float z1, float r0, float r1, int sides, float rot, float[] c, float a0, float a1)
    {
        for (int i = 0; i < sides; i++)
        {
            float t0 = rot + i * Mth.TWO_PI / sides, t1 = rot + (i + 1) * Mth.TWO_PI / sides;
            vc.vertex(m, Mth.cos(t0) * r0, Mth.sin(t0) * r0, z0).color(c[0], c[1], c[2], a0).endVertex();
            vc.vertex(m, Mth.cos(t1) * r0, Mth.sin(t1) * r0, z0).color(c[0], c[1], c[2], a0).endVertex();
            vc.vertex(m, Mth.cos(t1) * r1, Mth.sin(t1) * r1, z1).color(c[0], c[1], c[2], a1).endVertex();
            vc.vertex(m, Mth.cos(t0) * r1, Mth.sin(t0) * r1, z1).color(c[0], c[1], c[2], a1).endVertex();
        }
    }

    static void quad(VertexConsumer vc, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, float x2, float y2, float z2,
                     float x3, float y3, float z3, float[] c, float a)
    {
        vc.vertex(m, x0, y0, z0).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x1, y1, z1).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x2, y2, z2).color(c[0], c[1], c[2], a).endVertex();
        vc.vertex(m, x3, y3, z3).color(c[0], c[1], c[2], a).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(TideSpearEntity spear)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

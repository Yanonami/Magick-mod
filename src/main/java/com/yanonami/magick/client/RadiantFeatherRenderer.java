package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.RadiantFeatherEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

/** Pena Radiante: haste e plumas (em dois planos cruzados) douradas na base e brancas na ponta, com rastro de luz. */
public class RadiantFeatherRenderer extends EntityRenderer<RadiantFeatherEntity>
{
    static final float[] DEEP = EnergyShapes.rgb(0xD08A1A), GOLD = EnergyShapes.rgb(0xFFC63A), WHITE = EnergyShapes.rgb(0xFFFBE6);

    public RadiantFeatherRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(RadiantFeatherEntity feather, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = feather.tickCount + partialTick;
        pose.pushPose();
        pose.translate(0, feather.getBbHeight() / 2, 0);
        pose.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, feather.yRotO, feather.getYRot())));
        pose.mulPose(Axis.XP.rotationDegrees(-Mth.lerp(partialTick, feather.xRotO, feather.getXRot())));
        pose.mulPose(Axis.ZP.rotation(age * 0.3f));
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        TideSpearRenderer.prism(vc, m, -1.4f, -0.45f, 0.02f, 0.12f, 6, 0, GOLD, 0f, 0.35f);       // rastro
        TideSpearRenderer.prism(vc, m, -0.45f, 0.5f, 0.025f, 0.01f, 4, 0, WHITE, 0.9f, 0.9f);   // haste
        for (int plane = 0; plane < 2; plane++)
        {
            pose.pushPose();
            pose.mulPose(Axis.ZP.rotationDegrees(plane * 90));
            Matrix4f p = pose.last().pose();
            vane(vc, p, 0.17f, GOLD, 0.6f);
            vane(vc, p, 0.08f, WHITE, 0.85f);
            pose.popPose();
        }
        pose.popPose();
        super.render(feather, yaw, partialTick, pose, buffers, light);
    }

    /** Plumas: faixa ao longo da haste, larga no meio, fina nas pontas, levemente curvada para trás. */
    static void vane(VertexConsumer vc, Matrix4f m, float width, float[] c, float alpha)
    {
        int n = 10;
        for (int i = 0; i < n; i++)
        {
            float t0 = i / (float) n, t1 = (i + 1) / (float) n;
            float z0 = -0.35f + t0 * 0.85f, z1 = -0.35f + t1 * 0.85f;
            float w0 = width * (float) Math.pow(Mth.sin(t0 * Mth.PI), 0.6), w1 = width * (float) Math.pow(Mth.sin(t1 * Mth.PI), 0.6);
            float b0 = w0 * 0.4f, b1 = w1 * 0.4f;
            float a0 = alpha * (0.6f + 0.4f * t0), a1 = alpha * (0.6f + 0.4f * t1);
            vc.vertex(m, -w0, 0, z0 - b0).color(c[0], c[1], c[2], a0).endVertex();
            vc.vertex(m, w0, 0, z0 - b0).color(c[0], c[1], c[2], a0).endVertex();
            vc.vertex(m, w1, 0, z1 - b1).color(c[0], c[1], c[2], a1).endVertex();
            vc.vertex(m, -w1, 0, z1 - b1).color(c[0], c[1], c[2], a1).endVertex();
        }
    }

    @Override
    public ResourceLocation getTextureLocation(RadiantFeatherEntity feather)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

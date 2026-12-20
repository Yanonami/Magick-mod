package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.WinterDragonEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

import static com.yanonami.magick.client.GlacialClawRenderer.*;

/**
 * Dragão do Inverno: o modelo animado (girando em volta do pescoço), o portal de gelo de onde ele sai
 * (anéis girando atrás da cabeça, de frente para onde ela olha) e o cone de nevasca saindo da boca.
 */
public class WinterDragonRenderer extends SpellBeastRenderer<WinterDragonEntity>
{
    public WinterDragonRenderer(EntityRendererProvider.Context context)
    {
        super(context, new WinterDragonModel(context.bakeLayer(WinterDragonModel.LAYER)), "winter_dragon",
                WinterDragonEntity.SCALE, 0.92f, 0.5f);
    }

    @Override
    public boolean shouldRender(WinterDragonEntity dragon, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(WinterDragonEntity dragon, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        super.render(dragon, yaw, partialTick, pose, buffers, light);
        float age = dragon.tickCount + partialTick;
        float y = Mth.rotLerp(partialTick, dragon.yRotO, dragon.getYRot()), p = Mth.lerp(partialTick, dragon.xRotO, dragon.getXRot());
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(-y));
        pose.mulPose(Axis.XP.rotationDegrees(p));

        // Portal atrás do pescoço: anéis de frente para a direção da cabeça.
        float open = Mth.clamp(age / 6f, 0f, 1f) * (1f - Mth.clamp((age - WinterDragonEntity.LIFE + 8) / 8f, 0f, 1f));
        if (open > 0f)
        {
            pose.pushPose();
            pose.translate(0, 0.1f, -1.4f);
            pose.mulPose(Axis.XP.rotationDegrees(90));
            pose.mulPose(Axis.YP.rotation(age * 0.08f));
            Matrix4f m = pose.last().pose();
            float r = 2.4f * open;
            RuneMark.disc(vc, m, r, DEEP, 0.5f * open);
            RuneMark.ring(vc, m, r, 0.18f, ICE, 0.7f * open);
            RuneMark.ring(vc, m, r * 0.75f, 0.08f, WHITE, 0.6f * open);
            for (int i = 0; i < 8; i++)
            {
                float t = i * Mth.TWO_PI / 8;
                RuneMark.bar(vc, m, Mth.cos(t) * r * 0.75f, Mth.sin(t) * r * 0.75f, Mth.cos(t) * r * 1.15f, Mth.sin(t) * r * 1.15f, 0.08f, PALE, 0.8f * open);
            }
            pose.popPose();
        }

        // Nevasca: dois cones girando, abrindo para a frente a partir da boca.
        if (age >= WinterDragonEntity.EMERGE && age < WinterDragonEntity.BREATH_END + 3)
        {
            float on = Mth.clamp((age - WinterDragonEntity.EMERGE) / 4f, 0f, 1f)
                    * (1f - Mth.clamp((age - WinterDragonEntity.BREATH_END) / 3f, 0f, 1f));
            float flick = 0.85f + 0.15f * Mth.sin(age * 3.1f);
            Matrix4f m = pose.last().pose();
            float z0 = WinterDragonEntity.MOUTH, len = 10f * on;
            TideSpearRenderer.prism(vc, m, z0, z0 + len, 0.35f, 2.6f, 12, age * 0.3f, ICE, 0.45f * on * flick, 0f);
            TideSpearRenderer.prism(vc, m, z0, z0 + len * 0.8f, 0.2f, 1.6f, 10, -age * 0.45f, WHITE, 0.55f * on * flick, 0f);
            TideSpearRenderer.prism(vc, m, z0, z0 + len * 0.5f, 0.12f, 0.7f, 8, age * 0.6f, WHITE, 0.8f * on, 0f);
        }
        pose.popPose();
    }
}

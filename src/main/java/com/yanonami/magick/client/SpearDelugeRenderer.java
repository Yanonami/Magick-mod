package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.SpearDelugeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

import static com.yanonami.magick.client.TideSpearRenderer.*;

/**
 * Dilúvio de Lanças: a marca de runas no chão (em azul) e, no alto, o redemoinho: braços em espiral
 * girando, anéis de espuma e um funil d'água descendo do centro. Surge, gira mais rápido durante a
 * chuva de lanças e se desfaz depois da lança final.
 */
public class SpearDelugeRenderer extends EntityRenderer<SpearDelugeEntity>
{
    public SpearDelugeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(SpearDelugeEntity deluge, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public void render(SpearDelugeEntity deluge, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = deluge.tickCount + partialTick;
        float appear = Math.min(1f, age / SpearDelugeEntity.FORM);
        float fade = 1f - Mth.clamp((age - SpearDelugeEntity.FINAL - 8) / 20f, 0f, 1f);
        if (fade <= 0f)
            return;
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);

        pose.pushPose();
        pose.translate(0, 0.03, 0);
        float urgency = Mth.clamp(age / SpearDelugeEntity.FINAL, 0f, 1f);
        RuneMark.draw(vc, pose.last().pose(), SpearDelugeEntity.RADIUS, age, appear * fade, urgency, DEEP, WATER, FOAM);
        pose.popPose();

        pose.pushPose();
        pose.translate(0, deluge.height(), 0);
        float raining = age > SpearDelugeEntity.FORM && age < SpearDelugeEntity.FINAL + 4 ? 1f : 0f;
        float spin = age * (0.06f + 0.06f * raining);
        pose.mulPose(Axis.YP.rotation(spin));
        Matrix4f m = pose.last().pose();
        float r = (SpearDelugeEntity.RADIUS + 1.5f) * appear;
        float a = appear * fade;
        // Disco escuro e anéis.
        RuneMark.disc(vc, m, r, DEEP, 0.45f * a);
        RuneMark.ring(vc, m, r, 0.25f, WATER, 0.5f * a);
        RuneMark.ring(vc, m, r * 0.7f, 0.12f, FOAM, 0.55f * a);
        RuneMark.ring(vc, m, r * 0.35f, 0.1f, FOAM, 0.7f * a);
        // Braços em espiral (de fora para dentro).
        for (int arm = 0; arm < 5; arm++)
        {
            float base = arm * Mth.TWO_PI / 5;
            for (int i = 0; i < 16; i++)
            {
                float t0 = i / 16f, t1 = (i + 1) / 16f;
                float r0 = r * (1f - t0 * 0.9f), r1 = r * (1f - t1 * 0.9f);
                float an0 = base + t0 * 3f, an1 = base + t1 * 3f;
                RuneMark.bar(vc, m, Mth.cos(an0) * r0, Mth.sin(an0) * r0, Mth.cos(an1) * r1, Mth.sin(an1) * r1,
                        0.18f * (1f - t0 * 0.6f), i % 4 == 0 ? FOAM : TEAL, 0.65f * a);
            }
        }
        // Funil descendo do centro (Z da pose apontando para baixo).
        pose.mulPose(Axis.XP.rotationDegrees(90));
        Matrix4f f = pose.last().pose();
        float drop = 1.5f + 2f * raining + Mth.sin(age * 0.4f) * 0.3f;
        prism(vc, f, 0f, drop, r * 0.35f, 0.15f, 10, spin * 2f, WATER, 0.5f * a, 0.1f * a);
        prism(vc, f, 0f, drop * 0.8f, r * 0.2f, 0.06f, 8, -spin * 3f, FOAM, 0.5f * a, 0.1f * a);
        pose.popPose();
        super.render(deluge, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(SpearDelugeEntity deluge)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

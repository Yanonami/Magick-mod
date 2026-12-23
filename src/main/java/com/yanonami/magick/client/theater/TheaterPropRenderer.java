package com.yanonami.magick.client.theater;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.ForbiddenRenderers;
import com.yanonami.magick.theater.TheaterPropEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import static com.yanonami.magick.theater.TheaterPropEntity.*;

/**
 * Os objetos de cena do teatro: a carta (deitada, girando), a bola de enchimento (sempre de frente), a agulha que cai
 * do alto no tick do golpe, o fio esticado que varre o palco e a mão do Convite (a mão esquerda do modelo de
 * Tessaloth, saindo do chão e fechando os dedos sobre o jogador).
 */
public class TheaterPropRenderer extends EntityRenderer<TheaterPropEntity>
{
    static final ResourceLocation SHEET = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/theater_props.png");
    private static final float[] STRING = {0.95f, 0.9f, 1f}, STRING_END = {0.8f, 0.2f, 0.3f};
    private static final float HAND_SCALE = 4f;

    private final TessalothModel hands;

    public TheaterPropRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        hands = new TessalothModel(context.bakeLayer(TessalothModel.LAYER));
        shadowRadius = 0;
    }

    /** Um quadrado no plano XY local, de (x0,y0) a (x1,y1), com as coordenadas da textura. */
    static void quad(PoseStack pose, VertexConsumer vc, float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1, int light, float shade)
    {
        var m = pose.last().pose();
        var n = pose.last().normal();
        vc.vertex(m, x0, y0, 0).color(shade, shade, shade, 1).uv(u0, v1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(n, 0, 0, 1).endVertex();
        vc.vertex(m, x1, y0, 0).color(shade, shade, shade, 1).uv(u1, v1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(n, 0, 0, 1).endVertex();
        vc.vertex(m, x1, y1, 0).color(shade, shade, shade, 1).uv(u1, v0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(n, 0, 0, 1).endVertex();
        vc.vertex(m, x0, y1, 0).color(shade, shade, shade, 1).uv(u0, v0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(n, 0, 0, 1).endVertex();
    }

    @Override
    public void render(TheaterPropEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.age(partial);
        int lit = LightTexture.pack(Math.max(10, LightTexture.block(light)), LightTexture.sky(light));
        pose.pushPose();
        switch (e.kind())
        {
            case CARD -> {
                Vec3 v = e.aim();
                pose.mulPose(Axis.YP.rotationDegrees((float) (Mth.atan2(v.x, v.z) * Mth.RAD_TO_DEG)));
                pose.mulPose(Axis.YP.rotationDegrees(age * 40));
                pose.mulPose(Axis.XP.rotationDegrees(90));
                quad(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(SHEET)), -0.3f, -0.42f, 0.3f, 0.42f, 0, 0, 10 / 32f, 14 / 32f, LightTexture.FULL_BRIGHT, 1);
            }
            case GLOB -> {
                pose.mulPose(entityRenderDispatcher.cameraOrientation());
                pose.mulPose(Axis.ZP.rotationDegrees(age * 25));
                quad(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(SHEET)), -0.4f, -0.4f, 0.4f, 0.4f, 12 / 32f, 0, 20 / 32f, 8 / 32f, lit, 1);
            }
            case NEEDLE -> {
                // Cai do alto nos últimos ticks do aviso e fica cravada até sumir.
                float drop = Mth.clamp((age - NEEDLE_WARN + 8) / 8f, 0, 1);
                if (drop > 0)
                {
                    pose.translate(0, 24 * (1 - drop * drop) - 0.6f, 0);
                    for (int i = 0; i < 2; i++)
                    {
                        pose.mulPose(Axis.YP.rotationDegrees(90));
                        quad(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(SHEET)), -0.18f, 0, 0.18f, 5.5f, 24 / 32f, 0, 26 / 32f, 1, LightTexture.FULL_BRIGHT, 1);
                    }
                }
            }
            case STRING -> {
                Vec3 dir = e.aim(), side = new Vec3(-dir.z, 0, dir.x);
                float k = stringAt(age);
                Vec3 c = dir.scale((k * 2 - 1) * STRING_HALF).add(0, STRING_HEIGHT, 0);
                // Antes de correr, o fio treme no lugar.
                if (age < 10)
                    c = c.add(0, Mth.sin(age * 2.5f) * 0.1f, 0);
                ForbiddenRenderers.beam(pose, buffers, c.add(side.scale(STRING_HALF)), c.subtract(side.scale(STRING_HALF)), 0.05f, STRING, STRING_END, 1f);
            }
            case HAND -> hand(e, age, pose, buffers, lit);
        }
        pose.popPose();
        super.render(e, yaw, partial, pose, buffers, light);
    }

    /** A mão sobe do chão em volta do jogador, os dedos se fecham sobre ele e ela afunda (o servidor o leva junto). */
    private void hand(TheaterPropEntity e, float age, PoseStack pose, MultiBufferSource buffers, int lit)
    {
        Vec3 look = e.aim();
        ModelPart hand = hands.p("hand_l");
        hands.root().getAllParts().forEach(ModelPart::resetPose);
        hand.setPos(0, 0, 0);
        float rise = Mth.clamp(age / HAND_RISE, 0, 1), close = Mth.clamp((age - HAND_GRAB + 6) / 6f, 0, 1);
        for (int k = 0; k < 4; k++)
            hands.p("finger_l" + k).xRot = -0.15f - 1.35f * close;
        float wiggle = age < HAND_GRAB ? Mth.sin(age * 0.6f) * 0.08f : 0;
        pose.mulPose(Axis.YP.rotationDegrees((float) (Mth.atan2(look.x, look.z) * Mth.RAD_TO_DEG)));
        // Sai do chão na frente do jogador, inclinada sobre ele.
        pose.translate(0, -5.5f * (1 - rise * rise * (3 - 2 * rise)), 1.3f);
        pose.mulPose(Axis.XP.rotationDegrees(-10 - 10 * close + wiggle * Mth.RAD_TO_DEG));
        pose.scale(HAND_SCALE, HAND_SCALE, HAND_SCALE);
        hand.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TessalothRenderer.TEXTURE)), lit, OverlayTexture.NO_OVERLAY);
        hand.render(pose, buffers.getBuffer(RenderType.eyes(TessalothRenderer.GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
    }

    @Override
    public ResourceLocation getTextureLocation(TheaterPropEntity e)
    {
        return SHEET;
    }
}

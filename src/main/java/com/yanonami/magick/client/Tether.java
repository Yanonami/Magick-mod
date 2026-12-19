package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * Língua, cipó e afins: uma tira grossa que estica de um ponto da criatura até o alvo.
 * Desenhada no espaço do renderizador (origem nos pés da criatura).
 */
public final class Tether
{
    private Tether() {}

    /**
     * @param from    saída, em blocos, relativa aos pés e já virada para a frente do corpo (x lado, y altura, z frente)
     * @param stretch 0..1, quanto do caminho até o alvo ela já cobriu
     * @param wave    ondulação do meio (0 = reta), para cipós
     */
    public static void draw(LivingEntity owner, Entity target, float partialTick, PoseStack pose, MultiBufferSource buffers, int light,
                            Vec3 from, float stretch, TextureAtlasSprite sprite, float r, float g, float b, float width, float tip, float wave)
    {
        float bodyYaw = Mth.rotLerp(partialTick, owner.yBodyRotO, owner.yBodyRot) * Mth.DEG_TO_RAD;
        Vec3 start = new Vec3(from.x * Mth.cos(bodyYaw) - from.z * Mth.sin(bodyYaw), from.y, from.x * Mth.sin(bodyYaw) + from.z * Mth.cos(bodyYaw));
        Vec3 aim = target.getPosition(partialTick).add(0, target.getBbHeight() * 0.55, 0).subtract(owner.getPosition(partialTick)).subtract(start);
        float full = (float) aim.length();
        float length = full * stretch;
        float yRot = (float) Mth.atan2(aim.x, aim.z);
        float xRot = (float) -Math.asin(aim.y / Math.max(1e-4, full));

        pose.pushPose();
        pose.translate(start.x, start.y, start.z);
        pose.mulPose(Axis.YP.rotation(yRot));
        pose.mulPose(Axis.XP.rotation(xRot));
        VertexConsumer vc = buffers.getBuffer(BoxDrawer.renderType());
        int pieces = Math.max(1, (int) (length / 0.35f));
        float age = owner.tickCount + partialTick;
        for (int i = 0; i < pieces; i++)
        {
            float z0 = length * i / pieces, z1 = length * (i + 1) / pieces;
            float t = (i + 0.5f) / pieces;
            float off = wave * Mth.sin(t * Mth.PI) * Mth.sin(age * 0.6f + t * 8f);
            BoxDrawer.box(pose, vc, -width + off, -width * 0.7f, z0, width + off, width * 0.7f, z1 + 0.02f, sprite, r, g, b, light);
        }
        if (tip > 0f)
            BoxDrawer.box(pose, vc, -tip, -tip * 0.8f, length - tip * 2f, tip, tip * 0.8f, length + tip * 0.5f, sprite, r, g * 1.05f, b * 1.05f, light);
        pose.popPose();
    }
}

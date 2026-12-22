package com.yanonami.magick.client.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.boss.VelmorathEntity;
import com.yanonami.magick.client.Bolts;
import com.yanonami.magick.client.EnergyShapes;
import com.yanonami.magick.client.MagickRenderTypes;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.List;

import static com.yanonami.magick.boss.VelmorathEntity.*;

/** Velmorath, o raio do dedo e os rasgos de luz da morte. */
public class VelmorathRenderer extends EntityRenderer<VelmorathEntity>
{
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/velmorath.png"),
            GLOW = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/velmorath_glow.png");
    private static final float[] VIOLET = EnergyShapes.rgb(0x7A3CFF), SUN = EnergyShapes.rgb(0xFF8A1E),
            RED = EnergyShapes.rgb(0xE0340A), YELLOW = EnergyShapes.rgb(0xFFE27A);

    private final VelmorathModel model;

    public VelmorathRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        model = new VelmorathModel(context.bakeLayer(VelmorathModel.LAYER));
        shadowRadius = 1.4f;
    }

    @Override
    public void render(VelmorathEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partial, body = e.isAddedToWorld() ? Mth.rotLerp(partial, e.yRotO, e.getYRot()) : e.yBodyRot;
        float headYaw = Mth.wrapDegrees(Mth.rotLerp(partial, e.yHeadRotO, e.yHeadRot) - body), pitch = Mth.lerp(partial, e.xRotO, e.getXRot());
        // No mundo ele olha bem nos olhos de quem vê (no compêndio, segue o mouse).
        var camera = net.minecraft.client.Minecraft.getInstance().getCameraEntity();
        if (camera != null && e.isAddedToWorld())
        {
            Vec3 d = camera.getEyePosition(partial).subtract(e.getPosition(partial).add(0, 5, 0));
            headYaw = Mth.wrapDegrees((float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90f - body);
            pitch = (float) (-Mth.atan2(d.y, d.horizontalDistance()) * Mth.RAD_TO_DEG);
        }
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(180 - body));
        pose.scale(-1, -1, 1);
        pose.translate(0, -1.501f, 0);
        model.setupAnim(e, 0, 0, age, headYaw, pitch);
        if (e.stage() == HUNT)
        {
            // Os mesmos passos de cima, sem a câmera: onde a lâmpada está no mundo.
            PoseStack world = new PoseStack();
            world.mulPose(Axis.YP.rotationDegrees(180 - body));
            world.scale(-1, -1, 1);
            world.translate(0, -1.501f, 0);
            model.toLantern(world);
            org.joml.Vector3f at = world.last().pose().transformPosition(new org.joml.Vector3f());
            HuntCamera.focus(e.getPosition(partial).add(at.x, at.y, at.z), e.stageTime(age));
        }
        int lit = LightTexture.pack(Math.max(7, LightTexture.block(light)), LightTexture.sky(light));
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), lit, OverlayTexture.pack(0f, e.hurtTime > 0 && e.stage() != DYING), 1, 1, 1, 1);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        pose.popPose();

        float point = e.attackTime(POINT, age);
        if (point > 8 && point < POINT_FIRE + 10)
        {
            float[] color = e.stage() == VelmorathEntity.SUN ? SUN : VIOLET;
            Vec3 self = e.getPosition(partial), from = e.fingertip(self).subtract(self), to = e.aim().subtract(self);
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            if (point < POINT_FIRE)
                // Aviso: um fio que engrossa quando a mira trava.
                Bolts.strip(vc, pose.last().pose(), List.of(from, to), point < POINT_LOCK ? 0.04f : 0.12f, color, point < POINT_LOCK ? 0.5f : 0.9f);
            else
            {
                float k = 1 - (point - POINT_FIRE) / 10;
                Bolts.strip(vc, pose.last().pose(), List.of(from, to), 1.3f * k, color, 0.6f);
                Bolts.strip(vc, pose.last().pose(), List.of(from, to), 0.45f * k, Bolts.CORE, 1f);
                Bolts.bolt(vc, pose.last().pose(), from, to, e.tickCount, 0.08f, color, k, 3);
            }
        }
        float juggle = e.attackTime(JUGGLE, age), flame = e.attackTime(FLAME, age);
        Vec3 look = Vec3.directionFromRotation(0, body);
        if (juggle > 0 && juggle < JUGGLE_FROM + JUGGLE_STEP * ORBS)
        {
            // As bolas que ele ainda não jogou giram na frente do peito.
            Vec3 side = look.yRot(-Mth.HALF_PI);
            for (int i = Math.max(0, Mth.ceil((juggle - JUGGLE_FROM) / JUGGLE_STEP)); i < ORBS; i++)
            {
                float a = age * 0.3f + i * Mth.TWO_PI / ORBS;
                Vec3 at = look.scale(1.7).add(side.scale(Mth.cos(a) * 1.5)).add(0, 4.9 + Mth.sin(a) * 1.5, 0);
                pose.pushPose();
                pose.translate(at.x, at.y, at.z);
                VelmorathOmenRenderer.orb(pose, buffers, age + i * 7, Mth.clamp(juggle / 12, 0, 1));
                pose.popPose();
            }
        }
        if (flame > FLAME_FROM && flame < FLAME_TO + 6)
        {
            // Fitas de fogo que se torcem; a ponta chega atrasada, como um chicote.
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            double reach = FLAME_REACH * Mth.clamp((flame - FLAME_FROM) / 6, 0, 1);
            for (int k = 0; k < 6; k++)
            {
                List<Vec3> pts = new java.util.ArrayList<>();
                for (int j = 0; j <= 16; j++)
                {
                    double far = 2.6 + (reach - 2.6) * j / 16;
                    Vec3 dir = Vec3.directionFromRotation(0, body + flameYaw(flame - (float) far * 0.35f));
                    float wave = j * 0.75f - age * 0.7f + k * 1.9f, wide = k == 0 ? 0.1f : 0.12f + j * 0.055f;
                    pts.add(dir.scale(far).add(dir.yRot(Mth.HALF_PI).scale(Mth.sin(wave) * wide)).add(0, Mth.lerp(Math.min(1, j / 9.0), 4.4, 1.1) + Mth.cos(wave * 0.8f) * wide, 0));
                }
                float fade = Mth.clamp((FLAME_TO + 6 - flame) / 6, 0, 1);
                Bolts.strip(vc, pose.last().pose(), pts, k == 0 ? 0.9f : 0.55f, k % 2 == 1 ? RED : SUN, 0.3f * fade);
                Bolts.strip(vc, pose.last().pose(), pts, k == 0 ? 0.22f : 0.1f, YELLOW, 0.5f * fade);
            }
        }
        if (e.stage() == DYING)
        {
            // Rasgos de luz saindo do peito, cada vez mais.
            float t = e.stageTime(age);
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            java.util.Random dice = new java.util.Random(e.getId());
            for (int i = 0; i < t / 6; i++)
            {
                Vec3 dir = new Vec3(dice.nextGaussian(), dice.nextGaussian(), dice.nextGaussian()).normalize().yRot(t * 0.02f);
                float len = Math.min(1, (t - i * 6) / 12) * (4 + dice.nextInt(5)) * Mth.clamp((DEATH_TICKS - t) / 8, 0, 1);
                Vec3 at = new Vec3(0, 3.4, 0);
                Bolts.strip(vc, pose.last().pose(), List.of(at, at.add(dir.scale(len))), 0.5f, i % 3 == 0 ? VIOLET : SUN, 0.35f);
                Bolts.strip(vc, pose.last().pose(), List.of(at, at.add(dir.scale(len))), 0.14f, Bolts.CORE, 0.8f);
            }
        }
        super.render(e, yaw, partial, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(VelmorathEntity e)
    {
        return TEXTURE;
    }
}

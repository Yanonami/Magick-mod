package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.IceSpikeEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Estaca de gelo 3D: um cristal de gelo translúcido em losango que afina até a ponta, com lascas
 * menores na base e um brilho frio no miolo. Em órbita, aparece crescendo, flutua no arco e aponta
 * para onde o dono mira; voando, aponta para onde vai; cravada, derrete encolhendo.
 */
public class IceSpikeRenderer extends EntityRenderer<IceSpikeEntity>
{
    /** Segmentos do cristal ao longo do eixo: início, fim e largura. A ponta fica em +Z. */
    private static final float[][] SEGMENTS = {
            {-0.45f, -0.3f, 0.11f},
            {-0.3f, -0.05f, 0.17f},
            {-0.05f, 0.2f, 0.14f},
            {0.2f, 0.38f, 0.1f},
            {0.38f, 0.5f, 0.06f},
            {0.5f, 0.6f, 0.03f},
    };
    private static final float[] GLOW = EnergyShapes.rgb(SpellElement.ICE.glowColor());

    /** Cache da mira do dono (o raio de mira é calculado uma vez por quadro, não por estaca). */
    private static int cachedOwner = -1;
    private static float cachedTime = Float.NaN;
    private static Vec3 cachedAim = Vec3.ZERO;

    public IceSpikeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(IceSpikeEntity spike, float yaw, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int light)
    {
        float age = spike.tickCount + partialTick;
        Vec3 dir;
        float scale = 1f, melt = 0f;
        pose.pushPose();
        if (spike.isOrbiting() && spike.getOwner() instanceof Player owner)
        {
            // Posição calculada aqui a partir do dono, para acompanhar o jogador sem tremer.
            Vec3 orbit = IceSpikeEntity.orbitPosition(owner, spike.slot(), partialTick, age);
            Vec3 offset = orbit.subtract(spike.getPosition(partialTick));
            pose.translate(offset.x, offset.y, offset.z);
            dir = aim(owner, partialTick).subtract(orbit).normalize();
            scale = smooth(age / 8f); // cresce ao aparecer
        }
        else
        {
            float y = Mth.lerp(partialTick, spike.yRotO, spike.getYRot()) * Mth.DEG_TO_RAD;
            float p = Mth.lerp(partialTick, spike.xRotO, spike.getXRot()) * Mth.DEG_TO_RAD;
            dir = new Vec3(Mth.sin(y) * Mth.cos(p), Mth.sin(p), Mth.cos(y) * Mth.cos(p));
            if (spike.state() == IceSpikeEntity.STUCK)
                melt = Mth.clamp((spike.stuckTicks() + partialTick - IceSpikeEntity.STUCK_TICKS) / IceSpikeEntity.MELT_TICKS, 0f, 1f);
        }
        if (dir.lengthSqr() < 1e-6)
            dir = new Vec3(0, 0, 1);

        pose.mulPose(Axis.YP.rotation((float) Math.atan2(dir.x, dir.z)));
        pose.mulPose(Axis.XP.rotation((float) -Math.asin(Mth.clamp(dir.y, -1, 1))));
        if (melt > 0)
        {
            // Derretendo: encolhe, fica mais fina e "afunda" para a ponta cravada.
            pose.translate(0, 0, 0.45f * melt);
            pose.scale(1f - melt * 0.6f, 1f - melt * 0.6f, 1f - melt * 0.95f);
        }
        pose.scale(scale, scale, scale);
        pose.mulPose(Axis.ZP.rotationDegrees(45f + (spike.isOrbiting() ? age * 2f : 0f)));

        int lit = LightTexture.pack(Math.max(LightTexture.block(light), 11), LightTexture.sky(light));
        VertexConsumer ice = buffers.getBuffer(RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS));
        TextureAtlasSprite sprite = BoxDrawer.sprite("block/ice");
        TextureAtlasSprite packed = BoxDrawer.sprite("block/packed_ice");
        for (float[] s : SEGMENTS)
        {
            float h = s[2] / 2;
            BoxDrawer.box(pose, ice, -h, -h, s[0], h, h, s[1], sprite, 0.8f, 0.95f, 1f, lit);
        }
        // Lascas menores saindo da base, inclinadas para trás.
        VertexConsumer solid = buffers.getBuffer(BoxDrawer.renderType());
        for (int i = 0; i < 3; i++)
        {
            pose.pushPose();
            pose.mulPose(Axis.ZP.rotationDegrees(i * 120f));
            pose.translate(0.07f, 0, -0.25f);
            pose.mulPose(Axis.YP.rotationDegrees(-25f));
            BoxDrawer.box(pose, solid, -0.025f, -0.025f, -0.12f, 0.025f, 0.025f, 0.08f, packed, 0.85f, 0.95f, 1f, lit);
            pose.popPose();
        }
        // Miolo frio brilhando dentro do cristal.
        if (melt < 1f)
        {
            VertexConsumer energy = buffers.getBuffer(MagickRenderTypes.ENERGY);
            float pulse = 0.6f + 0.4f * Mth.sin(age * 0.4f + spike.getId());
            for (int i = 0; i < 2; i++)
            {
                pose.pushPose();
                pose.mulPose(Axis.ZP.rotationDegrees(i * 90f));
                pose.mulPose(Axis.YP.rotationDegrees(90f));
                // Plano XY girado: uma fita fina ao longo do eixo da estaca.
                org.joml.Matrix4f m = pose.last().pose();
                float a = 0.35f * pulse * (1f - melt);
                energy.vertex(m, 0.4f, -0.03f, 0).color(GLOW[0], GLOW[1], GLOW[2], a).endVertex();
                energy.vertex(m, -0.5f, -0.03f, 0).color(GLOW[0], GLOW[1], GLOW[2], a).endVertex();
                energy.vertex(m, -0.5f, 0.03f, 0).color(GLOW[0], GLOW[1], GLOW[2], a).endVertex();
                energy.vertex(m, 0.4f, 0.03f, 0).color(GLOW[0], GLOW[1], GLOW[2], a).endVertex();
                pose.popPose();
            }
        }
        pose.popPose();
        super.render(spike, yaw, partialTick, pose, buffers, light);
    }

    /** Para onde o dono está mirando: a criatura na mira (com folga) ou o bloco/ponto à frente. */
    private static Vec3 aim(Player owner, float partialTick)
    {
        float time = owner.tickCount + partialTick;
        if (owner.getId() == cachedOwner && time == cachedTime)
            return cachedAim;
        Vec3 eye = owner.getEyePosition(partialTick);
        Vec3 look = owner.getViewVector(partialTick);
        Vec3 end = eye.add(look.scale(48));
        HitResult block = owner.level().clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, owner));
        if (block.getType() != HitResult.Type.MISS)
            end = block.getLocation();
        AABB area = owner.getBoundingBox().expandTowards(look.scale(48)).inflate(1.5);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(owner.level(), owner, eye, end, area,
                e -> e instanceof LivingEntity && e.isAlive() && !e.isSpectator(), 1.0f);
        Entity target = hit == null ? null : hit.getEntity();
        cachedOwner = owner.getId();
        cachedTime = time;
        cachedAim = target != null ? target.getBoundingBox().getCenter() : end;
        return cachedAim;
    }

    private static float smooth(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3f - 2f * t);
    }

    @Override
    public ResourceLocation getTextureLocation(IceSpikeEntity spike)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

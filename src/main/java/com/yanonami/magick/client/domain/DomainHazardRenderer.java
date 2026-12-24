package com.yanonami.magick.client.domain;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.client.Bolts;
import com.yanonami.magick.client.EnergyShapes;
import com.yanonami.magick.client.MagickRenderTypes;
import com.yanonami.magick.domain.DomainEntity;
import com.yanonami.magick.domain.DomainHazards;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.List;

/** O desenho do acerto garantido de cada domínio, na mesma coreografia do servidor (DomainHazards). */
final class DomainHazardRenderer
{
    private DomainHazardRenderer() {}

    static void render(DomainEntity d, float partial, PoseStack pose, MultiBufferSource buffers)
    {
        float tf = d.tickCount + partial - DomainEntity.OPEN;
        if (tf < 0 || d.tickCount > DomainEntity.OPEN + DomainEntity.ACTIVE)
            return;
        int t = (int) tf;
        long seed = d.getId();
        SpellElement el = d.element();
        float[] glow = EnergyShapes.rgb(el.glowColor()), core = EnergyShapes.rgb(el.coreColor());
        Vec3 self = d.getPosition(partial);
        switch (el)
        {
            case EARTH -> {
                for (int i = Math.max(0, (t - DomainHazards.METEOR_FALL - 8) / DomainHazards.METEOR_EVERY); i * DomainHazards.METEOR_EVERY <= t; i++)
                {
                    float k = (tf - i * DomainHazards.METEOR_EVERY) / DomainHazards.METEOR_FALL;
                    Vec3 target = DomainHazards.meteorTarget(seed, i);
                    if (k < 1)
                    {
                        // O aviso no chão e o meteoro em chamas descendo em diagonal.
                        ring(pose, buffers, target, 1.2f + 2f * (1 - k), 0.2f, EnergyShapes.rgb(0xFF5A1A), 0.3f + 0.5f * k);
                        Vec3 at = DomainHazards.meteorFrom(seed, i).lerp(target, k * k);
                        Vec3 back = DomainHazards.meteorFrom(seed, i).subtract(target).normalize();
                        Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(at, at.add(back.scale(5))), 1.4f, EnergyShapes.rgb(0xFF7418), 0.6f);
                        Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(at, at.add(back.scale(3))), 0.5f, EnergyShapes.rgb(0xFFE08A), 0.9f);
                        pose.pushPose();
                        pose.translate(at.x, at.y, at.z);
                        pose.mulPose(Axis.YP.rotationDegrees(tf * 9 + i * 40));
                        pose.mulPose(Axis.XP.rotationDegrees(tf * 7));
                        pose.scale(1.5f, 1.5f, 1.5f);
                        pose.translate(-0.5, -0.5, -0.5);
                        Minecraft.getInstance().getBlockRenderer().renderSingleBlock((i % 3 == 0 ? Blocks.MAGMA_BLOCK : Blocks.BLACKSTONE).defaultBlockState(),
                                pose, buffers, 0xF000F0, OverlayTexture.NO_OVERLAY);
                        pose.popPose();
                    }
                    else if (k < 1 + 8f / DomainHazards.METEOR_FALL)
                    {
                        float a = (k - 1) * DomainHazards.METEOR_FALL / 8f;
                        ring(pose, buffers, target, 0.5f + a * 3.2f, 0.7f, EnergyShapes.rgb(0xFFB030), 1 - a);
                    }
                }
            }
            case FIRE -> {
                float r = DomainHazards.flareRadius(t);
                if (r > 0)
                {
                    float ri = 3 + (DomainEntity.RADIUS - 3) * (tf % DomainHazards.FLARE_EVERY) / DomainHazards.FLARE_RUN;
                    for (int h = 0; h < 4; h++)
                        ring(pose, buffers, new Vec3(0, 0.15 + h * 0.35, 0), ri, 0.5f - h * 0.08f, h % 2 == 0 ? glow : core, 0.9f - h * 0.18f);
                }
            }
            case WATER -> {
                double front = DomainHazards.waveFront(t);
                if (!Double.isNaN(front))
                {
                    double f = -DomainEntity.RADIUS + 2 * DomainEntity.RADIUS * (tf % DomainHazards.WAVE_EVERY) / DomainHazards.WAVE_RUN;
                    Vec3 dir = DomainHazards.waveDir(seed, t / DomainHazards.WAVE_EVERY), side = new Vec3(-dir.z, 0, dir.x);
                    double half = Math.sqrt(Math.max(0, DomainEntity.RADIUS * DomainEntity.RADIUS - f * f));
                    Vec3 mid = dir.scale(f), a = mid.add(side.scale(half)), b = mid.subtract(side.scale(half));
                    // Uma parede d'água com a crista quebrando para a frente.
                    wall(pose, buffers, a, b, 0, 3.2f, glow, 0.45f);
                    wall(pose, buffers, a.add(dir.scale(0.6)), b.add(dir.scale(0.6)), 2.6f, 3.8f, core, 0.7f);
                }
            }
            case LIGHTNING -> {
                if (DomainHazards.fenceOn(t))
                    for (int j = 0; j < DomainHazards.FENCES; j++)
                    {
                        double a = DomainHazards.fenceAngle(t, j) + 0.018 * partial;
                        Vec3 u = new Vec3(Math.cos(a), 0, Math.sin(a)).scale(DomainEntity.RADIUS - 1);
                        Bolts.bolt(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), u.add(0, 1, 0), u.scale(-1).add(0, 1, 0),
                                seed * 31 + j * 7L + t / 2, 0.08f, glow, 1f, 3);
                    }
            }
            case ICE -> {
                // Quem congelou de vez fica preso num bloco de gelo.
                for (LivingEntity e : near(d))
                    if (e.isFullyFrozen() && e.getTicksFrozen() >= e.getTicksRequiredToFreeze() + 120)
                    {
                        Vec3 at = e.getPosition(partial).subtract(self);
                        pose.pushPose();
                        pose.translate(at.x, at.y, at.z);
                        pose.scale(e.getBbWidth() + 0.6f, e.getBbHeight() + 0.4f, e.getBbWidth() + 0.6f);
                        pose.translate(-0.5, 0, -0.5);
                        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(Blocks.ICE.defaultBlockState(), pose, buffers, 0xF000F0, OverlayTexture.NO_OVERLAY);
                        pose.popPose();
                    }
            }
            case GRAVITY -> {
                if (DomainHazards.flipped(t))
                    for (int i = 0; i < 6; i++)
                    {
                        float y = (tf * 0.4f + i * 2.2f) % 12;
                        ring(pose, buffers, new Vec3(0, y, 0), DomainEntity.RADIUS * (1 - y / 16), 0.25f, glow, 0.6f * (1 - y / 12));
                    }
            }
            case DEATH -> {
                if (Minecraft.getInstance().level.getEntity(d.gazeTarget()) instanceof LivingEntity e)
                {
                    float k = Mth.clamp((tf - d.gazeAt()) / DomainHazards.GAZE_LOCK, 0f, 1f);
                    Vec3 at = e.getPosition(partial).add(0, e.getBbHeight() * 0.6, 0).subtract(self);
                    Vec3 flat = at.multiply(1, 0, 1);
                    Vec3 eye = (flat.lengthSqr() < 0.01 ? new Vec3(1, 0, 0) : flat.normalize()).scale(DomainEntity.RADIUS * 0.8).add(0, DomainEntity.RADIUS * 0.55, 0);
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(eye, at), 0.1f + k * 0.5f, glow, 0.4f + 0.6f * k);
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(eye, at), 0.05f + k * 0.15f, core, 0.9f);
                    pose.pushPose();
                    pose.translate(eye.x, eye.y, eye.z);
                    pose.mulPose(Minecraft.getInstance().getEntityRenderDispatcher().cameraOrientation());
                    EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 1.4f, 0.3f, glow, 0.9f);
                    EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 0.4f + k * 0.4f, core, 1f);
                    pose.popPose();
                }
            }
            case NATURE -> {
                if (DomainHazards.rooted(t))
                    for (LivingEntity e : near(d))
                    {
                        Vec3 at = e.getPosition(partial).subtract(self);
                        for (int v = 0; v < 4; v++)
                        {
                            double a = v * Math.PI / 2 + e.getId();
                            Vec3 base = at.add(Math.cos(a) * 1.1, 0, Math.sin(a) * 1.1), top = at.add(0, e.getBbHeight() * 0.7, 0);
                            Vec3 mid = base.lerp(top, 0.5).add(Math.cos(a + 1) * 0.4, 0.2, Math.sin(a + 1) * 0.4);
                            Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(base, mid, top), 0.16f, EnergyShapes.rgb(0x3AA040), 0.9f);
                        }
                    }
            }
            case LIGHT -> {
                for (int j = 0; j < DomainHazards.COLUMNS; j++)
                {
                    Vec3 c = DomainHazards.column(seed, t, j).lerp(DomainHazards.column(seed, t + 1, j), partial);
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(c, c.add(0, DomainEntity.RADIUS, 0)), (float) DomainHazards.COLUMN_R * 2, glow, 0.35f);
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), List.of(c, c.add(0, DomainEntity.RADIUS, 0)), 0.6f, core, 0.8f);
                    ring(pose, buffers, c, (float) DomainHazards.COLUMN_R, 0.25f, core, 0.9f);
                }
            }
            case AIR -> {
                for (int k = Math.max(0, (t - DomainHazards.BLADE_RUN) / DomainHazards.BLADE_EVERY); k * DomainHazards.BLADE_EVERY <= t; k++)
                {
                    float s = (tf - k * DomainHazards.BLADE_EVERY) / DomainHazards.BLADE_RUN;
                    if (s < 0 || s > 1)
                        continue;
                    Vec3[] path = DomainHazards.bladePath(seed, k);
                    Vec3 dir = path[1].subtract(path[0]).normalize(), side = new Vec3(-dir.z, 0, dir.x), at = path[0].lerp(path[1], s).add(0, 1, 0);
                    // Uma meia-lua de vento, curvada para a frente.
                    List<Vec3> arc = new java.util.ArrayList<>();
                    for (int q = -4; q <= 4; q++)
                        arc.add(at.add(side.scale(q * 0.4)).add(dir.scale(-q * q * 0.05)));
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), arc, 0.5f, glow, 0.7f);
                    Bolts.strip(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), arc, 0.15f, core, 1f);
                }
            }
        }
    }

    /** Inimigos (não jogadores) dentro do domínio, para os efeitos que se prendem neles. */
    private static List<LivingEntity> near(DomainEntity d)
    {
        return d.level().getEntitiesOfClass(LivingEntity.class, d.getBoundingBox().inflate(DomainEntity.RADIUS),
                e -> !(e instanceof Player) && e.isAlive() && d.inside(e));
    }

    private static void ring(PoseStack pose, MultiBufferSource buffers, Vec3 at, float r, float w, float[] c, float a)
    {
        pose.pushPose();
        pose.translate(at.x, at.y + 0.06, at.z);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), r, w, c, a);
        pose.popPose();
    }

    /** Uma parede vertical entre a e b, de y0 a y1. */
    private static void wall(PoseStack pose, MultiBufferSource buffers, Vec3 a, Vec3 b, float y0, float y1, float[] c, float alpha)
    {
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f m = pose.last().pose();
        vc.vertex(m, (float) a.x, y0, (float) a.z).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, (float) b.x, y0, (float) b.z).color(c[0], c[1], c[2], alpha).endVertex();
        vc.vertex(m, (float) b.x, y1, (float) b.z).color(c[0], c[1], c[2], alpha * 0.4f).endVertex();
        vc.vertex(m, (float) a.x, y1, (float) a.z).color(c[0], c[1], c[2], alpha * 0.4f).endVertex();
    }
}

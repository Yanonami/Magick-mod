package com.yanonami.magick.client.weapon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.Bolts;
import com.yanonami.magick.client.EnergyShapes;
import com.yanonami.magick.client.MagickRenderTypes;
import com.yanonami.magick.weapon.ArcaneWeapon;
import com.yanonami.magick.weapon.WeaponStrikeEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/** O poder das armas: cópias mágicas do modelo da própria arma (gigantes, girando, orbitando...) com luz em volta. */
public class WeaponStrikeRenderer extends EntityRenderer<WeaponStrikeEntity>
{
    private static final int BRIGHT = 0xF000F0;
    private static final float[][] RAINBOW = {EnergyShapes.rgb(0xF04A5A), EnergyShapes.rgb(0xFF9A2A), EnergyShapes.rgb(0xFFE04A),
            EnergyShapes.rgb(0x5AD85A), EnergyShapes.rgb(0x3AC8F0), EnergyShapes.rgb(0x5A6AF0), EnergyShapes.rgb(0xC85AF0)};

    private static final ResourceLocation BONE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/conj_vertebra.png"),
            BONE_GLOW = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/conj_vertebra_glow.png");

    private final ModelPart vertebra;

    public WeaponStrikeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        vertebra = context.bakeLayer(WeaponModels.VERTEBRA);
    }

    @Override
    public boolean shouldRender(WeaponStrikeEntity strike, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(WeaponStrikeEntity strike)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }

    @Override
    public void render(WeaponStrikeEntity strike, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        ArcaneWeapon weapon = strike.weapon();
        float age = strike.tickCount + partial;
        float out = Mth.clamp((weapon.life - age) / 6f, 0f, 1f);
        float[] glow = EnergyShapes.rgb(weapon.element.glowColor()), core = EnergyShapes.rgb(weapon.element.coreColor());
        Vec3 aim = strike.aim();
        pose.pushPose();
        switch (weapon)
        {
            case STAR_SHATTERER -> {
                float fall = Mth.clamp(age / WeaponStrikeEntity.METEOR_HIT, 0f, 1f), after = Math.max(0, age - WeaponStrikeEntity.METEOR_HIT);
                floorRing(pose, buffers, 4.5f * Math.min(1, age / 5), 0.25f, glow, 0.7f * (1 - Mth.clamp(after / 8, 0, 1)));
                if (after > 0)
                    floorRing(pose, buffers, 1 + after * 0.6f, 0.9f, core, 0.8f * Math.max(0, 1 - after / 10));
                // Cai de cabeça para baixo, em diagonal, girando em torno do cabo; depois fica cravado e some.
                float up = (1 - fall * fall) * 18;
                pose.translate(up * 0.4, up + 5.2 * out, 0);
                pose.mulPose(Axis.ZP.rotationDegrees(180 - 22 * (1 - fall) + Math.min(after, 4) * 3));
                pose.mulPose(Axis.YP.rotationDegrees(age < WeaponStrikeEntity.METEOR_HIT ? age * 25 : 0));
                pose.scale(3.6f, 3.6f, 3.6f);
                copy(weapon, pose, buffers, age, 1f, Math.max(0.01f, out));
            }
            case TIDE_CRESCENT -> {
                pose.mulPose(Axis.YP.rotationDegrees(-age * 48));
                pose.mulPose(Axis.XP.rotationDegrees(90));
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                EnergyShapes.ring(vc, pose.last().pose(), 1.9f, 0.5f, glow, 0.35f);
                EnergyShapes.ring(vc, pose.last().pose(), 2.1f, 0.12f, core, 0.7f);
                pose.translate(0, -0.6, 0);
                copy(weapon, pose, buffers, age, 0.5f, 1.4f);
            }
            case TWIN_FANGS -> {
                Entity owner = strike.wielder();
                if (owner != null)
                {
                    Vec3 self = strike.getPosition(partial), hand = owner.getPosition(partial).add(0, owner.getBbHeight() * 0.62, 0).subtract(self);
                    links(pose, buffers, hand);
                }
                along(pose, aim);
                pose.mulPose(Axis.YP.rotationDegrees(age * 30));
                pose.translate(0, -0.8, 0);
                copy(weapon, pose, buffers, age, 0f, 1.1f);
            }
            case STORM_STINGER -> {
                float fade = Mth.clamp(1 - age / weapon.life, 0f, 1f);
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                Vec3 a = new Vec3(0, 1, 0), b = aim.add(0, 1, 0);
                if (aim.lengthSqr() > 0.1)
                    for (int i = 0; i < 3; i++)
                        Bolts.bolt(vc, pose.last().pose(), a, b, strike.getId() * 7L + i * 31L + (int) age / 2, 0.05f, glow, fade, 3);
                // Cópias da katana deixadas no caminho, sumindo da mais velha para a mais nova.
                for (int i = 0; i < 4; i++)
                {
                    float left = Mth.clamp(fade * 1.6f - 0.6f + i * 0.2f, 0f, 1f);
                    if (left <= 0)
                        continue;
                    pose.pushPose();
                    Vec3 at = a.lerp(b, (i + 0.5) / 4);
                    pose.translate(at.x, at.y, at.z);
                    along(pose, aim);
                    pose.mulPose(Axis.ZP.rotationDegrees(i % 2 == 0 ? 35 : -35));
                    copy(weapon, pose, buffers, age, 1f, left * 1.2f);
                    pose.popPose();
                }
            }
            case FROZEN_BRAMBLES -> {
                float rise = Mth.clamp(age / 5f, 0f, 1f) * out, close = Mth.clamp((age - 4) / 4f, 0f, 1f);
                floorRing(pose, buffers, 3.4f * Math.min(1, age / 4), 0.3f, glow, 0.6f * out);
                // Duas garras frente a frente saem do chão e se fecham.
                for (int i = 0; i < 2; i++)
                {
                    pose.pushPose();
                    pose.mulPose(Axis.YP.rotationDegrees(-strike.getYRot() + i * 180));
                    pose.translate(0, -4 * (1 - rise) + 0.9, -2.3);
                    pose.mulPose(Axis.XP.rotationDegrees(-12 + close * 24));
                    copy(weapon, pose, buffers, age, close * 0.5f, 3.4f);
                    pose.popPose();
                }
            }
            case RIFT_PRISM -> {
                float gather = Mth.clamp((age - WeaponStrikeEntity.RIFT_PULL) / (WeaponStrikeEntity.RIFT_HIT - WeaponStrikeEntity.RIFT_PULL), 0f, 1f);
                float grow = Mth.clamp(age / 8f, 0f, 1f) * out;
                floorRing(pose, buffers, 7f * (1 - (age % 12) / 12f), 0.2f, glow, 0.5f * grow * (1 - gather));
                pose.translate(0, 1.4, 0);
                pose.pushPose();
                pose.mulPose(entityRenderDispatcher.cameraOrientation());
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                EnergyShapes.disc(vc, pose.last().pose(), 0.5f + 0.5f * grow + gather, glow, 0.35f * grow);
                EnergyShapes.ring(vc, pose.last().pose(), 0.9f * grow + gather, 0.15f, core, 0.9f * grow);
                pose.popPose();
                for (int i = 0; i < 6; i++)
                {
                    pose.pushPose();
                    pose.mulPose(Axis.YP.rotationDegrees(i * 60 + age * (6 + age * 0.12f)));
                    pose.translate(0, Mth.sin(age * 0.2f + i) * 0.3 + (1 - gather) * 0.8, 3.4 * (1 - gather * 0.75));
                    // De pé enquanto orbita; no fim, todas apontam para o centro.
                    pose.mulPose(Axis.XP.rotationDegrees(-90 * Math.min(1, gather * 2.5f)));
                    copy(weapon, pose, buffers, age + i * 9, 1f, 1.2f * Math.max(0.01f, grow));
                    pose.popPose();
                }
            }
            case HALO_LANCE -> {
                along(pose, aim);
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                // Halos deixados para trás, cada vez maiores.
                for (int i = 0; i < 4; i++)
                {
                    pose.pushPose();
                    pose.translate(0, -0.6 - i * 1.5, 0);
                    pose.mulPose(Axis.XP.rotationDegrees(90));
                    EnergyShapes.ring(vc, pose.last().pose(), 0.6f + i * 0.35f, 0.14f, new float[] {1f, 0.1f, 0.14f}, 0.8f - i * 0.18f);
                    pose.popPose();
                }
                pose.mulPose(Axis.YP.rotationDegrees(age * 35));
                copy(weapon, pose, buffers, age, 1f, 1.6f);
            }
            case UMBRA_ROSE -> {
                float open = Mth.clamp(age / 8f, 0f, 1f) * out;
                floorRing(pose, buffers, WeaponStrikeEntity.ROSE_RADIUS * open, 0.18f, EnergyShapes.rgb(0xFF5A9A), 0.6f);
                pose.pushPose();
                pose.translate(0, 2.2 + Mth.sin(age * 0.15f) * 0.15, 0);
                pose.mulPose(Axis.YP.rotationDegrees(age * 14));
                copy(weapon, pose, buffers, age, open, 1.5f);
                pose.popPose();
                petals(pose, buffers, age, open);
            }
            case PRISM_AXE -> {
                if (age < WeaponStrikeEntity.BURST)
                {
                    pose.translate(0, 1.5, 0);
                    pose.mulPose(Axis.YP.rotation((float) Math.atan2(-aim.z, aim.x)));
                    pose.mulPose(Axis.ZP.rotationDegrees(-age * 38));
                    pose.translate(0, -0.9, 0);
                    copy(weapon, pose, buffers, age, 1f, 1.6f);
                }
                else
                {
                    // Partiu: sete lâminas de luz, uma de cada cor, abrindo do centro.
                    float t = (age - WeaponStrikeEntity.BURST) / (weapon.life - WeaponStrikeEntity.BURST), far = 5.5f * Mth.sqrt(Mth.clamp(t * 1.6f, 0f, 1f));
                    VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                    Vec3 mid = new Vec3(0, 1.2, 0);
                    for (int i = 0; i < 14; i++)
                    {
                        double a = i * Math.PI / 7 + 0.3;
                        Vec3 end = mid.add(Math.cos(a) * far, i % 2 == 0 ? far * 0.45 : -0.6, Math.sin(a) * far);
                        Bolts.strip(vc, pose.last().pose(), List.of(mid, end), 0.45f * (1 - t), RAINBOW[i % 7], 0.8f * (1 - t));
                        Bolts.strip(vc, pose.last().pose(), List.of(mid, end), 0.12f * (1 - t), core, 1 - t);
                    }
                }
            }
            case AZURE_BOW -> {
                if (age < 2) // colada na câmera, taparia a visão
                    break;
                VertexConsumer bolt = buffers.getBuffer(MagickRenderTypes.ENERGY);
                Vec3 tail = aim.scale(-1.6);
                Bolts.strip(bolt, pose.last().pose(), List.of(tail, aim.scale(0.6)), 0.22f, glow, 0.6f);
                Bolts.strip(bolt, pose.last().pose(), List.of(tail.scale(0.5), aim.scale(0.7)), 0.09f, core, 1f);
            }
            case SPINE_LASH -> spine(strike, age, partial, pose, buffers);
            case WIND_HARP -> {
                along(pose, aim);
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                for (int i = 0; i < 9; i++)
                {
                    // Três ondas por acorde, abrindo em cone.
                    float t = (age - 2 - (i / 3) * 8 - (i % 3) * 1.6f) / 11f;
                    if (t <= 0 || t >= 1)
                        continue;
                    pose.pushPose();
                    pose.translate(0, t * 9, 0);
                    pose.mulPose(Axis.XP.rotationDegrees(90));
                    EnergyShapes.ring(vc, pose.last().pose(), 0.4f + t * 4.2f, 0.28f * (1 - t) + 0.05f, i % 3 == 0 ? core : glow, 0.9f * (1 - t));
                    pose.popPose();
                }
            }
        }
        pose.popPose();
    }

    /** O chicote esticado: vértebras da mão do dono até o inimigo preso, e uma volta e meia em torno dele. */
    private void spine(WeaponStrikeEntity strike, float age, float partial, PoseStack pose, MultiBufferSource buffers)
    {
        Entity owner = strike.wielder(), prey = strike.level().getEntity(strike.state());
        if (owner == null || prey == null || prey == owner)
            return;
        Vec3 self = strike.getPosition(partial), look = owner.getViewVector(partial);
        Vec3 right = Vec3.directionFromRotation(0, owner.getViewYRot(partial) + 90);
        Minecraft mc = Minecraft.getInstance();
        boolean eyes = owner == mc.getCameraEntity() && mc.options.getCameraType().isFirstPerson();
        Vec3 hand = eyes ? owner.getEyePosition(partial).add(look.scale(0.9)).add(right.scale(0.45)).add(0, -0.3, 0)
                : owner.getPosition(partial).add(0, owner.getBbHeight() * 0.5, 0).add(right.scale(0.4)).add(look.multiply(1, 0, 1).scale(0.4));
        Vec3 body = prey.getPosition(partial).add(0, prey.getBbHeight() * 0.5, 0);
        // A curva sai para onde o dono olha: quando a mira se move, o inimigo vem atrás e a espinha se dobra.
        Vec3 bend = hand.add(look.scale(hand.distanceTo(body) * 0.6));
        double coil = prey.getBbWidth() * 0.6 + 0.2;
        List<Vec3> path = new ArrayList<>();
        for (int i = 0; i <= 24; i++)
        {
            double t = i / 24.0;
            path.add(hand.scale((1 - t) * (1 - t)).add(bend.scale(2 * t * (1 - t))).add(body.scale(t * t)));
        }
        double start = Math.atan2(hand.z - body.z, hand.x - body.x);
        for (int i = 0; i <= 18; i++)
        {
            double a = start + i / 18.0 * Math.PI * 3;
            path.add(body.add(Math.cos(a) * coil, (i / 18.0 - 0.5) * prey.getBbHeight() * 0.7, Math.sin(a) * coil));
        }
        // No começo a espinha dispara da mão; depois está toda esticada.
        double length = 0, shown = Mth.clamp(age / 5f, 0f, 1f), next = 0;
        for (int i = 1; i < path.size(); i++)
            length += path.get(i).distanceTo(path.get(i - 1));
        double walked = 0;
        for (int i = 1; i < path.size(); i++)
        {
            Vec3 a = path.get(i - 1), way = path.get(i).subtract(a);
            double step = way.length();
            for (; next <= walked + step && next <= length * shown; next += eyes ? Mth.clamp(0.08 + next * 0.06, 0.08, 0.26) : 0.26)
            {
                pose.pushPose();
                Vec3 at = a.add(way.scale(step < 1e-4 ? 0 : (next - walked) / step)).subtract(self);
                pose.translate(at.x, at.y, at.z);
                along(pose, way);
                // Em primeira pessoa, fina junto da mão para não tapar a visão.
                float size = eyes ? (float) Mth.clamp(0.3 + next * 0.25, 0.3, 1.1) : 1.1f;
                pose.scale(size, -size, -size);
                vertebra.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(BONE)), BRIGHT, OverlayTexture.NO_OVERLAY);
                vertebra.render(pose, buffers.getBuffer(RenderType.eyes(BONE_GLOW)), BRIGHT, OverlayTexture.NO_OVERLAY, 0.45f, 0.45f, 0.45f, 1f);
                pose.popPose();
            }
            walked += step;
        }
    }

    private static void copy(ArcaneWeapon weapon, PoseStack pose, MultiBufferSource buffers, float age, float open, float scale)
    {
        pose.pushPose();
        pose.scale(scale, scale, scale);
        WeaponModels.render(weapon, pose, buffers, BRIGHT, OverlayTexture.NO_OVERLAY, age, open, false);
        pose.popPose();
    }

    /** Gira para que +Y (a ponta da arma) siga a direção. */
    private static void along(PoseStack pose, Vec3 dir)
    {
        pose.mulPose(Axis.YP.rotation((float) Math.atan2(dir.x, dir.z)));
        pose.mulPose(Axis.XP.rotation((float) Math.atan2(dir.horizontalDistance(), dir.y)));
    }

    private static void floorRing(PoseStack pose, MultiBufferSource buffers, float r, float w, float[] color, float alpha)
    {
        if (alpha <= 0)
            return;
        pose.pushPose();
        pose.translate(0, 0.06, 0);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), r, w, color, alpha);
        pose.popPose();
    }

    /** Corrente de energia âmbar até a mão do dono, com uma barriga leve no meio. */
    private static void links(PoseStack pose, MultiBufferSource buffers, Vec3 to)
    {
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        int n = Math.max(2, (int) (to.length() * 3));
        float[] amber = EnergyShapes.rgb(0xE0A040), pale = EnergyShapes.rgb(0xFFF0C8);
        for (int i = 0; i < n; i++)
        {
            Vec3 a = sag(to, i / (double) n), b = sag(to, (i + 0.8) / n);
            Bolts.strip(vc, pose.last().pose(), List.of(a, b), i % 2 == 0 ? 0.16f : 0.09f, amber, 0.9f);
            Bolts.strip(vc, pose.last().pose(), List.of(a, b), 0.04f, pale, 1f);
        }
    }

    private static Vec3 sag(Vec3 to, double t)
    {
        return to.scale(t).add(0, -Math.sin(t * Math.PI) * 0.3, 0);
    }

    /** Fitas de pétalas em espiral ao redor do dono. */
    private static void petals(PoseStack pose, MultiBufferSource buffers, float age, float open)
    {
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float[] red = EnergyShapes.rgb(0xE02A54), pink = EnergyShapes.rgb(0xFFA0C0);
        for (int k = 0; k < 18; k++)
        {
            double a = k * 0.7 + age * (0.16 + k % 3 * 0.03), r = (1.6 + k % 5 * 0.8) * open, y = 0.3 + (k * 0.37 + age * 0.02) % 2.0;
            List<Vec3> trail = new ArrayList<>();
            for (int j = 0; j < 4; j++)
                trail.add(new Vec3(Math.cos(a - j * 0.09) * r, y - j * 0.03, Math.sin(a - j * 0.09) * r));
            Bolts.strip(vc, pose.last().pose(), trail, 0.22f, k % 3 == 0 ? pink : red, 0.85f * open);
        }
    }
}

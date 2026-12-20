package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.entity.ScarletGardenEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

import static com.yanonami.magick.entity.ScarletGardenEntity.*;

/**
 * Jardim Escarlate: no centro um bulbo de carne pulsando com oito pétalas que se abrem e um olho de
 * sangue brilhando; em volta dez tentáculos enormes que sobem, balançam, recuam e descem com tudo
 * nos pontos dos golpes; no fim afundam e cinco lanças de carne rompem do centro convergindo no alto.
 * Marcas vermelhas avisam onde cada golpe vai cair.
 */
public class ScarletGardenRenderer extends EntityRenderer<ScarletGardenEntity>
{
    private static final int PETALS = 8;

    public ScarletGardenRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(ScarletGardenEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    private static Vec3 lerp(Vec3 a, Vec3 b, float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return a.add(b.subtract(a).scale(t));
    }

    @Override
    public void render(ScarletGardenEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        float form = ease(age / FORM), end = ease((age - (LIFE - 14)) / 12f);
        float bloom = form * (1f - end);
        VertexConsumer vc = buffers.getBuffer(BloodTendrils.type());

        // Bulbo e pétalas.
        if (bloom > 0.01f)
        {
            float pulse = 1f + 0.07f * Mth.sin(age * 0.45f);
            float r = 1.1f * bloom * pulse;
            List<Vec3> pts = new ArrayList<>();
            int n = 8;
            float[] radii = new float[n + 1];
            for (int i = 0; i <= n; i++)
            {
                float t = i / (float) n * Mth.PI;
                pts.add(new Vec3(0, r - Mth.cos(t) * r * 0.9f, 0));
                radii[i] = Math.max(0.02f, Mth.sin(t) * r);
            }
            SolidShapes.tube(vc, pose.last(), pts, radii, 10, light, BloodTendrils.DARK_TINT, 0.6f);
            float open = Mth.clamp((age - 6) / 14f, 0f, 1f) * (1f - end);
            for (int p = 0; p < PETALS; p++)
            {
                float a = p * Mth.TWO_PI / PETALS + age * 0.01f;
                Vec3 out = new Vec3(Mth.cos(a), 0, Mth.sin(a)), side = new Vec3(-out.z, 0, out.x);
                float tilt = Mth.lerp(open, 1.35f, 0.35f) + 0.08f * Mth.sin(age * 0.2f + p);
                float len = 1.6f * bloom;
                Vec3 dir = out.scale(Mth.cos(tilt)).add(0, Mth.sin(tilt), 0);
                Vec3 c = out.scale(0.6 * bloom).add(0, 0.5 * bloom, 0).add(dir.scale(len / 2));
                Vec3 ha = dir.scale(len / 2), hb = side.scale(0.45 * bloom);
                SolidShapes.leaf(vc, pose.last(), c, ha, hb, light, BloodTendrils.TINT);
                SolidShapes.leaf(vc, pose.last(), c, ha, hb.scale(-1), light, BloodTendrils.TINT);
            }
        }

        // Tentáculos em volta.
        float sinkAll = ease((age - THRASH_END) / 7f);
        for (int k = 0; k < TENDRILS; k++)
        {
            float delay = k * 1.2f;
            float rise = ease((age - delay) / (FORM - 4)) * (1f - sinkAll);
            if (rise <= 0.01f)
                continue;
            float a = e.baseAngle(k);
            Vec3 out = new Vec3(Mth.cos(a), 0, Mth.sin(a));
            Vec3 base = out.scale(baseRadius(k)).add(0, -0.4 + 0.4 * rise, 0);
            float tall = (5f + (k % 3) * 1.2f) * rise;
            Vec3 idle = base.add(out.scale(1.2 + 0.5 * Mth.sin(age * 0.11f + k))).add(0, tall, 0)
                    .add(new Vec3(-out.z, 0, out.x).scale(0.9 * Mth.sin(age * 0.09f + k * 1.7f)));
            Vec3 tip = idle;
            for (int s = 0; s < SLAMS; s++)
            {
                float t = slamTime(k, s);
                if (t >= THRASH_END || age < t - 6 || age > t + 9)
                    continue;
                Vec3 hit = e.slamPoint(k, s);
                Vec3 back = base.add(out.scale(2.2)).add(0, tall + 1.5, 0);
                if (age < t - 3)
                    tip = lerp(idle, back, (age - t + 6) / 3f);
                else if (age < t)
                    tip = lerp(back, hit, ease((age - t + 3) / 3f));
                else if (age < t + 3)
                    tip = hit;
                else
                    tip = lerp(hit, idle, ease((age - t - 3) / 6f));
            }
            Vec3 bend = new Vec3(0, tall * 0.6, 0).add(out.scale(0.4));
            BloodTendrils.draw(vc, pose, base, tip, bend, 0.55f * (0.5f + 0.5f * rise), age * 0.25f + k, 0.8f, light, k % 2 == 1);
        }

        // Lanças do fim: cinco tentáculos retos rompendo do centro e convergindo.
        float spear = age >= FINALE - 2 ? ease((age - FINALE + 2) / 3f) * (1f - ease((age - FINALE - 12) / 10f)) : 0f;
        if (spear > 0.01f)
            for (int k = 0; k < 5; k++)
            {
                float a = k * Mth.TWO_PI / 5 + 0.4f;
                Vec3 base = new Vec3(Mth.cos(a) * 2.2, -0.3, Mth.sin(a) * 2.2);
                Vec3 tip = new Vec3(Mth.cos(a) * 0.4, 7.5 * spear, Mth.sin(a) * 0.4);
                BloodTendrils.draw(vc, pose, base, tip, new Vec3(0, 3 * spear, 0), 0.5f, k * 1.3f, 0.15f, light, k % 2 == 0);
            }

        // Efeitos de luz: olho do bulbo, avisos dos golpes, poça e anel do fim.
        VertexConsumer fx = buffers.getBuffer(MagickRenderTypes.ENERGY);
        if (bloom > 0.01f)
        {
            pose.pushPose();
            pose.translate(0, 1.15f * bloom, 0);
            RuneMark.disc(fx, pose.last().pose(), 0.9f * bloom, BloodTendrils.BRIGHT, 0.8f * bloom);
            RuneMark.disc(fx, pose.last().pose(), 0.35f * bloom, BloodTendrils.BRIGHT, bloom);
            pose.popPose();
            pose.pushPose();
            pose.translate(0, 0.04, 0);
            RuneMark.disc(fx, pose.last().pose(), RADIUS * bloom, BloodTendrils.DEEP, 0.45f * bloom);
            RuneMark.ring(fx, pose.last().pose(), RADIUS * bloom, 0.15f, BloodTendrils.BLOOD, 0.6f * bloom);
            pose.popPose();
        }
        for (int k = 0; k < TENDRILS; k++)
            for (int s = 0; s < SLAMS; s++)
            {
                float t = slamTime(k, s);
                if (t >= THRASH_END || age < t - 10 || age > t + 4)
                    continue;
                float warn = age < t ? (age - t + 10) / 10f : 1f - (age - t) / 4f;
                Vec3 p = e.slamPoint(k, s);
                pose.pushPose();
                pose.translate(p.x, 0.06, p.z);
                RuneMark.ring(fx, pose.last().pose(), SLAM_RADIUS * (1.2f - 0.4f * warn), 0.1f, BloodTendrils.BRIGHT, 0.7f * warn);
                RuneMark.disc(fx, pose.last().pose(), SLAM_RADIUS, BloodTendrils.BLOOD, 0.4f * warn);
                pose.popPose();
            }
        if (age >= FINALE - 1)
        {
            float a = 1f - Mth.clamp((age - FINALE) / 16f, 0f, 1f);
            pose.pushPose();
            pose.translate(0, 0.07, 0);
            RuneMark.ring(fx, pose.last().pose(), FINALE_RADIUS * (0.4f + 1.2f * ease((age - FINALE) / 8f)), 0.4f * a, BloodTendrils.BRIGHT, a);
            RuneMark.disc(fx, pose.last().pose(), FINALE_RADIUS, BloodTendrils.BLOOD, 0.8f * a);
            pose.popPose();
        }
        super.render(e, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(ScarletGardenEntity e)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

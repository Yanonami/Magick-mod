package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.entity.CrimsonLashEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;

import static com.yanonami.magick.entity.CrimsonLashEntity.*;

/**
 * Açoite Carmesim: três tentáculos saem do chão girando para o alto, cada um recua para trás e desce
 * chicoteando através do centro na sua vez, e voltam a se erguer; no fim afundam. Uma poça de sangue
 * brilhando escurece o chão no meio.
 */
public class CrimsonLashRenderer extends EntityRenderer<CrimsonLashEntity>
{
    public CrimsonLashRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(CrimsonLashEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    @Override
    public void render(CrimsonLashEntity e, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partialTick;
        float rise = ease(age / RISE), sink = ease((age - RETRACT) / (LIFE - RETRACT - 2));
        float h = rise * (1f - sink);
        if (h > 0.01f)
        {
            VertexConsumer vc = buffers.getBuffer(BloodTendrils.type());
            float spin = e.getId() * 0.9f;
            for (int k = 0; k < TENDRILS; k++)
            {
                float a = spin + k * Mth.TWO_PI / TENDRILS;
                Vec3 out = new Vec3(Mth.cos(a), 0, Mth.sin(a));
                Vec3 base = out.scale(RING).add(0, -0.3 + 0.3 * h, 0);
                // Erguido: alto, inclinado para fora, balançando.
                Vec3 up = base.add(out.scale(0.6 + 0.2 * Mth.sin(age * 0.3f + k))).add(0, 3.3f * h, 0)
                        .add(new Vec3(-out.z, 0, out.x).scale(0.4 * Mth.sin(age * 0.25f + k * 2)));
                // Golpe: recua (wind-up) e desce cruzando o centro até o chão do outro lado.
                float l = lash(k);
                Vec3 tip = up;
                if (age > l - 4 && age < l + 5)
                {
                    Vec3 back = base.add(out.scale(1.6)).add(0, 3.6f * h, 0);
                    Vec3 hit = out.scale(-1.3).add(0, 0.15, 0);
                    if (age < l)
                        tip = age < l - 2 ? lerp(up, back, (age - l + 4) / 2f) : lerp(back, hit, ease((age - l + 2) / 2f));
                    else
                        tip = lerp(hit, up, ease((age - l) / 5f));
                }
                Vec3 bend = out.scale(-0.2).add(0, 1.6 * h, 0);
                BloodTendrils.draw(vc, pose, base, tip, bend, 0.32f * (0.4f + 0.6f * h), age * 0.35f + k * 2, 0.9f, light, k == 1);
            }
        }
        VertexConsumer fx = buffers.getBuffer(MagickRenderTypes.ENERGY);
        float pool = Mth.clamp(age / 4f, 0f, 1f) * (1f - Mth.clamp((age - RETRACT) / 10f, 0f, 1f));
        pose.pushPose();
        pose.translate(0, 0.04, 0);
        RuneMark.disc(fx, pose.last().pose(), 2.4f * pool, BloodTendrils.BLOOD, 0.55f * pool);
        RuneMark.ring(fx, pose.last().pose(), RING + 0.3f, 0.12f, BloodTendrils.BRIGHT, 0.4f * pool);
        pose.popPose();
        super.render(e, yaw, partialTick, pose, buffers, light);
    }

    private static Vec3 lerp(Vec3 a, Vec3 b, float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return a.add(b.subtract(a).scale(t));
    }

    @Override
    public ResourceLocation getTextureLocation(CrimsonLashEntity e)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.entity.StormEyeEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.Random;

import static com.yanonami.magick.entity.StormEyeEntity.*;

/**
 * Olho da Tempestade: nuvem de blocos de lã escura (uns 36 tufos) que se junta girando, clareia por
 * dentro a cada relâmpago; embaixo dela o "olho" (anéis e braços em espiral girando); os raios caem da
 * nuvem até os alvos; no fim a coluna de raio enorme no centro e a nuvem se desfaz.
 */
public class StormEyeRenderer extends EntityRenderer<StormEyeEntity>
{
    private static final ResourceLocation WOOL = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/gray_wool.png");
    private static final float[] DEEP = EnergyShapes.rgb(0xB08A10), GLOW = EnergyShapes.rgb(0xFFD83A), PALE = EnergyShapes.rgb(0xFFFFE8);
    private static final int PUFFS = 36;

    public StormEyeRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public boolean shouldRender(StormEyeEntity storm, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    private static float ease(float t)
    {
        t = Mth.clamp(t, 0f, 1f);
        return t * t * (3 - 2 * t);
    }

    @Override
    public void render(StormEyeEntity storm, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = storm.tickCount + partialTick;
        float gather = ease(age / GATHER), gone = ease((age - FINAL - 6) / (LIFE - FINAL - 8));
        float size = gather * (1f - gone);
        long seed = storm.getId() * 733L + storm.tickCount;

        // Quanto a nuvem clareia: relâmpago recente ou o golpe final.
        float flash = 0f;
        for (StormEyeEntity.Strike s : storm.strikes)
            flash = Math.max(flash, 1f - (age - s.tick()) / 4f);
        flash = Math.max(flash, 1f - Math.abs(age - FINAL) / 6f);
        flash = Mth.clamp(flash, 0f, 1f);

        // Nuvem.
        if (size > 0.01f)
        {
            VertexConsumer wool = buffers.getBuffer(SolidShapes.solid(WOOL));
            Random r = new Random(storm.getId() * 17L);
            pose.pushPose();
            pose.translate(0, HEIGHT, 0);
            pose.mulPose(Axis.YP.rotationDegrees(age * 0.6f));
            for (int i = 0; i < PUFFS; i++)
            {
                double a = r.nextDouble() * Mth.TWO_PI, rr = Math.sqrt(r.nextDouble()) * (RADIUS + 1.5);
                float s = 1.6f + r.nextFloat() * 1.8f, dy = r.nextFloat() * 1.4f - 0.2f + (float) (1 - rr / (RADIUS + 1.5)) * 0.8f;
                float bob = Mth.sin(age * 0.08f + i) * 0.15f;
                float spin = r.nextFloat() * 90f;
                // Junta de fora para dentro.
                float reach = (float) rr * (0.4f + 0.6f * size);
                pose.pushPose();
                pose.translate(Math.cos(a) * reach, dy + bob, Math.sin(a) * reach);
                pose.mulPose(Axis.YP.rotationDegrees(spin));
                float k = s * size;
                pose.scale(k, k * 0.6f, k);
                float shade = 0.32f + 0.08f * (i % 3) + flash * (0.55f + 0.1f * (i % 2));
                float[] tint = {shade, shade, Math.min(1f, shade * 1.12f)};
                SolidShapes.cube(wool, pose.last(), LightTexture.FULL_BRIGHT, tint);
                pose.popPose();
            }
            pose.popPose();
        }

        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Matrix4f world = pose.last().pose();

        // Relâmpagos dentro da nuvem.
        if (size > 0.3f && storm.tickCount % 5 < 2)
        {
            Random r = new Random(seed / 5);
            double a = r.nextDouble() * Mth.TWO_PI, b = a + 1 + r.nextDouble() * 2;
            float rr = RADIUS * 0.7f * size;
            Bolts.bolt(vc, world, new Vec3(Math.cos(a) * rr, HEIGHT + 0.3, Math.sin(a) * rr),
                    new Vec3(Math.cos(b) * rr, HEIGHT + 0.5, Math.sin(b) * rr), seed, 0.05f, GLOW, 0.8f * size, 2);
        }

        // O olho: anéis e braços em espiral girando embaixo da nuvem.
        if (size > 0.01f)
        {
            pose.pushPose();
            pose.translate(0, HEIGHT - 0.6f, 0);
            Matrix4f m = pose.last().pose();
            float a = 0.7f * size;
            RuneMark.ring(vc, m, 1.6f * size, 0.18f, PALE, a);
            RuneMark.ring(vc, m, 3.2f * size, 0.1f, GLOW, a * 0.8f);
            RuneMark.disc(vc, m, 2.2f * size, GLOW, a * (0.5f + flash));
            for (int arm = 0; arm < 4; arm++)
                for (int j = 0; j < 10; j++)
                {
                    float t0 = j / 10f, t1 = (j + 1) / 10f;
                    float an0 = arm * Mth.HALF_PI - age * 0.08f + t0 * 2.4f, an1 = arm * Mth.HALF_PI - age * 0.08f + t1 * 2.4f;
                    float r0 = (1.6f + t0 * RADIUS * 0.85f) * size, r1 = (1.6f + t1 * RADIUS * 0.85f) * size;
                    RuneMark.bar(vc, m, Mth.cos(an0) * r0, Mth.sin(an0) * r0, Mth.cos(an1) * r1, Mth.sin(an1) * r1, 0.12f * (1 - t0 * 0.6f),
                            GLOW, a * (1 - t0) * 0.8f);
                }
            pose.popPose();
        }

        // Raios caindo nos alvos.
        int i = 0;
        for (StormEyeEntity.Strike s : storm.strikes)
        {
            float since = age - s.tick();
            float a = Mth.clamp(1f - since / 8f, 0f, 1f);
            if (storm.tickCount % 2 == 1)
                a *= 0.6f;
            if (a <= 0f)
                continue;
            Vec3 at = s.at(), from = new Vec3(at.x * 0.85, HEIGHT - 0.5, at.z * 0.85);
            Bolts.bolt(vc, world, from, at, seed + i++ * 41, 0.11f, GLOW, a, 4);
            pose.pushPose();
            pose.translate(at.x, at.y + 0.05, at.z);
            RuneMark.disc(vc, pose.last().pose(), 1.6f, PALE, a);
            RuneMark.ring(vc, pose.last().pose(), 0.6f + since * 0.25f, 0.12f, GLOW, a);
            pose.popPose();
        }

        // Golpe final: marca no chão e a coluna.
        float warn = Mth.clamp((age - (FINAL - 20)) / 4f, 0f, 1f) * (1f - Mth.clamp((age - FINAL - 2) / 8f, 0f, 1f));
        if (warn > 0f)
        {
            pose.pushPose();
            pose.translate(0, 0.04, 0);
            RuneMark.draw(vc, pose.last().pose(), FINAL_RADIUS, age, warn, Mth.clamp((age - (FINAL - 20)) / 20f, 0f, 1f), DEEP, GLOW, PALE);
            pose.popPose();
        }
        float column = age >= FINAL - 1 ? 1f - Mth.clamp((age - FINAL) / 12f, 0f, 1f) : 0f;
        if (column > 0f)
        {
            float flick = storm.tickCount % 2 == 1 ? 0.7f : 1f;
            for (int k = 0; k < 4; k++)
            {
                double ox = Mth.cos(k * 1.7f) * 0.6, oz = Mth.sin(k * 1.7f) * 0.6;
                Bolts.bolt(vc, world, new Vec3(ox, HEIGHT - 0.4, oz), new Vec3(ox * 0.3, 0, oz * 0.3), seed + 700 + k, k == 0 ? 0.35f : 0.14f,
                        GLOW, column * flick, k == 0 ? 7 : 2);
            }
            pose.pushPose();
            pose.mulPose(Axis.XP.rotationDegrees(-90));
            float w = 1.3f * (0.6f + 0.4f * column);
            TideSpearRenderer.prism(vc, pose.last().pose(), 0f, HEIGHT, w, w * 0.7f, 12, 0f, GLOW, 0.45f * column, 0.25f * column);
            TideSpearRenderer.prism(vc, pose.last().pose(), 0f, HEIGHT, w * 0.4f, w * 0.3f, 10, 0f, PALE, 0.8f * column, 0.6f * column);
            pose.popPose();
            pose.pushPose();
            pose.translate(0, 0.06, 0);
            float ring = FINAL_RADIUS * (0.3f + 0.9f * Mth.clamp((age - FINAL + 1) / 6f, 0f, 1f));
            RuneMark.ring(vc, pose.last().pose(), ring, 0.45f, PALE, column * 0.8f);
            RuneMark.disc(vc, pose.last().pose(), 3.5f, GLOW, column);
            pose.popPose();
        }
        super.render(storm, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(StormEyeEntity storm)
    {
        return InventoryMenu.BLOCK_ATLAS;
    }
}

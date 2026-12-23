package com.yanonami.magick.client.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.boss.VelmorathOmenEntity;
import com.yanonami.magick.client.Bolts;
import com.yanonami.magick.client.EnergyShapes;
import com.yanonami.magick.client.MagickRenderTypes;
import com.yanonami.magick.client.mesh.VelmorathRiftMesh;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.List;

import static com.yanonami.magick.boss.VelmorathOmenEntity.*;

/** A fenda de olhos no céu (com o ovo subindo até ela), as colunas de luz, as faixas de runas e as penas. */
public class VelmorathOmenRenderer extends EntityRenderer<VelmorathOmenEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "velmorath_rift"), "main");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/velmorath_rift.png"),
            GLOW = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/velmorath_rift_glow.png");
    private static final float[] VIOLET = EnergyShapes.rgb(0x6A34E0), VIOLET_L = EnergyShapes.rgb(0xB48CFF), SUN = EnergyShapes.rgb(0xFF8A1E), EMBER = EnergyShapes.rgb(0xE0340A);
    private static final int EYE_COUNT = 11, BARBS = 26;

    private final ModelPart all;
    private final ModelPart[] eyes = new ModelPart[EYE_COUNT], irises = new ModelPart[EYE_COUNT], barbs = new ModelPart[BARBS], runes = new ModelPart[8];

    public VelmorathOmenRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        ModelPart root = context.bakeLayer(LAYER);
        all = VelmorathRiftMesh.get(root, "all");
        for (int i = 0; i < EYE_COUNT; i++)
        {
            eyes[i] = VelmorathRiftMesh.get(root, "eye" + i);
            irises[i] = VelmorathRiftMesh.get(root, "iris" + i);
        }
        for (int i = 0; i < BARBS; i++)
            barbs[i] = VelmorathRiftMesh.get(root, "barb" + i);
        for (int i = 0; i < 8; i++)
            runes[i] = VelmorathRiftMesh.get(root, "rune" + i);
    }

    @Override
    public void render(VelmorathOmenEntity o, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = o.age(partial);
        pose.pushPose();
        switch (o.kind())
        {
            case RIFT -> {
                if (age < EGG)
                    egg(age, pose, buffers, light);
                else
                    rift(o, age, partial, pose, buffers);
            }
            case PILLAR -> {
                if (age >= 0)
                    pillar(o, age, pose, buffers);
            }
            case RING -> ring(age, pose, buffers);
            case ORB -> orb(pose, buffers, age, 1);
            case FEATHER -> {
                Vec3 aim = o.aim();
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                Bolts.strip(vc, pose.last().pose(), List.of(aim.scale(-1.3), aim.scale(-0.4)), 0.2f, VIOLET, 0.6f);
                Bolts.strip(vc, pose.last().pose(), List.of(aim.scale(-0.5), aim.scale(0.35)), 0.34f, VIOLET, 0.9f);
                Bolts.strip(vc, pose.last().pose(), List.of(aim.scale(-0.9), aim.scale(0.6)), 0.09f, VIOLET_L, 1f);
            }
        }
        pose.popPose();
        super.render(o, yaw, partial, pose, buffers, light);
    }

    private void egg(float age, PoseStack pose, MultiBufferSource buffers, int light)
    {
        double y = eggHeight(age);
        pose.pushPose();
        pose.translate(0, y, 0);
        pose.mulPose(Axis.YP.rotationDegrees(age * age * 0.25f));
        float shake = age > 45 ? Mth.sin(age * 3) * 0.05f : 0, size = 1 + age / EGG * 0.8f;
        pose.scale(size, size, size);
        pose.translate(-0.5 + shake, -0.5, -0.5);
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(Blocks.DRAGON_EGG.defaultBlockState(), pose, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        pose.popPose();
        // Rachaduras de luz saindo do ovo.
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        Vec3 at = new Vec3(0, y, 0);
        for (int i = 0; i < age / 7; i++)
        {
            double a = i * 2.4 + age * 0.05, b = Math.sin(i * 1.7);
            Bolts.strip(vc, pose.last().pose(), List.of(at, at.add(Math.cos(a) * 2, b * 2, Math.sin(a) * 2)), 0.12f, VIOLET_L, 0.7f);
        }
    }

    private void rift(VelmorathOmenEntity o, float age, float partial, PoseStack pose, MultiBufferSource buffers)
    {
        float open = o.openness(partial), wide = open * open * (3 - 2 * open);
        pose.translate(0, SKY, 0);
        Vec3 eye = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition(), mid = o.getPosition(partial).add(0, SKY, 0), d = eye.subtract(mid);
        pose.mulPose(Axis.YP.rotation((float) Math.atan2(d.x, d.z)));
        // Inclina de leve para quem olha de baixo.
        pose.mulPose(Axis.XP.rotationDegrees(18));

        // Clarão atrás e raios em volta.
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.translate(0, 0, -0.6);
        pose.mulPose(Axis.ZP.rotationDegrees(-19));
        pose.scale(0.55f * wide, 1.35f, 1);
        for (int i = 0; i < 6; i++)
            EnergyShapes.disc(vc, pose.last().pose(), 6 + i * 1.6f + Mth.sin(age * 0.06f + i) * 0.4f, i < 3 ? SUN : VIOLET, 0.07f);
        pose.popPose();
        if (age < OPEN + 6 || age > CLOSE)
        {
            float flash = age > CLOSE ? 0.6f : 1;
            Bolts.bolt(vc, pose.last().pose(), new Vec3(4, 11, 0), new Vec3(-4, -11, 0), (long) (age / 2), 0.25f, VIOLET_L, flash, 5);
        }
        if (age > OPEN && age < CLOSE)
            for (int i = 0; i < 3; i++)
            {
                double y = Math.sin(age * 0.03 + i * 2.1) * 9;
                Vec3 a = new Vec3(y * 0.36 - 2.6, y, 0);
                Bolts.bolt(vc, pose.last().pose(), a, a.add(i % 2 == 0 ? -5 : 8, 2 - i * 2, -1), (long) (age / 3) * 7 + i, 0.05f, VIOLET_L, 0.6f, 1);
            }
        // Luz que cai até o chão enquanto ele nasce.
        float birth = o.lasting() ? 0 : Mth.clamp(Math.min((age - EYES) / 15, (CLOSE - age) / 25), 0, 1);

        pose.pushPose();
        float pulse = 1 + 0.015f * Mth.sin(age * 0.12f), scale = 1.25f * pulse;
        pose.mulPose(Axis.YP.rotationDegrees(180)); // a frente do modelo é -Z
        pose.scale(-scale * Math.max(0.02f, wide), -scale * (0.7f + 0.3f * wide), scale);
        all.resetPose();
        for (int i = 0; i < BARBS; i++)
        {
            barbs[i].resetPose();
            barbs[i].zRot += Mth.sin(age * 0.07f + i * 1.3f) * 0.16f;
            barbs[i].yScale = 0.9f + 0.25f * Mth.sin(age * 0.05f + i * 2);
        }
        for (int i = 0; i < EYE_COUNT; i++)
        {
            eyes[i].resetPose();
            irises[i].resetPose();
            // Abrem um a um, da ponta de baixo para a de cima; piscam fora de compasso.
            float lid = Mth.clamp((age - OPEN - (EYE_COUNT - 1 - i) * 6) / 10f, 0, 1) * Mth.clamp((CLOSE + 10 - age) / 12f, 0, 1);
            if (Mth.frac(age / (90 + i * 13) + i * 0.37f) < 0.05f && age > EYES)
                lid *= 0.08f;
            eyes[i].yScale = Math.max(0.04f, lid);
            // Antes de todos abrirem, cada um olha para um lado; depois, todos para você.
            float lost = 1 - Mth.clamp((age - EYES + 6) / 5, 0, 1);
            float lx = Mth.sin(age * 0.09f + i * 2.4f), ly = Mth.cos(age * 0.07f + i * 1.9f);
            irises[i].x += lx * 3.4f * lost;
            irises[i].y += ly * 2f * lost + (1 - lost) * 2.2f;
            float focus = 1 + (1 - lost) * 0.12f * Mth.sin(age * 0.3f + i);
            irises[i].xScale = irises[i].yScale = focus;
        }
        all.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        all.render(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 0.35f, 0.32f, 0.4f, 1);
        pose.popPose();

        if (birth > 0)
        {
            pose.mulPose(Axis.XP.rotationDegrees(-18));
            VertexConsumer beam = buffers.getBuffer(MagickRenderTypes.ENERGY);
            List<Vec3> fall = List.of(new Vec3(0, 0, 0), new Vec3(0, -SKY, 0));
            Bolts.strip(beam, pose.last().pose(), fall, 5f * birth, SUN, 0.12f);
            Bolts.strip(beam, pose.last().pose(), fall, 2.6f * birth, SUN, 0.16f);
            Bolts.strip(beam, pose.last().pose(), fall, 1f * birth, Bolts.CORE, 0.25f);
        }
    }

    /** Um olho se abre no chão e, quando arregala, a coluna de luz cai nele. */
    private void pillar(VelmorathOmenEntity o, float age, PoseStack pose, MultiBufferSource buffers)
    {
        ModelPart eye = eyes[3], iris = irises[3];
        eye.resetPose();
        iris.resetPose();
        eye.x = eye.y = eye.z = eye.zRot = 0;
        float lid = Mth.clamp(age / 14, 0, 1) * Mth.clamp((PILLAR_LIFE - age) / 8, 0, 1);
        eye.yScale = Math.max(0.03f, lid);
        iris.xScale = iris.yScale = age < PILLAR_HIT ? 1 - 0.35f * age / PILLAR_HIT : 1.3f;
        pose.pushPose();
        pose.translate(0, 0.08, 0);
        pose.mulPose(Axis.YP.rotationDegrees(o.getId() * 47 % 360));
        pose.mulPose(Axis.XP.rotationDegrees(90));
        float size = 1.45f;
        pose.scale(size, size, size);
        eye.render(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        pose.popPose();
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        List<Vec3> column = List.of(Vec3.ZERO, new Vec3(0, 26, 0));
        if (age < PILLAR_HIT)
            Bolts.strip(vc, pose.last().pose(), column, 0.06f + 0.1f * age / PILLAR_HIT, SUN, 0.5f);
        else
        {
            float k = Mth.clamp((PILLAR_LIFE - age) / (PILLAR_LIFE - PILLAR_HIT), 0, 1);
            Bolts.strip(vc, pose.last().pose(), column, PILLAR_RADIUS * 2 * k, SUN, 0.2f * k);
            Bolts.strip(vc, pose.last().pose(), column, PILLAR_RADIUS * 1.2f * k, SUN, 0.35f * k);
            Bolts.strip(vc, pose.last().pose(), column, PILLAR_RADIUS * 0.4f * k, Bolts.CORE, 0.7f * k);
        }
    }

    /** Uma bola de fogo dos malabares: miolo claro e línguas de chama em volta, sempre de frente para a câmera. */
    static void orb(PoseStack pose, MultiBufferSource buffers, float age, float size)
    {
        pose.pushPose();
        pose.mulPose(Minecraft.getInstance().getEntityRenderDispatcher().cameraOrientation());
        pose.scale(size, size, size);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        for (int i = 0; i < 8; i++)
        {
            float a = i * Mth.PI / 4 + age * 0.12f, len = 0.62f + 0.16f * Mth.sin(age * 0.6f + i * 2.3f);
            Bolts.strip(vc, pose.last().pose(), List.of(Vec3.ZERO, new Vec3(Mth.cos(a) * len, Mth.sin(a) * len, 0)), 0.17f, i % 2 == 0 ? SUN : EMBER, 0.45f);
        }
        EnergyShapes.disc(vc, pose.last().pose(), 0.44f, EMBER, 0.6f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.3f, SUN, 0.6f);
        EnergyShapes.disc(vc, pose.last().pose(), 0.14f, Bolts.CORE, 0.8f);
        pose.popPose();
    }

    private void ring(float age, PoseStack pose, MultiBufferSource buffers)
    {
        float r = ringRadius(age), fade = Mth.clamp((RING_LIFE - age) / 6, 0, 1);
        int n = Math.round(Mth.TWO_PI * r / 0.92f);
        // Duas passadas inteiras: pedir outro tipo de render no meio invalida o anterior.
        for (boolean glow : new boolean[] {false, true})
        {
            VertexConsumer vc = buffers.getBuffer(glow ? RenderType.eyes(GLOW) : RenderType.entityCutoutNoCull(TEXTURE));
            for (int i = 0; i < n; i++)
            {
                float a = Mth.TWO_PI * i / n + age * 0.03f;
                pose.pushPose();
                pose.translate(Mth.sin(a) * r, 0.4, Mth.cos(a) * r);
                pose.mulPose(Axis.YP.rotation(a));
                pose.scale(-1.9f, -1.7f * fade, 1.9f);
                ModelPart rune = runes[i % 8];
                rune.render(pose, vc, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                pose.popPose();
            }
        }
    }

    @Override
    public ResourceLocation getTextureLocation(VelmorathOmenEntity o)
    {
        return TEXTURE;
    }
}

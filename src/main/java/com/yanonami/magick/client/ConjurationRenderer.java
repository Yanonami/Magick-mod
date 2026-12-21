package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.ConjCardMesh;
import com.yanonami.magick.client.mesh.ConjDragonMesh;
import com.yanonami.magick.client.mesh.ConjGeodeMesh;
import com.yanonami.magick.client.mesh.ConjInkMesh;
import com.yanonami.magick.client.mesh.ConjSoulBeastMesh;
import com.yanonami.magick.client.mesh.ConjThroneMesh;
import com.yanonami.magick.entity.ConjurationEntity;
import com.yanonami.magick.entity.ConjurationEntity.Kind;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.function.BiFunction;

/** Desenha as conjurações (modelos de tools/Conjurations.java) nos tempos que {@link ConjurationEntity} define. */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ConjurationRenderer extends EntityRenderer<ConjurationEntity>
{
    private static final int BRIGHT = 0xF000F0;
    /** A camada de brilho soma à textura iluminada; inteira, estoura para branco. */
    private static final float GLOW = 0.45f;
    private static final float[] GOLD = EnergyShapes.rgb(0xFFC63A), HOLY = EnergyShapes.rgb(0xFFF6D0), IRIS = EnergyShapes.rgb(0x5AF0E0),
            SOUL = EnergyShapes.rgb(0x3AE0B0), GEM = EnergyShapes.rgb(0xF05AC0),
            FLAME = EnergyShapes.rgb(0xFF4A1A), EMBER = EnergyShapes.rgb(0xFFB040), INK = EnergyShapes.rgb(0x6A4AC0);
    private static final int TENTACLES = 8;

    private final ModelPart throne, card, beast, geode, dragon, ink;

    public ConjurationRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        throne = context.bakeLayer(layer("conj_throne"));
        card = context.bakeLayer(layer("conj_card"));
        beast = context.bakeLayer(layer("conj_soul_beast"));
        geode = context.bakeLayer(layer("conj_geode"));
        dragon = context.bakeLayer(layer("conj_dragon"));
        ink = context.bakeLayer(layer("conj_ink"));
    }

    private static ModelLayerLocation layer(String id)
    {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, id), "main");
    }

    @SubscribeEvent
    public static void onLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(layer("conj_throne"), ConjThroneMesh::create);
        event.registerLayerDefinition(layer("conj_card"), ConjCardMesh::create);
        event.registerLayerDefinition(layer("conj_soul_beast"), ConjSoulBeastMesh::create);
        event.registerLayerDefinition(layer("conj_geode"), ConjGeodeMesh::create);
        event.registerLayerDefinition(layer("conj_dragon"), ConjDragonMesh::create);
        event.registerLayerDefinition(layer("conj_ink"), ConjInkMesh::create);
    }

    @SubscribeEvent
    public static void onRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerEntityRenderer(ModEntities.CONJURATION.get(), ConjurationRenderer::new);
    }

    @Override
    public boolean shouldRender(ConjurationEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(ConjurationEntity e)
    {
        return texture(switch (e.kind())
        {
            case THRONE -> "conj_throne";
            case CARDS -> "conj_card";
            case SOUL_BEAST -> "conj_soul_beast";
            case GEODES -> "conj_geode";
            case DRAGON -> "conj_dragon";
            case INK -> "conj_ink";
        });
    }

    private static ResourceLocation texture(String id)
    {
        return ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + ".png");
    }

    @Override
    public void render(ConjurationEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partial;
        pose.pushPose();
        switch (e.kind())
        {
            case THRONE -> throne(e, age, partial, pose, buffers);
            case CARDS -> card(e, age, pose, buffers);
            case SOUL_BEAST -> beast(e, age, pose, buffers);
            case GEODES -> geode(e, age, pose, buffers);
            case DRAGON -> dragon(e, age, pose, buffers);
            case INK -> ink(age, pose, buffers);
        }
        pose.popPose();
    }

    private void throne(ConjurationEntity e, float age, float partial, PoseStack pose, MultiBufferSource buffers)
    {
        BiFunction<ModelPart, String, ModelPart> get = ConjThroneMesh::get;
        throne.getAllParts().forEach(ModelPart::resetPose);
        float saw = Mth.clamp((age - ConjurationEntity.SAW + 6) / 8f, 0f, 1f), spin = age * 0.07f + saw * age * 1.1f;
        for (int i = 0; i < 3; i++)
        {
            // Os anéis giram cada um no seu eixo; na serra, deitam todos no mesmo plano.
            ModelPart ring = get.apply(throne, "ring" + i);
            ring.xRot = Mth.lerp(saw, ring.xRot + age * (0.05f + i * 0.02f), Mth.HALF_PI);
            ring.yRot = Mth.lerp(saw, ring.yRot + age * 0.04f * (i % 2 == 0 ? 1 : -1), spin * (i % 2 == 0 ? 1 : -1));
            ring.zRot *= 1 - saw;
        }
        for (int i = 0; i < 4; i++)
        {
            ModelPart wing = get.apply(throne, "wing" + i);
            wing.zRot += Mth.sin(age * 0.12f + i) * 0.08f;
            wing.xRot += Mth.sin(age * 0.18f) * 0.2f;
            wing.xScale = wing.yScale = wing.zScale = Math.max(0.01f, 1 - saw);
        }
        Vec3 self = e.getPosition(partial), spot = e.spot();
        Vec3 gaze = spot != null && age < ConjurationEntity.SAW ? spot.subtract(self) : e.aim();
        float size = 1.1f * Mth.clamp(age / 12f, 0f, 1f) * Mth.clamp((Kind.THRONE.life - age) / 6f, 0f, 1f);

        if (saw > 0)
        {
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            pose.pushPose();
            pose.mulPose(Axis.XP.rotationDegrees(90));
            EnergyShapes.ring(vc, pose.last().pose(), 1.05f * size, 0.9f * size, GOLD, 0.35f * saw);
            EnergyShapes.ring(vc, pose.last().pose(), 1.2f * size, 0.12f, HOLY, 0.8f * saw);
            pose.popPose();
        }
        else if (spot != null)
            for (int beam : ConjurationEntity.BEAMS)
            {
                float t = age - beam;
                if (t < -4 || t > 6)
                    continue;
                // Uma linha fina mira; depois o raio cheio, que afina até sumir.
                float width = t < 0 ? 0.03f : 0.32f * (1 - t / 6f), alpha = t < 0 ? 0.4f : 0.9f;
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                List<Vec3> line = List.of(gaze.normalize().scale(0.45), gaze);
                Bolts.strip(vc, pose.last().pose(), line, width * 2.2f, IRIS, alpha * 0.4f);
                Bolts.strip(vc, pose.last().pose(), line, width * 1.2f, GOLD, alpha * 0.7f);
                Bolts.strip(vc, pose.last().pose(), line, width * 0.5f, HOLY, alpha);
            }
        if (saw < 1)
            face(pose, gaze);
        model(throne, "conj_throne", pose, buffers, size, 1f);
    }

    private void card(ConjurationEntity e, float age, PoseStack pose, MultiBufferSource buffers)
    {
        for (int s = 0; s < 4; s++)
            ConjCardMesh.get(card, "suit" + s).visible = s == e.index() % 4;
        int launch = ConjurationEntity.launch(e.index());
        if (age < launch)
        {
            // Em volta do dono, de frente para fora, abrindo uma depois da outra.
            float a = e.index() * Mth.TWO_PI / ConjurationEntity.CARDS + age * 0.16f;
            face(pose, new Vec3(Mth.cos(a), 0.15, Mth.sin(a)));
            pose.mulPose(Axis.YP.rotationDegrees(Math.max(0, 8 - age) * 40));
            model(card, "conj_card", pose, buffers, 0.75f * Mth.clamp((age - e.index() * 0.5f) / 4f, 0f, 1f), 1f);
            return;
        }
        // Em voo: deitada, girando como um disco.
        face(pose, e.aim());
        pose.mulPose(Axis.XP.rotationDegrees(80));
        pose.mulPose(Axis.ZP.rotationDegrees((age - launch) * 55));
        model(card, "conj_card", pose, buffers, 0.75f, 1f);
    }

    private void beast(ConjurationEntity e, float age, PoseStack pose, MultiBufferSource buffers)
    {
        beast.getAllParts().forEach(ModelPart::resetPose);
        float bite = Mth.abs(Mth.sin(age * 0.42f));
        ConjSoulBeastMesh.get(beast, "jaw").xRot += 0.1f + bite * 0.75f;
        ConjSoulBeastMesh.get(beast, "head").xRot -= bite * 0.3f;
        for (int i = 0; i < 10; i++)
        {
            ModelPart wisp = ConjSoulBeastMesh.get(beast, "wisp" + i);
            wisp.xRot += Mth.sin(age * 0.5f + i * 1.3f) * 0.25f;
            wisp.zRot += Mth.cos(age * 0.4f + i) * 0.2f;
            wisp.yScale = 1.2f + Mth.sin(age * 0.7f + i * 2f) * 0.3f;
        }
        float out = Mth.clamp((Kind.SOUL_BEAST.life - age) / 5f, 0f, 1f);
        face(pose, e.aim());
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        for (int i = 0; i < 4; i++)
        {
            // Anéis de almas ficando para trás.
            pose.pushPose();
            pose.translate(0, 0, 1.4 + i * 1.1);
            EnergyShapes.ring(vc, pose.last().pose(), 0.9f - i * 0.12f + bite * 0.15f, 0.14f, SOUL, 0.5f * out * (1 - i * 0.2f));
            pose.popPose();
        }
        model(beast, "conj_soul_beast", pose, buffers, 2.4f * Mth.clamp(age / 5f, 0.1f, 1f), 0.85f * out);
    }

    private void geode(ConjurationEntity e, float age, PoseStack pose, MultiBufferSource buffers)
    {
        float t = age - ConjurationEntity.sprout(e.index());
        if (t < 0)
            return;
        // Rompe o chão passando um pouco do tamanho; antes de estourar, treme e incha.
        float swell = Mth.clamp((t - ConjurationEntity.GEODE_BURST + 8) / 8f, 0f, 1f), gone = Mth.clamp((t - ConjurationEntity.GEODE_BURST) / 3f, 0f, 1f);
        float grow = t < 4 ? t / 4f * 1.2f : Mth.lerp(Mth.clamp((t - 4) / 3f, 0f, 1f), 1.2f, 1f);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.translate(0, 0.04, 0);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        EnergyShapes.ring(vc, pose.last().pose(), 0.6f + Math.min(t, 8) * 0.14f, 0.18f, GEM, 0.6f * Math.max(0, 1 - t / 12f) + swell * 0.5f * (1 - gone));
        pose.popPose();
        if (gone >= 1)
            return;
        pose.mulPose(Axis.YP.rotationDegrees(e.index() * 67));
        pose.translate(Mth.sin(age * 2.7f) * 0.04f * swell, 0, 0);
        float s = (1.3f + e.index() * 0.13f) * (1 + swell * 0.12f) * (1 - gone);
        pose.scale(1f, grow, 1f);
        model(geode, "conj_geode", pose, buffers, s, 1f);
    }

    private void dragon(ConjurationEntity e, float age, PoseStack pose, MultiBufferSource buffers)
    {
        dragon.getAllParts().forEach(ModelPart::resetPose);
        float roar = Mth.clamp((age - ConjurationEntity.ROAR) / 4f, 0f, 1f) * Mth.clamp((ConjurationEntity.HUSH - age) / 4f, 0f, 1f);
        ConjDragonMesh.get(dragon, "jaw").xRot += 0.08f + roar * (0.65f + Mth.sin(age * 1.9f) * 0.05f);
        ConjDragonMesh.get(dragon, "head").xRot -= roar * 0.18f;
        for (int i = 0; i < 6; i++)
            ConjDragonMesh.get(dragon, "neck" + i).yRot += Mth.sin(age * 0.16f - i * 0.6f) * 0.09f;
        for (int i = 0; i < 8; i++)
        {
            ModelPart wisp = ConjDragonMesh.get(dragon, "wisp" + i);
            wisp.zRot += Mth.sin(age * 0.3f + i * 1.3f) * 0.18f;
            wisp.yScale = 1.1f + Mth.sin(age * 0.6f + i * 2f) * 0.25f;
        }
        float in = Mth.clamp(age / 8f, 0.05f, 1f), out = Mth.clamp((Kind.DRAGON.life - age) / 6f, 0f, 1f);
        face(pose, e.aim());
        if (roar > 0)
        {
            // O rugido: ondas de fogo que abrem em cone.
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            for (int i = 0; i < 9; i++)
            {
                float f = (age * 0.09f + i / 9f) % 1f;
                pose.pushPose();
                pose.translate(0, 0, -2 - f * 9);
                EnergyShapes.ring(vc, pose.last().pose(), 0.25f + f * 2.4f, 0.4f * (1 - f) + 0.08f, i % 2 == 0 ? FLAME : EMBER, 0.75f * roar * (1 - f));
                pose.popPose();
            }
        }
        model(dragon, "conj_dragon", pose, buffers, 2.2f * in, 0.9f * out);
    }

    private void ink(float age, PoseStack pose, MultiBufferSource buffers)
    {
        float rise = Mth.clamp(age / ConjurationEntity.GRAB, 0f, 1f), out = Mth.clamp((Kind.INK.life - age) / 8f, 0f, 1f);
        // Durante o aperto a curva fecha para o centro; na batida os braços caem para fora.
        float slam = Mth.clamp((age - ConjurationEntity.SLAM + 4) / 4f, 0f, 1f), grip = Mth.clamp((age - 4) / 8f, 0f, 1f) * (1 - slam);
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        pose.pushPose();
        pose.translate(0, 0.06, 0);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        EnergyShapes.ring(vc, pose.last().pose(), ConjurationEntity.INK_RADIUS * rise + slam * 1.5f, 0.25f, INK, 0.7f * out);
        pose.popPose();
        for (int i = 0; i < TENTACLES; i++)
        {
            boolean inner = i % 2 == 1;
            for (int k = 0; k < 8; k++)
            {
                ModelPart seg = ConjInkMesh.get(ink, "seg" + k);
                seg.resetPose();
                seg.xRot = 0.05f + grip * (inner ? 0.2f : 0.27f) - slam * 0.24f + Mth.sin(age * 0.22f - k * 0.6f + i * 1.4f) * 0.1f;
                seg.zRot = Mth.sin(age * 0.17f - k * 0.5f + i * 2.3f) * 0.11f;
            }
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(i * 360f / TENTACLES));
            pose.translate(0, 0.02 + i * 0.004, inner ? 1.6 : 3.4);
            float size = (inner ? 1.5f : 1.25f) * Math.max(0.05f, out);
            pose.scale(1f, Math.max(0.03f, rise * rise), 1f);
            model(ink, "conj_ink", pose, buffers, size, 1f);
            pose.popPose();
        }
    }

    /** Vira a frente (-Z) do modelo para "dir". */
    private static void face(PoseStack pose, Vec3 dir)
    {
        pose.mulPose(Axis.YP.rotation((float) Math.atan2(-dir.x, -dir.z)));
        pose.mulPose(Axis.XP.rotation((float) Math.atan2(dir.y, dir.horizontalDistance())));
    }

    private static void model(ModelPart root, String id, PoseStack pose, MultiBufferSource buffers, float scale, float alpha)
    {
        if (scale <= 0.01f || alpha <= 0.01f)
            return;
        pose.pushPose();
        pose.scale(-scale, -scale, scale);
        RenderType body = alpha < 1f ? RenderType.entityTranslucentEmissive(texture(id)) : RenderType.entityCutoutNoCull(texture(id));
        root.render(pose, buffers.getBuffer(body), BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, alpha);
        root.render(pose, buffers.getBuffer(RenderType.eyes(texture(id + "_glow"))), BRIGHT, OverlayTexture.NO_OVERLAY, GLOW * alpha, GLOW * alpha, GLOW * alpha, 1f);
        pose.popPose();
    }
}

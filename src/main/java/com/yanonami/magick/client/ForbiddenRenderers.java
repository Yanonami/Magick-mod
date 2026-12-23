package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.DeathDemonMesh;
import com.yanonami.magick.client.mesh.GorrumakEyeMesh;
import com.yanonami.magick.client.mesh.ZhaerakHoundMesh;
import com.yanonami.magick.entity.AuraelTearsEntity;
import com.yanonami.magick.entity.KawthruunFlockEntity;
import com.yanonami.magick.entity.SylmorrowMaidenEntity;
import com.yanonami.magick.entity.GorrumakEyeEntity;
import com.yanonami.magick.entity.HrimvaldAntlersEntity;
import com.yanonami.magick.entity.MorvessaChainsEntity;
import com.yanonami.magick.entity.OubliathEyeEntity;
import com.yanonami.magick.entity.NhalgorMawEntity;
import com.yanonami.magick.entity.ZhaerakHoundEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.List;

/** Os desenhos das magias proibidas (Água, Terra, Raio, Gelo, Gravidade e Morte) (modelos de tools/Demons.java). */
public final class ForbiddenRenderers
{
    public static final ModelLayerLocation EYE = layer("gorrumak_eye"), HOUND = layer("zhaerak_hound"), SKULL = layer("hrimvald_skull"),
            VOID_EYE = layer("oubliath_eye"), SPECTRE = layer("morvessa_spectre"), MASK = layer("aurael_mask"),
            CROW = layer("kawthruun_crow"), MAIDEN = layer("sylmorrow_maiden");

    private ForbiddenRenderers() {}

    private static ModelLayerLocation layer(String id)
    {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, id), "main");
    }

    private static ResourceLocation tex(String id)
    {
        return ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + ".png");
    }

    /** Modelo simples: só devolve a raiz; quem anima é o renderizador. */
    static class Plain<T extends Entity> extends HierarchicalModel<T>
    {
        final ModelPart root;

        Plain(ModelPart root)
        {
            this.root = root;
        }

        @Override
        public ModelPart root()
        {
            return root;
        }

        @Override
        public void setupAnim(T e, float a, float b, float c, float d, float f) {}
    }

    /** Base: desenha o modelo virado para o yaw da entidade, numa escala, com a camada de brilho. */
    abstract static class Base<T extends Entity> extends EntityRenderer<T>
    {
        final Plain<T> model;
        final ResourceLocation texture, glow;
        final float scale;
        boolean spectral;

        Base(EntityRendererProvider.Context context, ModelLayerLocation layer, String id, float scale)
        {
            super(context);
            model = new Plain<>(context.bakeLayer(layer));
            texture = tex(id);
            glow = tex(id + "_glow");
            this.scale = scale;
        }

        @Override
        public boolean shouldRender(T e, Frustum frustum, double x, double y, double z)
        {
            return true;
        }

        @Override
        public ResourceLocation getTextureLocation(T e)
        {
            return texture;
        }

        void drawModel(T e, float partial, PoseStack pose, MultiBufferSource buffers, float lift, float alpha)
        {
            pose.pushPose();
            pose.mulPose(Axis.YP.rotationDegrees(180f - Mth.rotLerp(partial, e.yRotO, e.getYRot())));
            pose.translate(0, lift, 0);
            pose.scale(-scale, -scale, scale);
            pose.translate(0, -1.501f, 0);
            if (spectral)
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucentEmissive(texture)), LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 0.75f, 0.9f, 1f, alpha * 0.8f);
            else
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(texture)), LightTexture.pack(12, 12),
                        OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(glow)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, alpha);
            pose.popPose();
        }

        static void mark(PoseStack pose, MultiBufferSource buffers, float radius, float age, float appear, float urgency, int deep, int mid, int bright)
        {
            pose.pushPose();
            pose.translate(0, 0.03, 0);
            RuneMark.draw(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), radius, age, appear, urgency,
                    EnergyShapes.rgb(deep), EnergyShapes.rgb(mid), EnergyShapes.rgb(bright));
            pose.popPose();
        }
    }

    /**
     * Bocarra de Nhalgor, desenhada em código: o redemoinho de água negra (anéis da textura da água
     * girando em espiral, com a borda erguida e o centro escuro), riscos de espuma, a isca subindo do
     * centro com o clarão, e a cabeça de Nhalgor que rompe a água e morde o centro.
     */
    public static class Maw extends EntityRenderer<NhalgorMawEntity>
    {
        private static final ResourceLocation WATER = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/water_still.png"),
                STALK = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/deepslate.png");
        private static final int RINGS = 9, SEGMENTS = 40;
        public static final ModelLayerLocation HEAD = layer("nhalgor_head");
        private static final ResourceLocation HEAD_TEX = tex("nhalgor_head"), HEAD_GLOW = tex("nhalgor_head_glow");
        private final Plain<NhalgorMawEntity> head;
        private final ModelPart jaw, rightFin, leftFin, bulb, lure2;
        private static final float[] FOAM = EnergyShapes.rgb(0xB8F4FF), BIOLUM = EnergyShapes.rgb(0x5AF0FF), DEEP = EnergyShapes.rgb(0x0A3050);

        public Maw(EntityRendererProvider.Context context)
        {
            super(context);
            head = new Plain<>(context.bakeLayer(HEAD));
            jaw = com.yanonami.magick.client.mesh.NhalgorHeadMesh.get(head.root, "jaw");
            rightFin = com.yanonami.magick.client.mesh.NhalgorHeadMesh.get(head.root, "right_fin");
            leftFin = com.yanonami.magick.client.mesh.NhalgorHeadMesh.get(head.root, "left_fin");
            bulb = com.yanonami.magick.client.mesh.NhalgorHeadMesh.get(head.root, "bulb");
            lure2 = com.yanonami.magick.client.mesh.NhalgorHeadMesh.get(head.root, "lure2");
        }

        @Override
        public boolean shouldRender(NhalgorMawEntity e, Frustum frustum, double x, double y, double z)
        {
            return true;
        }

        @Override
        public ResourceLocation getTextureLocation(NhalgorMawEntity e)
        {
            return WATER;
        }

        /** Altura da superfície do redemoinho a uma fração do raio (0 = centro, 1 = borda). */
        private static float surface(float f)
        {
            return 0.06f + 0.55f * f * f - 0.25f * (1 - f) * (1 - f);
        }

        @Override
        public void render(NhalgorMawEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float v = NhalgorMawEntity.vortex(age);
            float radius = NhalgorMawEntity.RADIUS * v;
            if (radius > 0.05f)
            {
                drawWater(pose, buffers, radius, age);
                drawFoam(pose, buffers, radius, age, v);
            }
            drawLure(pose, buffers, age);
            drawHead(e, partial, pose, buffers, age);
            super.render(e, yaw, partial, pose, buffers, light);
        }

        private void drawWater(PoseStack pose, MultiBufferSource buffers, float radius, float age)
        {
            VertexConsumer vc = buffers.getBuffer(RenderType.entityTranslucent(WATER));
            PoseStack.Pose p = pose.last();
            int frame = (int) (age * 0.5f) % 32;
            float v0 = frame / 32f, v1 = (frame + 1) / 32f;
            int lit = LightTexture.pack(10, 10);
            for (int i = 0; i < RINGS; i++)
            {
                float f0 = 1f - i / (float) RINGS, f1 = 1f - (i + 1) / (float) RINGS;
                float r0 = radius * f0, r1 = radius * f1, y0 = surface(f0), y1 = surface(f1);
                // Mais escuro para o centro; cada anel gira mais rápido que o de fora (espiral).
                float d0 = 0.25f + 0.55f * f0, d1 = 0.25f + 0.55f * f1;
                float spin0 = age * (0.06f + 0.22f * (1 - f0)), spin1 = age * (0.06f + 0.22f * (1 - f1));
                for (int k = 0; k < SEGMENTS; k++)
                {
                    float a0 = k * Mth.TWO_PI / SEGMENTS, a1 = (k + 1) * Mth.TWO_PI / SEGMENTS;
                    float u0 = k * 4f / SEGMENTS, u1 = (k + 1) * 4f / SEGMENTS;
                    quadVertex(vc, p, Mth.cos(a0 + spin0) * r0, y0, Mth.sin(a0 + spin0) * r0, u0, v0, d0, lit);
                    quadVertex(vc, p, Mth.cos(a1 + spin0) * r0, y0, Mth.sin(a1 + spin0) * r0, u1, v0, d0, lit);
                    quadVertex(vc, p, Mth.cos(a1 + spin1) * r1, y1, Mth.sin(a1 + spin1) * r1, u1, v1, d1, lit);
                    quadVertex(vc, p, Mth.cos(a0 + spin1) * r1, y1, Mth.sin(a0 + spin1) * r1, u0, v1, d1, lit);
                }
            }
        }

        private static void quadVertex(VertexConsumer vc, PoseStack.Pose p, float x, float y, float z, float u, float v, float d, int light)
        {
            vc.vertex(p.pose(), x, y, z).color(0.18f * d, 0.42f * d, 0.6f * d, 0.92f).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                    .uv2(light).normal(p.normal(), 0, 1, 0).endVertex();
        }

        /** Riscos de espuma em espiral girando por cima da água, e o brilho do fundo. */
        private void drawFoam(PoseStack pose, MultiBufferSource buffers, float radius, float age, float v)
        {
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            Matrix4f m = pose.last().pose();
            for (int arm = 0; arm < 5; arm++)
            {
                float base = arm * Mth.TWO_PI / 5 + age * 0.15f;
                for (int s = 0; s < 14; s++)
                {
                    float f0 = 1f - s / 14f, f1 = 1f - (s + 1) / 14f;
                    float a0 = base + (1 - f0) * 4.5f, a1 = base + (1 - f1) * 4.5f;
                    float w = 0.12f + 0.1f * f0;
                    float alpha = 0.35f * v * (0.4f + 0.6f * f0);
                    float r0 = radius * f0, r1 = radius * f1, y0 = surface(f0) + 0.03f, y1 = surface(f1) + 0.03f;
                    float nx0 = -Mth.sin(a0) * w, nz0 = Mth.cos(a0) * w, nx1 = -Mth.sin(a1) * w, nz1 = Mth.cos(a1) * w;
                    float x0 = Mth.cos(a0) * r0, z0 = Mth.sin(a0) * r0, x1 = Mth.cos(a1) * r1, z1 = Mth.sin(a1) * r1;
                    vc.vertex(m, x0 - nx0, y0, z0 - nz0).color(FOAM[0], FOAM[1], FOAM[2], alpha).endVertex();
                    vc.vertex(m, x0 + nx0, y0, z0 + nz0).color(FOAM[0], FOAM[1], FOAM[2], alpha).endVertex();
                    vc.vertex(m, x1 + nx1, y1, z1 + nz1).color(FOAM[0], FOAM[1], FOAM[2], alpha).endVertex();
                    vc.vertex(m, x1 - nx1, y1, z1 - nz1).color(FOAM[0], FOAM[1], FOAM[2], alpha).endVertex();
                }
            }
            // Anel de luz na borda.
            pose.pushPose();
            pose.translate(0, surface(1) + 0.04f, 0);
            pose.mulPose(Axis.XP.rotationDegrees(90));
            EnergyShapes.ring(vc, pose.last().pose(), radius, 0.25f, BIOLUM, 0.5f * v);
            EnergyShapes.ring(vc, pose.last().pose(), radius * 0.35f, 0.4f, DEEP, 0.6f * v);
            pose.popPose();
        }

        /** A isca: haste curva subindo do centro, a lâmpada pulsando e o clarão que cega. */
        private void drawLure(PoseStack pose, MultiBufferSource buffers, float age)
        {
            float up = Mth.clamp((age - NhalgorMawEntity.LURE) / 8f, 0f, 1f) * (1f - Mth.clamp((age - NhalgorMawEntity.FANGS) / 8f, 0f, 1f));
            if (up <= 0)
                return;
            float h = 6.5f * up, sway = Mth.sin(age * 0.2f) * 0.5f;
            Vec3 top = new Vec3(sway + 1.2f * up, h, 0.6f * up);
            List<Vec3> pts = List.of(new Vec3(0, -0.5, 0), new Vec3(sway * 0.3, h * 0.55, 0), new Vec3(sway * 0.7 + 0.4 * up, h * 0.9, 0.2 * up), top);
            SolidShapes.tube(buffers.getBuffer(SolidShapes.solid(STALK)), pose.last(), pts, new float[] {0.22f, 0.16f, 0.12f, 0.1f}, 6,
                    LightTexture.pack(8, 8), new float[] {0.35f, 0.5f, 0.55f}, 0.5f);
            pose.pushPose();
            pose.translate(top.x, top.y - 0.35, top.z);
            pose.mulPose(entityRenderDispatcher.cameraOrientation());
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            float pulse = 0.55f + 0.15f * Mth.sin(age * 0.7f);
            EnergyShapes.disc(vc, pose.last().pose(), pulse, BIOLUM, 0.9f);
            EnergyShapes.disc(vc, pose.last().pose(), pulse * 0.5f, FOAM, 1f);
            EnergyShapes.disc(vc, pose.last().pose(), pulse * 2.2f, BIOLUM, 0.25f);
            float flash = age < NhalgorMawEntity.FLASH ? 0f : 1f - Mth.clamp((age - NhalgorMawEntity.FLASH) / 8f, 0f, 1f);
            if (flash > 0)
            {
                EnergyShapes.disc(vc, pose.last().pose(), 2f + 10f * (1 - flash), FOAM, flash);
                EnergyShapes.ring(vc, pose.last().pose(), 3f + 14f * (1 - flash), 0.8f, BIOLUM, flash);
            }
            pose.popPose();
        }

        /** A cabeça: rompe do centro com a boca escancarada para o alto, morde junto com as presas e afunda. */
        private void drawHead(NhalgorMawEntity e, float partial, PoseStack pose, MultiBufferSource buffers, float age)
        {
            float rise = NhalgorMawEntity.headRise(age);
            if (rise < -6.5f)
                return;
            head.root.getAllParts().forEach(ModelPart::resetPose);
            float t = age - NhalgorMawEntity.SNAP;
            float open = t < -2 ? Mth.clamp((age - NhalgorMawEntity.FANGS) / 6f, 0f, 1f) : t < 0 ? 1f - (t + 2) / 2f : 0f;
            jaw.xRot += 1.05f * open + (t >= 0 && t < 6 ? Mth.sin(age * 3f) * 0.04f : 0);
            float flap = Mth.sin(age * 0.5f) * 0.25f;
            rightFin.yRot -= 0.3f * open + flap;
            leftFin.yRot += 0.3f * open + flap;
            lure2.xRot += Mth.sin(age * 0.3f) * 0.2f;
            float pulse = 1f + 0.3f * Mth.sin(age * 0.6f);
            bulb.xScale = bulb.yScale = bulb.zScale = pulse;
            float shake = t >= 0 && t < 8 ? Mth.sin(age * 2.5f) * 4f * (1 - t / 8f) : 0;
            pose.pushPose();
            pose.translate(0, rise, 0);
            pose.mulPose(Axis.YP.rotationDegrees(180f - Mth.rotLerp(partial, e.yRotO, e.getYRot()) + shake));
            // Boca para o alto (um pouco inclinada para quem lançou) e mais deitada depois da mordida.
            pose.mulPose(Axis.XP.rotationDegrees(72f - 25f * (1 - open) * Mth.clamp(t / 6f, 0f, 1f)));
            pose.scale(-3.2f, -3.2f, 3.2f);
            pose.translate(0, -1.501f, 0);
            head.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(HEAD_TEX)), LightTexture.pack(10, 10),
                    OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            head.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(HEAD_GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            pose.popPose();
        }
    }

    /** Olhar de Gorrumak: anel de runas, o olho subindo, as pálpebras de pedra abrindo e fechando. */
    public static class Eye extends Base<GorrumakEyeEntity>
    {
        private final ModelPart ball, upper, lower;

        public Eye(EntityRendererProvider.Context context)
        {
            super(context, EYE, "gorrumak_eye", 2.2f);
            ball = GorrumakEyeMesh.get(model.root, "ball");
            upper = GorrumakEyeMesh.get(model.root, "upper_lid");
            lower = GorrumakEyeMesh.get(model.root, "lower_lid");
        }

        @Override
        public void render(GorrumakEyeEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float open = GorrumakEyeEntity.open(age);
            mark(pose, buffers, GorrumakEyeEntity.RADIUS, age, Mth.clamp(age / 8f, 0f, 1f) * (1f - Mth.clamp((age - GorrumakEyeEntity.CLOSE) / 10f, 0f, 1f)),
                    open, 0x5A3A10, 0xE08A2A, 0xFFE890);
            model.root.getAllParts().forEach(ModelPart::resetPose);
            upper.xRot -= 1.75f * open;
            lower.xRot += 1.75f * open;
            // O olho varre o lugar procurando, tremendo.
            ball.yRot += Mth.sin(age * 0.08f) * 0.35f * open;
            ball.xRot += Mth.sin(age * 0.11f) * 0.08f * open;
            ball.x += Mth.sin(age * 2.7f) * 0.15f * (age < GorrumakEyeEntity.RISE ? 1f : 0f);
            drawModel(e, partial, pose, buffers, GorrumakEyeEntity.rise(age), 1f);
            super.render(e, yaw, partial, pose, buffers, light);
        }
    }

    /** Caçada de Zhaerak: o cão espectral correndo, patas em galope e boca aberta. */
    public static class Hound extends Base<ZhaerakHoundEntity>
    {
        private final ModelPart body, head, jaw, tail;
        private final ModelPart[] legs = new ModelPart[4];

        public Hound(EntityRendererProvider.Context context)
        {
            super(context, HOUND, "zhaerak_hound", 2f);
            spectral = true;
            body = ZhaerakHoundMesh.get(model.root, "body");
            head = ZhaerakHoundMesh.get(model.root, "head");
            jaw = ZhaerakHoundMesh.get(model.root, "jaw");
            tail = ZhaerakHoundMesh.get(model.root, "tail");
            String[] names = {"front_right_leg", "front_left_leg", "back_right_leg", "back_left_leg"};
            for (int i = 0; i < 4; i++)
                legs[i] = ZhaerakHoundMesh.get(model.root, names[i]);
        }

        @Override
        public void render(ZhaerakHoundEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            model.root.getAllParts().forEach(ModelPart::resetPose);
            float gallop = age * 1.4f;
            for (int i = 0; i < 4; i++)
                legs[i].xRot += Mth.sin(gallop + (i < 2 ? 0 : Mth.PI) + (i % 2) * 0.4f) * 0.9f;
            body.xRot += Mth.sin(gallop) * 0.08f;
            head.xRot += Mth.sin(gallop + 1f) * 0.1f;
            jaw.xRot += 0.4f + 0.3f * Math.max(0, Mth.sin(age * 0.8f));
            tail.yRot += Mth.sin(age * 0.9f) * 0.4f;
            float flicker = 0.75f + 0.25f * Mth.sin(age * 3.1f);
            drawModel(e, partial, pose, buffers, 0f, flicker);
            super.render(e, yaw, partial, pose, buffers, light);
        }
    }

    /**
     * Chifres de Hrimvald: a geada no chão com cristais na borda, os blocos de gelo em volta dos
     * presos, o crânio gigante subindo do meio e rugindo, e as estacas de gelo que rompem
     * debaixo de cada preso.
     */
    public static class Antlers extends Base<HrimvaldAntlersEntity>
    {
        private static final ResourceLocation PACKED = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/packed_ice.png");
        private static final float[] FROST = EnergyShapes.rgb(0x8CE0FF), WHITE = EnergyShapes.rgb(0xF0FCFF), ICE_TINT = {0.85f, 0.97f, 1f};
        private final ModelPart head, jaw, rightAntler, leftAntler;

        public Antlers(EntityRendererProvider.Context context)
        {
            super(context, SKULL, "hrimvald_skull", 4.5f);
            head = com.yanonami.magick.client.mesh.HrimvaldSkullMesh.get(model.root, "head");
            jaw = com.yanonami.magick.client.mesh.HrimvaldSkullMesh.get(model.root, "jaw");
            rightAntler = com.yanonami.magick.client.mesh.HrimvaldSkullMesh.get(model.root, "right_antler");
            leftAntler = com.yanonami.magick.client.mesh.HrimvaldSkullMesh.get(model.root, "left_antler");
        }

        @Override
        public void render(HrimvaldAntlersEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float frost = HrimvaldAntlersEntity.frost(age);
            int lit = LightTexture.pack(13, 13);

            // Geada no chão e cristais nascendo na borda.
            float radius = HrimvaldAntlersEntity.RADIUS * frost;
            mark(pose, buffers, radius, age, frost, age > HrimvaldAntlersEntity.SKULL ? 1f : 0.3f, 0x1A3A50, 0x8CE0FF, 0xF0FCFF);
            pose.pushPose();
            pose.translate(0, 0.05, 0);
            pose.mulPose(Axis.XP.rotationDegrees(90));
            EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), radius, WHITE, 0.22f * frost);
            pose.popPose();
            VertexConsumer packed = buffers.getBuffer(SolidShapes.solid(PACKED));
            for (int i = 0; i < 18; i++)
            {
                float a = i * Mth.TWO_PI / 18 + (i % 3) * 0.1f;
                float h = (0.6f + (i * 7 % 5) * 0.25f) * frost;
                Vec3 base = new Vec3(Mth.cos(a) * radius, -0.2, Mth.sin(a) * radius);
                Vec3 dir = new Vec3(Mth.cos(a) * 0.4, 1, Mth.sin(a) * 0.4).normalize();
                SolidShapes.cone(packed, pose.last(), base, dir, 0.25f + (i % 2) * 0.1f, h, lit, ICE_TINT);
            }

            // O crânio gigante.
            float skull = HrimvaldAntlersEntity.skull(age);
            if (skull > -8.5f)
            {
                model.root.getAllParts().forEach(ModelPart::resetPose);
                float t = age - HrimvaldAntlersEntity.ROAR;
                float roar = t < -8 ? 0 : t < 0 ? (t + 8) / 8f : Math.max(0, 1 - t / 16f);
                jaw.xRot += 0.15f + roar * 0.9f + Mth.sin(age * 0.5f) * 0.04f;
                head.xRot += -roar * 0.45f + (age < HrimvaldAntlersEntity.ROAR - 6 ? Mth.sin(age * 2.5f) * 0.04f : 0);
                rightAntler.zRot += Mth.sin(age * 0.1f) * 0.04f;
                leftAntler.zRot -= Mth.sin(age * 0.1f) * 0.04f;
                drawModel(e, partial, pose, buffers, skull - 1.2f, 1f);
                if (t >= 0 && t < 14)
                {
                    float f = t / 14f;
                    pose.pushPose();
                    pose.translate(0, 0.15, 0);
                    pose.mulPose(Axis.XP.rotationDegrees(90));
                    EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 2f + f * (HrimvaldAntlersEntity.RADIUS + 4), 0.9f, WHITE, 1 - f);
                    EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 1.5f + f * (HrimvaldAntlersEntity.RADIUS + 2), 0.5f, FROST, 0.8f * (1 - f));
                    pose.popPose();
                }
            }

            // Os presos: bloco de gelo em volta, e o chifre que rompe debaixo deles.
            Vec3 origin = e.getPosition(partial);
            float coffin = HrimvaldAntlersEntity.coffin(age), antler = HrimvaldAntlersEntity.antler(age);
            var iceSprite = BoxDrawer.sprite("block/ice");
            VertexConsumer glass = buffers.getBuffer(RenderType.entityTranslucent(net.minecraft.world.inventory.InventoryMenu.BLOCK_ATLAS));
            for (int i = 0; i < HrimvaldAntlersEntity.MAX; i++)
            {
                LivingEntity target = e.target(i);
                if (target != null && coffin > 0)
                {
                    Vec3 at = target.getPosition(partial).subtract(origin);
                    e.antlerAt[i] = new Vec3(at.x, 0, at.z);
                    float w = target.getBbWidth() * 0.5f + 0.3f, h = (target.getBbHeight() + 0.4f) * coffin;
                    pose.pushPose();
                    pose.translate(at.x, at.y - 0.1, at.z);
                    pose.mulPose(Axis.YP.rotationDegrees(i * 23f));
                    BoxDrawer.box(pose, glass, -w, 0, -w, w, h, w, iceSprite, 0.8f, 0.95f, 1f, lit);
                    pose.popPose();
                }
                Vec3 at = e.antlerAt[i];
                if (antler > 0 && at != null)
                    drawAntler(pose, buffers.getBuffer(SolidShapes.solid(PACKED)), at, i, antler, lit);
            }
            super.render(e, yaw, partial, pose, buffers, light);
        }

        /** Um feixe de estacas de gelo saindo do chão, inclinadas para fora em volta do ponto. */
        private static void drawAntler(PoseStack pose, VertexConsumer vc, Vec3 at, int i, float grow, int light)
        {
            for (int k = 0; k < 5; k++)
            {
                float a = i * 1.7f + k * Mth.TWO_PI / 5;
                float lean = k == 0 ? 0f : 0.45f + (k % 2) * 0.2f;
                Vec3 dir = new Vec3(Mth.cos(a) * Mth.sin(lean), Mth.cos(lean), Mth.sin(a) * Mth.sin(lean));
                Vec3 base = at.add(Mth.cos(a) * (k == 0 ? 0 : 0.35f), -0.6, Mth.sin(a) * (k == 0 ? 0 : 0.35f));
                float h = (k == 0 ? 3.6f : 2.2f + (k % 3) * 0.5f) * grow;
                SolidShapes.cone(vc, pose.last(), base, dir, k == 0 ? 0.55f : 0.35f, h, light, ICE_TINT);
            }
        }
    }

    /** Olho de Oubliath: o olho desce do céu, os anéis giram, o raio do olhar ergue tudo embaixo. */
    public static class VoidEye extends Base<OubliathEyeEntity>
    {
        private static final float[] ARC = EnergyShapes.rgb(0xB070FF), HOT = EnergyShapes.rgb(0xEAD0FF);
        private final ModelPart eye, lid;
        private final ModelPart[] rings = new ModelPart[3];

        public VoidEye(EntityRendererProvider.Context context)
        {
            super(context, VOID_EYE, "oubliath_eye", 2.6f);
            eye = com.yanonami.magick.client.mesh.OubliathEyeMesh.get(model.root, "eye");
            lid = com.yanonami.magick.client.mesh.OubliathEyeMesh.get(model.root, "lid");
            for (int i = 0; i < 3; i++)
                rings[i] = com.yanonami.magick.client.mesh.OubliathEyeMesh.get(model.root, "ring" + i);
        }

        @Override
        public void render(OubliathEyeEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float open = OubliathEyeEntity.open(age), h = OubliathEyeEntity.height(age);
            float appear = Mth.clamp(age / 10f, 0f, 1f) * (1f - Mth.clamp((age - OubliathEyeEntity.CRUSH) / 10f, 0f, 1f));
            mark(pose, buffers, OubliathEyeEntity.RADIUS, age, appear, open, 0x2A1040, 0x8040D0, 0xEAD0FF);
            model.root.getAllParts().forEach(ModelPart::resetPose);
            lid.xScale = lid.zScale = 1f - open * 0.95f;
            float spin = 1f + open * 2f + (age > OubliathEyeEntity.CRUSH ? 4f : 0f);
            rings[0].yRot += age * 0.05f * spin;
            rings[1].zRot += age * 0.04f * spin;
            rings[2].xRot += age * 0.045f * spin;
            eye.yRot += Mth.sin(age * 0.07f) * 0.2f * open;
            float crushT = age - OubliathEyeEntity.CRUSH;
            eye.x += crushT >= 0 && crushT < 6 ? Mth.sin(age * 3f) * 0.3f : 0;
            drawModel(e, partial, pose, buffers, h, 1f);

            if (open > 0)
            {
                // O olhar: um cone de luz violeta do olho até o chão.
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                Matrix4f m = pose.last().pose();
                float top = h + 0.6f, rTop = 0.6f, rBot = OubliathEyeEntity.RADIUS;
                int seg = 24;
                for (int k = 0; k < seg; k++)
                {
                    float a0 = k * Mth.TWO_PI / seg + age * 0.05f, a1 = (k + 1) * Mth.TWO_PI / seg + age * 0.05f;
                    float al = 0.16f * open * (k % 2 == 0 ? 1f : 0.6f);
                    vc.vertex(m, Mth.cos(a0) * rTop, top, Mth.sin(a0) * rTop).color(HOT[0], HOT[1], HOT[2], al).endVertex();
                    vc.vertex(m, Mth.cos(a1) * rTop, top, Mth.sin(a1) * rTop).color(HOT[0], HOT[1], HOT[2], al).endVertex();
                    vc.vertex(m, Mth.cos(a1) * rBot, 0.05f, Mth.sin(a1) * rBot).color(ARC[0], ARC[1], ARC[2], al * 0.3f).endVertex();
                    vc.vertex(m, Mth.cos(a0) * rBot, 0.05f, Mth.sin(a0) * rBot).color(ARC[0], ARC[1], ARC[2], al * 0.3f).endVertex();
                }
                // Anéis de força subindo pelo cone.
                for (int k = 0; k < 4; k++)
                {
                    float f = ((age * 0.03f + k * 0.25f) % 1f);
                    pose.pushPose();
                    pose.translate(0, f * top, 0);
                    pose.mulPose(Axis.XP.rotationDegrees(90));
                    EnergyShapes.ring(vc, pose.last().pose(), Mth.lerp(f, rBot, rTop), 0.12f, ARC, 0.5f * open * (1 - f));
                    pose.popPose();
                }
            }
            if (crushT >= 0 && crushT < 12)
            {
                VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
                float f = crushT / 12f;
                pose.pushPose();
                pose.translate(0, 0.1f, 0);
                pose.mulPose(Axis.XP.rotationDegrees(90));
                EnergyShapes.ring(vc, pose.last().pose(), 1f + f * (OubliathEyeEntity.RADIUS + 4), 0.8f, HOT, 1 - f);
                EnergyShapes.disc(vc, pose.last().pose(), OubliathEyeEntity.RADIUS * (0.4f + f), ARC, 0.4f * (1 - f));
                pose.popPose();
            }
            super.render(e, yaw, partial, pose, buffers, light);
        }
    }

    /**
     * Cem Correntes de Morvessa: o poço de sangue, a própria Morvessa espectral subindo dele (o modelo
     * do demônio, vermelho e translúcido), as correntes saindo das seis mãos até os alvos, gotas de vida
     * correndo pelas correntes até o coração dela, e o aperto final que arrasta todos para o poço.
     */
    public static class Chains extends EntityRenderer<MorvessaChainsEntity>
    {
        private static final float LINK_L = 0.55f, STEP = 0.42f, LINK_W = 0.32f, BAR = 0.08f, SCALE = 1.5f;
        private static final float[] BLOOD = EnergyShapes.rgb(0xD01830), HOT = EnergyShapes.rgb(0xFF6070), DARK = EnergyShapes.rgb(0x1A0206);
        private static final ResourceLocation TEX = tex("death_demon"), GLOW = tex("death_demon_glow");
        private final Plain<MorvessaChainsEntity> model;
        private final ModelPart body, chest, heart, head, jaw, halo, collar;
        private final ModelPart[] arms = new ModelPart[6], fores = new ModelPart[6], hands = new ModelPart[6], tatters = new ModelPart[10];

        public Chains(EntityRendererProvider.Context context)
        {
            super(context);
            model = new Plain<>(context.bakeLayer(SPECTRE));
            ModelPart r = model.root;
            body = DeathDemonMesh.get(r, "body");
            chest = DeathDemonMesh.get(r, "chest");
            heart = DeathDemonMesh.get(r, "heart");
            head = DeathDemonMesh.get(r, "head");
            jaw = DeathDemonMesh.get(r, "jaw");
            halo = DeathDemonMesh.get(r, "halo");
            collar = DeathDemonMesh.get(r, "collar");
            for (int pair = 0; pair < 3; pair++)
                for (int side = 0; side < 2; side++)
                {
                    String n = (side == 0 ? "right_arm" : "left_arm") + pair;
                    int i = pair * 2 + side;
                    arms[i] = DeathDemonMesh.get(r, n);
                    fores[i] = DeathDemonMesh.get(r, n + "_fore");
                    hands[i] = DeathDemonMesh.get(r, n + "_hand");
                }
            for (int i = 0; i < 10; i++)
                tatters[i] = DeathDemonMesh.get(r, "tatter" + i);
        }

        @Override
        public boolean shouldRender(MorvessaChainsEntity e, Frustum frustum, double x, double y, double z)
        {
            return true;
        }

        @Override
        public ResourceLocation getTextureLocation(MorvessaChainsEntity e)
        {
            return TEX;
        }

        private void pose(MorvessaChainsEntity e, float age)
        {
            model.root.getAllParts().forEach(ModelPart::resetPose);
            float open = Mth.clamp((age - MorvessaChainsEntity.POOL) / (MorvessaChainsEntity.RISE - MorvessaChainsEntity.POOL), 0f, 1f);
            float reachOut = Mth.clamp((age - MorvessaChainsEntity.GRAB + 4) / 6f, 0f, 1f) * (1f - MorvessaChainsEntity.clench(age));
            float clench = MorvessaChainsEntity.clench(age);
            float scream = Math.max(Math.max(0, 1 - Math.abs(age - MorvessaChainsEntity.GRAB) / 8f), Math.max(0, 1 - Math.abs(age - MorvessaChainsEntity.CLENCH) / 8f));
            float beatT = (age % 16) / 16f;
            float beat = beatT < 0.12f ? Mth.sin(beatT / 0.12f * Mth.PI) : beatT > 0.24f && beatT < 0.36f ? Mth.sin((beatT - 0.24f) / 0.12f * Mth.PI) * 0.7f : 0;
            boolean drain = age > MorvessaChainsEntity.GRAB && age < MorvessaChainsEntity.CLENCH;
            heart.xScale = heart.yScale = heart.zScale = 1f + beat * (drain ? 0.9f : 0.3f);
            chest.xRot += -scream * 0.3f + clench * 0.25f;
            head.xRot += -scream * 0.5f + Mth.sin(age * 0.05f) * 0.05f;
            head.zRot += Mth.sin(age * 0.03f) * 0.1f;
            jaw.xRot += 0.08f + scream * 1.0f;
            halo.zRot += age * (0.02f + scream * 0.1f);
            collar.xRot -= scream * 0.4f;
            for (int i = 0; i < 6; i++)
            {
                int pair = i / 2;
                float s = i % 2 == 0 ? 1 : -1;
                float wave = Mth.sin(age * 0.09f - pair * 0.9f);
                arms[i].zRot += s * (open * (0.7f + pair * 0.15f) + wave * 0.08f) * (1 - clench * 0.6f);
                arms[i].xRot += -reachOut * (1.3f - pair * 0.25f) + clench * 0.7f + wave * 0.1f;
                fores[i].xRot += -reachOut * 0.3f - clench * 1.1f;
                hands[i].xRot += clench * 1.2f + (drain ? Mth.sin(age * 0.5f + i) * 0.15f : 0);
            }
            for (int i = 0; i < 10; i++)
                tatters[i].xRot += Mth.sin(age * 0.12f + i * 0.9f) * 0.3f;
        }

        /** Monta a transformação do modelo (sobe, vira, escala) sobre uma pilha. */
        private static void place(PoseStack pose, float rise, float bodyYaw)
        {
            pose.translate(0, rise, 0);
            pose.mulPose(Axis.YP.rotationDegrees(180f - bodyYaw));
            pose.scale(-SCALE, -SCALE, SCALE);
            pose.translate(0, -1.501f, 0);
        }

        /** Posição (relativa à entidade) da ponta de uma cadeia de partes do modelo. */
        private Vec3 at(float rise, float bodyYaw, float tipY, ModelPart... chain)
        {
            PoseStack ps = new PoseStack();
            place(ps, rise, bodyYaw);
            model.root.translateAndRotate(ps);
            for (ModelPart p : chain)
                p.translateAndRotate(ps);
            org.joml.Vector3f v = ps.last().pose().transformPosition(0, tipY / 16f, 0, new org.joml.Vector3f());
            return new Vec3(v.x(), v.y(), v.z());
        }

        @Override
        public void render(MorvessaChainsEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float pool = MorvessaChainsEntity.pool(age), rise = MorvessaChainsEntity.rise(age);
            float bodyYaw = Mth.rotLerp(partial, e.yRotO, e.getYRot());
            boolean drain = age > MorvessaChainsEntity.GRAB && age < MorvessaChainsEntity.CLENCH;
            // O poço: marca de runas, a boca escura e a borda de sangue.
            Base.mark(pose, buffers, MorvessaChainsEntity.RADIUS, age, pool, drain ? 1f : 0.3f, 0x300408, 0xA01020, 0xFF6070);
            pose.pushPose();
            pose.translate(0, 0.06, 0);
            pose.mulPose(Axis.XP.rotationDegrees(90));
            EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), MorvessaChainsEntity.PIT * pool, DARK, 0.95f * pool);
            EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), MorvessaChainsEntity.PIT * pool, 0.35f, BLOOD, 0.8f * pool);
            pose.mulPose(Axis.ZP.rotation(-age * 0.05f));
            EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), MorvessaChainsEntity.PIT * pool * 0.6f, 0.15f, HOT, 0.5f * pool);
            pose.popPose();

            // Morvessa espectral.
            pose(e, age);
            float alpha = Mth.clamp((rise + 9f) / 4f, 0f, 1f) * pool;
            if (alpha > 0)
            {
                pose.pushPose();
                place(pose, rise, bodyYaw);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucentEmissive(TEX)), LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1f, 0.55f, 0.6f, 0.8f * alpha);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, alpha);
                pose.popPose();
                // O coração brilhando no peito, mais forte enquanto bebe.
                Vec3 h = at(rise, bodyYaw, 0, body, chest, heart);
                pose.pushPose();
                pose.translate(h.x, h.y, h.z);
                pose.mulPose(entityRenderDispatcher.cameraOrientation());
                float glowR = (drain ? 1.4f : 0.8f) * heart.xScale;
                EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), glowR, BLOOD, 0.45f * alpha);
                EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), glowR * 0.4f, HOT, 0.8f * alpha);
                pose.popPose();
            }

            // As correntes, das mãos até os alvos.
            Vec3 origin = e.getPosition(partial);
            var metal = BoxDrawer.sprite("block/netherite_block");
            VertexConsumer solid = buffers.getBuffer(BoxDrawer.renderType());
            Vec3 heartPos = at(rise, bodyYaw, 0, body, chest, heart);
            for (int i = 0; i < MorvessaChainsEntity.MAX; i++)
            {
                LivingEntity target = e.target(i);
                float reach = MorvessaChainsEntity.reach(i, age);
                if (target == null || reach <= 0)
                    continue;
                Vec3 from = at(rise, bodyYaw, 6f, body, chest, arms[i], fores[i], hands[i]);
                Vec3 to = target.getPosition(partial).add(0, target.getBbHeight() * 0.55, 0).subtract(origin);
                Vec3 aim = to.subtract(from);
                float full = (float) aim.length(), length = full * reach;
                float yRot = (float) Mth.atan2(aim.x, aim.z), xRot = (float) -Math.asin(aim.y / Math.max(1e-4, full));
                pose.pushPose();
                pose.translate(from.x, from.y, from.z);
                pose.mulPose(Axis.YP.rotation(yRot));
                pose.mulPose(Axis.XP.rotation(xRot));
                int links = Math.max(1, (int) (length / STEP));
                for (int k = 0; k < links; k++)
                {
                    float off = drain ? 0.04f * Mth.sin(age * 4f + k * 1.1f + i) : 0;
                    pose.pushPose();
                    pose.translate(off, 0, k * STEP);
                    pose.mulPose(Axis.ZP.rotationDegrees((k % 2) * 90f + i * 17f));
                    link(pose, solid, metal);
                    pose.popPose();
                }
                Matrix4f m = pose.last().pose();
                for (int c = 0; c < 2; c++)
                {
                    float dx = c == 0 ? 0.22f : 0f, dy = c == 0 ? 0f : 0.22f;
                    buffers.getBuffer(MagickRenderTypes.ENERGY).vertex(m, -dx, -dy, 0).color(HOT[0], HOT[1], HOT[2], 0.3f).endVertex();
                    buffers.getBuffer(MagickRenderTypes.ENERGY).vertex(m, dx, dy, 0).color(HOT[0], HOT[1], HOT[2], 0.3f).endVertex();
                    buffers.getBuffer(MagickRenderTypes.ENERGY).vertex(m, dx, dy, length).color(BLOOD[0], BLOOD[1], BLOOD[2], 0.2f).endVertex();
                    buffers.getBuffer(MagickRenderTypes.ENERGY).vertex(m, -dx, -dy, length).color(BLOOD[0], BLOOD[1], BLOOD[2], 0.2f).endVertex();
                }
                pose.popPose();
                if (reach >= 1f)
                {
                    // Algema no alvo.
                    pose.pushPose();
                    pose.translate(to.x, to.y, to.z);
                    pose.mulPose(Axis.XP.rotationDegrees(90));
                    pose.mulPose(Axis.ZP.rotation(age * 0.12f + i));
                    float rr = target.getBbWidth() * 0.6f + 0.25f;
                    EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), rr, 0.12f, BLOOD, 0.85f);
                    EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), rr, 0.05f, HOT, 0.95f);
                    pose.popPose();
                }
                if (drain && reach >= 1f)
                {
                    // Gotas de vida correndo do alvo até a mão, e da mão até o coração.
                    for (int d = 0; d < 4; d++)
                    {
                        float f = ((age * 0.04f + d * 0.25f + i * 0.13f) % 1f);
                        Vec3 p = f < 0.7f ? to.lerp(from, f / 0.7f) : from.lerp(heartPos, (f - 0.7f) / 0.3f);
                        pose.pushPose();
                        pose.translate(p.x, p.y, p.z);
                        pose.mulPose(entityRenderDispatcher.cameraOrientation());
                        EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 0.28f, BLOOD, 0.85f);
                        EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 0.12f, HOT, 1f);
                        pose.popPose();
                    }
                }
            }

            // O aperto: onda vermelha saindo do poço.
            float t = age - MorvessaChainsEntity.CLENCH;
            if (t >= 0 && t < 14)
            {
                float f = t / 14f;
                pose.pushPose();
                pose.translate(0, 0.12, 0);
                pose.mulPose(Axis.XP.rotationDegrees(90));
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 1f + f * (MorvessaChainsEntity.RADIUS + 3), 0.9f, HOT, 1 - f);
                pose.popPose();
            }
            super.render(e, yaw, partial, pose, buffers, light);
        }

        private static void link(PoseStack pose, VertexConsumer vc, net.minecraft.client.renderer.texture.TextureAtlasSprite metal)
        {
            float w = LINK_W / 2, t = BAR / 2, r = 0.55f, g = 0.3f, b = 0.32f;
            int light = LightTexture.pack(10, 10);
            BoxDrawer.box(pose, vc, -w, -t, 0, -w + BAR, t, LINK_L, metal, r, g, b, light);
            BoxDrawer.box(pose, vc, w - BAR, -t, 0, w, t, LINK_L, metal, r, g, b, light);
            BoxDrawer.box(pose, vc, -w, -t, 0, w, t, BAR, metal, r, g, b, light);
            BoxDrawer.box(pose, vc, -w, -t, LINK_L - BAR, w, t, LINK_L, metal, r, g, b, light);
        }
    }

    /** Desenha um disco de energia virado para a câmera. */
    static void glowAt(EntityRenderer<?> self, PoseStack pose, MultiBufferSource buffers, Vec3 p, float r, float[] c, float alpha)
    {
        pose.pushPose();
        pose.translate(p.x, p.y, p.z);
        pose.mulPose(Minecraft.getInstance().getEntityRenderDispatcher().cameraOrientation());
        EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), r, c, alpha);
        pose.popPose();
    }

    /** Feixe de luz de a até b (duas faixas cruzadas). */
    public static void beam(PoseStack pose, MultiBufferSource buffers, Vec3 a, Vec3 b, float w, float[] c0, float[] c1, float alpha)
    {
        Vec3 d = b.subtract(a);
        float len = (float) d.length();
        if (len < 1e-3)
            return;
        float yRot = (float) Mth.atan2(d.x, d.z), xRot = (float) -Math.asin(d.y / len);
        pose.pushPose();
        pose.translate(a.x, a.y, a.z);
        pose.mulPose(Axis.YP.rotation(yRot));
        pose.mulPose(Axis.XP.rotation(xRot));
        Matrix4f m = pose.last().pose();
        VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
        for (int k = 0; k < 2; k++)
        {
            float dx = k == 0 ? w : 0, dy = k == 0 ? 0 : w;
            vc.vertex(m, -dx, -dy, 0).color(c0[0], c0[1], c0[2], alpha).endVertex();
            vc.vertex(m, dx, dy, 0).color(c0[0], c0[1], c0[2], alpha).endVertex();
            vc.vertex(m, dx, dy, len).color(c1[0], c1[1], c1[2], alpha).endVertex();
            vc.vertex(m, -dx, -dy, len).color(c1[0], c1[1], c1[2], alpha).endVertex();
        }
        pose.popPose();
    }

    /**
     * Dama de Sylmorrow: em cada alvo, a dama de madeira brota do chão envolta em raízes, abre as
     * portas de espinhos, bate fechando (tremendo), escorre seiva enquanto espreme e estoura no fim.
     */
    public static class Maiden extends Base<SylmorrowMaidenEntity>
    {
        private static final float[] SAP = EnergyShapes.rgb(0xB03A10), SPORE = EnergyShapes.rgb(0x9CFF6A), BARK_TINT = {0.75f, 0.62f, 0.5f};
        private final ModelPart back, head, rightDoor, leftDoor;

        public Maiden(EntityRendererProvider.Context context)
        {
            super(context, MAIDEN, "sylmorrow_maiden", 1f);
            back = com.yanonami.magick.client.mesh.SylmorrowMaidenMesh.get(model.root, "back");
            head = com.yanonami.magick.client.mesh.SylmorrowMaidenMesh.get(model.root, "head");
            rightDoor = com.yanonami.magick.client.mesh.SylmorrowMaidenMesh.get(model.root, "right_door");
            leftDoor = com.yanonami.magick.client.mesh.SylmorrowMaidenMesh.get(model.root, "left_door");
        }

        @Override
        public void render(SylmorrowMaidenEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float appear = Mth.clamp(age / 8f, 0f, 1f) * (1f - Mth.clamp((age - SylmorrowMaidenEntity.BURST) / 12f, 0f, 1f));
            mark(pose, buffers, SylmorrowMaidenEntity.RADIUS, age, appear, age > SylmorrowMaidenEntity.SLAM ? 1f : 0.3f, 0x2A2010, 0x5A7A2A, 0x9CFF6A);
            Vec3 origin = e.getPosition(partial);
            float bodyYaw = Mth.rotLerp(partial, e.yRotO, e.getYRot());
            float doors = SylmorrowMaidenEntity.doors(age);
            float slamT = age - SylmorrowMaidenEntity.SLAM;
            int lit = LightTexture.pack(11, 11);
            for (int i = 0; i < SylmorrowMaidenEntity.MAX; i++)
            {
                LivingEntity target = e.target(i);
                if (target != null && e.spot[i] == null)
                    e.spot[i] = target.getPosition(partial).subtract(origin);
                Vec3 at = e.spot[i];
                float grow = SylmorrowMaidenEntity.grow(i, age);
                if (at == null || grow <= 0)
                    continue;
                float s = target != null ? Math.max(1f, (target.getBbHeight() + 0.3f) / 1.9f) : 1f;
                float rise = -3.2f * s * (1 - grow);
                float shake = age < SylmorrowMaidenEntity.GROW ? Mth.sin(age * 3f + i) * 0.04f : 0;
                if (slamT >= 0 && slamT < 8)
                    shake += Mth.sin(age * 3.5f + i) * 0.08f * (1 - slamT / 8f);
                float squeeze = age > SylmorrowMaidenEntity.SLAM && age < SylmorrowMaidenEntity.BURST ? Math.max(0, Mth.sin(age * 0.6f + i)) * 0.03f : 0;

                model.root.getAllParts().forEach(ModelPart::resetPose);
                rightDoor.yRot += doors * 1.7f;
                leftDoor.yRot -= doors * 1.7f;
                back.zRot += shake;
                back.xScale = back.zScale = 1f - squeeze;
                head.xRot += age > SylmorrowMaidenEntity.SLAM && age < SylmorrowMaidenEntity.BURST ? Mth.sin(age * 0.1f + i) * 0.05f : 0;

                pose.pushPose();
                pose.translate(at.x, at.y + rise, at.z);
                pose.mulPose(Axis.YP.rotationDegrees(180f - bodyYaw));
                pose.scale(-s, -s, s);
                pose.translate(0, -1.501f, 0);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(texture)), lit, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(glow)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
                pose.popPose();

                // Raízes agarrando a base.
                for (int k = 0; k < 4; k++)
                {
                    float a = k * Mth.TWO_PI / 4 + i + 0.4f;
                    float r0 = 1.3f * s, r1 = 0.5f * s;
                    Vec3 p0 = at.add(Mth.cos(a) * r0, -0.6, Mth.sin(a) * r0);
                    Vec3 p1 = at.add(Mth.cos(a + 0.5f) * (r0 * 0.8f), 0.5 * grow, Mth.sin(a + 0.5f) * (r0 * 0.8f));
                    Vec3 p2 = at.add(Mth.cos(a + 1f) * r1 * 1.4f, (0.4 + 1.2 * s) * grow + rise, Mth.sin(a + 1f) * r1 * 1.4f);
                    SolidShapes.tube(buffers.getBuffer(SolidShapes.solid(SolidShapes.BARK)), pose.last(), List.of(p0, p1, p2),
                            new float[] {0.28f, 0.18f, 0.05f}, 5, lit, BARK_TINT, 0.6f);
                }
                // Seiva escorrendo pela fresta da frente enquanto espreme.
                if (age > SylmorrowMaidenEntity.SLAM && age < SylmorrowMaidenEntity.BURST)
                {
                    Vec3 front = Vec3.directionFromRotation(0, bodyYaw).scale(0.36 * s);
                    for (int d = 0; d < 3; d++)
                    {
                        float f = (age * 0.03f + d / 3f + i * 0.2f) % 1f;
                        Vec3 p = at.add(front).add(0, (1.9f * s) * (1 - f) + rise, 0);
                        glowAt(this, pose, buffers, p, 0.09f * s, SAP, 0.9f);
                    }
                    glowAt(this, pose, buffers, at.add(0, (2.4f * s) + rise, 0).add(front.scale(1.1)), 0.18f * s, SPORE, 0.35f);
                }
            }
            super.render(e, yaw, partial, pose, buffers, light);
        }
    }

    /** Lágrimas de Aurael: a máscara chorosa no céu, os raios de luz caindo e a auréola despencando. */
    public static class Tears extends Base<AuraelTearsEntity>
    {
        private static final float[] HOLY = EnergyShapes.rgb(0xFFF4C0), HOT = EnergyShapes.rgb(0xFFFFFF), GOLD = EnergyShapes.rgb(0xFFD060);
        private final ModelPart rightWing, leftWing;

        public Tears(EntityRendererProvider.Context context)
        {
            super(context, MASK, "aurael_mask", 3.2f);
            rightWing = com.yanonami.magick.client.mesh.AuraelMaskMesh.get(model.root, "right_wing");
            leftWing = com.yanonami.magick.client.mesh.AuraelMaskMesh.get(model.root, "left_wing");
        }

        @Override
        public void render(AuraelTearsEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float appear = AuraelTearsEntity.appear(age);
            float bodyYaw = Mth.rotLerp(partial, e.yRotO, e.getYRot());
            mark(pose, buffers, AuraelTearsEntity.RADIUS, age, appear, age > AuraelTearsEntity.WEEP ? 1f : 0.3f, 0x5A4010, 0xFFD060, 0xFFFFFF);
            float h = AuraelTearsEntity.HEIGHT + Mth.sin(age * 0.05f) * 0.4f;
            if (appear > 0)
            {
                model.root.getAllParts().forEach(ModelPart::resetPose);
                float flap = Mth.sin(age * 0.12f) * 0.25f;
                rightWing.zRot += flap;
                leftWing.zRot -= flap;
                pose.pushPose();
                pose.translate(0, h, 0);
                pose.mulPose(Axis.YP.rotationDegrees(180f - bodyYaw));
                pose.mulPose(Axis.XP.rotationDegrees(-35f));
                pose.scale(-scale, -scale, scale);
                pose.translate(0, -1.501f, 0);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucentEmissive(texture)), LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1f, 1f, 0.92f, 0.85f * appear);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(glow)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, appear);
                pose.popPose();
                glowAt(this, pose, buffers, new Vec3(0, h + 0.5, 0), 6f * appear, HOLY, 0.12f * appear);
            }
            // A lágrima mais recente caindo como raio.
            float since = e.tickCount + partial - e.tearTick();
            if (since >= 0 && since < 6)
            {
                float f = 1 - since / 6f;
                Vec3 side = Vec3.directionFromRotation(0, bodyYaw + 90).scale(e.tearEye() == 0 ? 0.9 : -0.9);
                Vec3 eye = new Vec3(side.x, h + 0.2, side.z), hit = e.tear();
                beam(pose, buffers, eye, hit, 0.45f * f, HOT, HOLY, 0.9f * f);
                beam(pose, buffers, eye, hit, 1.1f * f, GOLD, GOLD, 0.25f * f);
                glowAt(this, pose, buffers, hit.add(0, 0.3, 0), 1.6f * f, HOLY, 0.8f * f);
            }
            // A auréola rachada (arcos com falhas), girando e despencando.
            float hy = AuraelTearsEntity.halo(age);
            float crashT = age - AuraelTearsEntity.CRASH;
            if (crashT < 0 && appear > 0)
            {
                pose.pushPose();
                pose.translate(0, hy, 0);
                pose.mulPose(Axis.YP.rotation(age * 0.04f));
                crackedRing(pose, buffers, 4.5f, 0.35f, appear);
                pose.popPose();
            }
            if (crashT >= 0 && crashT < 16)
            {
                float f = crashT / 16f;
                pose.pushPose();
                pose.translate(0, 0.15, 0);
                pose.mulPose(Axis.XP.rotationDegrees(90));
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 4.5f + f * (AuraelTearsEntity.RADIUS + 5), 1f, HOT, 1 - f);
                EnergyShapes.disc(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 4.5f + f * 6, HOLY, 0.5f * (1 - f));
                pose.popPose();
                beam(pose, buffers, new Vec3(0, 0, 0), new Vec3(0, 30, 0), 3f * (1 - f), HOT, HOLY, 0.6f * (1 - f));
            }
            super.render(e, yaw, partial, pose, buffers, light);
        }

        private static void crackedRing(PoseStack pose, MultiBufferSource buffers, float r, float w, float alpha)
        {
            VertexConsumer vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            Matrix4f m = pose.last().pose();
            int seg = 48;
            for (int k = 0; k < seg; k++)
            {
                if (k % 16 == 5 || k % 16 == 6 || k == 30)
                    continue;
                float a0 = k * Mth.TWO_PI / seg, a1 = (k + 1) * Mth.TWO_PI / seg;
                for (int layer = 0; layer < 2; layer++)
                {
                    float ww = layer == 0 ? w * 2.2f : w;
                    float[] c = layer == 0 ? GOLD : HOT;
                    float al = (layer == 0 ? 0.35f : 0.95f) * alpha;
                    vc.vertex(m, Mth.cos(a0) * (r - ww), 0, Mth.sin(a0) * (r - ww)).color(c[0], c[1], c[2], al).endVertex();
                    vc.vertex(m, Mth.cos(a1) * (r - ww), 0, Mth.sin(a1) * (r - ww)).color(c[0], c[1], c[2], al).endVertex();
                    vc.vertex(m, Mth.cos(a1) * (r + ww), 0, Mth.sin(a1) * (r + ww)).color(c[0], c[1], c[2], al).endVertex();
                    vc.vertex(m, Mth.cos(a0) * (r + ww), 0, Mth.sin(a0) * (r + ww)).color(c[0], c[1], c[2], al).endVertex();
                }
            }
        }
    }

    /** Revoada de Kaw'thruun: os corvos espectrais girando, cercando cada alvo e mergulhando juntos. */
    public static class Flock extends Base<KawthruunFlockEntity>
    {
        private final ModelPart rightWing, leftWing;

        public Flock(EntityRendererProvider.Context context)
        {
            super(context, CROW, "kawthruun_crow", 1.8f);
            rightWing = com.yanonami.magick.client.mesh.KawthruunCrowMesh.get(model.root, "right_wing");
            leftWing = com.yanonami.magick.client.mesh.KawthruunCrowMesh.get(model.root, "left_wing");
        }

        /** Posição do corvo j (relativa à entidade) no instante age. */
        private static Vec3 crow(KawthruunFlockEntity e, int j, float age, Vec3[] targets, int count)
        {
            float golden = j * 2.39996f;
            float ring = 3f + (j % 5) * 1.2f;
            float swirlA = golden + age * (0.22f - (j % 5) * 0.02f);
            float drop = Math.max(0f, 1f - age / KawthruunFlockEntity.SWIRL) * 14f;
            Vec3 swirl = new Vec3(Mth.cos(swirlA) * ring, 1.5f + (j % 7) * 1.1f + Mth.sin(age * 0.2f + j) * 0.4f + drop, Mth.sin(swirlA) * ring);
            if (age < KawthruunFlockEntity.SPLIT || count == 0)
                return swirl;
            Vec3 t = targets[j % count];
            float orbitA = golden + age * 0.45f;
            float orbitR = 1.1f + (j % 3) * 0.45f;
            Vec3 orbit = t.add(Mth.cos(orbitA) * orbitR, 1f + (j % 4) * 0.45f + Mth.sin(age * 0.5f + j) * 0.3f, Mth.sin(orbitA) * orbitR);
            float into = Mth.clamp((age - KawthruunFlockEntity.SPLIT) / 8f, 0f, 1f);
            if (age < KawthruunFlockEntity.DIVE)
                return swirl.lerp(orbit, into);
            Vec3 high = t.add(Mth.cos(golden) * 2.5f, 9f + (j % 4), Mth.sin(golden) * 2.5f);
            if (age < KawthruunFlockEntity.DIVE + 5)
                return orbit.lerp(high, (age - KawthruunFlockEntity.DIVE) / 5f);
            if (age < KawthruunFlockEntity.IMPACT)
            {
                float f = (age - KawthruunFlockEntity.DIVE - 5) / (KawthruunFlockEntity.IMPACT - KawthruunFlockEntity.DIVE - 5);
                return high.lerp(t.add(0, 0.8, 0), f * f);
            }
            float f = age - KawthruunFlockEntity.IMPACT;
            return t.add(Mth.cos(golden) * f * 0.8f, 0.8f + f * 0.5f, Mth.sin(golden) * f * 0.8f);
        }

        @Override
        public void render(KawthruunFlockEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
        {
            float age = e.tickCount + partial;
            float appear = Mth.clamp(age / 6f, 0f, 1f) * (1f - Mth.clamp((age - KawthruunFlockEntity.IMPACT) / 14f, 0f, 1f));
            mark(pose, buffers, KawthruunFlockEntity.RADIUS, age, appear, age > KawthruunFlockEntity.SPLIT ? 1f : 0.4f, 0x101828, 0x5A7AB0, 0xB8E8FF);
            Vec3 origin = e.getPosition(partial);
            Vec3[] targets = new Vec3[KawthruunFlockEntity.MAX];
            int count = 0;
            for (int i = 0; i < KawthruunFlockEntity.MAX; i++)
            {
                LivingEntity t = e.target(i);
                if (t != null)
                    e.lastAt[i] = t.getPosition(partial).subtract(origin);
                if (e.lastAt[i] != null)
                    targets[count++] = e.lastAt[i];
            }
            if (appear <= 0)
                return;
            for (int j = 0; j < KawthruunFlockEntity.CROWS; j++)
            {
                Vec3 p = crow(e, j, age, targets, count), next = crow(e, j, age + 0.5f, targets, count);
                Vec3 d = next.subtract(p);
                float yRot = (float) Mth.atan2(d.x, d.z), pitch = (float) -Math.atan2(d.y, d.horizontalDistance());
                model.root.getAllParts().forEach(ModelPart::resetPose);
                float flap = Mth.sin(age * 1.3f + j) * 0.7f;
                rightWing.zRot += flap;
                leftWing.zRot -= flap;
                pose.pushPose();
                pose.translate(p.x, p.y, p.z);
                pose.mulPose(Axis.YP.rotation(yRot + Mth.PI));
                pose.mulPose(Axis.XP.rotation(-pitch));
                pose.scale(-scale, -scale, scale);
                pose.translate(0, -1.25f, 0);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucentEmissive(texture)), LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 0.55f, 0.65f, 0.9f, 0.85f * appear);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(glow)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, appear);
                pose.popPose();
            }
            super.render(e, yaw, partial, pose, buffers, light);
        }
    }
}

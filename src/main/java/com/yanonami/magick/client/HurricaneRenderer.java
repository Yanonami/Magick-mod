package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.HurricaneEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/**
 * Furacão 3D quadrado, no jeito do Minecraft: camadas de caixas de vento translúcidas empilhadas,
 * estreitas embaixo e largas em cima. Cada camada gira no seu ritmo (as de baixo mais rápido), com
 * uma caixa menor por dentro girando ao contrário, e o eixo balança. Em volta, cubinhos do bloco do
 * chão giram subindo, arrancados pelo vento.
 */
public class HurricaneRenderer extends EntityRenderer<HurricaneEntity>
{
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/hurricane.png");
    private static final int LAYERS = 10;
    private static final int DEBRIS = 7;
    private static final float[] DUST = {0.8f, 0.75f, 0.66f}, SKY = {0.93f, 0.97f, 0.98f};

    public HurricaneRenderer(EntityRendererProvider.Context context)
    {
        super(context);
    }

    @Override
    public void render(HurricaneEntity hurricane, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float size = hurricane.size();
        float time = hurricane.tickCount + partialTick;
        float height = HurricaneEntity.height(size);
        pose.pushPose();
        Player owner = hurricane.owner();
        if (!hurricane.isLaunched() && owner != null)
        {
            // Segurado: posição calculada a partir do dono, para acompanhar o jogador sem tremer.
            Vec3 at = HurricaneEntity.heldPosition(owner, size, partialTick, time);
            Vec3 offset = at.subtract(hurricane.getPosition(partialTick));
            pose.translate(offset.x, offset.y, offset.z);
        }
        // Nasce crescendo de baixo para cima.
        float appear = Mth.clamp(time / 8f, 0.05f, 1f);
        int lit = LightTexture.pack(Math.max(LightTexture.block(light), 9), LightTexture.sky(light));

        VertexConsumer wind = buffers.getBuffer(RenderType.entityTranslucent(TEXTURE));
        float layerH = height / LAYERS;
        for (int i = 0; i < LAYERS; i++)
        {
            float t = (i + 0.5f) / LAYERS;
            float half = HurricaneEntity.radius(size, t);
            // Fade nas pontas: rente ao chão e na boca do funil.
            float fade = Math.min(1f, (i + 1f) / 2f) * Math.min(1f, (LAYERS - i) / 2.5f);
            float[] c = lerp(DUST, SKY, t);
            pose.pushPose();
            pose.translate(axisX(size, t, time), i * layerH * appear, axisZ(size, t, time));
            pose.scale(1f, appear, 1f);
            pose.pushPose();
            pose.mulPose(Axis.YP.rotation(time * (0.32f - t * 0.17f) + i * 0.45f));
            box(wind, pose, half, layerH * 1.02f, time, c, 0.6f * fade, lit);
            pose.popPose();
            pose.pushPose();
            pose.mulPose(Axis.YP.rotation(-time * 0.25f + i * 0.8f));
            box(wind, pose, half * 0.62f, layerH * 1.02f, time * 1.4f, c, 0.45f * fade, lit);
            pose.popPose();
            pose.popPose();
        }
        drawDebris(hurricane, pose, buffers, size, height * appear, time, light);
        pose.popPose();
        super.render(hurricane, yaw, partialTick, pose, buffers, light);
    }

    private static float axisX(float size, float t, float time)
    {
        return Mth.sin(time * 0.11f + t * 2.4f) * 0.25f * size * t;
    }

    private static float axisZ(float size, float t, float time)
    {
        return Mth.cos(time * 0.09f + t * 2.0f) * 0.25f * size * t;
    }

    private static float[] lerp(float[] a, float[] b, float t)
    {
        return new float[]{Mth.lerp(t, a[0], b[0]), Mth.lerp(t, a[1], b[1]), Mth.lerp(t, a[2], b[2])};
    }

    /** Caixa de vento: quatro paredes e a moldura de cima, com a textura correndo em volta. */
    private static void box(VertexConsumer vc, PoseStack pose, float half, float h, float time, float[] c, float alpha, int light)
    {
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        float[][] corners = {{half, half}, {-half, half}, {-half, -half}, {half, -half}};
        float scroll = time * 0.04f;
        for (int k = 0; k < 4; k++)
        {
            float[] a = corners[k], b = corners[(k + 1) % 4];
            float u0 = k * 0.5f + scroll, u1 = u0 + 0.5f;
            vertex(vc, m, n, a[0], 0, a[1], u0, 0.25f, c, alpha, light);
            vertex(vc, m, n, b[0], 0, b[1], u1, 0.25f, c, alpha, light);
            vertex(vc, m, n, b[0], h, b[1], u1, 0f, c, alpha, light);
            vertex(vc, m, n, a[0], h, a[1], u0, 0f, c, alpha, light);
        }
        // Moldura de cima (de fora até 70% para dentro), para a camada parecer um bloco vazado.
        for (int k = 0; k < 4; k++)
        {
            float[] a = corners[k], b = corners[(k + 1) % 4];
            vertex(vc, m, n, a[0], h, a[1], 0f, 0.5f, c, alpha * 0.6f, light);
            vertex(vc, m, n, b[0], h, b[1], 0.5f, 0.5f, c, alpha * 0.6f, light);
            vertex(vc, m, n, b[0] * 0.7f, h, b[1] * 0.7f, 0.5f, 0.6f, c, alpha * 0.6f, light);
            vertex(vc, m, n, a[0] * 0.7f, h, a[1] * 0.7f, 0f, 0.6f, c, alpha * 0.6f, light);
        }
    }

    private static void vertex(VertexConsumer vc, Matrix4f m, Matrix3f n, float x, float y, float z, float u, float v,
                               float[] c, float alpha, int light)
    {
        vc.vertex(m, x, y, z).color(c[0], c[1], c[2], alpha).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light).normal(n, 0, 1, 0).endVertex();
    }

    /** Cubinhos do bloco do chão girando em volta do funil, subindo e voltando a descer. */
    private static void drawDebris(HurricaneEntity hurricane, PoseStack pose, MultiBufferSource buffers, float size,
                                   float height, float time, int light)
    {
        BlockState ground = hurricane.level().getBlockState(BlockPos.containing(hurricane.getX(), hurricane.getY() - 0.5, hurricane.getZ()));
        if (ground.isAir() || ground.getRenderShape() != net.minecraft.world.level.block.RenderShape.MODEL)
            ground = Blocks.DIRT.defaultBlockState();
        TextureAtlasSprite sprite = Minecraft.getInstance().getBlockRenderer().getBlockModel(ground).getParticleIcon();
        VertexConsumer vc = buffers.getBuffer(BoxDrawer.renderType());
        float cube = 0.12f + size * 0.05f;
        for (int i = 0; i < DEBRIS; i++)
        {
            float t = (i * 0.37f + time * 0.012f) % 1f;            // sobe devagar e recomeça embaixo
            float a = time * 0.35f + i * 2.4f;
            float r = HurricaneEntity.radius(size, t) * 1.15f;
            pose.pushPose();
            pose.translate(axisX(size, t, time) + Mth.cos(a) * r, t * height, axisZ(size, t, time) + Mth.sin(a) * r);
            pose.mulPose(Axis.YP.rotation(time * 0.3f + i));
            pose.mulPose(Axis.XP.rotation(time * 0.25f + i * 1.7f));
            BoxDrawer.cube(pose, vc, cube * (0.7f + (i % 3) * 0.25f), sprite, 1f, 1f, 1f, light);
            pose.popPose();
        }
    }

    @Override
    public ResourceLocation getTextureLocation(HurricaneEntity entity)
    {
        return TEXTURE;
    }
}

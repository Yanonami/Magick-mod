package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.network.SpellVisualPacket;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Passos de Fogo no cliente: chamas animadas nos pés (camada do jogador), faíscas e fumaça, e
 * marcas queimadas no chão a cada passo, que começam em brasa e vão sumindo.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class FlameStepsClient
{
    private static final ResourceLocation SCORCH = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/misc/scorch.png");
    /** Quanto tempo cada marca fica no chão, em ticks; as primeiras ficam em brasa. */
    private static final int MARK_LIFE = 160, EMBER_TICKS = 40;
    private static final int MAX_MARKS = 400;
    private static final double STEP = 0.8;
    private static final float[] EMBER = EnergyShapes.rgb(0xFF6A1A);

    private record Mark(double x, double y, double z, float yaw, long born, float size) {}

    private static final ArrayDeque<Mark> MARKS = new ArrayDeque<>();
    /** Onde cada jogador deixou a última marca, e de que lado (pé esquerdo/direito). */
    private static final Map<Integer, Vec3> LAST = new HashMap<>();
    private static final Map<Integer, Boolean> LEFT_FOOT = new HashMap<>();

    private FlameStepsClient() {}

    public static boolean has(Player player)
    {
        return SpellVisuals.has(player, SpellVisualPacket.FLAME_STEPS, ModEffects.FLAME_STEPS.get());
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        Minecraft mc = Minecraft.getInstance();
        if (event.phase != TickEvent.Phase.END || mc.level == null || mc.isPaused())
            return;
        long now = mc.level.getGameTime();
        while (!MARKS.isEmpty() && now - MARKS.peekFirst().born() > MARK_LIFE)
            MARKS.pollFirst();
        RandomSource random = mc.level.random;
        for (Player player : mc.level.players())
        {
            if (!has(player))
            {
                LAST.remove(player.getId());
                continue;
            }
            Vec3 feet = player.position();
            Vec3 motion = player.position().subtract(player.xo, player.yo, player.zo);
            double speed = motion.horizontalDistance();
            // Chamas e brasas saindo dos pés; mais fumaça correndo.
            for (int i = 0; i < 2; i++)
                mc.level.addParticle(ParticleTypes.SMALL_FLAME, feet.x + (random.nextDouble() - 0.5) * 0.4, feet.y + 0.05,
                        feet.z + (random.nextDouble() - 0.5) * 0.4, -motion.x * 0.2, 0.02, -motion.z * 0.2);
            if (random.nextInt(3) == 0)
                mc.level.addParticle(SpellFx.mote(SpellElement.FIRE, 0.8f), feet.x, feet.y + 0.1, feet.z, -motion.x * 0.3, 0.04, -motion.z * 0.3);
            if (speed > 0.15 && random.nextInt(2) == 0)
                mc.level.addParticle(ParticleTypes.SMOKE, feet.x, feet.y + 0.1, feet.z, -motion.x * 0.2, 0.02, -motion.z * 0.2);

            // Marca queimada a cada passo, alternando os pés.
            Vec3 last = LAST.get(player.getId());
            if (!player.onGround() || player.isInWater())
                continue;
            if (last == null || last.distanceToSqr(feet) >= STEP * STEP)
            {
                boolean left = LEFT_FOOT.merge(player.getId(), true, (a, b) -> !a);
                Vec3 dir = speed > 1e-3 ? new Vec3(motion.x, 0, motion.z).normalize() : Vec3.directionFromRotation(0, player.getYRot());
                Vec3 side = new Vec3(-dir.z, 0, dir.x).scale(left ? 0.18 : -0.18);
                float yaw = (float) Math.atan2(dir.x, dir.z);
                MARKS.addLast(new Mark(feet.x + side.x, feet.y + 0.012, feet.z + side.z, yaw, now, 0.4f + random.nextFloat() * 0.12f));
                if (MARKS.size() > MAX_MARKS)
                    MARKS.pollFirst();
                LAST.put(player.getId(), feet);
                mc.level.addParticle(ParticleTypes.FLAME, feet.x + side.x, feet.y + 0.05, feet.z + side.z, 0, 0.03, 0);
            }
        }
    }

    /** Desenha as marcas: queimado escuro (some aos poucos) e, nas recentes, brasa brilhando por cima. */
    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event)
    {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS || MARKS.isEmpty())
            return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null)
            return;
        float time = mc.level.getGameTime() + event.getPartialTick();
        Vec3 cam = event.getCamera().getPosition();
        PoseStack pose = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();

        VertexConsumer scorch = buffers.getBuffer(RenderType.entityTranslucent(SCORCH));
        for (Mark mark : MARKS)
        {
            float age = time - mark.born();
            float alpha = age > MARK_LIFE - 50 ? Math.max(0f, (MARK_LIFE - age) / 50f) : 1f;
            int light = LevelRenderer.getLightColor(mc.level, BlockPos.containing(mark.x(), mark.y() + 0.2, mark.z()));
            pose.pushPose();
            pose.translate(mark.x() - cam.x, mark.y() - cam.y, mark.z() - cam.z);
            pose.mulPose(Axis.YP.rotation(mark.yaw()));
            groundQuad(scorch, pose, mark.size() * 0.6f, mark.size() * 0.6f, 0.85f * alpha, light);
            pose.popPose();
        }
        buffers.endBatch(RenderType.entityTranslucent(SCORCH));

        VertexConsumer glow = buffers.getBuffer(MagickRenderTypes.ENERGY);
        boolean any = false;
        for (Mark mark : MARKS)
        {
            float age = time - mark.born();
            if (age > EMBER_TICKS)
                continue;
            any = true;
            float heat = 1f - age / EMBER_TICKS;
            pose.pushPose();
            pose.translate(mark.x() - cam.x, mark.y() + 0.004 - cam.y, mark.z() - cam.z);
            pose.mulPose(Axis.YP.rotation(mark.yaw()));
            pose.mulPose(Axis.XP.rotationDegrees(90));
            float flicker = 0.8f + 0.2f * Mth.sin(time * 1.3f + (float) mark.x() * 7f);
            square(glow, pose.last().pose(), mark.size() * 0.45f, 0.55f * heat * flicker);
            pose.popPose();
        }
        if (any)
            buffers.endBatch(MagickRenderTypes.ENERGY);
    }

    /** Quadrado de brasa (aditivo), no plano XY do PoseStack. */
    private static void square(VertexConsumer vc, Matrix4f m, float half, float alpha)
    {
        vc.vertex(m, -half, -half, 0).color(EMBER[0], EMBER[1], EMBER[2], alpha).endVertex();
        vc.vertex(m, half, -half, 0).color(EMBER[0], EMBER[1], EMBER[2], alpha).endVertex();
        vc.vertex(m, half, half, 0).color(EMBER[0], EMBER[1], EMBER[2], alpha).endVertex();
        vc.vertex(m, -half, half, 0).color(EMBER[0], EMBER[1], EMBER[2], alpha).endVertex();
    }

    /** Retângulo deitado no chão (XZ), centrado na origem. */
    private static void groundQuad(VertexConsumer vc, PoseStack pose, float halfW, float halfL, float alpha, int light)
    {
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        vertex(vc, m, n, -halfW, -halfL, 0f, 1f, alpha, light);
        vertex(vc, m, n, -halfW, halfL, 0f, 0f, alpha, light);
        vertex(vc, m, n, halfW, halfL, 1f, 0f, alpha, light);
        vertex(vc, m, n, halfW, -halfL, 1f, 1f, alpha, light);
    }

    private static void vertex(VertexConsumer vc, Matrix4f m, Matrix3f n, float x, float z, float u, float v, float alpha, int light)
    {
        vc.vertex(m, x, 0, z).color(1f, 1f, 1f, alpha).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light).normal(n, 0, 1, 0).endVertex();
    }

    /** Chamas animadas nos pés, em terceira pessoa. */
    public static class Layer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>
    {
        public Layer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent)
        {
            super(parent);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player, float limbSwing,
                           float limbSwingAmount, float partialTick, float age, float headYaw, float headPitch)
        {
            if (!has(player) || player.isInvisible())
                return;
            VertexConsumer buffer = buffers.getBuffer(BoxDrawer.renderType());
            TextureAtlasSprite fire0 = BoxDrawer.sprite("block/fire_0");
            TextureAtlasSprite fire1 = BoxDrawer.sprite("block/fire_1");
            ModelPart[] legs = {getParentModel().rightLeg, getParentModel().leftLeg};
            for (int i = 0; i < 2; i++)
            {
                pose.pushPose();
                legs[i].translateAndRotate(pose);
                // Pé do modelo: y = 12 px (para baixo). Viro o eixo para as chamas subirem.
                pose.translate(0, 12.6f / 16f, 0);
                pose.scale(1f, -1f, 1f);
                float flicker = 1f + 0.18f * Mth.sin(age * 1.9f + i * 2f) + 0.1f * Mth.sin(age * 3.7f + i);
                float h = 0.42f * flicker;
                float w = 0.19f;
                for (int k = 0; k < 3; k++)
                {
                    BoxDrawer.box(pose, buffer, -w, 0, -0.002f, w, h, 0.002f, k % 2 == 0 ? fire0 : fire1, 1f, 1f, 1f, LightTexture.FULL_BRIGHT);
                    pose.mulPose(Axis.YP.rotationDegrees(60f));
                }
                pose.popPose();
            }
        }
    }
}

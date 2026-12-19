package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.Magick;
import com.yanonami.magick.network.GravityControlPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.spell.GravitySpell;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;

import java.util.HashMap;
import java.util.Map;

/**
 * Lado do cliente da Gravidade: desenha o raio 3D de todo jogador que estiver canalizando
 * (núcleo claro, brilho roxo, raios em zigue-zague, espiral e anéis correndo até o alvo),
 * os anéis girando em volta do alvo preso, e lê os controles (roda do mouse e botão esquerdo).
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class GravityBeamClient
{
    /** Jogador (id) -> alvo preso (id), como o servidor informou. */
    private static final Map<Integer, Integer> TARGETS = new HashMap<>();
    private static ClientLevel trackedLevel;

    private static final SpellElement EL = SpellElement.GRAVITY;
    private static final float[] GLOW = rgb(EL.glowColor());
    private static final float[] CORE = rgb(EL.coreColor());

    private GravityBeamClient() {}

    public static void setTarget(int casterId, int targetId)
    {
        if (targetId < 0)
            TARGETS.remove(casterId);
        else
            TARGETS.put(casterId, targetId);
    }

    private static boolean holdingSomething(Player player)
    {
        return TARGETS.containsKey(player.getId());
    }

    // ---------- controles ----------

    /** Roda do mouse (sem Shift) enquanto segura alguém: aproxima ou afasta, em vez de trocar de slot. */
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onScroll(InputEvent.MouseScrollingEvent event)
    {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.screen != null || player.isShiftKeyDown() || event.getScrollDelta() == 0)
            return;
        if (!GravitySpell.isChanneling(player) || !holdingSomething(player))
            return;
        event.setCanceled(true);
        ModNetwork.CHANNEL.sendToServer(new GravityControlPacket(GravitySpell.ACTION_SCROLL, event.getScrollDelta() > 0 ? 1 : -1));
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        Minecraft mc = Minecraft.getInstance();
        if (event.phase == TickEvent.Phase.START)
        {
            // Botão esquerdo com alguém preso: arremessa. Lido antes do Minecraft, que ignora o
            // ataque enquanto o jogador usa um item.
            Player player = mc.player;
            if (player != null && mc.screen == null && GravitySpell.isChanneling(player) && holdingSomething(player))
            {
                boolean clicked = false;
                while (mc.options.keyAttack.consumeClick())
                    clicked = true;
                if (clicked)
                {
                    ModNetwork.CHANNEL.sendToServer(new GravityControlPacket(GravitySpell.ACTION_THROW, 0));
                    player.swing(InteractionHand.MAIN_HAND);
                }
            }
            return;
        }

        ClientLevel level = mc.level;
        if (level != trackedLevel)
        {
            TARGETS.clear();
            trackedLevel = level;
        }
        if (level == null || mc.isPaused())
            return;
        RandomSource random = level.random;
        for (Player player : level.players())
        {
            if (!GravitySpell.isChanneling(player))
                continue;
            Vec3 start = beamStart(mc, player, 1f);
            Vec3 end = beamEnd(player, 1f);
            Vec3 diff = end.subtract(start);
            // Faíscas e lascas de pedra soltas ao longo do raio.
            for (int i = 0; i < 3; i++)
            {
                Vec3 p = start.add(diff.scale(random.nextDouble()));
                level.addParticle(SpellFx.spark(EL, random.nextInt(3) == 0, 0.9f), p.x, p.y, p.z,
                        (random.nextDouble() - 0.5) * 0.04, (random.nextDouble() - 0.5) * 0.04, (random.nextDouble() - 0.5) * 0.04);
            }
            if (random.nextInt(3) == 0)
            {
                Vec3 p = start.add(diff.scale(random.nextDouble()));
                level.addParticle(SpellFx.mote(EL, 0.9f), p.x, p.y, p.z, 0, 0.01, 0);
            }
            // Na ponta: faíscas e portal sendo sugados.
            level.addParticle(ParticleTypes.REVERSE_PORTAL, end.x, end.y, end.z,
                    (random.nextDouble() - 0.5) * 0.1, (random.nextDouble() - 0.5) * 0.1, (random.nextDouble() - 0.5) * 0.1);
            if (!holdingSomething(player) && random.nextInt(2) == 0)
                level.addParticle(SpellFx.spark(EL, false, 1.3f), end.x, end.y, end.z,
                        (random.nextDouble() - 0.5) * 0.15, (random.nextDouble() - 0.5) * 0.15, (random.nextDouble() - 0.5) * 0.15);
        }
    }

    // ---------- pontas do raio ----------

    /** De onde sai o raio: perto da mão que segura o livro. */
    private static Vec3 beamStart(Minecraft mc, Player player, float partialTick)
    {
        InteractionHand hand = player.isUsingItem() ? player.getUsedItemHand() : InteractionHand.MAIN_HAND;
        boolean rightSide = (hand == InteractionHand.MAIN_HAND) == (player.getMainArm() == HumanoidArm.RIGHT);
        float side = rightSide ? 1f : -1f;

        if (player == mc.getCameraEntity() && mc.options.getCameraType().isFirstPerson())
        {
            Camera camera = mc.gameRenderer.getMainCamera();
            Vec3 look = new Vec3(camera.getLookVector());
            Vec3 up = new Vec3(camera.getUpVector());
            Vec3 left = new Vec3(camera.getLeftVector());
            return camera.getPosition().add(look.scale(0.75)).subtract(left.scale(side * 0.32)).subtract(up.scale(0.22));
        }
        float yaw = Mth.lerp(partialTick, player.yBodyRotO, player.yBodyRot) * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        Vec3 right = new Vec3(-Mth.cos(yaw), 0, -Mth.sin(yaw));
        double height = player.isCrouching() ? 1.0 : 1.25;
        return player.getPosition(partialTick).add(0, height, 0).add(forward.scale(0.55)).add(right.scale(side * 0.38));
    }

    private static Vec3 beamEnd(Player player, float partialTick)
    {
        Entity target = target(player);
        if (target != null)
            return target.getPosition(partialTick).add(0, target.getBbHeight() / 2, 0);
        Vec3 eye = player.getEyePosition(partialTick);
        Vec3 end = eye.add(player.getViewVector(partialTick).scale(GravitySpell.RANGE));
        HitResult hit = player.level().clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        return hit.getType() == HitResult.Type.MISS ? end : hit.getLocation();
    }

    /** O que o raio do jogador está segurando (criatura ou bloco), se houver. */
    private static Entity target(Player player)
    {
        Integer id = TARGETS.get(player.getId());
        if (id == null)
            return null;
        Entity entity = player.level().getEntity(id);
        return entity != null && entity.isAlive() ? entity : null;
    }

    // ---------- desenho ----------

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event)
    {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES)
            return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null)
            return;
        float pt = event.getPartialTick();
        Vec3 cam = event.getCamera().getPosition();
        float time = (mc.level.getGameTime() % 100000) + pt;
        MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
        VertexConsumer vc = null;
        PoseStack pose = event.getPoseStack();

        for (Player player : mc.level.players())
        {
            if (!GravitySpell.isChanneling(player))
                continue;
            if (vc == null)
                vc = buffers.getBuffer(MagickRenderTypes.ENERGY);
            Matrix4f m = pose.last().pose();
            Vec3 start = beamStart(mc, player, pt).subtract(cam);
            Vec3 end = beamEnd(player, pt).subtract(cam);
            Vec3 look = player.getViewVector(pt);
            Entity target = target(player);
            drawBeam(vc, m, start, end, look, time, player.getId(), target != null);
            if (target != null)
                drawTargetRings(vc, m, end, Math.max(target.getBbWidth(), target.getBbHeight()) * 0.6f + 0.3f, time);
            else
                drawFlare(vc, m, end, time);
        }
        if (vc != null)
            buffers.endBatch(MagickRenderTypes.ENERGY);
    }

    /** Ponto da curva do raio: uma Bézier que sai na direção da mira e chega no alvo (entorta quando o alvo atrasa). */
    private static Vec3 curve(Vec3 a, Vec3 control, Vec3 b, double t)
    {
        double u = 1 - t;
        return a.scale(u * u).add(control.scale(2 * u * t)).add(b.scale(t * t));
    }

    private static void drawBeam(VertexConsumer vc, Matrix4f m, Vec3 start, Vec3 end, Vec3 look, float time,
                                 int seed, boolean holding)
    {
        double length = start.distanceTo(end);
        if (length < 0.1)
            return;
        Vec3 control = start.add(look.scale(length * 0.5));
        int n = Mth.clamp((int) (length * 3), 8, 80);
        Vec3[] pts = new Vec3[n + 1];
        Vec3[] tan = new Vec3[n + 1];
        for (int i = 0; i <= n; i++)
            pts[i] = curve(start, control, end, i / (double) n);
        for (int i = 0; i <= n; i++)
            tan[i] = pts[Math.min(n, i + 1)].subtract(pts[Math.max(0, i - 1)]).normalize();

        float pulse = 0.85f + 0.15f * Mth.sin(time * 0.6f);
        float power = holding ? 1.25f : 1f;
        // Tubos de dentro para fora: miolo quase branco e duas camadas de brilho roxo.
        tube(vc, m, pts, tan, 0.035f * power, CORE, 0.9f);
        tube(vc, m, pts, tan, 0.09f * power * pulse, GLOW, 0.4f);
        tube(vc, m, pts, tan, 0.2f * power * pulse, GLOW, 0.12f);

        // Raios em zigue-zague, sorteados de novo a cada 2 ticks.
        RandomSource random = RandomSource.create(((long) (time / 2) * 341873128712L) ^ (seed * 132897987541L));
        for (int s = 0; s < 3; s++)
        {
            Vec3[] bolt = new Vec3[n + 1];
            for (int i = 0; i <= n; i++)
            {
                double t = i / (double) n;
                double amp = 0.22 * Math.sin(Math.PI * t) * power;
                Vec3 side = perpendicular(tan[i]);
                Vec3 up = tan[i].cross(side);
                bolt[i] = pts[i].add(side.scale((random.nextDouble() - 0.5) * 2 * amp)).add(up.scale((random.nextDouble() - 0.5) * 2 * amp));
            }
            ribbon(vc, m, bolt, 0.07f, GLOW, 0.35f);
            ribbon(vc, m, bolt, 0.022f, CORE, 0.95f);
        }

        // Espiral dupla girando em volta do raio.
        for (int s = 0; s < 2; s++)
        {
            Vec3[] helix = new Vec3[n + 1];
            for (int i = 0; i <= n; i++)
            {
                double t = i / (double) n;
                double angle = t * length * 2.2 - time * 0.45 + s * Math.PI;
                Vec3 side = perpendicular(tan[i]);
                Vec3 up = tan[i].cross(side);
                double r = 0.17 * power * Math.min(1, t * 6);
                helix[i] = pts[i].add(side.scale(Math.cos(angle) * r)).add(up.scale(Math.sin(angle) * r));
            }
            ribbon(vc, m, helix, 0.03f, GLOW, 0.8f);
        }

        // Anéis de energia correndo da mão até a ponta.
        int rings = Math.max(2, (int) (length / 1.6));
        for (int k = 0; k < rings; k++)
        {
            double t = ((k + time * 0.07) % rings) / rings;
            int i = (int) Math.round(t * n);
            float fade = (float) Math.sin(Math.PI * t);
            float radius = (0.16f + 0.05f * Mth.sin(time * 0.5f + k)) * power;
            ring(vc, m, pts[i], tan[i], radius, 0.035f, GLOW, 0.7f * fade);
            ring(vc, m, pts[i], tan[i], radius * 0.92f, 0.012f, CORE, 0.8f * fade);
        }
    }

    /** Três anéis inclinados girando em volta do alvo preso, como um giroscópio. */
    private static void drawTargetRings(VertexConsumer vc, Matrix4f m, Vec3 center, float radius, float time)
    {
        for (int k = 0; k < 3; k++)
        {
            float a = time * (0.05f + k * 0.02f) + k * 2.1f;
            float b = k * 1.05f + 0.4f;
            Vec3 normal = new Vec3(Mth.cos(a) * Mth.sin(b), Mth.cos(b), Mth.sin(a) * Mth.sin(b)).normalize();
            float r = radius * (1f + 0.05f * Mth.sin(time * 0.3f + k));
            ring(vc, m, center, normal, r, 0.06f, GLOW, 0.55f);
            ring(vc, m, center, normal, r, 0.018f, CORE, 0.9f);
        }
    }

    /** Clarão na ponta do raio quando ele não segura ninguém. */
    private static void drawFlare(VertexConsumer vc, Matrix4f m, Vec3 at, float time)
    {
        Vec3 toCam = at.scale(-1).normalize();
        float r = 0.18f + 0.04f * Mth.sin(time * 0.8f);
        ring(vc, m, at, toCam, r, 0.05f, GLOW, 0.7f);
        ring(vc, m, at, toCam, r * 0.45f, r * 0.45f, CORE, 0.5f);
    }

    // ---------- primitivas ----------

    private static Vec3 perpendicular(Vec3 dir)
    {
        Vec3 ref = Math.abs(dir.y) > 0.9 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);
        return dir.cross(ref).normalize();
    }

    /** Tubo de 6 lados seguindo os pontos. */
    private static void tube(VertexConsumer vc, Matrix4f m, Vec3[] pts, Vec3[] tan, float radius, float[] c, float alpha)
    {
        int sides = 6;
        Vec3[] prev = null;
        for (int i = 0; i < pts.length; i++)
        {
            Vec3 side = perpendicular(tan[i]);
            Vec3 up = tan[i].cross(side);
            // Afina nas pontas.
            double t = i / (double) (pts.length - 1);
            double r = radius * Math.min(1, Math.min(t * 10, (1 - t) * 10 + 0.4));
            Vec3[] ringPts = new Vec3[sides];
            for (int k = 0; k < sides; k++)
            {
                double a = k * Math.PI * 2 / sides;
                ringPts[k] = pts[i].add(side.scale(Math.cos(a) * r)).add(up.scale(Math.sin(a) * r));
            }
            if (prev != null)
                for (int k = 0; k < sides; k++)
                    quad(vc, m, prev[k], prev[(k + 1) % sides], ringPts[(k + 1) % sides], ringPts[k], c, alpha);
            prev = ringPts;
        }
    }

    /** Fita virada para a câmera (que está na origem) passando pelos pontos. */
    private static void ribbon(VertexConsumer vc, Matrix4f m, Vec3[] pts, float width, float[] c, float alpha)
    {
        for (int i = 0; i < pts.length - 1; i++)
        {
            Vec3 a = pts[i], b = pts[i + 1];
            Vec3 side = b.subtract(a).cross(a);
            if (side.lengthSqr() < 1e-8)
                continue;
            side = side.normalize().scale(width / 2);
            quad(vc, m, a.subtract(side), a.add(side), b.add(side), b.subtract(side), c, alpha);
        }
    }

    /** Anel (coroa circular) no plano perpendicular a "normal". */
    private static void ring(VertexConsumer vc, Matrix4f m, Vec3 center, Vec3 normal, float radius, float width,
                             float[] c, float alpha)
    {
        if (alpha <= 0.01f)
            return;
        Vec3 side = perpendicular(normal);
        Vec3 up = normal.cross(side);
        int segments = 20;
        float inner = Math.max(0, radius - width / 2), outer = radius + width / 2;
        for (int k = 0; k < segments; k++)
        {
            double a0 = k * Math.PI * 2 / segments, a1 = (k + 1) * Math.PI * 2 / segments;
            Vec3 d0 = side.scale(Math.cos(a0)).add(up.scale(Math.sin(a0)));
            Vec3 d1 = side.scale(Math.cos(a1)).add(up.scale(Math.sin(a1)));
            quad(vc, m, center.add(d0.scale(inner)), center.add(d0.scale(outer)), center.add(d1.scale(outer)),
                    center.add(d1.scale(inner)), c, alpha);
        }
    }

    private static void quad(VertexConsumer vc, Matrix4f m, Vec3 a, Vec3 b, Vec3 c2, Vec3 d, float[] c, float alpha)
    {
        vertex(vc, m, a, c, alpha);
        vertex(vc, m, b, c, alpha);
        vertex(vc, m, c2, c, alpha);
        vertex(vc, m, d, c, alpha);
    }

    private static void vertex(VertexConsumer vc, Matrix4f m, Vec3 p, float[] c, float alpha)
    {
        vc.vertex(m, (float) p.x, (float) p.y, (float) p.z).color(c[0], c[1], c[2], alpha).endVertex();
    }

    private static float[] rgb(int color)
    {
        return new float[]{(color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f};
    }
}

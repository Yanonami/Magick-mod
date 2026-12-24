package com.yanonami.magick.client.domain;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.domain.DomainEntity;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * O selo de mãos ao abrir a Expansão de Domínio: um gesto diferente por elemento, feito durante a abertura.
 * Em terceira pessoa os braços normais somem (RenderPlayerEvent) e uma camada desenha os braços no gesto;
 * em primeira pessoa as duas mãos aparecem juntas na frente da câmera.
 */
public final class DomainSigns
{
    /** Ticks do gesto: a abertura do domínio e um pouco depois. */
    static final int LENGTH = DomainEntity.OPEN + 10;

    /** Ângulos (x, y, z em graus) do braço direito e do esquerdo, por elemento. */
    private static final float[][] SIGN = {
            {-85, -32, 0, -85, 32, 0},     // Fogo: palmas juntas na frente do peito
            {-40, 0, 70, -40, 0, -70},     // Água: braços abertos, palmas para a frente
            {-75, 46, 0, -75, -46, 0},     // Terra: braços cruzados
            {-160, -12, 0, -25, 0, -10},   // Raio: um braço erguido, dois dedos para o céu
            {-85, -32, 0, -60, 22, 0},     // Gelo: uma mão sobre a outra
            {-90, 0, 0, -90, 0, 0},        // Gravidade: os dois braços estendidos à frente
            {-140, -30, 0, -140, 30, 0},   // Morte: as mãos no rosto
            {-165, 0, 22, -165, 0, -22},   // Natureza: braços erguidos em V
            {-125, -36, 0, 10, 0, -6},     // Luz: dois dedos diante dos olhos
            {35, 0, 35, 35, 0, -35}};      // Ar: braços jogados para trás, como asas

    /**
     * Primeira pessoa, por elemento: para a mão direita e a esquerda, (x, y) para onde a mão vai, quanto vira para
     * dentro (graus) e quanto sobe a ponta dos dedos (graus). y muito baixo esconde a mão.
     */
    private static final float[][] FIRST = {
            {0.30f, -0.60f, 28, 25, 0.30f, -0.60f, 28, 25},     // Fogo: palmas juntas
            {0.95f, -0.45f, -20, -10, 0.95f, -0.45f, -20, -10}, // Água: braços abertos
            {-0.05f, -0.62f, 50, 10, -0.05f, -0.55f, 50, 10},   // Terra: cruzados
            {0.35f, -0.05f, 10, 60, 0.75f, -0.95f, 0, 0},       // Raio: mão erguida
            {0.28f, -0.55f, 28, 20, 0.34f, -0.72f, 18, 5},      // Gelo: uma sobre a outra
            {0.45f, -0.50f, 0, 45, 0.45f, -0.50f, 0, 45},       // Gravidade: as duas à frente
            {0.22f, -0.15f, 35, 70, 0.22f, -0.15f, 35, 70},     // Morte: no rosto
            {0.60f, -0.02f, 5, 85, 0.60f, -0.02f, 5, 85},       // Natureza: erguidas
            {0.16f, -0.25f, 30, 55, 0.70f, -1.60f, 0, 0},       // Luz: dois dedos nos olhos
            {1.05f, -0.92f, -35, -30, 1.05f, -0.92f, -35, -30}}; // Ar: para trás

    private DomainSigns() {}

    /** Quanto o jogador está no gesto agora (0 a 1) e de qual elemento, ou null. */
    static DomainEntity signing(Player p)
    {
        if (p.level() == null)
            return null;
        for (DomainEntity d : p.level().getEntities(ModEntities.DOMAIN.get(), p.getBoundingBox().inflate(4), d -> d.caster() == p.getId()))
            if (d.tickCount < LENGTH)
                return d;
        return null;
    }

    static float amount(DomainEntity d, float partial)
    {
        float t = d.tickCount + partial;
        return Mth.clamp(Math.min(t / 5f, (LENGTH - t) / 6f), 0f, 1f);
    }

    @Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
    public static final class Events
    {
        private Events() {}

        @SubscribeEvent
        public static void onRenderPlayer(RenderPlayerEvent.Pre event)
        {
            if (signing(event.getEntity()) == null)
                return;
            PlayerModel<AbstractClientPlayer> m = event.getRenderer().getModel();
            m.rightArm.visible = m.leftArm.visible = m.rightSleeve.visible = m.leftSleeve.visible = false;
        }

        @SubscribeEvent
        public static void onRenderPlayerPost(RenderPlayerEvent.Post event)
        {
            PlayerModel<AbstractClientPlayer> m = event.getRenderer().getModel();
            m.rightArm.visible = m.leftArm.visible = true;
        }

        /** Primeira pessoa: as duas mãos se juntam na frente, no lugar dos itens. */
        @SubscribeEvent
        public static void onRenderHand(RenderHandEvent event)
        {
            Minecraft mc = Minecraft.getInstance();
            DomainEntity d = mc.player == null ? null : signing(mc.player);
            if (d == null)
                return;
            event.setCanceled(true);
            if (event.getHand() != InteractionHand.MAIN_HAND)
                return;
            float k = amount(d, event.getPartialTick());
            PlayerRenderer renderer = (PlayerRenderer) mc.getEntityRenderDispatcher().getRenderer(mc.player);
            float[] f = FIRST[d.element().ordinal() % FIRST.length];
            for (int s : new int[] {1, -1})
            {
                int o = s > 0 ? 0 : 4;
                PoseStack pose = event.getPoseStack();
                pose.pushPose();
                // Como o braço vazio do ItemInHandRenderer, levado para a posição do gesto do elemento.
                pose.translate(s * Mth.lerp(k, 0.64f, f[o]), Mth.lerp(k, -1.2f, f[o + 1]), -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(s * (45 + f[o + 2] * k)));
                pose.translate(s * -1f, 3.6f, 3.5f);
                pose.mulPose(Axis.ZP.rotationDegrees(s * 120));
                pose.mulPose(Axis.XP.rotationDegrees(200 - f[o + 3] * k));
                pose.mulPose(Axis.YP.rotationDegrees(s * -135));
                pose.translate(s * 5.6f, 0, 0);
                if (s > 0)
                    renderer.renderRightHand(pose, event.getMultiBufferSource(), event.getPackedLight(), mc.player);
                else
                    renderer.renderLeftHand(pose, event.getMultiBufferSource(), event.getPackedLight(), mc.player);
                pose.popPose();
            }
        }
    }

    @Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Layers
    {
        private Layers() {}

        @SubscribeEvent
        @SuppressWarnings({"unchecked", "rawtypes"})
        public static void onAddLayers(EntityRenderersEvent.AddLayers event)
        {
            for (String skin : event.getSkins())
            {
                LivingEntityRenderer renderer = event.getSkin(skin);
                if (renderer != null)
                    renderer.addLayer(new ArmsLayer(renderer));
            }
        }
    }

    /** Desenha os braços no gesto, por cima de onde os normais estariam. */
    static final class ArmsLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>
    {
        ArmsLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent)
        {
            super(parent);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player, float limb, float limbAmount, float partial, float age, float yaw, float pitch)
        {
            DomainEntity d = signing(player);
            if (d == null)
                return;
            float k = amount(d, partial);
            float[] a = SIGN[d.element().ordinal() % SIGN.length];
            PlayerModel<AbstractClientPlayer> m = getParentModel();
            m.rightArm.xRot = Mth.lerp(k, m.rightArm.xRot, a[0] * Mth.DEG_TO_RAD);
            m.rightArm.yRot = Mth.lerp(k, m.rightArm.yRot, a[1] * Mth.DEG_TO_RAD);
            m.rightArm.zRot = Mth.lerp(k, m.rightArm.zRot, a[2] * Mth.DEG_TO_RAD);
            m.leftArm.xRot = Mth.lerp(k, m.leftArm.xRot, a[3] * Mth.DEG_TO_RAD);
            m.leftArm.yRot = Mth.lerp(k, m.leftArm.yRot, a[4] * Mth.DEG_TO_RAD);
            m.leftArm.zRot = Mth.lerp(k, m.leftArm.zRot, a[5] * Mth.DEG_TO_RAD);
            m.rightSleeve.copyFrom(m.rightArm);
            m.leftSleeve.copyFrom(m.leftArm);
            var vc = buffers.getBuffer(RenderType.entityTranslucent(player.getSkinTextureLocation()));
            int overlay = LivingEntityRenderer.getOverlayCoords(player, 0f);
            m.rightArm.visible = m.leftArm.visible = true;
            m.rightSleeve.visible = m.leftSleeve.visible = true;
            m.rightArm.render(pose, vc, light, overlay);
            m.leftArm.render(pose, vc, light, overlay);
            m.rightSleeve.render(pose, vc, light, overlay);
            m.leftSleeve.render(pose, vc, light, overlay);
            m.rightArm.visible = m.leftArm.visible = m.rightSleeve.visible = m.leftSleeve.visible = false;
        }
    }
}

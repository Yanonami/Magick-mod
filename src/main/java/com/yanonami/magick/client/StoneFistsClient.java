package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.yanonami.magick.Magick;
import com.yanonami.magick.network.SpellVisualPacket;
import com.yanonami.magick.registry.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderArmEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


/** Manoplas de pedra dos Punhos de Pedra: em terceira pessoa (camada do jogador) e em primeira pessoa (braço vazio). */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class StoneFistsClient
{
    private StoneFistsClient() {}

    public static boolean has(Player player)
    {
        return SpellVisuals.has(player, SpellVisualPacket.STONE_FISTS, ModEffects.STONE_FISTS.get());
    }

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/stone_fists.png");
    /** Espessura da manopla em volta do braço (1 = como está nos blocos abaixo) e quanto ela sobe, em pixels. */
    private static final float SLIM = 0.78f, LIFT = 1.1f;

    /**
     * Bloco de pedra da manopla, em pixels do braço do modelo (o braço desce em +Y: 0 no ombro, 12 na
     * mão; a frente do jogador é -Z). "out" é para fora do corpo (positivo = longe do corpo), e vira
     * o lado certo em cada braço. Cada bloco usa um dos 4 ladrilhos da textura e tem uma inclinação
     * própria (graus em X, Y e Z), para o punho parecer um amontoado de pedras e não uma caixa.
     */
    private record Rock(float out0, float out1, float y0, float y1, float z0, float z1, int tile, float rx, float ry, float rz) {}

    /** A manopla: só nas mãos, um punho enorme de pedras. */
    private static final Rock[] ROCKS = {
            // Punho: miolo, três nós dos dedos na frente, embaixo, lados e costas da mão.
            new Rock(-3.2f, 3.2f, 6.8f, 12.3f, -3.4f, 3.2f, 0, 0, 0, 0),
            new Rock(-2.8f, 2.8f, 6.0f, 7.3f, -2.8f, 2.8f, 2, 0, 4, 0),        // faixa no pulso
            new Rock(-3.6f, -1.0f, 7.6f, 11.2f, -4.9f, -2.6f, 1, 8, -6, 4),
            new Rock(-1.2f, 1.3f, 7.3f, 11.0f, -5.1f, -2.6f, 2, -5, 4, -3),
            new Rock(1.1f, 3.7f, 7.7f, 11.4f, -4.8f, -2.6f, 3, 6, 7, -6),
            new Rock(-2.9f, 3.0f, 11.4f, 13.2f, -3.9f, 2.4f, 1, 9, 3, 0),
            new Rock(2.9f, 4.8f, 7.4f, 11.4f, -2.8f, 1.8f, 2, 0, -5, -12),
            new Rock(-4.7f, -2.9f, 7.8f, 11.0f, -4.0f, -0.6f, 3, -6, 8, 10),
            new Rock(-2.6f, 2.2f, 6.6f, 9.6f, 2.4f, 4.4f, 1, 14, -4, 3),
    };

    static void drawGauntlet(PoseStack pose, MultiBufferSource buffers, int light, boolean right)
    {
        VertexConsumer vc = buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        // Menos volume (mais fina em volta do braço) e um pouco mais para cima.
        float c = right ? -1f : 1f;
        pose.pushPose();
        pose.translate(c / 16f, 0, 0);
        pose.scale(SLIM, 1f, SLIM);
        pose.translate(-c / 16f, -LIFT / 16f, 0);
        for (Rock rock : ROCKS)
            drawRock(pose, vc, rock, right, light);
        pose.popPose();
    }

    private static void drawRock(PoseStack pose, VertexConsumer vc, Rock rock, boolean right, int light)
    {
        float c = right ? -1f : 1f; // centro do braço
        float s = right ? -1f : 1f; // "para fora" em x
        float xa = c + rock.out0() * s, xb = c + rock.out1() * s;
        float x0 = Math.min(xa, xb), x1 = Math.max(xa, xb);
        float cx = (x0 + x1) / 2, cy = (rock.y0() + rock.y1()) / 2, cz = (rock.z0() + rock.z1()) / 2;
        pose.pushPose();
        pose.translate(cx / 16f, cy / 16f, cz / 16f);
        // A inclinação espelha no braço esquerdo, para os dois punhos ficarem simétricos.
        pose.mulPose(Axis.XP.rotationDegrees(rock.rx()));
        pose.mulPose(Axis.YP.rotationDegrees(rock.ry() * s));
        pose.mulPose(Axis.ZP.rotationDegrees(rock.rz() * s));
        float hx = (x1 - x0) / 32f, hy = (rock.y1() - rock.y0()) / 32f, hz = (rock.z1() - rock.z0()) / 32f;
        float u = tileU(rock.tile()), v = tileV(rock.tile());
        BoxDrawer.box(pose, vc, -hx, -hy, -hz, hx, hy, hz, u, u + 0.5f, v, v + 0.5f, 1f, 1f, 1f, light);
        pose.popPose();
    }

    private static float tileU(int tile)
    {
        return (tile % 2) * 0.5f;
    }

    private static float tileV(int tile)
    {
        return (tile / 2) * 0.5f;
    }

    /** Primeira pessoa: desenha a luva junto do braço vazio. */
    @SubscribeEvent
    public static void onRenderArm(RenderArmEvent event)
    {
        AbstractClientPlayer player = event.getPlayer();
        if (!has(player) || !(Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(player) instanceof PlayerRenderer renderer))
            return;
        boolean right = event.getArm() == HumanoidArm.RIGHT;
        ModelPart arm = right ? renderer.getModel().rightArm : renderer.getModel().leftArm;
        PoseStack pose = event.getPoseStack();
        pose.pushPose();
        arm.translateAndRotate(pose);
        drawGauntlet(pose, event.getMultiBufferSource(), event.getPackedLight(), right);
        pose.popPose();
    }

    /** Terceira pessoa: camada no modelo do jogador. */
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
            for (boolean right : new boolean[]{true, false})
            {
                pose.pushPose();
                (right ? getParentModel().rightArm : getParentModel().leftArm).translateAndRotate(pose);
                drawGauntlet(pose, buffers, light, right);
                pose.popPose();
            }
        }
    }
}

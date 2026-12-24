package com.yanonami.magick.client.weapon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.weapon.ArcaneWeapon;
import com.yanonami.magick.weapon.WeaponItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * As Gêmeas Voltaicas na mão: a vermelha fica na mão principal (o item) e a azul na outra, se ela estiver vazia,
 * em primeira pessoa (RenderHandEvent) e em terceira (uma camada no jogador).
 */
public final class TwinHands
{
    /** Enquanto true, o WeaponItemRenderer desenha só a azul. */
    static boolean drawingBlue;

    private TwinHands() {}

    /** A arma da mão principal, se for a das gêmeas com a outra mão livre. */
    private static ItemStack twins(LivingEntity e)
    {
        ItemStack main = e.getMainHandItem();
        return main.getItem() instanceof WeaponItem w && w.weapon() == ArcaneWeapon.TWIN_VOLTS && e.getOffhandItem().isEmpty() ? main : ItemStack.EMPTY;
    }

    private static void drawBlue(LivingEntity e, ItemStack stack, ItemDisplayContext context, boolean left, PoseStack pose, MultiBufferSource buffers, int light)
    {
        drawingBlue = true;
        try
        {
            Minecraft.getInstance().getEntityRenderDispatcher().getItemInHandRenderer().renderItem(e, stack, context, left, pose, buffers, light);
        }
        finally
        {
            drawingBlue = false;
        }
    }

    @Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
    public static final class FirstPerson
    {
        private FirstPerson() {}

        @SubscribeEvent
        public static void onRenderHand(RenderHandEvent event)
        {
            Minecraft mc = Minecraft.getInstance();
            if (event.getHand() != InteractionHand.MAIN_HAND || mc.player == null)
                return;
            ItemStack stack = twins(mc.player);
            if (stack.isEmpty())
                return;
            boolean left = mc.player.getMainArm() == HumanoidArm.RIGHT;
            PoseStack pose = event.getPoseStack();
            pose.pushPose();
            // A posição de um item na mão vazia do outro lado (igual à do ItemInHandRenderer).
            pose.translate((left ? -1 : 1) * 0.56f, -0.52f, -0.72f);
            drawBlue(mc.player, stack, left ? ItemDisplayContext.FIRST_PERSON_LEFT_HAND : ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, left, pose,
                    event.getMultiBufferSource(), event.getPackedLight());
            pose.popPose();
        }
    }

    @Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class ThirdPerson
    {
        private ThirdPerson() {}

        @SubscribeEvent
        @SuppressWarnings({"unchecked", "rawtypes"})
        public static void onAddLayers(EntityRenderersEvent.AddLayers event)
        {
            for (String skin : event.getSkins())
            {
                LivingEntityRenderer renderer = event.getSkin(skin);
                if (renderer != null)
                    renderer.addLayer(new Layer(renderer));
            }
        }
    }

    static final class Layer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>
    {
        Layer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent)
        {
            super(parent);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player, float limb, float limbAmount, float partial, float age, float yaw, float pitch)
        {
            ItemStack stack = twins(player);
            if (stack.isEmpty())
                return;
            HumanoidArm off = player.getMainArm().getOpposite();
            boolean left = off == HumanoidArm.LEFT;
            pose.pushPose();
            getParentModel().translateToHand(off, pose);
            pose.mulPose(Axis.XP.rotationDegrees(-90f));
            pose.mulPose(Axis.YP.rotationDegrees(180f));
            pose.translate((left ? -1 : 1) / 16f, 0.125f, -0.625f);
            drawBlue(player, stack, left ? ItemDisplayContext.THIRD_PERSON_LEFT_HAND : ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, left, pose, buffers, light);
            pose.popPose();
        }
    }
}

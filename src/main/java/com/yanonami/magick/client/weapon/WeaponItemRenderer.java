package com.yanonami.magick.client.weapon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.weapon.ArcaneWeapon;
import com.yanonami.magick.weapon.WeaponItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** Desenha as armas arcanas em 3D em todo lugar onde um item aparece (posições em models/item/&lt;id&gt;.json). */
public class WeaponItemRenderer extends BlockEntityWithoutLevelRenderer
{
    private static WeaponItemRenderer instance;

    private WeaponItemRenderer()
    {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    public static WeaponItemRenderer get()
    {
        if (instance == null)
            instance = new WeaponItemRenderer();
        return instance;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack pose, MultiBufferSource buffers, int light, int overlay)
    {
        Minecraft mc = Minecraft.getInstance();
        if (!(stack.getItem() instanceof WeaponItem item))
            return;
        // O resto da divisão guarda a precisão do float em mundos muito antigos.
        float partial = mc.getFrameTime(), time = mc.level == null ? 0 : mc.level.getGameTime() % 72000 + partial;
        float open = mc.level == null ? 0 : WeaponItem.openness(stack, mc.level.getGameTime(), partial);
        pose.pushPose();
        pose.translate(0.5, 0.5, 0.5);
        // A manopla tem polegar: na mão esquerda, o modelo é espelhado.
        if (item.weapon() == ArcaneWeapon.FROZEN_BRAMBLES
                && (context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND))
            pose.scale(-1f, 1f, 1f);
        // Gêmeas Voltaicas: na mão fica uma de cada lado (a azul é desenhada por TwinHands).
        boolean hand = context.firstPerson() || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND || context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
        WeaponModels.twin = !hand ? 0 : TwinHands.drawingBlue ? 2 : 1;
        WeaponModels.render(item.weapon(), pose, buffers, light, overlay, time, open, stack.hasFoil());
        WeaponModels.twin = 0;
        pose.popPose();
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellbookItem;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/** Tecla da roda de magias (R, configurável nos controles): com o livro na mão, um toque abre a roda. */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class SpellWheelInput
{
    public static final KeyMapping KEY = new KeyMapping("key.magick.spell_wheel", KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.magick");

    private SpellWheelInput() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        Minecraft mc = Minecraft.getInstance();
        while (KEY.consumeClick())
        {
            if (mc.player == null || mc.screen != null)
                continue;
            for (InteractionHand hand : InteractionHand.values())
            {
                ItemStack stack = mc.player.getItemInHand(hand);
                if (stack.getItem() instanceof SpellbookItem)
                {
                    mc.setScreen(new SpellWheelScreen(stack));
                    break;
                }
            }
        }
    }

    @Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static final class Registration
    {
        private Registration() {}

        @SubscribeEvent
        public static void onRegisterKeys(RegisterKeyMappingsEvent event)
        {
            event.register(KEY);
        }
    }
}

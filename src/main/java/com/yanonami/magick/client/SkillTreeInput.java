package com.yanonami.magick.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.yanonami.magick.Magick;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/** Tecla da árvore de habilidades (K, configurável nos controles). */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class SkillTreeInput
{
    public static final KeyMapping KEY = new KeyMapping("key.magick.skill_tree", KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K, "key.categories.magick");

    private SkillTreeInput() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        Minecraft mc = Minecraft.getInstance();
        while (KEY.consumeClick())
            if (mc.player != null && mc.screen == null)
                mc.setScreen(new SkillTreeScreen());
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

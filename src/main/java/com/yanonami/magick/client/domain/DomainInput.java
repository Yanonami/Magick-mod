package com.yanonami.magick.client.domain;

import com.mojang.blaze3d.platform.InputConstants;
import com.yanonami.magick.Magick;
import com.yanonami.magick.network.CastDomainPacket;
import com.yanonami.magick.network.ModNetwork;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/** Tecla da Expansão de Domínio (G, configurável nos controles). */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class DomainInput
{
    public static final KeyMapping KEY = new KeyMapping("key.magick.domain", KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, "key.categories.magick");

    private DomainInput() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        Minecraft mc = Minecraft.getInstance();
        while (KEY.consumeClick())
            if (mc.player != null && mc.screen == null)
                ModNetwork.CHANNEL.sendToServer(new CastDomainPacket());
    }
}

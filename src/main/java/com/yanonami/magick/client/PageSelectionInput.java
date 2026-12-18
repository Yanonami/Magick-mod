package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.SelectPagePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Shift (agachar) + roda do mouse com o livro na mão troca a página selecionada, em vez de trocar de slot. */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class PageSelectionInput
{
    private PageSelectionInput() {}

    @SubscribeEvent
    public static void onScroll(InputEvent.MouseScrollingEvent event)
    {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.screen != null || !player.isShiftKeyDown() || event.getScrollDelta() == 0)
            return;
        if (!(player.getMainHandItem().getItem() instanceof SpellbookItem)
                && !(player.getOffhandItem().getItem() instanceof SpellbookItem))
            return;
        event.setCanceled(true);
        ModNetwork.CHANNEL.sendToServer(new SelectPagePacket(event.getScrollDelta() > 0 ? -1 : 1));
    }
}

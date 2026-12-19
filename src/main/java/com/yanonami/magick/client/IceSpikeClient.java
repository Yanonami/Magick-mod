package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.network.IceLaunchPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.spell.IceSpell;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Botão esquerdo com o livro na mão e estacas de gelo em órbita: lança as estacas (em vez de bater). */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class IceSpikeClient
{
    private IceSpikeClient() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.START)
            return;
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.screen != null || player.isUsingItem())
            return;
        boolean holdingBook = player.getMainHandItem().getItem() instanceof SpellbookItem
                || player.getOffhandItem().getItem() instanceof SpellbookItem;
        if (!holdingBook)
            return;
        if (IceSpell.orbitingSpikes(player.level(), player).isEmpty())
            return;
        boolean clicked = false;
        while (mc.options.keyAttack.consumeClick())
            clicked = true;
        if (clicked)
        {
            ModNetwork.CHANNEL.sendToServer(new IceLaunchPacket());
            player.swing(player.getMainHandItem().getItem() instanceof SpellbookItem ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
        }
    }

}

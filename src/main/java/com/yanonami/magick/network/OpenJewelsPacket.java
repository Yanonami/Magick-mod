package com.yanonami.magick.network;

import com.yanonami.magick.menu.JewelMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkHooks;

import java.util.function.Supplier;

/** Cliente -> servidor: o botão das joias no inventário abre a tela das joias. */
public class OpenJewelsPacket
{
    public OpenJewelsPacket() {}

    public OpenJewelsPacket(FriendlyByteBuf buf) {}

    public void encode(FriendlyByteBuf buf) {}

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            NetworkHooks.openScreen(player, new SimpleMenuProvider((id, inv, p) -> new JewelMenu(id, inv, player),
                    Component.translatable("gui.magick.jewels")));
    }
}

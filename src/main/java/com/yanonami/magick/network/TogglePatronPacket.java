package com.yanonami.magick.network;

import com.yanonami.magick.patron.PatronManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: o botão do patrono no inventário (recolher / chamar). */
public class TogglePatronPacket
{
    public TogglePatronPacket() {}

    public TogglePatronPacket(FriendlyByteBuf buf) {}

    public void encode(FriendlyByteBuf buf) {}

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            PatronManager.toggle(player);
    }
}

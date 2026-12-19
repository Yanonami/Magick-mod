package com.yanonami.magick.network;

import com.yanonami.magick.spell.IceSpell;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: o jogador clicou com o botão esquerdo para lançar as estacas de gelo. */
public class IceLaunchPacket
{
    public IceLaunchPacket() {}

    public IceLaunchPacket(FriendlyByteBuf buf) {}

    public void encode(FriendlyByteBuf buf) {}

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            IceSpell.launch(player);
    }
}

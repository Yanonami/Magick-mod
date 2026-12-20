package com.yanonami.magick.network;

import com.yanonami.magick.armor.ArmorBonuses;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: o jogador deu o pulo duplo do conjunto do ar. */
public class AirJumpPacket
{
    public AirJumpPacket() {}

    public AirJumpPacket(FriendlyByteBuf buf) {}

    public void encode(FriendlyByteBuf buf) {}

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            ArmorBonuses.airJump(player);
    }
}

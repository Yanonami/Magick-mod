package com.yanonami.magick.network;

import com.yanonami.magick.domain.Domains;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: a tecla da Expansão de Domínio. */
public class CastDomainPacket
{
    public CastDomainPacket() {}

    public CastDomainPacket(FriendlyByteBuf buf) {}

    public void encode(FriendlyByteBuf buf) {}

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            Domains.cast(player);
    }
}

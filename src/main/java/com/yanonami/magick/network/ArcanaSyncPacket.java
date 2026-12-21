package com.yanonami.magick.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Servidor -> cliente: a Arcana do jogador, se o acordo foi feito, e se é para mostrar a roleta do sorteio. */
public class ArcanaSyncPacket
{
    private final int arcana;
    private final boolean pact, reveal;

    public ArcanaSyncPacket(int arcana, boolean pact, boolean reveal)
    {
        this.arcana = arcana;
        this.pact = pact;
        this.reveal = reveal;
    }

    public ArcanaSyncPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readBoolean(), buf.readBoolean());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(arcana);
        buf.writeBoolean(pact);
        buf.writeBoolean(reveal);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.yanonami.magick.client.arcana.ClientArcana.set(arcana, pact, reveal));
    }
}

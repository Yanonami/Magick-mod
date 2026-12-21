package com.yanonami.magick.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Servidor -> cliente: o jogador tocou o selo do portão; abre a conversa com o demônio. */
public class OpenPactPacket
{
    private final int arcana;
    private final boolean pact;

    public OpenPactPacket(int arcana, boolean pact)
    {
        this.arcana = arcana;
        this.pact = pact;
    }

    public OpenPactPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readBoolean());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(arcana);
        buf.writeBoolean(pact);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.yanonami.magick.client.arcana.PactScreen.open(arcana, pact));
    }
}

package com.yanonami.magick.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.List;
import java.util.function.Supplier;

/** Servidor -> cliente: o dono abriu o grimório de Quorvath; as criaturas do livro e quantos ticks falta para cada uma. */
public class GrimoireOpenPacket
{
    private final int book;
    private final List<ResourceLocation> kills;
    private final int[] wait;

    public GrimoireOpenPacket(int book, List<ResourceLocation> kills, int[] wait)
    {
        this.book = book;
        this.kills = kills;
        this.wait = wait;
    }

    public GrimoireOpenPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readList(FriendlyByteBuf::readResourceLocation), buf.readVarIntArray());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(book);
        buf.writeCollection(kills, FriendlyByteBuf::writeResourceLocation);
        buf.writeVarIntArray(wait);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.yanonami.magick.client.devourer.GrimoireScreen.open(book, kills, wait));
    }
}

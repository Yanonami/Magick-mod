package com.yanonami.magick.network;

import com.yanonami.magick.client.PatronClient;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Servidor -> cliente: o estado e as cores do patrono do jogador (para a tela do patrono). */
public class PatronSyncPacket
{
    private final int state, element, fur, mane;
    private final int[] sacrifices;

    public PatronSyncPacket(int state, int element, int fur, int mane, int[] sacrifices)
    {
        this.sacrifices = sacrifices;
        this.state = state;
        this.element = element;
        this.fur = fur;
        this.mane = mane;
    }

    public PatronSyncPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readVarInt(), buf.readInt(), buf.readInt(), buf.readVarIntArray());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(state);
        buf.writeVarInt(element);
        buf.writeInt(fur);
        buf.writeInt(mane);
        buf.writeVarIntArray(sacrifices);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> PatronClient.set(state, element, fur, mane, sacrifices));
    }
}

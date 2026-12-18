package com.yanonami.magick.network;

import com.yanonami.magick.client.ClientManaData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Servidor -> cliente: a mana atual do jogador. */
public class ManaSyncPacket
{
    private final int mana;
    private final int maxMana;

    public ManaSyncPacket(int mana, int maxMana)
    {
        this.mana = mana;
        this.maxMana = maxMana;
    }

    public ManaSyncPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(mana);
        buf.writeVarInt(maxMana);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientManaData.set(mana, maxMana));
    }
}

package com.yanonami.magick.network;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.patron.PatronManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: as cores escolhidas na tela do patrono (-1 = a original). */
public class PatronColorsPacket
{
    private final int fur, mane;

    public PatronColorsPacket(int fur, int mane)
    {
        this.fur = fur;
        this.mane = mane;
    }

    public PatronColorsPacket(FriendlyByteBuf buf)
    {
        this(buf.readInt(), buf.readInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeInt(fur);
        buf.writeInt(mane);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player == null || PatronData.state(player) == PatronData.State.NONE)
            return;
        int f = fur == -1 ? -1 : fur & 0xFFFFFF, m = mane == -1 ? -1 : mane & 0xFFFFFF;
        PatronData.setColors(player, f, m);
        PatronEntity patron = PatronManager.find(player);
        if (patron != null)
            patron.setColors(f, m);
        PatronData.sync(player);
    }
}

package com.yanonami.magick.network;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.arcana.ArcanaData;
import com.yanonami.magick.arcana.ArcanaPacts;
import com.yanonami.magick.arcana.InnerSeal;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: aceitar o acordo, ou pedir de novo a página proibida. Só vale perto do portão do próprio jogador. */
public class PactPacket
{
    public static final int ACCEPT = 0, PAGE = 1;
    private final int action;

    public PactPacket(int action)
    {
        this.action = action;
    }

    public PactPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(action);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player == null || !InnerSeal.nearOwnGate(player))
            return;
        Arcana arcana = ArcanaData.get(player);
        if (arcana == null)
            return;
        if (action == ACCEPT)
            ArcanaPacts.makePact(player);
        else if (action == PAGE && ArcanaData.hasPact(player))
            ArcanaPacts.givePage(player, arcana);
    }
}

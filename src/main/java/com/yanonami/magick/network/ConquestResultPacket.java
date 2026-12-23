package com.yanonami.magick.network;

import com.yanonami.magick.entity.PatronEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: o resultado de uma tentativa de conquistar um patrono caído. */
public class ConquestResultPacket
{
    private final int entityId;
    private final boolean success;

    public ConquestResultPacket(int entityId, boolean success)
    {
        this.entityId = entityId;
        this.success = success;
    }

    public ConquestResultPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readBoolean());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(entityId);
        buf.writeBoolean(success);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null && !com.yanonami.magick.devourer.QuorvathData.has(player) && player.level().getEntity(entityId) instanceof PatronEntity patron)
            patron.conquestResult(player, success);
    }
}

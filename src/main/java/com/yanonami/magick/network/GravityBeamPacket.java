package com.yanonami.magick.network;

import com.yanonami.magick.client.GravityBeamClient;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Servidor -> clientes por perto: quem o raio de Gravidade de um jogador está segurando (-1 = ninguém). */
public class GravityBeamPacket
{
    private final int casterId;
    private final int targetId;

    public GravityBeamPacket(int casterId, int targetId)
    {
        this.casterId = casterId;
        this.targetId = targetId;
    }

    public GravityBeamPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(casterId);
        buf.writeVarInt(targetId);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> GravityBeamClient.setTarget(casterId, targetId));
    }
}

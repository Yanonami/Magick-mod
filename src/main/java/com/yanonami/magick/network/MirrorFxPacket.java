package com.yanonami.magick.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Servidor -> cliente: começou a travessia do espelho (entrando, com a duração) ou o jogador chegou do outro lado. */
public class MirrorFxPacket
{
    public static final int ENTER = 0, ARRIVE = 1;
    private final int phase, duration;

    public MirrorFxPacket(int phase, int duration)
    {
        this.phase = phase;
        this.duration = duration;
    }

    public MirrorFxPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(phase);
        buf.writeVarInt(duration);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.yanonami.magick.client.arcana.MirrorFx.start(phase, duration));
    }
}

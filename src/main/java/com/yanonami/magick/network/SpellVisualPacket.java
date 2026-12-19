package com.yanonami.magick.network;

import com.yanonami.magick.client.SpellVisuals;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * Servidor -> clientes: o jogador "entityId" está sob um efeito visível ("kind") por "ticks".
 * O Minecraft só conta os efeitos ao próprio jogador; isto deixa os outros verem as luvas de
 * pedra, os pés em chamas, etc.
 */
public class SpellVisualPacket
{
    public static final byte STONE_FISTS = 0, FLAME_STEPS = 1;

    private final int entityId;
    private final byte kind;
    private final int ticks;

    public SpellVisualPacket(int entityId, byte kind, int ticks)
    {
        this.entityId = entityId;
        this.kind = kind;
        this.ticks = ticks;
    }

    public SpellVisualPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readByte(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(entityId);
        buf.writeByte(kind);
        buf.writeVarInt(ticks);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> SpellVisuals.set(entityId, kind, ticks));
    }
}

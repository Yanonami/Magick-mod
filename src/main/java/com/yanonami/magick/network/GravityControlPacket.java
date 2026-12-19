package com.yanonami.magick.network;

import com.yanonami.magick.spell.GravitySpell;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: controle do alvo da Gravidade (roda do mouse aproxima/afasta, botão esquerdo arremessa). */
public class GravityControlPacket
{
    private final byte action;
    private final byte amount;

    public GravityControlPacket(byte action, int amount)
    {
        this.action = action;
        this.amount = (byte) amount;
    }

    public GravityControlPacket(FriendlyByteBuf buf)
    {
        this(buf.readByte(), buf.readByte());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeByte(action);
        buf.writeByte(amount);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            GravitySpell.control(player, action, amount);
    }
}

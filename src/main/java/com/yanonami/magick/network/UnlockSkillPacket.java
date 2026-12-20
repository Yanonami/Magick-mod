package com.yanonami.magick.network;

import com.yanonami.magick.skill.Skills;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: o jogador clicou num nó da árvore de habilidades. O servidor confere tudo. */
public class UnlockSkillPacket
{
    private final String id;

    public UnlockSkillPacket(String id)
    {
        this.id = id;
    }

    public UnlockSkillPacket(FriendlyByteBuf buf)
    {
        this(buf.readUtf(64));
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeUtf(id, 64);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player != null)
            Skills.unlock(player, id);
    }
}

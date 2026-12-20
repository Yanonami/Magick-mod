package com.yanonami.magick.network;

import com.yanonami.magick.client.ClientSkills;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.List;
import java.util.function.Supplier;

/** Servidor -> cliente: as habilidades liberadas e os pontos (Afinidade, e Proximidade com o patrono atual). */
public class SkillSyncPacket
{
    private final List<String> nodes;
    private final float affXp, proxXp;
    private final int affPts, proxPts;

    public SkillSyncPacket(List<String> nodes, float affXp, int affPts, float proxXp, int proxPts)
    {
        this.nodes = nodes;
        this.affXp = affXp;
        this.affPts = affPts;
        this.proxXp = proxXp;
        this.proxPts = proxPts;
    }

    public SkillSyncPacket(FriendlyByteBuf buf)
    {
        this(buf.readList(FriendlyByteBuf::readUtf), buf.readFloat(), buf.readVarInt(), buf.readFloat(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeCollection(nodes, FriendlyByteBuf::writeUtf);
        buf.writeFloat(affXp);
        buf.writeVarInt(affPts);
        buf.writeFloat(proxXp);
        buf.writeVarInt(proxPts);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientSkills.set(nodes, affXp, affPts, proxXp, proxPts));
    }
}

package com.yanonami.magick.network;

import com.yanonami.magick.devourer.QuorvathEntity;
import com.yanonami.magick.devourer.Servants;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.Locale;
import java.util.function.Supplier;

/** Cliente -> servidor: chamar a criatura "type" do grimório "book" (o servidor confere tudo em {@link Servants#summon}). */
public class GrimoireSummonPacket
{
    private final int book;
    private final ResourceLocation type;

    public GrimoireSummonPacket(int book, ResourceLocation type)
    {
        this.book = book;
        this.type = type;
    }

    public GrimoireSummonPacket(FriendlyByteBuf buf)
    {
        this(buf.readVarInt(), buf.readResourceLocation());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeVarInt(book);
        buf.writeResourceLocation(type);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player == null || !(player.serverLevel().getEntity(book) instanceof QuorvathEntity q))
            return;
        Servants.Result r = Servants.summon(player, q, type);
        player.displayClientMessage(Component.translatable("message.magick.quorvath.summon." + r.name().toLowerCase(Locale.ROOT), Servants.MAX)
                .withStyle(r == Servants.Result.SUMMONED ? ChatFormatting.DARK_PURPLE : ChatFormatting.GRAY), true);
    }
}

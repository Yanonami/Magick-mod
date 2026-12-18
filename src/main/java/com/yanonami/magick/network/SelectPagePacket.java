package com.yanonami.magick.network;

import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.item.SpellbookItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: trocar a página selecionada do livro na mão (Shift + roda do mouse). */
public class SelectPagePacket
{
    private final int direction;

    public SelectPagePacket(int direction)
    {
        this.direction = direction;
    }

    public SelectPagePacket(FriendlyByteBuf buf)
    {
        this(buf.readByte());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeByte(direction);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player == null)
            return;
        int step = direction < 0 ? -1 : 1;
        for (InteractionHand hand : InteractionHand.values())
        {
            ItemStack book = player.getItemInHand(hand);
            if (!(book.getItem() instanceof SpellbookItem))
                continue;
            int slot = SpellbookData.cycleSelected(book, step);
            if (slot < 0)
                player.displayClientMessage(Component.translatable("message.magick.no_pages"), true);
            else
                player.displayClientMessage(Component.translatable("message.magick.page_selected",
                        slot + 1, SpellbookData.getSelectedPage(book).getHoverName()), true);
            return;
        }
    }
}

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

/**
 * Cliente -> servidor: trocar a página selecionada do livro na mão. Ou passa para a próxima/anterior
 * (Shift + roda do mouse), ou escolhe um espaço exato (roda de magias).
 */
public class SelectPagePacket
{
    private final boolean exact;
    private final int value;

    private SelectPagePacket(boolean exact, int value)
    {
        this.exact = exact;
        this.value = value;
    }

    /** Próxima (1) ou anterior (-1) página. */
    public SelectPagePacket(int direction)
    {
        this(false, direction);
    }

    /** Escolhe exatamente o espaço "slot". */
    public static SelectPagePacket slot(int slot)
    {
        return new SelectPagePacket(true, slot);
    }

    public SelectPagePacket(FriendlyByteBuf buf)
    {
        this(buf.readBoolean(), buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf)
    {
        buf.writeBoolean(exact);
        buf.writeVarInt(value);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx)
    {
        ServerPlayer player = ctx.get().getSender();
        if (player == null)
            return;
        for (InteractionHand hand : InteractionHand.values())
        {
            ItemStack book = player.getItemInHand(hand);
            if (!(book.getItem() instanceof SpellbookItem))
                continue;
            int slot;
            if (exact)
            {
                if (value < 0 || value >= SpellbookData.SLOTS || SpellbookData.getPages(book).get(value).isEmpty())
                    return;
                SpellbookData.setSelected(book, value);
                slot = value;
            }
            else
                slot = SpellbookData.cycleSelected(book, value < 0 ? -1 : 1);
            if (slot < 0)
                player.displayClientMessage(Component.translatable("message.magick.no_pages"), true);
            else
                player.displayClientMessage(Component.translatable("message.magick.page_selected",
                        slot + 1, SpellbookData.getSelectedPage(book).getHoverName()), true);
            return;
        }
    }
}

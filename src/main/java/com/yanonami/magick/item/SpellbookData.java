package com.yanonami.magick.item;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Dados guardados no próprio item do livro (NBT "Spellbook"): as páginas nos 20 espaços,
 * quantos espaços estão desbloqueados e qual página está selecionada.
 */
public final class SpellbookData
{
    public static final int SLOTS = 20;
    public static final int FREE_SLOTS = 3;
    /** Níveis de XP a mais exigidos por cada espaço bloqueado (4º espaço = 3, 5º = 6, ... 20º = 51). */
    public static final int LEVELS_PER_SLOT = 3;

    private static final String ROOT = "Spellbook";
    private static final String ITEMS = "Items";
    private static final String UNLOCKED = "Unlocked";
    private static final String SELECTED = "Selected";

    private SpellbookData() {}

    /** Nível de XP que o jogador precisa ter para desbloquear o espaço (0 para os livres). */
    public static int requiredLevel(int slot)
    {
        return slot < FREE_SLOTS ? 0 : (slot - FREE_SLOTS + 1) * LEVELS_PER_SLOT;
    }

    private static @Nullable CompoundTag peek(ItemStack book)
    {
        return book.getTagElement(ROOT);
    }

    public static NonNullList<ItemStack> getPages(ItemStack book)
    {
        NonNullList<ItemStack> pages = NonNullList.withSize(SLOTS, ItemStack.EMPTY);
        CompoundTag tag = peek(book);
        if (tag != null)
            ContainerHelper.loadAllItems(tag, pages);
        return pages;
    }

    public static void setPages(ItemStack book, NonNullList<ItemStack> pages)
    {
        CompoundTag tag = book.getOrCreateTagElement(ROOT);
        tag.remove(ITEMS);
        ContainerHelper.saveAllItems(tag, pages);
        // Se a página selecionada saiu, seleciona a primeira que houver.
        int selected = getSelected(book);
        if (pages.get(selected).isEmpty())
        {
            for (int i = 0; i < pages.size(); i++)
            {
                if (!pages.get(i).isEmpty())
                {
                    setSelected(book, i);
                    break;
                }
            }
        }
    }

    public static int countPages(ItemStack book)
    {
        CompoundTag tag = peek(book);
        return tag == null ? 0 : tag.getList(ITEMS, Tag.TAG_COMPOUND).size();
    }

    public static int getUnlocked(ItemStack book)
    {
        CompoundTag tag = peek(book);
        int unlocked = tag != null && tag.contains(UNLOCKED) ? tag.getInt(UNLOCKED) : FREE_SLOTS;
        return Math.max(FREE_SLOTS, Math.min(SLOTS, unlocked));
    }

    public static void setUnlocked(ItemStack book, int unlocked)
    {
        book.getOrCreateTagElement(ROOT).putInt(UNLOCKED, Math.max(FREE_SLOTS, Math.min(SLOTS, unlocked)));
    }

    public static int getSelected(ItemStack book)
    {
        CompoundTag tag = peek(book);
        int selected = tag == null ? 0 : tag.getInt(SELECTED);
        return Math.max(0, Math.min(SLOTS - 1, selected));
    }

    public static void setSelected(ItemStack book, int slot)
    {
        book.getOrCreateTagElement(ROOT).putInt(SELECTED, slot);
    }

    /** A página no espaço selecionado (vazio se não houver). Lê só o necessário, pois é chamado a cada quadro. */
    public static ItemStack getSelectedPage(ItemStack book)
    {
        CompoundTag tag = peek(book);
        if (tag == null)
            return ItemStack.EMPTY;
        int selected = getSelected(book);
        ListTag items = tag.getList(ITEMS, Tag.TAG_COMPOUND);
        for (int i = 0; i < items.size(); i++)
        {
            CompoundTag entry = items.getCompound(i);
            if ((entry.getByte("Slot") & 255) == selected)
                return ItemStack.of(entry);
        }
        return ItemStack.EMPTY;
    }

    /**
     * Passa para a próxima (direction = 1) ou anterior (-1) página que existir no livro.
     * @return o espaço selecionado, ou -1 se o livro não tem páginas
     */
    public static int cycleSelected(ItemStack book, int direction)
    {
        NonNullList<ItemStack> pages = getPages(book);
        int current = getSelected(book);
        for (int step = 1; step <= SLOTS; step++)
        {
            int slot = Math.floorMod(current + step * direction, SLOTS);
            if (!pages.get(slot).isEmpty())
            {
                setSelected(book, slot);
                return slot;
            }
        }
        return -1;
    }
}

package com.yanonami.magick.jewel;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** As joias vestidas, guardadas no NBT persistente do jogador ("magick_jewels"): 2 anéis, 1 colar, 2 braceletes. */
public final class JewelData
{
    public static final int SLOTS = 5;
    private static final String KEY = "magick_jewels";

    private JewelData() {}

    private static CompoundTag root(Player p)
    {
        CompoundTag persisted = p.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        p.getPersistentData().put(Player.PERSISTED_NBT_TAG, persisted);
        return persisted;
    }

    public static ItemStack get(Player p, int slot)
    {
        ListTag list = root(p).getList(KEY, Tag.TAG_COMPOUND);
        return slot < list.size() ? ItemStack.of(list.getCompound(slot)) : ItemStack.EMPTY;
    }

    public static void set(Player p, int slot, ItemStack stack)
    {
        CompoundTag root = root(p);
        ListTag list = root.getList(KEY, Tag.TAG_COMPOUND);
        while (list.size() < SLOTS)
            list.add(new CompoundTag());
        list.set(slot, stack.isEmpty() ? new CompoundTag() : stack.save(new CompoundTag()));
        root.put(KEY, list);
    }

    /** Os itens de joia vestidos (só os que são joias de verdade). */
    public static java.util.List<JewelItem> worn(Player p)
    {
        java.util.List<JewelItem> out = new java.util.ArrayList<>();
        for (int i = 0; i < SLOTS; i++)
            if (get(p, i).getItem() instanceof JewelItem j && j.kind == JewelKind.ofSlot(i))
                out.add(j);
        return out;
    }
}

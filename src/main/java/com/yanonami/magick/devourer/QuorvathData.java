package com.yanonami.magick.devourer;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * O pacto com Quorvath, nos dados persistentes do jogador (sobrevivem à morte): se foi fechado, as criaturas mortas
 * desde então (a ordem em que entraram no livro) e a recarga de cada uma.
 */
public final class QuorvathData
{
    private static final String KEY = "magick_quorvath";

    private QuorvathData() {}

    private static CompoundTag root(Player player)
    {
        CompoundTag data = player.getPersistentData();
        if (!data.contains(Player.PERSISTED_NBT_TAG, Tag.TAG_COMPOUND))
            data.put(Player.PERSISTED_NBT_TAG, new CompoundTag());
        CompoundTag persisted = data.getCompound(Player.PERSISTED_NBT_TAG);
        if (!persisted.contains(KEY, Tag.TAG_COMPOUND))
            persisted.put(KEY, new CompoundTag());
        return persisted.getCompound(KEY);
    }

    public static boolean has(Player player)
    {
        return root(player).getBoolean("pact");
    }

    public static void grant(Player player)
    {
        root(player).putBoolean("pact", true);
    }

    /** Desfaz o pacto: esquece o livro e as recargas. */
    public static void revoke(Player player)
    {
        CompoundTag data = player.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        data.remove(KEY);
    }

    public static List<ResourceLocation> kills(Player player)
    {
        List<ResourceLocation> out = new ArrayList<>();
        for (Tag t : root(player).getList("kills", Tag.TAG_STRING))
        {
            ResourceLocation id = ResourceLocation.tryParse(t.getAsString());
            if (id != null)
                out.add(id);
        }
        return out;
    }

    public static boolean knows(Player player, ResourceLocation id)
    {
        return root(player).getList("kills", Tag.TAG_STRING).contains(StringTag.valueOf(id.toString()));
    }

    /** Escreve a criatura no livro; devolve false se ela já estava lá. */
    public static boolean record(Player player, ResourceLocation id)
    {
        CompoundTag root = root(player);
        ListTag kills = root.getList("kills", Tag.TAG_STRING);
        StringTag s = StringTag.valueOf(id.toString());
        if (kills.contains(s))
            return false;
        kills.add(s);
        root.put("kills", kills);
        return true;
    }

    /** O tick de jogo em que a criatura volta a poder ser chamada (0 = livre). */
    public static long readyAt(Player player, ResourceLocation id)
    {
        return root(player).getCompound("cooldown").getLong(id.toString());
    }

    public static void setReadyAt(Player player, ResourceLocation id, long tick)
    {
        CompoundTag root = root(player);
        CompoundTag cd = root.getCompound("cooldown");
        cd.putLong(id.toString(), tick);
        root.put("cooldown", cd);
    }
}

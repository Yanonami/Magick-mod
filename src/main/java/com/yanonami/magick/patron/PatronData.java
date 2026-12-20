package com.yanonami.magick.patron;

import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.PatronSyncPacket;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * O patrono de cada jogador, guardado nos dados persistentes dele (sobrevivem à morte): de que
 * elemento é, em que estado está, qual criatura o representa agora e quanta vida tem.
 */
public final class PatronData
{
    public enum State
    {
        /** Ainda não tem patrono. */
        NONE,
        /** Patrono ao lado do jogador. */
        ACTIVE,
        /** Recolhido pelo botão do inventário (descansando dentro do jogador). */
        STORED,
        /** Caiu em combate: só volta com o ritual. */
        DEAD
    }

    private static final String KEY = "magick_patron";

    private PatronData() {}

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

    public static State state(Player player)
    {
        try
        {
            String s = root(player).getString("state");
            return s.isEmpty() ? State.NONE : State.valueOf(s);
        }
        catch (IllegalArgumentException e)
        {
            return State.NONE;
        }
    }

    public static void setState(Player player, State state)
    {
        root(player).putString("state", state.name());
    }

    public static @Nullable SpellElement element(Player player)
    {
        try
        {
            String s = root(player).getString("element");
            return s.isEmpty() ? null : SpellElement.valueOf(s);
        }
        catch (IllegalArgumentException e)
        {
            return null;
        }
    }

    public static void setElement(Player player, SpellElement element)
    {
        root(player).putString("element", element.name());
    }

    public static @Nullable UUID entityId(Player player)
    {
        CompoundTag tag = root(player);
        return tag.hasUUID("entity") ? tag.getUUID("entity") : null;
    }

    public static void setEntityId(Player player, @Nullable UUID id)
    {
        if (id == null)
            root(player).remove("entity");
        else
            root(player).putUUID("entity", id);
    }

    /** Vida guardada do patrono; 0 ou menos quer dizer "vida cheia". */
    public static float health(Player player)
    {
        return root(player).getFloat("health");
    }

    public static void setHealth(Player player, float health)
    {
        root(player).putFloat("health", health);
    }

    /** Cor da pelagem escolhida (-1 = a original). */
    public static int furColor(Player player)
    {
        CompoundTag tag = root(player);
        return tag.contains("fur") ? tag.getInt("fur") : -1;
    }

    /** Cor da juba escolhida (-1 = a original). */
    public static int maneColor(Player player)
    {
        CompoundTag tag = root(player);
        return tag.contains("mane") ? tag.getInt("mane") : -1;
    }

    public static void setColors(Player player, int fur, int mane)
    {
        root(player).putInt("fur", fur);
        root(player).putInt("mane", mane);
    }

    /** Quantos patronos deste elemento o jogador já sacrificou (cada um dobra a dificuldade de reavê-lo). */
    public static int sacrifices(Player player, SpellElement element)
    {
        return root(player).getCompound("sacrificed").getInt(element.name());
    }

    public static int[] allSacrifices(Player player)
    {
        SpellElement[] all = SpellElement.values();
        int[] out = new int[all.length];
        for (int i = 0; i < all.length; i++)
            out[i] = sacrifices(player, all[i]);
        return out;
    }

    /** O sacrifício: o jogador fica sem patrono e a dificuldade daquele elemento sobe. */
    public static void sacrifice(ServerPlayer player, SpellElement element)
    {
        com.yanonami.magick.advancement.ModTriggers.PATRON_SACRIFICE.trigger(player, element, null, 0);
        CompoundTag tag = root(player);
        CompoundTag counts = tag.getCompound("sacrificed");
        counts.putInt(element.name(), counts.getInt(element.name()) + 1);
        tag.put("sacrificed", counts);
        setState(player, State.NONE);
        setEntityId(player, null);
        setHealth(player, 0f);
        tag.remove("element");
        tag.remove("fur");
        tag.remove("mane");
        sync(player);
    }

    /** Passa a ter um patrono deste elemento, ativo e com a vida cheia. */
    public static void grant(ServerPlayer player, SpellElement element)
    {
        com.yanonami.magick.advancement.ModTriggers.PATRON_BOND.trigger(player, element, null, 0);
        setElement(player, element);
        setState(player, State.ACTIVE);
        setEntityId(player, null);
        setHealth(player, 0f);
        sync(player);
    }

    public static void sync(ServerPlayer player)
    {
        SpellElement element = element(player);
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
                new PatronSyncPacket(state(player).ordinal(), element == null ? -1 : element.ordinal(), furColor(player), maneColor(player), allSacrifices(player)));
    }
}

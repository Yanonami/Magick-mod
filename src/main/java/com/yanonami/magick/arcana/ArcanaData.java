package com.yanonami.magick.arcana;

import com.yanonami.magick.network.ArcanaSyncPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

/**
 * A Arcana do jogador, guardada nos dados persistentes dele (sobrevive à morte): qual é, se o acordo
 * foi feito, qual corredor do mundo interior é dele, se já foi construído, e de onde ele veio pelo
 * espelho (para voltar).
 */
public final class ArcanaData
{
    private static final String KEY = "magick_arcana";
    /** Bônus de dano nas magias do elemento da Arcana (e mais um tanto depois do acordo). */
    public static final double BLOOD_BONUS = 0.10, PACT_BONUS = 0.10;

    private ArcanaData() {}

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

    public static @Nullable Arcana get(Player player)
    {
        return Arcana.byId(root(player).getString("arcana"));
    }

    public static void set(Player player, Arcana arcana)
    {
        root(player).putString("arcana", arcana.id);
    }

    public static boolean hasPact(Player player)
    {
        return root(player).getBoolean("pact");
    }

    public static void setPact(Player player, boolean pact)
    {
        root(player).putBoolean("pact", pact);
    }

    /** Número do corredor deste jogador no mundo interior (-1 se ainda não tem). */
    public static int slot(Player player)
    {
        CompoundTag t = root(player);
        return t.contains("slot") ? t.getInt("slot") : -1;
    }

    public static void setSlot(Player player, int slot)
    {
        root(player).putInt("slot", slot);
    }

    /** Em que versão da construção está o corredor (para refazer se o desenho mudar). */
    public static int built(Player player)
    {
        return root(player).getInt("built");
    }

    public static void setBuilt(Player player, int version)
    {
        root(player).putInt("built", version);
    }

    /** Guarda de onde o jogador saiu (mundo, posição e direção), para o espelho de volta. */
    public static void setReturn(Player player, ResourceLocation dimension, Vec3 pos, float yaw)
    {
        CompoundTag r = new CompoundTag();
        r.putString("dim", dimension.toString());
        r.putDouble("x", pos.x);
        r.putDouble("y", pos.y);
        r.putDouble("z", pos.z);
        r.putFloat("yaw", yaw);
        root(player).put("return", r);
    }

    public static @Nullable CompoundTag getReturn(Player player)
    {
        CompoundTag t = root(player);
        return t.contains("return", Tag.TAG_COMPOUND) ? t.getCompound("return") : null;
    }

    public static double spellMult(Player player, SpellElement element)
    {
        Arcana a = get(player);
        if (a == null || a.element != element)
            return 1;
        return 1 + BLOOD_BONUS + (hasPact(player) ? PACT_BONUS : 0);
    }

    /** Sorteia a Arcana (se ainda não tiver) e manda para o cliente; reveal abre a roleta lá. */
    public static void rollIfNeeded(ServerPlayer player)
    {
        if (get(player) == null)
        {
            Arcana[] all = Arcana.values();
            set(player, all[player.getRandom().nextInt(all.length)]);
            sync(player, true);
        }
        else
            sync(player, false);
    }

    public static void sync(ServerPlayer player, boolean reveal)
    {
        Arcana a = get(player);
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
                new ArcanaSyncPacket(a == null ? -1 : a.ordinal(), hasPact(player), reveal));
    }

}

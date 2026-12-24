package com.yanonami.magick.skill;

import com.yanonami.magick.client.ClientSkills;
import com.yanonami.magick.client.PatronClient;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.SkillSyncPacket;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.spell.Spell;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Os pontos e as habilidades liberadas de cada jogador, guardados nos dados persistentes dele (sobrevivem à morte),
 * e o que cada habilidade faz. Afinidade (livro e elementos) vem de matar criaturas e de usar as coisas do mod;
 * Proximidade (um patrono) vem de matar criaturas junto com ele. Cada ponto custa mais experiência que o anterior.
 */
public final class Skills
{
    private static final String KEY = "magick_skills";

    // Valores das habilidades.
    public static final double BOND = 0.10, ATTUNE = 0.15, ATTUNE_MANA = 0.15;
    public static final double VIGOR = 0.30, FURY = 0.30;

    private Skills() {}

    // ---------- curva de pontos ----------

    /** Experiência de Afinidade para ganhar o próximo ponto, já tendo ganho "earned". */
    public static int affinityNeed(int earned)
    {
        return 60 + 30 * earned;
    }

    public static int proximityNeed(int earned)
    {
        return 50 + 25 * earned;
    }

    // ---------- dados ----------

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

    private static CompoundTag prox(Player player, SpellElement e)
    {
        CompoundTag all = root(player).getCompound("prox");
        root(player).put("prox", all);
        CompoundTag one = all.getCompound(SkillTree.key(e));
        all.put(SkillTree.key(e), one);
        return one;
    }

    public static Set<String> nodes(Player player)
    {
        Set<String> set = new HashSet<>();
        ListTag list = root(player).getList("nodes", Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++)
            set.add(list.getString(i));
        return set;
    }

    public static float affinityXp(Player p)
    {
        return root(p).getFloat("aff_xp");
    }

    public static int affinityEarned(Player p)
    {
        return root(p).getInt("aff_pts");
    }

    public static float proximityXp(Player p, SpellElement e)
    {
        return prox(p, e).getFloat("xp");
    }

    public static int proximityEarned(Player p, SpellElement e)
    {
        return prox(p, e).getInt("pts");
    }

    /** Pontos já gastos: nos ramos do livro e dos elementos (patron == null) ou no ramo daquele patrono. */
    public static int spent(Set<String> nodes, @Nullable SpellElement patron)
    {
        int sum = 0;
        for (String id : nodes)
        {
            SkillTree.Node n = SkillTree.get(id);
            if (n == null)
                continue;
            if (patron == null ? !n.patron() : n.patron() && n.element() == patron)
                sum += n.cost();
        }
        return sum;
    }

    // ---------- de onde ler: servidor ou cliente ----------

    /** O que o jogador já liberou (no servidor, dos dados dele; no cliente, do que o servidor mandou). */
    public static Predicate<String> view(Player player)
    {
        if (player.level().isClientSide)
        {
            Predicate<String> client = DistExecutor.unsafeCallWhenOn(Dist.CLIENT, () -> () -> ClientSkills::has);
            return client != null ? client : id -> false;
        }
        return nodes(player)::contains;
    }

    /** O elemento do patrono atual do jogador, ou null se não tiver. */
    public static @Nullable SpellElement patronElement(Player player)
    {
        if (player.level().isClientSide)
            return DistExecutor.unsafeCallWhenOn(Dist.CLIENT, () -> () ->
                    PatronClient.state() == PatronData.State.NONE ? null : PatronClient.element());
        return PatronData.state(player) == PatronData.State.NONE ? null : PatronData.element(player);
    }

    // ---------- efeitos ----------

    private static boolean el(Predicate<String> has, SpellElement e, String type)
    {
        return has.test(SkillTree.elementBranch(e) + "." + type);
    }

    private static boolean pat(Predicate<String> has, @Nullable SpellElement patron, String type)
    {
        return patron != null && has.test(SkillTree.patronBranch(patron) + "." + type);
    }

    /** Soma o valor dos nós liberados do ramo com um destes tipos. */
    private static double sum(Predicate<String> has, String branch, String... kinds)
    {
        double total = 0;
        for (SkillTree.Node node : SkillTree.branch(branch))
            if (has.test(node.id()))
                for (String k : kinds)
                    if (node.kind().equals(k))
                        total += node.value();
        return total;
    }

    public static double damageMult(Predicate<String> has, @Nullable SpellElement patron, SpellElement e)
    {
        double m = 1 + sum(has, SkillTree.elementBranch(e), "dmg", "focus", "mastery") + sum(has, "book", "awaken");
        if (patron == e && pat(has, patron, "bond")) m += BOND;
        if (patron == e && pat(has, patron, "attune")) m += ATTUNE;
        return m;
    }

    public static double damageMult(Player p, SpellElement e)
    {
        return damageMult(view(p), patronElement(p), e);
    }

    public static int manaCost(Player p, Spell spell)
    {
        SpellElement e = elementOf(spell);
        if (e == null)
            return spell.manaCost();
        Predicate<String> has = view(p);
        SpellElement patron = patronElement(p);
        double cut = sum(has, SkillTree.elementBranch(e), "mana", "thrift");
        if (patron == e && pat(has, patron, "attune")) cut += ATTUNE_MANA;
        return Math.max(1, (int) Math.round(spell.manaCost() * (1 - Math.min(0.6, cut))));
    }

    public static int cooldown(Player p, Spell spell)
    {
        SpellElement e = elementOf(spell);
        if (e == null)
            return spell.cooldownTicks();
        double cut = sum(view(p), SkillTree.elementBranch(e), "cd", "haste") + com.yanonami.magick.jewel.JewelBonuses.cooldownCut(p);
        return (int) Math.round(spell.cooldownTicks() * (1 - Math.min(0.6, cut)));
    }

    public static int maxGrade(Predicate<String> has, SpellElement e)
    {
        return el(has, e, "grade3") ? 3 : el(has, e, "grade2") ? 2 : 1;
    }

    public static boolean canCastGrade(Player p, Spell spell)
    {
        SpellElement e = elementOf(spell);
        return e == null || spell instanceof com.yanonami.magick.spell.ForbiddenSpell || spell.grade() <= maxGrade(view(p), e);
    }

    public static int bonusMana(Predicate<String> has)
    {
        return (int) Math.round(sum(has, "book", "manamax"));
    }

    public static double bonusRegen(Predicate<String> has)
    {
        return sum(has, "book", "regen");
    }

    /** Se o patrono do dono pode usar a habilidade "slot" (0 é sempre livre). */
    public static boolean patronAbility(Player owner, SpellElement e, int slot)
    {
        return slot <= 0 || view(owner).test(SkillTree.patronBranch(e) + ".ab" + slot);
    }

    public static boolean patronHas(Player owner, SpellElement e, String type)
    {
        return view(owner).test(SkillTree.patronBranch(e) + "." + type);
    }

    public static double patronHealthMult(Player owner, SpellElement e)
    {
        return patronHas(owner, e, "vigor") ? 1 + VIGOR : 1;
    }

    public static double patronDamageMult(Player owner, SpellElement e)
    {
        return patronHas(owner, e, "fury") ? 1 + FURY : 1;
    }

    // ---------- elemento de cada magia ----------

    private static Map<Spell, SpellElement> spellElements;

    public static @Nullable SpellElement elementOf(Spell spell)
    {
        if (spellElements == null)
        {
            Map<Spell, SpellElement> map = new HashMap<>();
            for (Item item : ForgeRegistries.ITEMS.getValues())
                if (item instanceof SpellPageItem page && page.getSpell() != null)
                    map.put(page.getSpell(), page.getElement());
            spellElements = map;
        }
        return spellElements.get(spell);
    }

    // ---------- ganhar pontos ----------

    public static void addAffinity(ServerPlayer p, float xp)
    {
        if (xp <= 0)
            return;
        CompoundTag t = root(p);
        float total = t.getFloat("aff_xp") + xp;
        int earned = t.getInt("aff_pts");
        int gained = 0;
        while (total >= affinityNeed(earned))
        {
            total -= affinityNeed(earned);
            earned++;
            gained++;
        }
        t.putFloat("aff_xp", total);
        t.putInt("aff_pts", earned);
        if (gained > 0)
        {
            p.displayClientMessage(Component.translatable("message.magick.skill.affinity_point", gained,
                    earned - spent(nodes(p), null)).withStyle(ChatFormatting.LIGHT_PURPLE), true);
            p.level().playSound(null, p.blockPosition(), SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.5f, 1.5f);
        }
        sync(p);
    }

    public static void addProximity(ServerPlayer p, SpellElement e, float xp)
    {
        if (xp <= 0)
            return;
        CompoundTag t = prox(p, e);
        float total = t.getFloat("xp") + xp;
        int earned = t.getInt("pts");
        int gained = 0;
        while (total >= proximityNeed(earned))
        {
            total -= proximityNeed(earned);
            earned++;
            gained++;
        }
        t.putFloat("xp", total);
        t.putInt("pts", earned);
        if (gained > 0)
        {
            p.displayClientMessage(Component.translatable("message.magick.skill.proximity_point", gained,
                    earned - spent(nodes(p), e)).withStyle(s -> s.withColor(e.glowColor())), true);
            p.level().playSound(null, p.blockPosition(), SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.5f, 1.8f);
        }
        sync(p);
    }

    /** Pontos dados direto (comando de teste): no livro (patron == null) ou na proximidade com o patrono. */
    public static void givePoints(ServerPlayer p, @Nullable SpellElement patron, int n)
    {
        CompoundTag t = patron == null ? root(p) : prox(p, patron);
        String key = patron == null ? "aff_pts" : "pts";
        t.putInt(key, t.getInt(key) + n);
        sync(p);
    }

    /** O patrono foi sacrificado: a proximidade com ele e o ramo dele se perdem. */
    public static void forgetPatron(ServerPlayer p, SpellElement e)
    {
        root(p).getCompound("prox").remove(SkillTree.key(e));
        ListTag list = root(p).getList("nodes", Tag.TAG_STRING);
        String prefix = SkillTree.patronBranch(e) + ".";
        list.removeIf(tag -> tag.getAsString().startsWith(prefix));
        root(p).put("nodes", list);
        sync(p);
    }

    // ---------- liberar ----------

    public static void unlock(ServerPlayer p, String id)
    {
        SkillTree.Node n = SkillTree.get(id);
        if (n == null)
            return;
        Set<String> have = nodes(p);
        if (have.contains(id) || id.equals(SkillTree.CORE) || !SkillTree.reachable(n, have::contains))
            return;
        if (n.kind().equals("domain") && !com.yanonami.magick.domain.Domains.ownBloodline(p, n.element()))
            return;
        int free;
        if (n.patron())
        {
            if (n.element() != patronElement(p))
                return;
            free = proximityEarned(p, n.element()) - spent(have, n.element());
        }
        else
            free = affinityEarned(p) - spent(have, null);
        if (free < n.cost())
            return;
        ListTag list = root(p).getList("nodes", Tag.TAG_STRING);
        list.add(StringTag.valueOf(id));
        root(p).put("nodes", list);
        com.yanonami.magick.advancement.ModTriggers.SKILL_UNLOCK.trigger(p, n.element(), n.kind(), 0);
        p.level().playSound(null, p.blockPosition(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 0.8f, 1.2f);
        applyMana(p);
        sync(p);
    }

    /** Põe na mana do jogador o bônus da árvore do livro. */
    public static void applyMana(ServerPlayer p)
    {
        Predicate<String> has = view(p);
        ManaCapability.get(p).ifPresent(mana -> mana.setBonus(bonusMana(has) + com.yanonami.magick.armor.ArmorBonuses.bonusMana(p) + com.yanonami.magick.jewel.JewelBonuses.bonusMana(p),
                bonusRegen(has) + com.yanonami.magick.jewel.JewelBonuses.bonusRegen(p)));
    }

    public static void sync(ServerPlayer p)
    {
        SpellElement patron = patronElement(p);
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> p), new SkillSyncPacket(List.copyOf(nodes(p)),
                affinityXp(p), affinityEarned(p),
                patron == null ? 0 : proximityXp(p, patron), patron == null ? 0 : proximityEarned(p, patron)));
    }
}

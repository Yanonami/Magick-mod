package com.yanonami.magick.skill;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.*;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * De onde vêm os pontos e onde o dano extra das magias entra.
 * <ul>
 *   <li>Afinidade: matar monstros (mais vida e armadura, mais experiência; os do mod valem 50% a mais), gastar mana
 *   lançando magias, criar páginas, rituais e conquistas.</li>
 *   <li>Proximidade: um monstro que o jogador <b>e</b> o patrono feriram nos últimos 30 segundos morre.</li>
 * </ul>
 * Matar sempre o mesmo tipo de criatura cansa: cada morte recente do mesmo tipo vale menos (o cansaço cai pela
 * metade a cada pouco mais de um minuto), para que fazendas de monstros não deem pontos fáceis.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class SkillEvents
{
    private static final String HIT_PLAYER = "magick_hit_player", HIT_PATRON = "magick_hit_patron";
    private static final long TOGETHER_TICKS = 600;

    /** Cansaço por jogador e tipo de criatura: {valor, tick da última conta}. */
    private static final Map<UUID, Map<EntityType<?>, double[]>> FATIGUE = new HashMap<>();

    private SkillEvents() {}

    // ---------- dano das magias ----------

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event)
    {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide)
            return;
        DamageSource source = event.getSource();
        Entity attacker = source.getEntity();
        long now = victim.level().getGameTime();

        if (attacker instanceof ServerPlayer player)
        {
            mark(victim, HIT_PLAYER, player.getUUID(), now);
            SpellElement element = spellElement(source, player);
            if (element != null)
            {
                // Os bônus (árvore, armadura, Arcana) se somam: multiplicados, juntos passavam de 2,7x e quebravam o mod.
                event.setAmount((float) (event.getAmount() * (Skills.damageMult(player, element)
                        + com.yanonami.magick.armor.ArmorBonuses.spellMult(player, element)
                        + com.yanonami.magick.arcana.ArcanaData.spellMult(player, element)
                        + com.yanonami.magick.jewel.JewelBonuses.spellBonus(player, element)
                        + com.yanonami.magick.domain.Domains.spellBonus(player) - 2)));
                com.yanonami.magick.jewel.JewelBonuses.onSpellHit(player, event.getAmount());
            }
        }
        else if (attacker instanceof PatronEntity patron && patron.isBonded() && patron.ownerId() != null)
            mark(victim, HIT_PATRON, patron.ownerId(), now);
    }

    private static void mark(LivingEntity victim, String key, UUID who, long now)
    {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("who", who);
        tag.putLong("at", now);
        victim.getPersistentData().put(key, tag);
    }

    private static boolean hitBy(LivingEntity victim, String key, UUID who, long now)
    {
        CompoundTag tag = victim.getPersistentData().getCompound(key);
        return tag.hasUUID("who") && tag.getUUID("who").equals(who) && now - tag.getLong("at") <= TOGETHER_TICKS;
    }

    /** O elemento da magia que causou o dano, ou null se não foi uma magia do jogador. */
    private static @Nullable SpellElement spellElement(DamageSource source, Player player)
    {
        Entity direct = source.getDirectEntity();
        if (direct == null || direct == player)
        {
            // Magias que ferem direto do jogador (gravidade, punhos de pedra...): a página aberta no livro.
            if (source.is(DamageTypes.PLAYER_ATTACK))
                return null;
            for (InteractionHand hand : InteractionHand.values())
            {
                ItemStack stack = player.getItemInHand(hand);
                if (stack.getItem() instanceof SpellbookItem
                        && SpellbookData.getSelectedPage(stack).getItem() instanceof SpellPageItem page)
                    return page.getElement();
            }
            return null;
        }
        if (direct instanceof com.yanonami.magick.weapon.WeaponStrikeEntity strike)
            return strike.weapon().element;
        if (direct instanceof com.yanonami.magick.entity.SpellworkEntity work)
            return work.kind().element;
        if (direct instanceof com.yanonami.magick.entity.ConjurationEntity conjuration)
            return conjuration.kind().element;
        if (direct instanceof FireboltEntity || direct instanceof MeltingCandleEntity || direct instanceof SearingSlashEntity
                || direct instanceof EmberTigerEntity || direct instanceof PhoenixEntity || direct instanceof com.yanonami.magick.entity.VulkharHandEntity)
            return SpellElement.FIRE;
        if (direct instanceof WaterBoltEntity || direct instanceof WaterBubbleEntity || direct instanceof TideSpearEntity
                || direct instanceof TideSerpentEntity || direct instanceof com.yanonami.magick.entity.NhalgorMawEntity)
            return SpellElement.WATER;
        if (direct instanceof BoulderEntity || direct instanceof StoneSpikeEntity || direct instanceof AvalancheEntity
                || direct instanceof SeismicRiftEntity || direct instanceof TitanFistEntity || direct instanceof EarthColossusEntity
                || direct instanceof com.yanonami.magick.entity.GorrumakEyeEntity)
            return SpellElement.EARTH;
        if (direct instanceof IceSpikeEntity || direct instanceof GlacialClawEntity || direct instanceof FrostTreeEntity
                || direct instanceof WinterDragonEntity || direct instanceof com.yanonami.magick.entity.HrimvaldAntlersEntity)
            return SpellElement.ICE;
        if (direct instanceof LightningCrescentEntity || direct instanceof VoltChainEntity || direct instanceof ThunderJavelinEntity || direct instanceof StormEyeEntity
                || direct instanceof com.yanonami.magick.entity.ZhaerakHoundEntity)
            return SpellElement.LIGHTNING;
        if (direct instanceof LightBladeEntity || direct instanceof LightChainsEntity || direct instanceof RadiantFeatherEntity
                || direct instanceof JudgmentBladeEntity || direct instanceof RisingSunEntity || direct instanceof com.yanonami.magick.entity.AuraelTearsEntity || direct instanceof com.yanonami.magick.boss.VelmorathOmenEntity)
            return SpellElement.LIGHT;
        if (direct instanceof WindWingsEntity || direct instanceof GaleBladeEntity || direct instanceof WindHawkEntity || direct instanceof SkyVortexEntity || direct instanceof com.yanonami.magick.entity.KawthruunFlockEntity)
            return SpellElement.AIR;
        if (direct instanceof VoidSkullEntity || direct instanceof GravityWraithEntity || direct instanceof SoulSingularityEntity || direct instanceof com.yanonami.magick.entity.OubliathEyeEntity)
            return SpellElement.GRAVITY;
        if (direct instanceof DecayBoltEntity || direct instanceof CrimsonLashEntity || direct instanceof BloodBindEntity || direct instanceof ScarletGardenEntity || direct instanceof com.yanonami.magick.entity.MorvessaChainsEntity)
            return SpellElement.DEATH;
        if (direct instanceof FloraSeedEntity || direct instanceof FloraTreeEntity || direct instanceof ThornWhipEntity
                || direct instanceof VerdantStoneEntity || direct instanceof VerdantWyrmEntity || direct instanceof com.yanonami.magick.entity.SylmorrowMaidenEntity)
            return SpellElement.NATURE;
        return null;
    }

    // ---------- mortes ----------

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event)
    {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide || victim instanceof Player || victim instanceof PatronEntity)
            return;
        boolean modMob = Magick.MODID.equals(ForgeRegistries.ENTITY_TYPES.getKey(victim.getType()).getNamespace());
        if (!(victim instanceof Enemy) && !modMob)
            return;
        double strength = victim.getMaxHealth() + victim.getArmorValue() * 2;
        if (victim.getMaxHealth() >= 100)
            strength *= 2;
        long now = victim.level().getGameTime();

        Entity killer = event.getSource().getEntity();
        ServerPlayer owner = null;
        if (killer instanceof ServerPlayer p)
        {
            owner = p;
            float xp = (float) (strength * 0.15 * (modMob ? 1.5 : 1) * fatigue(p, victim.getType(), now, false));
            Skills.addAffinity(p, xp);
        }
        else if (killer instanceof PatronEntity patron && patron.getOwner() instanceof ServerPlayer p)
            owner = p;

        // Juntos: o dono e o patrono dele feriram esta criatura há pouco.
        if (owner != null && PatronData.state(owner) == PatronData.State.ACTIVE && PatronData.element(owner) != null
                && hitBy(victim, HIT_PLAYER, owner.getUUID(), now) && hitBy(victim, HIT_PATRON, owner.getUUID(), now))
        {
            float xp = (float) (strength * 0.3 * fatigue(owner, victim.getType(), now, false));
            Skills.addProximity(owner, PatronData.element(owner), xp);
        }
        if (owner != null)
            fatigue(owner, victim.getType(), now, true);
    }

    /** Quanto vale esta morte pelo cansaço (1 = cheia); com "count", soma esta morte ao cansaço. */
    private static double fatigue(ServerPlayer p, EntityType<?> type, long now, boolean count)
    {
        double[] f = FATIGUE.computeIfAbsent(p.getUUID(), k -> new HashMap<>()).computeIfAbsent(type, k -> new double[] {0, now});
        f[0] *= Math.pow(0.99, (now - f[1]) / 20.0);
        f[1] = now;
        double mult = 1 / (1 + 0.12 * f[0]);
        if (count)
            f[0] += 1;
        return mult;
    }

    // ---------- sincronizar ----------

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event)
    {
        refresh(event.getEntity());
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event)
    {
        refresh(event.getEntity());
        if (event.getEntity() instanceof ServerPlayer p)
            com.yanonami.magick.mana.ManaCapability.get(p).ifPresent(m -> m.setMana(m.getMaxMana()));
    }

    @SubscribeEvent
    public static void onChangeDimension(PlayerEvent.PlayerChangedDimensionEvent event)
    {
        refresh(event.getEntity());
    }

    private static void refresh(Player player)
    {
        if (player instanceof ServerPlayer p)
        {
            Skills.applyMana(p);
            Skills.sync(p);
        }
    }

    /** /skillpoints affinity|proximity <n>: dá pontos direto, para testar (operador). */
    @SubscribeEvent
    public static void onCommands(net.minecraftforge.event.RegisterCommandsEvent event)
    {
        event.getDispatcher().register(net.minecraft.commands.Commands.literal("skillpoints")
                .requires(src -> src.hasPermission(2))
                .then(net.minecraft.commands.Commands.literal("affinity")
                        .then(net.minecraft.commands.Commands.argument("n", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 500))
                                .executes(ctx -> give(ctx.getSource().getPlayerOrException(), false,
                                        com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx, "n")))))
                .then(net.minecraft.commands.Commands.literal("proximity")
                        .then(net.minecraft.commands.Commands.argument("n", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 500))
                                .executes(ctx -> give(ctx.getSource().getPlayerOrException(), true,
                                        com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx, "n"))))));
    }

    private static int give(ServerPlayer p, boolean proximity, int n)
    {
        SpellElement patron = Skills.patronElement(p);
        if (proximity && patron == null)
            return 0;
        Skills.givePoints(p, proximity ? patron : null, n);
        return n;
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event)
    {
        FATIGUE.remove(event.getEntity().getUUID());
    }
}

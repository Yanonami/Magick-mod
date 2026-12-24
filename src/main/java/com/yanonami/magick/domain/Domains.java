package com.yanonami.magick.domain;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.arcana.ArcanaData;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.skill.SkillTree;
import com.yanonami.magick.skill.Skills;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

/**
 * Abrir a Expansão de Domínio (tecla, {@code CastDomainPacket}): precisa do nó "domain" no fim do ramo do elemento,
 * gasta {@link #MANA_SHARE} da mana máxima (no mínimo {@link #MIN_MANA}) e tem recarga de {@link #COOLDOWN} ticks.
 * O elemento é o da página escolhida no livro na mão; sem livro, o do Arcana; senão o primeiro liberado.
 * Dentro do próprio domínio o dono ganha {@link #INSIDE_DAMAGE} de dano nas magias e mana extra.
 */
public final class Domains
{
    public static final double MANA_SHARE = 0.6, INSIDE_DAMAGE = 0.2;
    public static final int MIN_MANA = 60, COOLDOWN = 20 * 60 * 4, INSIDE_MANA = 3;
    private static final String KEY = "magick_domain_ready";

    private Domains() {}

    public static String node(SpellElement e)
    {
        return SkillTree.elementBranch(e) + ".domain";
    }

    public static Component name(SpellElement e)
    {
        return Component.translatable("domain.magick." + e.id()).withStyle(e.textColor(), ChatFormatting.BOLD);
    }

    /** O domínio é um só por linhagem: o do elemento do Arcana do jogador. */
    public static boolean ownBloodline(Player p, @Nullable SpellElement e)
    {
        Arcana arcana = ArcanaData.get(p);
        return arcana != null && arcana.element == e;
    }

    /** Qual domínio a tecla abre agora (o da linhagem, se liberado), ou null. */
    public static @Nullable SpellElement choose(Player p)
    {
        Arcana arcana = ArcanaData.get(p);
        return arcana != null && Skills.view(p).test(node(arcana.element)) ? arcana.element : null;
    }

    private static CompoundTag data(Player p)
    {
        CompoundTag persisted = p.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        p.getPersistentData().put(Player.PERSISTED_NBT_TAG, persisted);
        return persisted;
    }

    public static @Nullable DomainEntity active(ServerPlayer p)
    {
        for (DomainEntity d : p.serverLevel().getEntities(ModEntities.DOMAIN.get(), new AABB(p.blockPosition()).inflate(64), d -> p.getUUID().equals(d.owner())))
            return d;
        return null;
    }

    public static void cast(ServerPlayer p)
    {
        SpellElement e = choose(p);
        if (e == null)
        {
            p.displayClientMessage(Component.translatable("message.magick.domain.locked").withStyle(ChatFormatting.GRAY), true);
            return;
        }
        if (active(p) != null)
            return;
        long now = p.level().getGameTime(), ready = data(p).getLong(KEY);
        if (now < ready)
        {
            p.displayClientMessage(Component.translatable("message.magick.domain.cooldown", (ready - now) / 20 + 1).withStyle(ChatFormatting.GRAY), true);
            return;
        }
        boolean paid = ManaCapability.get(p).map(m -> m.consume(Math.max(MIN_MANA, (int) (m.getMaxMana() * MANA_SHARE)))).orElse(false);
        if (!paid && !p.getAbilities().instabuild)
        {
            p.displayClientMessage(Component.translatable("message.magick.domain.mana").withStyle(ChatFormatting.GRAY), true);
            return;
        }
        DomainEntity d = ModEntities.DOMAIN.get().create(p.serverLevel());
        if (d == null)
            return;
        d.setup(p, e);
        p.serverLevel().addFreshEntity(d);
        data(p).putLong(KEY, now + COOLDOWN);
        announce(p, e);
    }

    /** "Expansão de Domínio" na tela de todo mundo por perto, com o nome do domínio. */
    private static void announce(ServerPlayer caster, SpellElement e)
    {
        ServerLevel level = caster.serverLevel();
        level.playSound(null, caster.blockPosition(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 2f, 0.6f);
        level.playSound(null, caster.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 2f, 0.5f);
        for (ServerPlayer viewer : level.players())
            if (viewer.distanceTo(caster) < 48)
            {
                viewer.connection.send(new ClientboundSetTitlesAnimationPacket(5, 40, 15));
                viewer.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("gui.magick.domain.title").withStyle(ChatFormatting.WHITE)));
                viewer.connection.send(new ClientboundSetSubtitleTextPacket(name(e)));
            }
    }

    /** Item de teste: o domínio fica pronto de novo. */
    public static void resetCooldown(Player p)
    {
        data(p).remove(KEY);
    }

    /** O domínio caiu antes da hora (o dono morreu ou saiu): metade da recarga volta. */
    static void closed(ServerPlayer p)
    {
        long now = p.level().getGameTime();
        data(p).putLong(KEY, Math.min(data(p).getLong(KEY), now + COOLDOWN / 2));
    }

    /** O dono dentro do próprio domínio: mana extra e o toque do elemento nele. */
    static void casterTick(ServerPlayer p, DomainEntity d, int t)
    {
        if (!d.inside(p))
            return;
        if (t % 20 == 0)
            ManaCapability.get(p).ifPresent(m -> m.addMana(INSIDE_MANA));
        switch (d.element())
        {
            case NATURE, LIGHT -> p.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 0, true, false));
            case AIR, LIGHTNING -> p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false));
            case EARTH -> p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false));
            case FIRE -> p.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, true, false));
            case WATER -> p.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false));
            default -> {}
        }
    }

    /** Bônus somado ao dano das magias do dono enquanto ele está dentro do próprio domínio. */
    public static double spellBonus(ServerPlayer p)
    {
        DomainEntity d = active(p);
        return d != null && d.inside(p) ? INSIDE_DAMAGE : 0;
    }
}

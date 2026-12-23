package com.yanonami.magick.devourer;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.mana.PlayerMana;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/**
 * Os mortos que o grimório de Quorvath chama: criaturas comuns (do jogo ou do mod) que voltam por um minuto para
 * proteger o dono. Nunca ficam salvas no mundo, não soltam nada e nunca miram o dono nem umas nas outras.
 */
public final class Servants
{
    public static final int MAX = 5, LIFE = 1200, BOSS_COST = 150, BOSS_COOLDOWN = 3600, REACH = 8;
    static final String TAG = "magick_servant";
    private static final TagKey<EntityType<?>> MINI_BOSSES = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Magick.MODID, "mini_bosses"));

    public enum Result { SUMMONED, FAR, UNKNOWN, FULL, MANA, COOLDOWN }

    record Servant(Mob mob, UUID owner, long until) {}

    private static final List<Servant> ACTIVE = new ArrayList<>();

    private Servants() {}

    public static boolean boss(EntityType<?> type)
    {
        return type.is(MINI_BOSSES) || type == EntityType.WITHER || type == EntityType.WARDEN || type == EntityType.ELDER_GUARDIAN;
    }

    /** Mana para chamar a criatura: a vida máxima dela (10 a 120); chefes custam {@link #BOSS_COST}. */
    public static int cost(EntityType<?> type, float maxHealth)
    {
        return boss(type) ? BOSS_COST : Mth.clamp(10 + Math.round(maxHealth), 10, 120);
    }

    /** O que pode entrar no livro: mobs comuns; nunca patronos, o dragão, nem os chefes que têm arena própria. */
    public static boolean recordable(LivingEntity dead)
    {
        EntityType<?> t = dead.getType();
        return dead instanceof Mob && !(dead instanceof PatronEntity) && owner(dead) == null && t != EntityType.ENDER_DRAGON
                && t != ModEntities.VELMORATH.get() && t != ModEntities.POMPOM.get();
    }

    public static @Nullable UUID owner(Entity e)
    {
        for (Servant s : ACTIVE)
            if (s.mob == e)
                return s.owner;
        return null;
    }

    public static int count(UUID owner)
    {
        int n = 0;
        for (Servant s : ACTIVE)
            if (s.owner.equals(owner))
                n++;
        return n;
    }

    /** Nunca atacar: o dono, os outros mortos dele, nem os bichos dele. */
    static boolean friendly(@Nullable Entity target, UUID owner)
    {
        if (target == null)
            return false;
        return target.getUUID().equals(owner) || owner.equals(owner(target))
                || target instanceof OwnableEntity o && owner.equals(o.getOwnerUUID());
    }

    /** O dono, perto do próprio livro aberto no chão, chama a criatura "id". */
    public static Result summon(ServerPlayer player, QuorvathEntity book, ResourceLocation id)
    {
        if (book.mode() != QuorvathEntity.BOOK || !player.getUUID().equals(book.ownerId()) || player.distanceToSqr(book) > REACH * REACH)
            return Result.FAR;
        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(id);
        if (type == null || !QuorvathData.knows(player, id))
            return Result.UNKNOWN;
        ServerLevel level = player.serverLevel();
        if (count(player.getUUID()) >= MAX)
            return Result.FULL;
        long now = level.getGameTime();
        if (QuorvathData.readyAt(player, id) > now)
            return Result.COOLDOWN;
        if (!(type.create(level) instanceof Mob mob))
            return Result.UNKNOWN;
        PlayerMana mana = ManaCapability.get(player).orElse(null);
        int price = cost(type, mob.getMaxHealth());
        if (!player.getAbilities().instabuild && (mana == null || !mana.consume(price)))
        {
            mob.discard();
            return Result.MANA;
        }
        if (boss(type))
            QuorvathData.setReadyAt(player, id, now + BOSS_COOLDOWN);
        double a = level.random.nextDouble() * Math.PI * 2;
        Vec3 at = book.position().add(Math.cos(a) * 2, 0, Math.sin(a) * 2);
        mob.moveTo(at.x, at.y, at.z, (float) Math.toDegrees(a) + 90, 0);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(mob.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
        mob.setPersistenceRequired();
        mob.getPersistentData().putBoolean(TAG, true);
        // Mortos não queimam ao sol.
        mob.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, LIFE + 20, 0, false, false));
        ACTIVE.add(new Servant(mob, player.getUUID(), now + LIFE));
        level.addFreshEntity(mob);
        level.sendParticles(ParticleTypes.SCULK_SOUL, at.x, at.y + 0.5, at.z, 30, 0.4, 0.6, 0.4, 0.05);
        level.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y + 0.2, at.z, 40, 0.6, 0.1, 0.6, 0.05);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.SCULK_SHRIEKER_SHRIEK, SoundSource.PLAYERS, 0.8f, 0.6f);
        return Result.SUMMONED;
    }

    /** Chamado no fim de cada tick do servidor. */
    static void tick(MinecraftServer server)
    {
        for (Iterator<Servant> it = ACTIVE.iterator(); it.hasNext(); )
        {
            Servant s = it.next();
            Mob mob = s.mob;
            if (mob.isRemoved() || !mob.isAlive())
            {
                it.remove();
                continue;
            }
            ServerPlayer owner = server.getPlayerList().getPlayer(s.owner);
            ServerLevel level = (ServerLevel) mob.level();
            if (owner == null || owner.level() != level || level.getGameTime() > s.until)
            {
                level.sendParticles(ParticleTypes.SOUL, mob.getX(), mob.getY() + mob.getBbHeight() / 2, mob.getZ(), 20, 0.3, 0.5, 0.3, 0.04);
                level.playSound(null, mob.getX(), mob.getY(), mob.getZ(), SoundEvents.SOUL_ESCAPE, SoundSource.HOSTILE, 1f, 0.7f);
                mob.discard();
                it.remove();
                continue;
            }
            if (mob.tickCount % 5 == 0)
                level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, mob.getX(), mob.getY() + mob.getBbHeight() * 0.6, mob.getZ(), 1, 0.25, 0.3, 0.25, 0.01);
            if (mob.tickCount % 10 == 0)
                guard(mob, owner);
        }
    }

    private static void guard(Mob mob, ServerPlayer owner)
    {
        LivingEntity target = mob.getTarget();
        if (target == null || !target.isAlive() || friendly(target, owner.getUUID()))
        {
            target = pick(mob, owner);
            mob.setTarget(target);
        }
        if (target == null)
        {
            double d = mob.distanceToSqr(owner);
            if (d > 24 * 24)
                mob.teleportTo(owner.getX(), owner.getY(), owner.getZ());
            else if (d > 6 * 6)
                mob.getNavigation().moveTo(owner, 1.2);
            return;
        }
        // Bichos sem ataque próprio (vacas, aldeões...) correm até o alvo e mordem.
        if (!mob.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
        {
            mob.getNavigation().moveTo(target, 1.3);
            if (mob.distanceToSqr(target) < 2.5 * 2.5)
                target.hurt(mob.damageSources().mobAttack(mob), 2 + mob.getMaxHealth() * 0.15f);
        }
    }

    private static @Nullable LivingEntity pick(Mob mob, ServerPlayer owner)
    {
        for (LivingEntity c : new LivingEntity[] {owner.getLastHurtByMob(), owner.getLastHurtMob()})
            if (c != null && c.isAlive() && c.level() == mob.level() && !friendly(c, owner.getUUID()) && c.distanceToSqr(owner) < 24 * 24)
                return c;
        LivingEntity best = null;
        double bestD = 14 * 14;
        for (LivingEntity c : mob.level().getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(14), c -> c instanceof Enemy && c.isAlive()))
        {
            double d = c.distanceToSqr(owner);
            if (d < bestD && !friendly(c, owner.getUUID()))
            {
                best = c;
                bestD = d;
            }
        }
        return best;
    }
}

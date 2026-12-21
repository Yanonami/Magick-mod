package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;

/**
 * Revoada de Kaw'thruun: corvos espectrais de olhos acesos saem de uma fenda no céu e giram num
 * redemoinho em volta do ponto mirado ({@link #SWIRL}); em {@link #SPLIT} se dividem em bandos, um
 * em volta de cada inimigo (até {@link #MAX}), bicando e cegando; em {@link #DIVE} sobem todos e
 * mergulham juntos atravessando os alvos.
 */
public class KawthruunFlockEntity extends ForbiddenEffectEntity
{
    public static final int SWIRL = 6, SPLIT = 30, DIVE = 64, IMPACT = 74, LIFE = 92, MAX = 6, CROWS = 36;
    public static final float RADIUS = 9f;
    private static final float PECK = 1f, DIVE_DAMAGE = 14f;
    private static final EntityDataAccessor<Integer>[] TARGETS = ForbiddenTargets.define(KawthruunFlockEntity.class, MAX);
    /** Onde cada alvo estava (só no cliente, para o mergulho). */
    public final Vec3[] lastAt = new Vec3[MAX];

    public KawthruunFlockEntity(EntityType<? extends KawthruunFlockEntity> type, Level level)
    {
        super(type, level);
    }

    public KawthruunFlockEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.KAWTHRUUN_FLOCK.get(), level);
        setup(owner, at);
    }

    @Override
    protected void defineSynchedData()
    {
        for (EntityDataAccessor<Integer> t : TARGETS)
            entityData.define(t, -1);
    }

    public @Nullable LivingEntity target(int i)
    {
        return ForbiddenTargets.get(this, TARGETS[i]);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Vec3 c = position();
        Entity owner = owner(server);
        if (tickCount == 1)
        {
            playSound(SoundEvents.PHANTOM_AMBIENT, 3f, 0.5f);
            playSound(SoundEvents.ELYTRA_FLYING, 2f, 0.6f);
        }
        if (tickCount < SPLIT && tickCount % 5 == 0)
            playSound(SoundEvents.PARROT_IMITATE_PHANTOM, 2f, 0.4f);
        if (tickCount < SPLIT)
            for (LivingEntity e : foes(server, c, RADIUS, 6))
            {
                // O redemoinho de asas empurra girando.
                Vec3 rel = e.position().subtract(c);
                Vec3 side = new Vec3(-rel.z, 0, rel.x).normalize().scale(0.12);
                e.setDeltaMovement(e.getDeltaMovement().multiply(0.5, 1, 0.5).add(side));
                e.hurtMarked = true;
            }
        if (tickCount == SPLIT - 2)
        {
            List<LivingEntity> foes = foes(server, c, RADIUS + 2, 6);
            foes.sort(Comparator.comparingDouble(e -> e.distanceToSqr(c)));
            for (int i = 0; i < MAX; i++)
                entityData.set(TARGETS[i], i < foes.size() ? foes.get(i).getId() : -1);
            playSound(SoundEvents.PHANTOM_SWOOP, 3f, 0.6f);
        }
        if (tickCount >= SPLIT && tickCount < DIVE)
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = target(i);
                if (e == null)
                    continue;
                e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, false, false));
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 2, false, false));
                if (tickCount % 5 == i % 5)
                {
                    e.invulnerableTime = 0;
                    e.hurt(damageSources().indirectMagic(this, owner), PECK);
                    server.sendParticles(ParticleTypes.CRIT, e.getX(), e.getY() + e.getBbHeight() * 0.7, e.getZ(), 4, 0.3, 0.3, 0.3, 0.1);
                    if (random.nextInt(3) == 0)
                        e.playSound(SoundEvents.PHANTOM_BITE, 1f, 1.2f);
                }
            }
        if (tickCount == DIVE)
            playSound(SoundEvents.PHANTOM_SWOOP, 3f, 0.4f);
        if (tickCount == IMPACT)
        {
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = target(i);
                if (e == null)
                    continue;
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), DIVE_DAMAGE);
                e.setDeltaMovement(0, -0.6, 0);
                e.hurtMarked = true;
                server.sendParticles(ParticleTypes.SQUID_INK, e.getX(), e.getY() + 1, e.getZ(), 25, 0.4, 0.6, 0.4, 0.1);
                SpellFx.impact(server, SpellElement.AIR, e.position().add(0, 1, 0), 1.2f);
            }
            playSound(SoundEvents.PHANTOM_DEATH, 3f, 0.4f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 1.2f);
        }
    }
}

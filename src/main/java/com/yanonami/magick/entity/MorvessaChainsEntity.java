package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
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
import org.joml.Vector3f;

import java.util.Comparator;
import java.util.List;

/**
 * Cem Correntes de Morvessa: um poço de sangue se abre no ponto mirado ({@link #POOL}) e a própria
 * Morvessa, espectral, sobe dele de braços abertos ({@link #RISE}). Cada uma das seis mãos atira uma
 * corrente num inimigo ({@link #GRAB}); as correntes puxam a vida deles até o coração dela, que
 * bate mais forte e manda a vida para quem lançou. Em {@link #CLENCH} ela fecha as mãos: os presos
 * são arrancados para o poço, e ela afunda com eles numa coluna de almas.
 */
public class MorvessaChainsEntity extends ForbiddenEffectEntity
{
    public static final int POOL = 14, RISE = 34, GRAB = 38, CLENCH = 92, SINK = 100, LIFE = 120, MAX = 6;
    public static final float RADIUS = 10f, PIT = 4f;
    private static final float DRAIN = 2f, CLENCH_DAMAGE = 14f;
    @SuppressWarnings("unchecked")
    private static final EntityDataAccessor<Integer>[] TARGETS = new EntityDataAccessor[MAX];

    static
    {
        for (int i = 0; i < MAX; i++)
            TARGETS[i] = SynchedEntityData.defineId(MorvessaChainsEntity.class, EntityDataSerializers.INT);
    }

    public MorvessaChainsEntity(EntityType<? extends MorvessaChainsEntity> type, Level level)
    {
        super(type, level);
    }

    public MorvessaChainsEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.MORVESSA_CHAINS.get(), level);
        setup(owner, at);
    }

    @Override
    protected void defineSynchedData()
    {
        for (EntityDataAccessor<Integer> t : TARGETS)
            entityData.define(t, -1);
    }

    /** O alvo da corrente i (no cliente, o sincronizado). */
    public @Nullable LivingEntity target(int i)
    {
        int id = entityData.get(TARGETS[i]);
        return id >= 0 && level().getEntity(id) instanceof LivingEntity le && le.isAlive() ? le : null;
    }

    /** Altura de Morvessa: sobe do poço, flutua, e afunda de volta no fim. */
    public static float rise(float age)
    {
        if (age < POOL)
            return -9f;
        if (age < RISE)
        {
            float t = (age - POOL) / (RISE - POOL);
            return -9f + 9f * (1 - (1 - t) * (1 - t) * (1 - t));
        }
        if (age < SINK)
            return (float) Math.sin(age * 0.06f) * 0.3f;
        float t = Math.min(1f, (age - SINK) / (LIFE - SINK - 4));
        return -10f * t * t;
    }

    /** Quanto o poço está aberto (0..1). */
    public static float pool(float age)
    {
        return Math.min(1f, age / POOL) * (1f - Math.max(0f, Math.min(1f, (age - LIFE + 10) / 10f)));
    }

    /** Quanto a corrente i já chegou ao alvo (0..1); recolhe na mordida final. */
    public static float reach(int i, float age)
    {
        float out = Math.max(0f, Math.min(1f, (age - GRAB - i * 1.5f) / 5f));
        return out * (1f - Math.max(0f, Math.min(1f, (age - CLENCH - 4) / 6f)));
    }

    /** Quanto as mãos estão fechadas (0..1): agarram ao lançar e apertam no fim. */
    public static float clench(float age)
    {
        if (age < CLENCH - 4)
            return 0f;
        return Math.min(1f, (age - CLENCH + 4) / 4f);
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
        var blood = new DustParticleOptions(new Vector3f(0.7f, 0.05f, 0.1f), 2f);
        if (tickCount < RISE)
        {
            server.sendParticles(blood, c.x, c.y + 0.1, c.z, 12, PIT * 0.5 * pool(tickCount), 0.05, PIT * 0.5 * pool(tickCount), 0);
            if (tickCount % 10 == 0)
                playSound(SoundEvents.WARDEN_HEARTBEAT, 3f, 0.4f);
        }
        if (tickCount == POOL)
        {
            playSound(SoundEvents.WITHER_SPAWN, 1.5f, 0.6f);
            playSound(SoundEvents.SOUL_ESCAPE, 3f, 0.5f);
        }
        if (tickCount == GRAB - 2)
        {
            List<LivingEntity> foes = foes(server, c, RADIUS, 6);
            foes.sort(Comparator.comparingDouble(e -> e.distanceToSqr(c)));
            for (int i = 0; i < MAX; i++)
                entityData.set(TARGETS[i], i < foes.size() ? foes.get(i).getId() : -1);
            playSound(SoundEvents.CHAIN_PLACE, 3f, 0.4f);
            playSound(SoundEvents.WITHER_SHOOT, 2f, 0.5f);
        }
        if (tickCount >= GRAB && tickCount < CLENCH)
        {
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = target(i);
                if (e == null)
                    continue;
                // Preso: arrastado devagar para o poço, um pouco suspenso.
                Vec3 to = c.subtract(e.position()).multiply(1, 0, 1);
                double dist = to.length();
                Vec3 pull = dist > PIT + 1 ? to.normalize().scale(0.06) : Vec3.ZERO;
                e.setDeltaMovement(pull.x, e.getY() < c.y + 1.2 ? 0.08 : -0.02, pull.z);
                e.hurtMarked = true;
                e.fallDistance = 0;
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 5, false, false));
                if (tickCount % 10 == 0)
                {
                    e.invulnerableTime = 0;
                    e.hurt(damageSources().indirectMagic(this, owner), DRAIN);
                    if (owner instanceof LivingEntity lo)
                        lo.heal(1f);
                    e.playSound(SoundEvents.CHAIN_HIT, 1f, 0.5f);
                    server.sendParticles(blood, e.getX(), e.getY() + e.getBbHeight() * 0.6, e.getZ(), 8, 0.2, 0.2, 0.2, 0);
                }
            }
            if (tickCount % 20 == 0)
                playSound(SoundEvents.WARDEN_HEARTBEAT, 3f, 0.5f);
            // A vida que ela junta no coração escorre para quem lançou.
            if (owner != null && tickCount % 3 == 0)
            {
                Vec3 heart = c.add(0, 5.5 + rise(tickCount), 0), dest = owner.position().add(0, 1, 0);
                double f = (tickCount % 24) / 24.0;
                Vec3 p = heart.lerp(dest, f).add(0, Math.sin(f * Math.PI) * 2, 0);
                server.sendParticles(blood, p.x, p.y, p.z, 3, 0.1, 0.1, 0.1, 0);
            }
        }
        if (tickCount == CLENCH)
        {
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = target(i);
                if (e == null)
                    continue;
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), CLENCH_DAMAGE);
                e.addEffect(new MobEffectInstance(MobEffects.WITHER, 120, 1));
                Vec3 in = c.subtract(e.position()).multiply(1, 0, 1).scale(0.25);
                e.setDeltaMovement(in.x, -1.2, in.z);
                e.hurtMarked = true;
                server.sendParticles(ParticleTypes.SOUL, e.getX(), e.getY() + 1, e.getZ(), 20, 0.3, 0.6, 0.3, 0.05);
            }
            playSound(SoundEvents.CHAIN_BREAK, 3f, 0.3f);
            playSound(SoundEvents.WITHER_HURT, 2.5f, 0.4f);
            SpellFx.impact(server, SpellElement.DEATH, c.add(0, 0.5, 0), 2.5f);
        }
        if (tickCount >= SINK && tickCount < SINK + 14)
        {
            server.sendParticles(ParticleTypes.SOUL, c.x, c.y + 0.5, c.z, 10, PIT * 0.3, 2, PIT * 0.3, 0.12);
            server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, c.x, c.y + 0.5, c.z, 6, PIT * 0.3, 0.5, PIT * 0.3, 0.1);
            if (tickCount == SINK)
                playSound(SoundEvents.SOUL_ESCAPE, 3f, 0.3f);
        }
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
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

import java.util.List;

/**
 * Lágrimas de Aurael: a máscara chorosa do serafim caído surge no céu sobre o ponto mirado, com as
 * asas em volta ({@link #APPEAR}); de {@link #WEEP} a {@link #STOP} cada lágrima cai como um raio de
 * luz sobre um inimigo (queima e cega); em {@link #FALL} a auréola rachada se solta e despenca, e
 * explode no chão em {@link #CRASH}.
 */
public class AuraelTearsEntity extends ForbiddenEffectEntity
{
    public static final int APPEAR = 16, WEEP = 20, STOP = 62, FALL = 64, CRASH = 72, LIFE = 96;
    public static final float RADIUS = 9f, HEIGHT = 13f;
    private static final float TEAR = 4f, BLAST = 14f;
    /** Última lágrima: posição do impacto (relativa) e o tick em que caiu. */
    private static final EntityDataAccessor<Float> TEAR_X = SynchedEntityData.defineId(AuraelTearsEntity.class, EntityDataSerializers.FLOAT),
            TEAR_Y = SynchedEntityData.defineId(AuraelTearsEntity.class, EntityDataSerializers.FLOAT),
            TEAR_Z = SynchedEntityData.defineId(AuraelTearsEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> TEAR_TICK = SynchedEntityData.defineId(AuraelTearsEntity.class, EntityDataSerializers.INT),
            TEAR_EYE = SynchedEntityData.defineId(AuraelTearsEntity.class, EntityDataSerializers.INT);

    public AuraelTearsEntity(EntityType<? extends AuraelTearsEntity> type, Level level)
    {
        super(type, level);
    }

    public AuraelTearsEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.AURAEL_TEARS.get(), level);
        setup(owner, at);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(TEAR_X, 0f);
        entityData.define(TEAR_Y, 0f);
        entityData.define(TEAR_Z, 0f);
        entityData.define(TEAR_TICK, -100);
        entityData.define(TEAR_EYE, 0);
    }

    public Vec3 tear()
    {
        return new Vec3(entityData.get(TEAR_X), entityData.get(TEAR_Y), entityData.get(TEAR_Z));
    }

    public int tearTick()
    {
        return entityData.get(TEAR_TICK);
    }

    public int tearEye()
    {
        return entityData.get(TEAR_EYE);
    }

    /** Quanto a máscara está visível (0..1). */
    public static float appear(float age)
    {
        return Math.min(1f, age / APPEAR) * (1f - Math.max(0f, Math.min(1f, (age - CRASH - 4) / 16f)));
    }

    /** Altura da auréola: presa na máscara até cair, despenca até o chão. */
    public static float halo(float age)
    {
        if (age < FALL)
            return HEIGHT + 2.5f;
        float t = Math.min(1f, (age - FALL) / (CRASH - FALL));
        return (HEIGHT + 2.5f) * (1 - t * t);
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
            playSound(SoundEvents.BEACON_ACTIVATE, 3f, 1.4f);
        if (tickCount == APPEAR)
            playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 3f, 0.5f);
        if (tickCount >= WEEP && tickCount < STOP && tickCount % 4 == 0)
        {
            List<LivingEntity> foes = foes(server, c, RADIUS, 6);
            Vec3 hit;
            if (!foes.isEmpty())
            {
                LivingEntity e = foes.get(random.nextInt(foes.size()));
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), TEAR);
                e.setSecondsOnFire(3);
                e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0));
                hit = e.position();
            }
            else
            {
                double a = random.nextDouble() * Math.PI * 2, r = random.nextDouble() * RADIUS;
                hit = c.add(Math.cos(a) * r, 0, Math.sin(a) * r);
            }
            Vec3 rel = hit.subtract(c);
            entityData.set(TEAR_X, (float) rel.x);
            entityData.set(TEAR_Y, (float) rel.y);
            entityData.set(TEAR_Z, (float) rel.z);
            entityData.set(TEAR_EYE, (tickCount / 4) % 2);
            entityData.set(TEAR_TICK, tickCount);
            server.sendParticles(ParticleTypes.END_ROD, hit.x, hit.y + 0.3, hit.z, 12, 0.3, 0.2, 0.3, 0.1);
            server.sendParticles(SpellFx.mote(SpellElement.LIGHT, 1.4f), hit.x, hit.y + 0.5, hit.z, 6, 0.3, 0.3, 0.3, 0.05);
            playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 1.6f);
        }
        if (tickCount == FALL)
            playSound(SoundEvents.BELL_RESONATE, 3f, 0.5f);
        if (tickCount == CRASH)
        {
            for (LivingEntity e : foes(server, c, RADIUS + 2, 6))
            {
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), BLAST);
                e.setSecondsOnFire(5);
                Vec3 push = e.position().subtract(c).multiply(1, 0, 1).normalize().scale(1.1);
                e.setDeltaMovement(push.x, 0.6, push.z);
                e.hurtMarked = true;
            }
            playSound(SoundEvents.BELL_BLOCK, 3f, 0.4f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2.5f, 0.8f);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, RADIUS + 4), c.x, c.y + 0.1, c.z, 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.END_ROD, c.x, c.y + 1, c.z, 120, 3, 1.5, 3, 0.4);
            SpellFx.impact(server, SpellElement.LIGHT, c.add(0, 1, 0), 2.5f);
        }
    }
}

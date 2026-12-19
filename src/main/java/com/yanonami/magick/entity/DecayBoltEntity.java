package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Projétil do feitiço Decadência: uma bola de tinta preta e fumaça, sem gravidade.
 * Ao atingir uma criatura, envolve o alvo numa nuvem preta e aplica Lentidão, Decomposição (Wither)
 * e o efeito Decadência (espiral preta em volta do alvo e lentidão extra).
 */
public class DecayBoltEntity extends ThrowableProjectile
{
    private static final int MAX_LIFE = 60;
    private static final float IMPACT_DAMAGE = 3f;
    private static final int SLOWNESS_TICKS = 120;
    private static final int SLOWNESS_LEVEL = 2;   // Lentidão III
    private static final int DECAY_TICKS = 100;
    private static final int DECAY_LEVEL = 1;      // Decomposição II

    public DecayBoltEntity(EntityType<? extends DecayBoltEntity> type, Level level)
    {
        super(type, level);
    }

    public DecayBoltEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.DECAY_BOLT.get(), owner, level);
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected float getGravity()
    {
        return 0f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            // Rastro padrão das magias (energia verde-tóxica) com a tinta preta da Morte por cima.
            SpellFx.trail(level(), SpellElement.DEATH, position(), random);
            for (int i = 0; i < 2; i++)
                level().addParticle(ParticleTypes.SQUID_INK, getX() + (random.nextDouble() - 0.5) * 0.3,
                        getY() + (random.nextDouble() - 0.5) * 0.3, getZ() + (random.nextDouble() - 0.5) * 0.3,
                        0, 0, 0);
            if (tickCount % 2 == 0)
                level().addParticle(ParticleTypes.LARGE_SMOKE, getX(), getY(), getZ(), 0, 0, 0);
        }
        else if (tickCount > MAX_LIFE)
        {
            discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        Entity target = result.getEntity();
        if (level().isClientSide || !(target instanceof LivingEntity living))
            return;
        Entity owner = getOwner();
        living.hurt(damageSources().indirectMagic(this, owner), IMPACT_DAMAGE);
        living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, SLOWNESS_TICKS, SLOWNESS_LEVEL), owner);
        living.addEffect(new MobEffectInstance(MobEffects.WITHER, DECAY_TICKS, DECAY_LEVEL), owner);
        // Efeito próprio: mais lentidão e a espiral de magia preta em volta do alvo enquanto durar.
        living.addEffect(new MobEffectInstance(ModEffects.DECAY.get(), DECAY_TICKS, 0), owner);

        // Nuvem preta envolvendo o alvo.
        if (level() instanceof ServerLevel server)
        {
            double w = living.getBbWidth() * 0.6;
            double h = living.getBbHeight() * 0.5;
            server.sendParticles(ParticleTypes.SQUID_INK, living.getX(), living.getY() + h, living.getZ(),
                    60, w, h, w, 0.02);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, living.getX(), living.getY() + h, living.getZ(),
                    20, w, h, w, 0.01);
            SpellFx.impact(server, SpellElement.DEATH, living.getBoundingBox().getCenter(), 0.9f);
        }
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide)
        {
            if (level() instanceof ServerLevel server)
            {
                server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY(), getZ(), 15, 0.2, 0.2, 0.2, 0.05);
                SpellFx.impact(server, SpellElement.DEATH, position(), 0.6f);
            }
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.SQUID_SQUIRT, SoundSource.PLAYERS, 1f, 0.6f);
            discard();
        }
    }
}

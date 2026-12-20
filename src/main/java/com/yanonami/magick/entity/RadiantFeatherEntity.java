package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Pena Radiante: uma pena de luz atirada das asas da Revoada de Penas. Voa reto e vira devagar para
 * o inimigo mais próximo à frente; ao acertar fere e deixa o alvo brilhando (visível através de paredes).
 */
public class RadiantFeatherEntity extends ThrowableProjectile
{
    private static final float DAMAGE = 4.5f;

    public RadiantFeatherEntity(EntityType<? extends RadiantFeatherEntity> type, Level level)
    {
        super(type, level);
    }

    public RadiantFeatherEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.RADIANT_FEATHER.get(), owner, level);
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
        if (isRemoved())
            return;
        if (level().isClientSide)
        {
            if (random.nextInt(2) == 0)
                level().addParticle(SpellFx.mote(SpellElement.LIGHT, 0.7f), getX(), getY(), getZ(), 0, 0, 0);
            return;
        }
        if (tickCount > 50)
        {
            discard();
            return;
        }
        // Persegue de leve o inimigo mais próximo à frente.
        Vec3 v = getDeltaMovement();
        Entity owner = getOwner();
        LivingEntity best = null;
        double bd = 14 * 14;
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(14),
                e -> e.isAlive() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && (p.isCreative() || p == owner))))
        {
            Vec3 to = e.getBoundingBox().getCenter().subtract(position());
            double d = to.lengthSqr();
            if (d < bd && to.normalize().dot(v.normalize()) > 0.5)
            {
                bd = d;
                best = e;
            }
        }
        if (best != null)
        {
            Vec3 aim = best.getBoundingBox().getCenter().subtract(position()).normalize();
            setDeltaMovement(v.normalize().lerp(aim, 0.18).normalize().scale(v.length()));
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        if (level().isClientSide)
            return;
        Entity target = result.getEntity();
        target.hurt(damageSources().indirectMagic(this, getOwner()), DAMAGE);
        if (target instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0));
        burst(result.getLocation());
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide && result.getType() == HitResult.Type.BLOCK)
            burst(result.getLocation());
    }

    private void burst(Vec3 at)
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(SpellFx.spark(SpellElement.LIGHT, true, 1f), at.x, at.y, at.z, 6, 0.15, 0.15, 0.15, 0.08);
            server.sendParticles(ParticleTypes.END_ROD, at.x, at.y, at.z, 5, 0.1, 0.1, 0.1, 0.05);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.AMETHYST_BLOCK_HIT, net.minecraft.sounds.SoundSource.PLAYERS, 0.8f, 1.6f);
        }
        discard();
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Bolota de tinta do Cavaleiro Nanquim: onde cai, pinta o chão com uma poça grudenta (lentidão e cegueira). */
public class InkGlobEntity extends ThrowableItemProjectile
{
    public InkGlobEntity(EntityType<? extends InkGlobEntity> type, Level level)
    {
        super(type, level);
    }

    public InkGlobEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.INK_GLOB.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.INK_SAC;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide && random.nextInt(2) == 0)
            level().addParticle(ParticleTypes.SQUID_INK, getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        Entity owner = getOwner();
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity victim && !InkKnightEntity.isInkKin(victim))
            victim.hurt(damageSources().mobProjectile(this, owner instanceof LivingEntity living ? living : null), 3f);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return !InkKnightEntity.isInkKin(entity) && super.canHitEntity(entity);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level().isClientSide)
            return;
        puddle(level(), result.getLocation(), getOwner() instanceof LivingEntity owner ? owner : null, 2.5f, 120, true);
        discard();
    }

    /** Poça de tinta grudenta no chão: deixa lento (e cego, se for das grandes). */
    public static void puddle(Level level, Vec3 at, LivingEntity owner, float radius, int duration, boolean blind)
    {
        AreaEffectCloud cloud = new AreaEffectCloud(level, at.x, at.y, at.z);
        if (owner != null)
            cloud.setOwner(owner);
        cloud.setParticle(ParticleTypes.SQUID_INK);
        cloud.setRadius(radius);
        cloud.setDuration(duration);
        cloud.setWaitTime(0);
        cloud.setRadiusPerTick(-radius / duration / 2f);
        cloud.setFixedColor(0x141A2E);
        cloud.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 2));
        if (blind)
            cloud.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0));
        level.addFreshEntity(cloud);
        if (level instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y + 0.2, at.z, (int) (radius * 8), radius * 0.4, 0.1, radius * 0.4, 0.05);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.SLIME_SQUISH, SoundSource.HOSTILE, 0.8f, 0.6f);
        }
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** Bolha d'água do Patrono da Água: estoura no alvo, fere e deixa lento; atravessa a água sem perder força. */
public class PatronBubbleEntity extends ThrowableItemProjectile
{
    private float damage = 6f;

    public PatronBubbleEntity(EntityType<? extends PatronBubbleEntity> type, Level level)
    {
        super(type, level);
    }

    public PatronBubbleEntity(Level level, LivingEntity owner, float damage)
    {
        super(ModEntities.PATRON_BUBBLE.get(), owner, level);
        this.damage = damage;
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.HEART_OF_THE_SEA;
    }

    @Override
    protected float getGravity()
    {
        return 0f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (isInWater())
            setDeltaMovement(getDeltaMovement().scale(1.0 / 0.8));                               // a água não a freia
        if (level().isClientSide)
        {
            level().addParticle(ParticleTypes.BUBBLE, getX(), getY() + 0.1, getZ(), 0, 0, 0);
            level().addParticle(ParticleTypes.SPLASH, getX(), getY() + 0.1, getZ(), 0, 0, 0);
        }
        else if (tickCount > 80)
            discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        Entity owner = getOwner();
        if (owner != null && (entity == owner || owner.isAlliedTo(entity)))
            return false;
        if (owner instanceof PatronEntity patron && patron.isBonded() && entity instanceof LivingEntity living && !patron.canHarmTarget(living))
            return false;
        return super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        Entity e = result.getEntity();
        Entity owner = getOwner();
        e.hurt(damageSources().mobProjectile(this, owner instanceof LivingEntity l ? l : null), damage);
        e.clearFire();
        if (e instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), owner);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.SPLASH, getX(), getY(), getZ(), 30, 0.4, 0.3, 0.4, 0.1);
            server.sendParticles(ParticleTypes.BUBBLE_POP, getX(), getY(), getZ(), 12, 0.3, 0.3, 0.3, 0.05);
            playSound(SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, 1.5f, 0.8f);
            playSound(SoundEvents.GENERIC_SPLASH, 0.8f, 1.2f);
            discard();
        }
    }
}

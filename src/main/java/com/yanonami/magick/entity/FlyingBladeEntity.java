package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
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

/** Espada arremessada pelo Penitente das Lâminas: voa reta, corta e pesa (Lentidão). */
public class FlyingBladeEntity extends ThrowableItemProjectile
{
    public FlyingBladeEntity(EntityType<? extends FlyingBladeEntity> type, Level level)
    {
        super(type, level);
    }

    public FlyingBladeEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.FLYING_BLADE.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.IRON_SWORD;
    }

    @Override
    protected float getGravity()
    {
        return 0.005f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (tickCount > 60 && !level().isClientSide)
            discard();
        if (level().isClientSide && tickCount % 2 == 0)
            level().addParticle(ParticleTypes.CRIT, getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return !(entity instanceof BladePenitentEntity) && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity victim)
        {
            victim.hurt(damageSources().mobProjectile(this, getOwner() instanceof LivingEntity living ? living : null), 5f);
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), getOwner());
        }
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level().isClientSide)
            return;
        playSound(SoundEvents.TRIDENT_HIT_GROUND, 1f, 1.3f);
        discard();
    }
}

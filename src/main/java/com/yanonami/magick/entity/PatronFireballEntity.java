package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** Bola de fogo do rabo do Patrono do Fogo: queima quem acerta, sem pôr fogo nos blocos. */
public class PatronFireballEntity extends ThrowableItemProjectile
{
    private float damage = 6f;

    public PatronFireballEntity(EntityType<? extends PatronFireballEntity> type, Level level)
    {
        super(type, level);
    }

    public PatronFireballEntity(Level level, LivingEntity owner, float damage)
    {
        super(ModEntities.PATRON_FIREBALL.get(), owner, level);
        this.damage = damage;
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.FIRE_CHARGE;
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
        if (level().isClientSide)
        {
            level().addParticle(ParticleTypes.FLAME, getX(), getY() + 0.1, getZ(), 0, 0, 0);
            level().addParticle(ParticleTypes.SMOKE, getX(), getY() + 0.1, getZ(), 0, 0, 0);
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
        e.setSecondsOnFire(5);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.FLAME, getX(), getY(), getZ(), 20, 0.3, 0.3, 0.3, 0.05);
            server.sendParticles(ParticleTypes.LAVA, getX(), getY(), getZ(), 3, 0.2, 0.2, 0.2, 0);
            playSound(SoundEvents.FIRECHARGE_USE, 1f, 1.2f);
            discard();
        }
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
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

/** Semente venenosa cuspida pela Dríade Carnívora: dano pequeno e Veneno. */
public class PoisonSeedEntity extends ThrowableItemProjectile
{
    public PoisonSeedEntity(EntityType<? extends PoisonSeedEntity> type, Level level)
    {
        super(type, level);
    }

    public PoisonSeedEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.POISON_SEED.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.BEETROOT_SEEDS;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide && random.nextInt(2) == 0)
            level().addParticle(SpellFx.mote(SpellElement.NATURE, 0.5f), getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        Entity owner = getOwner();
        return (owner == null || entity.getType() != owner.getType()) && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        Entity owner = getOwner();
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity victim
                && victim.hurt(damageSources().mobProjectile(this, owner instanceof LivingEntity living ? living : null), 2f))
            victim.addEffect(new MobEffectInstance(MobEffects.POISON, 70, 0), owner);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.ITEM_SLIME, getX(), getY(), getZ(), 5, 0.1, 0.1, 0.1, 0.05);
            discard();
        }
    }
}

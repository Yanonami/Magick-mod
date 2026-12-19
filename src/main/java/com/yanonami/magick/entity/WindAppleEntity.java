package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Maçã do Bobo Maçã: estoura num sopro de vento que empurra todo mundo em volta (sem quebrar blocos). */
public class WindAppleEntity extends ThrowableItemProjectile
{
    public WindAppleEntity(EntityType<? extends WindAppleEntity> type, Level level)
    {
        super(type, level);
    }

    public WindAppleEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.WIND_APPLE.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.APPLE;
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return !(entity instanceof AppleJesterEntity) && super.canHitEntity(entity);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level().isClientSide)
            return;
        Vec3 at = result.getLocation();
        playSound(SoundEvents.SLIME_SQUISH, 1.2f, 1.4f);
        playSound(SoundEvents.PHANTOM_FLAP, 1.2f, 1.6f);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.APPLE)), at.x, at.y + 0.2, at.z, 12, 0.2, 0.2, 0.2, 0.15);
            server.sendParticles(SpellFx.shockwave(SpellElement.AIR, false, 1.6f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.mote(SpellElement.AIR, 1f), at.x, at.y + 0.3, at.z, 10, 0.5, 0.3, 0.5, 0.15);
        }
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(2.5),
                e -> !(e instanceof AppleJesterEntity) && e.isAlive()))
        {
            e.hurt(damageSources().mobProjectile(this, getOwner() instanceof LivingEntity living ? living : null), 2f);
            Vec3 out = e.position().subtract(at).multiply(1, 0, 1);
            out = out.lengthSqr() < 0.01 ? Vec3.ZERO : out.normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 1.1, 0.55, out.z * 1.1));
            e.hurtMarked = true;
        }
        discard();
    }
}

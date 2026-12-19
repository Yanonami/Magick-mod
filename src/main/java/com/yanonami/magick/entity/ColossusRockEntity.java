package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.EarthFx;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Pedregulho musgoso arremessado pelo Colosso: estoura em lascas onde cai (sem quebrar blocos). */
public class ColossusRockEntity extends ThrowableItemProjectile
{
    public ColossusRockEntity(EntityType<? extends ColossusRockEntity> type, Level level)
    {
        super(type, level);
    }

    public ColossusRockEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.COLOSSUS_ROCK.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.MOSSY_COBBLESTONE;
    }

    @Override
    protected float getGravity()
    {
        return 0.04f;
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return !(entity instanceof MossColossusEntity) && super.canHitEntity(entity);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!(level() instanceof ServerLevel server))
            return;
        Vec3 at = result.getLocation();
        EarthFx.crack(server, Blocks.MOSSY_COBBLESTONE.defaultBlockState(), at, 40, 0.8);
        playSound(SoundEvents.GENERIC_EXPLODE, 0.8f, 0.7f);
        LivingEntity owner = getOwner() instanceof LivingEntity living ? living : null;
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(2.4),
                e -> !(e instanceof MossColossusEntity) && e.isAlive()))
        {
            e.hurt(damageSources().mobProjectile(this, owner), 10f);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), owner);
            Vec3 out = e.position().subtract(at).multiply(1, 0, 1);
            out = out.lengthSqr() < 0.01 ? Vec3.ZERO : out.normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 0.7, 0.4, out.z * 0.7));
            e.hurtMarked = true;
        }
        discard();
    }
}

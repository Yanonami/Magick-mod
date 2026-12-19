package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Projétil de água: uma esfera de água ondulante que causa dano, empurra e apaga o fogo do alvo
 * (criaturas sensíveis à água, como o Enderman e o Blaze, levam o dobro).
 * Na versão pequena (disparada pela Bolha d'Água) ela persegue o alvo, mas vira devagar: dá para desviar.
 */
public class WaterBoltEntity extends ThrowableProjectile
{
    private static final float DAMAGE = 4f, SMALL_DAMAGE = 2.5f;
    private static final double MAX_TURN = 0.05;
    private static final int HOMING_TICKS = 35;

    private static final EntityDataAccessor<Boolean> SMALL = SynchedEntityData.defineId(WaterBoltEntity.class, EntityDataSerializers.BOOLEAN);

    /** Servidor: alvo perseguido (-1 = voa reto). */
    private int targetId = -1;

    public WaterBoltEntity(EntityType<? extends WaterBoltEntity> type, Level level)
    {
        super(type, level);
    }

    public WaterBoltEntity(Level level, LivingEntity owner, boolean small)
    {
        super(ModEntities.WATER_BOLT.get(), owner, level);
        entityData.set(SMALL, small);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(SMALL, false);
    }

    public boolean isSmall()
    {
        return entityData.get(SMALL);
    }

    public void setHomingTarget(Entity target)
    {
        targetId = target.getId();
    }

    @Override
    protected float getGravity()
    {
        return isSmall() ? 0f : 0.01f;
    }

    @Override
    public void tick()
    {
        if (!level().isClientSide && targetId >= 0 && tickCount <= HOMING_TICKS)
            steer();
        // A água não freia nem afunda o projétil (ele é feito de água): voa como no ar.
        Vec3 before = getDeltaMovement();
        super.tick();
        if (isInWater() && !isRemoved())
            setDeltaMovement(before.scale(0.99).add(0, -getGravity(), 0));
        if (level().isClientSide)
        {
            Vec3 p = position().add(0, getBbHeight() / 2, 0);
            SpellFx.trail(level(), SpellElement.WATER, p, random);
            if (random.nextInt(isSmall() ? 3 : 1) == 0)
                level().addParticle(SpellFx.mote(SpellElement.WATER, 1f), p.x + (random.nextDouble() - 0.5) * 0.3, p.y,
                        p.z + (random.nextDouble() - 0.5) * 0.3, 0, -0.05, 0);
        }
        else if (tickCount > 80)
            splash(position());
    }

    /** Vira na direção do alvo, no máximo MAX_TURN por tick. */
    private void steer()
    {
        Entity target = level().getEntity(targetId);
        if (target == null || !target.isAlive())
            return;
        Vec3 velocity = getDeltaMovement();
        double speed = velocity.length();
        if (speed < 1e-4)
            return;
        Vec3 current = velocity.scale(1 / speed);
        Vec3 desired = target.getBoundingBox().getCenter().subtract(position()).normalize();
        double dot = Mth.clamp(current.dot(desired), -1, 1);
        Vec3 dir = desired;
        if (Math.acos(dot) > MAX_TURN)
        {
            Vec3 perp = desired.subtract(current.scale(dot));
            dir = perp.lengthSqr() > 1e-6 ? current.scale(Math.cos(MAX_TURN)).add(perp.normalize().scale(Math.sin(MAX_TURN))) : current;
        }
        setDeltaMovement(dir.normalize().scale(speed));
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        if (level().isClientSide || !(result.getEntity() instanceof LivingEntity victim))
            return;
        float damage = isSmall() ? SMALL_DAMAGE : DAMAGE;
        if (victim.isSensitiveToWater())
            damage *= 2;
        victim.clearFire();
        if (victim.hurt(damageSources().indirectMagic(this, getOwner()), damage))
        {
            Vec3 dir = getDeltaMovement().normalize();
            victim.knockback(isSmall() ? 0.3 : 0.7, -dir.x, -dir.z);
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result)
    {
        super.onHitBlock(result);
        // Apaga fogo onde a água bate.
        BlockPos firePos = result.getBlockPos().relative(result.getDirection());
        if (!level().isClientSide && level().getBlockState(firePos).is(BlockTags.FIRE))
            level().removeBlock(firePos, false);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide)
            splash(result.getLocation());
    }

    private void splash(Vec3 at)
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.SPLASH, at.x, at.y + 0.2, at.z, isSmall() ? 15 : 35, 0.25, 0.2, 0.25, 0.15);
            server.sendParticles(ParticleTypes.BUBBLE_POP, at.x, at.y + 0.2, at.z, 6, 0.2, 0.2, 0.2, 0.05);
            SpellFx.impact(server, SpellElement.WATER, at.add(0, 0.2, 0), isSmall() ? 0.5f : 0.9f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_SPLASH, SoundSource.PLAYERS, isSmall() ? 0.5f : 0.9f, 1.2f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.BUCKET_EMPTY, SoundSource.PLAYERS, 0.6f, 1.4f);
        }
        discard();
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Serpente Pipa (Ar): serpente de papel e seda pintada como uma pipa, com fitas na cauda. Ronda no céu em volta do
 * alvo e mergulha atravessando-o (dano e arremesso); de longe, solta uma rajada de vento que empurra.
 */
public class KiteSerpentEntity extends MagickBeast implements Enemy
{
    public static final int DIVE = 0, GUST = 1, DIVE_TICKS = 30, GUST_TICKS = 16;
    private int diveCooldown = 80, gustCooldown = 60, diveLeft;
    private Vec3 diveDir, drift;

    public KiteSerpentEntity(EntityType<? extends KiteSerpentEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 7;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 22)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals()
    {
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(4) == 0)
                level().addParticle(ParticleTypes.CLOUD, getRandomX(0.6), getY() + 0.3, getRandomZ(0.6), 0, 0, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        diveCooldown = Math.max(0, diveCooldown - 1);
        gustCooldown = Math.max(0, gustCooldown - 1);
        LivingEntity t = getTarget();
        if (diveLeft > 0)
        {
            diveLeft--;
            setDeltaMovement(diveDir.scale(0.9));
            flyToward(position().add(diveDir), 0);
            server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.3, getZ(), 2, 0.2, 0.2, 0.2, 0.01);
            for (LivingEntity e : foes(1.5))
            {
                e.hurt(damageSources().mobAttack(this), 7f);
                e.setDeltaMovement(e.getDeltaMovement().add(diveDir.x * 0.8, 0.9, diveDir.z * 0.8));
                e.hurtMarked = true;
                playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.2f, 0.8f);
                diveLeft = Math.min(diveLeft, 4);
            }
            if (horizontalCollision || verticalCollision)
                diveLeft = 0;
            return;
        }
        Vec3 goal;
        if (t != null && t.isAlive())
        {
            double a = tickCount * 0.06;
            goal = t.position().add(Math.cos(a) * 7, 6 + Math.sin(tickCount * 0.05), Math.sin(a) * 7);
        }
        else
        {
            if (drift == null || tickCount % 100 == 0)
                drift = position().add(random.nextGaussian() * 10, 0, random.nextGaussian() * 10);
            goal = new Vec3(drift.x, groundBelow(drift.add(0, 8, 0)) + 8, drift.z);
        }
        flyToward(goal, 0.4);
        if (t == null || !t.isAlive() || !hasLineOfSight(t))
            return;
        double d = distanceTo(t);
        if (diveCooldown == 0 && d < 14)
        {
            diveCooldown = 90 + random.nextInt(40);
            diveLeft = DIVE_TICKS;
            diveDir = t.getBoundingBox().getCenter().subtract(position()).normalize();
            act(DIVE);
            playSound(SoundEvents.PHANTOM_SWOOP, 1.5f, 1.2f);
        }
        else if (gustCooldown == 0 && d < 16)
        {
            gustCooldown = 100 + random.nextInt(40);
            act(GUST);
            Vec3 dir = t.position().subtract(position()).normalize();
            for (int i = 1; i < 8; i++)
            {
                Vec3 p = position().add(dir.scale(i));
                server.sendParticles(SpellFx.mote(SpellElement.AIR, 1.2f), p.x, p.y + 0.5, p.z, 3, 0.3, 0.3, 0.3, 0.05);
            }
            Vec3 push = dir.multiply(1, 0, 1).normalize();
            t.setDeltaMovement(t.getDeltaMovement().add(push.x * 1.4, 0.4, push.z * 1.4));
            t.hurtMarked = true;
            t.hurt(damageSources().indirectMagic(this, this), 2f);
            playSound(SoundEvents.ELYTRA_FLYING, 0.7f, 1.6f);
        }
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {}

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.PHANTOM_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.BOOK_PAGE_TURN;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.PHANTOM_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 1.3f;
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Raia Celeste (Ar): plana em círculos alto no céu; passa rasante sobre a presa e a joga para o alto com uma rajada. */
public class SkyRayEntity extends MagickBeast implements Enemy
{
    public static final int GUST = 0, GUST_TICKS = 16;
    private int gustCooldown = 60, diving;
    private Vec3 drift;

    public SkyRayEntity(EntityType<? extends SkyRayEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 7;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 22).add(Attributes.ATTACK_DAMAGE, 3).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals()
    {
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(6) == 0)
                level().addParticle(ParticleTypes.CLOUD, getRandomX(1.2), getY() + 0.3, getRandomZ(1.2), 0, 0, 0);
            return;
        }
        gustCooldown = Math.max(0, gustCooldown - 1);
        LivingEntity t = getTarget();
        Vec3 goal;
        if (t != null && t.isAlive())
        {
            if (diving > 0)
            {
                diving--;
                goal = t.position().add(0, 2.5, 0);
                if (position().subtract(t.position()).horizontalDistance() < 2 && getY() - t.getY() < 4)
                {
                    t.hurt(damageSources().mobAttack(this), 4f);
                    t.setDeltaMovement(t.getDeltaMovement().x, 1.3, t.getDeltaMovement().z);
                    t.hurtMarked = true;
                    ((ServerLevel) level()).sendParticles(ParticleTypes.CLOUD, t.getX(), t.getY(), t.getZ(), 20, 0.6, 0.2, 0.6, 0.1);
                    playSound(SoundEvents.PHANTOM_FLAP, 2f, 0.6f);
                    diving = 0;
                }
            }
            else
            {
                double a = tickCount * 0.04;
                goal = t.position().add(Math.cos(a) * 8, 9, Math.sin(a) * 8);
                if (gustCooldown == 0)
                {
                    gustCooldown = 100 + random.nextInt(60);
                    diving = 50;
                    act(GUST);
                }
            }
        }
        else
        {
            if (drift == null || tickCount % 120 == 0)
                drift = position().add(random.nextGaussian() * 10, 0, random.nextGaussian() * 10);
            goal = new Vec3(drift.x, groundBelow(drift.add(0, 10, 0)) + 9, drift.z);
        }
        flyToward(goal, diving > 0 ? 0.55 : 0.3);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.DOLPHIN_AMBIENT; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.DOLPHIN_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.DOLPHIN_DEATH; }

    @Override
    public float getVoicePitch() { return 0.6f; }
}

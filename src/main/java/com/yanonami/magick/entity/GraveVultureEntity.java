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

/** Abutre Sepulcral (Morte): circula sobre quem está ferido, mergulha e fere com garras que murcham; cura-se com cada golpe. */
public class GraveVultureEntity extends MagickBeast implements Enemy
{
    public static final int SWOOP = 0, SWOOP_TICKS = 24;
    private int swoopCooldown = 60, swooping;
    private Vec3 drift;

    public GraveVultureEntity(EntityType<? extends GraveVultureEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 7;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 28);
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
            if (random.nextInt(8) == 0)
                level().addParticle(ParticleTypes.ASH, getRandomX(0.8), getY() + 0.5, getRandomZ(0.8), 0, 0, 0);
            return;
        }
        swoopCooldown = Math.max(0, swoopCooldown - 1);
        LivingEntity t = getTarget();
        Vec3 goal;
        if (t != null && t.isAlive())
        {
            if (swooping > 0)
            {
                swooping--;
                goal = t.getEyePosition().add(0, -0.4, 0);
                if (distanceTo(t) < 1.8)
                {
                    t.hurt(damageSources().mobAttack(this), 6f);
                    t.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 0), this);
                    heal(3f);
                    playSound(SoundEvents.PHANTOM_BITE, 1f, 0.6f);
                    swooping = 0;
                }
            }
            else
            {
                double a = tickCount * 0.05;
                goal = t.position().add(Math.cos(a) * 6, 7, Math.sin(a) * 6);
                if (swoopCooldown == 0 && hasLineOfSight(t))
                {
                    swoopCooldown = 90 + random.nextInt(40);
                    swooping = SWOOP_TICKS;
                    act(SWOOP);
                    playSound(SoundEvents.PHANTOM_SWOOP, 1.5f, 0.6f);
                }
            }
        }
        else
        {
            if (drift == null || tickCount % 100 == 0)
                drift = position().add(random.nextGaussian() * 8, 0, random.nextGaussian() * 8);
            goal = new Vec3(drift.x, groundBelow(drift.add(0, 8, 0)) + 7, drift.z);
        }
        flyToward(goal, swooping > 0 ? 0.6 : 0.32);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.PHANTOM_AMBIENT; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.PHANTOM_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.PHANTOM_DEATH; }

    @Override
    public float getVoicePitch() { return 0.5f; }
}

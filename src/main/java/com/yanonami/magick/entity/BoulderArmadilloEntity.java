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

/** Tatu Rochedo (Terra): pacífico. Ferido, se enrola num pedregulho e rola contra o agressor; enrolado, quase não sente golpes. */
public class BoulderArmadilloEntity extends MagickBeast
{
    public static final int ROLL = 0, ROLL_TICKS = 36;
    private int rollCooldown = 20, rolling;
    private Vec3 rollDir = Vec3.ZERO;

    public BoulderArmadilloEntity(EntityType<? extends BoulderArmadilloEntity> type, Level level)
    {
        super(type, level);
        xpReward = 4;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 26).add(Attributes.ATTACK_DAMAGE, 3).add(Attributes.ARMOR, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.KNOCKBACK_RESISTANCE, 0.6).add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
            return;
        rollCooldown = Math.max(0, rollCooldown - 1);
        if (rolling > 0)
        {
            rolling--;
            setDeltaMovement(rollDir.x * 0.55, getDeltaMovement().y, rollDir.z * 0.55);
            if (tickCount % 3 == 0)
                ((ServerLevel) level()).sendParticles(ParticleTypes.POOF, getX(), getY() + 0.2, getZ(), 2, 0.3, 0, 0.3, 0);
            for (LivingEntity e : foes(1.3))
            {
                e.hurt(damageSources().mobAttack(this), 7f);
                e.knockback(1.4, -rollDir.x, -rollDir.z);
                playSound(SoundEvents.STONE_BREAK, 1.5f, 0.6f);
                rolling = 0;
            }
            if (horizontalCollision)
                rolling = 0;
            return;
        }
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && rollCooldown == 0 && distanceTo(t) > 2.5 && distanceTo(t) < 12 && onGround())
        {
            rollCooldown = 90 + random.nextInt(40);
            rolling = ROLL_TICKS;
            rollDir = t.position().subtract(position()).multiply(1, 0, 1).normalize();
            act(ROLL);
            playSound(SoundEvents.STONE_PLACE, 1.5f, 0.5f);
        }
    }

    public boolean rolling()
    {
        return rolling > 0;
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        return super.hurt(source, rolling > 0 ? amount * 0.3f : amount);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.TURTLE_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.TURTLE_DEATH; }
}

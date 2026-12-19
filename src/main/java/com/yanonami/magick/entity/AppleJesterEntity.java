package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Bobo Maçã (Ar): bobo da corte baixinho de cabeça de maçã, sempre fazendo malabares. Brincalhão
 * e irritante: dá um tapa que deixa tonto (Náusea) e pula para trás numa cambalhota; arremessa
 * maçãs que estouram num sopro de vento; quando apanha, some numa lufada de folhas e reaparece
 * em outro lugar, rindo.
 */
public class AppleJesterEntity extends Monster
{
    private static final byte THROW_EVENT = 60, FLIP_EVENT = 61, POOF_EVENT = 62;
    private int throwCooldown = 40, poofCooldown;
    private int throwStart = Integer.MIN_VALUE / 2, flipStart = Integer.MIN_VALUE / 2;

    public AppleJesterEntity(EntityType<? extends AppleJesterEntity> type, Level level)
    {
        super(type, level);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 24)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
            return;
        if (throwCooldown > 0)
            throwCooldown--;
        if (poofCooldown > 0)
            poofCooldown--;
        LivingEntity target = getTarget();
        if (target != null && target.isAlive() && throwCooldown == 0 && hasLineOfSight(target))
        {
            double d = distanceTo(target);
            if (d > 3 && d < 14)
            {
                throwCooldown = 50 + random.nextInt(30);
                level().broadcastEntityEvent(this, THROW_EVENT);
                WindAppleEntity apple = new WindAppleEntity(level(), this);
                apple.setPos(getX(), getEyeY(), getZ());
                Vec3 to = target.position().subtract(apple.position());
                apple.shoot(to.x, to.y + d * 0.2, to.z, 0.9f, 4f);
                level().addFreshEntity(apple);
                playSound(SoundEvents.WITCH_THROW, 1f, 1.5f);
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            if (target instanceof LivingEntity victim)
                victim.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0), this);
            // Cambalhota para trás.
            Vec3 away = position().subtract(target.position()).multiply(1, 0, 1).normalize();
            setDeltaMovement(away.x * 0.8, 0.55, away.z * 0.8);
            hasImpulse = true;
            level().broadcastEntityEvent(this, FLIP_EVENT);
            playSound(SoundEvents.NOTE_BLOCK_BELL.get(), 1f, 1.8f);
            playSound(SoundEvents.WITCH_CELEBRATE, 0.8f, 1.8f);
        }
        return hit;
    }

    /** Quando apanha, some numa lufada de folhas e reaparece por perto. */
    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide && isAlive() && poofCooldown == 0 && random.nextInt(3) != 0)
        {
            poofCooldown = 80 + random.nextInt(60);
            Vec3 from = position();
            for (int i = 0; i < 12; i++)
            {
                double a = random.nextDouble() * Math.PI * 2, r = 4 + random.nextDouble() * 4;
                if (randomTeleport(getX() + Math.cos(a) * r, getY() + random.nextInt(3) - 1, getZ() + Math.sin(a) * r, false))
                {
                    if (level() instanceof ServerLevel server)
                    {
                        server.sendParticles(ParticleTypes.CLOUD, from.x, from.y + 0.6, from.z, 10, 0.3, 0.4, 0.3, 0.05);
                        server.sendParticles(SpellFx.mote(SpellElement.AIR, 1f), from.x, from.y + 0.6, from.z, 10, 0.3, 0.4, 0.3, 0.1);
                        server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.6, getZ(), 6, 0.3, 0.4, 0.3, 0.02);
                    }
                    level().broadcastEntityEvent(this, POOF_EVENT);
                    playSound(SoundEvents.ILLUSIONER_MIRROR_MOVE, 1f, 1.5f);
                    break;
                }
            }
        }
        return hurt;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == THROW_EVENT)
            throwStart = tickCount;
        else if (id == FLIP_EVENT || id == POOF_EVENT)
            flipStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do arremesso de maçã, ou 0. */
    public float throwAnim(float age)
    {
        float t = (age - throwStart) / 10f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) da cambalhota, ou 0. */
    public float flipAnim(float age)
    {
        float t = (age - flipStart) / 14f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return random.nextBoolean() ? SoundEvents.WITCH_AMBIENT : SoundEvents.NOTE_BLOCK_BELL.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.WITCH_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WITCH_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.NOTE_BLOCK_BELL.get(), 0.15f, 1.6f + random.nextFloat() * 0.4f);
    }

    @Override
    public float getVoicePitch()
    {
        return 1.6f + (random.nextFloat() - 0.5f) * 0.2f;
    }
}

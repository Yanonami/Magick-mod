package com.yanonami.magick.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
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
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.UUID;

/**
 * Borrão: bolha de tinta viva invocada pelo Cavaleiro Nanquim. Segue o cavaleiro, ataca o mesmo
 * alvo que ele (o golpe cega e deixa lento) e se desfaz quando ele morre ou depois de um minuto.
 */
public class InkBlobEntity extends Monster
{
    private static final int LIFE = 1200;

    private @Nullable UUID ownerId;
    private int life = LIFE;

    public InkBlobEntity(EntityType<? extends InkBlobEntity> type, Level level)
    {
        super(type, level);
        xpReward = 1;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    public void setOwner(InkKnightEntity owner)
    {
        ownerId = owner.getUUID();
    }

    public boolean isOwnedBy(InkKnightEntity knight)
    {
        return knight.getUUID().equals(ownerId);
    }

    private @Nullable InkKnightEntity owner()
    {
        return ownerId != null && level() instanceof ServerLevel server && server.getEntity(ownerId) instanceof InkKnightEntity knight ? knight : null;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != MobEffects.MOVEMENT_SLOWDOWN && effect.getEffect() != MobEffects.BLINDNESS && super.canBeAffected(effect);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.3, true));
        goalSelector.addGoal(3, new FollowKnightGoal());
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
        {
            victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0), this);
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), this);
        }
        return hit;
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        InkKnightEntity owner = owner();
        if (owner == null || !owner.isAlive() || --life <= 0)
        {
            melt();
            return;
        }
        // Ataca o que o cavaleiro atacar.
        LivingEntity target = owner.getTarget();
        if (target != null && target != getTarget() && target.isAlive())
            setTarget(target);
    }

    /** Desfaz-se numa poça de tinta. */
    private void melt()
    {
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.3, getZ(), 25, 0.3, 0.2, 0.3, 0.05);
        playSound(SoundEvents.SLIME_DEATH_SMALL, 1f, 0.7f);
        discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        if (ownerId != null)
            tag.putUUID("Owner", ownerId);
        tag.putInt("Life", life);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Owner"))
            ownerId = tag.getUUID("Owner");
        life = tag.contains("Life") ? tag.getInt("Life") : LIFE;
    }

    /** Fica perto do cavaleiro quando não está brigando. */
    private class FollowKnightGoal extends Goal
    {
        private @Nullable InkKnightEntity knight;

        FollowKnightGoal()
        {
            setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse()
        {
            knight = owner();
            return knight != null && getTarget() == null && distanceToSqr(knight) > 16;
        }

        @Override
        public boolean canContinueToUse()
        {
            return knight != null && knight.isAlive() && getTarget() == null && distanceToSqr(knight) > 6;
        }

        @Override
        public void tick()
        {
            if (knight != null && tickCount % 10 == 0)
                getNavigation().moveTo(knight, 1.2);
        }
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.SLIME_SQUISH_SMALL, 0.4f, 1.2f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.SLIME_HURT_SMALL;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.SLIME_DEATH_SMALL;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 1.3f;
    }
}

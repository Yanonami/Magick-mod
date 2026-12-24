package com.yanonami.magick.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.FrostWalkerEnchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Carneiro Glacial (Gelo): lã gelada e chifres de gelo enrolados. Pacífico; provocado, abaixa a cabeça, raspa o
 * casco e dispara numa investida em linha reta que arremessa longe e congela. Onde pisa, a água vira gelo.
 */
public class GlacierRamEntity extends MagickBeast
{
    public static final int CHARGE = 0, PREP_TICKS = 16, CHARGE_TICKS = 46;
    private int chargeCooldown = 60, chargeLeft;
    private Vec3 chargeDir;

    public GlacierRamEntity(EntityType<? extends GlacierRamEntity> type, Level level)
    {
        super(type, level);
        xpReward = 5;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4)
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public boolean canFreeze()
    {
        return false;
    }

    @Override
    public boolean isImmobile()
    {
        return super.isImmobile() || chargeLeft > 0;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (!(level() instanceof ServerLevel server))
            return;
        if (onGround())
            FrostWalkerEnchantment.onEntityMoved(this, level(), blockPosition(), 0);
        chargeCooldown = Math.max(0, chargeCooldown - 1);
        LivingEntity t = getTarget();
        if (chargeLeft > 0)
        {
            chargeTick(server, t);
            return;
        }
        if (t != null && t.isAlive() && chargeCooldown == 0 && onGround() && distanceTo(t) > 4 && distanceTo(t) < 14 && hasLineOfSight(t))
        {
            chargeCooldown = 140 + random.nextInt(60);
            chargeLeft = CHARGE_TICKS;
            chargeDir = t.position().subtract(position()).multiply(1, 0, 1).normalize();
            act(CHARGE);
            playSound(SoundEvents.GOAT_PREPARE_RAM, 1.5f, 0.8f);
        }
    }

    private void chargeTick(ServerLevel server, LivingEntity t)
    {
        int tick = CHARGE_TICKS - --chargeLeft;
        getNavigation().stop();
        float yaw = (float) (Math.atan2(chargeDir.z, chargeDir.x) * 180 / Math.PI) - 90f;
        setYRot(yaw);
        yBodyRot = yHeadRot = yaw;
        if (tick < PREP_TICKS)
        {
            if (tick % 5 == 0)
                server.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY() + 0.1, getZ(), 6, 0.4, 0.05, 0.4, 0.05);
            return;
        }
        setDeltaMovement(chargeDir.x * 0.75, getDeltaMovement().y, chargeDir.z * 0.75);
        server.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY() + 0.3, getZ(), 3, 0.3, 0.2, 0.3, 0.02);
        if (horizontalCollision)
        {
            chargeLeft = 0;
            playSound(SoundEvents.GOAT_RAM_IMPACT, 1.5f, 0.6f);
            hurt(damageSources().flyIntoWall(), 2f);
            return;
        }
        for (LivingEntity e : foes(1.6))
        {
            e.hurt(damageSources().mobAttack(this), 9f);
            e.setDeltaMovement(e.getDeltaMovement().add(chargeDir.x * 1.6, 0.6, chargeDir.z * 1.6));
            e.hurtMarked = true;
            e.setTicksFrozen(Math.min(e.getTicksRequiredToFreeze() + 80, e.getTicksFrozen() + 100));
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), this);
            playSound(SoundEvents.GOAT_RAM_IMPACT, 1.5f, 0.9f);
            chargeLeft = 0;
        }
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.GOAT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.GOAT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.GOAT_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.GOAT_STEP, 0.15f, 0.8f);
    }

    @Override
    public float getVoicePitch()
    {
        return 0.7f;
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Caranguejo Recife (Água): carapaça vermelha coberta de corais e uma garra enorme. Anda de lado pelas praias e
 * respira embaixo d'água. Provocado, belisca (deixa cansado) e cospe bolhas que empurram e deixam lento.
 */
public class ReefCrabEntity extends MagickBeast
{
    public static final int SPIT = 0, PINCH = 1, SPIT_TICKS = 14, PINCH_TICKS = 8;
    private int spitCooldown = 40;

    public ReefCrabEntity(EntityType<? extends ReefCrabEntity> type, Level level)
    {
        super(type, level);
        xpReward = 4;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 22)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public boolean canBreatheUnderwater()
    {
        return true;
    }

    @Override
    public boolean isPushedByFluid()
    {
        return false;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (isInWater() && random.nextInt(12) == 0)
                level().addParticle(ParticleTypes.BUBBLE, getRandomX(0.5), getY() + 0.5, getRandomZ(0.5), 0, 0.05, 0);
            return;
        }
        spitCooldown = Math.max(0, spitCooldown - 1);
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && spitCooldown == 0 && distanceTo(t) > 3 && distanceTo(t) < 12 && hasLineOfSight(t))
        {
            spitCooldown = 60 + random.nextInt(30);
            act(SPIT);
            Vec3 from = position().add(0, 0.6, 0);
            Vec3 to = t.getBoundingBox().getCenter().subtract(from);
            for (int k = -1; k <= 1; k++)
            {
                PatronShotEntity bubble = new PatronShotEntity(level(), this, SpellElement.WATER, 3f, new ItemStack(Items.HEART_OF_THE_SEA));
                bubble.setPos(from.x, from.y, from.z);
                Vec3 dir = to.yRot(k * 0.2f);
                bubble.shoot(dir.x, dir.y, dir.z, 0.8f, 2f);
                level().addFreshEntity(bubble);
            }
            playSound(SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, 1.5f, 1.2f);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        act(PINCH);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
        {
            victim.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, 1), this);
            victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60), this);
            playSound(SoundEvents.TURTLE_EGG_CRACK, 1f, 1.5f);
        }
        return hit;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.TURTLE_AMBIENT_LAND;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.TURTLE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.TURTLE_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.SAND_STEP, 0.2f, 1.6f);
    }

    @Override
    public float getVoicePitch()
    {
        return 1.5f;
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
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
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Espectro de Geada (Gelo): capuz e manto vazios, uma máscara de gelo e garras de pingente, flutuando sobre a neve
 * à noite. Mantém distância e atira lascas de gelo; quem chega perto leva um anel de geada que congela e deixa lento.
 */
public class RimeWraithEntity extends MagickBeast implements Enemy
{
    public static final int CAST = 0, RING = 1, CAST_TICKS = 16, RING_TICKS = 20;
    private int castCooldown = 40, ringCooldown = 80;
    private Vec3 drift;

    public RimeWraithEntity(EntityType<? extends RimeWraithEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 7;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 24)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals()
    {
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public boolean canFreeze()
    {
        return false;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(3) == 0)
                level().addParticle(ParticleTypes.SNOWFLAKE, getRandomX(0.6), getY() + random.nextDouble() * 0.6, getRandomZ(0.6), 0, -0.03, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        castCooldown = Math.max(0, castCooldown - 1);
        ringCooldown = Math.max(0, ringCooldown - 1);
        LivingEntity t = getTarget();
        Vec3 goal;
        if (t != null && t.isAlive())
        {
            // Fica a uns 7 blocos do alvo, rodeando devagar.
            Vec3 away = position().subtract(t.position()).multiply(1, 0, 1);
            away = away.lengthSqr() < 0.01 ? new Vec3(1, 0, 0) : away.normalize();
            away = away.yRot(0.02f);
            goal = t.position().add(away.scale(7));
            lookAt(t, 30f, 30f);
        }
        else
        {
            if (drift == null || tickCount % 100 == 0)
                drift = position().add(random.nextGaussian() * 6, 0, random.nextGaussian() * 6);
            goal = drift;
        }
        goal = new Vec3(goal.x, groundBelow(goal.add(0, 3, 0)) + 1.2 + Math.sin(tickCount * 0.08) * 0.3, goal.z);
        flyToward(goal, 0.22);
        if (t == null || !t.isAlive())
            return;
        double d = distanceTo(t);
        if (ringCooldown == 0 && d < 3.5)
        {
            ringCooldown = 120;
            act(RING);
            playSound(SoundEvents.GLASS_BREAK, 1.2f, 0.6f);
            for (int i = 0; i < 24; i++)
            {
                double a = i * Math.PI / 12;
                server.sendParticles(ParticleTypes.SNOWFLAKE, getX() + Math.cos(a) * 3, getY() + 0.3, getZ() + Math.sin(a) * 3, 2, 0.1, 0.1, 0.1, 0.02);
            }
            for (LivingEntity e : foes(4))
            {
                e.hurt(damageSources().freeze(), 4f);
                e.setTicksFrozen(Math.min(e.getTicksRequiredToFreeze() + 120, e.getTicksFrozen() + 120));
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 2), this);
            }
        }
        else if (castCooldown == 0 && d < 18 && hasLineOfSight(t))
        {
            castCooldown = 40 + random.nextInt(25);
            act(CAST);
            Vec3 from = position().add(0, 1.4, 0);
            Vec3 to = t.getBoundingBox().getCenter().subtract(from);
            PatronShotEntity shard = new PatronShotEntity(level(), this, SpellElement.ICE, 4f, new ItemStack(Items.PRISMARINE_SHARD));
            shard.setPos(from.x, from.y, from.z);
            shard.shoot(to.x, to.y, to.z, 1.2f, 1f);
            level().addFreshEntity(shard);
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.4f);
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
        return SoundEvents.VEX_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.GLASS_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.VEX_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.6f;
    }
}

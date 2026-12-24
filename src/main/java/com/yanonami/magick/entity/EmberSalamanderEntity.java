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

/** Salamandra de Brasa (Fogo): lagarto baixo de lombo em brasa. Cospe bolas de magma de longe e queima quem morde. */
public class EmberSalamanderEntity extends MagickBeast implements Enemy
{
    public static final int SPIT = 0, SPIT_TICKS = 12;
    private int spitCooldown = 40;

    public EmberSalamanderEntity(EntityType<? extends EmberSalamanderEntity> type, Level level)
    {
        super(type, level);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.1, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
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
                level().addParticle(ParticleTypes.LAVA, getRandomX(0.5), getY() + 0.4, getRandomZ(0.5), 0, 0, 0);
            return;
        }
        spitCooldown = Math.max(0, spitCooldown - 1);
        LivingEntity t = getTarget();
        if (t == null || !t.isAlive() || spitCooldown > 0)
            return;
        double d = distanceTo(t);
        if (d > 3.5 && d < 16 && hasLineOfSight(t))
        {
            spitCooldown = 50 + random.nextInt(30);
            act(SPIT);
            Vec3 from = position().add(0, 0.5, 0).add(getLookAngle().scale(0.8)), to = t.getEyePosition().subtract(from);
            net.minecraft.world.entity.projectile.SmallFireball ball = new net.minecraft.world.entity.projectile.SmallFireball(level(), this, to.x, to.y, to.z);
            ball.setPos(from.x, from.y, from.z);
            level().addFreshEntity(ball);
            playSound(SoundEvents.BLAZE_SHOOT, 1f, 1.3f);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
            target.setSecondsOnFire(4);
        return hit;
    }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.FROG_AMBIENT; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.FROG_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.FROG_DEATH; }

    @Override
    public float getVoicePitch() { return 0.6f; }
}

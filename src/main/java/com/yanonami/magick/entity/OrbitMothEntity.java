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
 * Mariposa Órbita (Gravidade): mariposa peluda de asas cor de noite estrelada, com pedrinhas girando em volta.
 * Sacode um pó que faz o alvo flutuar e, logo depois, o puxa de volta ao chão com força.
 */
public class OrbitMothEntity extends MagickBeast implements Enemy
{
    public static final int DUST = 0, SLAM = 1, DUST_TICKS = 20, SLAM_TICKS = 12;
    private static final int LIFT_TICKS = 30;
    private int dustCooldown = 60, slamIn;
    private LivingEntity lifted;
    private Vec3 drift;

    public OrbitMothEntity(EntityType<? extends OrbitMothEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 18)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 24);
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
            if (random.nextInt(5) == 0)
                level().addParticle(ParticleTypes.REVERSE_PORTAL, getRandomX(0.8), getY() + 0.3, getRandomZ(0.8), 0, 0, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        dustCooldown = Math.max(0, dustCooldown - 1);
        LivingEntity t = getTarget();
        Vec3 goal;
        if (t != null && t.isAlive())
        {
            double a = tickCount * 0.05;
            goal = t.position().add(Math.cos(a) * 3.5, 2.5 + Math.sin(tickCount * 0.1) * 0.5, Math.sin(a) * 3.5);
        }
        else
        {
            if (drift == null || tickCount % 80 == 0)
                drift = position().add(random.nextGaussian() * 6, 0, random.nextGaussian() * 6);
            goal = new Vec3(drift.x, groundBelow(drift.add(0, 4, 0)) + 2.5, drift.z);
        }
        flyToward(goal, 0.3);
        if (slamIn > 0 && --slamIn == 0)
            slam(server);
        if (t != null && t.isAlive() && dustCooldown == 0 && slamIn == 0 && distanceTo(t) < 6 && hasLineOfSight(t))
        {
            dustCooldown = 120 + random.nextInt(40);
            act(DUST);
            lifted = t;
            slamIn = LIFT_TICKS;
            t.addEffect(new MobEffectInstance(MobEffects.LEVITATION, LIFT_TICKS, 1), this);
            Vec3 c = t.getBoundingBox().getCenter();
            server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 1.2f), c.x, c.y, c.z, 30, 0.5, 0.8, 0.5, 0.05);
            playSound(SoundEvents.PHANTOM_FLAP, 1.5f, 1.6f);
            playSound(SoundEvents.ILLUSIONER_CAST_SPELL, 1f, 1.4f);
        }
    }

    /** Puxa de volta para baixo quem fez flutuar. */
    private void slam(ServerLevel server)
    {
        LivingEntity e = lifted;
        lifted = null;
        if (e == null || !e.isAlive() || e.distanceTo(this) > 16)
            return;
        act(SLAM);
        e.removeEffect(MobEffects.LEVITATION);
        e.setDeltaMovement(e.getDeltaMovement().x, -2.2, e.getDeltaMovement().z);
        e.hurtMarked = true;
        e.hurt(damageSources().indirectMagic(this, this), 3f);
        Vec3 c = e.getBoundingBox().getCenter();
        server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, 1f), c.x, c.y, c.z, 1, 0, 0, 0, 0);
        playSound(SoundEvents.WARDEN_SONIC_BOOM, 0.4f, 1.8f);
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
        return SoundEvents.BAT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.BAT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.BAT_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.6f;
    }
}

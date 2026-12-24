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

/** Corvo Trovão (Raio): circula alto sobre a presa, grasna e chama um raio onde ela estava; mergulha para bicar. */
public class ThunderCrowEntity extends MagickBeast implements Enemy
{
    public static final int CALL = 0, CALL_TICKS = 20;
    private int callCooldown = 60, strikeIn;
    private Vec3 strikeAt, drift;

    public ThunderCrowEntity(EntityType<? extends ThunderCrowEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.ATTACK_DAMAGE, 3).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 28);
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
                level().addParticle(ParticleTypes.ELECTRIC_SPARK, getRandomX(0.6), getY() + 0.5, getRandomZ(0.6), 0, 0, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        callCooldown = Math.max(0, callCooldown - 1);
        LivingEntity t = getTarget();
        Vec3 goal;
        if (t != null && t.isAlive())
        {
            double a = tickCount * 0.06;
            boolean dive = callCooldown > 100;                // logo depois do raio, desce para bicar
            goal = dive ? t.getEyePosition() : t.position().add(Math.cos(a) * 5, 6, Math.sin(a) * 5);
            if (dive && distanceTo(t) < 1.5 && tickCount % 10 == 0)
                t.hurt(damageSources().mobAttack(this), 4f);
        }
        else
        {
            if (drift == null || tickCount % 100 == 0)
                drift = position().add(random.nextGaussian() * 8, 0, random.nextGaussian() * 8);
            goal = new Vec3(drift.x, groundBelow(drift.add(0, 6, 0)) + 5, drift.z);
        }
        flyToward(goal, 0.35);
        if (strikeIn > 0 && --strikeIn == 0 && strikeAt != null)
        {
            net.minecraft.world.entity.LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(server);
            if (bolt != null)
            {
                bolt.moveTo(strikeAt);
                bolt.setVisualOnly(true);
                server.addFreshEntity(bolt);
            }
            for (LivingEntity e : foes(strikeAt, 2.2))
            {
                e.hurt(damageSources().lightningBolt(), 7f);
                e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 60), this);
            }
        }
        if (t != null && t.isAlive() && callCooldown == 0 && hasLineOfSight(t))
        {
            callCooldown = 140 + random.nextInt(40);
            act(CALL);
            strikeAt = t.position();
            strikeIn = 20;
            server.sendParticles(SpellFx.mote(SpellElement.LIGHTNING, 1.4f), strikeAt.x, strikeAt.y + 0.1, strikeAt.z, 30, 1, 0, 1, 0);
            playSound(SoundEvents.PARROT_IMITATE_BLAZE, 1.5f, 0.5f);
        }
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.PARROT_AMBIENT; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.PARROT_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.PARROT_DEATH; }

    @Override
    public float getVoicePitch() { return 0.5f; }
}

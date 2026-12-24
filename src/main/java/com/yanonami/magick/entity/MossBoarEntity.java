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

/** Javali de Musgo (Natureza): pacífico. Ferido, investe de cabeça baixa; os cardos do lombo ferem quem o golpeia, e o sol o cura. */
public class MossBoarEntity extends MagickBeast
{
    public static final int CHARGE = 0, CHARGE_TICKS = 24;
    private int chargeCooldown = 20, charging;
    private Vec3 chargeDir = Vec3.ZERO;

    public MossBoarEntity(EntityType<? extends MossBoarEntity> type, Level level)
    {
        super(type, level);
        xpReward = 4;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4).add(Attributes.FOLLOW_RANGE, 16);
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
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
            return;
        if (tickCount % 40 == 0 && level().isDay() && level().canSeeSky(blockPosition()))
            heal(1f);
        chargeCooldown = Math.max(0, chargeCooldown - 1);
        if (charging > 0)
        {
            charging--;
            setDeltaMovement(chargeDir.x * 0.6, getDeltaMovement().y, chargeDir.z * 0.6);
            for (LivingEntity e : foes(1.5))
            {
                e.hurt(damageSources().mobAttack(this), 8f);
                e.knockback(1.8, -chargeDir.x, -chargeDir.z);
                e.setDeltaMovement(e.getDeltaMovement().add(0, 0.4, 0));
                playSound(SoundEvents.HOGLIN_ATTACK, 1f, 1.2f);
                charging = 0;
            }
            if (horizontalCollision)
                charging = 0;
            return;
        }
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && chargeCooldown == 0 && distanceTo(t) > 4 && distanceTo(t) < 14 && onGround())
        {
            chargeCooldown = 80 + random.nextInt(40);
            charging = CHARGE_TICKS;
            chargeDir = t.position().subtract(position()).multiply(1, 0, 1).normalize();
            act(CHARGE);
            playSound(SoundEvents.HOGLIN_ANGRY, 1.5f, 1.2f);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        boolean hurt = super.hurt(source, amount);
        // Os cardos: quem bate de perto se espeta.
        if (hurt && source.getDirectEntity() instanceof LivingEntity a && a == source.getEntity() && a.distanceTo(this) < 4)
            a.hurt(damageSources().thorns(this), 2f);
        return hurt;
    }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.HOGLIN_AMBIENT; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.HOGLIN_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.HOGLIN_DEATH; }

    @Override
    public float getVoicePitch() { return 1.3f; }
}

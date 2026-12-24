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

/** Escaravelho de Geada (Gelo): abre os élitros de gelo e dispara uma coroa de espinhos que congela em volta. */
public class FrostBeetleEntity extends MagickBeast implements Enemy
{
    public static final int BURST = 0, BURST_TICKS = 18;
    private int burstCooldown = 40, burstIn;

    public FrostBeetleEntity(EntityType<? extends FrostBeetleEntity> type, Level level)
    {
        super(type, level);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 22).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.1, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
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
                level().addParticle(ParticleTypes.SNOWFLAKE, getRandomX(0.6), getY() + 0.7, getRandomZ(0.6), 0, 0.02, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        burstCooldown = Math.max(0, burstCooldown - 1);
        if (burstIn > 0 && --burstIn == 0)
        {
            for (int i = 0; i < 16; i++)
            {
                double a = i * Math.PI / 8;
                for (double r = 1; r <= 5; r += 1)
                    server.sendParticles(ParticleTypes.SNOWFLAKE, getX() + Math.cos(a) * r, getY() + 0.6, getZ() + Math.sin(a) * r, 1, 0, 0, 0, 0);
            }
            for (LivingEntity e : foes(5))
            {
                e.hurt(damageSources().mobAttack(this), 6f);
                e.setTicksFrozen(Math.max(e.getTicksFrozen(), 200));
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 2), this);
            }
            playSound(SoundEvents.GLASS_BREAK, 1.5f, 1.3f);
        }
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && burstCooldown == 0 && distanceTo(t) < 4.5)
        {
            burstCooldown = 100 + random.nextInt(40);
            burstIn = 8;
            act(BURST);
            playSound(SoundEvents.ELYTRA_FLYING, 0.6f, 2f);
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.SILVERFISH_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.SILVERFISH_DEATH; }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.SILVERFISH_AMBIENT; }

    @Override
    public float getVoicePitch() { return 0.6f; }
}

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

/** Pescador Abissal (Água): a isca brilha, cega e puxa a presa até a boca; a mordida é pesada. */
public class AbyssAnglerEntity extends MagickBeast implements Enemy
{
    public static final int LURE = 0, BITE = 1, LURE_TICKS = 40, BITE_TICKS = 10;
    private int lureCooldown = 60, luring;

    public AbyssAnglerEntity(EntityType<? extends AbyssAnglerEntity> type, Level level)
    {
        super(type, level);
        xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 28).add(Attributes.ATTACK_DAMAGE, 7).add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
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
            if (random.nextInt(4) == 0)
                level().addParticle(ParticleTypes.GLOW, getX(), getY() + 2.2, getZ(), 0, 0.01, 0);
            return;
        }
        lureCooldown = Math.max(0, lureCooldown - 1);
        LivingEntity t = getTarget();
        if (t == null || !t.isAlive())
        {
            luring = 0;
            return;
        }
        if (luring > 0)
        {
            luring--;
            Vec3 way = position().subtract(t.position());
            if (way.length() > 1.6)
            {
                t.setDeltaMovement(t.getDeltaMovement().scale(0.6).add(way.normalize().scale(0.16)));
                t.hurtMarked = true;
            }
            ((ServerLevel) level()).sendParticles(ParticleTypes.GLOW, t.getX(), t.getY() + 1, t.getZ(), 2, 0.3, 0.5, 0.3, 0);
            return;
        }
        double d = distanceTo(t);
        if (lureCooldown == 0 && d > 3 && d < 12 && hasLineOfSight(t))
        {
            lureCooldown = 140 + random.nextInt(60);
            luring = LURE_TICKS;
            act(LURE);
            t.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, LURE_TICKS + 20, 0), this);
            playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 1.5f, 0.5f);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        act(BITE);
        return super.doHurtTarget(target);
    }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.GUARDIAN_AMBIENT_LAND; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.GUARDIAN_HURT_LAND; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.GUARDIAN_DEATH_LAND; }
}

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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Furão Faísca (Relâmpago): furão comprido com um raio azul no lombo. Pacífico e rápido; ferido, fica bravo: dá botes
 * elétricos (corre num risco de faíscas) e solta um choque que salta do alvo para mais dois inimigos perto.
 */
public class SparkFerretEntity extends MagickBeast
{
    public static final int ZAP = 0, DASH = 1, ZAP_TICKS = 12, DASH_TICKS = 10;
    private int zapCooldown = 40, dashCooldown = 60, dashLeft;

    public SparkFerretEntity(EntityType<? extends SparkFerretEntity> type, Level level)
    {
        super(type, level);
        xpReward = 3;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.MOVEMENT_SPEED, 0.36)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.3)
        {
            @Override
            public boolean canUse()
            {
                return getHealth() < getMaxHealth() * 0.3f && super.canUse();
            }
        });
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.3, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.9));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(10) == 0)
                level().addParticle(ParticleTypes.ELECTRIC_SPARK, getRandomX(0.4), getY() + 0.4, getRandomZ(0.4), 0, 0.05, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        zapCooldown = Math.max(0, zapCooldown - 1);
        dashCooldown = Math.max(0, dashCooldown - 1);
        LivingEntity t = getTarget();
        if (dashLeft > 0)
        {
            dashLeft--;
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 0.3, getZ(), 4, 0.2, 0.1, 0.2, 0.05);
            for (LivingEntity e : foes(1.2))
            {
                e.hurt(damageSources().mobAttack(this), 4f);
                e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 40), this);
                dashLeft = 0;
            }
            return;
        }
        if (t == null || !t.isAlive())
            return;
        double d = distanceTo(t);
        if (dashCooldown == 0 && d > 3 && d < 10 && onGround())
        {
            dashCooldown = 80 + random.nextInt(40);
            dashLeft = DASH_TICKS;
            act(DASH);
            Vec3 dir = t.position().subtract(position()).multiply(1, 0, 1).normalize();
            setDeltaMovement(dir.x * 1.3, 0.25, dir.z * 1.3);
            playSound(SoundEvents.FOX_SCREECH, 1f, 1.4f);
        }
        else if (zapCooldown == 0 && d < 8 && hasLineOfSight(t))
        {
            zapCooldown = 70 + random.nextInt(30);
            act(ZAP);
            chain(server, t);
        }
    }

    /** O choque: do furão ao alvo, e dele a até dois inimigos perto. */
    private void chain(ServerLevel server, LivingEntity first)
    {
        List<LivingEntity> hit = new ArrayList<>();
        Vec3 from = position().add(0, 0.5, 0);
        LivingEntity cur = first;
        float dmg = 5f;
        while (cur != null && hit.size() < 3)
        {
            hit.add(cur);
            SpellFx.crackle(server, SpellElement.LIGHTNING, from, cur.getBoundingBox().getCenter(), random);
            cur.hurt(damageSources().indirectMagic(this, this), dmg);
            cur.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 60), this);
            from = cur.getBoundingBox().getCenter();
            dmg -= 1.5f;
            LivingEntity last = cur;
            cur = null;
            for (LivingEntity e : foes(last.position(), 5))
                if (!hit.contains(e) && (cur == null || e.distanceToSqr(last) < cur.distanceToSqr(last)))
                    cur = e;
        }
        playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.6f, 1.8f);
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
            victim.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 30), this);
        return hit;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.FOX_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.FOX_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.FOX_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 1.3f + random.nextFloat() * 0.2f;
    }
}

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

/** Sentinela de Vitral (Luz): a lente da cabeça junta a luz e, depois de um instante, dispara um raio que cega. */
public class GlassSentinelEntity extends MagickBeast implements Enemy
{
    public static final int BEAM = 0, BEAM_TICKS = 30, CHARGE = 22;
    private int beamCooldown = 60, firing;
    private LivingEntity aimed;

    public GlassSentinelEntity(EntityType<? extends GlassSentinelEntity> type, Level level)
    {
        super(type, level);
        xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 6).add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.KNOCKBACK_RESISTANCE, 0.5).add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10f));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        beamCooldown = Math.max(0, beamCooldown - 1);
        if (firing > 0)
        {
            firing--;
            Vec3 eye = getEyePosition();
            if (aimed != null)
                getLookControl().setLookAt(aimed);
            if (firing > BEAM_TICKS - CHARGE)
                server.sendParticles(ParticleTypes.END_ROD, eye.x, eye.y, eye.z, 2, 0.4, 0.4, 0.4, -0.05);
            else if (firing == BEAM_TICKS - CHARGE && aimed != null && aimed.isAlive() && hasLineOfSight(aimed))
            {
                Vec3 to = aimed.getEyePosition().subtract(eye);
                for (double s = 0; s < to.length(); s += 0.4)
                {
                    Vec3 p = eye.add(to.normalize().scale(s));
                    server.sendParticles(ParticleTypes.END_ROD, p.x, p.y, p.z, 1, 0, 0, 0, 0);
                }
                aimed.hurt(damageSources().indirectMagic(this, this), 8f);
                aimed.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0), this);
                if (aimed.isInvertedHealAndHarm())
                    aimed.setSecondsOnFire(4);
                playSound(SoundEvents.BEACON_POWER_SELECT, 1.5f, 1.8f);
            }
            return;
        }
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && beamCooldown == 0 && distanceTo(t) > 3 && distanceTo(t) < 18 && hasLineOfSight(t))
        {
            beamCooldown = 100 + random.nextInt(40);
            firing = BEAM_TICKS;
            aimed = t;
            act(BEAM);
            playSound(SoundEvents.BEACON_ACTIVATE, 1f, 2f);
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.GLASS_HIT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.GLASS_BREAK; }
}

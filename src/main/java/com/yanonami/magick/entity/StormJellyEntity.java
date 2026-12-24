package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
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
 * Água-viva Tempestade (Relâmpago): um sino de nuvem que flutua no céu arrastando tentáculos de raio. Paira sobre o
 * alvo e descarrega um raio pelos tentáculos em quem estiver embaixo (dano e choque).
 */
public class StormJellyEntity extends MagickBeast implements Enemy
{
    public static final int SHOCK = 0, SHOCK_TICKS = 24;
    private static final int CHARGE = 14;
    private int shockCooldown = 60, shockLeft;
    private Vec3 drift;

    public StormJellyEntity(EntityType<? extends StormJellyEntity> type, Level level)
    {
        super(type, level);
        setNoGravity(true);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FOLLOW_RANGE, 28);
    }

    @Override
    protected void registerGoals()
    {
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(6) == 0)
                level().addParticle(ParticleTypes.ELECTRIC_SPARK, getRandomX(0.6), getY() + random.nextDouble() * 0.8, getRandomZ(0.6), 0, -0.05, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        shockCooldown = Math.max(0, shockCooldown - 1);
        LivingEntity t = getTarget();
        Vec3 goal;
        if (t != null && t.isAlive())
            goal = t.position().add(0, 4.5, 0);
        else
        {
            if (drift == null || tickCount % 120 == 0 || drift.distanceToSqr(position()) < 2)
                drift = position().add(random.nextGaussian() * 8, 0, random.nextGaussian() * 8);
            goal = new Vec3(drift.x, groundBelow(drift.add(0, 6, 0)) + 6, drift.z);
        }
        flyToward(goal, shockLeft > 0 ? 0.05 : 0.25);
        if (shockLeft > 0)
        {
            shockTick(server);
            return;
        }
        if (t != null && t.isAlive() && shockCooldown == 0 && t.position().subtract(position()).horizontalDistance() < 2.5
                && getY() - t.getY() < 7)
        {
            shockCooldown = 70 + random.nextInt(30);
            shockLeft = SHOCK_TICKS;
            act(SHOCK);
            playSound(SoundEvents.BEACON_POWER_SELECT, 1f, 1.8f);
        }
    }

    /** Carrega e descarrega pelos tentáculos: uma coluna de raio até o chão. */
    private void shockTick(ServerLevel server)
    {
        shockLeft--;
        int t = SHOCK_TICKS - shockLeft;
        double ground = groundBelow(position());
        if (t < CHARGE)
        {
            server.sendParticles(SpellFx.spark(SpellElement.LIGHTNING, true, 0.6f), getX(), getY() + 0.3, getZ(), 3, 0.4, 0.2, 0.4, 0.02);
            return;
        }
        if (t == CHARGE)
        {
            playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 1.2f, 1.4f);
            for (double y = getY(); y > ground; y -= 0.5)
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), y, getZ(), 3, 0.25, 0.1, 0.25, 0.1);
            SpellFx.impact(server, SpellElement.LIGHTNING, new Vec3(getX(), ground + 0.1, getZ()), 1.6f);
            for (LivingEntity e : foes(new Vec3(getX(), ground, getZ()), 2.2))
                if (e.getY() < getY())
                {
                    e.hurt(damageSources().indirectMagic(this, this), 7f);
                    e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 80, 1), this);
                    e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), this);
                }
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
        return SoundEvents.BEACON_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.SLIME_HURT_SMALL;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.BEACON_DEACTIVATE;
    }

    @Override
    public float getVoicePitch()
    {
        return 1.6f;
    }
}

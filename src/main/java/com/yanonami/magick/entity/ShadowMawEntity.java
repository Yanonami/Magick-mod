package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Bocarra Sombria (Morte): fera sem olhos, de pelo preto, cuja cabeça é uma bocarra que brilha
 * verde-água. Caça em bando à noite: quando uma acha a presa, chama as outras. A mordida rouba
 * vida (ela se cura) e às vezes causa Decomposição. Queima no sol, como os mortos-vivos.
 */
public class ShadowMawEntity extends Monster
{
    private static final float LIFE_STEAL = 0.6f;

    /** Cliente: quando ela escancarou a boca à toa (bocejo/rosnado), só visual. */
    private int yawnStart = Integer.MIN_VALUE / 2;

    public ShadowMawEntity(EntityType<? extends ShadowMawEntity> type, Level level)
    {
        super(type, level);
        xpReward = 7;
        setMaxUpStep(1f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 22)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.4f));
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.3, true));
        goalSelector.addGoal(5, new FollowAlphaGoal());
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public MobType getMobType()
    {
        return MobType.UNDEAD;
    }

    /** Sem presa, o bando anda atrás do Alfa de Mil Olhos mais perto. */
    private class FollowAlphaGoal extends Goal
    {
        private @Nullable ShadowAlphaEntity alpha;

        FollowAlphaGoal()
        {
            setFlags(java.util.EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse()
        {
            if (getTarget() != null)
                return false;
            alpha = level().getEntitiesOfClass(ShadowAlphaEntity.class, getBoundingBox().inflate(24)).stream()
                    .min(java.util.Comparator.comparingDouble(a -> a.distanceToSqr(ShadowMawEntity.this))).orElse(null);
            return alpha != null && distanceToSqr(alpha) > 36;
        }

        @Override
        public boolean canContinueToUse()
        {
            return alpha != null && alpha.isAlive() && getTarget() == null && distanceToSqr(alpha) > 12;
        }

        @Override
        public void tick()
        {
            if (alpha != null && tickCount % 10 == 0)
                getNavigation().moveTo(alpha, 1.1);
        }
    }

    /** O bando: quem acha a presa chama as outras bocarras por perto. */
    @Override
    public void setTarget(@Nullable LivingEntity target)
    {
        boolean fresh = target != null && getTarget() == null;
        super.setTarget(target);
        if (fresh && !level().isClientSide)
        {
            for (ShadowMawEntity other : level().getEntitiesOfClass(ShadowMawEntity.class, getBoundingBox().inflate(20)))
                if (other != this && other.getTarget() == null)
                    other.setTarget(target);
            playSound(SoundEvents.WOLF_HOWL, 1.2f, 0.55f);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
        {
            heal((float) getAttributeValue(Attributes.ATTACK_DAMAGE) * LIFE_STEAL);
            if (random.nextFloat() < 0.3f)
                victim.addEffect(new MobEffectInstance(ModEffects.DECAY.get(), 80, 0), this);
            playSound(SoundEvents.EVOKER_FANGS_ATTACK, 0.8f, 0.7f);
            if (level() instanceof ServerLevel server)
            {
                // A vida roubada voando da vítima para a boca.
                Vec3 from = victim.getBoundingBox().getCenter(), to = position().add(0, 0.7, 0);
                for (int i = 0; i < 6; i++)
                {
                    Vec3 p = from.lerp(to, i / 6.0);
                    server.sendParticles(SpellFx.mote(SpellElement.DEATH, 1f), p.x, p.y, p.z, 1, 0.05, 0.05, 0.05, 0);
                }
                server.sendParticles(ParticleTypes.SCULK_SOUL, to.x, to.y, to.z, 2, 0.2, 0.2, 0.2, 0.02);
            }
        }
        return hit;
    }

    @Override
    public void aiStep()
    {
        if (isAlive() && isSunBurnTick())
            setSecondsOnFire(8);
        super.aiStep();
        if (!level().isClientSide)
            return;
        if (random.nextInt(400) == 0)
            yawnStart = tickCount;
        // Brilho verde-água escapando da boca.
        if (random.nextInt(6) == 0)
        {
            float yaw = yBodyRot * Mth.DEG_TO_RAD;
            Vec3 mouth = position().add(-Mth.sin(yaw) * 0.75, 0.7, Mth.cos(yaw) * 0.75);
            level().addParticle(SpellFx.mote(SpellElement.DEATH, 0.6f), mouth.x, mouth.y, mouth.z, 0, -0.01, 0);
        }
    }

    /** Progresso (0..1) do bocejo/rosnado à toa, ou 0. */
    public float yawnAnim(float age)
    {
        float t = (age - yawnStart) / 30f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.WOLF_STEP, 0.15f, 0.7f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.WOLF_GROWL;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.WOLF_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WOLF_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 0.55f;
    }
}

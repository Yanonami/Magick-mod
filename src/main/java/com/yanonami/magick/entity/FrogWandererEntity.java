package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Andarilho Sapo (Água): espadachim sapo de capuz e manto que vive nos pântanos.
 * Neutro: só briga com quem o atacar (e os andarilhos por perto vêm ajudar). Quando briga, saca a
 * katana das costas, pula de longe em cima do alvo e puxa quem foge com a língua.
 */
public class FrogWandererEntity extends PathfinderMob
{
    /** Alvo da língua (-1 = língua guardada). */
    private static final EntityDataAccessor<Integer> TONGUE = SynchedEntityData.defineId(FrogWandererEntity.class, EntityDataSerializers.INT);

    private static final byte LEAP_EVENT = 60;
    public static final int TONGUE_TICKS = 12;
    private static final int LEAP_COOLDOWN = 70, TONGUE_COOLDOWN = 90;

    private int leapCooldown = 30, tongueCooldown = 50, tongueLeft;
    /** Cliente: quando começou o pulo e quando a língua saiu. */
    private int leapStart = Integer.MIN_VALUE / 2, tongueStart = Integer.MIN_VALUE / 2;
    private int lastTongue = -1;

    public FrogWandererEntity(EntityType<? extends FrogWandererEntity> type, Level level)
    {
        super(type, level);
        xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(TONGUE, -1);
    }

    public int tongueTarget()
    {
        return entityData.get(TONGUE);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.35, true));
        goalSelector.addGoal(4, new RandomStrollGoal(this, 0.7));
        goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    public boolean canBreatheUnderwater()
    {
        return true;
    }

    @Override
    protected int calculateFallDamage(float distance, float multiplier)
    {
        return super.calculateFallDamage(distance, multiplier) - 6; // pernas de sapo
    }

    // ---------- golpes ----------

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
            playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 0.8f, 1.2f);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            clientEffects();
            return;
        }
        if (leapCooldown > 0)
            leapCooldown--;
        if (tongueCooldown > 0)
            tongueCooldown--;
        LivingEntity target = getTarget();
        if (tongueLeft > 0)
            tongueTick();
        else if (target != null && target.isAlive() && hasLineOfSight(target))
        {
            double d = distanceTo(target);
            if (tongueCooldown == 0 && d > 3.5 && d < 9)
                startTongue(target);
            else if (leapCooldown == 0 && onGround() && d > 4 && d < 11)
                leap(target);
        }
    }

    /** Pulo longo de sapo em cima do alvo. */
    private void leap(LivingEntity target)
    {
        leapCooldown = LEAP_COOLDOWN + random.nextInt(30);
        Vec3 to = target.position().subtract(position());
        Vec3 flat = new Vec3(to.x, 0, to.z);
        double d = flat.length();
        Vec3 dir = flat.scale(1 / d);
        double speed = Math.min(1.25, 0.35 + d * 0.11);
        setDeltaMovement(dir.x * speed, 0.55 + Math.max(0, to.y) * 0.08, dir.z * speed);
        hasImpulse = true;
        level().broadcastEntityEvent(this, LEAP_EVENT);
        playSound(SoundEvents.FROG_LONG_JUMP, 1.2f, 0.8f);
    }

    private void startTongue(LivingEntity target)
    {
        tongueCooldown = TONGUE_COOLDOWN + random.nextInt(40);
        tongueLeft = TONGUE_TICKS;
        entityData.set(TONGUE, target.getId());
        playSound(SoundEvents.FROG_TONGUE, 1.5f, 0.8f);
    }

    /** A língua estica até o alvo, gruda no meio do caminho e puxa ele para perto. */
    private void tongueTick()
    {
        tongueLeft--;
        Entity e = level().getEntity(tongueTarget());
        getNavigation().stop();
        if (e instanceof LivingEntity target)
        {
            getLookControl().setLookAt(target, 60f, 60f);
            if (tongueLeft == TONGUE_TICKS / 2 && target.distanceTo(this) < 10)
            {
                Vec3 pull = position().subtract(target.position()).normalize();
                double strength = Math.min(1.4, target.distanceTo(this) * 0.18);
                target.setDeltaMovement(pull.x * strength, 0.35, pull.z * strength);
                target.hurtMarked = true;
                target.hurt(damageSources().mobAttack(this), 2f);
                playSound(SoundEvents.SLIME_SQUISH, 1f, 0.7f);
            }
        }
        if (tongueLeft == 0)
            entityData.set(TONGUE, -1);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == LEAP_EVENT)
            leapStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do pulo, ou 0. */
    public float leapAnim(float age)
    {
        float t = (age - leapStart) / 16f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Quanto a língua está esticada (0..1..0), ou 0. */
    public float tongueAnim(float age)
    {
        if (tongueTarget() < 0)
            return 0f;
        float t = (age - tongueStart) / TONGUE_TICKS;
        if (t < 0f || t > 1f)
            return 0f;
        return t < 0.45f ? t / 0.45f : 1f - (t - 0.45f) / 0.55f;
    }

    private void clientEffects()
    {
        int tongue = tongueTarget();
        if (tongue != lastTongue)
        {
            if (tongue >= 0)
                tongueStart = tickCount;
            lastTongue = tongue;
        }
        // Pingos do pântano e um brilho d'água de vez em quando.
        if (random.nextInt(30) == 0)
            level().addParticle(ParticleTypes.DRIPPING_WATER, getRandomX(0.4), getY() + 0.9, getRandomZ(0.4), 0, 0, 0);
        if (random.nextInt(40) == 0)
            level().addParticle(SpellFx.mote(SpellElement.WATER, 0.7f), getRandomX(0.6), getRandomY(), getRandomZ(0.6), 0, 0.02, 0);
        // Poeira e respingo ao pousar do pulo.
        float leap = leapAnim(tickCount);
        if (leap > 0.5f && onGround() && random.nextInt(2) == 0)
            level().addParticle(ParticleTypes.SPLASH, getRandomX(0.8), getY() + 0.1, getRandomZ(0.8), 0, 0.1, 0);
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.FROG_STEP, 0.6f, 0.8f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.FROG_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.FROG_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.FROG_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 0.75f;
    }
}

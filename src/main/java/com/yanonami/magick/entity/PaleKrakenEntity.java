package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Kraken Pálido (Água, mini-chefe): fera blindada de placas claras das águas fundas do oceano.
 * Agarra quem chega perto com os dois braços longos e o arrasta para o fundo (bater nele com força
 * faz soltar); de longe, dispara rajadas de jatos d'água. Tem barra de vida de chefe.
 */
public class PaleKrakenEntity extends Monster
{
    private static final EntityDataAccessor<Integer> GRABBED = SynchedEntityData.defineId(PaleKrakenEntity.class, EntityDataSerializers.INT);

    private static final byte JET_EVENT = 60;
    private static final int GRAB_TICKS = 70, GRAB_COOLDOWN = 140, JET_COOLDOWN = 90;
    private static final float ESCAPE_DAMAGE = 12f;

    private final MiniBossBar bossBar = new MiniBossBar(this, BossEvent.BossBarColor.BLUE, 40);
    private int grabLeft, grabCooldown = 40, jetCooldown = 60, jetsQueued, jetDelay;
    private float damageWhileGrabbing;
    /** Cliente: quando disparou (a mandíbula abre). */
    private int jetStart = Integer.MIN_VALUE / 2;

    public PaleKrakenEntity(EntityType<? extends PaleKrakenEntity> type, Level level)
    {
        super(type, level);
        xpReward = 50;
        moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02f, 0.1f, true);
        lookControl = new SmoothSwimmingLookControl(this, 10);
        setPathfindingMalus(BlockPathTypes.WATER, 0f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 140)
                .add(Attributes.MOVEMENT_SPEED, 1.1)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(GRABBED, -1);
    }

    /** Cliente: modelo de ilustração do Compêndio (desenhado como se estivesse nadando). */
    private boolean guidePreview;

    public void setGuidePreview()
    {
        guidePreview = true;
    }

    /** Na água (ou na ilustração do Compêndio). */
    public boolean looksWet()
    {
        return guidePreview || isInWater();
    }

    /** Id de quem está agarrado (-1 = ninguém). */
    public int grabbedId()
    {
        return entityData.get(GRABBED);
    }

    @Override
    protected PathNavigation createNavigation(Level level)
    {
        return new WaterBoundPathNavigation(this, level);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.3, true));
        goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1.0, 20));
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, LivingEntity::isInWater));
    }

    // ---------- nadar ----------

    @Override
    public void travel(Vec3 input)
    {
        if (isControlledByLocalInstance() && isInWater())
        {
            moveRelative(getSpeed(), input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.9));
            if (getTarget() == null)
                setDeltaMovement(getDeltaMovement().add(0, -0.004, 0));
        }
        else
            super.travel(input);
    }

    @Override
    public boolean canBreatheUnderwater()
    {
        return true;
    }

    @Override
    public MobType getMobType()
    {
        return MobType.WATER;
    }

    @Override
    public boolean isPushedByFluid()
    {
        return false;
    }

    @Override
    public boolean checkSpawnObstruction(LevelReader level)
    {
        return level.isUnobstructed(this);
    }

    @Override
    public int getMaxHeadXRot()
    {
        return 1;
    }

    @Override
    public int getMaxHeadYRot()
    {
        return 1;
    }

    protected void handleAirSupply(int air)
    {
        // Fora d'água ela sufoca, como as lulas.
        if (isAlive() && !isInWaterOrBubble())
        {
            setAirSupply(air - 1);
            if (getAirSupply() == -20)
            {
                setAirSupply(0);
                hurt(damageSources().drown(), 2f);
            }
        }
        else
            setAirSupply(300);
    }

    @Override
    public void baseTick()
    {
        int air = getAirSupply();
        super.baseTick();
        handleAirSupply(air);
    }

    /** Regra de nascimento: água funda, longe de outro kraken, e rara. */
    public static boolean checkSpawn(EntityType<PaleKrakenEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (level.getDifficulty() == Difficulty.PEACEFUL || !level.getFluidState(pos).is(FluidTags.WATER))
            return false;
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return pos.getY() < level.getSeaLevel() - 14 && random.nextInt(30) == 0
                && level.getEntitiesOfClass(PaleKrakenEntity.class, new net.minecraft.world.phys.AABB(pos).inflate(96)).isEmpty();
    }

    // ---------- agarrar ----------

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && grabCooldown == 0 && grabLeft == 0 && target instanceof LivingEntity living)
        {
            grabLeft = GRAB_TICKS;
            damageWhileGrabbing = 0;
            entityData.set(GRABBED, living.getId());
            playSound(SoundEvents.GUARDIAN_ATTACK, 1.2f, 0.6f);
        }
        return hit;
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        boolean hurt = super.hurt(source, amount);
        if (hurt && grabLeft > 0)
        {
            damageWhileGrabbing += amount;
            if (damageWhileGrabbing >= ESCAPE_DAMAGE)
                release();
        }
        return hurt;
    }

    private void release()
    {
        grabLeft = 0;
        grabCooldown = GRAB_COOLDOWN;
        entityData.set(GRABBED, -1);
        playSound(SoundEvents.GUARDIAN_HURT, 1f, 0.5f);
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        bossBar.tick(this);
        if (grabCooldown > 0)
            grabCooldown--;
        if (jetCooldown > 0)
            jetCooldown--;
        if (grabLeft > 0)
            holdVictim();

        // Rajada de jatos d'água de longe.
        LivingEntity target = getTarget();
        if (jetsQueued > 0 && --jetDelay <= 0)
        {
            if (target != null && target.isAlive())
                shootJet(target);
            jetsQueued--;
            jetDelay = 6;
        }
        else if (jetsQueued == 0 && jetCooldown == 0 && grabLeft == 0 && target != null && hasLineOfSight(target))
        {
            double d = distanceTo(target);
            if (d > 6 && d < 22)
            {
                jetsQueued = 3;
                jetDelay = 8;
                jetCooldown = JET_COOLDOWN + random.nextInt(40);
                level().broadcastEntityEvent(this, JET_EVENT);
            }
        }
    }

    /** Segura a vítima na frente da boca, arrasta para o fundo e machuca de tempos em tempos. */
    private void holdVictim()
    {
        Entity e = level().getEntity(grabbedId());
        if (!(e instanceof LivingEntity victim) || !victim.isAlive() || victim.distanceTo(this) > 10)
        {
            release();
            return;
        }
        grabLeft--;
        Vec3 look = Vec3.directionFromRotation(getXRot(), getYRot());
        Vec3 hold = position().add(0, getBbHeight() * 0.3, 0).add(look.scale(getBbWidth() * 0.75 + 0.6));
        Vec3 pull = hold.subtract(victim.position()).scale(0.3);
        victim.setDeltaMovement(pull.x, pull.y - 0.02, pull.z);
        victim.hurtMarked = true;
        victim.fallDistance = 0;
        // Mergulha levando a vítima.
        if (isInWater())
            setDeltaMovement(getDeltaMovement().add(0, -0.02, 0));
        if (grabLeft % 20 == 10)
        {
            victim.hurt(damageSources().mobAttack(this), 3f);
            playSound(SoundEvents.GUARDIAN_FLOP, 1f, 0.6f);
        }
        if (grabLeft == 0)
        {
            grabCooldown = GRAB_COOLDOWN;
            entityData.set(GRABBED, -1);
        }
    }

    private void shootJet(LivingEntity target)
    {
        WaterBoltEntity jet = new WaterBoltEntity(level(), this, false);
        Vec3 look = Vec3.directionFromRotation(getXRot(), getYRot());
        Vec3 mouth = position().add(0, getBbHeight() * 0.5, 0).add(look.scale(getBbWidth() * 0.7));
        jet.setPos(mouth.x, mouth.y, mouth.z);
        Vec3 to = target.getBoundingBox().getCenter().subtract(mouth);
        jet.shoot(to.x, to.y, to.z, 1.15f, 3f);
        level().addFreshEntity(jet);
        playSound(SoundEvents.DROWNED_SHOOT, 1.2f, 0.6f);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == JET_EVENT)
            jetStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) da rajada de jatos, ou 0. */
    public float jetAnim(float age)
    {
        float t = (age - jetStart) / 30f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (!level().isClientSide)
            return;
        // Bolhas e brilho d'água em volta; espuma ao agarrar.
        if (isInWater() && random.nextInt(3) == 0)
            level().addParticle(ParticleTypes.BUBBLE, getRandomX(0.8), getRandomY(), getRandomZ(0.8), 0, 0.05, 0);
        if (random.nextInt(10) == 0)
            level().addParticle(SpellFx.mote(SpellElement.WATER, 1f), getRandomX(1.2), getRandomY(), getRandomZ(1.2), 0, 0.02, 0);
        if (grabbedId() >= 0 && random.nextInt(2) == 0)
        {
            Entity victim = level().getEntity(grabbedId());
            if (victim != null)
                level().addParticle(ParticleTypes.BUBBLE_COLUMN_UP, victim.getRandomX(0.6), victim.getRandomY(), victim.getRandomZ(0.6), 0, 0.1, 0);
        }
    }

    // ---------- chefe ----------

    @Override
    public void die(DamageSource source)
    {
        super.die(source);
        bossBar.clear();
    }

    @Override
    public void remove(RemovalReason reason)
    {
        bossBar.clear();
        super.remove(reason);
    }

    @Override
    public boolean removeWhenFarAway(double distance)
    {
        return false;
    }

    // ---------- sons ----------

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return isInWater() ? SoundEvents.ELDER_GUARDIAN_AMBIENT : SoundEvents.ELDER_GUARDIAN_AMBIENT_LAND;
    }

    @Override
    public int getAmbientSoundInterval()
    {
        return 160;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.ELDER_GUARDIAN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.ELDER_GUARDIAN_DEATH;
    }

    @Override
    protected SoundEvent getSwimSound()
    {
        return SoundEvents.DOLPHIN_SWIM;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 0.7f;
    }

    @Override
    public boolean isPersistenceRequired()
    {
        return true;
    }
}

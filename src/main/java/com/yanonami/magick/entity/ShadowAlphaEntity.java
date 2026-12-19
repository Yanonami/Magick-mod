package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Alfa de Mil Olhos (Morte): o líder do bando de Bocarras Sombrias. Fera alta e corcunda de pelo
 * feito de fios, coberta de olhos que brilham. Nasce com o bando, que anda atrás dele.
 * Quando acha a presa, uiva: o bando todo ataca, mais forte e mais rápido. O olhar dos mil olhos
 * deixa a vítima na Escuridão e fraca; a mordida acerta quem estiver na frente; se o bando
 * diminui, ele uiva e chama mais Bocarras das sombras. Queima no sol.
 */
public class ShadowAlphaEntity extends Monster
{
    private static final byte HOWL_EVENT = 60, GAZE_EVENT = 61;
    private static final int GAZE_COOLDOWN = 140, CALL_COOLDOWN = 700;

    private int gazeCooldown = 80, callCooldown = 200;
    /** Cliente: quando uivou e quando lançou o olhar. */
    private int howlStart = Integer.MIN_VALUE / 2, gazeStart = Integer.MIN_VALUE / 2;

    public ShadowAlphaEntity(EntityType<? extends ShadowAlphaEntity> type, Level level)
    {
        super(type, level);
        xpReward = 30;
        setMaxUpStep(1.2f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 70)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.25, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 14f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public MobType getMobType()
    {
        return MobType.UNDEAD;
    }

    /** Nasce com o bando: 2 a 3 Bocarras em volta. */
    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                                  @Nullable SpawnGroupData data, @Nullable CompoundTag tag)
    {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        if (reason != MobSpawnType.SPAWN_EGG && level instanceof ServerLevel server)
            spawnPack(server, 2 + random.nextInt(2));
        return result;
    }

    private int spawnPack(ServerLevel server, int count)
    {
        int made = 0;
        for (int i = 0; i < count; i++)
        {
            ShadowMawEntity maw = ModEntities.SHADOW_MAW.get().create(server);
            if (maw == null)
                break;
            float a = random.nextFloat() * Mth.TWO_PI;
            maw.moveTo(getX() + Mth.cos(a) * 2.5, getY(), getZ() + Mth.sin(a) * 2.5, random.nextFloat() * 360f, 0);
            if (!server.noCollision(maw))
                maw.moveTo(getX(), getY(), getZ());
            maw.finalizeSpawn(server, server.getCurrentDifficultyAt(maw.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            server.addFreshEntity(maw);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, maw.getX(), maw.getY() + 0.5, maw.getZ(), 15, 0.4, 0.4, 0.4, 0.02);
            made++;
        }
        return made;
    }

    private List<ShadowMawEntity> pack()
    {
        return level().getEntitiesOfClass(ShadowMawEntity.class, getBoundingBox().inflate(24), LivingEntity::isAlive);
    }

    /** Achou a presa: uiva, e o bando ataca junto, mais forte e mais rápido. */
    @Override
    public void setTarget(@Nullable LivingEntity target)
    {
        boolean fresh = target != null && getTarget() == null;
        super.setTarget(target);
        if (fresh && !level().isClientSide)
            howl(target);
    }

    private void howl(LivingEntity target)
    {
        level().broadcastEntityEvent(this, HOWL_EVENT);
        playSound(SoundEvents.WOLF_HOWL, 2.5f, 0.4f);
        for (ShadowMawEntity maw : pack())
        {
            maw.setTarget(target);
            maw.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 300, 0));
            maw.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0));
        }
    }

    @Override
    public void aiStep()
    {
        if (isAlive() && isSunBurnTick())
            setSecondsOnFire(8);
        super.aiStep();
        if (level().isClientSide)
        {
            clientEffects();
            return;
        }
        if (gazeCooldown > 0)
            gazeCooldown--;
        if (callCooldown > 0)
            callCooldown--;
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive())
            return;
        // O olhar dos mil olhos.
        if (gazeCooldown == 0 && distanceTo(target) < 18 && hasLineOfSight(target))
        {
            gazeCooldown = GAZE_COOLDOWN + random.nextInt(60);
            level().broadcastEntityEvent(this, GAZE_EVENT);
            target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0), this);
            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 0), this);
            playSound(SoundEvents.WARDEN_HEARTBEAT, 2f, 0.7f);
            playSound(SoundEvents.SCULK_SHRIEKER_SHRIEK, 0.6f, 1.6f);
        }
        // Bando pequeno? Chama mais das sombras.
        if (callCooldown == 0 && pack().size() < 2 && level() instanceof ServerLevel server)
        {
            callCooldown = CALL_COOLDOWN;
            if (spawnPack(server, 2) > 0)
                howl(target);
        }
    }

    /** A mordida também acerta (com metade do dano) quem estiver logo na frente. */
    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1.2f, 0.5f);
            Vec3 look = Vec3.directionFromRotation(0, getYRot());
            float damage = (float) getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.5f;
            for (LivingEntity other : level().getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(1.5),
                    e -> e != target && e != this && !(e instanceof ShadowMawEntity) && e.isAlive()))
                if (other.position().subtract(position()).normalize().dot(look) > 0.3)
                    other.hurt(damageSources().mobAttack(this), damage);
            if (target instanceof LivingEntity victim && random.nextFloat() < 0.4f)
                victim.addEffect(new MobEffectInstance(ModEffects.DECAY.get(), 100, 0), this);
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == HOWL_EVENT)
            howlStart = tickCount;
        else if (id == GAZE_EVENT)
            gazeStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do uivo, ou 0. */
    public float howlAnim(float age)
    {
        float t = (age - howlStart) / 40f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do olhar, ou 0. */
    public float gazeAnim(float age)
    {
        float t = (age - gazeStart) / 30f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    private void clientEffects()
    {
        if (random.nextInt(3) == 0)
            level().addParticle(SpellFx.mote(SpellElement.DEATH, 0.8f), getRandomX(0.8), getRandomY(), getRandomZ(0.8), 0, 0.02, 0);
        float gaze = gazeAnim(tickCount);
        if (gaze > 0f && gaze < 0.6f)
            for (int i = 0; i < 4; i++)
                level().addParticle(ParticleTypes.GLOW, getRandomX(1.2), getRandomY(), getRandomZ(1.2), 0, 0.03, 0);
        if (howlAnim(tickCount) > 0f && random.nextInt(2) == 0)
            level().addParticle(ParticleTypes.SCULK_SOUL, getX(), getY() + 1.8, getZ(), 0, 0.06, 0);
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.WOLF_STEP, 0.4f, 0.5f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.WARDEN_AMBIENT;
    }

    @Override
    public int getAmbientSoundInterval()
    {
        return 140;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.WOLF_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WARDEN_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 0.6f;
    }
}

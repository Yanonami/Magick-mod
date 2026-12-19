package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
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

/**
 * Aranha-Frigideira (Fogo): uma frigideira de ferro com um ovo fritando, andando em oito pernas.
 * De dia é neutra (só revida); no escuro caça jogadores. Pula, bate com a frigideira (empurra longe)
 * e cospe óleo fervente, que soma Queimadura. Algumas vêm com a boca do fogão acesa embaixo:
 * deixam brasas pelo caminho e põem fogo em quem acertam.
 */
public class PanSpiderEntity extends Monster
{
    private static final EntityDataAccessor<Boolean> LIT = SynchedEntityData.defineId(PanSpiderEntity.class, EntityDataSerializers.BOOLEAN);

    private static final byte SPIT_EVENT = 60;
    private static final int SPIT_COOLDOWN = 70;
    private static final double SPIT_MIN = 3.5, SPIT_MAX = 10;

    private int spitCooldown = 40;
    /** Cliente: tickCount em que cuspiu (a frigideira inclina para trás e joga o óleo). */
    private int spitStart = Integer.MIN_VALUE / 2;

    public PanSpiderEntity(EntityType<? extends PanSpiderEntity> type, Level level)
    {
        super(type, level);
        xpReward = 6;
        setMaxUpStep(1f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 16)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.ATTACK_KNOCKBACK, 1.2)
                .add(Attributes.ARMOR, 3)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(LIT, false);
    }

    public boolean isLit()
    {
        return entityData.get(LIT);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                                  @Nullable SpawnGroupData data, @Nullable CompoundTag tag)
    {
        entityData.set(LIT, random.nextFloat() < 0.35f);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Lit", isLit());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        entityData.set(LIT, tag.getBoolean("Lit"));
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.42f));
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.15, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        // Como as aranhas: só caça no escuro.
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
                p -> getLightLevelDependentMagicValue() < 0.5f));
    }

    // ---------- ataques ----------

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            playSound(SoundEvents.ANVIL_LAND, 0.35f, 1.9f + random.nextFloat() * 0.2f); // "tóim" da frigideira
            if (isLit())
                target.setSecondsOnFire(3);
        }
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
        if (spitCooldown > 0)
            spitCooldown--;
        LivingEntity target = getTarget();
        if (target != null && spitCooldown == 0 && onGround() && hasLineOfSight(target))
        {
            double d = distanceTo(target);
            if (d > SPIT_MIN && d < SPIT_MAX)
                spit(target);
        }
        // A boca acesa deixa brasas por onde passa.
        if (isLit() && walkAnimation.speed() > 0.15f && random.nextInt(6) == 0 && level() instanceof net.minecraft.server.level.ServerLevel server)
            server.sendParticles(ParticleTypes.SMALL_FLAME, getX(), getY() + 0.05, getZ(), 2, 0.2, 0, 0.2, 0.005);
    }

    /** Joga o óleo fervente da frigideira em arco. */
    private void spit(LivingEntity target)
    {
        spitCooldown = SPIT_COOLDOWN + random.nextInt(30);
        level().broadcastEntityEvent(this, SPIT_EVENT);
        BoilingFlameEntity oil = new BoilingFlameEntity(level(), this);
        Vec3 from = position().add(0, 0.55, 0);
        oil.setPos(from.x, from.y, from.z);
        double dx = target.getX() - from.x, dz = target.getZ() - from.z, dy = target.getY(0.5) - from.y;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        oil.shoot(dx, dy + horizontal * 0.18, dz, 0.85f, 5f);
        level().addFreshEntity(oil);
        playSound(SoundEvents.LAVA_POP, 1f, 1.3f);
        playSound(SoundEvents.GENERIC_SPLASH, 0.4f, 1.6f);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == SPIT_EVENT)
            spitStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) da animação de cuspir, ou 0. */
    public float spitAnim(float age)
    {
        float t = (age - spitStart) / 10f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    private void clientEffects()
    {
        // O ovo fritando: chiado de fumaça e gotas de óleo pulando.
        if (random.nextInt(8) == 0)
            level().addParticle(ParticleTypes.SMOKE, getX() + (random.nextDouble() - 0.5) * 0.4, getY() + 0.55,
                    getZ() + (random.nextDouble() - 0.5) * 0.4, 0, 0.02, 0);
        if (random.nextInt(25) == 0)
            level().addParticle(ParticleTypes.FALLING_LAVA, getX() + (random.nextDouble() - 0.5) * 0.5, getY() + 0.6,
                    getZ() + (random.nextDouble() - 0.5) * 0.5, 0, 0, 0);
        if (isLit())
        {
            if (random.nextInt(2) == 0)
                level().addParticle(ParticleTypes.SMALL_FLAME, getX() + (random.nextDouble() - 0.5) * 0.3, getY() + 0.3,
                        getZ() + (random.nextDouble() - 0.5) * 0.3, 0, 0.01, 0);
            if (random.nextInt(18) == 0)
                level().addParticle(SpellFx.mote(SpellElement.FIRE, 0.6f), getX(), getY() + 0.3, getZ(), 0, 0.03, 0);
        }
    }

    // ---------- natureza do Fogo ----------

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != ModEffects.BURN.get() && super.canBeAffected(effect);
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.SPIDER_STEP, 0.15f, 1.6f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return random.nextBoolean() ? SoundEvents.SPIDER_AMBIENT : SoundEvents.LAVA_POP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.SPIDER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.SPIDER_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 1.5f;
    }

    @Override
    protected float getSoundVolume()
    {
        return 0.6f;
    }
}

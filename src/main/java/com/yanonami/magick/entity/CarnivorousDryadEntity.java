package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Dríade Carnívora (Natureza): mulher-planta com cabeça de planta carnívora.
 * Fica disfarçada de arbusto, parada; quando alguém chega bem perto, se abre e morde.
 * Acordada, puxa quem foge com um cipó e cospe sementes venenosas. Sem ninguém por perto por um
 * tempo, volta a se fechar no arbusto.
 */
public class CarnivorousDryadEntity extends Monster
{
    private static final EntityDataAccessor<Boolean> DISGUISED = SynchedEntityData.defineId(CarnivorousDryadEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> VINE = SynchedEntityData.defineId(CarnivorousDryadEntity.class, EntityDataSerializers.INT);

    private static final byte EMERGE_EVENT = 60, SPIT_EVENT = 61;
    public static final int EMERGE_TICKS = 16, VINE_TICKS = 14;
    private static final double AMBUSH_RANGE = 3.5;
    private static final EntityDimensions BUSH = EntityDimensions.scalable(0.85f, 0.75f);

    private int emerging, calm, vineCooldown = 40, seedCooldown = 50, vineLeft;
    /** Cliente: quando se abriu, quando cuspiu e quando o cipó saiu. */
    private int emergeStart = Integer.MIN_VALUE / 2, spitStart = Integer.MIN_VALUE / 2, vineStart = Integer.MIN_VALUE / 2;
    private int lastVine = -1;

    public CarnivorousDryadEntity(EntityType<? extends CarnivorousDryadEntity> type, Level level)
    {
        super(type, level);
        xpReward = 10;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.FOLLOW_RANGE, 18);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(DISGUISED, true);
        entityData.define(VINE, -1);
    }

    public boolean isDisguised()
    {
        return entityData.get(DISGUISED);
    }

    public int vineTarget()
    {
        return entityData.get(VINE);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (DISGUISED.equals(key))
            refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose)
    {
        return isDisguised() ? BUSH : super.getDimensions(pose);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                                  @Nullable SpawnGroupData data, @Nullable CompoundTag tag)
    {
        // Do ovo ela já nasce acordada (para dar para ver); na natureza, disfarçada.
        entityData.set(DISGUISED, reason != MobSpawnType.SPAWN_EGG);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Disguised", isDisguised());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        entityData.set(DISGUISED, tag.getBoolean("Disguised"));
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.2, true)
        {
            @Override
            public boolean canUse()
            {
                return emerging == 0 && !isDisguised() && super.canUse();
            }
        });
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7)
        {
            @Override
            public boolean canUse()
            {
                return !isDisguised() && super.canUse();
            }
        });
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8f)
        {
            @Override
            public boolean canUse()
            {
                return !isDisguised() && super.canUse();
            }
        });
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        // Disfarçada, só "vê" quem chega bem perto (e não percebe quem anda agachado).
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 5, true, false,
                p -> !isDisguised() || (p.distanceTo(this) < AMBUSH_RANGE && !p.isShiftKeyDown())));
    }

    // ---------- disfarce ----------

    private void emerge()
    {
        entityData.set(DISGUISED, false);
        emerging = EMERGE_TICKS;
        level().broadcastEntityEvent(this, EMERGE_EVENT);
        playSound(SoundEvents.BIG_DRIPLEAF_TILT_DOWN, 1.2f, 0.7f);
        playSound(SoundEvents.AZALEA_LEAVES_BREAK, 1f, 0.8f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.AZALEA_LEAVES.defaultBlockState()),
                    getX(), getY() + 0.5, getZ(), 30, 0.4, 0.4, 0.4, 0.1);
    }

    private void hide()
    {
        entityData.set(DISGUISED, true);
        getNavigation().stop();
        playSound(SoundEvents.AZALEA_LEAVES_PLACE, 1f, 0.8f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.AZALEA_LEAVES.defaultBlockState()),
                    getX(), getY() + 0.5, getZ(), 20, 0.4, 0.4, 0.4, 0.05);
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        boolean hurt = super.hurt(source, amount);
        if (hurt && isDisguised() && !level().isClientSide)
            emerge();
        return hurt;
    }

    @Override
    public boolean isPushable()
    {
        return !isDisguised() && super.isPushable();
    }

    // ---------- ataques ----------

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
            playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1f, 1.3f);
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
        LivingEntity target = getTarget();
        if (isDisguised())
        {
            getNavigation().stop();
            setDeltaMovement(getDeltaMovement().multiply(0, 1, 0));
            if (target != null)
                emerge();
            return;
        }
        if (emerging > 0)
        {
            emerging--;
            getNavigation().stop();
            if (target != null)
                getLookControl().setLookAt(target, 40f, 40f);
            return;
        }
        if (vineCooldown > 0)
            vineCooldown--;
        if (seedCooldown > 0)
            seedCooldown--;

        if (vineLeft > 0)
            vineTick();
        else if (target != null && target.isAlive() && hasLineOfSight(target))
        {
            double d = distanceTo(target);
            if (vineCooldown == 0 && d > 4 && d < 10)
                startVine(target);
            else if (seedCooldown == 0 && d > 3 && d < 14)
                spitSeeds(target);
        }

        // Sem ninguém por perto um tempo, volta a ser arbusto.
        calm = target == null ? calm + 1 : 0;
        if (calm > 200 && onGround())
        {
            calm = 0;
            hide();
        }
    }

    private void startVine(LivingEntity target)
    {
        vineCooldown = 100 + random.nextInt(40);
        vineLeft = VINE_TICKS;
        entityData.set(VINE, target.getId());
        playSound(SoundEvents.VINE_STEP, 1.5f, 0.6f);
        playSound(SoundEvents.FISHING_BOBBER_THROW, 1f, 0.6f);
    }

    /** O cipó chicoteia até o alvo, enrosca e puxa ele para perto da boca. */
    private void vineTick()
    {
        vineLeft--;
        getNavigation().stop();
        if (level().getEntity(vineTarget()) instanceof LivingEntity target)
        {
            getLookControl().setLookAt(target, 60f, 60f);
            if (vineLeft == VINE_TICKS / 2 && target.distanceTo(this) < 11)
            {
                Vec3 pull = position().subtract(target.position()).normalize();
                double strength = Math.min(1.3, target.distanceTo(this) * 0.17);
                target.setDeltaMovement(pull.x * strength, 0.3, pull.z * strength);
                target.hurtMarked = true;
                target.hurt(damageSources().mobAttack(this), 2f);
                playSound(SoundEvents.VINE_BREAK, 1f, 0.6f);
            }
        }
        if (vineLeft == 0)
            entityData.set(VINE, -1);
    }

    private void spitSeeds(LivingEntity target)
    {
        seedCooldown = 60 + random.nextInt(30);
        level().broadcastEntityEvent(this, SPIT_EVENT);
        Vec3 from = position().add(0, getBbHeight() * 0.85, 0);
        for (int i = 0; i < 3; i++)
        {
            PoisonSeedEntity seed = new PoisonSeedEntity(level(), this);
            seed.setPos(from.x, from.y, from.z);
            double dx = target.getX() - from.x, dz = target.getZ() - from.z, dy = target.getY(0.5) - from.y;
            double horizontal = Math.sqrt(dx * dx + dz * dz);
            seed.shoot(dx, dy + horizontal * 0.15, dz, 1.1f, 9f);
            level().addFreshEntity(seed);
        }
        playSound(SoundEvents.LLAMA_SPIT, 1f, 0.7f);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == EMERGE_EVENT)
            emergeStart = tickCount;
        else if (id == SPIT_EVENT)
            spitStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) de se abrir do arbusto; 1 depois de aberta. */
    public float emergeAnim(float age)
    {
        return Mth.clamp((age - emergeStart) / EMERGE_TICKS, 0f, 1f);
    }

    public float spitAnim(float age)
    {
        float t = (age - spitStart) / 12f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Quanto o cipó está esticado (0..1..0), ou 0. */
    public float vineAnim(float age)
    {
        if (vineTarget() < 0)
            return 0f;
        float t = (age - vineStart) / VINE_TICKS;
        if (t < 0f || t > 1f)
            return 0f;
        return t < 0.45f ? t / 0.45f : 1f - (t - 0.45f) / 0.55f;
    }

    private void clientEffects()
    {
        int vine = vineTarget();
        if (vine != lastVine)
        {
            if (vine >= 0)
                vineStart = tickCount;
            lastVine = vine;
        }
        if (!isDisguised() && random.nextInt(14) == 0)
            level().addParticle(SpellFx.mote(SpellElement.NATURE, 0.7f), getRandomX(0.5), getY() + 1.6, getRandomZ(0.5), 0, 0.01, 0);
        if (random.nextInt(40) == 0)
            level().addParticle(ParticleTypes.SPORE_BLOSSOM_AIR, getRandomX(0.6), getY() + 0.8, getRandomZ(0.6), 0, 0, 0);
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.AZALEA_LEAVES_STEP, 0.6f, 0.8f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return isDisguised() ? null : SoundEvents.BIG_DRIPLEAF_TILT_UP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.AZALEA_LEAVES_BREAK;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.BIG_DRIPLEAF_BREAK;
    }
}

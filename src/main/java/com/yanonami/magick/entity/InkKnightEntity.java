package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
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
 * Cavaleiro Nanquim (Morte): cavaleiro de elmo-tinteiro com um pincel-lança.
 * Estoca com o pincel; de longe, sacode o pincel e arremessa bolotas de tinta que pintam o chão
 * com uma poça grudenta (lentidão e cegueira); brigando, vai deixando tinta por onde anda.
 * Bate o pincel no chão e invoca Borrões, bolhas de tinta que lutam ao lado dele.
 */
public class InkKnightEntity extends Monster
{
    private static final byte FLICK_EVENT = 60, SUMMON_EVENT = 61;
    private static final int GLOB_COOLDOWN = 70, SUMMON_COOLDOWN = 500, MAX_BLOBS = 2;

    private int globCooldown = 40, summonCooldown = 60, trailTimer;
    /** Cliente: quando sacudiu o pincel e quando bateu ele no chão. */
    private int flickStart = Integer.MIN_VALUE / 2, summonStart = Integer.MIN_VALUE / 2;

    public InkKnightEntity(EntityType<? extends InkKnightEntity> type, Level level)
    {
        super(type, level);
        xpReward = 12;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.FOLLOW_RANGE, 28);
    }

    /** O cavaleiro e os Borrões: a tinta não gruda neles. */
    public static boolean isInkKin(Entity entity)
    {
        return entity instanceof InkKnightEntity || entity instanceof InkBlobEntity;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != MobEffects.MOVEMENT_SLOWDOWN && effect.getEffect() != MobEffects.BLINDNESS && super.canBeAffected(effect);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10f));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim && random.nextFloat() < 0.4f)
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), this);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(10) == 0)
            {
                // Tinta pingando da ponta do pincel.
                float yaw = yBodyRot * Mth.DEG_TO_RAD;
                Vec3 tip = position().add(Mth.cos(yaw) * -0.38, 2.3, Mth.sin(yaw) * -0.38);
                level().addParticle(ParticleTypes.SQUID_INK, tip.x, tip.y, tip.z, 0, -0.02, 0);
            }
            return;
        }
        if (globCooldown > 0)
            globCooldown--;
        if (summonCooldown > 0)
            summonCooldown--;
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive())
            return;

        // Invoca Borrões.
        if (summonCooldown == 0 && blobCount() < MAX_BLOBS)
            summonBlobs();
        // Bolotas de tinta de longe.
        double d = distanceTo(target);
        if (globCooldown == 0 && d > 5 && d < 16 && hasLineOfSight(target))
            throwGlob(target);
        // Brigando, vai pintando o chão por onde anda.
        if (walkAnimation.speed() > 0.1f && ++trailTimer >= 25)
        {
            trailTimer = 0;
            InkGlobEntity.puddle(level(), position(), this, 1.3f, 100, false);
        }
    }

    private int blobCount()
    {
        return level().getEntitiesOfClass(InkBlobEntity.class, getBoundingBox().inflate(32), b -> b.isOwnedBy(this)).size();
    }

    private void throwGlob(LivingEntity target)
    {
        globCooldown = GLOB_COOLDOWN + random.nextInt(30);
        level().broadcastEntityEvent(this, FLICK_EVENT);
        InkGlobEntity glob = new InkGlobEntity(level(), this);
        Vec3 from = position().add(0, 2.1, 0);
        glob.setPos(from.x, from.y, from.z);
        double dx = target.getX() - from.x, dz = target.getZ() - from.z, dy = target.getY() - from.y;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        glob.shoot(dx, dy + horizontal * 0.2, dz, 1.0f, 4f);
        level().addFreshEntity(glob);
        playSound(SoundEvents.SNOWBALL_THROW, 1f, 0.6f);
        playSound(SoundEvents.GLOW_SQUID_SQUIRT, 0.8f, 1.2f);
    }

    private void summonBlobs()
    {
        summonCooldown = SUMMON_COOLDOWN;
        level().broadcastEntityEvent(this, SUMMON_EVENT);
        playSound(SoundEvents.EVOKER_PREPARE_SUMMON, 0.8f, 1.4f);
        if (!(level() instanceof ServerLevel server))
            return;
        for (int i = blobCount(); i < MAX_BLOBS; i++)
        {
            InkBlobEntity blob = ModEntities.INK_BLOB.get().create(server);
            if (blob == null)
                return;
            float a = random.nextFloat() * Mth.TWO_PI;
            blob.moveTo(getX() + Mth.cos(a) * 1.5, getY(), getZ() + Mth.sin(a) * 1.5, random.nextFloat() * 360f, 0);
            blob.setOwner(this);
            blob.finalizeSpawn(server, server.getCurrentDifficultyAt(blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            server.addFreshEntity(blob);
            server.sendParticles(ParticleTypes.SQUID_INK, blob.getX(), blob.getY() + 0.3, blob.getZ(), 20, 0.3, 0.2, 0.3, 0.05);
        }
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == FLICK_EVENT)
            flickStart = tickCount;
        else if (id == SUMMON_EVENT)
            summonStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) da sacudida do pincel, ou 0. */
    public float flickAnim(float age)
    {
        float t = (age - flickStart) / 12f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do pincel batendo no chão (invocação), ou 0. */
    public float summonAnim(float age)
    {
        float t = (age - summonStart) / 20f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.ARMOR_EQUIP_LEATHER, 0.3f, 0.8f);
        if (random.nextInt(4) == 0)
            playSound(SoundEvents.BOTTLE_EMPTY, 0.2f, 1.6f); // a tinta chacoalhando no elmo
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.PILLAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.GLASS_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.GLASS_BREAK;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 0.8f;
    }
}

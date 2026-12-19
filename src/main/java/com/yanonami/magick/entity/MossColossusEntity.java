package com.yanonami.magick.entity;

import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import com.yanonami.magick.spell.SpellScheduler;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Colosso Musgoso (Terra, mini-chefe): colosso corcunda de rocha e musgo que anda apoiado nos
 * punhos, com um olho gigante cravado no ombro. Lento e quase impossível de empurrar.
 * - Pancada dupla: esmaga o alvo e a onda de choque acerta quem estiver em volta.
 * - Pedregulho: arranca uma pedra musgosa e arremessa; ela estoura em lascas onde cai.
 * - Fileira de espinhos: soca o chão e espinhos de pedra rompem até o alvo.
 * - Olhar Petrificante: o olho brilha e quem ele encara fica quase parado (Lentidão e Fadiga).
 * Com metade da vida, desperta: ruge, espinhos rompem em volta dele e fica mais forte e rápido.
 * Fora de briga, sobre musgo ou grama, se regenera. Tem barra de chefe.
 */
public class MossColossusEntity extends Monster
{
    private static final byte THROW_EVENT = 60, SPIKES_EVENT = 61, GAZE_EVENT = 62, AWAKEN_EVENT = 64;
    public static final int GAZE_TICKS = 34, THROW_TICKS = 24;
    private final MiniBossBar bossBar = new MiniBossBar(this, BossEvent.BossBarColor.GREEN, 48);
    private int throwCooldown = 80, spikesCooldown = 120, gazeCooldown = 160, gazeLeft, throwLeft;
    private LivingEntity gazeTarget;
    private boolean awakened;
    private int throwStart = Integer.MIN_VALUE / 2, spikesStart = Integer.MIN_VALUE / 2,
            gazeStart = Integer.MIN_VALUE / 2, awakenStart = Integer.MIN_VALUE / 2;

    public MossColossusEntity(EntityType<? extends MossColossusEntity> type, Level level)
    {
        super(type, level);
        xpReward = 80;
        setMaxUpStep(1.5f);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 220)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.ARMOR_TOUGHNESS, 4)
                .add(Attributes.ATTACK_DAMAGE, 14)
                .add(Attributes.ATTACK_KNOCKBACK, 1.6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.MOVEMENT_SPEED, 0.22)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    /** Raríssimo, e nunca dois perto um do outro. */
    public static boolean checkSpawn(EntityType<MossColossusEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (level.getDifficulty() == Difficulty.PEACEFUL)
            return false;
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return Monster.checkMonsterSpawnRules(type, level, reason, pos, random) && random.nextInt(30) == 0
                && level.getEntitiesOfClass(MossColossusEntity.class, new AABB(pos).inflate(128)).isEmpty();
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true)
        {
            @Override
            protected double getAttackReachSqr(LivingEntity target)
            {
                return 4.2 * 4.2 + target.getBbWidth();
            }
        });
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 16f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && gazeAnim(tickCount) > 0f && random.nextInt(2) == 0)
        {
            Vec3 eye = position().add(Vec3.directionFromRotation(0, yBodyRot).scale(1.2)).add(0, 2.4, 0);
            level().addParticle(SpellFx.spark(SpellElement.EARTH, true, 0.8f), eye.x, eye.y, eye.z,
                    (random.nextDouble() - 0.5) * 0.2, (random.nextDouble() - 0.5) * 0.2, (random.nextDouble() - 0.5) * 0.2);
        }
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        bossBar.tick(this);
        if (throwCooldown > 0)
            throwCooldown--;
        if (spikesCooldown > 0)
            spikesCooldown--;
        if (gazeCooldown > 0)
            gazeCooldown--;
        if (!awakened && getHealth() < getMaxHealth() / 2)
            awaken();
        LivingEntity target = getTarget();
        // Regenera sobre musgo ou grama, fora de briga.
        if (target == null && tickCount % 20 == 0 && getHealth() < getMaxHealth())
        {
            BlockState below = level().getBlockState(blockPosition().below());
            if (below.is(Blocks.MOSS_BLOCK) || below.is(Blocks.GRASS_BLOCK) || below.is(BlockTags.LEAVES))
                heal(2f);
        }
        if (gazeLeft > 0)
        {
            gazeLeft--;
            gazeTick();
            return;
        }
        if (throwLeft > 0)
        {
            throwLeft--;
            getNavigation().stop();
            if (throwLeft == 8 && target != null && target.isAlive())
                throwRock(target);
            return;
        }
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (gazeCooldown == 0 && d < 20)
        {
            gazeCooldown = 260 + random.nextInt(80);
            gazeLeft = GAZE_TICKS;
            gazeTarget = target;
            level().broadcastEntityEvent(this, GAZE_EVENT);
            playSound(SoundEvents.ENDER_EYE_DEATH, 2f, 0.5f);
        }
        else if (spikesCooldown == 0 && d > 4 && d < 16)
        {
            spikesCooldown = (awakened ? 100 : 160) + random.nextInt(40);
            level().broadcastEntityEvent(this, SPIKES_EVENT);
            playSound(SoundEvents.IRON_GOLEM_ATTACK, 2f, 0.5f);
            Vec3 dir = target.position().subtract(position()).multiply(1, 0, 1).normalize();
            spikeLine(position(), dir, 0, getBlockY() - 1, awakened ? 14 : 11);
        }
        else if (throwCooldown == 0 && d > 6 && d < 24)
        {
            throwCooldown = (awakened ? 80 : 120) + random.nextInt(40);
            throwLeft = THROW_TICKS;
            level().broadcastEntityEvent(this, THROW_EVENT);
            playSound(SoundEvents.STONE_BREAK, 2f, 0.5f);
        }
    }

    private void throwRock(LivingEntity target)
    {
        ColossusRockEntity rock = new ColossusRockEntity(level(), this);
        rock.setPos(getX(), getY() + 3.2, getZ());
        Vec3 to = target.position().subtract(rock.position());
        double flat = Math.sqrt(to.x * to.x + to.z * to.z);
        rock.shoot(to.x, to.y + flat * 0.25, to.z, 1.2f, 2f);
        level().addFreshEntity(rock);
        playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 1.5f, 0.6f);
    }

    /** Ergue espinhos de pedra em linha, um depois do outro, seguindo o relevo. */
    private void spikeLine(Vec3 origin, Vec3 dir, int index, int lastY, int count)
    {
        if (index >= count || isRemoved() || !(level() instanceof ServerLevel server))
            return;
        Vec3 p = origin.add(dir.scale(2.5 + index * 1.15));
        BlockPos ground = EarthFx.findGround(server, BlockPos.containing(p.x, lastY, p.z), 2, 3);
        if (ground == null)
            return;
        BlockState material = EarthFx.material(server, ground);
        server.addFreshEntity(new StoneSpikeEntity(server, this, p.x, ground.getY() + 1, p.z, material));
        EarthFx.crack(server, material, new Vec3(p.x, ground.getY() + 1, p.z), 10, 0.3);
        SpellScheduler.schedule(2, () -> spikeLine(origin, dir, index + 1, ground.getY(), count));
    }

    /** Olhar Petrificante: carrega e, no fim, quem ele encara fica quase parado. */
    private void gazeTick()
    {
        getNavigation().stop();
        if (gazeTarget == null || !gazeTarget.isAlive())
            return;
        getLookControl().setLookAt(gazeTarget, 30f, 30f);
        if (gazeLeft == 0 && hasLineOfSight(gazeTarget) && distanceTo(gazeTarget) < 24)
        {
            gazeTarget.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 3), this);
            gazeTarget.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, 2), this);
            gazeTarget.hurt(damageSources().indirectMagic(this, this), 4f);
            playSound(SoundEvents.STONE_PLACE, 2f, 0.5f);
            if (level() instanceof ServerLevel server)
                server.sendParticles(EarthFx.dust(Blocks.STONE.defaultBlockState()), gazeTarget.getX(), gazeTarget.getY() + 1, gazeTarget.getZ(),
                        30, 0.4, 0.6, 0.4, 0.05);
        }
    }

    /** Despertar: espinhos rompem em volta e ele fica mais forte e rápido. */
    private void awaken()
    {
        awakened = true;
        level().broadcastEntityEvent(this, AWAKEN_EVENT);
        playSound(SoundEvents.RAVAGER_ROAR, 3f, 0.4f);
        addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 120, 0));
        addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 120, 0));
        if (level() instanceof ServerLevel server)
            for (int i = 0; i < 10; i++)
            {
                double a = i * Math.PI * 2 / 10;
                Vec3 p = position().add(Math.cos(a) * 3.5, 0, Math.sin(a) * 3.5);
                BlockPos ground = EarthFx.findGround(server, BlockPos.containing(p.x, getBlockY() - 1, p.z), 2, 3);
                if (ground != null)
                    server.addFreshEntity(new StoneSpikeEntity(server, this, p.x, ground.getY() + 1, p.z, EarthFx.material(server, ground)));
            }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && level() instanceof ServerLevel server)
        {
            // Onda de choque da pancada.
            Vec3 at = target.position();
            BlockPos ground = EarthFx.findGround(server, target.blockPosition().below(), 1, 2);
            EarthFx.crack(server, EarthFx.material(server, ground), at, 30, 1.2);
            server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, false, 3f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(2.5, 1, 2.5),
                    e -> e != this && e != target && e.isAlive()))
            {
                e.hurt(damageSources().mobAttack(this), 6f);
                Vec3 out = e.position().subtract(at).multiply(1, 0, 1).normalize();
                e.setDeltaMovement(e.getDeltaMovement().add(out.x * 0.6, 0.35, out.z * 0.6));
                e.hurtMarked = true;
            }
        }
        return hit;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Awakened", awakened);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        awakened = tag.getBoolean("Awakened");
    }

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

    @Override
    public void handleEntityEvent(byte id)
    {
        switch (id)
        {
            case THROW_EVENT -> throwStart = tickCount;
            case SPIKES_EVENT -> spikesStart = tickCount;
            case GAZE_EVENT -> gazeStart = tickCount;
            case AWAKEN_EVENT -> awakenStart = tickCount;
            default -> super.handleEntityEvent(id);
        }
    }

    private static float progress(float age, int start, float length)
    {
        float t = (age - start) / length;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do arremesso de pedregulho, ou 0. */
    public float throwAnim(float age)
    {
        return progress(age, throwStart, THROW_TICKS);
    }

    /** Progresso (0..1) do soco no chão (espinhos), ou 0. */
    public float spikesAnim(float age)
    {
        return progress(age, spikesStart, 20f);
    }

    /** Progresso (0..1) do Olhar Petrificante, ou 0. */
    public float gazeAnim(float age)
    {
        return progress(age, gazeStart, GAZE_TICKS);
    }

    /** Progresso (0..1) do rugido de despertar, ou 0. */
    public float awakenAnim(float age)
    {
        return progress(age, awakenStart, 40f);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.WARDEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.STONE_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.RAVAGER_STEP, 1f, 0.5f);
        playSound(SoundEvents.MOSS_STEP, 1f, 0.6f);
    }

    @Override
    public float getVoicePitch()
    {
        return 0.5f;
    }
}

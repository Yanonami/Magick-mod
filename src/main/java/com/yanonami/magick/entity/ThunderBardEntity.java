package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Bardo Trovejante (Raio, mini-chefe): bardo dracônico enorme, de chifres com pontas de raio, que toca
 * um alaúde-machado de cordas elétricas. Toca suas canções em batalha:
 * - Acorde Elétrico: um raio salta do alaúde e pula de alvo em alvo (até 4).
 * - Balada da Tempestade: marca o chão em volta do alvo e, no fim da música, caem raios nas marcas.
 * - Machadada de alaúde: pancada que eletrifica e empurra.
 * Com metade da vida, faz um "Bis!": cura um pouco e passa a tocar mais rápido. Raro: aparece mais
 * em tempestades. Tem barra de chefe.
 */
public class ThunderBardEntity extends Monster
{
    private static final byte CHORD_EVENT = 60, BALLAD_EVENT = 61, ENCORE_EVENT = 62;
    public static final int BALLAD_TICKS = 40;
    private final MiniBossBar bossBar = new MiniBossBar(this, BossEvent.BossBarColor.YELLOW, 40);
    private int chordCooldown = 50, balladCooldown = 140, balladLeft;
    private boolean encore;
    private final List<Vec3> marks = new ArrayList<>();
    private int chordStart = Integer.MIN_VALUE / 2, balladStart = Integer.MIN_VALUE / 2, encoreStart = Integer.MIN_VALUE / 2;

    public ThunderBardEntity(EntityType<? extends ThunderBardEntity> type, Level level)
    {
        super(type, level);
        xpReward = 60;
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 160)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ATTACK_KNOCKBACK, 1.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.MOVEMENT_SPEED, 0.27)
                .add(Attributes.FOLLOW_RANGE, 40);
    }

    /** Raro: nasce na superfície; em tempestade é bem mais comum. Nunca dois perto um do outro. */
    public static boolean checkSpawn(EntityType<ThunderBardEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (level.getDifficulty() == Difficulty.PEACEFUL)
            return false;
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        if (!level.canSeeSky(pos) || !Monster.checkMonsterSpawnRules(type, level, reason, pos, random))
            return false;
        int chance = level.getLevel().isThundering() ? 4 : 40;
        return random.nextInt(chance) == 0 && level.getEntitiesOfClass(ThunderBardEntity.class, new AABB(pos).inflate(96)).isEmpty();
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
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
        if (level().isClientSide)
        {
            if (random.nextInt(encore ? 4 : 10) == 0)
                level().addParticle(ParticleTypes.NOTE, getRandomX(1), getY() + 1.6 + random.nextDouble(), getRandomZ(1), random.nextDouble(), 0, 0);
            if (random.nextInt(6) == 0)
                level().addParticle(SpellFx.spark(SpellElement.LIGHTNING, random.nextBoolean(), 0.6f), getRandomX(0.9), getY() + 2.3 + random.nextDouble() * 0.3, getRandomZ(0.9), 0, 0.03, 0);
        }
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        bossBar.tick(this);
        int speed = encore ? 2 : 1;
        if (chordCooldown > 0)
            chordCooldown -= speed;
        if (balladCooldown > 0)
            balladCooldown -= speed;
        if (!encore && getHealth() < getMaxHealth() / 2)
            startEncore();
        if (balladLeft > 0)
        {
            balladLeft--;
            balladTick();
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (balladCooldown <= 0 && d < 20)
            startBallad(target);
        else if (chordCooldown <= 0 && d > 2.5 && d < 16)
            chord(target);
    }

    /** Acorde Elétrico: um raio sai do alaúde e pula de alvo em alvo. */
    private void chord(LivingEntity first)
    {
        chordCooldown = 70 + random.nextInt(30);
        level().broadcastEntityEvent(this, CHORD_EVENT);
        playSound(SoundEvents.NOTE_BLOCK_GUITAR.get(), 2f, 0.7f);
        playSound(SoundEvents.TRIDENT_THUNDER, 0.6f, 1.6f);
        Vec3 from = position().add(0, 1.2, 0);
        LivingEntity hit = first;
        List<LivingEntity> done = new ArrayList<>();
        for (int jump = 0; jump < 4 && hit != null; jump++)
        {
            Vec3 to = hit.position().add(0, hit.getBbHeight() * 0.5, 0);
            SpellFx.crackle(level(), SpellElement.LIGHTNING, from, to, random);
            hit.hurt(damageSources().indirectMagic(this, this), jump == 0 ? 7f : 5f);
            hit.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0), this);
            done.add(hit);
            from = to;
            LivingEntity last = hit;
            hit = level().getEntitiesOfClass(LivingEntity.class, last.getBoundingBox().inflate(6),
                            e -> e != this && !(e instanceof ThunderBardEntity) && e.isAlive() && !done.contains(e)
                                    && (e instanceof Player || e.getLastHurtByMob() == this || e instanceof net.minecraft.world.entity.animal.IronGolem))
                    .stream().min((a, b) -> Double.compare(a.distanceToSqr(last), b.distanceToSqr(last))).orElse(null);
        }
    }

    /** Balada da Tempestade: marca o chão e, no fim da música, caem raios nas marcas. */
    private void startBallad(LivingEntity target)
    {
        balladCooldown = 240 + random.nextInt(80);
        balladLeft = BALLAD_TICKS;
        marks.clear();
        marks.add(target.position());
        for (int i = 0; i < (encore ? 6 : 4); i++)
        {
            double a = random.nextDouble() * Math.PI * 2, r = 2 + random.nextDouble() * 4;
            BlockPos ground = level().getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING,
                    BlockPos.containing(target.getX() + Math.cos(a) * r, target.getY(), target.getZ() + Math.sin(a) * r));
            marks.add(Vec3.atBottomCenterOf(ground));
        }
        level().broadcastEntityEvent(this, BALLAD_EVENT);
        playSound(SoundEvents.NOTE_BLOCK_HARP.get(), 2f, 0.5f);
    }

    private void balladTick()
    {
        getNavigation().stop();
        if (!(level() instanceof ServerLevel server))
            return;
        if (balladLeft % 8 == 0)
            playSound(SoundEvents.NOTE_BLOCK_HARP.get(), 1.6f, 0.6f + (BALLAD_TICKS - balladLeft) / (float) BALLAD_TICKS);
        for (Vec3 m : marks)
        {
            double a = random.nextDouble() * Math.PI * 2;
            server.sendParticles(SpellFx.spark(SpellElement.LIGHTNING, false, 0.8f), m.x + Math.cos(a) * 1.3, m.y + 0.1, m.z + Math.sin(a) * 1.3, 1, 0, 0, 0, 0);
            if (balladLeft < 10)
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK, m.x, m.y + 0.3, m.z, 3, 0.4, 0.2, 0.4, 0.05);
        }
        if (balladLeft > 0)
            return;
        for (Vec3 m : marks)
        {
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level());
            if (bolt != null)
            {
                bolt.moveTo(m.x, m.y, m.z);
                bolt.setVisualOnly(true);
                level().addFreshEntity(bolt);
            }
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, new AABB(m, m).inflate(1.6, 3, 1.6),
                    e -> !(e instanceof ThunderBardEntity) && e.isAlive()))
            {
                e.hurt(damageSources().lightningBolt(), 9f);
                e.setSecondsOnFire(3);
            }
        }
        marks.clear();
    }

    /** "Bis!": com metade da vida, cura um pouco e passa a tocar mais rápido. */
    private void startEncore()
    {
        encore = true;
        heal(20f);
        level().broadcastEntityEvent(this, ENCORE_EVENT);
        playSound(SoundEvents.NOTE_BLOCK_PLING.get(), 2f, 1.2f);
        playSound(SoundEvents.PLAYER_LEVELUP, 1.5f, 0.6f);
        addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 60, 0));
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHTNING, true, 4f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.NOTE, getX(), getY() + 2.5, getZ(), 12, 1.2, 0.6, 1.2, 1);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
        {
            playSound(SoundEvents.NOTE_BLOCK_BASS.get(), 1.5f, 0.6f);
            SpellFx.crackle(level(), SpellElement.LIGHTNING, position().add(0, 1.2, 0), victim.position().add(0, victim.getBbHeight() * 0.5, 0), random);
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, 1), this);
        }
        return hit;
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        // Um bardo da tempestade não se importa com raios.
        if (source.is(net.minecraft.tags.DamageTypeTags.IS_LIGHTNING))
            return false;
        return super.hurt(source, amount);
    }

    @Override
    public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Encore", encore);
    }

    @Override
    public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        encore = tag.getBoolean("Encore");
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
        if (id == CHORD_EVENT)
            chordStart = tickCount;
        else if (id == BALLAD_EVENT)
            balladStart = tickCount;
        else if (id == ENCORE_EVENT)
        {
            encoreStart = tickCount;
            encore = true;
        }
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do acorde elétrico, ou 0. */
    public float chordAnim(float age)
    {
        float t = (age - chordStart) / 14f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) da balada da tempestade, ou 0. */
    public float balladAnim(float age)
    {
        float t = (age - balladStart) / BALLAD_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) da reverência do "Bis!", ou 0. */
    public float encoreAnim(float age)
    {
        float t = (age - encoreStart) / 40f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    public boolean isEncore()
    {
        return encore;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return random.nextBoolean() ? SoundEvents.NOTE_BLOCK_GUITAR.get() : SoundEvents.PILLAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.PILLAGER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.PILLAGER_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.ARMOR_EQUIP_LEATHER, 0.3f, 1.2f);
    }
}

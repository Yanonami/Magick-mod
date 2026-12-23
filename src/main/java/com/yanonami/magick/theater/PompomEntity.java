package com.yanonami.magick.theater;

import com.yanonami.magick.entity.MiniBossBar;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Pompom, a marionete de Tessaloth: uma coelha de pelúcia redonda, fofa, que pula pelo palco presa nos fios. Fofa:
 * quica, salta e esmaga o chão (SLAM) e rola como uma bola (ROLL). Com metade da vida o titereiro puxa os fios, ela
 * treme, cresce e a cabeça se abre na barriga inteira (TURN): a bizarra, de olhos vermelhos, morde avançando (BITE) e
 * laça com a língua quem estiver longe, puxando para a boca (TONGUE). Todos os tempos são os mesmos que o modelo usa.
 */
public class PompomEntity extends Monster
{
    public static final int DESCEND = 0, CUTE = 1, TURN = 2, BIZARRE = 3;
    public static final int NONE = 0, SLAM = 1, ROLL = 2, BITE = 3, TONGUE = 4, BOUNCE = 5, SPIT = 6, FRENZY = 7;
    public static final int[] LENGTH = {0, 70, 64, 34, 48, 80, 40, 52};
    /** BOUNCE: os três pulos; SPIT: as três cusparadas; FRENZY: as três mordidas. */
    public static final int[] BOUNCES = {4, 30, 56}, SPITS = {14, 20, 26}, SNAPS = {8, 22, 36};
    public static final int DESCEND_TICKS = 40, TURN_TICKS = 100, TURN_RIP = 50, DEATH_TICKS = 60;
    public static final int SLAM_LEAP = 16, ROLL_FROM = 12, ROLL_TO = 54, BITE_LUNGE = 10, TONGUE_OUT = 10, TONGUE_HIT = 18, TONGUE_CHOMP = 34;
    /** Tamanho na forma bizarra (o modelo e a caixa crescem juntos). */
    public static final float BIG = 1.6f;
    public static final double TONGUE_REACH = 11;

    private static final EntityDataAccessor<Integer> STAGE = SynchedEntityData.defineId(PompomEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ATTACK = SynchedEntityData.defineId(PompomEntity.class, EntityDataSerializers.INT);
    /** Onde está a ponta da língua (no TONGUE). */
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(PompomEntity.class, EntityDataSerializers.VECTOR3);

    private final MiniBossBar bar = new MiniBossBar(this, BossEvent.BossBarColor.PINK, 64);
    private final Set<Integer> hit = new HashSet<>();
    private final Map<Integer, Integer> touched = new HashMap<>();
    private int stageStart, attackStart, rest = 40, lastAttack;
    private boolean landed;
    private @Nullable Vec3 from, landing;
    private int hops;
    private @Nullable TessalothEntity master;
    private @Nullable LivingEntity grabbed;

    public PompomEntity(EntityType<? extends PompomEntity> type, Level level)
    {
        super(type, level);
        xpReward = 400;
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 800)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 64);
    }

    /** Sai da cartola ("hat") num salto em arco até o meio do palco ("to"), já presa nos fios. */
    void pop(ServerLevel level, Vec3 hat, Vec3 to, TessalothEntity master)
    {
        this.master = master;
        from = hat;
        landing = to;
        entityData.set(STAGE, DESCEND);
        moveTo(hat.x, hat.y, hat.z, 0, 0);
        level.addFreshEntity(this);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(STAGE, CUTE);
        entityData.define(ATTACK, NONE);
        entityData.define(AIM, new Vector3f());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (STAGE.equals(key))
        {
            stageStart = tickCount;
            refreshDimensions();
        }
        else if (ATTACK.equals(key))
            attackStart = tickCount;
    }

    public int stage()
    {
        return entityData.get(STAGE);
    }

    public int attack()
    {
        return entityData.get(ATTACK);
    }

    public float stageTime(float age)
    {
        return age - stageStart;
    }

    /** Tempo dentro do ataque "kind", ou -1 se ele não está acontecendo. */
    public float attackTime(int kind, float age)
    {
        return attack() == kind ? age - attackStart : -1;
    }

    public Vec3 aim()
    {
        return new Vec3(entityData.get(AIM));
    }

    public boolean bizarre()
    {
        return stage() == BIZARRE || stage() == TURN && tickCount - stageStart >= TURN_RIP;
    }

    /** O quanto ela já virou (0 fofa .. 1 bizarra), também a escala do modelo. */
    public float turned(float age)
    {
        return switch (stage())
        {
            case TURN -> Mth.clamp((stageTime(age) - 40) / 25f, 0, 1);
            case BIZARRE -> 1;
            default -> 0;
        };
    }

    @Override
    public EntityDimensions getDimensions(Pose pose)
    {
        return super.getDimensions(pose).scale(bizarre() ? BIG : 1);
    }

    private void stage(int s)
    {
        entityData.set(STAGE, s);
        stageStart = tickCount;
        refreshDimensions();
    }

    private void attack(int a)
    {
        entityData.set(ATTACK, a);
        attackStart = tickCount;
        hit.clear();
        landed = false;
        hops = 0;
        if (a != NONE)
            lastAttack = a;
    }

    // ---------- cérebro ----------

    @Override
    protected void registerGoals()
    {
        // Tudo é decidido em serverTick: quem a move é o titereiro.
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level() instanceof ServerLevel server && isAlive())
            serverTick(server);
    }

    private void serverTick(ServerLevel server)
    {
        bar.tick(this);
        int t = tickCount - stageStart;
        Player target = server.getNearestPlayer(getX(), getY(), getZ(), 48, p -> p instanceof ServerPlayer sp && sp.isAlive() && !sp.isSpectator() && !sp.isCreative());
        switch (stage())
        {
            case DESCEND -> {
                setNoGravity(true);
                setDeltaMovement(Vec3.ZERO);
                // O arco da cartola até o palco, girando.
                Vec3 a = from == null ? position() : from, b = landing == null ? a : landing;
                float k = Mth.clamp(t / (float) DESCEND_TICKS, 0, 1);
                Vec3 p = a.lerp(b, k).add(0, Math.sin(k * Math.PI) * 6, 0);
                setPos(p.x, p.y, p.z);
                setYRot(getYRot() + 18 * (1 - k));
                if (t % 3 == 0)
                    server.sendParticles(ParticleTypes.FIREWORK, getX(), getY(0.5), getZ(), 2, 0.3, 0.3, 0.3, 0.02);
                if (t >= DESCEND_TICKS)
                {
                    setNoGravity(false);
                    stage(CUTE);
                    sound(SoundEvents.RABBIT_AMBIENT, 2f, 0.7f);
                }
                return;
            }
            case TURN -> {
                setDeltaMovement(0, getDeltaMovement().y, 0);
                if (t % 4 == 0)
                    server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.RED_WOOL.defaultBlockState()), getX(), getY(0.6), getZ(), 6, 0.6, 0.6, 0.6, 0.1);
                if (t == 30)
                    sound(SoundEvents.RAVAGER_ROAR, 3f, 1.4f);
                if (t == TURN_RIP)
                {
                    refreshDimensions();
                    sound(SoundEvents.WOOL_BREAK, 4f, 0.5f);
                    sound(SoundEvents.WARDEN_ROAR, 3f, 1.2f);
                    server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY(0.6), getZ(), 3, 0.8, 0.8, 0.8, 0);
                }
                if (t >= TURN_TICKS)
                    stage(BIZARRE);
                return;
            }
            default -> {}
        }
        if (stage() == CUTE && getHealth() <= getMaxHealth() / 2)
        {
            attack(NONE);
            stage(TURN);
            if (master != null)
                master.yank();
            return;
        }
        if (target != null && attack() != ROLL)
            face(target.position(), attack() == NONE ? 20 : 8);
        contact(server);
        if (attack() == NONE)
        {
            hop(target);
            if (target != null && --rest <= 0)
                choose(target);
        }
        else
            act(server, target, tickCount - attackStart);
    }

    private void choose(LivingEntity target)
    {
        double d = distanceTo(target);
        int a;
        if (!bizarre())
        {
            int[] pool = {SLAM, ROLL, BOUNCE};
            do a = pool[random.nextInt(pool.length)]; while (a == lastAttack);
        }
        else if (d > 7 && lastAttack != TONGUE)
            a = TONGUE;
        else
        {
            int[] pool = {SLAM, ROLL, BITE, SPIT, FRENZY, FRENZY};
            do a = pool[random.nextInt(pool.length)]; while (a == lastAttack && random.nextInt(3) > 0);
        }
        attack(a);
        rest = bizarre() ? 8 + random.nextInt(12) : 16 + random.nextInt(16);
        switch (a)
        {
            case SLAM -> sound(SoundEvents.RABBIT_JUMP, 3f, bizarre() ? 0.4f : 0.8f);
            case ROLL -> sound(SoundEvents.WOOL_PLACE, 3f, 0.6f);
            case BITE -> sound(SoundEvents.RAVAGER_ROAR, 2f, 1.6f);
            case TONGUE -> sound(SoundEvents.SLIME_SQUISH, 3f, 0.5f);
            case BOUNCE -> sound(SoundEvents.RABBIT_AMBIENT, 3f, 1.4f);
            case SPIT -> sound(SoundEvents.RAVAGER_STUNNED, 3f, 1.2f);
            case FRENZY -> sound(SoundEvents.RAVAGER_ROAR, 3f, 1.3f);
            default -> {}
        }
    }

    /** Fora dos ataques ela anda aos pulinhos na direção do alvo. */
    private void hop(@Nullable LivingEntity target)
    {
        if (target == null || !onGround() || tickCount % (bizarre() ? 6 : 10) != 0)
            return;
        Vec3 way = target.position().subtract(position()).multiply(1, 0, 1);
        if (way.length() < 2.5)
            return;
        way = way.normalize().scale(bizarre() ? 0.75 : 0.5);
        setDeltaMovement(way.x, bizarre() ? 0.45 : 0.6, way.z);
        sound(SoundEvents.RABBIT_JUMP, 1f, bizarre() ? 0.5f : 1.1f);
    }

    /** Encostar nela machuca (mais na bizarra), uma vez por segundo por jogador. */
    private void contact(ServerLevel server)
    {
        for (LivingEntity e : victims(server, getBoundingBox().inflate(0.4)))
            if (tickCount - touched.getOrDefault(e.getId(), -100) >= 20)
            {
                touched.put(e.getId(), tickCount);
                wound(e, bizarre() ? 10 : 6);
            }
    }

    private void act(ServerLevel server, @Nullable LivingEntity target, int t)
    {
        if (t >= LENGTH[attack()])
        {
            release();
            attack(NONE);
            return;
        }
        boolean big = bizarre();
        switch (attack())
        {
            case SLAM -> {
                if (t < SLAM_LEAP)
                    setDeltaMovement(0, getDeltaMovement().y, 0);
                else if (t == SLAM_LEAP && target != null)
                {
                    Vec3 way = target.position().subtract(position());
                    setDeltaMovement(way.x / 22, 1.0, way.z / 22);
                    sound(SoundEvents.ENDER_DRAGON_FLAP, 2f, 1.4f);
                }
                else if (t > SLAM_LEAP + 4 && onGround() && !landed)
                {
                    landed = true;
                    double r = big ? 6 : 4.5;
                    for (LivingEntity e : victims(server, getBoundingBox().inflate(r, 1.5, r)))
                        if (e.distanceTo(this) < r + getBbWidth() / 2)
                        {
                            wound(e, big ? 18 : 13);
                            e.push(0, 0.6, 0);
                            e.hurtMarked = true;
                        }
                    server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 0.3, getZ(), 4, r / 3, 0.1, r / 3, 0);
                    server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DARK_OAK_PLANKS.defaultBlockState()), getX(), getY() + 0.2, getZ(), 80, r / 2, 0.2, r / 2, 0.3);
                    sound(SoundEvents.GENERIC_EXPLODE, 2f, 0.7f);
                    attackStart = tickCount - Math.max(t, LENGTH[SLAM] - 14);
                }
            }
            case ROLL -> {
                if (t < ROLL_FROM || t > ROLL_TO)
                {
                    setDeltaMovement(getDeltaMovement().multiply(0.6, 1, 0.6));
                    return;
                }
                if (target != null)
                    face(target.position(), 4);
                Vec3 look = Vec3.directionFromRotation(0, getYRot()).scale(big ? 0.85 : 0.6);
                setDeltaMovement(look.x, getDeltaMovement().y, look.z);
                if (horizontalCollision)
                {
                    setYRot(getYRot() + 180);
                    sound(SoundEvents.WOOL_HIT, 3f, 0.5f);
                }
                for (LivingEntity e : victims(server, getBoundingBox().inflate(0.6)))
                    if (hit.add(e.getId()))
                    {
                        wound(e, big ? 16 : 11);
                        e.push(look.x * 1.5, 0.5, look.z * 1.5);
                        e.hurtMarked = true;
                    }
                if (t % 6 == 0)
                    sound(SoundEvents.WOOL_STEP, 2f, 0.6f);
            }
            case BITE -> {
                if (t < BITE_LUNGE)
                    setDeltaMovement(0, getDeltaMovement().y, 0);
                else if (t == BITE_LUNGE)
                {
                    Vec3 look = Vec3.directionFromRotation(0, getYRot()).scale(1.3);
                    setDeltaMovement(look.x, 0.25, look.z);
                }
                if (t >= BITE_LUNGE && t < BITE_LUNGE + 14)
                    for (LivingEntity e : victims(server, getBoundingBox().inflate(0.8)))
                        if (hit.add(e.getId()))
                        {
                            wound(e, 20);
                            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), this);
                            sound(SoundEvents.EVOKER_FANGS_ATTACK, 3f, 0.6f);
                        }
            }
            case TONGUE -> tongue(server, target, t);
            case BOUNCE -> bounce(server, target, t);
            case SPIT -> {
                setDeltaMovement(0, getDeltaMovement().y, 0);
                for (int at : SPITS)
                    if (t == at && target != null)
                    {
                        // Bola de enchimento em arco: chega em 20 ticks, onde o alvo estará.
                        Vec3 from = mouth(), goal = target.position().add(target.getDeltaMovement().scale(10)).add(random.nextGaussian(), 0, random.nextGaussian());
                        Vec3 d = goal.subtract(from);
                        TheaterPropEntity.make(server, TheaterPropEntity.Kind.GLOB, from, this, new Vec3(d.x / 20, d.y / 20 + 0.03 * 20, d.z / 20));
                        sound(SoundEvents.LLAMA_SPIT, 3f, 0.5f);
                    }
            }
            case FRENZY -> {
                for (int at : SNAPS)
                {
                    if (t == at)
                    {
                        hit.clear();
                        Vec3 look = Vec3.directionFromRotation(0, getYRot()).scale(0.9);
                        setDeltaMovement(look.x, 0.2, look.z);
                    }
                    if (t > at && t < at + 9)
                        for (LivingEntity e : victims(server, getBoundingBox().inflate(0.7)))
                            if (hit.add(e.getId()))
                            {
                                wound(e, 12);
                                sound(SoundEvents.EVOKER_FANGS_ATTACK, 3f, 0.7f);
                            }
                }
            }
            default -> {}
        }
    }

    /** Três pulos seguidos na direção do alvo; cada aterrissagem faz uma pequena onda. */
    private void bounce(ServerLevel server, @Nullable LivingEntity target, int t)
    {
        for (int i = 0; i < BOUNCES.length; i++)
            if (t == BOUNCES[i] && target != null)
            {
                Vec3 way = target.position().subtract(position());
                setDeltaMovement(way.x / 18, 0.85, way.z / 18);
                hops = i + 1;
                landed = false;
                sound(SoundEvents.RABBIT_JUMP, 3f, 0.9f);
            }
        if (hops > 0 && !landed && onGround() && t > BOUNCES[hops - 1] + 4)
        {
            landed = true;
            for (LivingEntity e : victims(server, getBoundingBox().inflate(3, 1, 3)))
                if (e.distanceTo(this) < 3.2 + getBbWidth() / 2)
                {
                    wound(e, 9);
                    e.push(0, 0.45, 0);
                    e.hurtMarked = true;
                }
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DARK_OAK_PLANKS.defaultBlockState()), getX(), getY() + 0.2, getZ(), 40, 1.5, 0.1, 1.5, 0.2);
            sound(SoundEvents.WOOL_FALL, 3f, 0.5f);
        }
    }

    /** A língua sai até TONGUE_REACH, laça o primeiro que tocar e o arrasta até a boca. */
    private void tongue(ServerLevel server, @Nullable LivingEntity target, int t)
    {
        setDeltaMovement(0, getDeltaMovement().y, 0);
        Vec3 mouth = mouth();
        if (t <= TONGUE_OUT && target != null)
            entityData.set(AIM, mouth.toVector3f());
        if (t > TONGUE_OUT && t <= TONGUE_HIT && grabbed == null)
        {
            Vec3 goal = target == null ? mouth.add(getLookAngle().scale(TONGUE_REACH)) : target.getBoundingBox().getCenter();
            Vec3 way = goal.subtract(mouth);
            if (way.length() > TONGUE_REACH)
                way = way.normalize().scale(TONGUE_REACH);
            Vec3 tip = mouth.add(way.scale((t - TONGUE_OUT) / (float) (TONGUE_HIT - TONGUE_OUT)));
            entityData.set(AIM, tip.toVector3f());
            for (LivingEntity e : victims(server, new AABB(tip, tip).inflate(0.8)))
            {
                grabbed = e;
                wound(e, 9);
                sound(SoundEvents.SLIME_ATTACK, 3f, 0.5f);
                break;
            }
        }
        else if (grabbed != null && t > TONGUE_HIT)
        {
            if (!grabbed.isAlive())
            {
                release();
                return;
            }
            Vec3 at = grabbed.getBoundingBox().getCenter(), pull = mouth.subtract(at);
            if (t < TONGUE_CHOMP)
            {
                Vec3 step = pull.scale(Math.min(1, 0.22));
                grabbed.setDeltaMovement(step.x, step.y + 0.08, step.z);
                grabbed.hurtMarked = true;
                entityData.set(AIM, at.toVector3f());
            }
            else if (t == TONGUE_CHOMP)
            {
                wound(grabbed, 12);
                sound(SoundEvents.EVOKER_FANGS_ATTACK, 3f, 0.5f);
                release();
            }
        }
        else if (t > TONGUE_HIT)
        {
            // Errou: a língua volta.
            Vec3 tip = aim();
            entityData.set(AIM, tip.lerp(mouth, 0.35).toVector3f());
        }
    }

    private void release()
    {
        grabbed = null;
    }

    /** O meio da boca (a frente da barriga) no mundo. */
    public Vec3 mouth()
    {
        float s = bizarre() ? BIG : 1;
        return position().add(Vec3.directionFromRotation(0, getYRot()).scale(1.1 * s)).add(0, 1.15 * s, 0);
    }

    private void face(Vec3 at, float speed)
    {
        Vec3 d = at.subtract(position());
        float want = (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90f;
        setYRot(Mth.approachDegrees(getYRot(), want, speed));
        yBodyRot = yHeadRot = getYRot();
    }

    private java.util.List<LivingEntity> victims(ServerLevel server, AABB box)
    {
        return server.getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive() && !e.isSpectator()
                && !(e instanceof Player p && p.isCreative()) && !(e instanceof PompomEntity));
    }

    private void wound(LivingEntity e, float damage)
    {
        e.hurt(damageSources().mobAttack(this), damage);
    }

    private void sound(SoundEvent sound, float volume, float pitch)
    {
        playSound(sound, volume, pitch);
    }

    // ---------- vida e morte ----------

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        if ((stage() == DESCEND || stage() == TURN) && !source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY))
            return false;
        if (source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FALL))
            return false;
        // Não passa da metade de uma vez: a virada sempre acontece.
        if (stage() == CUTE && getHealth() - amount < getMaxHealth() / 2)
            amount = getHealth() - getMaxHealth() / 2 + 0.02f;
        return super.hurt(source, amount);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void die(DamageSource source)
    {
        super.die(source);
        if (level().isClientSide)
            return;
        attack(NONE);
        if (master != null)
            master.fall();
        sound(SoundEvents.RABBIT_DEATH, 4f, 0.4f);
    }

    @Override
    protected void tickDeath()
    {
        deathTime++;
        if (level() instanceof ServerLevel server && deathTime % 6 == 0)
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.WHITE_WOOL.defaultBlockState()), getX(), getY(0.5), getZ(), 12, 0.7, 0.7, 0.7, 0.1);
        if (deathTime >= DEATH_TICKS && !level().isClientSide)
        {
            ((ServerLevel) level()).sendParticles(ParticleTypes.POOF, getX(), getY(0.5), getZ(), 40, 0.8, 0.8, 0.8, 0.05);
            remove(RemovalReason.KILLED);
        }
    }

    @Override
    public void remove(RemovalReason reason)
    {
        super.remove(reason);
        bar.clear();
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player)
    {
        super.stopSeenByPlayer(player);
        if (isRemoved())
            bar.clear();
    }

    @Override
    public boolean removeWhenFarAway(double distance)
    {
        return false;
    }

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return bizarre() ? SoundEvents.RAVAGER_AMBIENT : SoundEvents.RABBIT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return bizarre() ? SoundEvents.RAVAGER_HURT : SoundEvents.RABBIT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.RABBIT_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return bizarre() ? 0.6f : 0.8f;
    }
}

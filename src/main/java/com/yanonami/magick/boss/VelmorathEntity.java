package com.yanonami.magick.boss;

import com.yanonami.magick.entity.MiniBossBar;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Velmorath, Aquele Atrás do Véu: o chefe chamado com o ovo do dragão. Atravessa blocos (não dá para prendê-lo).
 * Chega caçando: joga a lâmpada por cima da cabeça, a câmera fecha nela e ele avança agachado, em arrancadas.
 * Primeira forma: um bobo da corte de manto esfarrapado, com o rosto partido entre a tragédia e a comédia; só anda depressa quando o alvo não está olhando. Com metade
 * da vida o véu cai: as duas metades da máscara se soltam de uma cabeça de fogo, nascem mais dois braços, ele passa a flutuar e a fenda volta ao céu.
 * Se não sobrar jogador por perto, vai embora e devolve o ovo no altar.
 */
public class VelmorathEntity extends Monster
{
    /** Etapas: descendo da fenda, com o véu, o véu caindo, sem o véu, morrendo; HUNT fica entre as duas primeiras. */
    public static final int DESCENT = 0, VEILED = 1, UNVEILING = 2, SUN = 3, DYING = 4, HUNT = 5;
    public static final int DESCENT_TICKS = 130, UNVEIL_TICKS = 120, DEATH_TICKS = 130, HUNT_TICKS = 170;
    /** Caçada: a lâmpada voa em THROW, chega à frente do rosto em CATCH, a cabeça se ergue em LOOK e ele parte em GO. */
    public static final int HUNT_THROW = 22, HUNT_CATCH = 34, HUNT_LOOK = 66, HUNT_GO = 92;
    /** Ataques e a duração de cada um (o desenho usa os mesmos tempos). */
    public static final int NONE = 0, GAZE = 1, POINT = 2, FEATHERS = 3, STEP = 4, PILLARS = 5, RINGS = 6, MAW = 7,
            JUGGLE = 8, LAMP = 9, CARTWHEEL = 10, DANCE = 11, FREEZE = 12, FLAME = 13;
    public static final int[] LENGTH = {0, 90, 58, 52, 50, 84, 72, 80, 84, 72, 94, 82, 82, 88};
    public static final int GAZE_OPEN = 50, GAZE_END = 74, POINT_LOCK = 26, POINT_FIRE = 34, STEP_GONE = 12, STEP_HIT = 31, MAW_PULL = 14, MAW_BITE = 52;
    /** Malabares: ORBS bolas de fogo, uma jogada a cada JUGGLE_STEP a partir de JUGGLE_FROM. */
    public static final int ORBS = 5, JUGGLE_FROM = 30, JUGGLE_STEP = 9;
    /** As duas pancadas da lâmpada, o começo de cada estrela e quanto ela dura, a hora do julgamento e a do fogo. */
    public static final int LAMP_ONE = 30, LAMP_TWO = 52, CART_FROM = 14, CART_STEP = 26, CART_DASH = 18, JUDGE_FROM = 34, JUDGE_TO = 68, FLAME_FROM = 20, FLAME_TO = 76;
    public static final double FLAME_REACH = 15;
    private static final double SIGHT = 28, RAY = 30;
    private static final int PATIENCE = 1200;

    private static final EntityDataAccessor<Integer> STAGE = SynchedEntityData.defineId(VelmorathEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ATTACK = SynchedEntityData.defineId(VelmorathEntity.class, EntityDataSerializers.INT);
    /** Para onde o dedo aponta (o fim do raio). */
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(VelmorathEntity.class, EntityDataSerializers.VECTOR3);

    private final MiniBossBar bar = new MiniBossBar(this, BossEvent.BossBarColor.PURPLE, 72);
    private final Set<Integer> hit = new HashSet<>();
    /** Quem errou o passo no julgamento (e quantas vezes), ou quando o fogo queimou alguém por último. */
    private final Map<Integer, Integer> marks = new HashMap<>();
    private final Map<Integer, Vec3> seen = new HashMap<>();
    private int stageStart, attackStart, rest = 40, lastAttack, beforeLast, lonely;
    private @Nullable Vec3 home;
    private @Nullable VelmorathOmenEntity rift;

    public VelmorathEntity(EntityType<? extends VelmorathEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
        noCulling = true;
        setNoGravity(true);
        setPersistenceRequired();
        xpReward = 500;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 700)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.FOLLOW_RANGE, 64);
    }

    /** Nasce da fenda acima do altar e desce. */
    void descend(ServerLevel level, Vec3 altar)
    {
        home = altar;
        entityData.set(STAGE, DESCENT);
        moveTo(altar.x, altar.y + VelmorathOmenEntity.SKY - 4, altar.z, 0, 0);
        level.addFreshEntity(this);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(STAGE, VEILED);
        entityData.define(ATTACK, NONE);
        entityData.define(AIM, new Vector3f());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (STAGE.equals(key))
            stageStart = tickCount;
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

    /** O quanto o véu já caiu (0..1). */
    public float unveiled(float age)
    {
        return switch (stage())
        {
            case UNVEILING -> Mth.clamp((stageTime(age) - 45) / 30f, 0, 1);
            case SUN, DYING -> 1;
            default -> 0;
        };
    }

    /** A ponta do dedo que aponta. */
    public Vec3 fingertip(Vec3 at)
    {
        Vec3 shoulder = at.add(0, 4.6, 0), way = aim().subtract(shoulder).normalize();
        Vec3 side = way.cross(new Vec3(0, 1, 0)).normalize();
        return shoulder.add(side.scale(0.65)).add(way.scale(2.5));
    }

    /** Para onde o jato de fogo aponta neste tempo do ataque, em graus a partir da frente dele: vai e volta. */
    public static float flameYaw(float t)
    {
        return -60 * Mth.cos(Mth.clamp((t - FLAME_FROM) / (FLAME_TO - FLAME_FROM), 0, 1) * Mth.TWO_PI);
    }

    /** Em que ponto da estrela ele está (0..1), ou -1 entre uma e outra. */
    public static float cartwheel(float t)
    {
        float k = t - CART_FROM;
        return k < 0 || k >= CART_STEP * 3 || k % CART_STEP >= CART_DASH ? -1 : k % CART_STEP / CART_DASH;
    }

    // ---------- cérebro ----------

    @Override
    protected void registerGoals()
    {
        // Sem objetivos do jogo: tudo é decidido em serverTick.
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level() instanceof ServerLevel server)
        {
            if (isAlive())
                serverTick(server);
        }
        else
            clientTick();
        yBodyRot = yHeadRot = getYRot();
    }

    private void serverTick(ServerLevel server)
    {
        bar.tick(this);
        setDeltaMovement(Vec3.ZERO);
        if (home == null)
            home = position();
        int t = tickCount - stageStart;
        LivingEntity target = seek(server);
        if (isRemoved())
            return;
        int busy = tickCount - attackStart;
        boolean locked = attack() == POINT || attack() == FLAME && busy > FLAME_FROM - 6 || attack() == CARTWHEEL && cartwheel(busy) >= 0;
        if (target != null && !locked)
            face(target.position(), attack() == CARTWHEEL ? 30 : 9);
        switch (stage())
        {
            case DESCENT -> {
                double y = Mth.lerp(ease(t / (float) DESCENT_TICKS), home.y + VelmorathOmenEntity.SKY - 4, floor() + hover());
                setPos(getX(), y, getZ());
                if (t % 25 == 0)
                    playSound(SoundEvents.SOUL_ESCAPE, 4f, 0.5f);
                if (t >= DESCENT_TICKS)
                {
                    stage(HUNT);
                    playSound(SoundEvents.BELL_BLOCK, 4f, 0.5f);
                }
            }
            case HUNT -> hunt(target, t);
            case UNVEILING -> unveil(server, t);
            case VEILED, SUN -> {
                if (stage() == VEILED && getHealth() <= getMaxHealth() / 2)
                {
                    attack(NONE);
                    stage(UNVEILING);
                    return;
                }
                if (stage() == SUN && (rift == null || rift.isRemoved()))
                    rift = VelmorathOmenEntity.reopen(server, this);
                if (attack() != NONE)
                {
                    act(server, target, tickCount - attackStart);
                    return;
                }
                if (target == null)
                    return;
                drift(target);
                if (--rest <= 0)
                    attack(choose(target));
            }
            default -> {}
        }
    }

    /** O alvo atual se ainda vale, senão o jogador mais próximo. Sem ninguém por um minuto, vai embora. */
    private @Nullable LivingEntity seek(ServerLevel server)
    {
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || target.level() != server || target.distanceTo(this) > 64 || target instanceof Player p && (p.isCreative() || p.isSpectator()))
        {
            target = server.getNearestPlayer(getX(), getY(), getZ(), 64, e -> e.isAlive() && !e.isSpectator() && !((Player) e).isCreative());
            setTarget(target);
        }
        // Quem está no criativo não vira alvo, mas segura o chefe no mundo.
        lonely = target != null || server.hasNearbyAlivePlayer(getX(), getY(), getZ(), 64) ? 0 : lonely + 1;
        if (lonely > PATIENCE)
        {
            ItemEntity egg = new ItemEntity(server, home.x, home.y + 0.5, home.z, new ItemStack(Items.DRAGON_EGG));
            egg.setUnlimitedLifetime();
            server.addFreshEntity(egg);
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY(0.5), getZ(), 200, 1, 2, 1, 0.2);
            discard();
        }
        return target;
    }

    private int choose(LivingEntity target)
    {
        int[] options = stage() == VEILED ? new int[] {GAZE, POINT, FEATHERS, STEP, JUGGLE, JUGGLE, LAMP, LAMP, CARTWHEEL, CARTWHEEL, DANCE, FREEZE}
                : new int[] {GAZE, POINT, FEATHERS, STEP, PILLARS, PILLARS, RINGS, RINGS, MAW, MAW, FLAME, FLAME, FLAME, JUGGLE, LAMP, LAMP, CARTWHEEL, DANCE, FREEZE};
        int pick;
        do
            pick = options[random.nextInt(options.length)];
        while (pick == lastAttack || pick == beforeLast || pick == MAW && distanceTo(target) > 16 || pick == LAMP && distanceTo(target) > 9 || pick == FLAME && distanceTo(target) > 14);
        beforeLast = lastAttack;
        return lastAttack = pick;
    }

    /** A chegada: a lâmpada, a pausa e a perseguição em arrancadas, que acaba num golpe pelas costas. */
    private void hunt(@Nullable LivingEntity target, int t)
    {
        switch (t)
        {
            case HUNT_THROW -> playSound(SoundEvents.FISHING_BOBBER_THROW, 4f, 0.4f);
            case HUNT_CATCH -> playSound(SoundEvents.LANTERN_PLACE, 4f, 0.5f);
            case HUNT_LOOK -> playSound(SoundEvents.WARDEN_HEARTBEAT, 4f, 0.7f);
            case HUNT_GO -> playSound(SoundEvents.WARDEN_AGITATED, 4f, 0.6f);
            default -> {}
        }
        setPos(getX(), getY() + Mth.clamp(floor() + hover() - getY(), -0.35, 0.35), getZ());
        double gap = 0;
        if (target != null && t > HUNT_GO)
        {
            Vec3 way = target.position().subtract(position()).multiply(1, 0, 1);
            gap = way.length() - 4;
            if (gap > 0 && (t - HUNT_GO) % 16 < 10)
            {
                Vec3 step = way.normalize().scale(Math.min(gap, 0.55));
                setPos(getX() + step.x, getY(), getZ() + step.z);
            }
        }
        if (t >= HUNT_TICKS || t > HUNT_GO + 24 && gap <= 0)
        {
            stage(VEILED);
            if (target != null)
                attack(lastAttack = STEP);
        }
    }

    /** Altura dos pés: com o véu ele pisa no chão; sem o véu, flutua. */
    private double hover()
    {
        return stage() == SUN ? 1.1 : 0;
    }

    /** Com o véu, só anda depressa quando o alvo não está olhando; sem ele, persegue sempre. */
    private void drift(LivingEntity target)
    {
        Vec3 way = target.position().subtract(position()).multiply(1, 0, 1);
        double gap = way.length() - (stage() == SUN ? 5 : 4);
        double speed = stage() == SUN ? 0.27 : watched(target) ? 0.06 : 0.5;
        Vec3 step = gap > 0.3 ? way.normalize().scale(Math.min(gap, speed)) : Vec3.ZERO;
        double y = floor() + hover();
        setPos(getX() + step.x, getY() + Mth.clamp(y - getY(), -0.35, 0.35), getZ() + step.z);
    }

    /** Se "e" está com o olhar em cima do chefe. */
    public boolean watched(LivingEntity e)
    {
        Vec3 eye = e.getEyePosition();
        for (double h : new double[] {4.8, 2.5})
        {
            Vec3 at = position().add(0, h, 0), way = at.subtract(eye);
            if (way.normalize().dot(e.getViewVector(1f)) > 0.8
                    && level().clip(new ClipContext(eye, at, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, e)).getType() == HitResult.Type.MISS)
                return true;
        }
        return false;
    }

    /** Altura do chão embaixo dele, perto da altura do alvo (ele atravessa paredes, mas não some no subsolo). */
    double floor()
    {
        double top = (getTarget() != null ? getTarget().getY() : home != null ? home.y : getY()) + 4;
        HitResult ground = level().clip(new ClipContext(new Vec3(getX(), top, getZ()), new Vec3(getX(), top - 24, getZ()), ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, this));
        return ground.getType() == HitResult.Type.MISS ? top - 4 : ground.getLocation().y;
    }

    private void face(Vec3 at, float speed)
    {
        float yaw = (float) (Mth.atan2(at.z - getZ(), at.x - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(Mth.approachDegrees(getYRot(), yaw, speed));
    }

    private void stage(int stage)
    {
        entityData.set(STAGE, stage);
        stageStart = tickCount;
        rest = 30;
    }

    /** Começa um ataque (ou termina, com NONE). */
    void attack(int kind)
    {
        entityData.set(ATTACK, kind);
        attackStart = tickCount;
        hit.clear();
        marks.clear();
        seen.clear();
        // Quase sem pausa no fim: com um quarto da vida os ataques se emendam.
        rest = getHealth() < getMaxHealth() / 4 ? 2 + random.nextInt(5) : stage() == SUN ? 7 + random.nextInt(10) : 16 + random.nextInt(16);
        switch (kind)
        {
            case GAZE -> {
                playSound(SoundEvents.ELDER_GUARDIAN_AMBIENT, 4f, 0.5f);
                announce("gaze");
            }
            case POINT -> playSound(SoundEvents.ENDERMAN_STARE, 3f, 0.5f);
            case FEATHERS -> playSound(SoundEvents.ARMOR_EQUIP_LEATHER, 3f, 0.5f);
            case STEP -> playSound(SoundEvents.SOUL_ESCAPE, 4f, 0.6f);
            case PILLARS -> playSound(SoundEvents.BEACON_POWER_SELECT, 4f, 0.5f);
            case RINGS -> playSound(SoundEvents.EVOKER_PREPARE_SUMMON, 3f, 0.7f);
            case MAW -> playSound(SoundEvents.RAVAGER_ROAR, 4f, 0.5f);
            case JUGGLE -> playSound(SoundEvents.WITCH_CELEBRATE, 4f, 0.6f);
            case LAMP -> playSound(SoundEvents.CHAIN_PLACE, 4f, 0.4f);
            case CARTWHEEL -> playSound(SoundEvents.WITCH_AMBIENT, 4f, 0.7f);
            case DANCE -> {
                playSound(SoundEvents.WITCH_CELEBRATE, 4f, 0.9f);
                announce("dance");
            }
            case FREEZE -> {
                playSound(SoundEvents.GHAST_SCREAM, 4f, 0.5f);
                announce("freeze");
            }
            case FLAME -> playSound(SoundEvents.BLAZE_AMBIENT, 4f, 0.4f);
            default -> {}
        }
    }

    /** Aviso na tela de quem está por perto. */
    private void announce(String key)
    {
        for (Player p : level().players())
            if (p instanceof ServerPlayer && p.distanceTo(this) < SIGHT)
                p.displayClientMessage(Component.translatable("message.magick.velmorath." + key).withStyle(key.equals("dance") ? ChatFormatting.GOLD : ChatFormatting.DARK_PURPLE), true);
    }

    // ---------- ataques ----------

    private void act(ServerLevel server, @Nullable LivingEntity target, int t)
    {
        if (t >= LENGTH[attack()])
        {
            attack(NONE);
            return;
        }
        boolean sun = stage() == SUN;
        switch (attack())
        {
            case GAZE -> {
                if (t == GAZE_OPEN)
                    playSound(SoundEvents.ELDER_GUARDIAN_CURSE, 4f, 0.7f);
                if (t >= GAZE_OPEN + 3 && t <= GAZE_END)
                    for (LivingEntity e : victims(server, position(), SIGHT))
                        if (!hit.contains(e.getId()) && watched(e))
                        {
                            hit.add(e.getId());
                            wound(e, 12f);
                            e.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100), this);
                            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 2), this);
                        }
            }
            case POINT -> {
                if (target != null && t <= POINT_LOCK)
                {
                    face(target.position(), 12);
                    Vec3 from = position().add(0, 4.6, 0), way = target.getBoundingBox().getCenter().subtract(from).normalize();
                    Vec3 end = from.add(way.scale(RAY));
                    HitResult wall = server.clip(new ClipContext(from, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                    entityData.set(AIM, wall.getLocation().toVector3f());
                }
                if (t == POINT_FIRE)
                {
                    Vec3 from = fingertip(position()), to = aim();
                    for (LivingEntity e : victims(server, position(), RAY + 4))
                        if (e.getBoundingBox().inflate(0.6).clip(from, to).isPresent() || e.getBoundingBox().inflate(0.6).contains(to))
                        {
                            wound(e, sun ? 14f : 12f);
                            e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100), this);
                        }
                    playSound(SoundEvents.WARDEN_SONIC_BOOM, 3f, 1.4f);
                    SpellFx.impact(server, sun ? SpellElement.FIRE : SpellElement.GRAVITY, to, 1.2f);
                }
            }
            case FEATHERS -> {
                if (target == null || t < 22 || t > 38 || t % 8 != 6)
                    return;
                Vec3 from = position().add(0, 3.8, 0).add(getLookAngle().multiply(1, 0, 1).normalize().scale(1.2));
                Vec3 way = target.getBoundingBox().getCenter().subtract(from);
                for (int i = -3; i <= 3; i++)
                    VelmorathOmenEntity.feather(server, this, from, way.yRot((i + (t / 8 % 2) * 0.5f) * 0.16f));
                playSound(SoundEvents.PHANTOM_FLAP, 3f, 1.3f);
            }
            case STEP -> {
                if (t == STEP_GONE && target != null)
                {
                    // Some e reaparece nas costas do alvo.
                    server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY(0.5), getZ(), 40, 0.5, 1.6, 0.5, 0.02);
                    Vec3 behind = Vec3.directionFromRotation(0, target.getYRot()).scale(-3.2);
                    setPos(target.getX() + behind.x, getY(), target.getZ() + behind.z);
                    setPos(getX(), floor() + hover(), getZ());
                    face(target.position(), 360);
                    playSound(SoundEvents.ENDERMAN_TELEPORT, 2f, 0.4f);
                }
                if (t == STEP_HIT)
                {
                    playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 3f, 0.5f);
                    Vec3 look = Vec3.directionFromRotation(0, getYRot());
                    for (LivingEntity e : victims(server, position(), 5.5))
                        if (e.position().subtract(position()).multiply(1, 0, 1).normalize().dot(look) > 0.35 || e.distanceTo(this) < 1.5)
                        {
                            wound(e, 13f);
                            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40), this);
                            e.push(look.x * 0.9, 0.35, look.z * 0.9);
                            e.hurtMarked = true;
                        }
                }
            }
            case PILLARS -> {
                if (t < 16 || t > 64 || t % 8 != 0)
                    return;
                for (LivingEntity e : foes(server))
                    VelmorathOmenEntity.pillar(server, this, e.position().add(random.nextGaussian() * 0.6, 0, random.nextGaussian() * 0.6));
                for (int i = 0; i < 3; i++)
                {
                    double a = random.nextDouble() * Math.PI * 2, r = 4 + random.nextDouble() * 10;
                    VelmorathOmenEntity.pillar(server, this, position().add(Math.cos(a) * r, 0, Math.sin(a) * r));
                }
                playSound(SoundEvents.BEACON_AMBIENT, 2f, 1.8f);
            }
            case RINGS -> {
                if (t == 20 || t == 36 || t == 52)
                    VelmorathOmenEntity.ring(server, this, position());
            }
            case MAW -> {
                if (t >= MAW_PULL && t < MAW_BITE)
                    for (LivingEntity e : victims(server, position(), 16))
                    {
                        Vec3 way = position().add(getLookAngle().multiply(2, 0, 2)).subtract(e.position()).multiply(1, 0, 1);
                        double k = 1 - Math.min(1, e.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
                        if (way.length() < 0.8 || k <= 0)
                            continue;
                        // Mais fraco de longe: correr para fora ainda salva.
                        Vec3 v = way.normalize().scale((0.05 + 0.07 * (1 - way.length() / 16)) * k);
                        e.push(v.x, 0, v.z);
                        e.hurtMarked = true;
                    }
                if (t == MAW_BITE)
                {
                    playSound(SoundEvents.EVOKER_FANGS_ATTACK, 4f, 0.5f);
                    for (LivingEntity e : victims(server, position().add(getLookAngle().multiply(2, 0, 2)), 4))
                    {
                        wound(e, 15f);
                        heal(15f);
                    }
                }
            }
            case JUGGLE -> {
                int k = t - JUGGLE_FROM;
                if (target == null || k < 0 || k % JUGGLE_STEP != 0 || k / JUGGLE_STEP >= ORBS)
                    return;
                Vec3 from = position().add(0, 5, 0).add(look().scale(1.6));
                VelmorathOmenEntity.orb(server, this, from, target.position().add(random.nextGaussian() * 0.7, 0, random.nextGaussian() * 0.7));
                playSound(SoundEvents.FIRECHARGE_USE, 2f, 0.8f + k * 0.01f);
            }
            case LAMP -> {
                if (t == LAMP_ONE - 6 || t == LAMP_TWO - 6)
                    playSound(SoundEvents.FISHING_BOBBER_THROW, 4f, 0.3f);
                if (t != LAMP_ONE && t != LAMP_TWO)
                    return;
                Vec3 at = position().add(look().scale(4.5));
                at = new Vec3(at.x, floor(), at.z);
                for (LivingEntity e : victims(server, at, 3.8))
                    wound(e, 14f);
                SpellFx.impact(server, SpellElement.FIRE, at.add(0, 0.4, 0), 2.4f);
                playSound(SoundEvents.ANVIL_LAND, 3f, 0.5f);
                VelmorathOmenEntity.ring(server, this, at);
            }
            case CARTWHEEL -> {
                float k = cartwheel(t);
                if (k < 0)
                    return;
                if (k == 0)
                {
                    hit.clear();
                    if (target != null)
                        face(target.position(), 360);
                    playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 3f, 0.6f);
                }
                Vec3 go = position().add(look().scale(0.85));
                setPos(go.x, getY() + Mth.clamp(floor() + hover() - getY(), -0.35, 0.35), go.z);
                for (LivingEntity e : victims(server, position(), 5))
                    if (e.position().subtract(position()).multiply(1, 0, 1).length() < 1.9 && hit.add(e.getId()))
                    {
                        wound(e, 11f);
                        Vec3 side = look().yRot(Mth.HALF_PI);
                        e.push(side.x * 0.8, 0.5, side.z * 0.8);
                        e.hurtMarked = true;
                    }
            }
            case DANCE -> judge(server, t, true);
            case FREEZE -> judge(server, t, false);
            case FLAME -> {
                if (t < FLAME_FROM || t > FLAME_TO)
                    return;
                if (t % 6 == 2)
                    playSound(SoundEvents.FIRECHARGE_USE, 3f, 0.5f);
                for (LivingEntity e : victims(server, position(), FLAME_REACH))
                {
                    Vec3 way = e.position().subtract(position());
                    double far = way.horizontalDistance(), off = Mth.wrapDegrees(Mth.atan2(way.z, way.x) * Mth.RAD_TO_DEG - 90 - getYRot());
                    // O fogo demora a chegar longe (o desenho se curva do mesmo jeito); perto dele a faixa é mais larga.
                    if (Math.abs(off - flameYaw(t - (float) far * 0.35f)) > 6 + 30 / Math.max(1, far) || way.y > 5 || t - marks.getOrDefault(e.getId(), -20) < 12)
                        continue;
                    marks.put(e.getId(), t);
                    wound(e, 8f);
                    e.setSecondsOnFire(4);
                }
            }
            default -> {}
        }
    }

    /** Comédia: quem ficar parado se fere. Tragédia: quem se mexer se fere. O começo é só aviso. */
    private void judge(ServerLevel server, int t, boolean dance)
    {
        if (t < JUDGE_FROM || t > JUDGE_TO)
            return;
        if (t % 8 == 2)
            playSound(dance ? SoundEvents.NOTE_BLOCK_BELL.value() : SoundEvents.WARDEN_HEARTBEAT, 3f, dance ? 0.7f + (t - JUDGE_FROM) * 0.02f : 0.6f);
        for (LivingEntity e : victims(server, position(), SIGHT))
        {
            Vec3 last = seen.put(e.getId(), e.position());
            if (last == null || e.position().subtract(last).horizontalDistance() > 0.04 == dance)
                continue;
            // Só depois de alguns ticks de erro: um tropeço da conexão não condena ninguém.
            if (marks.merge(e.getId(), 1, Integer::sum) == 8)
            {
                wound(e, 14f);
                e.addEffect(new MobEffectInstance(dance ? MobEffects.CONFUSION : MobEffects.MOVEMENT_SLOWDOWN, 100, 1), this);
                SpellFx.impact(server, dance ? SpellElement.FIRE : SpellElement.GRAVITY, e.position().add(0, 1, 0), 1.2f);
            }
        }
    }

    /** A direção em que o corpo está virado (reta, sem altura). */
    private Vec3 look()
    {
        return Vec3.directionFromRotation(0, getYRot());
    }

    /** O véu cai: treme, a máscara racha e se abre, e um grito empurra todo mundo. */
    private void unveil(ServerLevel server, int t)
    {
        setPos(getX(), getY() + Mth.clamp(floor() + 1.1 - getY(), -0.05, 0.05), getZ());
        if (t % 12 == 0 && t < 48)
            playSound(SoundEvents.GLASS_BREAK, 2f, 0.4f + t / 100f);
        if (t == 20)
            rift = VelmorathOmenEntity.reopen(server, this);
        if (t >= 40 && t <= 75)
            server.sendParticles(ParticleTypes.FLAME, getX(), getY() + 4.5, getZ(), 8, 0.6, 0.9, 0.6, 0.04);
        if (t == 72)
        {
            playSound(SoundEvents.WITHER_SPAWN, 4f, 0.7f);
            SpellFx.impact(server, SpellElement.FIRE, position().add(0, 4, 0), 3f);
            for (LivingEntity e : victims(server, position(), 9))
            {
                Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize();
                e.push(out.x * 1.5, 0.6, out.z * 1.5);
                e.hurtMarked = true;
            }
        }
        if (t >= UNVEIL_TICKS)
            stage(SUN);
    }

    /** Quem ele ataca por escolha: jogadores em combate e o alvo atual. */
    private List<LivingEntity> foes(ServerLevel server)
    {
        List<LivingEntity> found = new ArrayList<>(victims(server, position(), 40));
        found.removeIf(e -> !(e instanceof Player) && e != getTarget());
        return found;
    }

    /** Quem um golpe pode ferir em volta de "at" (sem jogadores no criativo). */
    List<LivingEntity> victims(ServerLevel server, Vec3 at, double radius)
    {
        return server.getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(radius),
                e -> e != this && e.isAlive() && !e.isSpectator() && !(e instanceof Player p && p.isCreative()) && e.position().distanceTo(at) <= radius);
    }

    void wound(LivingEntity e, float damage)
    {
        e.hurt(damageSources().indirectMagic(this, this), damage * (stage() == SUN ? 1.3f : 1.2f));
    }

    static float ease(float t)
    {
        t = Mth.clamp(t, 0, 1);
        return t * t * (3 - 2 * t);
    }

    // ---------- cliente ----------

    private void clientTick()
    {
        boolean sun = unveiled(tickCount) > 0.5f;
        if (random.nextInt(2) == 0)
            level().addParticle(SpellFx.mote(sun ? SpellElement.FIRE : SpellElement.GRAVITY, 1f), getRandomX(0.9), getY() + random.nextDouble() * 4, getRandomZ(0.9), 0, sun ? 0.04 : -0.02, 0);
        if (attack() == DANCE)
            level().addParticle(ParticleTypes.NOTE, getRandomX(1.6), getY() + 3 + random.nextDouble() * 3, getRandomZ(1.6), random.nextDouble(), 0, 0);
        if (attack() == FREEZE)
            level().addParticle(ParticleTypes.FALLING_OBSIDIAN_TEAR, getRandomX(0.6), getY() + 4.5, getRandomZ(0.6), 0, 0, 0);
        if (attack() == MAW)
            for (int i = 0; i < 4; i++)
            {
                double a = random.nextDouble() * Math.PI * 2, r = 5 + random.nextDouble() * 8;
                level().addParticle(ParticleTypes.PORTAL, getX() + Math.cos(a) * 0.5, getY() + 2.5, getZ() + Math.sin(a) * 0.5, Math.cos(a) * r, -1, Math.sin(a) * r);
            }
    }

    // ---------- morte e regras ----------

    /** Na barra de chefe e nas mensagens de morte, o nome vem com o título. */
    @Override
    public Component getDisplayName()
    {
        return hasCustomName() ? super.getDisplayName() : Component.translatable("entity.magick.velmorath.title");
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        // Intocável enquanto desce, enquanto a câmera está na lâmpada e enquanto o véu cai.
        if ((stage() == DESCENT || stage() == UNVEILING || stage() == HUNT && tickCount - stageStart < HUNT_GO) && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY))
            return false;
        return super.hurt(source, amount);
    }

    @Override
    public void die(DamageSource source)
    {
        super.die(source);
        if (level().isClientSide)
            return;
        attack(NONE);
        stage(DYING);
        playSound(SoundEvents.WITHER_DEATH, 4f, 0.5f);
    }

    @Override
    protected void tickDeath()
    {
        deathTime++;
        if (!(level() instanceof ServerLevel server) || isRemoved())
            return;
        setPos(getX(), getY() + 0.03, getZ());
        if (deathTime % 10 == 0)
            SpellFx.impact(server, SpellElement.LIGHT, position().add(random.nextGaussian(), 2 + random.nextDouble() * 3, random.nextGaussian()), 1f);
        if (deathTime >= DEATH_TICKS)
        {
            playSound(SoundEvents.TOTEM_USE, 4f, 0.5f);
            server.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 3, getZ(), 150, 0.6, 1.5, 0.6, 0.3);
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
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putInt("Stage", stage());
        if (home != null)
            tag.putLong("Home", BlockPos.containing(home).asLong());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        // As cenas (descida, queda do véu) não continuam do meio: pulam para a etapa seguinte.
        if (tag.contains("Stage"))
            entityData.set(STAGE, tag.getInt("Stage") >= UNVEILING && tag.getInt("Stage") != HUNT ? SUN : VEILED);
        if (tag.contains("Home"))
            home = Vec3.atBottomCenterOf(BlockPos.of(tag.getLong("Home")));
    }

    /** Pelo ovo gerador (ou /summon) ele já chega caçando. */
    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData data, @Nullable CompoundTag tag)
    {
        stage(HUNT);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    protected boolean shouldDespawnInPeaceful()
    {
        return false; // o ovo do dragão sumiria junto
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public boolean isPushable()
    {
        return false;
    }

    @Override
    protected void doPush(Entity entity)
    {
    }

    @Override
    public boolean isInWall()
    {
        return false;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return false;
    }

    @Override
    public boolean canChangeDimensions()
    {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return stage() == SUN ? SoundEvents.WARDEN_AGITATED : SoundEvents.ELDER_GUARDIAN_AMBIENT_LAND;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return stage() == SUN ? SoundEvents.WITHER_HURT : SoundEvents.DECORATED_POT_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WARDEN_DEATH;
    }

    @Override
    protected float getSoundVolume()
    {
        return 2f;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.5f;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 128 * 128;
    }
}

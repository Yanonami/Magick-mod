package com.yanonami.magick.entity;

import com.yanonami.magick.domain.DomainHazards;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.Comparator;

/**
 * A quarta leva de magias, uma por elemento, todas numa entidade só (qual delas vem em {@link Kind}). As posições
 * saem do tick e dos dados sincronizados, para o SpellworkRenderer desenhar o mesmo que o servidor fere.
 */
public class SpellworkEntity extends ForbiddenEffectEntity
{
    public enum Kind
    {
        ANVIL(SpellElement.FIRE, 80), GEYSERS(SpellElement.WATER, 44), PENDULUM(SpellElement.EARTH, 40), COILS(SpellElement.LIGHTNING, 120),
        AVALANCHE(SpellElement.ICE, 56), MOON(SpellElement.GRAVITY, 100), BELL(SpellElement.DEATH, 90), FLYTRAPS(SpellElement.NATURE, 140),
        PRISM(SpellElement.LIGHT, 60), DISC(SpellElement.AIR, 40);

        public final SpellElement element;
        public final int life;

        Kind(SpellElement element, int life)
        {
            this.element = element;
            this.life = life;
        }
    }

    // Tempos e medidas que o desenho também usa.
    public static final int ANVIL_FALL = 14, GEYSER_COUNT = 6, SWING_START = 6, SWING = 24, BELL_DROP = 10, TRAP_COUNT = 5, TRAP_EVERY = 20;
    public static final int[] TOLLS = {20, 45, 70};
    public static final float POOL = 3f, CAGE = 3.5f, ARM = 8f, MOON_R = 3.2f, BELL_R = 6f, RAY = 14f, DISC_REACH = 14f;

    private static final EntityDataAccessor<Integer> KIND = SynchedEntityData.defineId(SpellworkEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(SpellworkEntity.class, EntityDataSerializers.VECTOR3);

    public SpellworkEntity(EntityType<? extends SpellworkEntity> type, Level level)
    {
        super(type, level);
        noCulling = true;
    }

    public static void cast(ServerPlayer caster, Kind kind)
    {
        Vec3 flat = Vec3.directionFromRotation(0, caster.getYRot()), look = caster.getLookAngle();
        Vec3 at = switch (kind)
        {
            case ANVIL, COILS, BELL -> near(caster, 18);
            case FLYTRAPS -> near(caster, 14);
            case GEYSERS -> caster.position();
            case PENDULUM -> caster.position().add(flat.scale(4)).add(0, ARM + 1, 0);
            case AVALANCHE -> caster.position().add(flat.scale(1.5));
            case MOON, PRISM, DISC -> caster.getEyePosition();
        };
        SpellworkEntity e = new SpellworkEntity(ModEntities.SPELLWORK.get(), caster.level());
        e.entityData.set(KIND, kind.ordinal());
        e.aim(kind == Kind.DISC || kind == Kind.PRISM ? look : flat);
        e.setup(caster, at);
        caster.level().addFreshEntity(e);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(KIND, 0);
        entityData.define(AIM, new Vector3f(0, 0, 1));
    }

    public Kind kind()
    {
        return Kind.values()[Math.floorMod(entityData.get(KIND), Kind.values().length)];
    }

    public Vec3 aim()
    {
        return new Vec3(entityData.get(AIM));
    }

    private void aim(Vec3 v)
    {
        entityData.set(AIM, v.toVector3f());
    }

    // ---------- a coreografia, igual dos dois lados ----------

    /** Onde nasce o gêiser i, relativo à entidade. */
    public static Vec3 geyser(Vec3 aim, int i)
    {
        return aim.scale(2.5 + i * 2.2);
    }

    public static int geyserAt(int i)
    {
        return 4 + i * 4;
    }

    /** O ângulo do pêndulo (radianos, 0 = em pé embaixo do eixo). */
    public static float swing(float t)
    {
        float k = Mth.clamp((t - SWING_START) / SWING, 0f, 1f);
        return (float) Math.toRadians(-75 + 150 * (0.5f - 0.5f * Mth.cos(k * Mth.PI)));
    }

    /** A pedra do pêndulo, relativa ao eixo. */
    public static Vec3 bob(Vec3 aim, float t)
    {
        Vec3 side = new Vec3(-aim.z, 0, aim.x);
        float a = swing(t);
        return side.scale(Mth.sin(a) * ARM).add(0, -Mth.cos(a) * ARM, 0);
    }

    /** Tamanho da bola de neve. */
    public static float snow(float t)
    {
        return 0.8f + Math.min(t, 50) * 0.035f;
    }

    /** As flores famintas em volta do centro. */
    public static Vec3 trap(long seed, int i)
    {
        double a = i * Math.PI * 2 / TRAP_COUNT + DomainHazards.hash(seed, i, 1);
        double r = 1.6 + DomainHazards.hash(seed, i, 2) * 2.2;
        return new Vec3(Math.cos(a) * r, 0, Math.sin(a) * r);
    }

    /** 0..1: quanto a boca da flor i está fechada (mordendo) agora. */
    public static float bite(int i, float t)
    {
        float k = Math.floorMod((int) t - 8 - i * 4, TRAP_EVERY) + (t - (int) t);
        return k < 3 ? k / 3 : k < 6 ? 1 - (k - 3) / 3 : 0;
    }

    /** A direção do raio j do prisma, varrendo para os lados. */
    public static Vec3 ray(Vec3 aim, int j, float t)
    {
        float yaw = (float) Math.atan2(aim.z, aim.x) + (j - 1) * 0.45f + Mth.sin(t * 0.14f + j) * 0.35f;
        double y = Mth.clamp(aim.y, -0.4, 0.4);
        return new Vec3(Math.cos(yaw), y, Math.sin(yaw)).normalize();
    }

    /** Disco: de 0 a 1 vai, de 1 a 0 volta. */
    public static float out(float t)
    {
        return Mth.sin(Mth.PI * Mth.clamp(t / Kind.DISC.life, 0f, 1f));
    }

    @Override
    public void tick()
    {
        super.tick();
        Kind kind = kind();
        if (!(level() instanceof ServerLevel server))
        {
            level().addParticle(SpellFx.mote(kind.element, 0.7f), getRandomX(1.2), getY() + random.nextDouble(), getRandomZ(1.2), 0, 0.02, 0);
            return;
        }
        Entity owner = owner(server);
        if (owner == null || !owner.isAlive() || owner.level() != server || tickCount > kind.life)
        {
            discard();
            return;
        }
        int t = tickCount;
        Vec3 c = position();
        switch (kind)
        {
            case ANVIL -> {
                // Uma bigorna em brasa despenca do céu; onde bate fica uma poça derretida.
                if (t == ANVIL_FALL)
                {
                    sound(SoundEvents.ANVIL_LAND, 2f, 0.6f);
                    server.sendParticles(ParticleTypes.EXPLOSION, c.x, c.y + 0.5, c.z, 3, 0.8, 0.2, 0.8, 0);
                    for (LivingEntity e : foes(server, c, 3.5))
                    {
                        strike(e, owner, 14f);
                        e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 9), owner);
                        shove(e, e.position().subtract(c), 0.9, 0.5);
                    }
                }
                if (t > ANVIL_FALL && t % 10 == 0)
                    for (LivingEntity e : foes(server, c, POOL, 1.5))
                    {
                        strike(e, owner, 2f);
                        e.setSecondsOnFire(3);
                    }
                if (t > ANVIL_FALL)
                    server.sendParticles(ParticleTypes.LAVA, c.x, c.y + 0.1, c.z, 1, POOL * 0.6, 0, POOL * 0.6, 0);
            }
            case GEYSERS -> {
                // Gêiseres rompem o chão um depois do outro, à frente do conjurador.
                for (int i = 0; i < GEYSER_COUNT; i++)
                    if (t == geyserAt(i))
                    {
                        Vec3 g = c.add(geyser(aim(), i));
                        server.sendParticles(ParticleTypes.SPLASH, g.x, g.y + 1, g.z, 40, 0.4, 1.5, 0.4, 0.4);
                        server.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, g.x, g.y + 0.5, g.z, 20, 0.3, 1.2, 0.3, 0.2);
                        server.playSound(null, g.x, g.y, g.z, SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, net.minecraft.sounds.SoundSource.PLAYERS, 2f, 0.7f);
                        for (LivingEntity e : foes(server, g, 1.8, 3))
                        {
                            strike(e, owner, 6f);
                            e.setDeltaMovement(e.getDeltaMovement().x * 0.3, 1.15 * yielding(e), e.getDeltaMovement().z * 0.3);
                            e.hurtMarked = true;
                        }
                    }
            }
            case PENDULUM -> {
                // Um pêndulo de granito atravessa a frente do conjurador de um lado ao outro.
                if (t == SWING_START)
                    sound(SoundEvents.PLAYER_ATTACK_SWEEP, 2f, 0.4f);
                if (t < SWING_START || t > SWING_START + SWING)
                    return;
                Vec3 b = c.add(bob(aim(), t)), next = bob(aim(), t + 1).subtract(bob(aim(), t));
                for (LivingEntity e : foes(server, b, 2.2, 2.5))
                    if (hit.add(e.getId()))
                    {
                        strike(e, owner, 12f);
                        shove(e, next, 1.6, 0.4);
                        sound(SoundEvents.STONE_BREAK, 1.5f, 0.6f);
                    }
            }
            case COILS -> {
                // Quatro bobinas formam uma gaiola: dentro, choques; quem tenta sair é jogado de volta.
                if (t == 1)
                    sound(SoundEvents.BEACON_ACTIVATE, 1.5f, 1.8f);
                for (LivingEntity e : foes(server, c, CAGE + 2, 3))
                {
                    Vec3 rel = e.position().subtract(c);
                    boolean in = Math.abs(rel.x) < CAGE && Math.abs(rel.z) < CAGE;
                    if (in && t % 10 == 0)
                    {
                        strike(e, owner, 4f);
                        e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 30, 0), owner);
                        SpellFx.crackle(server, SpellElement.LIGHTNING, c.add(CAGE, 2, CAGE), chest(e), random);
                    }
                    if (!in && Math.max(Math.abs(rel.x), Math.abs(rel.z)) < CAGE + 1)
                        shove(e, rel.scale(-1), 0.6, 0.1);
                }
                if (t % 10 == 0)
                    sound(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.6f, 1.8f);
            }
            case AVALANCHE -> {
                // Uma bola de neve rola para a frente crescendo; quanto maior, mais fere. Estoura no fim ou na parede.
                float size = snow(t);
                boolean free = advance(aim().scale(0.45));
                for (LivingEntity e : touched(server, size * 0.6))
                {
                    strike(e, owner, 4 + size * 3);
                    e.setTicksFrozen(Math.min(e.getTicksFrozen() + 80, 300));
                    shove(e, aim(), 0.8, 0.5);
                }
                if (!free || t == Kind.AVALANCHE.life)
                {
                    server.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY() + size, getZ(), 60, size, size, size, 0.1);
                    sound(SoundEvents.POWDER_SNOW_BREAK, 2f, 0.5f);
                    for (LivingEntity e : foes(server, position(), size + 1.5))
                    {
                        strike(e, owner, 6f);
                        e.setTicksFrozen(300);
                    }
                    discard();
                }
            }
            case MOON -> {
                // Uma lua pesada orbita o conjurador três vezes, esmagando quem estiver na órbita.
                float a = t * 0.19f;
                setPos(owner.position().add(Math.cos(a) * MOON_R, 1.2, Math.sin(a) * MOON_R));
                if (t % 33 == 0)
                    hit.clear();
                for (LivingEntity e : foes(server, position(), 1.6, 2))
                    if (hit.add(e.getId()))
                    {
                        strike(e, owner, 7f);
                        shove(e, e.position().subtract(owner.position()), 1.1, 0.3);
                        sound(SoundEvents.ANVIL_PLACE, 0.8f, 0.5f);
                    }
            }
            case BELL -> {
                // Um sino cai e toca três vezes; cada toque solta uma onda que murcha quem alcança.
                if (t == BELL_DROP)
                    sound(SoundEvents.ANVIL_LAND, 1.5f, 0.4f);
                for (int toll : TOLLS)
                    if (t == toll)
                    {
                        sound(SoundEvents.BELL_BLOCK, 4f, 0.5f);
                        for (LivingEntity e : foes(server, c, BELL_R, 4))
                        {
                            strike(e, owner, 6f);
                            e.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 1), owner);
                            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 2), owner);
                        }
                    }
            }
            case FLYTRAPS -> {
                // Flores famintas brotam em volta do ponto e mordem o inimigo mais perto de cada uma, curando o conjurador.
                for (int i = 0; i < TRAP_COUNT; i++)
                {
                    if (Math.floorMod(t - 8 - i * 4, TRAP_EVERY) != 3)
                        continue;
                    Vec3 f = c.add(trap(getId(), i));
                    foes(server, f, 2.8, 2.5).stream().min(Comparator.comparingDouble(e -> e.distanceToSqr(f))).ifPresent(e -> {
                        strike(e, owner, 5f);
                        e.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), owner);
                        if (owner instanceof LivingEntity l)
                            l.heal(1f);
                        server.playSound(null, f.x, f.y, f.z, SoundEvents.SNIFFER_EAT, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 0.7f);
                    });
                }
            }
            case PRISM -> {
                // Um prisma sobre a cabeça parte a luz em três raios que varrem para os lados, seguindo o olhar.
                setPos(owner.getEyePosition().add(0, 0.9, 0));
                aim(owner.getLookAngle());
                if (t == 1)
                    sound(SoundEvents.AMETHYST_BLOCK_RESONATE, 2f, 1.4f);
                if (t % 6 != 0)
                    return;
                for (int j = 0; j < 3; j++)
                {
                    Vec3 d = ray(aim(), j, t), end = position().add(d.scale(RAY));
                    for (LivingEntity e : foes(server, position().add(d.scale(RAY / 2)), RAY / 2 + 1, RAY))
                    {
                        Vec3 p = chest(e).subtract(position());
                        double along = p.dot(d);
                        if (along > 0 && along < RAY && p.subtract(d.scale(along)).length() < 1.1)
                            strike(e, owner, e.isInvertedHealAndHarm() ? 6f : 3f);
                    }
                    SpellFx.impact(server, SpellElement.LIGHT, end, 0.4f);
                }
            }
            case DISC -> {
                // Um disco de vento vai até longe e volta para a mão, cortando na ida e na volta.
                if (t == Kind.DISC.life / 2)
                    hit.clear();
                Vec3 eye = owner.getEyePosition();
                setPos(eye.add(aim().scale(DISC_REACH * out(t))));
                for (LivingEntity e : touched(server, 0.9))
                {
                    strike(e, owner, 6f);
                    shove(e, aim(), 0.3, 0.6);
                }
                if (t % 5 == 0)
                    sound(SoundEvents.PLAYER_ATTACK_SWEEP, 0.8f, 1.6f);
            }
        }
    }
}

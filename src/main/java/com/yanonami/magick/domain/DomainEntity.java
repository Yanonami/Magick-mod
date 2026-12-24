package com.yanonami.magick.domain;

import com.yanonami.magick.entity.ForbiddenEffectEntity;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * A Expansão de Domínio: uma cúpula de raio {@link #RADIUS} em volta de onde o dono a abriu. Abre (OPEN ticks), fica
 * ativa (ACTIVE) e se desfaz (CLOSE). Dentro dela os inimigos não conseguem sair (a parede os empurra de volta) e
 * sofrem o "acerto garantido" do elemento a cada momento; o dono fica mais forte lá dentro (ver {@link Domains}).
 * Nunca é salva no mundo. A linha do tempo é a mesma no cliente ({@code DomainRenderer}).
 */
public class DomainEntity extends Entity
{
    public static final float RADIUS = 14f;
    public static final int OPEN = 30, ACTIVE = 400, CLOSE = 20, LIFE = OPEN + ACTIVE + CLOSE;
    private static final EntityDataAccessor<Integer> ELEMENT = SynchedEntityData.defineId(DomainEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> CASTER = SynchedEntityData.defineId(DomainEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> GAZE = SynchedEntityData.defineId(DomainEntity.class, EntityDataSerializers.INT),
            GAZE_AT = SynchedEntityData.defineId(DomainEntity.class, EntityDataSerializers.INT);
    private @Nullable UUID owner;

    public DomainEntity(EntityType<? extends DomainEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(ELEMENT, 0);
        entityData.define(CASTER, 0);
        entityData.define(GAZE, 0);
        entityData.define(GAZE_AT, 0);
    }

    public void setup(ServerPlayer caster, SpellElement element)
    {
        owner = caster.getUUID();
        entityData.set(ELEMENT, element.ordinal());
        entityData.set(CASTER, caster.getId());
        moveTo(caster.getX(), caster.getY(), caster.getZ());
    }

    public SpellElement element()
    {
        return SpellElement.values()[Mth.clamp(entityData.get(ELEMENT), 0, SpellElement.values().length - 1)];
    }

    /** O id de quem abriu (para o gesto de mãos no cliente). */
    public int caster()
    {
        return entityData.get(CASTER);
    }

    public @Nullable UUID owner()
    {
        return owner;
    }

    /** O raio atual (cresce ao abrir, encolhe ao fechar). */
    public float radius(float partial)
    {
        float t = tickCount + partial;
        if (t < OPEN)
        {
            float k = t / OPEN;
            return RADIUS * (1 - (1 - k) * (1 - k) * (1 - k));
        }
        if (t > OPEN + ACTIVE)
            return RADIUS * Math.max(0, 1 - (t - OPEN - ACTIVE) / CLOSE);
        return RADIUS;
    }

    public boolean inside(Entity e)
    {
        return e.position().distanceTo(position()) < radius(0);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double d)
    {
        return d < 160 * 160;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        Player caster = owner == null ? null : server.getPlayerByUUID(owner);
        if (tickCount >= LIFE || caster == null || !caster.isAlive() || caster.level() != level())
        {
            if (caster != null && tickCount < LIFE)
                Domains.closed((ServerPlayer) caster);
            discard();
            return;
        }
        if (tickCount == LIFE - CLOSE)
            playSound(SoundEvents.BEACON_DEACTIVATE, 3f, 0.5f);
        if (tickCount == OPEN)
        {
            server.playSound(null, blockPosition(), SoundEvents.END_PORTAL_SPAWN, SoundSource.PLAYERS, 2f, 0.8f);
            server.sendParticles(SpellFx.shockwave(element(), true, RADIUS / 2), getX(), getY() + 0.2, getZ(), 1, 0, 0, 0, 0);
        }
        float r = radius(0);
        // Partículas da parede e do chão.
        for (int i = 0; i < 6; i++)
        {
            double a = random.nextDouble() * Mth.TWO_PI, b = random.nextDouble() * Math.PI / 2;
            server.sendParticles(SpellFx.mote(element(), 1.6f), getX() + Math.cos(a) * Math.cos(b) * r, getY() + Math.sin(b) * r,
                    getZ() + Math.sin(a) * Math.cos(b) * r, 1, 0, 0, 0, 0);
        }
        if (tickCount < OPEN)
            return;
        List<LivingEntity> foes = level().getEntitiesOfClass(LivingEntity.class, new AABB(position(), position()).inflate(RADIUS + 2),
                e -> e != caster && e.isAlive() && ForbiddenEffectEntity.hostile(e, caster));
        int t = tickCount - OPEN;
        for (LivingEntity e : foes)
        {
            Vec3 rel = e.position().subtract(position());
            double d = rel.length();
            if (d > RADIUS + 1.5)
                continue;
            // A parede: quem tenta sair volta para dentro.
            if (d > RADIUS - 1.5)
            {
                Vec3 in = rel.normalize().scale(-0.6);
                e.setDeltaMovement(in.x, Math.min(e.getDeltaMovement().y, 0.1), in.z);
                e.hurtMarked = true;
            }
        }
        foes.removeIf(e -> e.position().distanceTo(position()) > RADIUS + 1.5);
        hazards(server, caster, foes, t);
        Domains.casterTick((ServerPlayer) caster, this, t);
    }

    private void hit(LivingEntity e, Player caster, float damage)
    {
        e.invulnerableTime = 0;
        e.hurt(damageSources().indirectMagic(this, caster), damage);
    }

    /** Quem já levou o golpe de cada evento (onda, lâmina, meteoro): chave = evento << 32 | id. */
    private final java.util.Set<Long> struck = new java.util.HashSet<>();
    /** Gelo: quando cada inimigo virou estátua. */
    private final java.util.Map<Integer, Integer> encased = new java.util.HashMap<>();

    private boolean once(int event, LivingEntity e)
    {
        return struck.add((long) event << 32 | (e.getId() & 0xFFFFFFFFL));
    }

    public int gazeTarget()
    {
        return entityData.get(GAZE);
    }

    public int gazeAt()
    {
        return entityData.get(GAZE_AT);
    }

    /** O acerto garantido de cada elemento: cada domínio tem o seu jeito de ferir (ver DomainHazards). */
    private void hazards(ServerLevel server, Player caster, List<LivingEntity> foes, int t)
    {
        long seed = getId();
        Vec3 c = position();
        switch (element())
        {
            case FIRE -> {
                // Ondas de chama saem do sol caído: quem estiver no chão quando a frente passa queima. Pular salva.
                float ring = DomainHazards.flareRadius(t);
                int wave = t / DomainHazards.FLARE_EVERY;
                if (t % DomainHazards.FLARE_EVERY == 0)
                    playSound(SoundEvents.BLAZE_SHOOT, 3f, 0.5f);
                if (ring > 0)
                    for (LivingEntity e : foes)
                    {
                        double d = e.position().subtract(c).horizontalDistance();
                        if (Math.abs(d - ring) < 1.3 && e.getY() - getY() < 1.4 && once(wave, e))
                        {
                            hit(e, caster, 9f);
                            e.setSecondsOnFire(5);
                            server.sendParticles(ParticleTypes.FLAME, e.getX(), e.getY() + 0.5, e.getZ(), 15, 0.3, 0.5, 0.3, 0.05);
                        }
                    }
            }
            case WATER -> {
                // O mar sem ar (todos se afogam aos poucos) e maremotos que atravessam o domínio arrastando tudo.
                int k = t / DomainHazards.WAVE_EVERY;
                double front = DomainHazards.waveFront(t);
                Vec3 dir = DomainHazards.waveDir(seed, k);
                if (t % DomainHazards.WAVE_EVERY == 0)
                    playSound(SoundEvents.ELDER_GUARDIAN_CURSE, 2f, 0.6f);
                for (LivingEntity e : foes)
                {
                    e.setAirSupply(Math.max(-19, e.getAirSupply() - 6));
                    if (!Double.isNaN(front) && Math.abs(e.position().subtract(c).dot(dir) - front) < 1.6 && once(k, e))
                    {
                        hit(e, caster, 7f);
                        e.setDeltaMovement(dir.scale(1.5).add(0, 0.4, 0));
                        e.hurtMarked = true;
                        server.sendParticles(ParticleTypes.SPLASH, e.getX(), e.getY() + 1, e.getZ(), 30, 0.5, 0.6, 0.5, 0.3);
                    }
                }
            }
            case EARTH -> {
                // Chuva de meteoros: caem sem parar em pontos espalhados, cada um explode onde bate.
                for (int i = Math.max(0, (t - DomainHazards.METEOR_FALL) / DomainHazards.METEOR_EVERY); DomainHazards.meteorLands(i) <= t; i++)
                {
                    if (DomainHazards.meteorLands(i) != t)
                        continue;
                    Vec3 at = c.add(DomainHazards.meteorTarget(seed, i));
                    server.sendParticles(ParticleTypes.EXPLOSION, at.x, at.y + 0.5, at.z, 2, 0.5, 0.2, 0.5, 0);
                    server.sendParticles(ParticleTypes.LAVA, at.x, at.y + 0.3, at.z, 6, 0.6, 0.1, 0.6, 0);
                    server.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.7f, 0.7f + random.nextFloat() * 0.4f);
                    for (LivingEntity e : foes)
                        if (e.position().distanceTo(at) < 3.2)
                        {
                            hit(e, caster, 8f);
                            Vec3 out = e.position().subtract(at).multiply(1, 0, 1);
                            e.setDeltaMovement(out.lengthSqr() < 0.01 ? new Vec3(0, 0.6, 0) : out.normalize().scale(0.7).add(0, 0.45, 0));
                            e.hurtMarked = true;
                        }
                }
            }
            case LIGHTNING -> {
                // Cercas de raio giram como os ponteiros de um relógio: encostar nelas eletrocuta.
                if (!DomainHazards.fenceOn(t))
                    return;
                if (t % DomainHazards.FENCE_EVERY == 0)
                    playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.5f, 1.4f);
                for (LivingEntity e : foes)
                {
                    Vec3 rel = e.position().subtract(c);
                    for (int j = 0; j < DomainHazards.FENCES; j++)
                    {
                        double a = DomainHazards.fenceAngle(t, j);
                        double off = Math.abs(rel.x * Math.sin(a) - rel.z * Math.cos(a));
                        if (off < 0.9 && e.invulnerableTime == 0 && t % 8 == 0)
                        {
                            hit(e, caster, 6f);
                            e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 50, 1), caster);
                            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, e.getX(), e.getY() + 1, e.getZ(), 12, 0.3, 0.5, 0.3, 0.2);
                            break;
                        }
                    }
                }
            }
            case ICE -> {
                // A geada sobe em quem está dentro; quando congela de vez, vira estátua e depois estilhaça.
                for (LivingEntity e : foes)
                {
                    Integer since = encased.get(e.getId());
                    if (since == null)
                    {
                        e.setTicksFrozen(e.getTicksFrozen() + 5);
                        e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, Math.min(3, e.getTicksFrozen() / 80)), caster);
                        if (e.getTicksFrozen() >= e.getTicksRequiredToFreeze() + 120)
                        {
                            encased.put(e.getId(), t);
                            playSound(SoundEvents.GLASS_PLACE, 1.5f, 0.6f);
                        }
                    }
                    else if (t - since < DomainHazards.ENCASE)
                    {
                        e.setDeltaMovement(0, Math.min(0, e.getDeltaMovement().y), 0);
                        e.hurtMarked = true;
                        e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 9), caster);
                    }
                    else
                    {
                        hit(e, caster, 13f);
                        e.setTicksFrozen(0);
                        encased.remove(e.getId());
                        server.sendParticles(new net.minecraft.core.particles.BlockParticleOption(ParticleTypes.BLOCK, net.minecraft.world.level.block.Blocks.ICE.defaultBlockState()),
                                e.getX(), e.getY() + 1, e.getZ(), 40, 0.4, 0.6, 0.4, 0.1);
                        server.playSound(null, e.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.5f, 0.7f);
                    }
                }
            }
            case GRAVITY -> {
                // O horizonte se inverte: todos caem para o alto, rumo ao buraco negro, e depois despencam.
                int phase = t % DomainHazards.FLIP_EVERY;
                for (LivingEntity e : foes)
                {
                    if (DomainHazards.flipped(t))
                    {
                        e.setDeltaMovement(e.getDeltaMovement().multiply(0.6, 0, 0.6).add(0, 0.28, 0));
                        e.fallDistance = 0;
                    }
                    else if (phase == DomainHazards.FLIP_UP)
                    {
                        e.setDeltaMovement(0, -2.4, 0);
                        e.fallDistance = 0;
                        hit(e, caster, 5f);
                    }
                    else if (e.getDeltaMovement().y > 0)
                        e.setDeltaMovement(e.getDeltaMovement().multiply(0.8, 0.2, 0.8)); // pesado demais para pular
                    e.hurtMarked = true;
                }
                if (phase == 0)
                    playSound(SoundEvents.PORTAL_TRIGGER, 2f, 0.5f);
                if (phase == DomainHazards.FLIP_UP)
                    playSound(SoundEvents.WARDEN_SONIC_BOOM, 1.5f, 0.6f);
            }
            case DEATH -> {
                // A galeria escolhe alguém para olhar; quem é encarado até o fim leva o golpe da morte.
                int phase = t % DomainHazards.GAZE_EVERY;
                if (phase == 0 && !foes.isEmpty())
                {
                    LivingEntity pick = foes.get(random.nextInt(foes.size()));
                    entityData.set(GAZE, pick.getId());
                    entityData.set(GAZE_AT, t);
                    pick.addEffect(new MobEffectInstance(MobEffects.GLOWING, DomainHazards.GAZE_LOCK + 4, 0), caster);
                    playSound(SoundEvents.WARDEN_HEARTBEAT, 3f, 0.6f);
                }
                if (phase == DomainHazards.GAZE_LOCK && level().getEntity(gazeTarget()) instanceof LivingEntity e && e.isAlive() && inside(e))
                {
                    hit(e, caster, 12f);
                    e.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 1), caster);
                    caster.heal(3f);
                    server.sendParticles(ParticleTypes.SCULK_SOUL, e.getX(), e.getY() + 1, e.getZ(), 20, 0.4, 0.6, 0.4, 0.05);
                    playSound(SoundEvents.WARDEN_SONIC_BOOM, 1.2f, 1.4f);
                }
                if (phase == DomainHazards.GAZE_LOCK + 2)
                    entityData.set(GAZE, 0);
            }
            case NATURE -> {
                // As raízes agarram todos ao mesmo tempo e envenenam; ao soltar, espinhos brotam de cada um.
                int phase = t % DomainHazards.ROOT_EVERY;
                for (LivingEntity e : foes)
                {
                    if (DomainHazards.rooted(t))
                    {
                        e.setDeltaMovement(0, Math.min(0, e.getDeltaMovement().y), 0);
                        e.hurtMarked = true;
                        if (phase % 10 == 0)
                            e.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 1), caster);
                    }
                    else if (phase == DomainHazards.ROOT_HOLD)
                    {
                        hit(e, caster, 7f);
                        server.sendParticles(ParticleTypes.CHERRY_LEAVES, e.getX(), e.getY() + 0.5, e.getZ(), 16, 0.4, 0.4, 0.4, 0);
                    }
                }
                if (phase == 0)
                    playSound(SoundEvents.ROOTED_DIRT_BREAK, 2f, 0.5f);
                if (phase == DomainHazards.ROOT_HOLD)
                    playSound(SoundEvents.SWEET_BERRY_BUSH_BREAK, 2f, 0.6f);
            }
            case LIGHT -> {
                // Colunas de sol passeiam pelo chão: dentro delas se queima (os mortos-vivos, em dobro).
                for (LivingEntity e : foes)
                    for (int j = 0; j < DomainHazards.COLUMNS; j++)
                        if (e.position().subtract(c.add(DomainHazards.column(seed, t, j))).horizontalDistance() < DomainHazards.COLUMN_R)
                        {
                            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0), caster);
                            if (t % 8 == 0)
                            {
                                boolean undead = e.isInvertedHealAndHarm();
                                hit(e, caster, undead ? 10f : 5f);
                                if (undead)
                                    e.setSecondsOnFire(4);
                            }
                            break;
                        }
            }
            case AIR -> {
                // Lâminas de vento cruzam o domínio de um lado ao outro; quem estiver no caminho é cortado e lançado.
                for (int k = Math.max(0, (t - DomainHazards.BLADE_RUN) / DomainHazards.BLADE_EVERY); k * DomainHazards.BLADE_EVERY <= t; k++)
                {
                    float s = (t - k * DomainHazards.BLADE_EVERY) / (float) DomainHazards.BLADE_RUN;
                    if (s > 1)
                        continue;
                    Vec3[] path = DomainHazards.bladePath(seed, k);
                    Vec3 at = c.add(path[0].lerp(path[1], s)), dir = path[1].subtract(path[0]).normalize();
                    if (s == 0)
                        server.playSound(null, at.x, at.y, at.z, SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1f, 1.4f);
                    for (LivingEntity e : foes)
                        if (e.position().subtract(at).horizontalDistance() < 1.6 && Math.abs(e.getY() - getY()) < 3 && once(1000 + k, e))
                        {
                            hit(e, caster, 6f);
                            e.setDeltaMovement(dir.scale(0.9).add(0, 0.7, 0));
                            e.hurtMarked = true;
                            server.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY() + 1, e.getZ(), 2, 0.3, 0.3, 0.3, 0);
                        }
                }
            }
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }
}

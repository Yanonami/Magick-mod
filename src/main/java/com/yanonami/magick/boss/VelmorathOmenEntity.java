package com.yanonami.magick.boss;

import com.yanonami.magick.patron.SacrificeRitual;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import com.yanonami.magick.entity.ForbiddenEffectEntity;
import net.minecraft.world.phys.AABB;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

/**
 * Tudo o que Velmorath solta no mundo, uma entidade só com um {@link Kind}: a fenda de olhos no céu (com a cerimônia
 * do ovo), a coluna de luz que um olho no chão anuncia, a faixa de runas que se abre rente ao chão (pule!), a pena
 * e a bola de fogo dos malabares.
 * Os tempos são os mesmos que client/boss/VelmorathOmenRenderer desenha.
 */
public class VelmorathOmenEntity extends Entity
{
    public enum Kind { RIFT, PILLAR, RING, FEATHER, ORB }

    /** Fenda: o ovo sobe até EGG, a fenda abre até OPEN, os olhos abrem até EYES, o chefe sai em BIRTH, ela fecha em CLOSE. */
    public static final int EGG = 70, OPEN = 105, EYES = 185, BIRTH = 200, CLOSE = 340, GONE = 380;
    /** Altura do meio da fenda acima do altar. */
    public static final double SKY = 27;
    public static final int PILLAR_HIT = 26, PILLAR_LIFE = 40, RING_LIFE = 34, ORB_FLIGHT = 24;
    private static final double ORB_FALL = 0.05;
    public static final float PILLAR_RADIUS = 1.8f;

    private static final EntityDataAccessor<Integer> KIND = SynchedEntityData.defineId(VelmorathOmenEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> AGE = SynchedEntityData.defineId(VelmorathOmenEntity.class, EntityDataSerializers.INT);
    /** Fenda da segunda forma: fica aberta enquanto o chefe viver. */
    private static final EntityDataAccessor<Boolean> LASTING = SynchedEntityData.defineId(VelmorathOmenEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(VelmorathOmenEntity.class, EntityDataSerializers.VECTOR3);

    private int age;
    private @Nullable VelmorathEntity boss;
    /** Quem lançou as Colunas de Velmorath (a magia); sem chefe, é quem fere. */
    private @Nullable LivingEntity caster;
    private final Set<Integer> hit = new HashSet<>();

    public VelmorathOmenEntity(EntityType<? extends VelmorathOmenEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
        noCulling = true;
    }

    private static VelmorathOmenEntity make(ServerLevel level, Kind kind, Vec3 at, @Nullable VelmorathEntity boss)
    {
        VelmorathOmenEntity o = new VelmorathOmenEntity(ModEntities.VELMORATH_OMEN.get(), level);
        o.entityData.set(KIND, kind.ordinal());
        o.boss = boss;
        o.setPos(at);
        return o;
    }

    static void ceremony(ServerLevel level, BlockPos altar)
    {
        VelmorathOmenEntity o = make(level, Kind.RIFT, Vec3.atBottomCenterOf(altar.above()), null);
        level.addFreshEntity(o);
        o.sound(SoundEvents.END_PORTAL_FRAME_FILL, 2f, 0.6f);
        o.sound(SoundEvents.BELL_RESONATE, 3f, 0.5f);
    }

    /** A fenda que volta quando o véu cai, atrás do chefe. */
    static VelmorathOmenEntity reopen(ServerLevel level, VelmorathEntity boss)
    {
        VelmorathOmenEntity o = make(level, Kind.RIFT, boss.position(), boss);
        o.entityData.set(LASTING, true);
        o.age = EGG;
        o.entityData.set(AGE, EGG);
        level.addFreshEntity(o);
        return o;
    }

    static void pillar(ServerLevel level, VelmorathEntity boss, Vec3 near)
    {
        HitResult ground = level.clip(new ClipContext(near.add(0, 3, 0), near.add(0, -12, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, boss));
        if (ground.getType() == HitResult.Type.MISS)
            return;
        level.addFreshEntity(make(level, Kind.PILLAR, ground.getLocation(), boss));
    }

    /** Uma coluna da magia: o olho abre depois de "delay" ticks e quem fere é o "caster". */
    public static void pillar(ServerLevel level, LivingEntity caster, Vec3 near, int delay)
    {
        HitResult ground = level.clip(new ClipContext(near.add(0, 3, 0), near.add(0, -12, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, caster));
        if (ground.getType() == HitResult.Type.MISS)
            return;
        VelmorathOmenEntity o = make(level, Kind.PILLAR, ground.getLocation(), null);
        o.caster = caster;
        o.age = -delay;
        o.entityData.set(AGE, -delay);
        level.addFreshEntity(o);
    }

    private List<LivingEntity> victims(ServerLevel server, Vec3 at, double radius)
    {
        if (boss != null)
            return boss.victims(server, at, radius);
        LivingEntity owner = caster;
        return server.getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(radius),
                e -> owner != null && e != owner && e.isAlive() && ForbiddenEffectEntity.hostile(e, owner));
    }

    private void wound(LivingEntity e, float damage)
    {
        if (boss != null)
            boss.wound(e, damage);
        else
            e.hurt(damageSources().indirectMagic(this, caster), damage);
    }

    static void ring(ServerLevel level, VelmorathEntity boss, Vec3 at)
    {
        VelmorathOmenEntity o = make(level, Kind.RING, new Vec3(at.x, boss.floor(), at.z), boss);
        level.addFreshEntity(o);
        o.sound(SoundEvents.ILLUSIONER_CAST_SPELL, 2f, 0.6f);
    }

    static void feather(ServerLevel level, VelmorathEntity boss, Vec3 from, Vec3 dir)
    {
        VelmorathOmenEntity o = make(level, Kind.FEATHER, from, boss);
        o.entityData.set(AIM, dir.normalize().toVector3f());
        level.addFreshEntity(o);
    }

    /** Uma bola jogada em arco, que cai em "to" depois de ORB_FLIGHT ticks. AIM guarda a velocidade. */
    static void orb(ServerLevel level, VelmorathEntity boss, Vec3 from, Vec3 to)
    {
        VelmorathOmenEntity o = make(level, Kind.ORB, from, boss);
        o.entityData.set(AIM, to.subtract(from).scale(1.0 / ORB_FLIGHT).add(0, ORB_FALL * (ORB_FLIGHT - 1) / 2, 0).toVector3f());
        level.addFreshEntity(o);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(KIND, 0);
        entityData.define(AGE, 0);
        entityData.define(LASTING, false);
        entityData.define(AIM, new Vector3f(0, 0, 1));
    }

    public Kind kind()
    {
        return Kind.values()[Math.floorMod(entityData.get(KIND), Kind.values().length)];
    }

    public boolean lasting()
    {
        return entityData.get(LASTING);
    }

    public Vec3 aim()
    {
        return new Vec3(entityData.get(AIM));
    }

    public float age(float partial)
    {
        return age + partial;
    }

    /** O quanto a fenda está aberta (0..1): também escurece o céu de quem está por perto. */
    public float openness(float partial)
    {
        float t = age + partial;
        return kind() != Kind.RIFT ? 0 : Math.max(0, Math.min(1, Math.min((t - EGG) / (OPEN - EGG), (GONE - t) / (GONE - CLOSE))));
    }

    /** Raio da faixa de runas nesta idade. */
    public static float ringRadius(float age)
    {
        return 1.5f + age * 0.55f;
    }

    @Override
    public void tick()
    {
        super.tick();
        age++;
        if (level().isClientSide)
        {
            // O relógio do servidor chega de tempos em tempos (quem chega no meio vê a cena certa).
            if (tickCount <= 1 || Math.abs(entityData.get(AGE) - age) > 12)
                age = entityData.get(AGE);
            return;
        }
        if (age % 5 == 0)
            entityData.set(AGE, age);
        ServerLevel server = (ServerLevel) level();
        if (kind() != Kind.RIFT && (boss == null ? caster == null || !caster.isAlive() : !boss.isAlive()))
        {
            discard();
            return;
        }
        switch (kind())
        {
            case RIFT -> rift(server);
            case PILLAR -> pillarTick(server);
            case RING -> ringTick(server);
            case FEATHER -> featherTick(server);
            case ORB -> orbTick(server);
        }
    }

    private void rift(ServerLevel server)
    {
        if (lasting())
        {
            // Aberta enquanto ele vive (e durante a morte, para engoli-lo).
            if (boss == null || boss.isRemoved())
                age = Math.max(age, CLOSE);
            else if (age > EYES)
                age = EYES;
        }
        else if (age < EGG)
        {
            // Os quatro braseiros alimentam o ovo, que sobe.
            Vec3 egg = position().add(0, eggHeight(age), 0);
            for (int[] b : SacrificeRitual.BRAZIERS)
            {
                Vec3 from = position().add(b[0], 0.3, b[1]), way = egg.subtract(from).scale(0.06);
                server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, from.x, from.y, from.z, 0, way.x, way.y, way.z, 1);
            }
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, egg.x, egg.y, egg.z, 6, 0.3, 0.3, 0.3, 0.05);
            if (age % 14 == 0)
                sound(SoundEvents.WARDEN_HEARTBEAT, 3f, 0.6f + age / 140f);
        }
        else if (age == EGG)
        {
            Vec3 egg = position().add(0, SKY, 0);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DRAGON_EGG.defaultBlockState()), egg.x, egg.y, egg.z, 120, 1, 1, 1, 0.4);
            server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, egg.x, egg.y, egg.z, 1, 0, 0, 0, 0);
            sound(SoundEvents.GLASS_BREAK, 6f, 0.4f);
            sound(SoundEvents.END_PORTAL_SPAWN, 6f, 0.5f);
        }
        else if (age > OPEN && age < EYES && age % 8 == 0)
            sound(SoundEvents.HONEY_BLOCK_SLIDE, 4f, 0.5f + random.nextFloat() * 0.3f);
        else if (age == BIRTH)
        {
            VelmorathEntity born = ModEntities.VELMORATH.get().create(server);
            if (born != null)
                born.descend(server, position());
            sound(SoundEvents.ELDER_GUARDIAN_CURSE, 6f, 0.5f);
        }
        if (age >= GONE)
            discard();
    }

    /** Altura do ovo durante a subida (também usada no desenho). */
    public static double eggHeight(float age)
    {
        double t = Math.min(1, age / EGG);
        return 0.2 + (SKY - 0.2) * t * t * t + Math.sin(Math.min(1, t * 2) * Math.PI / 2) * 1.2 * (1 - t);
    }

    private void pillarTick(ServerLevel server)
    {
        if (age == PILLAR_HIT)
        {
            for (LivingEntity e : victims(server, position(), 14))
                if (e.position().subtract(position()).multiply(1, 0, 1).length() < PILLAR_RADIUS + e.getBbWidth() / 2 && e.getY() < getY() + 12 && e.getY() > getY() - 2)
                    wound(e, boss == null ? 10f : 11f);
            sound(SoundEvents.TRIDENT_THUNDER, 1.2f, 1.3f);
            server.sendParticles(SpellFx.spark(SpellElement.FIRE, true, 1.4f), getX(), getY() + 0.3, getZ(), 24, 0.6, 0.2, 0.6, 0.3);
        }
        if (age > PILLAR_LIFE)
            discard();
    }

    private void ringTick(ServerLevel server)
    {
        float r = ringRadius(age);
        for (LivingEntity e : boss.victims(server, position(), r + 2))
        {
            double d = e.position().subtract(position()).multiply(1, 0, 1).length();
            if (Math.abs(d - r) < 0.7 && e.getY() < getY() + 0.7 && e.getY() > getY() - 1.5 && hit.add(e.getId()))
            {
                boss.wound(e, 9f);
                Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize();
                e.push(out.x * 0.7, 0.45, out.z * 0.7);
                e.hurtMarked = true;
            }
        }
        if (age > RING_LIFE)
            discard();
    }

    private void featherTick(ServerLevel server)
    {
        Vec3 from = position(), to = from.add(aim().scale(0.95));
        for (LivingEntity e : boss.victims(server, to, 6))
            if ((e.getBoundingBox().inflate(0.3).contains(to) || e.getBoundingBox().inflate(0.3).clip(from, to).isPresent()) && hit.add(e.getId()))
            {
                boss.wound(e, 6f);
                e.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), boss);
                discard();
                return;
            }
        if (age > 50 || server.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() != HitResult.Type.MISS)
        {
            server.sendParticles(SpellFx.spark(SpellElement.GRAVITY, false, 1f), to.x, to.y, to.z, 6, 0.1, 0.1, 0.1, 0.1);
            discard();
            return;
        }
        setPos(to);
    }

    private void orbTick(ServerLevel server)
    {
        Vec3 from = position(), go = aim(), to = from.add(go);
        HitResult wall = server.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        if (wall.getType() == HitResult.Type.MISS && age < ORB_FLIGHT + 20)
        {
            setPos(to);
            entityData.set(AIM, go.subtract(0, ORB_FALL, 0).toVector3f());
            return;
        }
        Vec3 at = wall.getLocation();
        for (LivingEntity e : boss.victims(server, at, 2.8))
        {
            boss.wound(e, 9f);
            e.setSecondsOnFire(3);
        }
        SpellFx.impact(server, SpellElement.FIRE, at.add(0, 0.3, 0), 1.6f);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_EXPLODE, SoundSource.HOSTILE, 1.2f, 1.4f);
        discard();
    }

    private void sound(SoundEvent sound, float volume, float pitch)
    {
        level().playSound(null, getX(), getY(), getZ(), sound, SoundSource.HOSTILE, volume, pitch);
    }

    // Só a cerimônia é salva: sem isso, sair do mundo no meio dela perderia o ovo do dragão.

    @Override
    public boolean shouldBeSaved()
    {
        return super.shouldBeSaved() && kind() == Kind.RIFT && !lasting();
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        age = tag.getInt("Age");
        entityData.set(AGE, age);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag)
    {
        tag.putInt("Age", age);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 160 * 160;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}

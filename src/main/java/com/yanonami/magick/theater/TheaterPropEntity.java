package com.yanonami.magick.theater;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * O que o teatro põe em cena, uma entidade só com um {@link Kind}: a carta que Tessaloth atira, a bola de enchimento que
 * a Pompom bizarra cospe, a agulha que cai do alto (o círculo vermelho avisa), o fio esticado que varre o palco (pule!)
 * e a mão que sai do chão e puxa quem usou o Convite. Os tempos são os mesmos que client/theater/TheaterPropRenderer
 * desenha.
 */
public class TheaterPropEntity extends Entity
{
    public enum Kind { CARD, GLOB, NEEDLE, STRING, HAND }

    public static final int NEEDLE_WARN = 26, NEEDLE_LIFE = 44, STRING_TICKS = 70, CARD_LIFE = 40;
    public static final int HAND_RISE = 14, HAND_GRAB = 22, HAND_TICKS = 52;
    /** Meia largura do fio (de um lado do palco ao outro) e a altura dele. */
    public static final double STRING_HALF = 17, STRING_HEIGHT = 0.5;
    static final float NEEDLE_RADIUS = 1.7f;

    private static final EntityDataAccessor<Integer> KIND = SynchedEntityData.defineId(TheaterPropEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> AGE = SynchedEntityData.defineId(TheaterPropEntity.class, EntityDataSerializers.INT);
    /** Velocidade (carta, bola) ou direção da varrida (fio). */
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(TheaterPropEntity.class, EntityDataSerializers.VECTOR3);

    private int age;
    private @Nullable Entity owner;
    private @Nullable ServerPlayer held;
    private @Nullable Vec3 start;
    private final Set<Integer> hit = new HashSet<>();

    public TheaterPropEntity(EntityType<? extends TheaterPropEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
        noCulling = true;
    }

    static TheaterPropEntity make(ServerLevel level, Kind kind, Vec3 at, @Nullable Entity owner, Vec3 aim)
    {
        TheaterPropEntity p = new TheaterPropEntity(ModEntities.THEATER_PROP.get(), level);
        p.entityData.set(KIND, kind.ordinal());
        p.entityData.set(AIM, aim.toVector3f());
        p.owner = owner;
        p.start = at;
        p.setPos(at);
        level.addFreshEntity(p);
        return p;
    }

    /** A mão do Convite: sai do chão na frente do jogador, fecha nele e o arrasta para baixo, até o teatro. */
    static void hand(ServerLevel level, ServerPlayer player)
    {
        TheaterPropEntity p = make(level, Kind.HAND, player.position(), null, Vec3.directionFromRotation(0, player.getYRot()));
        p.held = player;
        level.playSound(null, player.blockPosition(), SoundEvents.WARDEN_DIG, SoundSource.PLAYERS, 1.5f, 0.8f);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(KIND, 0);
        entityData.define(AGE, 0);
        entityData.define(AIM, new Vector3f());
    }

    public Kind kind()
    {
        return Kind.values()[Math.floorMod(entityData.get(KIND), Kind.values().length)];
    }

    public Vec3 aim()
    {
        return new Vec3(entityData.get(AIM));
    }

    public float age(float partial)
    {
        return age + partial;
    }

    /** Onde o fio está na varrida (0..1). */
    public static float stringAt(float age)
    {
        return Math.max(0, Math.min(1, (age - 10) / (STRING_TICKS - 14)));
    }

    @Override
    public void tick()
    {
        super.tick();
        age++;
        if (level().isClientSide)
        {
            if (tickCount <= 1 || Math.abs(entityData.get(AGE) - age) > 6)
                age = entityData.get(AGE);
            return;
        }
        if (age % 5 == 0)
            entityData.set(AGE, age);
        ServerLevel server = (ServerLevel) level();
        switch (kind())
        {
            case CARD -> card(server);
            case GLOB -> glob(server);
            case NEEDLE -> needle(server);
            case STRING -> string(server);
            case HAND -> hand(server);
        }
    }

    private List<Player> victims(ServerLevel server, AABB box)
    {
        return server.getEntitiesOfClass(Player.class, box, p -> p.isAlive() && !p.isSpectator() && !p.isCreative());
    }

    private void wound(Player p, float damage)
    {
        p.hurt(damageSources().indirectMagic(this, owner), damage);
    }

    private void card(ServerLevel server)
    {
        Vec3 from = position(), to = from.add(aim());
        for (Player p : victims(server, new AABB(from, to).inflate(0.4)))
            if (p.getBoundingBox().inflate(0.3).clip(from, to).isPresent() && hit.add(p.getId()))
            {
                wound(p, 7);
                p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, 1));
                server.sendParticles(ParticleTypes.CRIT, p.getX(), p.getY(0.6), p.getZ(), 8, 0.2, 0.2, 0.2, 0.2);
            }
        if (age > CARD_LIFE || server.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() != HitResult.Type.MISS)
        {
            server.sendParticles(ParticleTypes.POOF, to.x, to.y, to.z, 3, 0.1, 0.1, 0.1, 0.02);
            discard();
            return;
        }
        setPos(to);
    }

    private void glob(ServerLevel server)
    {
        Vec3 from = position(), go = aim(), to = from.add(go);
        HitResult wall = server.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        if (wall.getType() == HitResult.Type.MISS && age < 60)
        {
            setPos(to);
            entityData.set(AIM, go.add(0, -0.06, 0).toVector3f());
            if (age % 2 == 0)
                server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.RED_WOOL.defaultBlockState()), to.x, to.y, to.z, 2, 0.1, 0.1, 0.1, 0);
            return;
        }
        Vec3 at = wall.getLocation();
        for (Player p : victims(server, new AABB(at, at).inflate(2.4)))
            if (p.position().distanceTo(at) < 2.6)
            {
                wound(p, 10);
                p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2));
            }
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.WHITE_WOOL.defaultBlockState()), at.x, at.y + 0.3, at.z, 30, 0.8, 0.3, 0.8, 0.1);
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.RED_WOOL.defaultBlockState()), at.x, at.y + 0.3, at.z, 30, 0.8, 0.3, 0.8, 0.1);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.SLIME_SQUISH, SoundSource.HOSTILE, 1.5f, 0.5f);
        discard();
    }

    private void needle(ServerLevel server)
    {
        if (age < NEEDLE_WARN && age % 3 == 0)
        {
            DustParticleOptions red = new DustParticleOptions(new Vector3f(0.85f, 0.05f, 0.1f), 1.4f);
            for (int k = 0; k < 10; k++)
            {
                double a = Math.PI * 2 * k / 10 + age * 0.1;
                server.sendParticles(red, getX() + Math.cos(a) * NEEDLE_RADIUS, getY() + 0.15, getZ() + Math.sin(a) * NEEDLE_RADIUS, 1, 0, 0, 0, 0);
            }
        }
        if (age == NEEDLE_WARN)
        {
            for (Player p : victims(server, getBoundingBox().inflate(NEEDLE_RADIUS + 0.5, 3, NEEDLE_RADIUS + 0.5)))
                if (p.position().subtract(position()).horizontalDistance() < NEEDLE_RADIUS + p.getBbWidth() / 2)
                    wound(p, 12);
            server.sendParticles(ParticleTypes.CRIT, getX(), getY() + 0.3, getZ(), 25, 0.5, 0.2, 0.5, 0.4);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.TRIDENT_HIT_GROUND, SoundSource.HOSTILE, 1.5f, 1.6f);
        }
        if (age > NEEDLE_LIFE)
            discard();
    }

    private void string(ServerLevel server)
    {
        Vec3 dir = aim(), side = new Vec3(-dir.z, 0, dir.x);
        Vec3 c = (start == null ? position() : start).add(dir.scale((stringAt(age) * 2 - 1) * STRING_HALF)).add(0, STRING_HEIGHT, 0);
        Vec3 a = c.add(side.scale(STRING_HALF)), b = c.subtract(side.scale(STRING_HALF));
        if (age > 10 && age < STRING_TICKS - 4)
            for (Player p : victims(server, new AABB(a, b).inflate(0.4)))
                if (p.getBoundingBox().clip(a, b).isPresent() && hit.add(p.getId()))
                {
                    wound(p, 11);
                    p.push(dir.x * 0.9, 0.4, dir.z * 0.9);
                    p.hurtMarked = true;
                }
        if (age % 10 == 0)
            server.playSound(null, c.x, c.y, c.z, SoundEvents.TRIPWIRE_CLICK_ON, SoundSource.HOSTILE, 2f, 0.5f);
        if (age > STRING_TICKS)
            discard();
    }

    private void hand(ServerLevel server)
    {
        if (held == null || !held.isAlive() || held.level() != server)
        {
            discard();
            return;
        }
        Vec3 base = start == null ? position() : start;
        if (age >= HAND_GRAB)
        {
            // Preso na mão, afundando com ela.
            double sink = Math.min(3.2, (age - HAND_GRAB) * 0.12);
            setPos(base.x, base.y - sink, base.z);
            held.connection.teleport(base.x, base.y - sink, base.z, held.getYRot(), held.getXRot());
            held.fallDistance = 0;
            if (age % 4 == 0)
                server.sendParticles(ParticleTypes.SQUID_INK, base.x, base.y + 0.2, base.z, 6, 0.6, 0.1, 0.6, 0.02);
        }
        if (age == HAND_GRAB)
            server.playSound(null, base.x, base.y, base.z, SoundEvents.WARDEN_ATTACK_IMPACT, SoundSource.PLAYERS, 1.5f, 0.6f);
        if (age == HAND_TICKS - 12)
            held.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, false, false));
        if (age >= HAND_TICKS)
        {
            ServerPlayer p = held;
            held = null;
            discard();
            PuppetTheater.enter(p, base);
        }
    }

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 128 * 128;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}

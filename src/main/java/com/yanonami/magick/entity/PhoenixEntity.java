package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.UUID;

/**
 * Fênix Descendente. Três fases, pelo tempo (o cliente usa as mesmas para animar):
 * <ol>
 *   <li>{@link #RISE}: nasce atrás do jogador e sobe batendo as asas;</li>
 *   <li>{@link #HOVER}: paira no alto, grita e se vira para o alvo;</li>
 *   <li>mergulho: desce acelerando até o ponto mirado e cai numa explosão de fogo (sem quebrar
 *   blocos), com anel de chamas no chão e colunas de fogo em volta.</li>
 * </ol>
 */
public class PhoenixEntity extends Entity
{
    public static final int RISE = 22, HOVER = 34, MAX_LIFE = 120;
    private static final float DAMAGE = 18f, RADIUS = 6f;
    /** O ponto de queda, sincronizado para o cliente desenhar a marca no chão. */
    private static final EntityDataAccessor<Vector3f> TARGET = SynchedEntityData.defineId(PhoenixEntity.class, EntityDataSerializers.VECTOR3);

    private @Nullable UUID ownerId;
    private Vec3 start = Vec3.ZERO, apex = Vec3.ZERO, target = Vec3.ZERO;
    private double diveSpeed = 0.6;

    public PhoenixEntity(EntityType<? extends PhoenixEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public PhoenixEntity(Level level, Player owner, Vec3 target)
    {
        this(ModEntities.PHOENIX.get(), level);
        ownerId = owner.getUUID();
        Vec3 look = owner.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize();
        start = owner.position().add(flat.scale(-1.5)).add(0, 1.2, 0);
        apex = start.add(0, 7, 0).add(flat.scale(-1));
        this.target = target;
        entityData.set(TARGET, new Vector3f((float) target.x, (float) target.y, (float) target.z));
        setPos(start);
        setYRot((float) Math.toDegrees(Math.atan2(-flat.x, flat.z)));
        yRotO = getYRot();
    }

    /**
     * O ponto de queda: o bloco para onde o jogador olha (até 40 blocos) ou 25 blocos à frente, levado
     * para o chão logo abaixo (mirando no céu, numa parede ou na beira de um bloco ela cai no chão embaixo).
     */
    public static Vec3 aim(Player player)
    {
        Level level = player.level();
        Vec3 eye = player.getEyePosition(), look = player.getLookAngle(), end = eye.add(look.scale(40));
        HitResult hit = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        Vec3 point = hit.getType() == HitResult.Type.MISS ? eye.add(look.scale(25)) : hit.getLocation().subtract(look.scale(0.05));
        HitResult ground = level.clip(new ClipContext(point.add(0, 0.05, 0), point.add(0, -40, 0), ClipContext.Block.COLLIDER,
                ClipContext.Fluid.ANY, player));
        return ground.getType() == HitResult.Type.MISS ? point : ground.getLocation();
    }

    /** O ponto de queda (no cliente, o sincronizado). */
    public Vec3 target()
    {
        Vector3f t = entityData.get(TARGET);
        return new Vec3(t.x(), t.y(), t.z());
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(TARGET, new Vector3f());
    }

    private @Nullable Entity owner()
    {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    private static double ease(double t)
    {
        t = Math.max(0, Math.min(1, t));
        return t * t * (3 - 2 * t);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            clientFx();
            return;
        }
        ServerLevel server = (ServerLevel) level();
        int t = tickCount;
        if (t > MAX_LIFE)
        {
            discard();
            return;
        }
        if (t <= RISE)
        {
            setPos(start.lerp(apex, ease(t / (double) RISE)));
            if (t == 1)
                playSound(SoundEvents.BLAZE_SHOOT, 1.5f, 0.7f);
            if (t % 6 == 0)
                playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.8f, 1.5f);
        }
        else if (t <= HOVER)
        {
            setPos(apex.add(0, Math.sin((t - RISE) * 0.5) * 0.15, 0));
            turnTo(target.subtract(position()));
            if (t == RISE + 2)
            {
                playSound(SoundEvents.PHANTOM_DEATH, 2f, 0.6f);
                playSound(SoundEvents.BLAZE_AMBIENT, 2f, 0.5f);
            }
        }
        else
        {
            Vec3 to = target.subtract(position());
            double dist = to.length();
            diveSpeed = Math.min(2.4, diveSpeed * 1.15);
            if (dist <= diveSpeed + 0.5)
            {
                setPos(target);
                impact(server);
                return;
            }
            Vec3 step = to.normalize().scale(diveSpeed);
            setPos(position().add(step));
            turnTo(step);
            server.sendParticles(ParticleTypes.FLAME, getX(), getY(), getZ(), 6, 0.3, 0.3, 0.3, 0.02);
            if (t == HOVER + 1)
                playSound(SoundEvents.BLAZE_SHOOT, 2f, 0.5f);
        }
    }

    private void turnTo(Vec3 dir)
    {
        if (dir.lengthSqr() < 1e-6)
            return;
        setYRot((float) Math.toDegrees(Math.atan2(-dir.x, dir.z)));
        setXRot((float) Math.toDegrees(-Math.atan2(dir.y, dir.horizontalDistance())));
    }

    /** Se está mergulhando (para a animação no cliente: asas para trás). */
    public boolean diving()
    {
        return tickCount > HOVER;
    }

    private void clientFx()
    {
        Vec3 c = position();
        int n = diving() ? 6 : 3;
        for (int i = 0; i < n; i++)
            level().addParticle(ParticleTypes.FLAME, c.x + (random.nextDouble() - 0.5) * 1.6, c.y + (random.nextDouble() - 0.5) * 0.8,
                    c.z + (random.nextDouble() - 0.5) * 1.6, 0, diving() ? 0.08 : -0.02, 0);
        if (random.nextInt(2) == 0)
            level().addParticle(SpellFx.mote(SpellElement.FIRE, 1.3f), c.x, c.y, c.z, (random.nextDouble() - 0.5) * 0.2, 0.05,
                    (random.nextDouble() - 0.5) * 0.2);
        if (random.nextInt(3) == 0)
            level().addParticle(ParticleTypes.LAVA, c.x, c.y, c.z, 0, 0, 0);
    }

    private void impact(ServerLevel server)
    {
        Entity owner = owner();
        Vec3 c = position();
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative())))
        {
            double d = e.position().distanceTo(c);
            if (d > RADIUS)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), DAMAGE * (float) (1 - 0.5 * d / RADIUS));
            e.setSecondsOnFire(7);
            Vec3 push = e.position().subtract(c).multiply(1, 0, 1).normalize().scale(1.1 * (1 - d / RADIUS) + 0.2);
            e.push(push.x, 0.55, push.z);
        }
        server.sendParticles(SpellFx.shockwave(SpellElement.FIRE, true, 9f), c.x, c.y + 0.1, c.z, 1, 0, 0, 0, 0);
        server.sendParticles(SpellFx.shockwave(SpellElement.FIRE, false, 6f), c.x, c.y + 1, c.z, 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, c.x, c.y + 0.5, c.z, 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.FLAME, c.x, c.y + 0.5, c.z, 160, 1, 0.6, 1, 0.35);
        server.sendParticles(ParticleTypes.LAVA, c.x, c.y + 0.5, c.z, 40, 1.5, 0.5, 1.5, 0.2);
        server.sendParticles(SpellFx.mote(SpellElement.FIRE, 1.8f), c.x, c.y + 1, c.z, 60, 1.2, 1, 1.2, 0.3);
        // Anel de fogo e colunas de chama em volta.
        for (int i = 0; i < 24; i++)
        {
            double a = i * Math.PI * 2 / 24;
            server.sendParticles(ParticleTypes.FLAME, c.x + Math.cos(a) * 4.5, c.y + 0.1, c.z + Math.sin(a) * 4.5, 4, 0.1, 0, 0.1, 0.03);
        }
        for (int i = 0; i < 8; i++)
        {
            double a = i * Math.PI * 2 / 8 + 0.2;
            double x = c.x + Math.cos(a) * 3.2, z = c.z + Math.sin(a) * 3.2;
            server.sendParticles(ParticleTypes.FLAME, x, c.y + 0.2, z, 40, 0.15, 0.1, 0.15, 0);
            for (int k = 0; k < 12; k++)
                server.sendParticles(ParticleTypes.FLAME, x, c.y + 0.2 + k * 0.35, z, 2, 0.12, 0.1, 0.12, 0.01);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, x, c.y + 4, z, 4, 0.2, 0.2, 0.2, 0.02);
        }
        playSound(SoundEvents.GENERIC_EXPLODE, 3f, 0.7f);
        playSound(SoundEvents.BLAZE_DEATH, 2f, 0.5f);
        playSound(SoundEvents.FIRECHARGE_USE, 2f, 0.6f);
        discard();
    }

    @Override
    public boolean isPickable()
    {
        return false;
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
}

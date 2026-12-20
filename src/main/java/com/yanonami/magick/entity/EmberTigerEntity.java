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
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Tigre de Brasas: um tigre feito de fogo que sai rugindo na frente do jogador e corre pelo chão
 * (sobe degraus, cai de beiradas), virando na direção do inimigo mais próximo à frente. Quem ele
 * atravessa leva dano e pega fogo; perto do alvo ele dá o bote e explode numa labareda que fere e
 * empurra todos em volta. Some sozinho depois de {@link #LIFE} ticks ou ao bater de frente numa parede.
 */
public class EmberTigerEntity extends Entity
{
    public static final int LIFE = 70, POUNCE_TICKS = 12;
    private static final double SPEED = 0.62, SEEK = 13;
    private static final float CONTACT_DAMAGE = 4f, POUNCE_DAMAGE = 11f, BURST_RADIUS = 3f;

    private static final EntityDataAccessor<Integer> POUNCE = SynchedEntityData.defineId(EmberTigerEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;
    private Vec3 heading = new Vec3(0, 0, 1);
    private final Set<Integer> touched = new HashSet<>();
    private int pounceAt = -1, stuck;

    public EmberTigerEntity(EntityType<? extends EmberTigerEntity> type, Level level)
    {
        super(type, level);
        setMaxUpStep(1.1f);
    }

    public EmberTigerEntity(Level level, Player owner, Vec3 at, Vec3 dir)
    {
        this(ModEntities.EMBER_TIGER.get(), level);
        ownerId = owner.getUUID();
        heading = new Vec3(dir.x, 0, dir.z).normalize();
        setPos(at);
        face();
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(POUNCE, -1);
    }

    /** Tick (do próprio tigre) em que começou o bote, ou -1. */
    public int pounceStart()
    {
        return entityData.get(POUNCE);
    }

    private @Nullable Entity owner()
    {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    private boolean canHurt(LivingEntity e)
    {
        Entity owner = owner();
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                && !(e instanceof Player p && p.isCreative());
    }

    private void face()
    {
        setYRot((float) Math.toDegrees(Math.atan2(-heading.x, heading.z)));
        yRotO = getYRot();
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
        if (tickCount > LIFE || owner() == null && tickCount > 2)
        {
            burst(server, 0.6f);
            return;
        }

        if (pounceAt >= 0)
        {
            // No ar, no bote: cai no alvo e explode.
            Vec3 v = getDeltaMovement().add(0, -0.06, 0);
            setDeltaMovement(v);
            move(MoverType.SELF, v);
            if (tickCount - pounceAt > 3 && (onGround() || tickCount - pounceAt >= POUNCE_TICKS))
                burst(server, 1f);
            return;
        }

        // Procura o inimigo mais próximo à frente e vira para ele.
        LivingEntity target = null;
        double best = SEEK * SEEK;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(SEEK), this::canHurt))
        {
            Vec3 to = e.position().subtract(position());
            double d = to.lengthSqr();
            if (d < best && new Vec3(to.x, 0, to.z).normalize().dot(heading) > 0.2)
            {
                best = d;
                target = e;
            }
        }
        if (target != null)
        {
            Vec3 to = target.position().subtract(position());
            Vec3 flat = new Vec3(to.x, 0, to.z).normalize();
            heading = heading.lerp(flat, 0.25).normalize();
            if (to.length() < 3.2 && tickCount > 4)
            {
                // O bote.
                pounceAt = tickCount;
                entityData.set(POUNCE, tickCount);
                setDeltaMovement(flat.scale(0.45).add(0, 0.42, 0));
                playSound(SoundEvents.RAVAGER_ROAR, 1.2f, 1.6f);
                playSound(SoundEvents.BLAZE_SHOOT, 1f, 0.8f);
                face();
                return;
            }
        }
        face();

        // Corre: velocidade para a frente, gravidade, e sobe degraus.
        double vy = onGround() ? -0.05 : getDeltaMovement().y - 0.08;
        Vec3 v = new Vec3(heading.x * SPEED, vy, heading.z * SPEED);
        setDeltaMovement(v);
        Vec3 before = position();
        move(MoverType.SELF, v);
        if (horizontalCollision && position().subtract(before).horizontalDistance() < 0.1 && ++stuck > 3)
        {
            burst(server, 0.8f);
            return;
        }

        // Quem ele atravessa se queima.
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.3), this::canHurt))
            if (touched.add(e.getId()))
            {
                e.hurt(damageSources().indirectMagic(this, owner()), CONTACT_DAMAGE);
                e.setSecondsOnFire(4);
            }
        if (tickCount % 2 == 0)
            server.sendParticles(ParticleTypes.FLAME, getX(), getY() + 0.1, getZ(), 3, 0.3, 0.05, 0.3, 0.01);
        if (tickCount % 12 == 0)
            playSound(SoundEvents.BLAZE_BURN, 0.7f, 0.6f);
    }

    private void clientFx()
    {
        Vec3 c = position().add(0, 0.8, 0);
        for (int i = 0; i < 3; i++)
            level().addParticle(ParticleTypes.FLAME, c.x + (random.nextDouble() - 0.5) * 1.2, c.y + random.nextDouble() * 0.6,
                    c.z + (random.nextDouble() - 0.5) * 1.2, 0, 0.04, 0);
        if (random.nextInt(2) == 0)
            level().addParticle(SpellFx.mote(SpellElement.FIRE, 1f), c.x, c.y + 0.4, c.z, 0, 0.05, 0);
        if (random.nextInt(4) == 0)
            level().addParticle(ParticleTypes.LARGE_SMOKE, c.x, c.y + 0.6, c.z, 0, 0.03, 0);
    }

    /** A labareda final: fere e empurra quem estiver perto (no bote, com força total). */
    private void burst(ServerLevel server, float power)
    {
        Vec3 c = position().add(0, 0.6, 0);
        float radius = BURST_RADIUS * (0.7f + 0.3f * power);
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(radius), this::canHurt))
        {
            double d = e.position().distanceTo(position());
            if (d > radius + 0.5)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner()), POUNCE_DAMAGE * power * (float) (1 - 0.4 * d / radius));
            e.setSecondsOnFire(5);
            Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.6 * power);
            e.push(push.x, 0.35 * power, push.z);
        }
        server.sendParticles(SpellFx.shockwave(SpellElement.FIRE, true, 3.5f * power), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
        server.sendParticles(SpellFx.shockwave(SpellElement.FIRE, false, 2.5f * power), c.x, c.y, c.z, 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.FLAME, c.x, c.y, c.z, (int) (70 * power), 0.4, 0.4, 0.4, 0.22);
        server.sendParticles(ParticleTypes.LAVA, c.x, c.y, c.z, (int) (14 * power), 0.5, 0.3, 0.5, 0.1);
        server.sendParticles(ParticleTypes.LARGE_SMOKE, c.x, c.y + 0.5, c.z, 12, 0.6, 0.4, 0.6, 0.03);
        server.sendParticles(SpellFx.mote(SpellElement.FIRE, 1.4f), c.x, c.y, c.z, 30, 0.4, 0.4, 0.4, 0.2);
        playSound(SoundEvents.GENERIC_EXPLODE, 1f * power, 1.3f);
        playSound(SoundEvents.BLAZE_SHOOT, 1.2f, 0.6f);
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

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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Garra do Gavião: um gavião de vento sobe do lançador, mergulha no alvo, agarra com as garras, sobe
 * {@link #LIFT} ticks levando-o junto e o solta lá do alto (a queda faz o resto). Sem alvo vivo,
 * mergulha no ponto mirado e solta uma rajada. Alvos grandes demais levam só o golpe.
 */
public class WindHawkEntity extends Entity
{
    public static final int FLY = 0, CARRY = 1, LEAVE = 2;
    public static final int MAX_FLY = 50, LIFT = 26, LEAVE_TIME = 20;
    public static final float SCALE = 1.7f;
    private static final float GRAB_DAMAGE = 7f, DROP_DAMAGE = 3f, BLAST_DAMAGE = 7f;

    private static final EntityDataAccessor<Integer> PHASE = SynchedEntityData.defineId(WindHawkEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PHASE_AT = SynchedEntityData.defineId(WindHawkEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;
    private int targetId = -1;
    private Vec3 aim = Vec3.ZERO;

    public WindHawkEntity(EntityType<? extends WindHawkEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public WindHawkEntity(Level level, Player owner, @Nullable LivingEntity target, Vec3 aim)
    {
        this(ModEntities.WIND_HAWK.get(), level);
        ownerId = owner.getUUID();
        targetId = target != null ? target.getId() : -1;
        this.aim = aim;
        Vec3 look = owner.getLookAngle();
        setPos(owner.position().add(0, 2.2, 0).subtract(look.multiply(1, 0, 1).normalize().scale(0.8)));
        setDeltaMovement(look.multiply(1, 0, 1).normalize().scale(0.4).add(0, 0.9, 0));
        face(getDeltaMovement());
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(PHASE, FLY);
        entityData.define(PHASE_AT, 0);
    }

    public int phase()
    {
        return entityData.get(PHASE);
    }

    public int phaseAt()
    {
        return entityData.get(PHASE_AT);
    }

    private void setPhase(int p)
    {
        entityData.set(PHASE, p);
        entityData.set(PHASE_AT, tickCount);
    }

    private void face(Vec3 v)
    {
        if (v.lengthSqr() < 1e-4)
            return;
        Vec3 d = v.normalize();
        float yaw = (float) Math.toDegrees(Math.atan2(-d.x, d.z));
        float pitch = (float) -Math.toDegrees(Math.asin(Math.max(-1, Math.min(1, d.y))));
        // Vira suave.
        setYRot(getYRot() + net.minecraft.util.Mth.wrapDegrees(yaw - getYRot()) * 0.5f);
        setXRot(getXRot() + (pitch - getXRot()) * 0.5f);
    }

    private @Nullable LivingEntity target(ServerLevel server)
    {
        Entity e = targetId >= 0 ? server.getEntity(targetId) : null;
        return e instanceof LivingEntity l && l.isAlive() ? l : null;
    }

    /** Ponto das garras (embaixo do corpo). */
    private Vec3 talons()
    {
        return position().add(0, -0.9, 0);
    }

    @Override
    public void tick()
    {
        xRotO = getXRot();
        yRotO = getYRot();
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        int t = tickCount - phaseAt();
        LivingEntity target = target(server);
        Vec3 v = getDeltaMovement();
        switch (phase())
        {
            case FLY -> {
                Vec3 goal = target != null ? target.position().add(0, target.getBbHeight() + 0.6, 0) : aim.add(0, 1, 0);
                Vec3 to = goal.subtract(position());
                // Primeiro sobe um pouco, depois mergulha cada vez mais rápido.
                double speed = Math.min(2.2, 0.6 + tickCount * 0.06);
                Vec3 want = tickCount < 8 ? v : to.normalize().scale(speed);
                v = v.add(want.subtract(v).scale(tickCount < 8 ? 0.1 : 0.35));
                if (tickCount < 8)
                    v = v.add(0, -0.08, 0);
                if (tickCount % 3 == 0)
                    playSound(SoundEvents.PHANTOM_FLAP, 0.8f, 1.3f);
                if (to.length() < Math.max(1.6, v.length() + 0.4) || tickCount > MAX_FLY)
                {
                    if (target != null && target.getBbWidth() <= 1.6 && target.getBbHeight() <= 3)
                    {
                        target.hurt(damageSources().indirectMagic(this, owner), GRAB_DAMAGE);
                        playSound(SoundEvents.PHANTOM_BITE, 1.2f, 0.8f);
                        playSound(SoundEvents.ELYTRA_FLYING, 0.6f, 1.5f);
                        setPos(target.position().add(0, target.getBbHeight() + 0.6, 0));
                        v = new Vec3(0, 0.1, 0);
                        setPhase(CARRY);
                    }
                    else
                    {
                        blast(server, owner, target != null ? target.position() : aim, target);
                        v = v.multiply(0.3, 0, 0.3).add(0, 0.8, 0);
                        setPhase(LEAVE);
                    }
                }
            }
            case CARRY -> {
                v = new Vec3(Math.sin(t * 0.25) * 0.08, 0.38, Math.cos(t * 0.25) * 0.08);
                if (target != null)
                {
                    Vec3 hold = talons().add(v).subtract(0, target.getBbHeight() - 0.2, 0);
                    target.teleportTo(hold.x, hold.y, hold.z);
                    target.setDeltaMovement(Vec3.ZERO);
                    target.fallDistance = 0;
                    target.hurtMarked = true;
                }
                if (t % 4 == 0)
                    playSound(SoundEvents.PHANTOM_FLAP, 1f, 1.1f);
                server.sendParticles(ParticleTypes.CLOUD, getX(), getY() - 0.5, getZ(), 2, 0.4, 0.2, 0.4, 0.02);
                if (target == null || t >= LIFT)
                {
                    if (target != null)
                    {
                        target.hurt(damageSources().indirectMagic(this, owner), DROP_DAMAGE);
                        target.setDeltaMovement(0, -1.4, 0);
                        target.hurtMarked = true;
                        target.fallDistance = 4;                                         // a queda conta de onde soltou
                    }
                    playSound(SoundEvents.PHANTOM_SWOOP, 1.2f, 1.2f);
                    v = Vec3.directionFromRotation(0, getYRot()).scale(0.8).add(0, 0.5, 0);
                    setPhase(LEAVE);
                }
            }
            default -> {
                v = v.add(0, 0.04, 0);
                if (t > LEAVE_TIME)
                {
                    server.sendParticles(ParticleTypes.CLOUD, getX(), getY(), getZ(), 20, 0.6, 0.4, 0.6, 0.05);
                    discard();
                    return;
                }
            }
        }
        setDeltaMovement(v);
        setPos(position().add(v));
        if (phase() != CARRY)
            face(v);
        if (tickCount % 2 == 0)
            server.sendParticles(SpellFx.mote(SpellElement.AIR, 0.8f), getX(), getY(), getZ(), 1, 0.3, 0.2, 0.3, 0);
    }

    private void blast(ServerLevel server, @Nullable Entity owner, Vec3 at, @Nullable LivingEntity direct)
    {
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(3, 2, 3),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative())))
        {
            e.hurt(damageSources().indirectMagic(this, owner), e == direct ? BLAST_DAMAGE * 1.6f : BLAST_DAMAGE);
            Vec3 push = e.position().subtract(at).multiply(1, 0, 1).normalize().scale(0.8);
            e.push(push.x, 0.7, push.z);
            e.hurtMarked = true;
        }
        server.sendParticles(ParticleTypes.CLOUD, at.x, at.y + 0.3, at.z, 40, 1.5, 0.3, 1.5, 0.15);
        server.sendParticles(SpellFx.shockwave(SpellElement.AIR, true, 4f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.PHANTOM_SWOOP, net.minecraft.sounds.SoundSource.PLAYERS, 1.5f, 0.8f);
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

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
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Caveira do Abismo: voa mordendo (curva de leve até o alvo, se houver). Ao bater, para no ar e abre um
 * poço de gravidade por {@link #WELL} ticks que puxa os inimigos para o centro; no fim afunda e esmaga
 * todos contra o chão.
 */
public class VoidSkullEntity extends Entity
{
    public static final int FLIGHT = 50, WELL = 30, GONE = 10;
    public static final double SPEED = 1.05;
    public static final float RADIUS = 5f, SLAM_RADIUS = 3.2f;
    private static final float HIT_DAMAGE = 4f, SLAM_DAMAGE = 9f;

    private static final EntityDataAccessor<Integer> WELL_AT = SynchedEntityData.defineId(VoidSkullEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;
    private int targetId = -1;

    public VoidSkullEntity(EntityType<? extends VoidSkullEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public VoidSkullEntity(Level level, Player owner, Vec3 from, Vec3 dir, @Nullable LivingEntity target)
    {
        this(ModEntities.VOID_SKULL.get(), level);
        ownerId = owner.getUUID();
        targetId = target != null ? target.getId() : -1;
        setPos(from);
        setDeltaMovement(dir.normalize().scale(SPEED));
        face(dir);
        yRotO = getYRot();
        xRotO = getXRot();
    }

    private void face(Vec3 d)
    {
        d = d.normalize();
        setYRot((float) Math.toDegrees(Math.atan2(-d.x, d.z)));
        setXRot((float) -Math.toDegrees(Math.asin(Mth.clamp(d.y, -1, 1))));
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(WELL_AT, -1);
    }

    /** Tick em que o poço abriu (-1 = ainda voando). */
    public int wellAt()
    {
        return entityData.get(WELL_AT);
    }

    private boolean foe(@Nullable Entity owner, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    private void open(Vec3 at)
    {
        setPos(at);
        setDeltaMovement(Vec3.ZERO);
        entityData.set(WELL_AT, tickCount);
        playSound(SoundEvents.SCULK_SHRIEKER_SHRIEK, 1f, 1.6f);
        playSound(SoundEvents.SKELETON_HURT, 1.2f, 0.5f);
    }

    @Override
    public void tick()
    {
        xRotO = getXRot();
        yRotO = getYRot();
        super.tick();
        int well = wellAt();
        if (well < 0)
        {
            Vec3 v = getDeltaMovement(), from = position(), to = from.add(v);
            if (!level().isClientSide)
            {
                ServerLevel server = (ServerLevel) level();
                Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
                if (server.getEntity(targetId) instanceof LivingEntity t && t.isAlive())
                {
                    Vec3 want = t.getBoundingBox().getCenter().subtract(from).normalize().scale(SPEED);
                    v = v.add(want.subtract(v).scale(0.12)).normalize().scale(SPEED);
                    to = from.add(v);
                }
                HitResult wall = level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                EntityHitResult eh = ProjectileUtil.getEntityHitResult(level(), this, from, to, getBoundingBox().expandTowards(v).inflate(0.6),
                        e -> e instanceof LivingEntity l && foe(owner, l));
                if (eh != null)
                {
                    eh.getEntity().hurt(damageSources().indirectMagic(this, owner), HIT_DAMAGE);
                    open(eh.getEntity().getBoundingBox().getCenter());
                    return;
                }
                if (wall.getType() != HitResult.Type.MISS)
                {
                    open(wall.getLocation().subtract(v.normalize().scale(0.4)));
                    return;
                }
                if (tickCount > FLIGHT)
                {
                    open(from);
                    return;
                }
                if (tickCount % 2 == 0)
                    server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 0.9f), getX(), getY(), getZ(), 1, 0.15, 0.15, 0.15, 0);
                if (tickCount % 6 == 0)
                    playSound(SoundEvents.SKELETON_AMBIENT, 0.6f, 0.6f);
                setDeltaMovement(v);
            }
            face(v);
            setPos(to);
            return;
        }
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        int t = tickCount - well;
        if (t < WELL)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS), e -> foe(owner, e)))
            {
                Vec3 to = position().subtract(e.getBoundingBox().getCenter());
                double d = to.length();
                if (d > RADIUS || d < 0.3)
                    continue;
                e.setDeltaMovement(e.getDeltaMovement().scale(0.5).add(to.normalize().scale(0.16 + 0.2 * (1 - d / RADIUS))));
                e.hurtMarked = true;
            }
            if (t % 6 == 0)
                playSound(SoundEvents.PORTAL_AMBIENT, 0.6f, 1.6f);
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY(), getZ(), 4, RADIUS * 0.4, RADIUS * 0.3, RADIUS * 0.4, 0.05);
        }
        if (t == WELL)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(SLAM_RADIUS, 4, SLAM_RADIUS), e -> foe(owner, e)))
            {
                if (e.position().subtract(position()).horizontalDistance() > SLAM_RADIUS)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), SLAM_DAMAGE);
                e.setDeltaMovement(e.getDeltaMovement().x * 0.2, -2.0, e.getDeltaMovement().z * 0.2);
                e.hurtMarked = true;
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 2));
            }
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY(), getZ(), 60, 1.2, 1.2, 1.2, 0.4);
            server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, SLAM_RADIUS + 1.5f), getX(), getY() - 1, getZ(), 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.GRAVITY, position(), 1.2f);
            playSound(SoundEvents.ANVIL_LAND, 1.2f, 0.5f);
            playSound(SoundEvents.WITHER_BREAK_BLOCK, 0.8f, 1.2f);
        }
        if (t > WELL + GONE)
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

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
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

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * Ventania Cortante: lâmina de vento em meia-lua que voa reta, atravessa os inimigos (cada um é cortado
 * uma vez e empurrado para trás) e se desfaz numa parede ou depois de {@link #LIFE} ticks.
 */
public class GaleBladeEntity extends Entity
{
    public static final int LIFE = 22;
    public static final double SPEED = 1.35;
    private static final float DAMAGE = 6f;
    private static final EntityDataAccessor<Float> ROLL = SynchedEntityData.defineId(GaleBladeEntity.class, EntityDataSerializers.FLOAT);

    private @Nullable UUID ownerId;
    private final Set<Integer> hit = new HashSet<>();

    public GaleBladeEntity(EntityType<? extends GaleBladeEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public GaleBladeEntity(Level level, Player owner, Vec3 from, Vec3 dir, float roll)
    {
        this(ModEntities.GALE_BLADE.get(), level);
        ownerId = owner.getUUID();
        setPos(from);
        dir = dir.normalize();
        setDeltaMovement(dir.scale(SPEED));
        setYRot((float) Math.toDegrees(Math.atan2(-dir.x, dir.z)));
        setXRot((float) -Math.toDegrees(Math.asin(dir.y)));
        yRotO = getYRot();
        xRotO = getXRot();
        entityData.set(ROLL, roll);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(ROLL, 0f);
    }

    /** Inclinação da lâmina (graus). */
    public float roll()
    {
        return entityData.get(ROLL);
    }

    @Override
    public void tick()
    {
        super.tick();
        Vec3 v = getDeltaMovement(), from = position(), to = from.add(v);
        if (!level().isClientSide)
        {
            ServerLevel server = (ServerLevel) level();
            if (tickCount > LIFE)
            {
                server.sendParticles(ParticleTypes.CLOUD, getX(), getY(), getZ(), 6, 0.4, 0.2, 0.4, 0.03);
                discard();
                return;
            }
            HitResult wall = level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (wall.getType() != HitResult.Type.MISS)
            {
                Vec3 at = wall.getLocation();
                server.sendParticles(ParticleTypes.CLOUD, at.x, at.y, at.z, 10, 0.3, 0.3, 0.3, 0.06);
                playSound(SoundEvents.PHANTOM_FLAP, 0.8f, 1.6f);
                discard();
                return;
            }
            Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
            Predicate<LivingEntity> foe = e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                    && !(e instanceof Player p && p.isCreative()) && !hit.contains(e.getId());
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().expandTowards(v).inflate(0.9, 0.5, 0.9), foe))
            {
                hit.add(e.getId());
                e.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
                e.invulnerableTime = 0;
                Vec3 push = v.multiply(1, 0, 1).normalize().scale(1.1);
                e.push(push.x, 0.25, push.z);
                e.hurtMarked = true;
                server.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY() + e.getBbHeight() * 0.5, e.getZ(), 1, 0, 0, 0, 0);
                playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 1.3f);
            }
        }
        setPos(to);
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

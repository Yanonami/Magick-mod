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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

/**
 * Asas do Vendaval: as asas de vento presas às costas de quem lançou. Seguem o dono a cada tick; quem o
 * dono atropelar enquanto está rápido leva dano e é empurrado (uma vez por voo). Quando o voo acaba,
 * {@link #fold()} recolhe as asas e elas somem em {@link #FOLD} ticks.
 */
public class WindWingsEntity extends Entity
{
    public static final int FOLD = 10;
    private static final float RAM_DAMAGE = 5f;

    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(WindWingsEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FOLD_AT = SynchedEntityData.defineId(WindWingsEntity.class, EntityDataSerializers.INT);

    private final Set<Integer> rammed = new HashSet<>();

    public WindWingsEntity(EntityType<? extends WindWingsEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public WindWingsEntity(Level level, Player owner)
    {
        this(ModEntities.WIND_WINGS.get(), level);
        entityData.set(OWNER, owner.getId());
        setPos(owner.position());
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(OWNER, -1);
        entityData.define(FOLD_AT, -1);
    }

    public @Nullable Player owner()
    {
        return level().getEntity(entityData.get(OWNER)) instanceof Player p ? p : null;
    }

    /** Tick em que começou a recolher (-1 = ainda voando). */
    public int foldAt()
    {
        return entityData.get(FOLD_AT);
    }

    public void fold()
    {
        if (foldAt() < 0)
            entityData.set(FOLD_AT, tickCount);
    }

    @Override
    public void tick()
    {
        super.tick();
        Player owner = owner();
        if (owner != null)
            setPos(owner.position());
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        if (owner == null || !owner.isAlive() || foldAt() >= 0 && tickCount - foldAt() > FOLD || tickCount > 400)
        {
            discard();
            return;
        }
        if (foldAt() >= 0)
            return;
        Vec3 v = owner.getDeltaMovement();
        if (tickCount % 2 == 0)
            server.sendParticles(ParticleTypes.CLOUD, owner.getX() - v.x, owner.getY() + 1.1, owner.getZ() - v.z, 1, 0.4, 0.2, 0.4, 0.01);
        if (v.length() > 0.55)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(0.8),
                    e -> e != owner && e.isAlive() && !e.isSpectator() && !owner.isAlliedTo(e) && !(e instanceof Player p && p.isCreative())
                            && !rammed.contains(e.getId())))
            {
                rammed.add(e.getId());
                e.hurt(damageSources().indirectMagic(this, owner), RAM_DAMAGE);
                Vec3 push = v.multiply(1, 0, 1).normalize().scale(1.2);
                e.push(push.x, 0.5, push.z);
                e.hurtMarked = true;
                server.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY() + e.getBbHeight() * 0.5, e.getZ(), 1, 0, 0, 0, 0);
                playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 1f, 1.2f);
            }
        }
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

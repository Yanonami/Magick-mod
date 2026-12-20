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

import java.util.UUID;

/**
 * Dilúvio de Lanças: fica no chão, no ponto mirado. Abre um redemoinho de água no céu (até
 * {@link #MAX_HEIGHT} blocos acima, ou logo abaixo do teto), e dele chovem lanças gigantes
 * ({@link TideSpearEntity} grandes) sobre a área marcada; por último cai uma lança colossal no centro.
 */
public class SpearDelugeEntity extends Entity
{
    public static final int FORM = 20, RAIN_END = 56, FINAL = 62, LIFE = 100;
    public static final float RADIUS = 5f, MAX_HEIGHT = 16f;

    private static final EntityDataAccessor<Float> HEIGHT = SynchedEntityData.defineId(SpearDelugeEntity.class, EntityDataSerializers.FLOAT);

    private @Nullable UUID ownerId;

    public SpearDelugeEntity(EntityType<? extends SpearDelugeEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public SpearDelugeEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.SPEAR_DELUGE.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        HitResult roof = level.clip(new ClipContext(at.add(0, 0.5, 0), at.add(0, MAX_HEIGHT, 0), ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, owner));
        float h = roof.getType() == HitResult.Type.MISS ? MAX_HEIGHT : (float) (roof.getLocation().y - at.y - 1.5);
        entityData.set(HEIGHT, Math.max(5f, h));
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(HEIGHT, MAX_HEIGHT);
    }

    /** Altura do redemoinho acima do chão. */
    public float height()
    {
        return entityData.get(HEIGHT);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (tickCount < RAIN_END + 10)
            {
                // Gotas caindo do redemoinho.
                for (int i = 0; i < 4; i++)
                {
                    double a = random.nextDouble() * Math.PI * 2, r = random.nextDouble() * RADIUS;
                    level().addParticle(ParticleTypes.FALLING_WATER, getX() + Math.cos(a) * r, getY() + height() - 0.5,
                            getZ() + Math.sin(a) * r, 0, 0, 0);
                }
            }
            return;
        }
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount > LIFE || !(owner instanceof LivingEntity caster))
        {
            discard();
            return;
        }
        if (tickCount == 1)
        {
            playSound(SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, 2f, 0.6f);
            playSound(SoundEvents.CONDUIT_ACTIVATE, 1.5f, 0.8f);
        }
        if (tickCount >= FORM && tickCount <= RAIN_END && tickCount % 3 == 0)
        {
            double a = random.nextDouble() * Math.PI * 2, r = Math.sqrt(random.nextDouble()) * (RADIUS - 0.5);
            Vec3 ground = position().add(Math.cos(a) * r, 0, Math.sin(a) * r);
            drop(server, caster, ground, 1.8f + random.nextFloat() * 0.6f, 1.9);
        }
        if (tickCount == FINAL)
        {
            drop(server, caster, position(), 4.5f, 2.2);
            playSound(SoundEvents.ELDER_GUARDIAN_CURSE, 1.2f, 1.4f);
        }
    }

    /** Lança caindo do redemoinho até o ponto no chão. */
    private void drop(ServerLevel server, LivingEntity caster, Vec3 ground, float size, double speed)
    {
        Vec3 from = new Vec3(ground.x + (getX() - ground.x) * 0.3, getY() + height() - 0.5, ground.z + (getZ() - ground.z) * 0.3);
        TideSpearEntity spear = new TideSpearEntity(server, caster, size);
        spear.moveTo(from.x, from.y, from.z);
        Vec3 dir = ground.subtract(from).normalize();
        spear.shoot(dir.x, dir.y, dir.z, (float) speed, 0f);
        server.addFreshEntity(spear);
        server.playSound(null, from.x, from.y, from.z, SoundEvents.TRIDENT_THROW, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 0.7f);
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

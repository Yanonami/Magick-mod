package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Revoada de Penas: asas douradas que se abrem nas costas do jogador (acompanham o corpo dele) e,
 * entre {@link #FIRE_FROM} e {@link #FIRE_TO}, atiram {@link #FEATHERS} penas alternando as asas,
 * para onde ele olha, com um leque de abertura.
 */
public class WingFlareEntity extends Entity
{
    public static final int FIRE_FROM = 5, FIRE_TO = 16, LIFE = 26, FEATHERS = 6;

    private @Nullable UUID ownerId;

    public WingFlareEntity(EntityType<? extends WingFlareEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public WingFlareEntity(Level level, Player owner)
    {
        this(ModEntities.WING_FLARE.get(), level);
        ownerId = owner.getUUID();
        follow(owner);
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData() {}

    private void follow(Player owner)
    {
        setYRot(owner.yBodyRot);
        Vec3 back = Vec3.directionFromRotation(0, owner.yBodyRot).scale(-0.3);
        setPos(owner.getX() + back.x, owner.getY() + 1.35, owner.getZ() + back.z);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity e = ownerId != null ? server.getEntity(ownerId) : null;
        if (!(e instanceof Player owner) || tickCount > LIFE)
        {
            discard();
            return;
        }
        follow(owner);
        if (tickCount == 1)
            playSound(SoundEvents.ENDER_DRAGON_FLAP, 1f, 1.6f);
        int span = FIRE_TO - FIRE_FROM, step = span / FEATHERS;
        if (tickCount >= FIRE_FROM && tickCount < FIRE_FROM + step * FEATHERS && (tickCount - FIRE_FROM) % step == 0)
        {
            int i = (tickCount - FIRE_FROM) / step;
            int side = i % 2 == 0 ? 1 : -1;
            Vec3 right = Vec3.directionFromRotation(0, owner.yBodyRot - 90);
            Vec3 from = position().add(right.scale(side * (0.9 + 0.25 * (i / 2)))).add(0, 0.5 + 0.2 * (i / 2), 0);
            RadiantFeatherEntity feather = new RadiantFeatherEntity(server, owner);
            feather.moveTo(from.x, from.y, from.z);
            float spread = side * (6f + 5f * (i / 2));
            feather.shootFromRotation(owner, owner.getXRot() - 3f, owner.getYRot() + spread, 0f, 1.6f, 1f);
            server.addFreshEntity(feather);
            playSound(SoundEvents.ARROW_SHOOT, 0.6f, 1.8f);
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 0.8f, 1.4f + i * 0.08f);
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

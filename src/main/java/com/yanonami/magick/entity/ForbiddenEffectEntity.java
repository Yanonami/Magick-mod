package com.yanonami.magick.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/** Base das magias proibidas que são uma coisa no mundo (não salvas, sem física, com dono e alvos). */
public abstract class ForbiddenEffectEntity extends Entity
{
    protected @Nullable UUID ownerId;

    protected ForbiddenEffectEntity(EntityType<?> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    protected void setup(Player owner, Vec3 at)
    {
        ownerId = owner.getUUID();
        setPos(at);
        Vec3 toward = owner.position().subtract(at);
        setYRot((float) Math.toDegrees(Math.atan2(-toward.x, toward.z)));
        yRotO = getYRot();
    }

    protected @Nullable Entity owner(ServerLevel server)
    {
        return ownerId != null ? server.getEntity(ownerId) : null;
    }

    /** Inimigos vivos num raio, alcançando até {@code height} acima do centro. */
    protected List<LivingEntity> foes(ServerLevel server, Vec3 center, double radius, double height)
    {
        Entity owner = owner(server);
        return server.getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(center, center).inflate(radius, 2, radius).expandTowards(0, height, 0),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative()) && e.position().multiply(1, 0, 1).distanceTo(center.multiply(1, 0, 1)) <= radius + 0.5
                        && !(e instanceof com.yanonami.magick.entity.PatronEntity pe && pe.isBonded() && owner != null && owner.getUUID().equals(pe.ownerId())));
    }

    /** Inimigos vivos num raio (sem o dono, aliados, espectadores e jogadores no criativo). */
    protected List<LivingEntity> foes(ServerLevel server, Vec3 center, double radius)
    {
        Entity owner = owner(server);
        return server.getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(center, center).inflate(radius, 4, radius),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative()) && e.position().distanceTo(center) <= radius + 0.5
                        && !(e instanceof com.yanonami.magick.entity.PatronEntity pe && pe.isBonded() && owner != null && owner.getUUID().equals(pe.ownerId())));
    }

    @Override
    protected void defineSynchedData() {}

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

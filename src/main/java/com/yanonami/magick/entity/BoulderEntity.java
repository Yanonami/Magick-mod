package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Rocha da magia de Terra. Sai do chão à frente do mago (feita do próprio bloco do chão), sobe até
 * a altura do peito, fica um instante flutuando na frente dele e é arremessada para onde ele mira.
 */
public class BoulderEntity extends ThrowableProjectile
{
    public static final int RISE_TICKS = 10, HOLD_TICKS = 5;
    public static final float SIZE = 0.8f;
    private static final double SPEED = 1.7;
    private static final float DAMAGE = 8f;

    private static final EntityDataAccessor<BlockState> MATERIAL = SynchedEntityData.defineId(BoulderEntity.class, EntityDataSerializers.BLOCK_STATE);
    private static final EntityDataAccessor<Boolean> FLYING = SynchedEntityData.defineId(BoulderEntity.class, EntityDataSerializers.BOOLEAN);

    /** Servidor: de onde a rocha sai (enterrada no chão). */
    private Vec3 from = Vec3.ZERO;

    public BoulderEntity(EntityType<? extends BoulderEntity> type, Level level)
    {
        super(type, level);
    }

    public BoulderEntity(Level level, Player owner, Vec3 groundTop, BlockState material)
    {
        super(ModEntities.BOULDER.get(), level);
        setOwner(owner);
        entityData.set(MATERIAL, material);
        from = groundTop.subtract(0, SIZE, 0);
        setPos(from.x, from.y, from.z);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(MATERIAL, Blocks.STONE.defaultBlockState());
        entityData.define(FLYING, false);
    }

    public BlockState material()
    {
        return entityData.get(MATERIAL);
    }

    public boolean isFlying()
    {
        return entityData.get(FLYING);
    }

    @Override
    protected float getGravity()
    {
        return isFlying() ? 0.03f : 0f;
    }

    /** Onde a rocha flutua: na frente do mago, na altura do peito (posição = base da rocha). */
    private static Vec3 holdPoint(Player owner)
    {
        Vec3 look = owner.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z);
        flat = flat.lengthSqr() < 1e-4 ? new Vec3(0, 0, 1) : flat.normalize();
        return owner.getEyePosition().add(flat.scale(1.8)).add(0, -0.35 - SIZE / 2, 0);
    }

    @Override
    public void tick()
    {
        if (isFlying())
        {
            super.tick();
            if (level().isClientSide)
            {
                Vec3 c = position().add(0, SIZE / 2, 0);
                SpellFx.trail(level(), SpellElement.EARTH, c, random);
                level().addParticle(EarthFx.dust(material()), c.x, c.y, c.z, 0, 0, 0);
            }
            else if (tickCount > 120)
                shatter(position());
            return;
        }

        baseTick();
        if (level().isClientSide)
        {
            // Terra caindo da rocha enquanto ela sobe.
            if (tickCount < RISE_TICKS + 2)
                for (int i = 0; i < 2; i++)
                    level().addParticle(EarthFx.dust(material()), getX() + (random.nextDouble() - 0.5) * SIZE,
                            getY(), getZ() + (random.nextDouble() - 0.5) * SIZE, 0, -0.1, 0);
            return;
        }
        if (!(getOwner() instanceof Player owner) || !owner.isAlive() || owner.level() != level())
        {
            shatter(position());
            return;
        }
        Vec3 target = holdPoint(owner);
        Vec3 pos;
        if (tickCount <= RISE_TICKS)
        {
            float t = tickCount / (float) RISE_TICKS;
            float eased = 1 - (1 - t) * (1 - t) * (1 - t);
            pos = from.lerp(target, eased);
        }
        else
            pos = target.add(0, Math.sin(tickCount * 0.6) * 0.04, 0);
        setPos(pos.x, pos.y, pos.z);
        setDeltaMovement(Vec3.ZERO);
        if (tickCount >= RISE_TICKS + HOLD_TICKS)
            launch(owner);
    }

    private void launch(Player owner)
    {
        setDeltaMovement(owner.getLookAngle().scale(SPEED));
        entityData.set(FLYING, true);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.IRON_GOLEM_ATTACK, SoundSource.PLAYERS, 1f, 0.7f);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.8f, 0.6f);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return isFlying() && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        if (level().isClientSide || !(result.getEntity() instanceof LivingEntity victim))
            return;
        Vec3 dir = getDeltaMovement().normalize();
        if (victim.hurt(damageSources().thrown(this, getOwner()), DAMAGE))
            victim.knockback(1.1, -dir.x, -dir.z);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide)
            shatter(result.getLocation());
    }

    /** A rocha se despedaça: lascas do bloco, poeira, onda de choque. */
    private void shatter(Vec3 at)
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(EarthFx.dust(material()), at.x, at.y + 0.3, at.z, 40, 0.3, 0.3, 0.3, 0.15);
            SpellFx.impact(server, SpellElement.EARTH, at.add(0, 0.3, 0), 0.9f);
            server.playSound(null, at.x, at.y, at.z, material().getSoundType().getBreakSound(), SoundSource.PLAYERS, 1.3f, 0.6f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.4f, 1.6f);
        }
        discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.put("Material", NbtUtils.writeBlockState(material()));
        tag.putBoolean("Flying", isFlying());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        entityData.set(MATERIAL, NbtUtils.readBlockState(level().holderLookup(Registries.BLOCK), tag.getCompound("Material")));
        entityData.set(FLYING, true); // recarregada no meio do caminho: só cai
    }
}

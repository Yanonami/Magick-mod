package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;

/**
 * Bolha d'Água: uma bolha de água flutuando em cima da cabeça do mago por 30 s. De tempos em
 * tempos ela dispara sozinha uma gota teleguiada (como as estacas de gelo, dá para desviar) em
 * quem ameaça o dono: monstros por perto, quem o atacou ou quem ele atacou.
 */
public class WaterBubbleEntity extends Entity
{
    public static final int LIFE = 600;
    private static final int SHOT_INTERVAL = 30;
    private static final double RANGE = 14;
    private static final byte SHOOT_EVENT = 60;

    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(WaterBubbleEntity.class, EntityDataSerializers.INT);

    /** Cliente: tickCount do último disparo (para a bolha "pulsar"). */
    private int lastShot = -100;

    public WaterBubbleEntity(EntityType<? extends WaterBubbleEntity> type, Level level)
    {
        super(type, level);
    }

    public WaterBubbleEntity(Level level, Player owner)
    {
        this(ModEntities.WATER_BUBBLE.get(), level);
        entityData.set(OWNER, owner.getId());
        Vec3 pos = hoverPosition(owner, 1f, 0);
        setPos(pos.x, pos.y, pos.z);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(OWNER, -1);
    }

    public @Nullable Player owner()
    {
        return level().getEntity(entityData.get(OWNER)) instanceof Player player ? player : null;
    }

    /** Centro da bolha: em cima da cabeça, balançando de leve. */
    public static Vec3 hoverPosition(Player owner, float partialTick, float age)
    {
        return owner.getPosition(partialTick).add(0, owner.getBbHeight() + 0.65 + Mth.sin(age * 0.1f) * 0.06, 0);
    }

    /** 0..1 logo depois de disparar (a bolha se contrai e volta). */
    public float shotPulse(float partialTick)
    {
        float t = (tickCount + partialTick - lastShot) / 8f;
        return t >= 0 && t < 1 ? Mth.sin(t * Mth.PI) : 0f;
    }

    @Override
    public void tick()
    {
        super.tick();
        Player owner = owner();
        if (owner == null || !owner.isAlive())
        {
            if (!level().isClientSide)
                pop();
            return;
        }
        Vec3 pos = hoverPosition(owner, 1f, tickCount);
        setPos(pos.x, pos.y, pos.z);
        if (level().isClientSide)
        {
            if (random.nextInt(6) == 0)
                level().addParticle(SpellFx.mote(SpellElement.WATER, 0.8f), getX() + (random.nextDouble() - 0.5) * 0.5, getY() - 0.3,
                        getZ() + (random.nextDouble() - 0.5) * 0.5, 0, -0.05, 0);
            return;
        }
        if (tickCount >= LIFE)
        {
            pop();
            return;
        }
        if (tickCount % SHOT_INTERVAL == 0)
        {
            LivingEntity target = findTarget(owner);
            if (target != null)
                shoot(owner, target);
        }
    }

    /** Quem ameaça o dono: quem o atacou, quem ele atacou, ou o monstro mais perto que ele enxerga. */
    private @Nullable LivingEntity findTarget(Player owner)
    {
        LivingEntity attacker = owner.getLastHurtByMob();
        if (valid(owner, attacker))
            return attacker;
        LivingEntity victim = owner.getLastHurtMob();
        if (valid(owner, victim) && owner.tickCount - owner.getLastHurtMobTimestamp() < 200)
            return victim;
        return level().getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(RANGE),
                        e -> (e instanceof Enemy || e instanceof Mob mob && mob.getTarget() == owner) && valid(owner, e))
                .stream().min(Comparator.comparingDouble(owner::distanceToSqr)).orElse(null);
    }

    private static boolean valid(Player owner, @Nullable LivingEntity e)
    {
        return e != null && e != owner && e.isAlive() && !e.isSpectator() && owner.distanceToSqr(e) < RANGE * RANGE
                && owner.hasLineOfSight(e);
    }

    private void shoot(Player owner, LivingEntity target)
    {
        WaterBoltEntity bolt = new WaterBoltEntity(level(), owner, true);
        Vec3 from = position().add(0, -0.1, 0);
        bolt.setPos(from.x, from.y, from.z);
        Vec3 dir = target.getBoundingBox().getCenter().subtract(from).normalize();
        // Um desvio aleatório na saída: nem todo tiro acerta.
        dir = dir.add((random.nextDouble() - 0.5) * 0.3, 0.15 + random.nextDouble() * 0.1, (random.nextDouble() - 0.5) * 0.3).normalize();
        bolt.setDeltaMovement(dir.scale(1.0));
        bolt.setHomingTarget(target);
        level().addFreshEntity(bolt);
        level().broadcastEntityEvent(this, SHOOT_EVENT);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, SoundSource.PLAYERS, 1f, 1.4f);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.BUCKET_EMPTY_FISH, SoundSource.PLAYERS, 0.5f, 1.6f);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == SHOOT_EVENT)
            lastShot = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** A bolha estoura. */
    public void pop()
    {
        if (!level().isClientSide)
        {
            ((net.minecraft.server.level.ServerLevel) level()).sendParticles(net.minecraft.core.particles.ParticleTypes.SPLASH,
                    getX(), getY(), getZ(), 30, 0.3, 0.3, 0.3, 0.1);
            SpellFx.impact(level(), SpellElement.WATER, position(), 0.6f);
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.PLAYERS, 1.5f, 0.8f);
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.GENERIC_SPLASH, SoundSource.PLAYERS, 0.6f, 1.3f);
        }
        discard();
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        discard();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return new ClientboundAddEntityPacket(this);
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;

/**
 * Espada ou lança de luz do Arsenal de Luz. Fases:
 * <ol>
 *   <li><b>Surgindo:</b> sai do chão em volta do mago, de dentro de um círculo de luz, e sobe até o
 *       seu lugar no leque atrás dele.</li>
 *   <li><b>Em guarda:</b> flutua em pé no leque, acompanhando o mago.</li>
 *   <li><b>Mirando:</b> o mago foi atacado: a arma gira e aponta para quem bateu.</li>
 *   <li><b>Voando:</b> teleguiada, mas virando devagar (como as estacas de gelo, dá para desviar).</li>
 *   <li><b>Cravada:</b> errou; fica no chão e se desfaz em luz.</li>
 * </ol>
 */
public class LightBladeEntity extends ThrowableProjectile
{
    public static final byte RISING = 0, GUARD = 1, AIMING = 2, FLYING = 3, STUCK = 4;
    public static final byte SWORD = 0, SPEAR = 1;
    public static final int COUNT = 6;

    /** Duração da subida: saindo do chão e depois voando até o leque. */
    public static final int EMERGE_TICKS = 18, RISE_TICKS = 34;
    public static final int AIM_TICKS = 6;
    public static final int STUCK_TICKS = 50, FADE_TICKS = 20;
    /** Tempo em guarda antes de se desfazer sozinha (45 s). */
    private static final int GUARD_LIFE = 900;
    private static final double SPEED = 1.25;
    private static final double MAX_TURN = 0.035;
    private static final int HOMING_TICKS = 40;

    private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(LightBladeEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> KIND = SynchedEntityData.defineId(LightBladeEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> SLOT = SynchedEntityData.defineId(LightBladeEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(LightBladeEntity.class, EntityDataSerializers.INT);
    /** Onde a arma sai do chão (fixo, no lugar do lançamento). */
    private static final EntityDataAccessor<org.joml.Vector3f> SPOT = SynchedEntityData.defineId(LightBladeEntity.class, EntityDataSerializers.VECTOR3);

    /** Ticks na fase atual (contados nos dois lados, para as animações). */
    private int phaseTicks;
    private int flightTicks;
    private float stuckYaw, stuckPitch;

    public LightBladeEntity(EntityType<? extends LightBladeEntity> type, Level level)
    {
        super(type, level);
    }

    public LightBladeEntity(Level level, Player owner, int slot, Vec3 spot)
    {
        super(ModEntities.LIGHT_BLADE.get(), level);
        setOwner(owner);
        entityData.set(SLOT, slot);
        entityData.set(KIND, slot % 2 == 0 ? SWORD : SPEAR);
        entityData.set(SPOT, spot.toVector3f());
        setPos(spot.x, spot.y, spot.z);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(STATE, RISING);
        entityData.define(KIND, SWORD);
        entityData.define(SLOT, 0);
        entityData.define(TARGET, -1);
        entityData.define(SPOT, new org.joml.Vector3f());
    }

    public byte state()
    {
        return entityData.get(STATE);
    }

    public byte kind()
    {
        return entityData.get(KIND);
    }

    public int slot()
    {
        return entityData.get(SLOT);
    }

    public int phaseTicks()
    {
        return phaseTicks;
    }

    public Vec3 spot()
    {
        return new Vec3(entityData.get(SPOT));
    }

    public @Nullable Entity target()
    {
        return level().getEntity(entityData.get(TARGET));
    }

    /** Pronta para defender: em guarda (ou terminando de subir). */
    public boolean isReady()
    {
        return state() == GUARD || state() == RISING && phaseTicks > EMERGE_TICKS;
    }

    /**
     * Lugar no leque atrás do mago: as armas em arco, de um ombro ao outro, em pé e um pouco abertas
     * para fora, como asas. Gira junto com o corpo.
     */
    public static Vec3 guardPosition(Player owner, int slot, float partialTick, float age)
    {
        float spread = (slot - (COUNT - 1) / 2f) / ((COUNT - 1) / 2f); // -1 .. 1
        float yaw = Mth.lerp(partialTick, owner.yBodyRotO, owner.yBodyRot) * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        Vec3 right = new Vec3(-Mth.cos(yaw), 0, -Mth.sin(yaw));
        double scale = owner.getBbHeight() / 1.8;
        double y = (owner.isCrouching() ? 1.0 : 1.25) * scale + (1 - spread * spread) * 0.45 + Mth.sin(age * 0.1f + slot) * 0.05;
        return owner.getPosition(partialTick)
                .add(right.scale(spread * 1.25))
                .add(forward.scale(-0.55 - (1 - spread * spread) * 0.25))
                .add(0, y, 0);
    }

    /** Inclinação de cada arma no leque (graus, para fora). */
    public static float guardTilt(int slot)
    {
        return (slot - (COUNT - 1) / 2f) / ((COUNT - 1) / 2f) * 28f;
    }

    /**
     * Posição durante a subida: primeiro sai do chão no "spot" (de baixo para cima), depois voa em
     * curva até o lugar no leque.
     */
    public static Vec3 risePosition(Vec3 spot, Player owner, int slot, float ticks, float partialTick)
    {
        Vec3 top = spot.add(0, 0.8, 0);
        if (ticks < EMERGE_TICKS)
        {
            float t = ease(ticks / EMERGE_TICKS);
            return spot.add(0, -0.9 + 1.7 * t, 0);
        }
        float t = ease(Math.min(1f, (ticks - EMERGE_TICKS) / (RISE_TICKS - EMERGE_TICKS)));
        Vec3 goal = guardPosition(owner, slot, partialTick, ticks);
        return top.lerp(goal, t).add(0, Mth.sin(t * Mth.PI) * 0.6, 0);
    }

    private static float ease(float t)
    {
        return t * t * (3 - 2 * t);
    }

    /** Servidor: manda esta arma atrás de quem atacou o dono. */
    public void strike(LivingEntity target)
    {
        entityData.set(TARGET, target.getId());
        entityData.set(STATE, AIMING);
        phaseTicks = 0;
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1f, 1.6f);
    }

    /**
     * O dono foi atacado: a arma pronta mais perto de quem bateu vai atrás dele.
     * @return se alguma arma foi lançada
     */
    public static boolean retaliate(Player owner, LivingEntity attacker)
    {
        return owner.level().getEntitiesOfClass(LightBladeEntity.class, owner.getBoundingBox().inflate(6),
                        blade -> blade.getOwner() == owner && blade.isReady())
                .stream().min(Comparator.comparingDouble(blade -> blade.distanceToSqr(attacker)))
                .map(blade -> {
                    blade.strike(attacker);
                    return true;
                }).orElse(false);
    }

    @Override
    protected float getGravity()
    {
        return state() == FLYING && flightTicks > HOMING_TICKS ? 0.04f : 0f;
    }

    @Override
    public void tick()
    {
        phaseTicks++;
        switch (state())
        {
            case RISING, GUARD, AIMING -> tickHeld();
            case FLYING -> tickFlying();
            default -> tickStuck();
        }
    }

    /** Subindo, em guarda ou mirando: a posição vem do dono. */
    private void tickHeld()
    {
        baseTick();
        Entity owner = getOwner();
        if (!(owner instanceof Player player) || !player.isAlive() || player.level() != level() || player.distanceToSqr(this) > 144)
        {
            if (!level().isClientSide)
                vanish();
            return;
        }
        Vec3 spot = spot();
        Vec3 pos = state() == RISING ? risePosition(spot, player, slot(), phaseTicks, 1f)
                : guardPosition(player, slot(), 1f, tickCount);
        setPos(pos.x, pos.y, pos.z);
        setDeltaMovement(Vec3.ZERO);

        if (level().isClientSide)
        {
            if (state() == RISING && phaseTicks < EMERGE_TICKS)
                for (int i = 0; i < 2; i++)
                {
                    float a = random.nextFloat() * Mth.TWO_PI;
                    level().addParticle(ParticleTypes.END_ROD, spot.x + Mth.cos(a) * 0.45, spot.y + 0.05,
                            spot.z + Mth.sin(a) * 0.45, 0, 0.06 + random.nextDouble() * 0.05, 0);
                }
            else if (random.nextInt(10) == 0)
                level().addParticle(SpellFx.mote(SpellElement.LIGHT, 0.6f), getX(), getY() - 0.4, getZ(), 0, -0.02, 0);
            return;
        }

        switch (state())
        {
            case RISING -> {
                if (phaseTicks == 1 && level() instanceof ServerLevel server)
                {
                    BlockPos below = BlockPos.containing(spot.x, spot.y - 0.5, spot.z);
                    server.sendParticles(EarthFx.dust(level().getBlockState(below)), spot.x, spot.y + 0.1, spot.z, 8, 0.2, 0.05, 0.2, 0.08);
                }
                if (phaseTicks >= RISE_TICKS)
                    setState(GUARD);
            }
            case GUARD -> {
                if (tickCount > GUARD_LIFE)
                    vanish();
            }
            default -> {
                if (phaseTicks >= AIM_TICKS)
                    takeOff();
            }
        }
    }

    private void setState(byte state)
    {
        entityData.set(STATE, state);
        phaseTicks = 0;
    }

    /** Dispara em direção ao alvo, com um desvio aleatório: nem toda arma acerta. */
    private void takeOff()
    {
        Entity target = target();
        if (!(target instanceof LivingEntity living) || !living.isAlive())
        {
            setState(GUARD);
            return;
        }
        Vec3 dir = living.getBoundingBox().getCenter().subtract(position()).normalize();
        dir = dir.add((random.nextDouble() - 0.5) * 0.25, (random.nextDouble() - 0.5) * 0.15, (random.nextDouble() - 0.5) * 0.25).normalize();
        setYRot((float) (Mth.atan2(dir.x, dir.z) * Mth.RAD_TO_DEG));
        setXRot((float) (Mth.atan2(dir.y, dir.horizontalDistance()) * Mth.RAD_TO_DEG));
        yRotO = getYRot();
        xRotO = getXRot();
        setDeltaMovement(dir.scale(SPEED));
        setState(FLYING);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1f, 1.3f);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1f, 1.9f);
    }

    private void tickFlying()
    {
        flightTicks++;
        Entity target = target();
        if (flightTicks <= HOMING_TICKS && target != null && target.isAlive())
        {
            // Vira na direção do alvo, mas no máximo MAX_TURN por tick.
            Vec3 current = getDeltaMovement().normalize();
            Vec3 desired = target.getBoundingBox().getCenter().subtract(position()).normalize();
            double dot = Mth.clamp(current.dot(desired), -1, 1);
            double angle = Math.acos(dot);
            Vec3 dir = desired;
            if (angle > MAX_TURN)
            {
                Vec3 perp = desired.subtract(current.scale(dot));
                dir = perp.lengthSqr() > 1e-6 ? current.scale(Math.cos(MAX_TURN)).add(perp.normalize().scale(Math.sin(MAX_TURN))) : current;
            }
            setDeltaMovement(dir.normalize().scale(SPEED));
        }
        super.tick();
        if (level().isClientSide)
        {
            SpellFx.trail(level(), SpellElement.LIGHT, position(), random);
            if (random.nextInt(2) == 0)
                level().addParticle(ParticleTypes.END_ROD, getX(), getY(), getZ(), 0, 0, 0);
        }
        else if (flightTicks > 200)
            vanish();
    }

    private void tickStuck()
    {
        baseTick();
        setDeltaMovement(Vec3.ZERO);
        if (!level().isClientSide)
        {
            setYRot(stuckYaw);
            setXRot(stuckPitch);
            yRotO = stuckYaw;
            xRotO = stuckPitch;
            if (phaseTicks >= STUCK_TICKS + FADE_TICKS)
                vanish();
        }
        else if (phaseTicks > STUCK_TICKS && random.nextInt(2) == 0)
            level().addParticle(ParticleTypes.END_ROD, getX() + (random.nextDouble() - 0.5) * 0.3, getY(),
                    getZ() + (random.nextDouble() - 0.5) * 0.3, 0, 0.05, 0);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return state() == FLYING && entity instanceof LivingEntity && entity != getOwner() && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        if (level().isClientSide || !(result.getEntity() instanceof LivingEntity victim))
            return;
        // Lança fura mais; a luz queima mais os mortos-vivos.
        float damage = kind() == SPEAR ? 6f : 5f;
        if (victim.isInvertedHealAndHarm())
            damage *= 1.5f;
        victim.hurt(damageSources().indirectMagic(this, getOwner()), damage);
        Vec3 push = getDeltaMovement().normalize();
        victim.knockback(0.4, -push.x, -push.z);
        vanish();
    }

    @Override
    protected void onHitBlock(BlockHitResult result)
    {
        if (level().isClientSide)
            return;
        Vec3 dir = getDeltaMovement().lengthSqr() > 1e-6 ? getDeltaMovement().normalize() : new Vec3(0, -1, 0);
        Vec3 pos = result.getLocation().subtract(dir.scale(0.35));
        setPos(pos.x, pos.y, pos.z);
        stuckYaw = (float) (Mth.atan2(dir.x, dir.z) * Mth.RAD_TO_DEG);
        stuckPitch = (float) (Mth.atan2(dir.y, dir.horizontalDistance()) * Mth.RAD_TO_DEG);
        setYRot(stuckYaw);
        setXRot(stuckPitch);
        setDeltaMovement(Vec3.ZERO);
        setState(STUCK);
        if (level() instanceof ServerLevel server)
            server.sendParticles(EarthFx.dust(level().getBlockState(result.getBlockPos())), pos.x, pos.y, pos.z, 8, 0.1, 0.1, 0.1, 0.05);
        level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.TRIDENT_HIT_GROUND, SoundSource.PLAYERS, 1f, 1.2f);
    }

    /** Se desfaz em luz. */
    public void vanish()
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.END_ROD, getX(), getY(), getZ(), 14, 0.15, 0.3, 0.15, 0.06);
            SpellFx.impact(server, SpellElement.LIGHT, position(), 0.6f);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.PLAYERS, 1f, 1.5f);
        }
        discard();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (STATE.equals(key))
            phaseTicks = 0;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 96 * 96;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        discard(); // armas de luz não sobrevivem a salvar e carregar o mundo
    }
}

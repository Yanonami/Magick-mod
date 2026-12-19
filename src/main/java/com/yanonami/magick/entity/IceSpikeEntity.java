package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Estaca de gelo do feitiço Gelo. Três fases:
 * <ol>
 *   <li><b>Em órbita:</b> flutua num dos 5 lugares do arco em cima do dono (ombros, cabeça e entre eles),
 *       apontando para onde ele mira.</li>
 *   <li><b>Voando:</b> teleguiada até o alvo, mas virando devagar: quem corre de lado pode escapar.
 *       Depois de um tempo, perde o guia e cai.</li>
 *   <li><b>Cravada:</b> errou e acertou um bloco; fica presa e, depois de 7 segundos, derrete.</li>
 * </ol>
 */
public class IceSpikeEntity extends ThrowableProjectile
{
    public static final int MAX_SPIKES = 5;
    public static final byte ORBIT = 0, FLYING = 1, STUCK = 2;

    private static final double SPEED = 1.15;
    /** Quanto a estaca consegue virar por tick, em radianos (pouco: dá para desviar). */
    private static final double MAX_TURN = 0.035;
    /** Ticks de voo guiado; depois disso a estaca cai. */
    private static final int HOMING_TICKS = 40;
    private static final float DAMAGE = 5f;
    /** Tempo cravada antes de começar a derreter (7 s) e tempo derretendo. */
    public static final int STUCK_TICKS = 140;
    public static final int MELT_TICKS = 30;
    /** Sem ser lançada, a estaca se desfaz depois disso. */
    private static final int MAX_ORBIT_TICKS = 1200;

    private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(IceSpikeEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> SLOT = SynchedEntityData.defineId(IceSpikeEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(IceSpikeEntity.class, EntityDataSerializers.INT);

    /** Servidor: ticks até sair voando depois do comando de lançar (-1 = não lançada). */
    private int launchDelay = -1;
    /** Ponto para onde voar se não houver alvo. */
    private Vec3 aimPoint = Vec3.ZERO;
    private int flightTicks;
    /** Ticks desde que cravou (contado nos dois lados, para a animação de derreter). */
    private int stuckTicks;
    /** Inclinação com que cravou (o Minecraft tenta girar projéteis parados; aqui ela fica fixa). */
    private float stuckYaw, stuckPitch;

    public IceSpikeEntity(EntityType<? extends IceSpikeEntity> type, Level level)
    {
        super(type, level);
    }

    public IceSpikeEntity(Level level, Player owner, int slot)
    {
        super(ModEntities.ICE_SPIKE.get(), level);
        setOwner(owner);
        entityData.set(SLOT, slot);
        Vec3 pos = orbitPosition(owner, slot, 1f, 0);
        setPos(pos.x, pos.y, pos.z);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(STATE, ORBIT);
        entityData.define(SLOT, 0);
        entityData.define(TARGET, -1);
    }

    public byte state()
    {
        return entityData.get(STATE);
    }

    public boolean isOrbiting()
    {
        return state() == ORBIT;
    }

    public int slot()
    {
        return entityData.get(SLOT);
    }

    public int stuckTicks()
    {
        return stuckTicks;
    }

    /**
     * Lugar no arco em cima do jogador: ombro direito, ombro esquerdo, cabeça e os dois entre eles.
     * Um semicírculo atrás da cabeça, girando junto com o corpo.
     */
    public static Vec3 orbitPosition(Player owner, int slot, float partialTick, float age)
    {
        float[] angles = {0f, 180f, 90f, 40f, 140f};
        float a = angles[Mth.clamp(slot, 0, angles.length - 1)] * Mth.DEG_TO_RAD;
        float yaw = Mth.lerp(partialTick, owner.yBodyRotO, owner.yBodyRot) * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        Vec3 right = new Vec3(-Mth.cos(yaw), 0, -Mth.sin(yaw));
        double scale = owner.getBbHeight() / 1.8;
        double radius = 0.65 * scale;
        double baseY = (owner.isCrouching() ? 1.35 : 1.6) * scale;
        double bob = Mth.sin(age * 0.12f + slot * 1.3f) * 0.04;
        return owner.getPosition(partialTick)
                .add(right.scale(Mth.cos(a) * radius))
                .add(0, baseY + Mth.sin(a) * radius + bob, 0)
                .add(forward.scale(-0.2));
    }

    /** Servidor: manda a estaca voar, com um pequeno atraso para elas saírem uma de cada vez. */
    public void launch(int targetId, Vec3 aimPoint, int delay)
    {
        entityData.set(TARGET, targetId);
        this.aimPoint = aimPoint;
        this.launchDelay = delay;
    }

    @Override
    protected float getGravity()
    {
        return state() == FLYING && flightTicks > HOMING_TICKS ? 0.04f : 0f;
    }

    @Override
    public void tick()
    {
        switch (state())
        {
            case ORBIT -> tickOrbit();
            case FLYING -> tickFlying();
            default -> tickStuck();
        }
    }

    private void tickOrbit()
    {
        baseTick();
        Entity owner = getOwner();
        if (!(owner instanceof Player player) || !player.isAlive() || player.level() != level() || player.distanceToSqr(this) > 100)
        {
            if (!level().isClientSide)
                shatter();
            return;
        }
        Vec3 pos = orbitPosition(player, slot(), 1f, tickCount);
        setPos(pos.x, pos.y, pos.z);
        setDeltaMovement(Vec3.ZERO);
        if (level().isClientSide)
        {
            if (random.nextInt(8) == 0)
                level().addParticle(SpellFx.mote(SpellElement.ICE, 0.7f), getX(), getY(), getZ(), 0, -0.01, 0);
            return;
        }
        if (tickCount > MAX_ORBIT_TICKS)
        {
            shatter();
            return;
        }
        if (launchDelay >= 0 && launchDelay-- == 0)
            takeOff();
    }

    /** Sai do arco em direção ao alvo (ou à mira), com um desvio aleatório: nem toda estaca acerta. */
    private void takeOff()
    {
        Vec3 goal = targetPoint();
        Vec3 dir = goal.subtract(position()).normalize();
        dir = dir.add((random.nextDouble() - 0.5) * 0.25, (random.nextDouble() - 0.5) * 0.15, (random.nextDouble() - 0.5) * 0.25).normalize();
        setDeltaMovement(dir.scale(SPEED));
        entityData.set(STATE, FLYING);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 0.8f, 1.6f);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1f, 1.8f);
    }

    private Vec3 targetPoint()
    {
        Entity target = level().getEntity(entityData.get(TARGET));
        if (target != null && target.isAlive())
            return target.getBoundingBox().getCenter();
        return aimPoint;
    }

    private void tickFlying()
    {
        flightTicks++;
        Entity target = level().getEntity(entityData.get(TARGET));
        if (flightTicks <= HOMING_TICKS && target != null && target.isAlive())
        {
            // Vira na direção do alvo, mas no máximo MAX_TURN por tick.
            Vec3 velocity = getDeltaMovement();
            Vec3 current = velocity.normalize();
            Vec3 desired = target.getBoundingBox().getCenter().subtract(position()).normalize();
            double dot = Mth.clamp(current.dot(desired), -1, 1);
            double angle = Math.acos(dot);
            Vec3 dir = desired;
            if (angle > MAX_TURN)
            {
                Vec3 perp = desired.subtract(current.scale(dot));
                if (perp.lengthSqr() > 1e-6)
                    dir = current.scale(Math.cos(MAX_TURN)).add(perp.normalize().scale(Math.sin(MAX_TURN)));
                else
                    dir = current;
            }
            setDeltaMovement(dir.normalize().scale(SPEED));
        }
        super.tick();
        if (level().isClientSide)
        {
            SpellFx.trail(level(), SpellElement.ICE, position(), random);
            if (random.nextInt(2) == 0)
                level().addParticle(ParticleTypes.SNOWFLAKE, getX(), getY(), getZ(), 0, 0, 0);
        }
        else if (flightTicks > 200)
            shatter();
    }

    private void tickStuck()
    {
        baseTick();
        stuckTicks++;
        setDeltaMovement(Vec3.ZERO);
        if (!level().isClientSide)
        {
            setYRot(stuckYaw);
            setXRot(stuckPitch);
            yRotO = stuckYaw;
            xRotO = stuckPitch;
        }
        if (level().isClientSide)
        {
            if (stuckTicks > STUCK_TICKS && random.nextInt(2) == 0)
                level().addParticle(ParticleTypes.DRIPPING_WATER, getX() + (random.nextDouble() - 0.5) * 0.2,
                        getY() + 0.1, getZ() + (random.nextDouble() - 0.5) * 0.2, 0, 0, 0);
            else if (random.nextInt(25) == 0)
                level().addParticle(SpellFx.mote(SpellElement.ICE, 0.6f), getX(), getY() + 0.2, getZ(), 0, 0, 0);
            return;
        }
        if (stuckTicks == STUCK_TICKS)
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.POINTED_DRIPSTONE_DRIP_WATER, SoundSource.BLOCKS, 1f, 1f);
        if (stuckTicks >= STUCK_TICKS + MELT_TICKS)
        {
            if (level() instanceof ServerLevel server)
                server.sendParticles(ParticleTypes.SPLASH, getX(), getY(), getZ(), 12, 0.2, 0.05, 0.2, 0.05);
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 0.3f, 1.6f);
            discard();
        }
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return state() == FLYING && entity instanceof LivingEntity && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        if (level().isClientSide || !(result.getEntity() instanceof LivingEntity victim))
            return;
        Entity owner = getOwner();
        victim.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
        victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), owner);
        victim.setTicksFrozen(Math.max(victim.getTicksFrozen(), victim.getTicksRequiredToFreeze() + 60));
        shatter();
    }

    @Override
    protected void onHitBlock(BlockHitResult result)
    {
        if (level().isClientSide)
            return;
        // Crava a ponta no bloco, com a estaca na direção em que vinha.
        Vec3 dir = getDeltaMovement().lengthSqr() > 1e-6 ? getDeltaMovement().normalize() : new Vec3(0, -1, 0);
        Vec3 pos = result.getLocation().subtract(dir.scale(0.2));
        setPos(pos.x, pos.y, pos.z);
        stuckYaw = (float) (Mth.atan2(dir.x, dir.z) * Mth.RAD_TO_DEG);
        stuckPitch = (float) (Mth.atan2(dir.y, dir.horizontalDistance()) * Mth.RAD_TO_DEG);
        setYRot(stuckYaw);
        setXRot(stuckPitch);
        setDeltaMovement(Vec3.ZERO);
        entityData.set(STATE, STUCK);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level().getBlockState(result.getBlockPos())),
                    pos.x, pos.y, pos.z, 8, 0.1, 0.1, 0.1, 0.05);
            server.sendParticles(ParticleTypes.SNOWFLAKE, pos.x, pos.y, pos.z, 6, 0.15, 0.15, 0.15, 0.02);
        }
        level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.AMETHYST_BLOCK_HIT, SoundSource.PLAYERS, 1.2f, 0.6f);
        level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.GLASS_HIT, SoundSource.PLAYERS, 1f, 1.2f);
    }

    /** Quebra em pedaços de gelo. */
    public void shatter()
    {
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ICE.defaultBlockState()),
                    getX(), getY(), getZ(), 20, 0.2, 0.2, 0.2, 0.1);
            SpellFx.impact(server, SpellElement.ICE, position(), 0.6f);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1f, 1.3f);
        }
        discard();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (STATE.equals(key) && state() == STUCK)
            stuckTicks = 0;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        entityData.set(STATE, tag.getByte("State"));
        stuckTicks = tag.getInt("StuckTicks");
        stuckYaw = getYRot();
        stuckPitch = getXRot();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        tag.putByte("State", state());
        tag.putInt("StuckTicks", stuckTicks);
    }
}

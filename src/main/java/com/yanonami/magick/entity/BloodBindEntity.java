package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

/**
 * Abraço Sanguíneo: tentáculos sobem do chão e se enrolam numa vítima (fica presa e lenta). Até
 * {@link #RIP} drenam vida a cada {@link #DRAIN_EVERY} ticks, curando quem lançou; em RIP apertam e
 * rasgam (golpe final) e afundam.
 */
public class BloodBindEntity extends Entity
{
    public static final int WRAP = 10, DRAIN_EVERY = 10, RIP = 64, LIFE = 76;
    private static final float DRAIN_DAMAGE = 1.5f, HEAL = 0.8f, RIP_DAMAGE = 7f;

    private static final EntityDataAccessor<Integer> VICTIM = SynchedEntityData.defineId(BloodBindEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(BloodBindEntity.class, EntityDataSerializers.INT);

    public BloodBindEntity(EntityType<? extends BloodBindEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public BloodBindEntity(Level level, Player owner, LivingEntity victim)
    {
        this(ModEntities.BLOOD_BIND.get(), level);
        entityData.set(OWNER, owner.getId());
        entityData.set(VICTIM, victim.getId());
        setPos(victim.position());
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(VICTIM, -1);
        entityData.define(OWNER, -1);
    }

    public @Nullable LivingEntity victim()
    {
        return level().getEntity(entityData.get(VICTIM)) instanceof LivingEntity l ? l : null;
    }

    public @Nullable LivingEntity owner()
    {
        return level().getEntity(entityData.get(OWNER)) instanceof LivingEntity l ? l : null;
    }

    @Override
    public void tick()
    {
        super.tick();
        LivingEntity victim = victim();
        if (victim != null && tickCount < RIP)
            setPos(victim.getX(), getY(), victim.getZ());
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        LivingEntity owner = owner();
        var flesh = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.NETHER_WART_BLOCK.defaultBlockState());
        if (tickCount == 1)
        {
            server.sendParticles(flesh, getX(), getY() + 0.2, getZ(), 20, 0.6, 0.2, 0.6, 0.15);
            playSound(SoundEvents.SCULK_BLOCK_BREAK, 1.2f, 0.6f);
        }
        if (victim == null || !victim.isAlive())
        {
            if (tickCount < RIP)
                tickCount = RIP;
            return;
        }
        if (tickCount < RIP)
        {
            if (tickCount % 20 == 1)
            {
                victim.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), 22, 0));
                victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 22, 2));
            }
            if (tickCount >= WRAP && tickCount % DRAIN_EVERY == 0)
            {
                victim.hurt(damageSources().indirectMagic(this, owner), DRAIN_DAMAGE);
                victim.invulnerableTime = 0;
                if (owner != null)
                    owner.heal(HEAL);
                server.sendParticles(CrimsonLashEntity.BLOOD, victim.getX(), victim.getY() + victim.getBbHeight() * 0.6, victim.getZ(), 8, 0.3, 0.3, 0.3, 0.05);
                playSound(SoundEvents.HONEY_DRINK, 0.8f, 0.5f);
            }
        }
        if (tickCount == RIP)
        {
            victim.hurt(damageSources().indirectMagic(this, owner), RIP_DAMAGE);
            victim.invulnerableTime = 0;
            victim.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0));
            server.sendParticles(CrimsonLashEntity.BLOOD, victim.getX(), victim.getY() + victim.getBbHeight() * 0.5, victim.getZ(), 40, 0.4, 0.5, 0.4, 0.2);
            server.sendParticles(flesh, victim.getX(), victim.getY() + 0.5, victim.getZ(), 20, 0.5, 0.5, 0.5, 0.2);
            playSound(SoundEvents.PLAYER_ATTACK_CRIT, 1.2f, 0.6f);
            playSound(SoundEvents.SLIME_SQUISH, 1.2f, 0.4f);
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

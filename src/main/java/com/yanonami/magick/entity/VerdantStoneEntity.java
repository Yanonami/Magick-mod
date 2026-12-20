package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Pedras Brotadas: uma de {@link #COUNT} rochas com musgo que flutuam girando em volta do jogador.
 * Na sua vez (a partir de {@link #FIRST} ticks, uma a cada {@link #GAP}), se houver um inimigo a até
 * {@link #SEEK} blocos, ela se lança nele (corrigindo a mira no caminho): fere, empurra e enraíza.
 * Sem alvo, continua orbitando; depois de {@link #ORBIT_LIFE} ticks se desfaz.
 */
public class VerdantStoneEntity extends Entity
{
    public static final int COUNT = 5, FIRST = 20, GAP = 12, ORBIT_LIFE = 220;
    private static final double SEEK = 16, SPEED = 1.3;
    private static final float DAMAGE = 7f;

    private static final EntityDataAccessor<Boolean> LAUNCHED = SynchedEntityData.defineId(VerdantStoneEntity.class, EntityDataSerializers.BOOLEAN);

    private @Nullable UUID ownerId;
    private int index;
    private @Nullable LivingEntity target;
    private int flight;

    public VerdantStoneEntity(EntityType<? extends VerdantStoneEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public VerdantStoneEntity(Level level, Player owner, int index)
    {
        this(ModEntities.VERDANT_STONE.get(), level);
        ownerId = owner.getUUID();
        this.index = index;
        setPos(orbit(owner, 0));
        xo = getX();
        yo = getY();
        zo = getZ();
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(LAUNCHED, false);
    }

    public boolean launched()
    {
        return entityData.get(LAUNCHED);
    }

    private Vec3 orbit(Entity owner, int age)
    {
        double a = index * Math.PI * 2 / COUNT + age * 0.07;
        double rise = Math.min(1.0, age / 15.0);
        return owner.position().add(Math.cos(a) * 2.3, 0.3 + rise * 1.4 + Math.sin(age * 0.12 + index) * 0.2, Math.sin(a) * 2.3);
    }

    private boolean canHurt(LivingEntity e, Entity owner)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !owner.isAlliedTo(e) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (random.nextInt(4) == 0)
                level().addParticle(SpellFx.mote(SpellElement.NATURE, 0.8f), getX(), getY(), getZ(), 0, -0.02, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (owner == null || tickCount > ORBIT_LIFE + 60)
        {
            crumble(server, position());
            return;
        }
        if (!launched())
        {
            setPos(orbit(owner, tickCount));
            if (tickCount == 1)
                playSound(SoundEvents.ROOTED_DIRT_BREAK, 1f, 0.8f);
            if (tickCount > ORBIT_LIFE)
            {
                crumble(server, position());
                return;
            }
            if (tickCount >= FIRST + index * GAP && (tickCount - FIRST - index * GAP) % 5 == 0)
            {
                LivingEntity best = null;
                double bd = SEEK * SEEK;
                for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(SEEK), e -> canHurt(e, owner)))
                {
                    double d = e.distanceToSqr(owner);
                    if (d < bd)
                    {
                        bd = d;
                        best = e;
                    }
                }
                if (best != null)
                {
                    target = best;
                    entityData.set(LAUNCHED, true);
                    playSound(SoundEvents.ROOTED_DIRT_PLACE, 1.2f, 0.6f);
                    playSound(SoundEvents.ARROW_SHOOT, 0.8f, 0.5f);
                }
            }
            return;
        }

        // Em voo.
        flight++;
        Vec3 aim = target != null && target.isAlive() ? target.getBoundingBox().getCenter().subtract(position()).normalize() : getDeltaMovement().normalize();
        Vec3 v = getDeltaMovement().lengthSqr() < 1e-4 ? aim.scale(SPEED) : getDeltaMovement().normalize().lerp(aim, 0.35).normalize().scale(SPEED);
        setDeltaMovement(v);
        Vec3 from = position(), to = from.add(v);
        HitResult wall = server.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().expandTowards(v).inflate(0.4), e -> canHurt(e, owner)))
        {
            e.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
            e.push(v.x * 0.5, 0.3, v.z * 0.5);
            e.hurtMarked = true;
            e.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), 30, 0));
            crumble(server, e.getBoundingBox().getCenter());
            return;
        }
        if (wall.getType() != HitResult.Type.MISS || flight > 60)
        {
            crumble(server, wall.getLocation());
            return;
        }
        setPos(to);
    }

    private void crumble(ServerLevel server, Vec3 at)
    {
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MOSSY_COBBLESTONE.defaultBlockState()), at.x, at.y, at.z,
                30, 0.3, 0.3, 0.3, 0.15);
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MOSS_BLOCK.defaultBlockState()), at.x, at.y, at.z,
                15, 0.3, 0.3, 0.3, 0.1);
        server.sendParticles(ParticleTypes.COMPOSTER, at.x, at.y, at.z, 10, 0.4, 0.4, 0.4, 0.05);
        SpellFx.impact(server, SpellElement.NATURE, at, 0.7f);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.STONE_BREAK, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 0.7f);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.MOSS_BREAK, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 0.8f);
        discard();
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

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Random;
import java.util.UUID;

/**
 * Correntes de Luz: dezenas de correntes douradas saem de círculos de luz no chão, no céu e em volta
 * do alvo, uma atrás da outra, e se prendem nele. Preso, ele não anda, não pula, não voa e não
 * consegue ferir ninguém, até as correntes se partirem. A entidade fica parada onde o alvo foi
 * preso; as pontas das correntes (as "âncoras") são sorteadas a partir do UUID dela, igual no
 * servidor e no cliente.
 */
public class LightChainsEntity extends Entity
{
    public static final int COUNT = 30;
    /** Ticks até a última corrente chegar; cada uma leva {@link #REACH_TICKS} para esticar. */
    public static final int BIND_TICKS = 18, REACH_TICKS = 6, BREAK_TICKS = 10;
    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(LightChainsEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DURATION = SynchedEntityData.defineId(LightChainsEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;
    private Vec3[] anchors;
    private float[] heights;

    public LightChainsEntity(EntityType<? extends LightChainsEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public LightChainsEntity(Level level, LivingEntity owner, LivingEntity target, int duration)
    {
        this(ModEntities.LIGHT_CHAINS.get(), level);
        ownerId = owner.getUUID();
        setPos(target.getX(), target.getY(), target.getZ());
        entityData.set(TARGET, target.getId());
        entityData.set(DURATION, duration);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(TARGET, -1);
        entityData.define(DURATION, 120);
    }

    public int duration()
    {
        return entityData.get(DURATION);
    }

    public @Nullable LivingEntity target()
    {
        return level().getEntity(entityData.get(TARGET)) instanceof LivingEntity living ? living : null;
    }

    /** De onde sai cada corrente, relativo à entidade: do chão, do céu e dos lados. */
    public Vec3[] anchors()
    {
        if (anchors == null)
            build();
        return anchors;
    }

    /** Onde cada corrente se prende no alvo (fração da altura dele). */
    public float[] heights()
    {
        if (heights == null)
            build();
        return heights;
    }

    private void build()
    {
        Random r = new Random(getUUID().getLeastSignificantBits() ^ getUUID().getMostSignificantBits());
        anchors = new Vec3[COUNT];
        heights = new float[COUNT];
        for (int i = 0; i < COUNT; i++)
        {
            // Ângulos espalhados por igual (com um pouco de sorte), para fechar o alvo por todos os lados.
            double a = (i * 2.39996) + r.nextDouble() * 0.4;
            double radius, y;
            switch (i % 3)
            {
                case 0 -> { radius = 3.5 + r.nextDouble() * 3; y = -0.2; }                       // do chão
                case 1 -> { radius = 1.5 + r.nextDouble() * 4; y = 5 + r.nextDouble() * 3.5; }   // do céu
                default -> { radius = 6 + r.nextDouble() * 3.5; y = 0.8 + r.nextDouble() * 3; }  // dos lados
            }
            anchors[i] = new Vec3(Math.cos(a) * radius, y, Math.sin(a) * radius);
            heights[i] = 0.2f + r.nextFloat() * 0.65f;
        }
    }

    /** Quanto a corrente i já esticou (0..1) neste instante. */
    public float reach(int i, float age)
    {
        float delay = i * (BIND_TICKS - REACH_TICKS) / (float) COUNT;
        float t = Math.min(1f, Math.max(0f, (age - delay) / REACH_TICKS));
        float out = 1f - (1f - t) * (1f - t);
        int end = duration();
        if (age > end)
            out *= Math.max(0f, 1f - (age - end) / BREAK_TICKS);
        return out;
    }

    @Override
    public void tick()
    {
        super.tick();
        LivingEntity target = target();
        int end = duration();
        if (level().isClientSide)
        {
            // Brilhos correndo pelas correntes.
            if (target != null && tickCount < end)
                for (int k = 0; k < 4; k++)
                {
                    int i = random.nextInt(COUNT);
                    float reach = reach(i, tickCount);
                    if (reach <= 0f)
                        continue;
                    Vec3 a = position().add(anchors()[i]);
                    Vec3 b = target.position().add(0, target.getBbHeight() * heights()[i], 0);
                    Vec3 at = a.lerp(b, random.nextFloat() * reach);
                    level().addParticle(SpellFx.mote(SpellElement.LIGHT, 0.8f), at.x, at.y, at.z, 0, 0.01, 0);
                }
            return;
        }
        ServerLevel server = (ServerLevel) level();
        if ((target == null || !target.isAlive()) && tickCount < end)
        {
            entityData.set(DURATION, tickCount);                                                  // alvo sumiu: as correntes se partem
            end = tickCount;
        }
        if (tickCount < end && target != null)
        {
            if (tickCount % 3 == 0)
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.CHAIN_PLACE, SoundSource.PLAYERS, 0.9f, 0.7f + random.nextFloat() * 0.6f);
            if (tickCount >= BIND_TICKS / 2)
            {
                target.addEffect(new MobEffectInstance(ModEffects.CHAINED.get(), 5, 0, false, false, true));
                if (target.distanceToSqr(position()) > 0.09)
                    target.teleportTo(getX(), getY(), getZ());
            }
            if (tickCount == BIND_TICKS)
            {
                Entity owner = ownerId == null ? null : server.getEntity(ownerId);
                target.hurt(damageSources().indirectMagic(this, owner instanceof LivingEntity l ? l : null), 6f);
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.7f, 1.6f);
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 1.2f, 1.4f);
                server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 3f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            }
        }
        if (tickCount == end)
        {
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.CHAIN_BREAK, SoundSource.PLAYERS, 1.5f, 0.7f);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.PLAYERS, 1.5f, 1.2f);
            if (target != null)
                for (int i = 0; i < COUNT; i += 2)
                {
                    Vec3 a = position().add(anchors()[i]);
                    Vec3 b = target.position().add(0, target.getBbHeight() * heights()[i], 0);
                    for (int k = 1; k <= 4; k++)
                    {
                        Vec3 at = a.lerp(b, k / 5.0);
                        server.sendParticles(SpellFx.spark(SpellElement.LIGHT, true, 0.8f), at.x, at.y, at.z, 1, 0.1, 0.1, 0.1, 0.05);
                    }
                }
        }
        if (tickCount > end + BREAK_TICKS)
            discard();
    }

    @Override
    public AABB getBoundingBoxForCulling()
    {
        return getBoundingBox().inflate(11);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 96 * 96;
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    public boolean isPushable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        discard();                                                                               // não sobrevive a recarregar o mundo
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}
}

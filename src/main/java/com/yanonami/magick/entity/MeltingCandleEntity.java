package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Vela do feitiço Fogo. Voa em arco girando, cai, fica de pé acesa e derrete: encolhe, escorre
 * cera e forma uma poça. Quando acaba de derreter, explode em chamas (dano em área, põe fogo,
 * empurra), sem quebrar blocos. Cai na água: apaga.
 */
public class MeltingCandleEntity extends Entity
{
    /** Tempo derretendo até explodir, em ticks. */
    public static final int MELT_TICKS = 70;
    private static final float RADIUS = 2.6f;
    private static final float DAMAGE = 6f;
    private static final int FIRE_SECONDS = 4;
    private static final int MAX_AIR_TICKS = 200;

    /** tickCount em que a vela pousou (-1 = ainda no ar). Sincronizado para a animação. */
    private static final EntityDataAccessor<Integer> PLANTED_AT =
            SynchedEntityData.defineId(MeltingCandleEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;

    public MeltingCandleEntity(EntityType<? extends MeltingCandleEntity> type, Level level)
    {
        super(type, level);
    }

    public MeltingCandleEntity(Level level, @Nullable Entity owner, Vec3 at)
    {
        this(ModEntities.MELTING_CANDLE.get(), level);
        setPos(at.x, at.y, at.z);
        ownerId = owner == null ? null : owner.getUUID();
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(PLANTED_AT, -1);
    }

    public boolean isPlanted()
    {
        return entityData.get(PLANTED_AT) >= 0;
    }

    /** De 0 (acabou de pousar) a 1 (derreteu toda). */
    public float meltProgress(float partialTick)
    {
        int planted = entityData.get(PLANTED_AT);
        if (planted < 0)
            return 0f;
        return Math.min(1f, (tickCount + partialTick - planted) / MELT_TICKS);
    }

    /** Cor da vela (vermelha, laranja, amarela ou branca), fixa para cada vela. */
    public int colorIndex()
    {
        return Math.floorMod(getId() * 31 + 7, 4);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!isPlanted())
        {
            // A gravidade precisa ir para a velocidade guardada, senão ela nunca acumula e a vela não cai.
            setDeltaMovement(getDeltaMovement().add(0, -0.04, 0));
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.98));
            if (isInWater())
            {
                extinguish();
                return;
            }
            if (!level().isClientSide)
            {
                if (onGround())
                {
                    entityData.set(PLANTED_AT, tickCount);
                    setDeltaMovement(Vec3.ZERO);
                    level().playSound(null, getX(), getY(), getZ(), SoundEvents.CANDLE_PLACE, SoundSource.PLAYERS, 1f, 0.9f);
                    level().playSound(null, getX(), getY(), getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.4f, 1.8f);
                }
                else if (tickCount > MAX_AIR_TICKS)
                    discard();
            }
            else if (tickCount % 2 == 0)
                level().addParticle(ParticleTypes.FLAME, getX(), getY() + 0.3, getZ(), 0, 0, 0);
            return;
        }

        float melt = meltProgress(0f);
        if (level().isClientSide)
        {
            clientParticles(melt);
            return;
        }
        if (isInWater())
        {
            extinguish();
            return;
        }
        if (tickCount % 20 == 0)
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.FIRE_AMBIENT, SoundSource.PLAYERS, 0.5f, 1.2f + melt);
        if (melt >= 1f)
            explode();
    }

    /** A chama no pavio (que desce conforme derrete), fumaça, cera pingando e brasas. */
    private void clientParticles(float melt)
    {
        double top = getY() + 0.5 * (1 - melt * 0.85) + 0.12;
        if (random.nextInt(2) == 0)
            level().addParticle(ParticleTypes.SMALL_FLAME, getX(), top, getZ(), 0, 0.005, 0);
        if (random.nextInt(6) == 0)
            level().addParticle(ParticleTypes.SMOKE, getX(), top + 0.1, getZ(), 0, 0.02, 0);
        if (random.nextInt(5) == 0)
            level().addParticle(SpellFx.mote(SpellElement.FIRE, 0.8f), getX(), top, getZ(),
                    (random.nextDouble() - 0.5) * 0.02, 0.03, (random.nextDouble() - 0.5) * 0.02);
        // Perto do fim: a chama fica instável e soltando faíscas.
        if (melt > 0.75f && random.nextInt(2) == 0)
            level().addParticle(SpellFx.spark(SpellElement.FIRE, random.nextBoolean(), 1f), getX(), top, getZ(),
                    (random.nextDouble() - 0.5) * 0.15, 0.08, (random.nextDouble() - 0.5) * 0.15);
    }

    private void extinguish()
    {
        if (!level().isClientSide)
        {
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 0.7f, 1.4f);
            if (level() instanceof ServerLevel server)
                server.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 0.3, getZ(), 6, 0.1, 0.1, 0.1, 0.02);
            discard();
        }
    }

    /** Explosão de chamas: dano que diminui com a distância, fogo no alvo e empurrão. Não quebra blocos. */
    private void explode()
    {
        if (!(level() instanceof ServerLevel server))
            return;
        Entity owner = ownerId == null ? null : server.getEntity(ownerId);
        Vec3 center = position().add(0, 0.3, 0);
        AABB area = new AABB(center, center).inflate(RADIUS);
        for (LivingEntity victim : server.getEntitiesOfClass(LivingEntity.class, area,
                e -> e.isAlive() && e != owner && e.distanceToSqr(center) <= RADIUS * RADIUS))
        {
            double distance = Math.sqrt(victim.distanceToSqr(center));
            float scale = (float) (1 - distance / RADIUS * 0.6);
            victim.hurt(damageSources().explosion(this, owner), DAMAGE * scale);
            victim.setSecondsOnFire(FIRE_SECONDS);
            Vec3 push = victim.position().subtract(center).normalize().scale(0.5 * scale);
            victim.push(push.x, 0.25 * scale, push.z);
            victim.hurtMarked = true;
        }

        SpellFx.impact(server, SpellElement.FIRE, center, 1.2f);
        server.sendParticles(ParticleTypes.FLAME, center.x, center.y, center.z, 40, 0.3, 0.3, 0.3, 0.12);
        server.sendParticles(ParticleTypes.LAVA, center.x, center.y, center.z, 6, 0.2, 0.1, 0.2, 0);
        server.sendParticles(ParticleTypes.LARGE_SMOKE, center.x, center.y + 0.4, center.z, 10, 0.3, 0.3, 0.3, 0.02);
        server.sendParticles(ParticleTypes.EXPLOSION, center.x, center.y, center.z, 1, 0, 0, 0, 0);
        server.playSound(null, center.x, center.y, center.z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.8f, 1.4f);
        server.playSound(null, center.x, center.y, center.z, SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1f, 0.8f);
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
        if (tag.hasUUID("Owner"))
            ownerId = tag.getUUID("Owner");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag)
    {
        if (ownerId != null)
            tag.putUUID("Owner", ownerId);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return new ClientboundAddEntityPacket(this);
    }
}

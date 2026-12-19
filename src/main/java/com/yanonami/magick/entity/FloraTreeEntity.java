package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

/**
 * Árvore mágica do feitiço Flora: nasce do chão em volta do alvo, segura-o por 5 segundos
 * e depois queima e some. Só visual e controle; o desenho fica em FloraTreeRenderer.
 * Fases (em ticks): crescer → de pé → queimar.
 */
public class FloraTreeEntity extends Entity
{
    public static final int GROW_TICKS = 16;
    public static final int HOLD_TICKS = 84;
    public static final int BURN_TICKS = 30;
    public static final int BURN_START = GROW_TICKS + HOLD_TICKS;
    public static final int LIFETIME = BURN_START + BURN_TICKS;

    private static final EntityDataAccessor<Float> TREE_SCALE =
            SynchedEntityData.defineId(FloraTreeEntity.class, EntityDataSerializers.FLOAT);

    /** Só no servidor: quem a árvore está prendendo. */
    private @Nullable LivingEntity target;

    public FloraTreeEntity(EntityType<? extends FloraTreeEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public FloraTreeEntity(Level level, LivingEntity target)
    {
        this(ModEntities.FLORA_TREE.get(), level);
        this.target = target;
        setPos(target.getX(), target.getY(), target.getZ());
        // Árvore maior para alvos grandes; a árvore base envolve algo do tamanho de um jogador.
        float scale = Math.max(0.8f, Math.max(target.getBbHeight() / 1.9f, target.getBbWidth() / 0.9f));
        entityData.set(TREE_SCALE, scale);
    }

    public float getTreeScale()
    {
        return entityData.get(TREE_SCALE);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(TREE_SCALE, 1f);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            spawnClientParticles();
            return;
        }

        if (tickCount == 1)
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.ROOTED_DIRT_BREAK, SoundSource.PLAYERS, 1.2f, 0.7f);
        if (tickCount == 4)
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.AZALEA_LEAVES_PLACE, SoundSource.PLAYERS, 1.2f, 0.8f);
        if (tickCount == BURN_START)
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1f, 0.8f);

        // Segura o alvo parado no meio da árvore enquanto ela está de pé.
        if (target != null && target.isAlive() && tickCount < BURN_START)
        {
            if (target instanceof Mob mob)
                mob.getNavigation().stop();
            target.setDeltaMovement(0, Math.min(0, target.getDeltaMovement().y), 0);
        }

        if (tickCount >= LIFETIME)
            discard();
    }

    private void spawnClientParticles()
    {
        float s = getTreeScale();
        double r = 0.6 * s;
        if (tickCount < GROW_TICKS)
        {
            // Terra saindo do chão enquanto os troncos brotam.
            BlockParticleOption dirt = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ROOTED_DIRT.defaultBlockState());
            for (int i = 0; i < 4; i++)
            {
                float a = random.nextFloat() * Mth.TWO_PI;
                level().addParticle(dirt, getX() + Mth.cos(a) * r, getY() + 0.1, getZ() + Mth.sin(a) * r,
                        0, 0.15, 0);
            }
        }
        else if (tickCount < BURN_START)
        {
            // Pétalas caindo da copa.
            if (random.nextInt(3) == 0)
                level().addParticle(ParticleTypes.CHERRY_LEAVES, getX() + (random.nextDouble() - 0.5) * 2 * s,
                        getY() + 2.9 * s, getZ() + (random.nextDouble() - 0.5) * 2 * s, 0, 0, 0);
        }
        else
        {
            // Queimando: chamas e fumaça por toda a árvore; no fim, uma nuvem de fumaça.
            for (int i = 0; i < 3; i++)
                level().addParticle(ParticleTypes.FLAME, getX() + (random.nextDouble() - 0.5) * 1.6 * s,
                        getY() + random.nextDouble() * 3.1 * s, getZ() + (random.nextDouble() - 0.5) * 1.6 * s,
                        0, 0.02, 0);
            if (random.nextInt(2) == 0)
                level().addParticle(ParticleTypes.LARGE_SMOKE, getX() + (random.nextDouble() - 0.5) * 1.4 * s,
                        getY() + random.nextDouble() * 3 * s, getZ() + (random.nextDouble() - 0.5) * 1.4 * s,
                        0, 0.03, 0);
            if (tickCount == LIFETIME - 1)
                for (int i = 0; i < 25; i++)
                    level().addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, getX() + (random.nextDouble() - 0.5) * 1.5 * s,
                            getY() + random.nextDouble() * 2 * s, getZ() + (random.nextDouble() - 0.5) * 1.5 * s,
                            0, 0.04, 0);
        }
    }

    /** A árvore é temporária: não é salva no mundo. */
    @Override
    public boolean shouldBeSaved()
    {
        return false;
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
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return new ClientboundAddEntityPacket(this);
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Espinho de pedra: rompe o chão de repente, lança para cima quem estiver em cima, fica um tempo
 * fincado e volta a afundar. Feito do bloco do chão onde nasceu.
 */
public class StoneSpikeEntity extends Entity
{
    public static final int RISE = 4, STAY = 36, SINK = 8;
    public static final float HEIGHT = 1.7f;
    private static final float DAMAGE = 6f;

    private static final EntityDataAccessor<BlockState> MATERIAL = SynchedEntityData.defineId(StoneSpikeEntity.class, EntityDataSerializers.BLOCK_STATE);

    private @Nullable UUID ownerId;

    public StoneSpikeEntity(EntityType<? extends StoneSpikeEntity> type, Level level)
    {
        super(type, level);
    }

    public StoneSpikeEntity(Level level, @Nullable Entity owner, double x, double y, double z, BlockState material)
    {
        this(ModEntities.STONE_SPIKE.get(), level);
        setPos(x, y, z);
        ownerId = owner == null ? null : owner.getUUID();
        entityData.set(MATERIAL, material);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(MATERIAL, Blocks.STONE.defaultBlockState());
    }

    public BlockState material()
    {
        return entityData.get(MATERIAL);
    }

    /** Quanto do espinho está para fora do chão (0..1), com um pequeno "passar do ponto" ao surgir. */
    public float extension(float partialTick)
    {
        float t = tickCount + partialTick;
        if (t < RISE)
        {
            float x = t / RISE;
            return x * x * (1f + 0.25f * Mth.sin(x * Mth.PI));
        }
        if (t < RISE + STAY)
            return 1f;
        return Math.max(0f, 1f - (t - RISE - STAY) / SINK);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (tickCount < RISE + 1)
                for (int i = 0; i < 3; i++)
                    level().addParticle(EarthFx.dust(material()), getX() + (random.nextDouble() - 0.5) * 0.8, getY() + 0.1,
                            getZ() + (random.nextDouble() - 0.5) * 0.8, (random.nextDouble() - 0.5) * 0.2, 0.25, (random.nextDouble() - 0.5) * 0.2);
            else if (tickCount > RISE + STAY && random.nextInt(2) == 0)
                level().addParticle(EarthFx.dust(material()), getX(), getY() + 0.1, getZ(), 0, 0.05, 0);
            return;
        }
        if (tickCount == RISE - 1)
            impale();
        if (tickCount >= RISE + STAY + SINK)
            discard();
    }

    /** Quem está em cima do espinho leva dano e é lançado para o alto. */
    private void impale()
    {
        Entity owner = ownerId == null ? null : ((ServerLevel) level()).getEntity(ownerId);
        AABB area = new AABB(getX() - 0.65, getY() - 0.2, getZ() - 0.65, getX() + 0.65, getY() + HEIGHT, getZ() + 0.65);
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, area, e -> e.isAlive() && e != owner))
        {
            if (victim.hurt(damageSources().indirectMagic(this, owner), DAMAGE))
            {
                victim.setDeltaMovement(victim.getDeltaMovement().multiply(0.3, 0, 0.3).add(0, 0.85, 0));
                victim.hurtMarked = true;
                SpellFx.impact(level(), SpellElement.EARTH, victim.position().add(0, 0.5, 0), 0.6f);
            }
        }
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        discard(); // espinhos são passageiros: não sobrevivem a recarregar o mundo
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return new ClientboundAddEntityPacket(this);
    }
}

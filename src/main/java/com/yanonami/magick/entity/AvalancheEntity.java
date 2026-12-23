package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Avalanche: uma frente de pedras rolando, com 5 blocos de largura, que avança pelo chão
 * (sobe degraus de 1 bloco, desmorona contra paredes). Atropela quem estiver na frente:
 * dano e empurrão forte para a frente e para o alto, uma vez por criatura.
 */
public class AvalancheEntity extends Entity
{
    public static final float HALF_WIDTH = 2.5f;
    public static final int LIFE = 44;
    private static final double SPEED = 0.45;
    private static final float DAMAGE = 12f;
    private static final DustParticleOptions DUST = new DustParticleOptions(new Vector3f(0.55f, 0.45f, 0.33f), 2.5f);

    private static final EntityDataAccessor<BlockState> MATERIAL = SynchedEntityData.defineId(AvalancheEntity.class, EntityDataSerializers.BLOCK_STATE);

    private @Nullable UUID ownerId;
    private final Set<Integer> hit = new HashSet<>();
    /** Quem foi pego e está sendo arrastado: id da entidade -> posição lateral na frente da avalanche. */
    private final Map<Integer, Double> carried = new HashMap<>();

    public AvalancheEntity(EntityType<? extends AvalancheEntity> type, Level level)
    {
        super(type, level);
    }

    public AvalancheEntity(Level level, Entity owner, Vec3 pos, Vec3 dir, BlockState material)
    {
        this(ModEntities.AVALANCHE.get(), level);
        ownerId = owner.getUUID();
        entityData.set(MATERIAL, material);
        setYRot((float) (Mth.atan2(-dir.x, dir.z) * Mth.RAD_TO_DEG));
        yRotO = getYRot();
        setPos(pos.x, pos.y, pos.z);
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

    public Vec3 direction()
    {
        float yaw = getYRot() * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    @Override
    public void tick()
    {
        super.tick();
        Vec3 dir = direction();
        Vec3 side = new Vec3(-dir.z, 0, dir.x);
        if (level().isClientSide)
        {
            // Lascas voando na frente e nuvens de poeira atrás.
            for (int i = 0; i < 4; i++)
            {
                Vec3 p = position().add(side.scale((random.nextDouble() * 2 - 1) * HALF_WIDTH)).add(dir.scale(0.6));
                level().addParticle(EarthFx.dust(material()), p.x, p.y + 0.2, p.z,
                        dir.x * 0.3 + (random.nextDouble() - 0.5) * 0.2, 0.2 + random.nextDouble() * 0.2, dir.z * 0.3 + (random.nextDouble() - 0.5) * 0.2);
            }
            if (random.nextInt(2) == 0)
            {
                Vec3 p = position().add(side.scale((random.nextDouble() * 2 - 1) * HALF_WIDTH)).add(dir.scale(-0.8));
                level().addParticle(DUST, p.x, p.y + 0.5 + random.nextDouble(), p.z, 0, 0.02, 0);
            }
            if (random.nextInt(3) == 0)
                level().addParticle(SpellFx.mote(SpellElement.EARTH, 1.2f), getX(), getY() + 1, getZ(), 0, 0.05, 0);
            return;
        }

        if (tickCount >= LIFE)
        {
            collapse();
            return;
        }
        // Avança e acompanha o relevo.
        Vec3 next = position().add(dir.scale(SPEED));
        BlockPos ground = EarthFx.findGround(level(), BlockPos.containing(next.x, getY() - 1, next.z), 2, 3);
        if (ground != null && ground.getY() + 1 - getY() > 1.1)
        {
            collapse(); // parede na frente
            return;
        }
        double y = ground == null ? getY() - 0.3 : ground.getY() + 1;
        setPos(next.x, y, next.z);
        trample(dir, side);
        carry(dir, side);
        if (tickCount % 4 == 0)
        {
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.GRAVEL_BREAK, SoundSource.PLAYERS, 1.5f, 0.5f);
            level().playSound(null, getX(), getY(), getZ(), material().getSoundType().getBreakSound(), SoundSource.PLAYERS, 1.2f, 0.5f);
        }
    }

    private void trample(Vec3 dir, Vec3 side)
    {
        Entity owner = ownerId == null ? null : ((ServerLevel) level()).getEntity(ownerId);
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(1.5, 0.5, 1.5),
                e -> e.isAlive() && e != owner && !hit.contains(e.getId())))
        {
            Vec3 rel = victim.position().subtract(position());
            if (Math.abs(rel.dot(dir)) > 1.4 || Math.abs(rel.dot(side)) > HALF_WIDTH + 0.4 || rel.y < -1 || rel.y > 2.2)
                continue;
            hit.add(victim.getId());
            victim.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
            // Pega a criatura e leva junto, rolando na frente das pedras.
            carried.put(victim.getId(), Mth.clamp(rel.dot(side), -HALF_WIDTH, HALF_WIDTH));
            level().playSound(null, victim.getX(), victim.getY(), victim.getZ(), SoundEvents.ROOTED_DIRT_BREAK, SoundSource.PLAYERS, 1f, 0.6f);
        }
    }

    /** Arrasta quem foi pego: fica na frente das pedras, um pouco erguido, sem tomar dano de queda. */
    private void carry(Vec3 dir, Vec3 side)
    {
        carried.entrySet().removeIf(entry -> {
            Entity victim = level().getEntity(entry.getKey());
            if (!(victim instanceof LivingEntity living) || !living.isAlive())
                return true;
            Vec3 target = position().add(side.scale(entry.getValue())).add(dir.scale(1.1)).add(0, 0.45, 0);
            Vec3 pull = target.subtract(victim.position());
            if (pull.lengthSqr() > 16)
            {
                fling(living, dir); // ficou preso em algo: solta
                return true;
            }
            living.setDeltaMovement(pull.scale(0.9));
            living.fallDistance = 0;
            living.hurtMarked = true;
            return false;
        });
    }

    /** Solta quem estava sendo arrastado, arremessando para a frente e para o alto. */
    private static void fling(LivingEntity victim, Vec3 dir)
    {
        victim.setDeltaMovement(dir.scale(1.4).add(0, 0.6, 0));
        victim.fallDistance = 0;
        victim.hurtMarked = true;
    }

    /** As pedras desmoronam e se espalham em poeira. */
    private void collapse()
    {
        Vec3 forward = direction();
        for (int id : carried.keySet())
            if (level().getEntity(id) instanceof LivingEntity victim && victim.isAlive())
                fling(victim, forward);
        carried.clear();
        if (level() instanceof ServerLevel server)
        {
            Vec3 dir = direction();
            Vec3 side = new Vec3(-dir.z, 0, dir.x);
            for (int i = -2; i <= 2; i++)
            {
                Vec3 p = position().add(side.scale(i)).add(0, 0.5, 0);
                server.sendParticles(EarthFx.dust(material()), p.x, p.y, p.z, 15, 0.4, 0.4, 0.4, 0.15);
                server.sendParticles(DUST, p.x, p.y, p.z, 3, 0.4, 0.3, 0.4, 0.01);
            }
            SpellFx.impact(server, SpellElement.EARTH, position().add(0, 0.6, 0), 1.3f);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.STONE_BREAK, SoundSource.PLAYERS, 1.5f, 0.5f);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.5f, 0.7f);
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

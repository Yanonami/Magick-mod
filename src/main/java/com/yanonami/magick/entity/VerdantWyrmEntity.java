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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Serpe Verdejante: um dragão de madeira e vinhas rompe do chão {@link #BACK} blocos atrás do ponto
 * mirado (do lado oposto ao jogador), se ergue, solta raízes que prendem e ferem os inimigos em volta do
 * ponto, recua e despenca de cabeça no centro, e afunda de volta na terra. A entidade fica no centro;
 * o renderizador desenha o corpo com as mesmas fases.
 */
public class VerdantWyrmEntity extends Entity
{
    public static final int RISE = 16, ROOTS = 36, REAR = 66, SLAM = 76, HIT = 80, SINK = 88, LIFE = 112;
    public static final float BACK = 3.5f, RADIUS = 7f, SLAM_RADIUS = 5f;
    private static final float ROOT_DAMAGE = 3f, SLAM_DAMAGE = 16f;

    /** Ids das criaturas presas pelas raízes, separados por vírgula (o cliente desenha as raízes enroladas nelas). */
    private static final EntityDataAccessor<String> HELD = SynchedEntityData.defineId(VerdantWyrmEntity.class, EntityDataSerializers.STRING);
    private static final int MAX_HELD = 8;

    private @Nullable UUID ownerId;
    private final List<LivingEntity> held = new ArrayList<>();

    public VerdantWyrmEntity(EntityType<? extends VerdantWyrmEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public VerdantWyrmEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.VERDANT_WYRM.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        // Virada para o jogador: a base fica atrás do ponto e a cabeça cai na direção dele.
        Vec3 toward = owner.position().subtract(at);
        setYRot((float) Math.toDegrees(Math.atan2(-toward.x, toward.z)));
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(HELD, "");
    }

    /** Cliente: as criaturas presas agora. */
    public List<Entity> held()
    {
        List<Entity> out = new ArrayList<>();
        String s = entityData.get(HELD);
        if (!s.isEmpty())
            for (String id : s.split(","))
            {
                Entity e = level().getEntity(Integer.parseInt(id));
                if (e != null)
                    out.add(e);
            }
        return out;
    }

    private void syncHeld()
    {
        StringBuilder sb = new StringBuilder();
        for (LivingEntity e : held)
            sb.append(sb.length() == 0 ? "" : ",").append(e.getId());
        entityData.set(HELD, sb.toString());
    }

    /**
     * As raízes arrastam cada criatura presa até um lugar perto do centro (onde a cabeça vai cair) e a
     * seguram ali, enraizada, até a mordida.
     */
    private void holdTargets()
    {
        held.removeIf(e -> !e.isAlive());
        for (int i = 0; i < held.size(); i++)
        {
            LivingEntity e = held.get(i);
            double a = i * Math.PI * 2 / Math.max(1, held.size());
            double r = held.size() == 1 ? 0 : 1.1;
            Vec3 spot = position().add(Math.cos(a) * r, 0, Math.sin(a) * r);
            Vec3 to = spot.subtract(e.position()).multiply(1, 0, 1);
            double d = to.length();
            Vec3 v = d < 0.1 ? Vec3.ZERO : to.normalize().scale(Math.min(0.6, d * 0.35));
            e.setDeltaMovement(v.x, Math.min(0, e.getDeltaMovement().y), v.z);
            e.hurtMarked = true;
            e.fallDistance = 0;
            e.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), 10, 0, false, false));
        }
    }

    /** Onde o corpo sai do chão. */
    public Vec3 base()
    {
        return position().subtract(Vec3.directionFromRotation(0, getYRot()).scale(BACK));
    }

    private boolean canHurt(LivingEntity e, @Nullable Entity owner)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount > LIFE || owner == null && tickCount > 2)
        {
            discard();
            return;
        }
        Vec3 base = base();
        if (tickCount < ROOTS && tickCount % 2 == 0)
        {
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ROOTED_DIRT.defaultBlockState()), base.x, base.y + 0.2, base.z,
                    12, 0.8, 0.2, 0.8, 0.15);
            if (tickCount % 6 == 0)
                playSound(SoundEvents.ROOTED_DIRT_BREAK, 1.5f, 0.5f);
        }
        if (tickCount == RISE)
        {
            playSound(SoundEvents.RAVAGER_ROAR, 2f, 0.5f);
            playSound(SoundEvents.WOOD_BREAK, 2f, 0.5f);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()), base.x, base.y + 0.5, base.z,
                    60, 1, 0.5, 1, 0.3);
        }
        if (tickCount >= ROOTS + 4 && tickCount < REAR && (tickCount - ROOTS - 4) % 10 == 0)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS, 3, RADIUS), e -> canHurt(e, owner)))
            {
                if (e.position().distanceTo(position()) > RADIUS)
                    continue;
                if (!held.contains(e) && held.size() < MAX_HELD)
                {
                    held.add(e);
                    syncHeld();
                }
                e.hurt(damageSources().indirectMagic(this, owner), ROOT_DAMAGE);
                e.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), 50, 0));
                server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ROOTED_DIRT.defaultBlockState()), e.getX(), e.getY() + 0.1, e.getZ(),
                        10, 0.3, 0.1, 0.3, 0.1);
            }
            server.sendParticles(SpellFx.shockwave(SpellElement.NATURE, false, RADIUS), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            playSound(SoundEvents.ROOTED_DIRT_PLACE, 2f, 0.5f);
            playSound(SoundEvents.CAVE_VINES_PLACE, 2f, 0.6f);
        }
        if (tickCount == REAR)
            playSound(SoundEvents.RAVAGER_ROAR, 2f, 0.7f);
        if (tickCount >= ROOTS + 4 && tickCount <= HIT)
            holdTargets();
        if (tickCount == HIT)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(SLAM_RADIUS, 3, SLAM_RADIUS), e -> canHurt(e, owner)))
            {
                double d = e.position().distanceTo(position());
                if (d > SLAM_RADIUS + 0.5)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), SLAM_DAMAGE * (float) (1 - 0.4 * d / SLAM_RADIUS));
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.6);
                e.push(push.x, 0.8, push.z);
                e.hurtMarked = true;
            }
            server.sendParticles(SpellFx.shockwave(SpellElement.NATURE, true, SLAM_RADIUS + 2), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()), getX(), getY() + 0.3, getZ(),
                    120, 2, 0.4, 2, 0.4);
            server.sendParticles(ParticleTypes.COMPOSTER, getX(), getY() + 1, getZ(), 40, 2, 1, 2, 0.1);
            server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 0.5, getZ(), 3, 1, 0.3, 1, 0);
            SpellFx.impact(server, SpellElement.NATURE, position().add(0, 0.5, 0), 2f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 0.6f);
            playSound(SoundEvents.WOOD_BREAK, 2.5f, 0.4f);
            held.clear();
            syncHeld();
        }
        if (tickCount == SINK)
            playSound(SoundEvents.ROOTED_DIRT_BREAK, 2f, 0.4f);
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

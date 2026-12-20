package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/**
 * Procissão dos Espíritos: um de seis espíritos que giram em volta do mago. Na sua vez ({@link #orbitTime})
 * mergulha no inimigo (o i-ésimo mais perto), possui-o erguendo-o no ar por {@link #POSSESS_TIME} ticks e
 * o esmaga contra o chão; depois se desfaz.
 */
public class GravityWraithEntity extends Entity
{
    public static final int ORBIT = 0, DIVE = 1, POSSESS = 2, FADE = 3;
    public static final int COUNT = 6, POSSESS_TIME = 24, FADE_TIME = 8, MAX_ORBIT = 70, MAX_DIVE = 40;
    public static final float SCALE = 1.25f;
    private static final float HIT_DAMAGE = 5f, SLAM_DAMAGE = 6f;
    private static final double RANGE = 18;

    private static final EntityDataAccessor<Integer> PHASE = SynchedEntityData.defineId(GravityWraithEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PHASE_AT = SynchedEntityData.defineId(GravityWraithEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;
    private int index, targetId = -1;

    public GravityWraithEntity(EntityType<? extends GravityWraithEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public GravityWraithEntity(Level level, Player owner, int index)
    {
        this(ModEntities.GRAVITY_WRAITH.get(), level);
        ownerId = owner.getUUID();
        this.index = index;
        setPos(orbitPoint(owner, 0));
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(PHASE, ORBIT);
        entityData.define(PHASE_AT, 0);
    }

    public int phase()
    {
        return entityData.get(PHASE);
    }

    public int phaseAt()
    {
        return entityData.get(PHASE_AT);
    }

    private void setPhase(int p)
    {
        entityData.set(PHASE, p);
        entityData.set(PHASE_AT, tickCount);
    }

    /** Quantos ticks este espírito gira antes de mergulhar. */
    public int orbitTime()
    {
        return 14 + index * 7;
    }

    private Vec3 orbitPoint(Entity owner, int t)
    {
        double a = index * Math.PI * 2 / COUNT + t * 0.14;
        return owner.position().add(Math.cos(a) * 1.9, 1.5 + Math.sin(t * 0.2 + index) * 0.25, Math.sin(a) * 1.9);
    }

    private void face(Vec3 v)
    {
        if (v.lengthSqr() < 1e-4)
            return;
        Vec3 d = v.normalize();
        setYRot((float) Math.toDegrees(Math.atan2(-d.x, d.z)));
        setXRot((float) -Math.toDegrees(Math.asin(Mth.clamp(d.y, -1, 1))));
    }

    private boolean foe(@Nullable Entity owner, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void tick()
    {
        xRotO = getXRot();
        yRotO = getYRot();
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        int t = tickCount - phaseAt();
        Vec3 before = position();
        switch (phase())
        {
            case ORBIT -> {
                if (owner == null)
                {
                    setPhase(FADE);
                    return;
                }
                setPos(orbitPoint(owner, tickCount));
                if (tickCount >= orbitTime())
                {
                    List<LivingEntity> foes = server.getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(RANGE), e -> foe(owner, e)
                            && e.distanceTo(owner) <= RANGE);
                    if (!foes.isEmpty())
                    {
                        foes.sort(Comparator.comparingDouble(e -> e.distanceToSqr(owner)));
                        targetId = foes.get(index % foes.size()).getId();
                        setPhase(DIVE);
                        playSound(SoundEvents.VEX_CHARGE, 1f, 0.6f);
                        playSound(SoundEvents.SOUL_ESCAPE, 1.2f, 0.8f);
                    }
                    else if (tickCount > MAX_ORBIT)
                        setPhase(FADE);
                }
            }
            case DIVE -> {
                if (!(server.getEntity(targetId) instanceof LivingEntity target) || !target.isAlive() || t > MAX_DIVE)
                {
                    setPhase(FADE);
                    return;
                }
                Vec3 to = target.getBoundingBox().getCenter().subtract(position());
                if (to.length() < 1.3)
                {
                    target.hurt(damageSources().indirectMagic(this, owner), HIT_DAMAGE);
                    target.invulnerableTime = 0;
                    setPhase(POSSESS);
                    playSound(SoundEvents.SOUL_ESCAPE, 1.5f, 0.5f);
                    playSound(SoundEvents.VEX_HURT, 1f, 0.6f);
                    return;
                }
                setPos(position().add(to.normalize().scale(Math.min(to.length(), 0.6 + t * 0.06))));
            }
            case POSSESS -> {
                if (!(server.getEntity(targetId) instanceof LivingEntity target) || !target.isAlive())
                {
                    setPhase(FADE);
                    return;
                }
                if (t < POSSESS_TIME)
                {
                    target.setDeltaMovement(target.getDeltaMovement().x * 0.3, 0.22, target.getDeltaMovement().z * 0.3);
                    target.fallDistance = 0;
                    target.hurtMarked = true;
                    setPos(target.position().add(0, target.getBbHeight() + 0.4, 0));
                    if (t % 3 == 0)
                        server.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(), 2, 0.3, 0.4, 0.3, 0.02);
                }
                else
                {
                    target.hurt(damageSources().indirectMagic(this, owner), SLAM_DAMAGE);
                    target.invulnerableTime = 0;
                    target.setDeltaMovement(0, -2.4, 0);
                    target.hurtMarked = true;
                    server.sendParticles(ParticleTypes.SOUL, target.getX(), target.getY(), target.getZ(), 15, 0.5, 0.3, 0.5, 0.08);
                    server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, false, 2.2f), target.getX(), target.getY(), target.getZ(), 1, 0, 0, 0, 0);
                    playSound(SoundEvents.ANVIL_LAND, 0.8f, 0.6f);
                    setPhase(FADE);
                }
            }
            default -> {
                if (t > FADE_TIME)
                {
                    server.sendParticles(ParticleTypes.SOUL, getX(), getY(), getZ(), 6, 0.2, 0.3, 0.2, 0.03);
                    discard();
                }
                return;
            }
        }
        Vec3 moved = position().subtract(before);
        if (phase() == POSSESS)
            setXRot(40);
        else
            face(moved);
        if (tickCount % 3 == 0)
            server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 0.7f), getX(), getY() + 0.4, getZ(), 1, 0.2, 0.3, 0.2, 0);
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

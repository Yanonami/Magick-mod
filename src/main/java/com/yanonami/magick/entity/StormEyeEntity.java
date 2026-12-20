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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Olho da Tempestade: uma nuvem de tempestade se junta {@link #HEIGHT} blocos acima do ponto mirado
 * ({@link #GATHER} ticks), solta raios nos inimigos embaixo dela (um a cada {@link #EVERY} ticks até
 * {@link #STRIKES_END}), e em {@link #FINAL} desce uma coluna de raio enorme no centro; depois se desfaz.
 */
public class StormEyeEntity extends Entity
{
    public static final int GATHER = 30, EVERY = 6, STRIKES_END = 104, FINAL = 122, LIFE = 150;
    public static final float HEIGHT = 11f, RADIUS = 7f, FINAL_RADIUS = 5.5f;
    private static final float BOLT_DAMAGE = 7f, FINAL_DAMAGE = 18f;

    private static final EntityDataAccessor<Vector3f> STRIKE = SynchedEntityData.defineId(StormEyeEntity.class, EntityDataSerializers.VECTOR3);
    private static final EntityDataAccessor<Integer> STRIKE_N = SynchedEntityData.defineId(StormEyeEntity.class, EntityDataSerializers.INT);

    /** Cliente: raios caídos (ponto relativo, tick em que caiu). */
    public final List<Strike> strikes = new ArrayList<>();

    public record Strike(Vec3 at, int tick) {}

    private @Nullable UUID ownerId;

    public StormEyeEntity(EntityType<? extends StormEyeEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public StormEyeEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.STORM_EYE.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(STRIKE, new Vector3f());
        entityData.define(STRIKE_N, 0);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (key.equals(STRIKE_N) && level().isClientSide && entityData.get(STRIKE_N) > 0)
        {
            Vector3f v = entityData.get(STRIKE);
            strikes.add(new Strike(new Vec3(v.x, v.y, v.z), tickCount));
        }
    }

    private boolean foe(@Nullable Entity owner, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    private void strike(ServerLevel server, @Nullable Entity owner, Vec3 at)
    {
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(1.4, 2.5, 1.4), e -> foe(owner, e)))
        {
            e.hurt(damageSources().indirectMagic(this, owner), BOLT_DAMAGE);
            e.invulnerableTime = 0;
        }
        server.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y + 0.3, at.z, 25, 0.4, 0.3, 0.4, 0.35);
        server.sendParticles(SpellFx.shockwave(SpellElement.LIGHTNING, false, 1.6f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.LIGHTNING_BOLT_IMPACT, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.1f + random.nextFloat() * 0.3f);
        Vec3 rel = at.subtract(position());
        entityData.set(STRIKE, new Vector3f((float) rel.x, (float) rel.y, (float) rel.z));
        entityData.set(STRIKE_N, entityData.get(STRIKE_N) + 1);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            strikes.removeIf(s -> tickCount - s.tick() > 10);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount == 2 || tickCount == GATHER - 6)
            playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 2f, tickCount == 2 ? 0.6f : 0.9f);
        if (tickCount < GATHER && tickCount % 3 == 0)
            server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + HEIGHT, getZ(), 8, RADIUS * 0.5, 0.4, RADIUS * 0.5, 0.02);
        if (tickCount >= GATHER && tickCount <= STRIKES_END && (tickCount - GATHER) % EVERY == 0)
        {
            List<LivingEntity> foes = server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS, HEIGHT, RADIUS),
                    e -> foe(owner, e) && e.position().subtract(position()).horizontalDistance() <= RADIUS && e.getY() < getY() + HEIGHT);
            Vec3 at;
            if (!foes.isEmpty() && random.nextFloat() < 0.8f)
                at = foes.get(random.nextInt(foes.size())).position();
            else
            {
                double a = random.nextDouble() * Math.PI * 2, r = Math.sqrt(random.nextDouble()) * RADIUS;
                Vec3 top = position().add(Math.cos(a) * r, HEIGHT - 1, Math.sin(a) * r);
                at = level().clip(new ClipContext(top, top.add(0, -HEIGHT - 6, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, this)).getLocation();
            }
            strike(server, owner, at);
        }
        if (tickCount == FINAL - 20)
            playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 3f, 0.5f);
        if (tickCount == FINAL)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(FINAL_RADIUS, 4, FINAL_RADIUS), e -> foe(owner, e)))
            {
                double d = e.position().distanceTo(position());
                if (d > FINAL_RADIUS + 0.5)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), FINAL_DAMAGE * (float) (1 - 0.4 * d / FINAL_RADIUS));
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(1.0);
                e.push(push.x, 0.6, push.z);
                e.hurtMarked = true;
            }
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 0.5, getZ(), 150, 2.5, 1.5, 2.5, 0.6);
            server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 0.5, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHTNING, true, FINAL_RADIUS + 3), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.LIGHTNING, position().add(0, 0.5, 0), 2.2f);
            playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 4f, 0.7f);
            playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 3f, 0.6f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 0.8f);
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

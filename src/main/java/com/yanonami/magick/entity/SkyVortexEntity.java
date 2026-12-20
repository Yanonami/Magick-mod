package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Vórtice Celeste: um funil de vento se forma no ponto mirado ({@link #FORM}), puxa os inimigos em volta
 * ({@link #PULL}), prende os que chegam perto girando em órbita e sendo cortados ({@link #ORBIT}) e
 * explode em {@link #BURST}, arremessando todos para longe.
 */
public class SkyVortexEntity extends Entity
{
    public static final int FORM = 16, PULL = 16, ORBIT = 40, BURST = 104, LIFE = 124;
    public static final float PULL_RADIUS = 10f, CATCH_RADIUS = 4.5f;
    private static final float CUT_DAMAGE = 2.5f, BURST_DAMAGE = 14f;

    private @Nullable UUID ownerId;
    /** Presos em órbita: id -> ângulo inicial. */
    private final Map<Integer, Float> caught = new HashMap<>();

    public SkyVortexEntity(EntityType<? extends SkyVortexEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public SkyVortexEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.SKY_VORTEX.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
    }

    @Override
    protected void defineSynchedData() {}

    private boolean foe(@Nullable Entity owner, LivingEntity e)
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
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount % 10 == 0 && tickCount < BURST)
            playSound(SoundEvents.ELYTRA_FLYING, 1.5f, 0.6f + tickCount / (float) BURST * 0.6f);
        if (tickCount == 2)
            playSound(SoundEvents.WITHER_SHOOT, 0.8f, 1.8f);
        if (tickCount < BURST && tickCount % 2 == 0)
            server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.2, getZ(), 6, 3, 0.1, 3, 0.08);
        if (tickCount >= PULL && tickCount < BURST)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(PULL_RADIUS, 4, PULL_RADIUS), e -> foe(owner, e)))
            {
                Vec3 to = position().subtract(e.position());
                double d = to.horizontalDistance();
                if (d > PULL_RADIUS)
                    continue;
                if (tickCount >= ORBIT && d < CATCH_RADIUS && !caught.containsKey(e.getId()))
                    caught.put(e.getId(), (float) Math.atan2(-to.z, -to.x));
                if (caught.containsKey(e.getId()))
                    continue;
                Vec3 pull = to.multiply(1, 0, 1).normalize().scale(0.18 + 0.25 * (1 - d / PULL_RADIUS));
                // Puxão em espiral (um pouco de lado).
                Vec3 side = new Vec3(-to.z, 0, to.x).normalize().scale(0.12);
                e.setDeltaMovement(e.getDeltaMovement().scale(0.6).add(pull).add(side));
                e.hurtMarked = true;
            }
        }
        if (tickCount >= ORBIT && tickCount < BURST)
        {
            int t = tickCount - ORBIT;
            caught.entrySet().removeIf(en -> {
                Entity e = server.getEntity(en.getKey());
                if (!(e instanceof LivingEntity l) || !l.isAlive())
                    return true;
                float ang = en.getValue() + t * 0.32f;
                double r = 2.6 + Math.sin(t * 0.1 + en.getKey()) * 0.5, h = 0.6 + Math.min(3.0, t * 0.06) + Math.sin(t * 0.15 + en.getKey()) * 0.4;
                Vec3 goal = position().add(Math.cos(ang) * r, h, Math.sin(ang) * r);
                l.setDeltaMovement(goal.subtract(l.position()).scale(0.55));
                l.fallDistance = 0;
                l.hurtMarked = true;
                if (t % 8 == (en.getKey() & 7))
                {
                    l.hurt(damageSources().indirectMagic(this, owner), CUT_DAMAGE);
                    l.invulnerableTime = 0;
                    server.sendParticles(ParticleTypes.SWEEP_ATTACK, l.getX(), l.getY() + l.getBbHeight() * 0.5, l.getZ(), 1, 0, 0, 0, 0);
                    playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 0.7f, 1.4f);
                }
                return false;
            });
        }
        if (tickCount == BURST - 10)
            playSound(SoundEvents.WARDEN_SONIC_CHARGE, 1.5f, 1.6f);
        if (tickCount == BURST)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(7, 6, 7), e -> foe(owner, e)))
            {
                double d = e.position().distanceTo(position());
                if (d > 7.5)
                    continue;
                float k = caught.containsKey(e.getId()) ? 1f : (float) (1 - 0.5 * d / 7.5);
                e.hurt(damageSources().indirectMagic(this, owner), BURST_DAMAGE * k);
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(2.0 * k);
                e.setDeltaMovement(push.x, 0.9 * k, push.z);
                e.hurtMarked = true;
            }
            caught.clear();
            server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 1.5, getZ(), 120, 1.5, 1.5, 1.5, 0.6);
            server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 1.5, getZ(), 3, 1, 1, 1, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.AIR, true, 9f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.AIR, position().add(0, 1.5, 0), 2.2f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 1.3f);
            playSound(SoundEvents.WARDEN_SONIC_BOOM, 1.5f, 1.4f);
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

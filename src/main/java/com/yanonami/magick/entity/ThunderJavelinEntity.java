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
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * Lança do Trovão: voa reta e rápida; ao acertar algo crava no chão e vira um para-raios. Cravada, a
 * cada {@link #ARC_EVERY} ticks solta arcos em até 3 inimigos por perto; {@link #WARN} ticks antes do
 * fim uma marca aparece no chão e, em {@link #STAY}, um raio enorme cai do céu sobre ela.
 */
public class ThunderJavelinEntity extends Entity
{
    public static final int FLIGHT = 40, ARC_EVERY = 12, STAY = 76, WARN = 18, GONE = STAY + 12;
    public static final double SPEED = 2.1, ARC_RANGE = 7, STRIKE_RADIUS = 4.5;
    private static final float HIT_DAMAGE = 8f, ARC_DAMAGE = 4f, STRIKE_DAMAGE = 14f;

    private static final EntityDataAccessor<Integer> STUCK_AT = SynchedEntityData.defineId(ThunderJavelinEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ARC_AT = SynchedEntityData.defineId(ThunderJavelinEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<String> ARCS = SynchedEntityData.defineId(ThunderJavelinEntity.class, EntityDataSerializers.STRING);

    private @Nullable UUID ownerId;

    public ThunderJavelinEntity(EntityType<? extends ThunderJavelinEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public ThunderJavelinEntity(Level level, Player owner, Vec3 from, Vec3 dir)
    {
        this(ModEntities.THUNDER_JAVELIN.get(), level);
        ownerId = owner.getUUID();
        setPos(from);
        setDeltaMovement(dir.normalize().scale(SPEED));
        face(dir);
    }

    private void face(Vec3 d)
    {
        d = d.normalize();
        setYRot((float) Math.toDegrees(Math.atan2(-d.x, d.z)));
        setXRot((float) -Math.toDegrees(Math.asin(Math.max(-1, Math.min(1, d.y)))));
        yRotO = getYRot();
        xRotO = getXRot();
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(STUCK_AT, -1);
        entityData.define(ARC_AT, -100);
        entityData.define(ARCS, "");
    }

    /** Tick em que cravou (-1 = ainda voando). */
    public int stuckAt()
    {
        return entityData.get(STUCK_AT);
    }

    public int arcAt()
    {
        return entityData.get(ARC_AT);
    }

    /** Alvos do último arco, relativos à ponta de cima da lança. */
    public List<Vec3> arcs()
    {
        List<Vec3> out = new ArrayList<>();
        for (String s : entityData.get(ARCS).split(";"))
        {
            String[] c = s.split(",");
            if (c.length == 3)
                out.add(new Vec3(Double.parseDouble(c[0]), Double.parseDouble(c[1]), Double.parseDouble(c[2])));
        }
        return out;
    }

    /** Ponta de cima da lança cravada (o cabo sai do chão inclinado). */
    public Vec3 top()
    {
        return position().subtract(Vec3.directionFromRotation(getXRot(), getYRot()).scale(1.6));
    }

    private @Nullable Entity owner(ServerLevel server)
    {
        return ownerId != null ? server.getEntity(ownerId) : null;
    }

    private boolean foe(Entity owner, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    private void plant(Vec3 at)
    {
        setPos(at);
        setDeltaMovement(Vec3.ZERO);
        entityData.set(STUCK_AT, tickCount);
        playSound(SoundEvents.TRIDENT_HIT_GROUND, 1.2f, 0.7f);
        playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.8f, 1.6f);
    }

    @Override
    public void tick()
    {
        super.tick();
        int stuck = stuckAt();
        if (stuck < 0)
        {
            Vec3 v = getDeltaMovement(), from = position(), to = from.add(v);
            if (!level().isClientSide)
            {
                ServerLevel server = (ServerLevel) level();
                Entity owner = owner(server);
                HitResult hit = level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                if (hit.getType() != HitResult.Type.MISS)
                    to = hit.getLocation();
                EntityHitResult eh = ProjectileUtil.getEntityHitResult(level(), this, from, to, getBoundingBox().expandTowards(v).inflate(1),
                        e -> e instanceof LivingEntity l && foe(owner, l));
                if (eh != null)
                {
                    eh.getEntity().hurt(damageSources().indirectMagic(this, owner), HIT_DAMAGE);
                    Vec3 feet = eh.getEntity().position();
                    BlockHitResult down = level().clip(new ClipContext(feet.add(0, 0.5, 0), feet.add(0, -4, 0), ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.NONE, this));
                    face(new Vec3(v.x, -Math.abs(v.length()) * 0.8, v.z));
                    plant(down.getLocation());
                    return;
                }
                if (hit.getType() == HitResult.Type.BLOCK)
                {
                    if (Math.abs(v.normalize().y) < 0.35)
                        face(new Vec3(v.x, -v.horizontalDistance() * 0.7, v.z));                 // em parede: cai inclinada
                    plant(hit.getLocation());
                    return;
                }
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY(), getZ(), 3, 0.15, 0.15, 0.15, 0.05);
                if (tickCount > FLIGHT)
                {
                    discard();
                    return;
                }
            }
            setPos(to);
            return;
        }
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        int t = tickCount - stuck;
        Entity owner = owner(server);
        if (t > 0 && t < STAY - 4 && t % ARC_EVERY == 0)
        {
            Vec3 top = top();
            StringBuilder sb = new StringBuilder();
            int n = 0;
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(ARC_RANGE), e -> foe(owner, e)))
            {
                if (n >= 3 || e.position().distanceTo(position()) > ARC_RANGE)
                    continue;
                n++;
                Vec3 c = e.getBoundingBox().getCenter();
                e.hurt(damageSources().indirectMagic(this, owner), ARC_DAMAGE);
                e.invulnerableTime = 0;
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK, c.x, c.y, c.z, 10, 0.3, 0.4, 0.3, 0.2);
                Vec3 r = c.subtract(top);
                sb.append(String.format(Locale.ROOT, "%.2f,%.2f,%.2f;", r.x, r.y, r.z));
            }
            if (n == 0)
            {
                // Sem alvo: um arco curto para o chão ao lado.
                double a = random.nextDouble() * Math.PI * 2;
                Vec3 r = new Vec3(Math.cos(a) * 2.5, -top.y + getY(), Math.sin(a) * 2.5);
                sb.append(String.format(Locale.ROOT, "%.2f,%.2f,%.2f;", r.x, r.y, r.z));
            }
            entityData.set(ARCS, sb.toString());
            entityData.set(ARC_AT, tickCount);
            playSound(SoundEvents.BEACON_DEACTIVATE, 0.8f, 2f);
            playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.4f, 1.8f);
        }
        if (t == STAY - WARN)
            playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.5f, 1.4f);
        if (t == STAY)
        {
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(STRIKE_RADIUS, 3, STRIKE_RADIUS), e -> foe(owner, e)))
            {
                double d = e.position().distanceTo(position());
                if (d > STRIKE_RADIUS + 0.5)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), STRIKE_DAMAGE * (float) (1 - 0.4 * d / STRIKE_RADIUS));
                Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.8);
                e.push(push.x, 0.45, push.z);
                e.hurtMarked = true;
            }
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 0.5, getZ(), 80, 1.5, 1, 1.5, 0.5);
            server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 0.5, getZ(), 2, 0.4, 0.2, 0.4, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHTNING, true, (float) STRIKE_RADIUS + 2), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.LIGHTNING, position().add(0, 0.5, 0), 1.6f);
            playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 3f, 0.9f);
            playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 2f, 0.8f);
        }
        if (t > GONE)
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

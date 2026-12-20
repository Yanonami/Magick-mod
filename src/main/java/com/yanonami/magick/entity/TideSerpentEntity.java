package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Serpente das Marés: uma serpente d'água que sai da mão do jogador e voa ondulando, caçando um inimigo
 * de cada vez (o mais próximo ainda não mordido). Cada mordida fere, empurra e deixa lento; depois de
 * {@link #MAX_BITES} mordidas, ou do tempo, ela mergulha no chão numa onda que fere em volta.
 * O corpo é desenhado no cliente seguindo o rastro da cabeça ({@link #trail}).
 */
public class TideSerpentEntity extends Entity
{
    public static final int LIFE = 100, MAX_BITES = 6, TRAIL = 26;
    private static final double SPEED = 0.75, SEEK = 16;
    private static final float BITE = 7f, CRASH = 6f;

    private @Nullable UUID ownerId;
    private Vec3 heading = new Vec3(0, 0, 1);
    private final Map<Integer, Integer> bitten = new HashMap<>();
    private int bites;

    /** Cliente: posições passadas da cabeça, da mais nova para a mais velha. */
    public final List<Vec3> trail = new ArrayList<>();

    public TideSerpentEntity(EntityType<? extends TideSerpentEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public TideSerpentEntity(Level level, Player owner, Vec3 at, Vec3 dir)
    {
        this(ModEntities.TIDE_SERPENT.get(), level);
        ownerId = owner.getUUID();
        heading = dir.normalize();
        setPos(at);
        face();
    }

    @Override
    protected void defineSynchedData() {}

    private @Nullable Entity owner()
    {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    private boolean canHurt(LivingEntity e)
    {
        Entity owner = owner();
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                && !(e instanceof Player p && p.isCreative());
    }

    private void face()
    {
        setYRot((float) Math.toDegrees(Math.atan2(heading.x, heading.z)));
        setXRot((float) Math.toDegrees(Math.atan2(heading.y, heading.horizontalDistance())));
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            trail.add(0, position());
            while (trail.size() > TRAIL)
                trail.remove(trail.size() - 1);
            if (random.nextInt(2) == 0)
                level().addParticle(ParticleTypes.FALLING_WATER, getX() + (random.nextDouble() - 0.5) * 0.6, getY(),
                        getZ() + (random.nextDouble() - 0.5) * 0.6, 0, 0, 0);
            if (random.nextInt(3) == 0)
                level().addParticle(SpellFx.mote(SpellElement.WATER, 1f), getX(), getY(), getZ(), 0, 0.02, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE || bites >= MAX_BITES || owner() == null && tickCount > 2)
        {
            crash(server);
            return;
        }

        // Caça: o inimigo mais próximo que ela não mordeu há pouco.
        LivingEntity target = null;
        double best = SEEK * SEEK;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(SEEK), this::canHurt))
        {
            Integer last = bitten.get(e.getId());
            if (last != null && tickCount - last < 25)
                continue;
            double d = e.distanceToSqr(this);
            if (d < best)
            {
                best = d;
                target = e;
            }
        }
        Vec3 want;
        if (target != null)
            want = target.getBoundingBox().getCenter().subtract(position()).normalize();
        else
        {
            // Sem alvo: segue em frente, ondulando, sem descer até o chão.
            Vec3 side = heading.cross(new Vec3(0, 1, 0));
            if (side.lengthSqr() < 1e-4)
                side = new Vec3(1, 0, 0);
            want = heading.add(side.normalize().scale(Math.sin(tickCount * 0.25) * 0.5)).add(0, Math.sin(tickCount * 0.17) * 0.25, 0).normalize();
        }
        heading = heading.lerp(want, target != null ? 0.22 : 0.15).normalize();
        // Ondulação: um pequeno balanço lateral sempre, para parecer que nada no ar.
        Vec3 side = heading.cross(new Vec3(0, 1, 0));
        Vec3 sway = side.lengthSqr() < 1e-4 ? Vec3.ZERO : side.normalize().scale(Math.sin(tickCount * 0.6) * 0.12);
        setPos(position().add(heading.scale(SPEED)).add(sway));
        face();

        // Mordidas.
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.9), this::canHurt))
        {
            Integer last = bitten.get(e.getId());
            if (last != null && tickCount - last < 25)
                continue;
            bitten.put(e.getId(), tickCount);
            bites++;
            e.hurt(damageSources().indirectMagic(this, owner()), BITE);
            Vec3 push = heading.multiply(1, 0, 1).normalize().scale(0.8);
            e.push(push.x, 0.35, push.z);
            e.hurtMarked = true;
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
            Vec3 at = e.getBoundingBox().getCenter();
            server.sendParticles(ParticleTypes.SPLASH, at.x, at.y, at.z, 30, 0.4, 0.4, 0.4, 0.2);
            server.sendParticles(SpellFx.shockwave(SpellElement.WATER, false, 1.4f), at.x, at.y, at.z, 1, 0, 0, 0, 0);
            playSound(SoundEvents.PLAYER_SPLASH_HIGH_SPEED, 0.9f, 1.3f);
            playSound(SoundEvents.DROWNED_SHOOT, 0.8f, 0.8f);
        }
        if (tickCount % 10 == 0)
            playSound(SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, 0.8f, 1.2f);
    }

    /** Fim: mergulha numa onda que fere e empurra em volta. */
    private void crash(ServerLevel server)
    {
        Vec3 c = position();
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3.5), this::canHurt))
        {
            e.hurt(damageSources().indirectMagic(this, owner()), CRASH);
            Vec3 push = e.position().subtract(c).multiply(1, 0, 1).normalize().scale(0.7);
            e.push(push.x, 0.3, push.z);
            e.hurtMarked = true;
        }
        server.sendParticles(SpellFx.shockwave(SpellElement.WATER, true, 4f), c.x, c.y, c.z, 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.SPLASH, c.x, c.y, c.z, 120, 1.5, 0.6, 1.5, 0.3);
        server.sendParticles(ParticleTypes.FALLING_WATER, c.x, c.y + 1.5, c.z, 60, 1.6, 0.6, 1.6, 0);
        server.sendParticles(ParticleTypes.BUBBLE_POP, c.x, c.y, c.z, 40, 1.2, 0.6, 1.2, 0.05);
        SpellFx.impact(server, SpellElement.WATER, c, 1.6f);
        playSound(SoundEvents.GENERIC_SPLASH, 1.5f, 0.6f);
        playSound(SoundEvents.PLAYER_SPLASH_HIGH_SPEED, 1.5f, 0.7f);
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

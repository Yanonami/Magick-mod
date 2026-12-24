package com.yanonami.magick.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;
import java.util.List;

/**
 * Base dos mobs da segunda leva: ações com animação (eventos 80..87, vistos no cliente por {@link #anim}), quem
 * os golpes em área atingem ({@link #foes}) e, para os que voam, o voo pairando ({@link #flyToward}).
 */
public abstract class MagickBeast extends PathfinderMob
{
    private static final byte ANIM_BASE = 80;
    private final int[] animStart = new int[8];

    protected MagickBeast(EntityType<? extends MagickBeast> type, Level level)
    {
        super(type, level);
        Arrays.fill(animStart, Integer.MIN_VALUE / 2);
    }

    /** Regra de nascimento dos hostis (como a dos monstros: no escuro e fora do Pacífico). */
    public static <T extends MagickBeast> boolean checkDarkSpawn(EntityType<T> type, net.minecraft.world.level.ServerLevelAccessor level,
            net.minecraft.world.entity.MobSpawnType reason, net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random)
    {
        return level.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                && (reason == net.minecraft.world.entity.MobSpawnType.SPAWNER || reason == net.minecraft.world.entity.MobSpawnType.SPAWN_EGG
                    || net.minecraft.world.entity.monster.Monster.isDarkEnoughToSpawn(level, pos, random))
                && checkMobSpawnRules(type, level, reason, pos, random);
    }

    /** Os hostis somem no Pacífico, como os monstros. */
    @Override
    public void checkDespawn()
    {
        if (this instanceof net.minecraft.world.entity.monster.Enemy && level().getDifficulty() == net.minecraft.world.Difficulty.PEACEFUL)
            discard();
        else
            super.checkDespawn();
    }

    /** Começa a animação "id" (0..7) em todos os clientes. */
    protected void act(int id)
    {
        level().broadcastEntityEvent(this, (byte) (ANIM_BASE + id));
    }

    /** Progresso (0..1) da animação "id", que dura "length" ticks, ou 0 se não está tocando. */
    public float anim(int id, float age, float length)
    {
        float t = (age - animStart[id]) / length;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id >= ANIM_BASE && id < ANIM_BASE + animStart.length)
            animStart[id - ANIM_BASE] = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Quem um golpe em área atinge: o alvo, quem o feriu e jogadores (fora do criativo), nunca os da mesma espécie. */
    protected List<LivingEntity> foes(Vec3 at, double radius)
    {
        return level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().move(at.subtract(position())).inflate(radius),
                e -> e != this && e.isAlive() && e.getType() != getType() && e.distanceToSqr(at) < radius * radius
                        && (e == getTarget() || e == getLastHurtByMob()
                        || e instanceof Player p && !p.isCreative() && !p.isSpectator() && getTarget() instanceof Player));
    }

    protected List<LivingEntity> foes(double radius)
    {
        return foes(position(), radius);
    }

    /** Para os que voam: acelera até "goal" (sem gravidade) e vira o corpo para onde vai. */
    protected void flyToward(Vec3 goal, double speed)
    {
        Vec3 to = goal.subtract(position());
        Vec3 v = getDeltaMovement().scale(0.9).add(to.normalize().scale(Math.min(speed, to.length()) * 0.12));
        setDeltaMovement(v);
        if (v.horizontalDistanceSqr() > 0.0004)
        {
            float yaw = (float) (Math.atan2(v.z, v.x) * 180 / Math.PI) - 90f;
            setYRot(yaw);
            yBodyRot = yaw;
        }
    }

    /** Altura do chão abaixo de "pos" (o primeiro bloco sólido até 24 blocos para baixo). */
    protected double groundBelow(Vec3 pos)
    {
        net.minecraft.core.BlockPos.MutableBlockPos p = net.minecraft.core.BlockPos.containing(pos).mutable();
        for (int i = 0; i < 24 && p.getY() > level().getMinBuildHeight(); i++, p.move(0, -1, 0))
            if (!level().getBlockState(p).getCollisionShape(level(), p).isEmpty())
                return p.getY() + 1;
        return pos.y - 24;
    }
}

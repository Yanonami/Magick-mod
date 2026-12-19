package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Ceifador de Pernas-de-Pau (Ar): espantalho altíssimo que anda a passos largos sobre pernas de pau
 * pelos campos à noite. A foice alcança longe e acerta todos na frente; uma rajada da foice joga
 * quem estiver no caminho para trás e para o alto; cercado, gira a foice num redemoinho que corta
 * e empurra tudo em volta. Não sofre dano de queda.
 */
public class StiltReaperEntity extends Monster
{
    private static final byte GUST_EVENT = 60, WHIRL_EVENT = 61;
    public static final int WHIRL_TICKS = 30;
    private int gustCooldown = 80, whirlCooldown = 120, whirlLeft;
    private int gustStart = Integer.MIN_VALUE / 2, whirlStart = Integer.MIN_VALUE / 2;

    public StiltReaperEntity(EntityType<? extends StiltReaperEntity> type, Level level)
    {
        super(type, level);
        xpReward = 12;
        setMaxUpStep(1.5f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 50)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.ATTACK_KNOCKBACK, 0.8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        // A foice alcança bem mais longe que um braço.
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true)
        {
            @Override
            protected double getAttackReachSqr(LivingEntity target)
            {
                return 3.6 * 3.6 + target.getBbWidth();
            }
        });
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 16f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (whirlAnim(tickCount) > 0f)
                for (int i = 0; i < 3; i++)
                {
                    double a = random.nextDouble() * Math.PI * 2;
                    level().addParticle(SpellFx.mote(SpellElement.AIR, 1f), getX() + Math.cos(a) * 3, getY() + 1 + random.nextDouble() * 1.5,
                            getZ() + Math.sin(a) * 3, -Math.sin(a) * 0.3, 0.05, Math.cos(a) * 0.3);
                }
            return;
        }
        if (gustCooldown > 0)
            gustCooldown--;
        if (whirlCooldown > 0)
            whirlCooldown--;
        if (whirlLeft > 0)
        {
            whirlLeft--;
            getNavigation().stop();
            if (whirlLeft % 5 == 0)
                whirlHit();
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive())
            return;
        int near = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(4),
                e -> e != this && e.isAlive() && (e == target || e.getLastHurtByMob() == this || e instanceof Player)).size();
        double d = distanceTo(target);
        if (whirlCooldown == 0 && (near >= 2 || d < 3.5 && random.nextInt(40) == 0))
        {
            whirlCooldown = 260 + random.nextInt(80);
            whirlLeft = WHIRL_TICKS;
            level().broadcastEntityEvent(this, WHIRL_EVENT);
            playSound(SoundEvents.ELYTRA_FLYING, 1.2f, 1.4f);
        }
        else if (gustCooldown == 0 && d > 3 && d < 14 && hasLineOfSight(target))
        {
            gustCooldown = 120 + random.nextInt(60);
            gust(target);
        }
    }

    /** Rajada da foice: cone de vento que joga para trás e para o alto. */
    private void gust(LivingEntity target)
    {
        level().broadcastEntityEvent(this, GUST_EVENT);
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.5f, 0.6f);
        playSound(SoundEvents.PHANTOM_FLAP, 1.5f, 0.7f);
        Vec3 dir = target.position().subtract(position()).multiply(1, 0, 1).normalize();
        Vec3 from = position().add(0, 1.5, 0);
        if (level() instanceof ServerLevel server)
            for (int i = 0; i < 24; i++)
            {
                double s = 1 + random.nextDouble() * 9;
                Vec3 p = from.add(dir.scale(s)).add((random.nextDouble() - 0.5) * s * 0.6, (random.nextDouble() - 0.5) * 1.2, (random.nextDouble() - 0.5) * s * 0.6);
                server.sendParticles(SpellFx.mote(SpellElement.AIR, 1.2f), p.x, p.y, p.z, 0, dir.x, 0.05, dir.z, 0.6);
            }
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(11),
                e -> e != this && !(e instanceof StiltReaperEntity) && e.isAlive()))
        {
            Vec3 to = e.position().subtract(position()).multiply(1, 0, 1);
            double dist = to.length();
            if (dist > 11 || dist < 0.1 || to.normalize().dot(dir) < 0.75)
                continue;
            e.hurt(damageSources().mobAttack(this), 3f);
            e.setDeltaMovement(e.getDeltaMovement().add(dir.x * 1.4, 0.85, dir.z * 1.4));
            e.hurtMarked = true;
        }
    }

    /** Redemoinho: corta e empurra para fora todos em volta. */
    private void whirlHit()
    {
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.2f, 0.9f + random.nextFloat() * 0.3f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1.2, getZ(), 4, 1.8, 0.4, 1.8, 0);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3.5, 1, 3.5),
                e -> e != this && !(e instanceof StiltReaperEntity) && e.isAlive()))
        {
            e.hurt(damageSources().mobAttack(this), 4f);
            Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 0.6, 0.3, out.z * 0.6));
            e.hurtMarked = true;
        }
    }

    /** A foice corta tudo num arco na frente. */
    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (!hit)
            return false;
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.2f, 0.7f);
        Vec3 look = getLookAngle().multiply(1, 0, 1).normalize();
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3.5, 1, 3.5),
                e -> e != this && e != target && !(e instanceof StiltReaperEntity) && e.isAlive()))
        {
            Vec3 to = e.position().subtract(position()).multiply(1, 0, 1);
            if (to.lengthSqr() > 0.01 && to.normalize().dot(look) > 0.3)
                e.hurt(damageSources().mobAttack(this), 4f);
        }
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.SWEEP_ATTACK, getX() + look.x * 2.2, getY() + 1.2, getZ() + look.z * 2.2, 1, 0, 0, 0, 0);
        return true;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == GUST_EVENT)
            gustStart = tickCount;
        else if (id == WHIRL_EVENT)
            whirlStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) da rajada da foice, ou 0. */
    public float gustAnim(float age)
    {
        float t = (age - gustStart) / 16f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do redemoinho, ou 0. */
    public float whirlAnim(float age)
    {
        float t = (age - whirlStart) / WHIRL_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.SCAFFOLDING_STEP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.WOOD_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WOOD_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.WOOD_STEP, 1f, 0.6f + Mth.sin(tickCount) * 0.05f);
    }

    @Override
    public float getVoicePitch()
    {
        return 0.5f;
    }
}

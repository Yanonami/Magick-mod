package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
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
 * Penitente das Lâminas (Gravidade): vulto vendado de manto que flutua rente ao chão, com as mãos
 * amarradas e oito espadas girando em volta. Corta com as espadas que orbitam (o golpe pesa:
 * Lentidão forte), arremessa espadas de longe e faz chover lâminas sobre o alvo: as espadas sobem,
 * marcam o lugar e despencam pela gravidade. Não sofre dano de queda.
 */
public class BladePenitentEntity extends Monster
{
    private static final byte FLING_EVENT = 60, RAIN_EVENT = 61;
    public static final int RAIN_TICKS = 34;
    private int flingCooldown = 40, rainCooldown = 120, rainLeft;
    private Vec3 rainAt = Vec3.ZERO;
    private int flingStart = Integer.MIN_VALUE / 2, rainStart = Integer.MIN_VALUE / 2;

    public BladePenitentEntity(EntityType<? extends BladePenitentEntity> type, Level level)
    {
        super(type, level);
        xpReward = 12;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 45)
                .add(Attributes.ARMOR, 3)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12f));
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
            if (random.nextInt(4) == 0)
                level().addParticle(SpellFx.mote(SpellElement.GRAVITY, 0.7f), getRandomX(0.6), getY() + 0.05, getRandomZ(0.6), 0, 0.01, 0);
            return;
        }
        if (flingCooldown > 0)
            flingCooldown--;
        if (rainCooldown > 0)
            rainCooldown--;
        if (rainLeft > 0)
        {
            rainLeft--;
            rainTick();
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (rainCooldown == 0 && rainLeft == 0 && d < 20)
        {
            rainCooldown = 200 + random.nextInt(80);
            rainLeft = RAIN_TICKS;
            rainAt = target.position();
            level().broadcastEntityEvent(this, RAIN_EVENT);
            playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 1.5f, 0.6f);
        }
        else if (flingCooldown == 0 && d > 4 && d < 20)
        {
            flingCooldown = 45 + random.nextInt(25);
            level().broadcastEntityEvent(this, FLING_EVENT);
            FlyingBladeEntity blade = new FlyingBladeEntity(level(), this);
            blade.setPos(getX(), getY() + 1.6, getZ());
            Vec3 to = target.getEyePosition().subtract(blade.position());
            blade.shoot(to.x, to.y, to.z, 1.5f, 2f);
            level().addFreshEntity(blade);
            playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 1.3f);
        }
    }

    /** Chuva de lâminas: marca o chão e, no fim, as espadas despencam no lugar. */
    private void rainTick()
    {
        if (!(level() instanceof ServerLevel server))
            return;
        // Marca no chão (o alvo tem um instante para sair).
        for (int i = 0; i < 3; i++)
        {
            double a = random.nextDouble() * Math.PI * 2;
            server.sendParticles(SpellFx.spark(SpellElement.GRAVITY, false, 0.8f),
                    rainAt.x + Math.cos(a) * 2.5, rainAt.y + 0.1, rainAt.z + Math.sin(a) * 2.5, 1, 0, 0, 0, 0);
        }
        if (rainLeft < 12)
            server.sendParticles(ParticleTypes.CRIT, rainAt.x, rainAt.y + 5, rainAt.z, 6, 1.4, 0.5, 1.4, 0);
        if (rainLeft == 0)
        {
            server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, false, 2.5f), rainAt.x, rainAt.y + 0.1, rainAt.z, 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.SWEEP_ATTACK, rainAt.x, rainAt.y + 0.5, rainAt.z, 8, 1.4, 0.3, 1.4, 0);
            server.playSound(null, rainAt.x, rainAt.y, rainAt.z, SoundEvents.TRIDENT_HIT_GROUND, getSoundSource(), 2f, 0.7f);
            server.playSound(null, rainAt.x, rainAt.y, rainAt.z, SoundEvents.ANVIL_LAND, getSoundSource(), 0.6f, 1.4f);
            for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class,
                    new net.minecraft.world.phys.AABB(rainAt, rainAt).inflate(2.5, 2, 2.5),
                    e -> !(e instanceof BladePenitentEntity) && e.isAlive()))
            {
                victim.hurt(damageSources().mobAttack(this), 8f);
                victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2), this);
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
        {
            // Golpe pesado: a gravidade prende o alvo no chão.
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 3), this);
            victim.setDeltaMovement(victim.getDeltaMovement().multiply(1, 0, 1).add(0, -0.4, 0));
            victim.hurtMarked = true;
            playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 0.8f);
            if (level() instanceof ServerLevel server)
                server.sendParticles(ParticleTypes.SWEEP_ATTACK, target.getX(), target.getY() + 1, target.getZ(), 2, 0.3, 0.2, 0.3, 0);
        }
        return hit;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == FLING_EVENT)
            flingStart = tickCount;
        else if (id == RAIN_EVENT)
            rainStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do arremesso de espada, ou 0. */
    public float flingAnim(float age)
    {
        float t = (age - flingStart) / 12f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) da chuva de lâminas, ou 0. */
    public float rainAnim(float age)
    {
        float t = (age - rainStart) / RAIN_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.SOUL_ESCAPE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.SKELETON_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.SKELETON_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        // Flutua: não faz barulho de passos.
    }

    @Override
    public float getVoicePitch()
    {
        return 0.6f;
    }
}

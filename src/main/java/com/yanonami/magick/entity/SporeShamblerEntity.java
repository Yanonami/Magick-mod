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
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Cogumelo Errante (Natureza): um cogumelo andante de chapéu enorme com pintas que brilham. Lento e forte; de perto
 * sacode o chapéu e solta uma nuvem de esporos (veneno e enjoo); ao morrer, estoura numa última nuvem.
 */
public class SporeShamblerEntity extends MagickBeast implements Enemy
{
    public static final int SPORES = 0, SPORES_TICKS = 30;
    private int sporeCooldown = 60, sporeLeft;

    public SporeShamblerEntity(EntityType<? extends SporeShamblerEntity> type, Level level)
    {
        super(type, level);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3)
                .add(Attributes.MOVEMENT_SPEED, 0.22)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, false));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(8) == 0)
                level().addParticle(ParticleTypes.SPORE_BLOSSOM_AIR, getRandomX(0.8), getY() + 1.6, getRandomZ(0.8), 0, -0.01, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        sporeCooldown = Math.max(0, sporeCooldown - 1);
        if (sporeLeft > 0)
        {
            sporeLeft--;
            if (sporeLeft % 5 == 0)
                spores(server, 3.5, false);
            return;
        }
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && sporeCooldown == 0 && distanceTo(t) < 4)
        {
            sporeCooldown = 140 + random.nextInt(40);
            sporeLeft = SPORES_TICKS;
            act(SPORES);
            playSound(SoundEvents.MOSS_CARPET_BREAK, 1.5f, 0.6f);
            playSound(SoundEvents.PUFFER_FISH_BLOW_UP, 1f, 0.6f);
        }
    }

    private void spores(ServerLevel server, double radius, boolean strong)
    {
        server.sendParticles(ParticleTypes.SPORE_BLOSSOM_AIR, getX(), getY() + 1.5, getZ(), 40, radius * 0.5, 0.8, radius * 0.5, 0.02);
        server.sendParticles(SpellFx.mote(SpellElement.NATURE, 1f), getX(), getY() + 1.2, getZ(), 12, radius * 0.5, 0.6, radius * 0.5, 0.02);
        for (LivingEntity e : foes(radius))
        {
            e.addEffect(new MobEffectInstance(MobEffects.POISON, strong ? 120 : 60, 0), this);
            e.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 120, 0), this);
        }
    }

    @Override
    public void die(DamageSource source)
    {
        super.die(source);
        if (level() instanceof ServerLevel server)
        {
            playSound(SoundEvents.PUFFER_FISH_BLOW_OUT, 1.5f, 0.5f);
            spores(server, 4, true);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
            victim.addEffect(new MobEffectInstance(MobEffects.POISON, 40), this);
        return hit;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.MOSS_STEP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.FUNGUS_BREAK;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.SHROOMLIGHT_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.MOSS_STEP, 0.4f, 0.7f);
    }
}

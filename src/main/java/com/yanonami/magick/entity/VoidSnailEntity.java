package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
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
import net.minecraft.world.phys.Vec3;

/** Caracol do Vazio (Gravidade): lento; a concha é um pequeno buraco negro que puxa tudo para perto e depois esmaga no chão. */
public class VoidSnailEntity extends MagickBeast implements Enemy
{
    public static final int PULL = 0, PULL_TICKS = 40;
    private int pullCooldown = 60, pulling;

    public VoidSnailEntity(EntityType<? extends VoidSnailEntity> type, Level level)
    {
        super(type, level);
        xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes().add(Attributes.MAX_HEALTH, 34).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.ARMOR, 6)
                .add(Attributes.MOVEMENT_SPEED, 0.14).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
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
                level().addParticle(ParticleTypes.REVERSE_PORTAL, getRandomX(1), getY() + 1, getRandomZ(1), 0, 0, 0);
            return;
        }
        ServerLevel server = (ServerLevel) level();
        pullCooldown = Math.max(0, pullCooldown - 1);
        if (pulling > 0)
        {
            pulling--;
            Vec3 c = position().add(0, 0.8, 0);
            for (LivingEntity e : foes(10))
            {
                Vec3 way = c.subtract(e.position());
                if (way.length() > 1.5)
                {
                    e.setDeltaMovement(e.getDeltaMovement().scale(0.7).add(way.normalize().scale(0.12)));
                    e.hurtMarked = true;
                }
            }
            if (tickCount % 3 == 0)
                server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 1f), getX(), getY() + 1, getZ(), 6, 3, 1, 3, -0.2);
            if (pulling == 0)
            {
                // O esmagamento: quem está perto é jogado contra o chão.
                for (LivingEntity e : foes(3.2))
                {
                    e.hurt(damageSources().mobAttack(this), 8f);
                    e.setDeltaMovement(0, -1.5, 0);
                    e.hurtMarked = true;
                    e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 3), this);
                }
                server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, 2f), getX(), getY() + 0.2, getZ(), 1, 0, 0, 0, 0);
                playSound(SoundEvents.WARDEN_SONIC_BOOM, 1f, 1.6f);
            }
            return;
        }
        LivingEntity t = getTarget();
        if (t != null && t.isAlive() && pullCooldown == 0 && distanceTo(t) < 9 && distanceTo(t) > 2)
        {
            pullCooldown = 160 + random.nextInt(60);
            pulling = PULL_TICKS;
            act(PULL);
            playSound(SoundEvents.PORTAL_TRIGGER, 0.8f, 1.5f);
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.SLIME_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.SLIME_DEATH; }
}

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
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Cervo Solar (Luz): cervo branco de chifres de ouro que brilham, com um halo entre eles. Arisco: foge de quem chega
 * correndo, mas segue quem traz uma cenoura dourada. Cura os animais por perto. Ferido, solta um clarão que cega
 * (e queima os mortos-vivos) e foge.
 */
public class SunStagEntity extends MagickBeast
{
    public static final int FLASH = 0, FLASH_TICKS = 16;
    private int flashCooldown, blessCooldown = 100;

    public SunStagEntity(EntityType<? extends SunStagEntity> type, Level level)
    {
        super(type, level);
        xpReward = 5;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.6));
        goalSelector.addGoal(2, new TemptGoal(this, 1.0, Ingredient.of(Items.GOLDEN_CARROT, Items.GOLDEN_APPLE), false));
        goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Player.class, 8f, 1.2, 1.5, p -> p.isSprinting()));
        goalSelector.addGoal(3, new AvoidEntityGoal<>(this, net.minecraft.world.entity.monster.Monster.class, 8f, 1.2, 1.5));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        boolean hit = super.hurt(source, amount);
        if (hit && flashCooldown == 0 && level() instanceof ServerLevel server)
        {
            flashCooldown = 160;
            act(FLASH);
            playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 2f, 1.6f);
            playSound(SoundEvents.BEACON_ACTIVATE, 1f, 1.8f);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 2f), getX(), getY() + 1.5, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 1.8, getZ(), 40, 0.5, 0.5, 0.5, 0.25);
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(6),
                    e -> e != this && e.isAlive() && (e == source.getEntity() || e instanceof Enemy)))
            {
                e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60), this);
                if (e.getMobType() == MobType.UNDEAD)
                {
                    e.setSecondsOnFire(4);
                    e.hurt(damageSources().indirectMagic(this, this), 4f);
                }
            }
        }
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(6) == 0)
                level().addParticle(ParticleTypes.END_ROD, getRandomX(0.5), getY() + 2.2, getRandomZ(0.5), 0, 0.01, 0);
            return;
        }
        flashCooldown = Math.max(0, flashCooldown - 1);
        if (--blessCooldown <= 0)
        {
            blessCooldown = 100;
            for (Animal a : level().getEntitiesOfClass(Animal.class, getBoundingBox().inflate(8), a -> a.getHealth() < a.getMaxHealth()))
            {
                a.heal(2f);
                ((ServerLevel) level()).sendParticles(ParticleTypes.HAPPY_VILLAGER, a.getX(), a.getY() + 1, a.getZ(), 4, 0.3, 0.3, 0.3, 0);
            }
        }
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.AMETHYST_BLOCK_CHIME;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.HORSE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.HORSE_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.HORSE_STEP, 0.2f, 1.4f);
    }

    @Override
    public float getVoicePitch()
    {
        return 1.4f;
    }
}

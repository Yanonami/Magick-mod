package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Tartaruga Geodo (Terra): o casco é um geodo rachado, com cristais por dentro. Pacífica e lenta; ferida, se fecha
 * no casco (quase não sente golpes) e, ao sair, explode em lascas de cristal. Morde quem insistir.
 */
public class GeodeTortoiseEntity extends MagickBeast
{
    public static final int HIDE = 0, BURST = 1, HIDE_TICKS = 60, BURST_TICKS = 12;
    private int hideLeft, hideCooldown;

    public GeodeTortoiseEntity(EntityType<? extends GeodeTortoiseEntity> type, Level level)
    {
        super(type, level);
        xpReward = 5;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
                .add(Attributes.MOVEMENT_SPEED, 0.16);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    public boolean hiding()
    {
        return hideLeft > 0;
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        if (!level().isClientSide && hideLeft == 0 && hideCooldown == 0 && amount > 0 && !source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY))
        {
            hideLeft = HIDE_TICKS;
            hideCooldown = 200;
            act(HIDE);
            playSound(SoundEvents.SHULKER_CLOSE, 1.2f, 0.6f);
        }
        return super.hurt(source, hiding() ? amount * 0.2f : amount);
    }

    @Override
    public boolean isImmobile()
    {
        return super.isImmobile() || hiding();
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
            return;
        if (hideCooldown > 0)
            hideCooldown--;
        if (hideLeft > 0 && --hideLeft == 0)
            burst((ServerLevel) level());
    }

    /** Sai do casco explodindo em lascas de cristal. */
    private void burst(ServerLevel server)
    {
        act(BURST);
        playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 0.8f);
        playSound(SoundEvents.SHULKER_OPEN, 1.2f, 0.6f);
        Vec3 c = position().add(0, 0.8, 0);
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.AMETHYST_BLOCK.defaultBlockState()), c.x, c.y, c.z, 40, 0.6, 0.4, 0.6, 0.3);
        server.sendParticles(SpellFx.spark(SpellElement.EARTH, true, 0.8f), c.x, c.y, c.z, 20, 1, 0.5, 1, 0.1);
        for (LivingEntity e : foes(3.5))
        {
            e.hurt(damageSources().mobAttack(this), 6f);
            Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(push.x * 0.8, 0.35, push.z * 0.8));
            e.hurtMarked = true;
        }
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.TURTLE_AMBIENT_LAND;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return hiding() ? SoundEvents.STONE_HIT : SoundEvents.TURTLE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.TURTLE_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.STONE_STEP, 0.3f, 0.6f);
    }
}

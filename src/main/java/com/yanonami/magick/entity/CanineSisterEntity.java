package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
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
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Irmã Canina (Luz): cachorrinha de hábito e véu que perambula pelos campos tocando seu sininho.
 * Pacífica com os vivos: caça mortos-vivos por perto e, quando alguém ou um aldeão está ferido,
 * toca o sino para curar (Regeneração). Em combate, o sino sagrado queima os mortos-vivos em volta
 * e cega quem a atacou; morde com vontade. Dando um osso a ela, ela abençoa o jogador.
 */
public class CanineSisterEntity extends PathfinderMob
{
    private static final byte BELL_EVENT = 60, BLESS_EVENT = 61;
    private int bellCooldown = 60, healCooldown, blessCooldown;
    private int bellStart = Integer.MIN_VALUE / 2, blessStart = Integer.MIN_VALUE / 2;

    public CanineSisterEntity(EntityType<? extends CanineSisterEntity> type, Level level)
    {
        super(type, level);
        xpReward = 5;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Monster.class, 10, true, false,
                m -> m.getMobType() == MobType.UNDEAD));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (bellAnim(tickCount) > 0f && random.nextInt(2) == 0)
                level().addParticle(SpellFx.spark(SpellElement.LIGHT, random.nextBoolean(), 1f), getRandomX(2), getY() + random.nextDouble() * 2, getRandomZ(2), 0, 0.05, 0);
            return;
        }
        if (bellCooldown > 0)
            bellCooldown--;
        if (healCooldown > 0)
            healCooldown--;
        if (blessCooldown > 0)
            blessCooldown--;
        LivingEntity target = getTarget();
        if (target != null && target.isAlive() && bellCooldown == 0 && distanceTo(target) < 8)
        {
            bellCooldown = 120 + random.nextInt(40);
            holyBell(target);
        }
        else if (target == null && healCooldown == 0 && tickCount % 20 == 0)
        {
            var wounded = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(8),
                    e -> (e instanceof Player || e instanceof AbstractVillager || e instanceof CanineSisterEntity)
                            && e.isAlive() && e.getHealth() < e.getMaxHealth() * 0.6f);
            if (!wounded.isEmpty())
            {
                healCooldown = 400;
                level().broadcastEntityEvent(this, BELL_EVENT);
                playSound(SoundEvents.BELL_BLOCK, 1.2f, 1.6f);
                for (LivingEntity w : wounded)
                {
                    w.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0), this);
                    if (level() instanceof ServerLevel server)
                        server.sendParticles(ParticleTypes.HEART, w.getX(), w.getY() + w.getBbHeight() + 0.3, w.getZ(), 3, 0.3, 0.1, 0.3, 0);
                }
            }
        }
    }

    /** Sino sagrado: queima os mortos-vivos em volta e cega quem ela enfrenta. */
    private void holyBell(LivingEntity target)
    {
        level().broadcastEntityEvent(this, BELL_EVENT);
        playSound(SoundEvents.BELL_BLOCK, 1.6f, 1.2f);
        playSound(SoundEvents.BELL_RESONATE, 1f, 1.4f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, 3f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(7), LivingEntity::isAlive))
        {
            if (e.getMobType() == MobType.UNDEAD)
            {
                e.hurt(damageSources().magic(), 6f);
                e.setSecondsOnFire(4);
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), this);
            }
            else if (e == target)
                e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0), this);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand)
    {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(Items.BONE) || getTarget() != null)
            return super.mobInteract(player, hand);
        if (level().isClientSide)
            return InteractionResult.SUCCESS;
        if (blessCooldown > 0)
        {
            playSound(SoundEvents.WOLF_WHINE, 1f, 1.4f);
            return InteractionResult.CONSUME;
        }
        if (!player.getAbilities().instabuild)
            held.shrink(1);
        blessCooldown = 1200;
        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1), this);
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1200, 0), this);
        level().broadcastEntityEvent(this, BLESS_EVENT);
        playSound(SoundEvents.WOLF_AMBIENT, 1f, 1.5f);
        playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.2f);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(ParticleTypes.HEART, getX(), getY() + 2, getZ(), 5, 0.4, 0.2, 0.4, 0);
            server.sendParticles(SpellFx.spark(SpellElement.LIGHT, true, 1f), player.getX(), player.getY() + 1, player.getZ(), 20, 0.4, 0.6, 0.4, 0.05);
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
            playSound(SoundEvents.WOLF_GROWL, 1f, 1.4f);
        return hit;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == BELL_EVENT)
            bellStart = tickCount;
        else if (id == BLESS_EVENT)
            blessStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) de tocar o sino, ou 0. */
    public float bellAnim(float age)
    {
        float t = (age - bellStart) / 24f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) da bênção (ganhou um osso), ou 0. */
    public float blessAnim(float age)
    {
        float t = (age - blessStart) / 30f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return random.nextInt(3) == 0 ? SoundEvents.NOTE_BLOCK_BELL.get() : SoundEvents.WOLF_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.WOLF_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WOLF_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.WOLF_STEP, 0.15f, 1.2f);
    }

    @Override
    public float getVoicePitch()
    {
        return 1.35f + (random.nextFloat() - 0.5f) * 0.1f;
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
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
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.FrostWalkerEnchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.UUID;

/**
 * Gato Geada (Gelo): gatão de pelo gelado das terras de neve. Pacífico se deixado em paz; segue
 * quem carrega peixe. Dando um peixe, vira amigo por um tempo: segue o jogador e ataca os monstros
 * que o ameaçam. Brigando, dá o bote, arranha (congela e deixa lento) e sopra um hálito gélido que
 * congela quem estiver na frente. Onde pisa, a água vira gelo. Não sente frio.
 */
public class FrostCatEntity extends PathfinderMob
{
    private static final byte BREATH_EVENT = 60, HAPPY_EVENT = 61;
    public static final int BREATH_TICKS = 24;
    private static final Ingredient FISH = Ingredient.of(Items.COD, Items.SALMON, Items.TROPICAL_FISH, Items.COOKED_COD, Items.COOKED_SALMON);
    private int breathCooldown = 60, breathLeft;
    private int breathStart = Integer.MIN_VALUE / 2, happyStart = Integer.MIN_VALUE / 2;
    private UUID friend;
    private int friendTicks;

    public FrostCatEntity(EntityType<? extends FrostCatEntity> type, Level level)
    {
        super(type, level);
        xpReward = 4;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 22)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new LeapAtTargetGoal(this, 0.4f));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.3, true));
        goalSelector.addGoal(4, new FollowFriendGoal());
        goalSelector.addGoal(5, new TemptGoal(this, 1.0, FISH, false));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Monster.class, 10, true, false,
                m -> friend() != null && (m instanceof Monster monster && monster.getTarget() == friend()
                        || friend().getLastHurtByMob() == m || friend().getLastHurtMob() == m)));
    }

    /** O jogador amigo, se ainda estiver por perto. */
    private Player friend()
    {
        return friend == null || friendTicks <= 0 ? null : level().getPlayerByUUID(friend);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand)
    {
        ItemStack held = player.getItemInHand(hand);
        if (!FISH.test(held) || getTarget() == player)
            return super.mobInteract(player, hand);
        if (level().isClientSide)
            return InteractionResult.SUCCESS;
        if (!player.getAbilities().instabuild)
            held.shrink(1);
        friend = player.getUUID();
        friendTicks = 6000;
        heal(6f);
        level().broadcastEntityEvent(this, HAPPY_EVENT);
        playSound(SoundEvents.CAT_EAT, 1f, 0.8f);
        playSound(SoundEvents.CAT_PURR, 1.5f, 0.8f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.HEART, getX(), getY() + 1, getZ(), 5, 0.4, 0.2, 0.4, 0);
        return InteractionResult.CONSUME;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(8) == 0)
                level().addParticle(ParticleTypes.SNOWFLAKE, getRandomX(0.6), getY() + 0.8, getRandomZ(0.6), 0, -0.01, 0);
            return;
        }
        if (friendTicks > 0 && --friendTicks == 0)
            friend = null;
        if (onGround())
            FrostWalkerEnchantment.onEntityMoved(this, level(), blockPosition(), 0);
        if (breathCooldown > 0)
            breathCooldown--;
        if (breathLeft > 0)
        {
            breathLeft--;
            breathTick();
            return;
        }
        LivingEntity target = getTarget();
        if (target != null && target.isAlive() && breathCooldown == 0 && distanceTo(target) < 5 && hasLineOfSight(target))
        {
            breathCooldown = 120 + random.nextInt(60);
            breathLeft = BREATH_TICKS;
            level().broadcastEntityEvent(this, BREATH_EVENT);
            playSound(SoundEvents.CAT_HISS, 1.5f, 0.7f);
            playSound(SoundEvents.POWDER_SNOW_STEP, 1.5f, 0.6f);
        }
    }

    /** Hálito gélido: cone de 5 blocos que congela. */
    private void breathTick()
    {
        getNavigation().stop();
        if (getTarget() != null)
            getLookControl().setLookAt(getTarget(), 30f, 30f);
        Vec3 dir = Vec3.directionFromRotation(0, yHeadRot);
        Vec3 mouth = position().add(dir.scale(0.7)).add(0, 0.55, 0);
        if (level() instanceof ServerLevel server)
            for (int i = 0; i < 4; i++)
                server.sendParticles(random.nextBoolean() ? ParticleTypes.SNOWFLAKE : SpellFx.mote(SpellElement.ICE, 0.9f), mouth.x, mouth.y, mouth.z, 0,
                        dir.x + (random.nextDouble() - 0.5) * 0.4, (random.nextDouble() - 0.5) * 0.25, dir.z + (random.nextDouble() - 0.5) * 0.4, 0.35);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(5),
                e -> e != this && e.isAlive() && e != friend()))
        {
            Vec3 to = e.position().subtract(position()).multiply(1, 0, 1);
            if (to.length() > 5 || to.lengthSqr() < 0.01 || to.normalize().dot(dir) < 0.7)
                continue;
            if (e.canFreeze())
                e.setTicksFrozen(Math.min(e.getTicksRequiredToFreeze() + 80, e.getTicksFrozen() + 12));
            if (breathLeft % 6 == 0)
                e.hurt(damageSources().freeze(), 1.5f);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim)
        {
            if (victim.canFreeze())
                victim.setTicksFrozen(Math.min(victim.getTicksRequiredToFreeze() + 60, victim.getTicksFrozen() + 50));
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 1), this);
            playSound(SoundEvents.GLASS_HIT, 0.8f, 1.6f);
        }
        return hit;
    }

    @Override
    public boolean canFreeze()
    {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        if (friend != null && friendTicks > 0)
        {
            tag.putUUID("Friend", friend);
            tag.putInt("FriendTicks", friendTicks);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Friend"))
        {
            friend = tag.getUUID("Friend");
            friendTicks = tag.getInt("FriendTicks");
        }
    }

    @Override
    public boolean removeWhenFarAway(double distance)
    {
        return friend == null && super.removeWhenFarAway(distance);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == BREATH_EVENT)
            breathStart = tickCount;
        else if (id == HAPPY_EVENT)
            happyStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do hálito gélido, ou 0. */
    public float breathAnim(float age)
    {
        float t = (age - breathStart) / BREATH_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) de quando ganha peixe (rola de contente), ou 0. */
    public float happyAnim(float age)
    {
        float t = (age - happyStart) / 30f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return friend != null ? SoundEvents.CAT_PURR : random.nextInt(4) == 0 ? SoundEvents.CAT_STRAY_AMBIENT : SoundEvents.CAT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.CAT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.CAT_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.SNOW_STEP, 0.15f, 1.3f);
    }

    @Override
    public float getVoicePitch()
    {
        return 0.8f + (random.nextFloat() - 0.5f) * 0.1f;
    }

    /** Segue o jogador amigo (sem grudar). */
    private class FollowFriendGoal extends Goal
    {
        FollowFriendGoal()
        {
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse()
        {
            Player p = friend();
            return p != null && getTarget() == null && distanceToSqr(p) > 16 && distanceToSqr(p) < 900;
        }

        @Override
        public boolean canContinueToUse()
        {
            Player p = friend();
            return p != null && getTarget() == null && distanceToSqr(p) > 6 && !getNavigation().isDone();
        }

        @Override
        public void start()
        {
            Player p = friend();
            if (p != null)
                getNavigation().moveTo(p, 1.1);
        }

        @Override
        public void tick()
        {
            Player p = friend();
            if (p == null)
                return;
            getLookControl().setLookAt(p, 10f, getMaxHeadXRot());
            if (tickCount % 10 == 0)
                getNavigation().moveTo(p, 1.1);
        }
    }
}

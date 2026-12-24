package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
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
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Toupeira Sapadora (Terra): toupeira de capacete de mineiro com a lanterna acesa. Atira pedras de longe; de vez em
 * quando cava, some por baixo da terra (uma trilha de poeira vai até o alvo) e brota debaixo dele, jogando-o para cima.
 */
public class MoleSapperEntity extends MagickBeast implements Enemy
{
    public static final int THROW = 0, DIG = 1, EMERGE = 2, THROW_TICKS = 14, DIG_TICKS = 34, EMERGE_TICKS = 14;
    private static final int UNDER = 12;
    private int throwCooldown = 40, digCooldown = 100, digLeft;
    private Vec3 digTo;

    public MoleSapperEntity(EntityType<? extends MoleSapperEntity> type, Level level)
    {
        super(type, level);
        xpReward = 6;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return createMobAttributes()
                .add(Attributes.MAX_HEALTH, 26)
                .add(Attributes.ARMOR, 3)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.1, false));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public boolean underground()
    {
        return isInvisible();
    }

    @Override
    public boolean isImmobile()
    {
        return super.isImmobile() || digLeft > 0;
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source)
    {
        return underground() && !source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY) || super.isInvulnerableTo(source);
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (!(level() instanceof ServerLevel server))
            return;
        throwCooldown = Math.max(0, throwCooldown - 1);
        digCooldown = Math.max(0, digCooldown - 1);
        if (digLeft > 0)
        {
            digTick(server);
            return;
        }
        LivingEntity t = getTarget();
        if (t == null || !t.isAlive())
            return;
        double d = distanceTo(t);
        if (digCooldown == 0 && onGround() && d > 4 && d < 20)
        {
            digCooldown = 240 + random.nextInt(80);
            digLeft = DIG_TICKS;
            digTo = t.position();
            act(DIG);
        }
        else if (throwCooldown == 0 && d > 4 && d < 16 && hasLineOfSight(t))
        {
            throwCooldown = 50 + random.nextInt(30);
            act(THROW);
            Vec3 from = position().add(0, 1.4, 0);
            Vec3 to = t.getBoundingBox().getCenter().subtract(from);
            PatronShotEntity rock = new PatronShotEntity(level(), this, SpellElement.EARTH, 4f, new ItemStack(Items.COBBLESTONE));
            rock.setPos(from.x, from.y, from.z);
            rock.shoot(to.x, to.y + to.horizontalDistance() * 0.15, to.z, 1.1f, 2f);
            level().addFreshEntity(rock);
            playSound(SoundEvents.SNOWBALL_THROW, 1f, 0.5f);
        }
    }

    /** Cava, corre por baixo da terra até onde o alvo estava e brota. */
    private void digTick(ServerLevel server)
    {
        digLeft--;
        getNavigation().stop();
        BlockState below = level().getBlockState(blockPosition().below());
        int t = DIG_TICKS - digLeft;
        if (t < UNDER)
        {
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, below), getX(), getY() + 0.2, getZ(), 6, 0.4, 0.1, 0.4, 0.1);
            if (t % 4 == 0)
                playSound(SoundEvents.GRAVEL_BREAK, 1f, 0.8f);
            if (t == UNDER - 1)
                setInvisible(true);
            return;
        }
        // Por baixo: a poeira anda até o alvo.
        LivingEntity target = getTarget();
        if (target != null && target.isAlive())
            digTo = target.position();
        Vec3 here = position(), to = digTo.subtract(here);
        if (to.horizontalDistance() > 0.5)
        {
            Vec3 step = to.multiply(1, 0, 1).normalize().scale(Math.min(0.7, to.horizontalDistance()));
            Vec3 next = here.add(step);
            setPos(next.x, groundBelow(next.add(0, 2, 0)), next.z);
        }
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, below), getX(), getY() + 0.1, getZ(), 4, 0.3, 0, 0.3, 0.05);
        if (digLeft == 0)
            emerge(server);
    }

    private void emerge(ServerLevel server)
    {
        setInvisible(false);
        act(EMERGE);
        playSound(SoundEvents.ROOTED_DIRT_BREAK, 1.5f, 0.6f);
        playSound(SoundEvents.GENERIC_EXPLODE, 0.5f, 1.6f);
        BlockState below = level().getBlockState(blockPosition().below());
        server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, below), getX(), getY() + 0.5, getZ(), 50, 0.8, 0.6, 0.8, 0.2);
        for (LivingEntity e : foes(2.2))
        {
            e.hurt(damageSources().mobAttack(this), 7f);
            e.setDeltaMovement(e.getDeltaMovement().add(0, 0.8, 0));
            e.hurtMarked = true;
        }
    }

    @Override
    public void remove(RemovalReason reason)
    {
        setInvisible(false);
        super.remove(reason);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.RABBIT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.RABBIT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.RABBIT_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.5f + random.nextFloat() * 0.1f;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.GRAVEL_STEP, 0.3f, 0.8f);
    }
}

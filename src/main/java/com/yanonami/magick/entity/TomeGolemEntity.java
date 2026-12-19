package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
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
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Golem de Tomos (Gravidade): gigante de livros empilhados que vaga por cavernas e ruínas. Lento e
 * duro de derrubar. Dá pancadas pesadas com os braços de livros, arremessa os livros que orbitam
 * em volta dele (quem é atingido flutua, Levitação) e abre o livro da cabeça para puxar todo
 * mundo por perto para junto de si.
 */
public class TomeGolemEntity extends Monster
{
    private static final byte PULL_EVENT = 60, THROW_EVENT = 61;
    public static final int PULL_TICKS = 50;
    private int pullCooldown = 120, throwCooldown = 60, pullLeft;
    private int pullStart = Integer.MIN_VALUE / 2, throwStart = Integer.MIN_VALUE / 2;

    public TomeGolemEntity(EntityType<? extends TomeGolemEntity> type, Level level)
    {
        super(type, level);
        xpReward = 15;
        setMaxUpStep(1f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 70)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.ATTACK_KNOCKBACK, 1.2)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.7)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    /** Só nasce no escuro, abaixo da superfície (cavernas, ruínas). */
    public static boolean checkSpawn(EntityType<TomeGolemEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        return pos.getY() < 50 && Monster.checkMonsterSpawnRules(type, level, reason, pos, random);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10f));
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
            if (pullAnim(tickCount) > 0f)
                for (int i = 0; i < 3; i++)
                {
                    double a = random.nextDouble() * Math.PI * 2, r = 3 + random.nextDouble() * 5;
                    double x = getX() + Math.cos(a) * r, z = getZ() + Math.sin(a) * r, y = getY() + random.nextDouble() * 2;
                    level().addParticle(SpellFx.mote(SpellElement.GRAVITY, 1f), x, y, z,
                            (getX() - x) * 0.12, (getY() + 1.5 - y) * 0.12, (getZ() - z) * 0.12);
                }
            return;
        }
        if (pullCooldown > 0)
            pullCooldown--;
        if (throwCooldown > 0)
            throwCooldown--;
        LivingEntity target = getTarget();
        if (pullLeft > 0)
        {
            pullLeft--;
            getNavigation().stop();
            pullTick();
            return;
        }
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (pullCooldown == 0 && d > 4 && d < 12)
        {
            pullLeft = PULL_TICKS;
            pullCooldown = 220 + random.nextInt(80);
            level().broadcastEntityEvent(this, PULL_EVENT);
            playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 2f, 0.5f);
            playSound(SoundEvents.BOOK_PAGE_TURN, 2f, 0.6f);
        }
        else if (throwCooldown == 0 && d > 4 && d < 18)
        {
            throwCooldown = 60 + random.nextInt(30);
            level().broadcastEntityEvent(this, THROW_EVENT);
            FlyingTomeEntity tome = new FlyingTomeEntity(level(), this);
            tome.setPos(getX(), getY() + 2.2, getZ());
            Vec3 to = target.getEyePosition().subtract(tome.position());
            tome.shoot(to.x, to.y, to.z, 1.1f, 3f);
            level().addFreshEntity(tome);
            playSound(SoundEvents.BOOK_PAGE_TURN, 1.5f, 1.2f);
        }
    }

    /** Gravidade do livro aberto: puxa para perto todo mundo num raio de 10 blocos. */
    private void pullTick()
    {
        if (pullLeft % 10 == 0)
            playSound(SoundEvents.BEACON_AMBIENT, 1.5f, 0.6f);
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(10),
                e -> e != this && !(e instanceof TomeGolemEntity) && e.isAlive() && !(e instanceof Player p && (p.isCreative() || p.isSpectator()))))
        {
            Vec3 to = position().subtract(victim.position());
            double dist = to.length();
            if (dist < 2.2 || dist > 10)
                continue;
            Vec3 pull = to.normalize().scale(0.09);
            victim.setDeltaMovement(victim.getDeltaMovement().add(pull.x, 0.01, pull.z));
            victim.hurtMarked = true;
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            playSound(SoundEvents.BOOK_PUT, 1.5f, 0.5f);
            playSound(SoundEvents.IRON_GOLEM_ATTACK, 0.8f, 0.8f);
            if (level() instanceof ServerLevel server)
                server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 1f), target.getX(), target.getY() + 1, target.getZ(), 10, 0.3, 0.3, 0.3, 0.05);
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == PULL_EVENT)
            pullStart = tickCount;
        else if (id == THROW_EVENT)
            throwStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) de abrir o livro e puxar, ou 0. */
    public float pullAnim(float age)
    {
        float t = (age - pullStart) / PULL_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do arremesso de livro, ou 0. */
    public float throwAnim(float age)
    {
        float t = (age - throwStart) / 14f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getAmbientSound()
    {
        return SoundEvents.BOOK_PAGE_TURN;
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getHurtSound(net.minecraft.world.damagesource.DamageSource source)
    {
        return SoundEvents.CHISELED_BOOKSHELF_PICKUP;
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getDeathSound()
    {
        return SoundEvents.CHISELED_BOOKSHELF_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.BOOK_PUT, 0.6f, 0.6f + random.nextFloat() * 0.2f);
    }

    @Override
    public float getVoicePitch()
    {
        return 0.7f + Mth.sin(tickCount) * 0.05f;
    }
}

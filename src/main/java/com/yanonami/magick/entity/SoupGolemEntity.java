package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Golem de Sopa: panelinha viva do elemento Fogo, do tamanho das pernas de um jogador.
 * Passivo: passeia derramando sopa e só revida quem o atacar (e chama os golens por perto).
 * Ataca à distância abrindo a tampa e cuspindo chama fervente, que acumula Queimadura.
 */
public class SoupGolemEntity extends PathfinderMob implements RangedAttackMob
{
    /** Evento de entidade (servidor -> cliente): começou a animação de ataque. */
    private static final byte ATTACK_EVENT = 4;
    /** Duração da animação de ataque; a chama sai no meio dela, com a tampa aberta. */
    public static final int ATTACK_TICKS = 14;
    private static final int SHOT_DELAY = 6;
    /** Distância máxima, em blocos, para ele cuspir a chama: fora disso, ele se aproxima. */
    private static final float ATTACK_RANGE = 4f;
    /** Multiplicador de velocidade ao perseguir quem o atacou (passeando, é 0.7). */
    private static final double CHASE_SPEED = 1.5;

    /** Cliente: tickCount em que começou a animação de ataque. */
    private int attackStart = Integer.MIN_VALUE / 2;
    /** Servidor: ticks até cuspir a chama (-1 = nada pendente). */
    private int shotIn = -1;
    private @Nullable LivingEntity shotTarget;

    public SoupGolemEntity(EntityType<? extends SoupGolemEntity> type, Level level)
    {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 22)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.ARMOR, 4);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new RangedAttackGoal(this, CHASE_SPEED, 30, 45, ATTACK_RANGE));
        goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        // Só ataca quem bater nele primeiro; os golens perto vêm ajudar.
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    // ---------- ataque ----------

    @Override
    public void performRangedAttack(LivingEntity target, float power)
    {
        // Abre a tampa agora; a chama sai alguns ticks depois, no auge da animação.
        level().broadcastEntityEvent(this, ATTACK_EVENT);
        shotTarget = target;
        shotIn = SHOT_DELAY;
        playSound(SoundEvents.IRON_TRAPDOOR_OPEN, 0.6f, 1.6f);
    }

    private void spit(LivingEntity target)
    {
        BoilingFlameEntity flame = new BoilingFlameEntity(level(), this);
        Vec3 mouth = position().add(getLookAngle().scale(0.35)).add(0, 0.75, 0);
        flame.setPos(mouth.x, mouth.y, mouth.z);
        double dx = target.getX() - mouth.x;
        double dz = target.getZ() - mouth.z;
        double dy = target.getY(0.5) - mouth.y;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        // Mira um pouco acima, para compensar a queda do arco.
        flame.shoot(dx, dy + horizontal * 0.12, dz, 0.95f, 4f);
        level().addFreshEntity(flame);
        playSound(SoundEvents.BLAZE_SHOOT, 0.7f, 1.4f + random.nextFloat() * 0.2f);
        playSound(SoundEvents.LAVA_POP, 1f, 0.8f);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == ATTACK_EVENT)
            attackStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso da animação de ataque (0..1), ou 0 se não estiver atacando. */
    public float attackAnim(float age)
    {
        float t = (age - attackStart) / ATTACK_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            clientEffects();
            return;
        }
        if (shotIn >= 0 && shotIn-- == 0)
        {
            if (shotTarget != null && shotTarget.isAlive())
                spit(shotTarget);
            shotTarget = null;
        }
    }

    /** Sopa pingando da borda ao andar, vapor e brasas saindo da tampa, e o jato do ataque. */
    private void clientEffects()
    {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        boolean moving = walkAnimation.speed() > 0.12f;
        if (moving && random.nextInt(3) == 0)
        {
            float a = random.nextFloat() * Mth.TWO_PI;
            level().addParticle(ParticleTypes.FALLING_LAVA, getX() + Mth.cos(a) * 0.36, getY() + 0.5, getZ() + Mth.sin(a) * 0.36, 0, 0, 0);
        }
        if (random.nextInt(moving ? 4 : 10) == 0)
            level().addParticle(ParticleTypes.SMOKE, getX() + (random.nextDouble() - 0.5) * 0.4, getY() + 0.85,
                    getZ() + (random.nextDouble() - 0.5) * 0.4, 0, 0.03, 0);
        if (random.nextInt(14) == 0)
            level().addParticle(SpellFx.mote(SpellElement.FIRE, 0.7f), getX(), getY() + 0.85, getZ(),
                    (random.nextDouble() - 0.5) * 0.03, 0.04, (random.nextDouble() - 0.5) * 0.03);
        // Jato de vapor e chamas quando a tampa abre no ataque.
        float attack = attackAnim(tickCount);
        if (attack > 0.25f && attack < 0.7f)
        {
            Vec3 front = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
            for (int i = 0; i < 3; i++)
                level().addParticle(ParticleTypes.FLAME, getX() + front.x * 0.3, getY() + 0.75, getZ() + front.z * 0.3,
                        front.x * 0.08 + (random.nextDouble() - 0.5) * 0.05, 0.08, front.z * 0.08 + (random.nextDouble() - 0.5) * 0.05);
            level().addParticle(ParticleTypes.CLOUD, getX(), getY() + 0.9, getZ(), 0, 0.05, 0);
        }
    }

    // ---------- natureza do Fogo ----------

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != ModEffects.BURN.get() && super.canBeAffected(effect);
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.LANTERN_STEP, 0.5f, 1.5f);
        // A tampa batendo.
        if (random.nextInt(3) == 0)
            playSound(SoundEvents.CHAIN_HIT, 0.35f, 1.8f + random.nextFloat() * 0.3f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.LAVA_POP; // sopa borbulhando
    }

    @Override
    public int getAmbientSoundInterval()
    {
        return 60;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.IRON_GOLEM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 1.7f;
    }
}

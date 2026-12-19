package com.yanonami.magick.entity;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

/**
 * Cavaleiro do Bosque (Natureza): fera-guardiã enorme de casca, musgo e galhadas (atarracada, no
 * espírito do Devastador). Pacífico com quem respeita a floresta; fica furioso com quem corta árvores
 * perto dele (ou o ataca). Dá chifradas que jogam o alvo para o alto, investe correndo de cabeça
 * baixa (e fica tonto se bater numa parede), e empina e pisa forte no chão para que raízes prendam
 * o alvo (Enraizado). Fora de briga, a floresta o cura devagar.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GroveKnightEntity extends PathfinderMob
{
    private static final byte ROOTS_EVENT = 60, ANGRY_EVENT = 61, CHARGE_EVENT = 62, DIZZY_EVENT = 64; // 63 é interceptado pelo jogo (Farejador)
    public static final int CHARGE_TICKS = 28;
    private static final int CHARGE_COOLDOWN = 160;
    private int chargeCooldown = 100, chargeLeft, dizzy;
    private Vec3 chargeDir = Vec3.ZERO;
    private final java.util.Set<Integer> chargeHit = new java.util.HashSet<>();
    private int chargeStart = Integer.MIN_VALUE / 2, dizzyStart = Integer.MIN_VALUE / 2;
    public static final int ROOTS_TICKS = 24;
    private static final int ROOTS_COOLDOWN = 140;

    private int rootsCooldown = 60, rootsLeft;
    private @Nullable LivingEntity rootsTarget;
    /** Cliente: quando cravou o espadão e quando rugiu de raiva. */
    private int rootsStart = Integer.MIN_VALUE / 2, angryStart = Integer.MIN_VALUE / 2;

    public GroveKnightEntity(EntityType<? extends GroveKnightEntity> type, Level level)
    {
        super(type, level);
        xpReward = 20;
        setMaxUpStep(1f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 80)
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.7)
                .add(Attributes.FOLLOW_RANGE, 28);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.15, true));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.55));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    /** Quem corta uma árvore perto de um cavaleiro vira alvo dele. */
    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event)
    {
        Player player = event.getPlayer();
        if (player == null || player.isCreative() || player.isSpectator() || !event.getState().is(BlockTags.LOGS)
                || !(event.getLevel() instanceof ServerLevel level))
            return;
        for (GroveKnightEntity knight : level.getEntitiesOfClass(GroveKnightEntity.class, player.getBoundingBox().inflate(20)))
            if (knight.getTarget() != player)
            {
                knight.setTarget(player);
                level.broadcastEntityEvent(knight, ANGRY_EVENT);
                knight.playSound(SoundEvents.RAVAGER_ROAR, 1.5f, 0.9f);
            }
    }

    // ---------- raízes ----------

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            clientEffects();
            return;
        }
        if (chargeCooldown > 0)
            chargeCooldown--;
        if (dizzy > 0)
        {
            dizzy--;
            getNavigation().stop();
            return;
        }
        if (chargeLeft > 0)
        {
            chargeTick();
            return;
        }
        if (rootsCooldown > 0)
            rootsCooldown--;
        LivingEntity target = getTarget();
        if (rootsLeft > 0)
        {
            rootsLeft--;
            getNavigation().stop();
            if (rootsTarget != null)
                getLookControl().setLookAt(rootsTarget, 30f, 30f);
            if (rootsLeft == ROOTS_TICKS / 2 && rootsTarget != null && rootsTarget.isAlive())
                rootsBurst(rootsTarget);
        }
        else if (chargeCooldown == 0 && target != null && target.isAlive() && onGround() && hasLineOfSight(target)
                && distanceTo(target) > 5 && distanceTo(target) < 16)
            startCharge(target);
        else if (rootsCooldown == 0 && target != null && target.isAlive() && hasLineOfSight(target))
        {
            double d = distanceTo(target);
            if (d > 3 && d < 14)
            {
                rootsLeft = ROOTS_TICKS;
                rootsTarget = target;
                rootsCooldown = ROOTS_COOLDOWN + random.nextInt(40);
                level().broadcastEntityEvent(this, ROOTS_EVENT);
                playSound(SoundEvents.ROOTED_DIRT_BREAK, 1.5f, 0.6f);
            }
        }
        // A floresta o cura devagar fora de briga.
        if (target == null && tickCount % 40 == 0 && getHealth() < getMaxHealth())
            heal(1f);
    }

    /** Investida: corre de cabeça baixa na direção do alvo, atropelando quem estiver no caminho. */
    private void startCharge(LivingEntity target)
    {
        chargeCooldown = CHARGE_COOLDOWN + random.nextInt(60);
        chargeLeft = CHARGE_TICKS;
        chargeHit.clear();
        Vec3 to = target.position().subtract(position());
        chargeDir = new Vec3(to.x, 0, to.z).normalize();
        setYRot((float) (Mth.atan2(chargeDir.z, chargeDir.x) * Mth.RAD_TO_DEG) - 90f);
        yBodyRot = getYRot();
        level().broadcastEntityEvent(this, CHARGE_EVENT);
        playSound(SoundEvents.RAVAGER_ROAR, 1.5f, 0.8f);
    }

    private void chargeTick()
    {
        chargeLeft--;
        getNavigation().stop();
        int t = CHARGE_TICKS - chargeLeft;
        if (t < 6)
            return; // raspa a pata no chão antes de correr
        setYRot((float) (Mth.atan2(chargeDir.z, chargeDir.x) * Mth.RAD_TO_DEG) - 90f);
        yBodyRot = getYRot();
        setDeltaMovement(chargeDir.x * 0.55, getDeltaMovement().y, chargeDir.z * 0.55);
        if (t % 3 == 0)
            playSound(SoundEvents.RAVAGER_STEP, 1f, 0.7f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, getBlockStateOn()), getX(), getY() + 0.1, getZ(), 4, 0.6, 0.05, 0.6, 0.1);
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.6),
                e -> e != this && !(e instanceof GroveKnightEntity) && e.isAlive()))
            if (chargeHit.add(victim.getId()))
            {
                victim.hurt(damageSources().mobAttack(this), 10f);
                victim.knockback(2.0, -chargeDir.x, -chargeDir.z);
                victim.push(0, 0.4, 0);
                victim.hurtMarked = true;
                playSound(SoundEvents.RAVAGER_ATTACK, 1.2f, 0.8f);
            }
        // Bateu numa parede: fica tonto.
        if (horizontalCollision)
        {
            chargeLeft = 0;
            dizzy = 40;
            playSound(SoundEvents.RAVAGER_STUNNED, 1.2f, 0.8f);
            level().broadcastEntityEvent(this, DIZZY_EVENT);
        }
    }

    /** Progresso (0..1) da tontura depois de bater na parede, ou 0. */
    public float dizzyAnim(float age)
    {
        float t = (age - dizzyStart) / 40f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    public float chargeAnim(float age)
    {
        float t = (age - chargeStart) / CHARGE_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Raízes brotam do chão em volta do alvo e o prendem. */
    private void rootsBurst(LivingEntity target)
    {
        if (!(level() instanceof ServerLevel server))
            return;
        playSound(SoundEvents.ROOTED_DIRT_PLACE, 2f, 0.5f);
        BlockParticleOption roots = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MANGROVE_ROOTS.defaultBlockState());
        // Uma trilha de raízes correndo do cavaleiro até o alvo.
        Vec3 from = position(), to = target.position();
        int steps = (int) Math.max(4, from.distanceTo(to) * 2);
        for (int i = 0; i <= steps; i++)
        {
            Vec3 p = from.lerp(to, (double) i / steps);
            server.sendParticles(roots, p.x, p.y + 0.1, p.z, 3, 0.15, 0.05, 0.15, 0.1);
        }
        for (LivingEntity victim : server.getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(1.8),
                e -> e != this && !(e instanceof GroveKnightEntity) && e.isAlive()))
        {
            victim.hurt(damageSources().mobAttack(this), 3f);
            victim.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), 80, 0), this);
            server.sendParticles(roots, victim.getX(), victim.getY() + 0.4, victim.getZ(), 30, 0.4, 0.4, 0.4, 0.15);
            server.sendParticles(SpellFx.mote(SpellElement.NATURE, 1f), victim.getX(), victim.getY() + 0.5, victim.getZ(), 10, 0.4, 0.5, 0.4, 0.02);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            // Chifrada: joga o alvo para o alto.
            playSound(SoundEvents.RAVAGER_ATTACK, 1f, 1f);
            target.push(0, 0.45, 0);
            target.hurtMarked = true;
        }
        return hit;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == ROOTS_EVENT)
            rootsStart = tickCount;
        else if (id == DIZZY_EVENT)
            dizzyStart = tickCount;
        else if (id == CHARGE_EVENT)
            chargeStart = tickCount;
        else if (id == ANGRY_EVENT)
            angryStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) de empinar e pisar no chão (raízes), ou 0. */
    public float rootsAnim(float age)
    {
        float t = (age - rootsStart) / ROOTS_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do rugido de raiva, ou 0. */
    public float angryAnim(float age)
    {
        float t = (age - angryStart) / 25f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    private void clientEffects()
    {
        if (dizzyAnim(tickCount) > 0f && random.nextInt(2) == 0)
        {
            float a = tickCount * 0.5f + random.nextFloat();
            level().addParticle(ParticleTypes.CRIT, getX() + Mth.cos(a) * 0.8, getY() + 2.1, getZ() + Mth.sin(a) * 0.8, 0, 0.02, 0);
        }
        // Folhas caindo da capa e esporos em volta.
        if (random.nextInt(12) == 0)
        {
            float yaw = yBodyRot * Mth.DEG_TO_RAD;
            level().addParticle(ParticleTypes.CHERRY_LEAVES, getX() + Mth.sin(yaw) * 0.35, getY() + 1.4, getZ() - Mth.cos(yaw) * 0.35, 0, 0, 0);
        }
        if (random.nextInt(20) == 0)
            level().addParticle(SpellFx.mote(SpellElement.NATURE, 0.7f), getRandomX(0.6), getRandomY(), getRandomZ(0.6), 0, 0.01, 0);
    }

    // ---------- sons ----------

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.RAVAGER_STEP, 0.6f, 0.9f);
        playSound(SoundEvents.WOOD_STEP, 0.8f, 0.5f);
        if (random.nextInt(3) == 0)
            playSound(SoundEvents.MOSS_STEP, 0.6f, 0.8f);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.AZALEA_LEAVES_STEP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.WOOD_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.WOOD_BREAK;
    }

    @Override
    public float getVoicePitch()
    {
        return super.getVoicePitch() * 0.6f;
    }
}

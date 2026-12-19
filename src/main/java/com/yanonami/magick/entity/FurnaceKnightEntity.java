package com.yanonami.magick.entity;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Cavaleiro Fornalha (Fogo): um fogão de aço que guarda as vilas. Não mexe com jogadores, a não ser
 * com quem bater nele ou num aldeão; caça os monstros que chegam perto.
 * Bloqueia os golpes de frente com a grelha que usa de escudo, espeta com a lança-garfo e, de perto,
 * abre a portinhola do peito e solta um jato de chamas.
 * Aparece sozinho perto de vilas com alguns aldeões (um a cada 6 aldeões, até 3 por vila).
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class FurnaceKnightEntity extends AbstractGolem
{
    private static final byte BLOCK_EVENT = 60, JET_EVENT = 61;
    public static final int JET_TICKS = 26;
    private static final int JET_COOLDOWN = 120;
    private static final double JET_RANGE = 5.5, JET_CONE = Math.cos(Math.toRadians(32));

    private int jetCooldown = 60;
    /** Servidor: ticks restantes do jato (0 = parado). */
    private int jetLeft;
    /** Cliente: quando bloqueou com a grelha e quando abriu a portinhola. */
    private int blockStart = Integer.MIN_VALUE / 2, jetStart = Integer.MIN_VALUE / 2;

    public FurnaceKnightEntity(EntityType<? extends FurnaceKnightEntity> type, Level level)
    {
        super(type, level);
        setMaxUpStep(1f);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60)
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 0.9, 32f));
        goalSelector.addGoal(3, new MoveBackToVillageGoal(this, 0.6, false));
        goalSelector.addGoal(4, new GolemRandomStrollInVillageGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Mob.class, 5, false, false,
                e -> e instanceof Enemy && !(e instanceof Creeper)));
    }

    // ---------- escudo de grelha ----------

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        Entity attacker = source.getDirectEntity() != null ? source.getDirectEntity() : source.getEntity();
        if (attacker != null && !source.is(DamageTypeTags.BYPASSES_SHIELD) && jetLeft == 0 && inFront(attacker))
        {
            amount *= 0.25f;
            level().broadcastEntityEvent(this, BLOCK_EVENT);
            playSound(SoundEvents.SHIELD_BLOCK, 1f, 0.8f);
            playSound(SoundEvents.CHAIN_HIT, 0.8f, 0.7f);
        }
        return super.hurt(source, amount);
    }

    /** O atacante está na frente (onde a grelha cobre)? */
    private boolean inFront(Entity attacker)
    {
        Vec3 to = attacker.position().subtract(position()).multiply(1, 0, 1);
        if (to.lengthSqr() < 1e-4)
            return false;
        Vec3 look = Vec3.directionFromRotation(0, yBodyRot);
        return look.dot(to.normalize()) > 0.4;
    }

    // ---------- jato de chamas ----------

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            clientEffects();
            return;
        }
        if (jetCooldown > 0)
            jetCooldown--;
        LivingEntity target = getTarget();
        if (jetLeft == 0 && jetCooldown == 0 && target != null && distanceTo(target) < JET_RANGE - 1 && hasLineOfSight(target))
        {
            jetLeft = JET_TICKS;
            jetCooldown = JET_COOLDOWN + random.nextInt(40);
            level().broadcastEntityEvent(this, JET_EVENT);
            playSound(SoundEvents.IRON_TRAPDOOR_OPEN, 1f, 0.7f);
        }
        if (jetLeft > 0)
        {
            jetLeft--;
            getNavigation().stop();
            if (target != null)
                getLookControl().setLookAt(target, 30f, 30f);
            int t = JET_TICKS - jetLeft;
            if (t == 6)
                playSound(SoundEvents.BLAZE_SHOOT, 1.2f, 0.6f);
            if (t >= 6 && t % 3 == 0)
                burnCone();
            if (jetLeft == 0)
                playSound(SoundEvents.IRON_TRAPDOOR_CLOSE, 1f, 0.7f);
        }
    }

    /** Queima quem estiver no cone na frente da portinhola (menos aldeões e golens). */
    private void burnCone()
    {
        Vec3 origin = position().add(0, 1.2, 0);
        Vec3 dir = Vec3.directionFromRotation(getXRot() * 0.5f, getYHeadRot());
        AABB area = new AABB(origin, origin).inflate(JET_RANGE);
        List<LivingEntity> victims = level().getEntitiesOfClass(LivingEntity.class, area,
                e -> e != this && !(e instanceof AbstractVillager) && !(e instanceof AbstractGolem) && e.isAlive());
        for (LivingEntity victim : victims)
        {
            Vec3 to = victim.getBoundingBox().getCenter().subtract(origin);
            double d = to.length();
            if (d > JET_RANGE || d < 1e-3 || to.scale(1 / d).dot(dir) < JET_CONE)
                continue;
            if (victim.hurt(damageSources().mobAttack(this), 3f))
                victim.setSecondsOnFire(4);
        }
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == BLOCK_EVENT)
            blockStart = tickCount;
        else if (id == JET_EVENT)
            jetStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do bloqueio com a grelha, ou 0. */
    public float blockAnim(float age)
    {
        float t = (age - blockStart) / 12f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    /** Progresso (0..1) do jato (a portinhola fica aberta), ou 0. */
    public float jetAnim(float age)
    {
        float t = (age - jetStart) / JET_TICKS;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    private void clientEffects()
    {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        Vec3 front = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        // Fumaça da chaminé (mais forte andando).
        Vec3 chimney = position().add(front.scale(-0.12)).add(Mth.cos(yaw) * -0.19, 1.95, Mth.sin(yaw) * -0.19);
        if (random.nextInt(walkAnimation.speed() > 0.1f ? 2 : 5) == 0)
            level().addParticle(ParticleTypes.LARGE_SMOKE, chimney.x, chimney.y, chimney.z, 0, 0.04, 0);
        // Brilho da janela.
        if (random.nextInt(12) == 0)
        {
            Vec3 w = position().add(front.scale(0.3)).add(0, 1.15, 0);
            level().addParticle(ParticleTypes.SMALL_FLAME, w.x, w.y, w.z, front.x * 0.01, 0.01, front.z * 0.01);
        }
        // O jato saindo da portinhola.
        float jet = jetAnim(tickCount);
        if (jet > 0.22f && jet < 0.95f)
        {
            Vec3 dir = Vec3.directionFromRotation(getXRot() * 0.5f, getYHeadRot());
            Vec3 o = position().add(front.scale(0.4)).add(0, 1.05, 0);
            for (int i = 0; i < 6; i++)
            {
                double s = 0.35 + random.nextDouble() * 0.25;
                level().addParticle(ParticleTypes.FLAME, o.x, o.y, o.z, dir.x * s + (random.nextDouble() - 0.5) * 0.12,
                        dir.y * s + (random.nextDouble() - 0.5) * 0.12, dir.z * s + (random.nextDouble() - 0.5) * 0.12);
            }
            if (random.nextInt(2) == 0)
                level().addParticle(SpellFx.mote(SpellElement.FIRE, 1f), o.x, o.y, o.z, dir.x * 0.3, dir.y * 0.3 + 0.02, dir.z * 0.3);
            level().addParticle(ParticleTypes.SMOKE, o.x, o.y + 0.2, o.z, dir.x * 0.15, 0.05, dir.z * 0.15);
        }
    }

    // ---------- guarda da vila ----------

    /** Quem machucar um aldeão vira alvo dos cavaleiros por perto. */
    @SubscribeEvent
    public static void onVillagerHurt(LivingHurtEvent event)
    {
        if (!(event.getEntity() instanceof AbstractVillager villager) || !(event.getSource().getEntity() instanceof LivingEntity attacker))
            return;
        if (attacker instanceof Player player && (player.isCreative() || player.isSpectator()))
            return;
        for (FurnaceKnightEntity knight : villager.level().getEntitiesOfClass(FurnaceKnightEntity.class, villager.getBoundingBox().inflate(24)))
            knight.setTarget(attacker);
    }

    /** A cada 10 s (metade das vezes), uma vila perto de um jogador ganha um cavaleiro, se ainda cabe. */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END || !(event.player.level() instanceof ServerLevel level) || event.player.tickCount % 200 != 0)
            return;
        if (!level.dimensionType().natural() || level.random.nextInt(2) != 0)
            return;
        List<AbstractVillager> villagers = level.getEntitiesOfClass(AbstractVillager.class, event.player.getBoundingBox().inflate(48));
        if (villagers.size() < 2)
            return;
        AbstractVillager center = villagers.get(level.random.nextInt(villagers.size()));
        // Vilas maiores têm mais guardas: um a cada 6 aldeões, até 3.
        int allowed = Math.min(3, 1 + villagers.size() / 6);
        if (level.getEntitiesOfClass(FurnaceKnightEntity.class, center.getBoundingBox().inflate(64)).size() >= allowed)
            return;
        for (int attempt = 0; attempt < 8; attempt++)
        {
            int x = center.getBlockX() + level.random.nextInt(13) - 6, z = center.getBlockZ() + level.random.nextInt(13) - 6;
            BlockPos pos = new BlockPos(x, level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z), z);
            if (Math.abs(pos.getY() - center.getBlockY()) > 4 || !level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), net.minecraft.core.Direction.UP))
                continue;
            FurnaceKnightEntity knight = ModEntities.FURNACE_KNIGHT.get().create(level);
            if (knight == null)
                return;
            knight.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, level.random.nextFloat() * 360f, 0);
            if (!level.noCollision(knight))
                continue;
            knight.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null, null);
            level.addFreshEntity(knight);
            level.sendParticles(ParticleTypes.LARGE_SMOKE, knight.getX(), knight.getY() + 1, knight.getZ(), 20, 0.4, 0.6, 0.4, 0.02);
            return;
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
        playSound(SoundEvents.IRON_GOLEM_STEP, 0.6f, 1.3f);
        if (random.nextInt(3) == 0)
            playSound(SoundEvents.CHAIN_STEP, 0.6f, 0.8f); // portinhola chacoalhando
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound()
    {
        return SoundEvents.FURNACE_FIRE_CRACKLE;
    }

    @Override
    public int getAmbientSoundInterval()
    {
        return 100;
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
        return super.getVoicePitch() * 1.25f;
    }
}

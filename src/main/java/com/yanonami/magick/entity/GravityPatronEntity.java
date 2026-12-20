package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Nebrax, Patrono da Gravidade: dragãozinho de capuz com um buraco negro girando na barriga. Voa.
 * - Garras (corpo a corpo): arranha e puxa o alvo para perto.
 * - Buraco Negro: abre um vórtice sobre o alvo que suga e esmaga quem estiver perto.
 * - Levitar e Esmagar: ergue os inimigos no ar e os joga com força contra o chão.
 * - Orbe Gravitacional: uma esfera que implode ao bater, puxando todos para o centro.
 * - Rajada das Asas: um bater de asas que empurra tudo à frente para longe.
 * - Aura: o dono cai devagar (sem dano de queda); selvagem, puxa os jogadores para perto.
 */
public class GravityPatronEntity extends PatronEntity
{
    public static final int HOLE = 0, LIFT = 1, ORB = 2, GUST = 3, SWING = 4;
    public static final int HOLE_TICKS = 30, LIFT_TICKS = 30, ORB_TICKS = 14, GUST_TICKS = 16, SWING_TICKS = 10;
    private int holeCooldown = 100, liftCooldown = 120, orbCooldown = 50, gustCooldown = 80;
    private int holeLeft, liftLeft;
    private Vec3 holeAt;
    private final List<Integer> lifted = new ArrayList<>();

    public GravityPatronEntity(EntityType<? extends GravityPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.PURPLE);
        moveControl = new FlyingMoveControl(this, 20, true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 270)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<GravityPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(GravityPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    protected PathNavigation createNavigation(Level level)
    {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(true);
        nav.setCanPassDoors(true);
        return nav;
    }

    @Override
    protected void registerGoals()
    {
        super.registerGoals();
        goalSelector.removeAllGoals(g -> g instanceof WaterAvoidingRandomStrollGoal);
        goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.8)
        {
            @Override
            public boolean canUse()
            {
                return !isBonded() && super.canUse();
            }
        });
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.GRAVITY;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 110;
    }

    @Override
    protected void ownerAura(Player owner)
    {
        if (!owner.onGround() && owner.getDeltaMovement().y < -0.3)
            owner.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 60, 0, true, false, true));
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(8))
            if (e instanceof Player)
            {
                Vec3 in = position().subtract(e.position()).normalize().scale(0.25);
                e.setDeltaMovement(e.getDeltaMovement().add(in.x, 0, in.z));
                e.hurtMarked = true;
            }
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        holeCooldown = Math.max(0, holeCooldown - 1);
        liftCooldown = Math.max(0, liftCooldown - 1);
        orbCooldown = Math.max(0, orbCooldown - 1);
        gustCooldown = Math.max(0, gustCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (holeLeft > 0)
            holeTick(server);
        if (liftLeft > 0)
            liftTick(server);
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(3) && holeCooldown == 0 && holeLeft == 0 && d < 20)
        {
            holeCooldown = pace(260);
            holeLeft = 80;
            holeAt = target.position().add(0, 1, 0);
            playAnim(HOLE);
            playSound(SoundEvents.END_PORTAL_SPAWN, 0.5f, 1.8f);
        }
        else if (can(1) && liftCooldown == 0 && liftLeft == 0 && d < 12)
        {
            liftCooldown = pace(200);
            lifted.clear();
            for (LivingEntity e : foesAt(target.position(), 3))
                lifted.add(e.getId());
            liftLeft = 26;
            playAnim(LIFT);
            playSound(SoundEvents.SHULKER_SHOOT, 1.5f, 0.5f);
        }
        else if (can(2) && gustCooldown == 0 && d < 6)
        {
            gustCooldown = pace(110);
            playAnim(GUST);
            gust(server);
        }
        else if (orbCooldown == 0 && d > 3 && d < 22)
        {
            orbCooldown = pace(70);
            playAnim(ORB);
            PatronShotEntity orb = new PatronShotEntity(level(), this, SpellElement.GRAVITY, dmg(7f, 5f), new ItemStack(Items.ENDER_PEARL));
            Vec3 from = position().add(0, getBbHeight() * 0.4, 0);
            orb.setPos(from.x, from.y, from.z);
            Vec3 to = target.getBoundingBox().getCenter().subtract(from);
            orb.shoot(to.x, to.y, to.z, 1f, 1f);
            level().addFreshEntity(orb);
            playSound(SoundEvents.ENDER_PEARL_THROW, 1.5f, 0.6f);
        }
    }

    /** Buraco negro: suga e esmaga quem estiver perto. */
    private void holeTick(ServerLevel server)
    {
        holeLeft--;
        Vec3 c = holeAt;
        for (int i = 0; i < 4; i++)
        {
            double a = holeLeft * 0.4 + i * Math.PI / 2, r = 1 + (holeLeft % 10) * 0.5;
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, c.x + Math.cos(a) * r, c.y + (random.nextDouble() - 0.5), c.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 1f), c.x + Math.cos(-a) * r * 0.7, c.y, c.z + Math.sin(-a) * r * 0.7, 1, 0, 0, 0, 0);
        }
        server.sendParticles(ParticleTypes.SQUID_INK, c.x, c.y, c.z, 2, 0.15, 0.15, 0.15, 0);
        if (holeLeft % 20 == 0)
            playSound(SoundEvents.BEACON_AMBIENT, 2f, 0.5f);
        for (LivingEntity e : foesAt(c, 7))
        {
            Vec3 in = c.subtract(e.getBoundingBox().getCenter());
            double dist = in.length();
            if (dist < 0.05)
                continue;
            e.setDeltaMovement(e.getDeltaMovement().scale(0.7).add(in.normalize().scale(Math.min(0.35, 1.2 / dist))));
            e.hurtMarked = true;
            if (holeLeft % 10 == 0)
                strike(e, 3f, 2f);
        }
        if (holeLeft == 0)
        {
            server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, 3f), c.x, c.y, c.z, 1, 0, 0, 0, 0);
            playSound(SoundEvents.GENERIC_EXPLODE, 1f, 1.4f);
            for (LivingEntity e : foesAt(c, 3))
                strike(e, 6f, 4f);
        }
    }

    /** Levitar e esmagar: sobe, segura no alto e joga contra o chão. */
    private void liftTick(ServerLevel server)
    {
        liftLeft--;
        for (int id : lifted)
        {
            if (!(level().getEntity(id) instanceof LivingEntity e) || !e.isAlive())
                continue;
            if (liftLeft > 12)
                e.setDeltaMovement(e.getDeltaMovement().x * 0.5, 0.45, e.getDeltaMovement().z * 0.5);
            else if (liftLeft > 8)
                e.setDeltaMovement(0, 0.02, 0);
            else if (liftLeft == 8)
            {
                e.setDeltaMovement(0, -3, 0);
                playSound(SoundEvents.ENDERMAN_TELEPORT, 1.2f, 0.5f);
            }
            else if (liftLeft == 4)
            {
                strike(e, 10f, 7f);
                server.sendParticles(SpellFx.shockwave(SpellElement.GRAVITY, true, 2f), e.getX(), e.getY() + 0.1, e.getZ(), 1, 0, 0, 0, 0);
            }
            e.hurtMarked = true;
            e.fallDistance = 0;
            server.sendParticles(ParticleTypes.REVERSE_PORTAL, e.getX(), e.getY() + 0.5, e.getZ(), 3, 0.3, 0.3, 0.3, 0.02);
        }
    }

    /** Rajada das asas: empurra tudo à frente para longe. */
    private void gust(ServerLevel server)
    {
        Vec3 look = Vec3.directionFromRotation(0, getYHeadRot());
        for (int i = 1; i <= 6; i++)
        {
            Vec3 at = position().add(0, 0.8, 0).add(look.scale(i));
            server.sendParticles(ParticleTypes.CLOUD, at.x, at.y, at.z, 4, 0.12 * i, 0.3, 0.12 * i, 0.05);
        }
        playSound(SoundEvents.PHANTOM_FLAP, 2f, 0.6f);
        for (LivingEntity e : foes(7))
            if (inCone(e, look, 7, 0.5))
            {
                strike(e, 4f, 3f);
                e.setDeltaMovement(e.getDeltaMovement().add(look.x * 1.6, 0.5, look.z * 1.6));
                e.hurtMarked = true;
            }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            Vec3 in = position().subtract(target.position()).normalize().scale(0.3);
            target.setDeltaMovement(target.getDeltaMovement().add(in));
            target.hurtMarked = true;
        }
        return hit;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        // Caído (ou no sacrifício), desce até o chão; senão, flutua.
        setNoGravity(!isFallen() && !isSacrificing());
        if (level().isClientSide && !isFallen() && random.nextInt(4) == 0)
            level().addParticle(ParticleTypes.REVERSE_PORTAL, getRandomX(0.5), getY() + getBbHeight() * 0.4, getRandomZ(0.5), 0, 0, 0);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.PHANTOM_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.PHANTOM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.PHANTOM_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 1.4f;
    }
}

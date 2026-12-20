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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Patrono do Fogo: criatura símia de chifres de carneiro, juba de brasa e rabo terminado em
 * chama viva. Ataques:
 * - Garras: arranha e põe fogo.
 * - Bola de fogo: chicoteia o rabo e lança uma bola de fogo da ponta dele.
 * - Salto em chamas: pula no inimigo e explode em chamas ao cair, empurrando quem estiver perto.
 * - Rugido flamejante: um cone de fogo na frente que queima e faz os monstros fugirem.
 * - Aura de brasas: ao lado do dono, monstros que chegam perto dele pegam fogo, e o dono nunca
 *   fica em chamas. Selvagem, queima quem chegar perto dele.
 */
public class FirePatronEntity extends PatronEntity
{
    private static final byte FIREBALL_EVENT = 60, LEAP_EVENT = 61, ROAR_EVENT = 62;
    public static final int FIREBALL_TICKS = 14, LEAP_TICKS = 20, ROAR_TICKS = 30;
    private int fireballCooldown = 40, leapCooldown = 80, roarCooldown = 120, roarLeft;
    private boolean leaping;
    private int leapStartTick;
    private int fireballStart = Integer.MIN_VALUE / 2, leapStart = Integer.MIN_VALUE / 2, roarStart = Integer.MIN_VALUE / 2;

    public FirePatronEntity(EntityType<? extends FirePatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.RED);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 300)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 10)
                .add(Attributes.ATTACK_KNOCKBACK, 0.6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    /** Raríssimo, e nunca dois patronos do fogo perto um do outro. */
    public static boolean checkSpawn(EntityType<FirePatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && checkMobSpawnRules(type, level, reason, pos, random)
                && random.nextInt(60) == 0
                && level.getEntitiesOfClass(FirePatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.FIRE;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 120;
    }

    @Override
    protected void ownerAura(Player owner)
    {
        owner.clearFire();
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(4), e -> e instanceof Enemy && canHarm(e)))
            e.setSecondsOnFire(3);
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.SMALL_FLAME, owner.getX(), owner.getY() + 0.2, owner.getZ(), 4, 0.6, 0.1, 0.6, 0.01);
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3), this::canHarm))
            e.setSecondsOnFire(2);
    }

    // ---------- ataques ----------

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        if (fireballCooldown > 0)
            fireballCooldown--;
        if (leapCooldown > 0)
            leapCooldown--;
        if (roarCooldown > 0)
            roarCooldown--;
        if (leaping && tickCount - leapStartTick > 4 && (onGround() || isInWater() || tickCount - leapStartTick > 60))
            landLeap();
        if (roarLeft > 0)
        {
            roarLeft--;
            getNavigation().stop();
            if (roarLeft % 4 == 0)
                roarBreath();
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || leaping)
            return;
        double d = distanceTo(target);
        boolean sees = hasLineOfSight(target);
        float speedUp = isBonded() ? 1f : 0.8f;
        if (can(2) && roarCooldown == 0 && d < 6 && sees)
        {
            roarCooldown = (int) (160 * speedUp) + random.nextInt(40);
            roarLeft = 20;
            level().broadcastEntityEvent(this, ROAR_EVENT);
            playSound(SoundEvents.RAVAGER_ROAR, 1.6f, 1.4f);
            playSound(SoundEvents.BLAZE_SHOOT, 1.6f, 0.6f);
        }
        else if (can(1) && leapCooldown == 0 && d > 4 && d < 13 && onGround() && sees)
        {
            leapCooldown = (int) (120 * speedUp) + random.nextInt(40);
            leaping = true;
            leapStartTick = tickCount;
            level().broadcastEntityEvent(this, LEAP_EVENT);
            Vec3 to = target.position().subtract(position());
            Vec3 flat = new Vec3(to.x, 0, to.z);
            Vec3 v = flat.scale(0.16).add(0, 0.55 + d * 0.025, 0);
            setDeltaMovement(v);
            lookAt(target, 360f, 360f);
            playSound(SoundEvents.BLAZE_SHOOT, 1.2f, 0.8f);
        }
        else if (fireballCooldown == 0 && d > 4 && d < 24 && sees)
        {
            fireballCooldown = (int) (50 * speedUp) + random.nextInt(20);
            level().broadcastEntityEvent(this, FIREBALL_EVENT);
            shootFireball(target);
        }
    }

    private void shootFireball(LivingEntity target)
    {
        PatronFireballEntity ball = new PatronFireballEntity(level(), this, isBonded() ? 6f : 8f);
        Vec3 tail = position().add(Vec3.directionFromRotation(0, yBodyRot).scale(-0.4)).add(0, 1.8, 0);
        ball.setPos(tail.x, tail.y, tail.z);
        Vec3 to = target.getEyePosition().subtract(tail);
        ball.shoot(to.x, to.y, to.z, 1.3f, 1f);
        level().addFreshEntity(ball);
        playSound(SoundEvents.BLAZE_SHOOT, 1f, 1.1f);
    }

    /** Ao cair do salto: explosão de chamas que empurra (sem quebrar blocos). */
    private void landLeap()
    {
        leaping = false;
        if (!(level() instanceof ServerLevel server))
            return;
        Vec3 at = position();
        server.sendParticles(SpellFx.shockwave(SpellElement.FIRE, true, 4f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.FLAME, at.x, at.y + 0.3, at.z, 60, 1.5, 0.3, 1.5, 0.08);
        server.sendParticles(ParticleTypes.LAVA, at.x, at.y + 0.3, at.z, 10, 1, 0.2, 1, 0);
        playSound(SoundEvents.GENERIC_EXPLODE, 1.2f, 1.2f);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3, 1.5, 3), this::canHarm))
        {
            e.hurt(damageSources().mobAttack(this), isBonded() ? 8f : 10f);
            e.setSecondsOnFire(5);
            Vec3 out = e.position().subtract(at).multiply(1, 0, 1);
            out = out.lengthSqr() < 0.01 ? Vec3.ZERO : out.normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 0.9, 0.45, out.z * 0.9));
            e.hurtMarked = true;
        }
    }

    /** Cada sopro do rugido: um cone de fogo à frente; os monstros fogem. */
    private void roarBreath()
    {
        Vec3 look = Vec3.directionFromRotation(0, getYHeadRot());
        Vec3 mouth = position().add(0, 1.6, 0).add(look.scale(0.8));
        if (level() instanceof ServerLevel server)
            for (int i = 0; i < 12; i++)
            {
                Vec3 v = look.scale(0.4 + random.nextDouble() * 0.4).add((random.nextDouble() - 0.5) * 0.3, (random.nextDouble() - 0.5) * 0.2, (random.nextDouble() - 0.5) * 0.3);
                server.sendParticles(ParticleTypes.FLAME, mouth.x, mouth.y, mouth.z, 0, v.x, v.y, v.z, 1);
            }
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(7), this::canHarm))
        {
            Vec3 to = e.position().subtract(position());
            double dist = to.length();
            if (dist > 7 || dist < 0.01 || to.multiply(1, 0, 1).normalize().dot(look.multiply(1, 0, 1).normalize()) < 0.55)
                continue;
            e.hurt(damageSources().mobAttack(this), isBonded() ? 3f : 4f);
            e.setSecondsOnFire(5);
            if (e instanceof Mob mob && e instanceof Enemy && e.getMaxHealth() < 100)
            {
                Vec3 out = to.multiply(1, 0, 1).normalize();
                mob.setDeltaMovement(mob.getDeltaMovement().add(out.x * 0.5, 0.1, out.z * 0.5));
                mob.hurtMarked = true;
                mob.getNavigation().moveTo(e.getX() + out.x * 10, e.getY(), e.getZ() + out.z * 10, 1.4);
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit)
            target.setSecondsOnFire(4);
        return hit;
    }

    // ---------- cliente ----------

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (!level().isClientSide)
            return;
        if (isFallen())
        {
            if (random.nextInt(4) == 0)
                level().addParticle(ParticleTypes.SMOKE, getRandomX(0.8), getY() + 0.4, getRandomZ(0.8), 0, 0.03, 0);
            return;
        }
        // A chama da ponta do rabo.
        if (random.nextInt(2) == 0)
        {
            Vec3 tip = position().add(Vec3.directionFromRotation(0, yBodyRot).scale(-0.3)).add(0, 2.0, 0);
            level().addParticle(ParticleTypes.FLAME, tip.x + (random.nextDouble() - 0.5) * 0.2, tip.y, tip.z + (random.nextDouble() - 0.5) * 0.2, 0, 0.02, 0);
        }
        if (roarAnim(tickCount) > 0f && random.nextBoolean())
            level().addParticle(ParticleTypes.LAVA, getRandomX(0.6), getY() + 1.5, getRandomZ(0.6), 0, 0, 0);
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        switch (id)
        {
            case FIREBALL_EVENT -> fireballStart = tickCount;
            case LEAP_EVENT -> leapStart = tickCount;
            case ROAR_EVENT -> roarStart = tickCount;
            default -> super.handleEntityEvent(id);
        }
    }

    private static float progress(float age, int start, float length)
    {
        float t = (age - start) / length;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    public float fireballAnim(float age)
    {
        return progress(age, fireballStart, FIREBALL_TICKS);
    }

    public float leapAnim(float age)
    {
        return progress(age, leapStart, LEAP_TICKS);
    }

    public float roarAnim(float age)
    {
        return progress(age, roarStart, ROAR_TICKS);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.POLAR_BEAR_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.POLAR_BEAR_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.POLAR_BEAR_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 1.3f;
    }
}

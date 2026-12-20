package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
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
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Higan, Patrono da Morte: criaturinha branca de orelhas longas, com uma sombrinha vermelha, uma
 * flor de higanbana (o lírio dos mortos) e uma katana na cintura.
 * - Garras (corpo a corpo): fazem murchar (Wither).
 * - Corte Iai: desembainha a katana e atravessa o alvo num piscar, cortando todos no caminho.
 * - Pétalas de Higanbana: uma rajada de pétalas vermelhas que faz murchar e apodrecer.
 * - Sombrinha Giratória: gira a sombrinha, rebatendo projéteis e ferindo quem está perto.
 * - Colheita de Almas: drena a vida de todos em volta e se cura com ela.
 * - Aura: monstros perto do dono murcham; selvagem, faz murchar quem chega perto.
 */
public class DeathPatronEntity extends PatronEntity
{
    public static final int SLASH = 0, PETALS = 1, SPIN = 2, HARVEST = 3, SWING = 4;
    public static final int SLASH_TICKS = 14, PETALS_TICKS = 20, SPIN_TICKS = 40, HARVEST_TICKS = 30, SWING_TICKS = 10;
    private static final DustParticleOptions PETAL = new DustParticleOptions(new Vector3f(0.85f, 0.1f, 0.15f), 1.2f);
    private int slashCooldown = 60, petalsCooldown = 80, spinCooldown = 120, harvestCooldown = 200;
    private int spinLeft, harvestLeft;

    public DeathPatronEntity(EntityType<? extends DeathPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.WHITE);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 260)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<DeathPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(DeathPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.DEATH;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 105;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != MobEffects.WITHER && super.canBeAffected(effect);
    }

    @Override
    protected void ownerAura(Player owner)
    {
        for (LivingEntity e : foesAt(owner.position(), 4))
            if (e instanceof Enemy)
                e.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 0), this);
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(3))
            e.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 0), this);
    }

    public boolean isSpinning()
    {
        return spinLeft > 0;
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        slashCooldown = Math.max(0, slashCooldown - 1);
        petalsCooldown = Math.max(0, petalsCooldown - 1);
        spinCooldown = Math.max(0, spinCooldown - 1);
        harvestCooldown = Math.max(0, harvestCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (spinLeft > 0)
        {
            spinLeft--;
            spinTick(server);
        }
        if (harvestLeft > 0)
        {
            harvestLeft--;
            getNavigation().stop();
            harvestTick(server);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(3) && harvestCooldown == 0 && getHealth() < getMaxHealth() * 0.6f && !foes(7).isEmpty())
        {
            harvestCooldown = pace(300);
            harvestLeft = HARVEST_TICKS;
            playAnim(HARVEST);
            playSound(SoundEvents.SOUL_ESCAPE, 2f, 0.6f);
        }
        else if (can(2) && spinCooldown == 0 && spinLeft == 0 && foes(4).size() >= 2)
            startSpin();
        else if (can(1) && slashCooldown == 0 && d > 3 && d < 12)
        {
            slashCooldown = pace(110);
            slash(server, target);
        }
        else if (petalsCooldown == 0 && d < 8)
        {
            petalsCooldown = pace(130);
            playAnim(PETALS);
            petals(server, target);
        }
    }

    private void startSpin()
    {
        spinCooldown = pace(240);
        spinLeft = SPIN_TICKS;
        playAnim(SPIN);
        playSound(SoundEvents.ARMOR_EQUIP_LEATHER, 1.5f, 0.6f);
    }

    /** Corte iai: atravessa o alvo num piscar, cortando todos no caminho. */
    private void slash(ServerLevel server, LivingEntity target)
    {
        Vec3 from = position();
        Vec3 dir = target.position().subtract(from).multiply(1, 0, 1).normalize();
        double len = Math.min(10, distanceTo(target) + 2.5);
        Vec3 to = from.add(dir.scale(len));
        // Recua até achar um lugar livre.
        while (len > 1 && !level().noCollision(this, getBoundingBox().move(to.subtract(from))))
        {
            len -= 0.5;
            to = from.add(dir.scale(len));
        }
        playAnim(SLASH);
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 2f, 0.6f);
        playSound(SoundEvents.TRIDENT_RETURN, 1.5f, 1.6f);
        for (double s = 0; s <= len; s += 0.5)
        {
            Vec3 p = from.add(dir.scale(s)).add(0, 0.8, 0);
            server.sendParticles(ParticleTypes.SWEEP_ATTACK, p.x, p.y, p.z, 1, 0, 0, 0, 0);
            server.sendParticles(PETAL, p.x, p.y, p.z, 3, 0.2, 0.3, 0.2, 0);
        }
        AABB path = getBoundingBox().expandTowards(to.subtract(from)).inflate(1.2);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, path, this::canHarm))
        {
            strike(e, 11f, 7f);
            e.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 1), this);
        }
        teleportTo(to.x, to.y, to.z);
        lookAt(target, 360f, 90f);
    }

    /** Pétalas de higanbana em cone. */
    private void petals(ServerLevel server, LivingEntity target)
    {
        Vec3 eye = position().add(0, 0.9, 0);
        Vec3 dir = target.getBoundingBox().getCenter().subtract(eye).normalize();
        for (int i = 1; i <= 8; i++)
        {
            Vec3 at = eye.add(dir.scale(i));
            double spread = 0.2 + i * 0.15;
            server.sendParticles(PETAL, at.x, at.y, at.z, 12, spread, spread, spread, 0);
            server.sendParticles(ParticleTypes.CHERRY_LEAVES, at.x, at.y, at.z, 2, spread, spread, spread, 0);
        }
        playSound(SoundEvents.CHERRY_LEAVES_BREAK, 2f, 0.6f);
        playSound(SoundEvents.WITHER_SHOOT, 0.5f, 1.6f);
        for (LivingEntity e : foes(9))
            if (inCone(e, dir, 9, 0.7))
            {
                strike(e, 4f, 2.5f);
                e.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1), this);
                e.addEffect(new MobEffectInstance(ModEffects.DECAY.get(), 100, 0), this);
            }
    }

    private void spinTick(ServerLevel server)
    {
        for (int i = 0; i < 3; i++)
        {
            double a = spinLeft * 0.9 + i * Math.PI * 2 / 3;
            server.sendParticles(PETAL, getX() + Math.cos(a) * 1.4, getY() + 1.4, getZ() + Math.sin(a) * 1.4, 2, 0.05, 0.05, 0.05, 0);
        }
        if (spinLeft % 10 == 0)
        {
            playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.2f, 1.2f);
            for (LivingEntity e : foes(3))
                strike(e, 4f, 3f);
        }
    }

    /** Colheita de almas: drena a vida de quem está perto. */
    private void harvestTick(ServerLevel server)
    {
        for (LivingEntity e : foes(7))
        {
            Vec3 from = e.getBoundingBox().getCenter(), to = position().add(0, 0.9, 0);
            Vec3 at = from.lerp(to, (HARVEST_TICKS - harvestLeft) % 10 / 10.0);
            server.sendParticles(ParticleTypes.SOUL, at.x, at.y, at.z, 1, 0.05, 0.05, 0.05, 0);
            server.sendParticles(SpellFx.mote(SpellElement.DEATH, 0.8f), at.x, at.y, at.z, 1, 0, 0, 0, 0);
            if (harvestLeft % 10 == 0 && strike(e, 4f, 3f))
                heal(isBonded() ? 3f : 5f);
        }
        if (harvestLeft % 10 == 0)
            playSound(SoundEvents.SOUL_ESCAPE, 1.5f, 0.8f);
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        // Girando a sombrinha, rebate projéteis de volta.
        if (source.getDirectEntity() instanceof Projectile projectile && !isFallen())
        {
            if (!isSpinning() && can(2) && spinCooldown == 0 && !level().isClientSide)
                startSpin();
            if (isSpinning())
            {
                projectile.setDeltaMovement(projectile.getDeltaMovement().scale(-1));
                projectile.setOwner(this);
                playSound(SoundEvents.SHIELD_BLOCK, 1f, 1.4f);
                return false;
            }
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), this);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(8) == 0)
            level().addParticle(PETAL, getRandomX(0.8), getY() + getBbHeight(), getRandomZ(0.8), 0, -0.03, 0);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.FOX_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.FOX_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.FOX_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.7f;
    }
}

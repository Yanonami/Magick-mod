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
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Lumiku, Patrona da Luz: uma coruja branca e dourada com uma auréola de luz e um espelho-sol nas garras.
 * - Bicadas: deixam o alvo brilhando.
 * - Raio do Espelho: reflete um feixe de sol em linha reta até o alvo.
 * - Clarão: abre as asas e cega quem está perto; mortos-vivos queimam.
 * - Sol Nascente: ergue o espelho, junta luz e explode numa coroa de sol à volta.
 * - Auréola: ferida, a auréola desce e a envolve num escudo de luz (absorção) e cura.
 * - Aura: o dono enxerga no escuro; selvagem, mortos-vivos perto queimam.
 */
public class LightPatronEntity extends PatronEntity
{
    public static final int RAY = 0, FLASH = 1, SUNBURST = 2, HALO = 3, SWING = 4;
    public static final int RAY_TICKS = 16, FLASH_TICKS = 14, SUNBURST_TICKS = 36, HALO_TICKS = 30, SWING_TICKS = 10, BURST_AT = 26;
    private int rayCooldown = 40, flashCooldown = 100, burstCooldown = 160, haloCooldown = 300;
    private int burstLeft;

    public LightPatronEntity(EntityType<? extends LightPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.YELLOW);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 240)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<LightPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(LightPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.LIGHT;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 100;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != MobEffects.BLINDNESS && effect.getEffect() != MobEffects.DARKNESS && super.canBeAffected(effect);
    }

    @Override
    protected void ownerAura(Player owner)
    {
        owner.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 260, 0, true, false));
        for (LivingEntity e : foesAt(owner.position(), 4))
            if (e instanceof Enemy && e.isInvertedHealAndHarm())
                e.setSecondsOnFire(2);
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(4))
            if (e.isInvertedHealAndHarm())
                e.setSecondsOnFire(2);
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        rayCooldown = Math.max(0, rayCooldown - 1);
        flashCooldown = Math.max(0, flashCooldown - 1);
        burstCooldown = Math.max(0, burstCooldown - 1);
        haloCooldown = Math.max(0, haloCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (burstLeft > 0)
        {
            burstLeft--;
            getNavigation().stop();
            burstTick(server);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(3) && haloCooldown == 0 && getHealth() < getMaxHealth() * 0.4f)
        {
            haloCooldown = pace(500);
            playAnim(HALO);
            addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 300, isBonded() ? 2 : 4), this);
            heal(isBonded() ? 8f : 20f);
            playSound(SoundEvents.BEACON_POWER_SELECT, 2f, 1.4f);
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, 2f), getX(), getY() + 1, getZ(), 1, 0, 0, 0, 0);
        }
        else if (can(2) && burstCooldown == 0 && !foes(8).isEmpty())
        {
            burstCooldown = pace(280);
            burstLeft = SUNBURST_TICKS;
            playAnim(SUNBURST);
            playSound(SoundEvents.BEACON_ACTIVATE, 2f, 1.2f);
        }
        else if (can(1) && flashCooldown == 0 && d < 5)
        {
            flashCooldown = pace(160);
            flash(server);
        }
        else if (rayCooldown == 0 && d < 18)
        {
            rayCooldown = pace(70);
            ray(server, target);
        }
    }

    /** Um feixe reto do espelho até o alvo (passa por quem estiver no caminho). */
    private void ray(ServerLevel server, LivingEntity target)
    {
        playAnim(RAY);
        Vec3 from = position().add(0, getBbHeight() * 0.55, 0);
        Vec3 to = target.getBoundingBox().getCenter();
        Vec3 dir = to.subtract(from).normalize();
        double len = from.distanceTo(to) + 1;
        for (double s = 0.5; s < len; s += 0.4)
        {
            Vec3 p = from.add(dir.scale(s));
            server.sendParticles(SpellFx.mote(SpellElement.LIGHT, 1.0f), p.x, p.y, p.z, 1, 0.02, 0.02, 0.02, 0);
            if (s % 2 < 0.4)
                server.sendParticles(ParticleTypes.END_ROD, p.x, p.y, p.z, 1, 0.05, 0.05, 0.05, 0.01);
        }
        playSound(SoundEvents.BEACON_DEACTIVATE, 1.5f, 1.8f);
        AABB path = new AABB(from, from.add(dir.scale(len))).inflate(0.8);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, path, this::canHarm))
        {
            Vec3 rel = e.getBoundingBox().getCenter().subtract(from);
            if (rel.subtract(dir.scale(rel.dot(dir))).length() > 1.2)
                continue;
            strike(e, e.isInvertedHealAndHarm() ? 11f : 8f, e.isInvertedHealAndHarm() ? 8f : 5.5f);
            e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), this);
        }
    }

    private void flash(ServerLevel server)
    {
        playAnim(FLASH);
        playSound(SoundEvents.FIREWORK_ROCKET_BLAST, 2f, 1.6f);
        server.sendParticles(ParticleTypes.FLASH, getX(), getY() + 1, getZ(), 1, 0, 0, 0, 0);
        server.sendParticles(SpellFx.spark(SpellElement.LIGHT, true, 1.4f), getX(), getY() + 1, getZ(), 40, 1.5, 1, 1.5, 0.3);
        for (LivingEntity e : foes(6))
        {
            strike(e, 5f, 3.5f);
            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), this);
            e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0), this);
            if (e.isInvertedHealAndHarm())
                e.setSecondsOnFire(5);
        }
    }

    /** Junta luz no espelho e solta uma coroa de sol à volta. */
    private void burstTick(ServerLevel server)
    {
        int t = SUNBURST_TICKS - burstLeft;
        Vec3 mirror = position().add(getLookAngle().multiply(1, 0, 1).normalize().scale(0.6)).add(0, getBbHeight() * 0.55, 0);
        if (t < BURST_AT)
        {
            double r = 4 * (1 - t / (double) BURST_AT) + 0.4;
            for (int i = 0; i < 3; i++)
            {
                double a = random.nextDouble() * Math.PI * 2, b = random.nextDouble() * Math.PI;
                server.sendParticles(SpellFx.mote(SpellElement.LIGHT, 1.2f), mirror.x + Math.cos(a) * Math.sin(b) * r,
                        mirror.y + Math.cos(b) * r, mirror.z + Math.sin(a) * Math.sin(b) * r, 1, 0, 0, 0, 0);
            }
            return;
        }
        if (t != BURST_AT)
            return;
        server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 8f), getX(), getY() + 0.2, getZ(), 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.FLASH, mirror.x, mirror.y, mirror.z, 2, 0, 0, 0, 0);
        for (int i = 0; i < 24; i++)
        {
            double a = i * Math.PI / 12;
            for (int k = 1; k <= 8; k++)
                server.sendParticles(ParticleTypes.END_ROD, getX() + Math.cos(a) * k, getY() + 0.6, getZ() + Math.sin(a) * k, 1, 0, 0.1, 0, 0.02);
        }
        playSound(SoundEvents.GENERIC_EXPLODE, 1.5f, 1.6f);
        playSound(SoundEvents.BEACON_POWER_SELECT, 2f, 0.7f);
        for (LivingEntity e : foes(8))
        {
            boolean undead = e.isInvertedHealAndHarm();
            strike(e, undead ? 16f : 11f, undead ? 11f : 7f);
            if (undead)
                e.setSecondsOnFire(6);
            Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 0.9, 0.35, out.z * 0.9));
            e.hurtMarked = true;
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0), this);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(6) == 0)
            level().addParticle(ParticleTypes.END_ROD, getRandomX(0.6), getY() + getBbHeight() + 0.2, getRandomZ(0.6), 0, 0.01, 0);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.PARROT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.PARROT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.PARROT_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.5f;
    }
}

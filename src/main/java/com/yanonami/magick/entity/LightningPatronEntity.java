package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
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
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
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
 * Raiku, Patrono do Raio: coelho-oni de chapéu de palha, com um cajado de cristal do trovão.
 * - Cajado (corpo a corpo): bate e eletrocuta.
 * - Relâmpago: ergue o cajado, marca o chão sob o alvo e um raio cai ali logo depois.
 * - Corrente Elétrica: um raio sai do cajado e salta de inimigo em inimigo (até 4).
 * - Passo-Relâmpago: some num clarão e reaparece atrás do alvo, já golpeando.
 * - Orbe Estática: uma esfera lenta que dá choques em todos por onde passa.
 * - Aura: o dono fica mais rápido e ágil; selvagem, dá choques em quem chega perto.
 */
public class LightningPatronEntity extends PatronEntity
{
    public static final int BOLT = 0, CHAIN = 1, BLINK = 2, ORB = 3, SWING = 4;
    public static final int BOLT_TICKS = 20, CHAIN_TICKS = 14, BLINK_TICKS = 10, ORB_TICKS = 14, SWING_TICKS = 10;
    private static final int BOLT_DELAY = 14;
    private int boltCooldown = 60, chainCooldown = 40, blinkCooldown = 100, orbCooldown = 80;
    private int boltLeft;
    private Vec3 boltAt;

    public LightningPatronEntity(EntityType<? extends LightningPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.YELLOW);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 260)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.MOVEMENT_SPEED, 0.36)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<LightningPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(LightningPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.LIGHTNING;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 100;
    }

    @Override
    protected void ownerAura(Player owner)
    {
        owner.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false, true));
        owner.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, true, false, true));
    }

    @Override
    protected void wildAura()
    {
        if (level() instanceof ServerLevel server)
            for (LivingEntity e : foes(4))
            {
                SpellFx.crackle(server, SpellElement.LIGHTNING, position().add(0, 1, 0), e.getBoundingBox().getCenter(), random);
                e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 40), this);
            }
    }

    private Vec3 staffTip()
    {
        return position().add(Vec3.directionFromRotation(0, yBodyRot - 40).scale(0.5)).add(0, getBbHeight() + 0.4, 0);
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        boltCooldown = Math.max(0, boltCooldown - 1);
        chainCooldown = Math.max(0, chainCooldown - 1);
        blinkCooldown = Math.max(0, blinkCooldown - 1);
        orbCooldown = Math.max(0, orbCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (boltLeft > 0)
            boltTick(server);
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(3) && blinkCooldown == 0 && d > 5 && d < 16)
        {
            blinkCooldown = pace(160);
            blink(server, target);
        }
        else if (can(1) && boltCooldown == 0 && d < 24 && boltLeft == 0)
        {
            boltCooldown = pace(130);
            boltLeft = BOLT_DELAY;
            boltAt = target.position();
            playAnim(BOLT);
            playSound(SoundEvents.BEACON_POWER_SELECT, 1.5f, 1.8f);
        }
        else if (can(2) && chainCooldown == 0 && d < 10)
        {
            chainCooldown = pace(70);
            playAnim(CHAIN);
            chain(server, target);
        }
        else if (orbCooldown == 0 && d > 4 && d < 20)
        {
            orbCooldown = pace(150);
            playAnim(ORB);
            PatronShotEntity orb = new PatronShotEntity(level(), this, SpellElement.LIGHTNING, dmg(7f, 5f), new ItemStack(Items.NETHER_STAR));
            Vec3 from = staffTip();
            orb.setPos(from.x, from.y, from.z);
            Vec3 to = target.getBoundingBox().getCenter().subtract(from);
            orb.shoot(to.x, to.y, to.z, 0.45f, 0f);
            level().addFreshEntity(orb);
            playSound(SoundEvents.BEACON_ACTIVATE, 1.2f, 2f);
        }
    }

    /** O chão marcado chispa; quando acaba a contagem, o raio cai. */
    private void boltTick(ServerLevel server)
    {
        boltLeft--;
        Vec3 at = boltAt;
        for (int i = 0; i < 3; i++)
        {
            double a = random.nextDouble() * Math.PI * 2;
            server.sendParticles(SpellFx.spark(SpellElement.LIGHTNING, true, 0.6f), at.x + Math.cos(a) * 2, at.y + 0.1, at.z + Math.sin(a) * 2, 1, 0, 0.05, 0, 0);
        }
        server.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y + 0.2, at.z, 4, 1, 0.1, 1, 0.05);
        if (boltLeft > 0)
            return;
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(server);
        if (bolt != null)
        {
            bolt.moveTo(at.x, at.y, at.z);
            bolt.setVisualOnly(true);
            server.addFreshEntity(bolt);
        }
        server.sendParticles(SpellFx.shockwave(SpellElement.LIGHTNING, true, 3f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
        for (LivingEntity e : foesAt(at, 2.8))
        {
            strike(e, 11f, 7f);
            e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 100, 1), this);
        }
    }

    /** Corrente elétrica: salta do cajado para o alvo e dele para mais três inimigos. */
    private void chain(ServerLevel server, LivingEntity first)
    {
        List<LivingEntity> hit = new ArrayList<>();
        Vec3 from = staffTip();
        LivingEntity next = first;
        while (next != null && hit.size() < 4)
        {
            Vec3 to = next.getBoundingBox().getCenter();
            SpellFx.crackle(server, SpellElement.LIGHTNING, from, to, random);
            SpellFx.crackle(server, SpellElement.LIGHTNING, from, to, random);
            strike(next, 7f, 4f);
            next.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 80, 0), this);
            hit.add(next);
            from = to;
            LivingEntity best = null;
            double bestD = 36;
            for (LivingEntity e : foesAt(to, 6))
            {
                double dd = e.getBoundingBox().getCenter().distanceToSqr(to);
                if (!hit.contains(e) && dd < bestD)
                {
                    best = e;
                    bestD = dd;
                }
            }
            next = best;
        }
        playSound(SoundEvents.TRIDENT_THUNDER, 0.8f, 1.8f);
    }

    /** Passo-relâmpago: some e reaparece atrás do alvo, golpeando. */
    private void blink(ServerLevel server, LivingEntity target)
    {
        Vec3 back = Vec3.directionFromRotation(0, target.getYRot()).scale(-1.6);
        Vec3 to = target.position().add(back);
        if (!level().noCollision(this, getBoundingBox().move(to.subtract(position()))))
            return;
        server.sendParticles(SpellFx.spark(SpellElement.LIGHTNING, true, 1f), getX(), getY() + 0.8, getZ(), 30, 0.3, 0.6, 0.3, 0.3);
        SpellFx.crackle(server, SpellElement.LIGHTNING, position().add(0, 0.8, 0), to.add(0, 0.8, 0), random);
        teleportTo(to.x, to.y, to.z);
        lookAt(target, 360f, 90f);
        playAnim(BLINK);
        playSound(SoundEvents.TRIDENT_THUNDER, 0.6f, 2f);
        server.sendParticles(SpellFx.spark(SpellElement.LIGHTNING, true, 1f), getX(), getY() + 0.8, getZ(), 30, 0.3, 0.6, 0.3, 0.3);
        strike(target, 9f, 6f);
        target.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 60, 0), this);
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 60, 0), this);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(6) == 0)
            level().addParticle(ParticleTypes.ELECTRIC_SPARK, getRandomX(0.6), getY() + getBbHeight() + 0.5, getRandomZ(0.6), 0, 0.02, 0);
    }

    @Override
    public boolean isSensitiveToWater()
    {
        return false;
    }

    @Override
    public void thunderHit(ServerLevel level, LightningBolt bolt)
    {
        heal(10f);                                                                                // raio o cura
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.RABBIT_AMBIENT;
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
        return 0.7f;
    }
}

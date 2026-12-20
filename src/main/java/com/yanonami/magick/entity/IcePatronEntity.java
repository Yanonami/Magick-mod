package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Yukiha, Patrona do Gelo: menina de gelo de quimono, com um coração de gelo flutuando na mão.
 * - Toque gelado (corpo a corpo): congela.
 * - Lascas de Gelo: lança três lascas em leque que congelam e deixam lento.
 * - Sopro Glacial: sopra um vento de neve à frente, congelando aos poucos.
 * - Estacas de Gelo: o chão em volta do alvo trinca e estacas de gelo rompem dele.
 * - Nevasca: uma tempestade de neve em volta dela, que fere e congela todo mundo perto.
 * - Aura: o dono nunca congela e monstros perto dele ficam lentos; selvagem, gela quem chega perto.
 */
public class IcePatronEntity extends PatronEntity
{
    public static final int SHARDS = 0, BREATH = 1, SPIKES = 2, BLIZZARD = 3, SWING = 4;
    public static final int SHARDS_TICKS = 14, BREATH_TICKS = 40, SPIKES_TICKS = 18, BLIZZARD_TICKS = 100, SWING_TICKS = 10;
    private static final int SPIKE_DELAY = 12;
    private int shardsCooldown = 40, breathCooldown = 80, spikesCooldown = 100, blizzardCooldown = 160;
    private int breathLeft, spikesLeft, blizzardLeft;
    private Vec3 spikesAt;

    public IcePatronEntity(EntityType<? extends IcePatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.BLUE);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 250)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<IcePatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(IcePatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.ICE;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 100;
    }

    @Override
    public boolean canFreeze()
    {
        return false;
    }

    private static void freeze(LivingEntity e, int ticks)
    {
        e.setTicksFrozen(Math.min(e.getTicksRequiredToFreeze() + 100, e.getTicksFrozen() + ticks));
    }

    @Override
    protected void ownerAura(Player owner)
    {
        owner.setTicksFrozen(0);
        for (LivingEntity e : foesAt(owner.position(), 4))
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0), this);
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(4))
            freeze(e, 30);
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        shardsCooldown = Math.max(0, shardsCooldown - 1);
        breathCooldown = Math.max(0, breathCooldown - 1);
        spikesCooldown = Math.max(0, spikesCooldown - 1);
        blizzardCooldown = Math.max(0, blizzardCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (spikesLeft > 0)
            spikesTick(server);
        if (blizzardLeft > 0)
            blizzardTick(server);
        if (breathLeft > 0)
        {
            breathLeft--;
            getNavigation().stop();
            LivingEntity t = getTarget();
            if (t != null)
                lookAt(t, 20f, 20f);
            breathTick(server);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(3) && blizzardCooldown == 0 && blizzardLeft == 0 && (getHealth() < getMaxHealth() * 0.6f || foes(7).size() >= 3))
        {
            blizzardCooldown = pace(360);
            blizzardLeft = BLIZZARD_TICKS;
            playAnim(BLIZZARD);
            playSound(SoundEvents.POWDER_SNOW_STEP, 2f, 0.5f);
            playSound(SoundEvents.ELYTRA_FLYING, 0.6f, 1.6f);
        }
        else if (can(2) && breathCooldown == 0 && d < 7)
        {
            breathCooldown = pace(180);
            breathLeft = BREATH_TICKS;
            playAnim(BREATH);
        }
        else if (can(1) && spikesCooldown == 0 && d < 18 && spikesLeft == 0)
        {
            spikesCooldown = pace(150);
            spikesLeft = SPIKE_DELAY + 1;
            spikesAt = target.position();
            playAnim(SPIKES);
            playSound(SoundEvents.GLASS_HIT, 1.5f, 0.6f);
        }
        else if (shardsCooldown == 0 && d > 3 && d < 22)
        {
            shardsCooldown = pace(60);
            playAnim(SHARDS);
            Vec3 from = position().add(0, getBbHeight() * 0.7, 0);
            Vec3 to = target.getBoundingBox().getCenter().subtract(from);
            for (int k = -1; k <= 1; k++)
            {
                PatronShotEntity shard = new PatronShotEntity(level(), this, SpellElement.ICE, dmg(6f, 4f), new ItemStack(Items.PRISMARINE_SHARD));
                shard.setPos(from.x, from.y, from.z);
                Vec3 dir = to.yRot(k * 0.22f);
                shard.shoot(dir.x, dir.y, dir.z, 1.3f, 1f);
                level().addFreshEntity(shard);
            }
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.6f);
        }
    }

    /** Sopro glacial: vento de neve em cone. */
    private void breathTick(ServerLevel server)
    {
        Vec3 look = Vec3.directionFromRotation(getXRot(), getYHeadRot());
        Vec3 mouth = position().add(0, getBbHeight() * 0.75, 0).add(look.scale(0.4));
        for (int i = 0; i < 6; i++)
        {
            Vec3 v = look.add((random.nextDouble() - 0.5) * 0.5, (random.nextDouble() - 0.5) * 0.4, (random.nextDouble() - 0.5) * 0.5).normalize();
            server.sendParticles(ParticleTypes.SNOWFLAKE, mouth.x, mouth.y, mouth.z, 0, v.x, v.y, v.z, 0.5);
        }
        if (breathLeft % 6 == 0)
            playSound(SoundEvents.POWDER_SNOW_BREAK, 1.2f, 0.6f);
        if (breathLeft % 4 != 0)
            return;
        for (LivingEntity e : foes(8))
            if (inCone(e, look, 8, 0.75))
            {
                strike(e, 2f, 1.5f);
                freeze(e, 50);
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), this);
                e.clearFire();
            }
    }

    /** O chão trinca em volta do alvo e, depois, as estacas de gelo rompem. */
    private void spikesTick(ServerLevel server)
    {
        spikesLeft--;
        Vec3 at = spikesAt;
        if (spikesLeft > 0)
        {
            server.sendParticles(ParticleTypes.SNOWFLAKE, at.x, at.y + 0.1, at.z, 6, 1.2, 0, 1.2, 0.01);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ICE.defaultBlockState()), at.x, at.y + 0.1, at.z, 3, 1, 0, 1, 0);
            return;
        }
        playSound(SoundEvents.GLASS_BREAK, 2f, 0.6f);
        playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 0.8f);
        for (int i = 0; i < 7; i++)
        {
            double a = i * Math.PI * 2 / 6, r = i == 6 ? 0 : 1.4;
            double x = at.x + Math.cos(a) * r, z = at.z + Math.sin(a) * r;
            for (int h = 0; h < 6; h++)
                server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.PACKED_ICE.defaultBlockState()), x, at.y + h * 0.35, z, 4, 0.12, 0.1, 0.12, 0.1);
            server.sendParticles(SpellFx.spark(SpellElement.ICE, true, 0.8f), x, at.y + 1.2, z, 4, 0.1, 0.4, 0.1, 0.05);
        }
        for (LivingEntity e : foesAt(at, 2.4))
        {
            strike(e, 9f, 6f);
            freeze(e, 120);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 3), this);
            e.setDeltaMovement(e.getDeltaMovement().add(0, 0.6, 0));
            e.hurtMarked = true;
        }
    }

    /** Nevasca em volta dela. */
    private void blizzardTick(ServerLevel server)
    {
        blizzardLeft--;
        for (int i = 0; i < 10; i++)
        {
            double a = random.nextDouble() * Math.PI * 2, r = random.nextDouble() * 8;
            server.sendParticles(ParticleTypes.SNOWFLAKE, getX() + Math.cos(a) * r, getY() + 0.5 + random.nextDouble() * 3, getZ() + Math.sin(a) * r,
                    0, -Math.sin(a), -0.2, Math.cos(a), 0.4);
        }
        if (blizzardLeft % 10 != 0)
            return;
        playSound(SoundEvents.POWDER_SNOW_STEP, 1.5f, 0.6f);
        for (LivingEntity e : foes(8))
        {
            strike(e, 2.5f, 1.5f);
            freeze(e, 60);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1), this);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
            freeze(living, 80);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(4) == 0)
            level().addParticle(ParticleTypes.SNOWFLAKE, getRandomX(0.8), getY() + random.nextDouble() * getBbHeight(), getRandomZ(0.8), 0, -0.02, 0);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.ALLAY_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.ALLAY_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.9f;
    }
}

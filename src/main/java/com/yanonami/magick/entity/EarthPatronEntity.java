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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Akatsuchi, Patrono da Terra: oni de máscara de bico e cauda de dragão, com uma clava de ferro.
 * - Clava (corpo a corpo): golpe pesado que joga longe.
 * - Terremoto: ergue a clava e bate no chão; a onda de choque fere e arremessa quem está perto.
 * - Espinhos: uma fileira de espinhos de pedra rompe o chão até o alvo.
 * - Pedrada: arranca uma rocha e a arremessa em arco.
 * - Pele de Pedra: fraco, endurece a pele: quase não sofre dano nem é empurrado.
 * - Aura: o dono fica mais resistente; selvagem, deixa os jogadores perto com cansaço.
 */
public class EarthPatronEntity extends PatronEntity
{
    public static final int QUAKE = 0, SPIKES = 1, THROW = 2, SKIN = 3, SWING = 4;
    public static final int QUAKE_TICKS = 24, SPIKES_TICKS = 18, THROW_TICKS = 16, SKIN_TICKS = 20, SWING_TICKS = 12;
    private int quakeCooldown = 80, spikesCooldown = 60, throwCooldown = 40, skinCooldown = 200;
    private int quakeLeft, spikesLeft, skinLeft;
    private Vec3 spikeFrom, spikeDir;

    public EarthPatronEntity(EntityType<? extends EarthPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.RED);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 320)
                .add(Attributes.ARMOR, 14)
                .add(Attributes.ATTACK_DAMAGE, 11)
                .add(Attributes.ATTACK_KNOCKBACK, 1.2)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9)
                .add(Attributes.MOVEMENT_SPEED, 0.27)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    /** Raríssimo, em montanhas e cavernas, e nunca dois perto um do outro. */
    public static boolean checkSpawn(EntityType<EarthPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(EarthPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.EARTH;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 130;
    }

    @Override
    protected void ownerAura(Player owner)
    {
        owner.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false, true));
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(6))
            if (e instanceof Player)
                e.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 60, 1), this);
    }

    private BlockState ground(Vec3 at)
    {
        BlockState s = level().getBlockState(BlockPos.containing(at.x, at.y - 0.5, at.z));
        return s.isAir() || !s.getFluidState().isEmpty() ? Blocks.STONE.defaultBlockState() : s;
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        quakeCooldown = Math.max(0, quakeCooldown - 1);
        spikesCooldown = Math.max(0, spikesCooldown - 1);
        throwCooldown = Math.max(0, throwCooldown - 1);
        skinCooldown = Math.max(0, skinCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (skinLeft > 0)
        {
            skinLeft--;
            if (skinLeft % 5 == 0)
                server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.STONE.defaultBlockState()), getX(), getY() + 1, getZ(), 6, 0.4, 0.6, 0.4, 0.05);
        }
        if (spikesLeft > 0)
            spikeTick(server);
        if (quakeLeft > 0)
        {
            quakeLeft--;
            getNavigation().stop();
            if (quakeLeft == 0)
                quake(server);
            return;
        }
        if (can(3) && skinCooldown == 0 && getHealth() < getMaxHealth() * 0.5f && getTarget() != null)
        {
            skinCooldown = 420;
            skinLeft = 100;
            playAnim(SKIN);
            playSound(SoundEvents.STONE_PLACE, 2f, 0.5f);
            playSound(SoundEvents.ANVIL_PLACE, 0.8f, 0.6f);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(2) && quakeCooldown == 0 && d < 5)
        {
            quakeCooldown = pace(170);
            quakeLeft = 12;
            playAnim(QUAKE);
            playSound(SoundEvents.RAVAGER_ROAR, 1f, 1.4f);
        }
        else if (can(1) && spikesCooldown == 0 && d > 3 && d < 14 && spikesLeft == 0)
        {
            spikesCooldown = pace(140);
            spikesLeft = 14;
            spikeFrom = position();
            spikeDir = target.position().subtract(position()).multiply(1, 0, 1).normalize();
            playAnim(SPIKES);
            playSound(SoundEvents.ROOTED_DIRT_BREAK, 2f, 0.5f);
        }
        else if (throwCooldown == 0 && d > 6 && d < 22)
        {
            throwCooldown = pace(90);
            playAnim(THROW);
            PatronShotEntity rock = new PatronShotEntity(level(), this, SpellElement.EARTH, dmg(9f, 6f), new ItemStack(Items.COBBLESTONE));
            Vec3 from = position().add(0, getBbHeight() + 0.3, 0);
            rock.setPos(from.x, from.y, from.z);
            Vec3 to = target.getBoundingBox().getCenter().subtract(from);
            rock.shoot(to.x, to.y + d * 0.12, to.z, 1.2f, 1f);
            level().addFreshEntity(rock);
            playSound(SoundEvents.STONE_BREAK, 1.5f, 0.6f);
        }
    }

    /** O golpe do terremoto: onda de choque que fere e arremessa. */
    private void quake(ServerLevel server)
    {
        BlockState block = ground(position());
        server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, true, 4f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
        for (int i = 0; i < 24; i++)
        {
            double a = i * Math.PI * 2 / 24;
            for (double r = 1.5; r <= 6; r += 1.5)
                server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, block), getX() + Math.cos(a) * r, getY() + 0.1, getZ() + Math.sin(a) * r, 3, 0.2, 0.1, 0.2, 0.15);
        }
        playSound(SoundEvents.GENERIC_EXPLODE, 1.5f, 0.6f);
        playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.5f);
        for (LivingEntity e : foes(6))
        {
            if (!e.onGround() && e.getY() > getY() + 1.5)
                continue;
            strike(e, 10f, 6f);
            Vec3 out = e.position().subtract(position()).multiply(1, 0, 1);
            out = out.lengthSqr() < 1e-4 ? Vec3.ZERO : out.normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 0.8, 0.7, out.z * 0.8));
            e.hurtMarked = true;
        }
    }

    /** A fileira de espinhos avança um bloco por tick até o alvo. */
    private void spikeTick(ServerLevel server)
    {
        spikesLeft--;
        int step = 14 - spikesLeft;
        if (step % 1 != 0 || spikeDir == null)
            return;
        Vec3 at = spikeFrom.add(spikeDir.scale(1.5 + step));
        BlockPos top = BlockPos.containing(at.x, at.y + 1, at.z);
        for (int dy = 0; dy < 4 && level().getBlockState(top.below()).isAir(); dy++)
            top = top.below();
        Entity owner = isBonded() ? getOwner() : this;
        level().addFreshEntity(new StoneSpikeEntity(level(), owner, at.x, top.getY(), at.z, ground(new Vec3(at.x, top.getY(), at.z))));
        if (step % 3 == 0)
            playSound(SoundEvents.DRIPSTONE_BLOCK_BREAK, 1.2f, 0.6f);
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit)
        {
            Vec3 out = target.position().subtract(position()).multiply(1, 0, 1).normalize();
            target.setDeltaMovement(target.getDeltaMovement().add(out.x * 0.9, 0.35, out.z * 0.9));
            target.hurtMarked = true;
            playSound(SoundEvents.ANVIL_LAND, 0.6f, 0.8f);
        }
        return hit;
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        if (skinLeft > 0)
        {
            amount *= 0.3f;
            playSound(SoundEvents.STONE_HIT, 1f, 0.6f);
        }
        return super.hurt(source, amount);
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(10) == 0)
            level().addParticle(SpellFx.mote(SpellElement.EARTH, 0.7f), getRandomX(0.6), getY() + 0.2, getRandomZ(0.6), 0, 0.02, 0);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.RAVAGER_AMBIENT;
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
        return 1.3f;
    }
}

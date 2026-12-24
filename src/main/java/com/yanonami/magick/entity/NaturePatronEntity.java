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
 * Tsutamaru, Patrono da Natureza: um tanuki guardião da floresta com uma folha enorme de chapéu, capa de folhas, cabaça
 * na cintura e um cajado florido.
 * - Garras: envenenam.
 * - Sementes: atira três sementes que envenenam.
 * - Raízes: raízes brotam sob os inimigos em volta do alvo, prendendo e ferindo.
 * - Florada: planta o cajado e uma flor se abre, curando a ele (e ao dono) e dando regeneração.
 * - Espinhos: cercado, a capa vira espinhos que ferem e afastam quem está perto.
 * - Aura: o dono regenera devagar; selvagem, envenena quem chega perto.
 */
public class NaturePatronEntity extends PatronEntity
{
    public static final int SEEDS = 0, ROOTS = 1, BLOOM = 2, THORNS = 3, SWING = 4;
    public static final int SEEDS_TICKS = 14, ROOTS_TICKS = 24, BLOOM_TICKS = 40, THORNS_TICKS = 16, SWING_TICKS = 10;
    private int seedsCooldown = 40, rootsCooldown = 80, bloomCooldown = 200, thornsCooldown = 100;
    private int bloomLeft;
    private Vec3 rootsAt;
    private int rootsLeft;

    public NaturePatronEntity(EntityType<? extends NaturePatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.GREEN);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 260)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.7)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<NaturePatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(NaturePatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.NATURE;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 110;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect)
    {
        return effect.getEffect() != MobEffects.POISON && super.canBeAffected(effect);
    }

    @Override
    protected void ownerAura(Player owner)
    {
        if (tickCount % 80 == 0 && owner.getHealth() < owner.getMaxHealth())
            owner.heal(1f);
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(3))
            e.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0), this);
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        seedsCooldown = Math.max(0, seedsCooldown - 1);
        rootsCooldown = Math.max(0, rootsCooldown - 1);
        bloomCooldown = Math.max(0, bloomCooldown - 1);
        thornsCooldown = Math.max(0, thornsCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (rootsLeft > 0 && --rootsLeft == 0)
            rootsBurst(server);
        if (bloomLeft > 0)
        {
            bloomLeft--;
            getNavigation().stop();
            bloomTick(server);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(2) && bloomCooldown == 0 && getHealth() < getMaxHealth() * 0.5f)
        {
            bloomCooldown = pace(400);
            bloomLeft = BLOOM_TICKS;
            playAnim(BLOOM);
            playSound(SoundEvents.AZALEA_LEAVES_PLACE, 2f, 0.6f);
        }
        else if (can(3) && thornsCooldown == 0 && foes(3.5).size() >= 2)
        {
            thornsCooldown = pace(180);
            thorns(server);
        }
        else if (can(1) && rootsCooldown == 0 && d < 16)
        {
            rootsCooldown = pace(150);
            rootsAt = target.position();
            rootsLeft = 12;
            playAnim(ROOTS);
            playSound(SoundEvents.ROOTED_DIRT_BREAK, 2f, 0.5f);
            server.sendParticles(ParticleTypes.COMPOSTER, rootsAt.x, rootsAt.y + 0.1, rootsAt.z, 40, 2, 0.1, 2, 0);
        }
        else if (seedsCooldown == 0 && d > 4 && d < 20)
        {
            seedsCooldown = pace(80);
            playAnim(SEEDS);
            Vec3 from = position().add(0, getBbHeight() * 0.7, 0);
            for (int i = -1; i <= 1; i++)
            {
                PatronShotEntity seed = new PatronShotEntity(level(), this, SpellElement.NATURE, dmg(5f, 3.5f), new ItemStack(Items.MELON_SEEDS));
                seed.setPos(from.x, from.y, from.z);
                Vec3 to = target.getBoundingBox().getCenter().subtract(from);
                Vec3 side = new Vec3(-to.z, 0, to.x).normalize().scale(i * 0.12 * to.length());
                seed.shoot(to.x + side.x, to.y + d * 0.08, to.z + side.z, 1.3f, 1f);
                level().addFreshEntity(seed);
            }
            playSound(SoundEvents.BAMBOO_HIT, 1.5f, 1.4f);
        }
    }

    /** As raízes brotam: ferem, prendem e erguem um pouco quem está em cima. */
    private void rootsBurst(ServerLevel server)
    {
        if (rootsAt == null)
            return;
        for (int i = 0; i < 16; i++)
        {
            double a = i * Math.PI / 8, r = 1 + random.nextDouble() * 2.5;
            double x = rootsAt.x + Math.cos(a) * r, z = rootsAt.z + Math.sin(a) * r;
            server.sendParticles(SpellFx.mote(SpellElement.NATURE, 1.2f), x, rootsAt.y + 0.3, z, 6, 0.1, 0.6, 0.1, 0.02);
            server.sendParticles(ParticleTypes.SPORE_BLOSSOM_AIR, x, rootsAt.y + 0.5, z, 2, 0.2, 0.4, 0.2, 0);
        }
        playSound(SoundEvents.ROOTS_BREAK, 2f, 0.5f);
        for (LivingEntity e : foesAt(rootsAt, 3.5))
        {
            strike(e, 9f, 6f);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 4), this);
            e.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), this);
            e.setDeltaMovement(e.getDeltaMovement().multiply(0, 0, 0).add(0, 0.3, 0));
            e.hurtMarked = true;
        }
    }

    private void bloomTick(ServerLevel server)
    {
        double a = bloomLeft * 0.5;
        server.sendParticles(ParticleTypes.CHERRY_LEAVES, getX() + Math.cos(a) * 2, getY() + 0.5, getZ() + Math.sin(a) * 2, 2, 0.2, 0.2, 0.2, 0);
        server.sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getY() + 1, getZ(), 2, 1.2, 0.6, 1.2, 0);
        if (bloomLeft % 10 == 0)
        {
            heal(isBonded() ? 4f : 8f);
            Player owner = getOwner();
            if (owner != null && owner.distanceTo(this) < 8)
                owner.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), this);
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 0.8f);
        }
    }

    private void thorns(ServerLevel server)
    {
        playAnim(THORNS);
        playSound(SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, 2f, 0.5f);
        server.sendParticles(SpellFx.shockwave(SpellElement.NATURE, true, 3f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
        for (LivingEntity e : foes(3.5))
        {
            strike(e, 7f, 5f);
            Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 1.2, 0.4, out.z * 1.2));
            e.hurtMarked = true;
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), this);
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(10) == 0)
            level().addParticle(ParticleTypes.SPORE_BLOSSOM_AIR, getRandomX(0.8), getY() + getBbHeight(), getRandomZ(0.8), 0, -0.02, 0);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.FOX_SNIFF;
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
        return 0.6f;
    }
}

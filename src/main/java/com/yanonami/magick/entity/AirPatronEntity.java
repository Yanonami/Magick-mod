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
 * Fuuga, Patrono do Ar: uma doninha branca de cachecol azul que esvoaça no vento, com foices de vento nas patas.
 * - Garras: um corte que empurra.
 * - Foice de Vento: lança uma lâmina de ar que corta e arremessa.
 * - Passo do Vendaval: dispara através do alvo, cortando todos no caminho.
 * - Ciclone: gira e puxa os inimigos para um redemoinho que os joga para o alto.
 * - Mergulho: salta bem alto e cai girando, num golpe que espalha todos.
 * - Aura: o dono anda mais rápido; selvagem, empurra quem chega perto.
 */
public class AirPatronEntity extends PatronEntity
{
    public static final int CUT = 0, DASH = 1, CYCLONE = 2, DIVE = 3, SWING = 4;
    public static final int CUT_TICKS = 12, DASH_TICKS = 10, CYCLONE_TICKS = 40, DIVE_TICKS = 30, SWING_TICKS = 8;
    private int cutCooldown = 30, dashCooldown = 80, cycloneCooldown = 160, diveCooldown = 120;
    private int cycloneLeft, diveLeft;

    public AirPatronEntity(EntityType<? extends AirPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.BLUE);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 220)
                .add(Attributes.ARMOR, 5)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4)
                .add(Attributes.MOVEMENT_SPEED, 0.38)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkSpawn(EntityType<AirPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(60) == 0
                && level.getEntitiesOfClass(AirPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.AIR;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 95;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    protected void ownerAura(Player owner)
    {
        owner.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0, true, false));
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : foes(2.5))
        {
            Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.3);
            e.setDeltaMovement(e.getDeltaMovement().add(out.x, 0.05, out.z));
            e.hurtMarked = true;
        }
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        cutCooldown = Math.max(0, cutCooldown - 1);
        dashCooldown = Math.max(0, dashCooldown - 1);
        cycloneCooldown = Math.max(0, cycloneCooldown - 1);
        diveCooldown = Math.max(0, diveCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;
        if (cycloneLeft > 0)
        {
            cycloneLeft--;
            getNavigation().stop();
            cycloneTick(server);
            return;
        }
        if (diveLeft > 0)
        {
            diveLeft--;
            diveTick(server);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || !hasLineOfSight(target))
            return;
        double d = distanceTo(target);
        if (can(2) && cycloneCooldown == 0 && foes(6).size() >= 2)
        {
            cycloneCooldown = pace(300);
            cycloneLeft = CYCLONE_TICKS;
            playAnim(CYCLONE);
            playSound(SoundEvents.ELYTRA_FLYING, 1.5f, 1.2f);
        }
        else if (can(3) && diveCooldown == 0 && onGround() && d < 10)
        {
            diveCooldown = pace(220);
            diveLeft = DIVE_TICKS;
            playAnim(DIVE);
            Vec3 to = target.position().subtract(position()).multiply(1, 0, 1).scale(0.09);
            setDeltaMovement(to.x, 1.3, to.z);
            hasImpulse = true;
            playSound(SoundEvents.PHANTOM_FLAP, 2f, 0.8f);
        }
        else if (can(1) && dashCooldown == 0 && d > 3 && d < 12)
        {
            dashCooldown = pace(100);
            dash(server, target);
        }
        else if (cutCooldown == 0 && d > 3 && d < 20)
        {
            cutCooldown = pace(60);
            playAnim(CUT);
            PatronShotEntity blade = new PatronShotEntity(level(), this, SpellElement.AIR, dmg(7f, 5f), new ItemStack(Items.FEATHER));
            Vec3 from = position().add(0, getBbHeight() * 0.6, 0);
            blade.setPos(from.x, from.y, from.z);
            Vec3 to = target.getBoundingBox().getCenter().subtract(from);
            blade.shoot(to.x, to.y + d * 0.04, to.z, 1.8f, 0.5f);
            level().addFreshEntity(blade);
            playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.5f, 1.5f);
        }
    }

    /** Atravessa o alvo num risco de vento. */
    private void dash(ServerLevel server, LivingEntity target)
    {
        Vec3 from = position();
        Vec3 dir = target.position().subtract(from).multiply(1, 0, 1).normalize();
        double len = Math.min(11, distanceTo(target) + 3);
        Vec3 to = from.add(dir.scale(len));
        while (len > 1 && !level().noCollision(this, getBoundingBox().move(to.subtract(from))))
        {
            len -= 0.5;
            to = from.add(dir.scale(len));
        }
        playAnim(DASH);
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 2f, 1.2f);
        playSound(SoundEvents.ELYTRA_FLYING, 0.8f, 2f);
        for (double s = 0; s <= len; s += 0.5)
        {
            Vec3 p = from.add(dir.scale(s)).add(0, 0.6, 0);
            server.sendParticles(ParticleTypes.CLOUD, p.x, p.y, p.z, 1, 0.1, 0.2, 0.1, 0.01);
            server.sendParticles(SpellFx.mote(SpellElement.AIR, 1f), p.x, p.y, p.z, 2, 0.2, 0.3, 0.2, 0);
        }
        AABB path = getBoundingBox().expandTowards(to.subtract(from)).inflate(1.2);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, path, this::canHarm))
        {
            strike(e, 10f, 6.5f);
            e.setDeltaMovement(e.getDeltaMovement().add(0, 0.5, 0));
            e.hurtMarked = true;
        }
        teleportTo(to.x, to.y, to.z);
        lookAt(target, 360f, 90f);
    }

    private void cycloneTick(ServerLevel server)
    {
        int t = CYCLONE_TICKS - cycloneLeft;
        for (int i = 0; i < 4; i++)
        {
            double a = t * 0.6 + i * Math.PI / 2, r = 1.5 + (i % 2) * 1.5, y = (t % 10) * 0.25;
            server.sendParticles(ParticleTypes.CLOUD, getX() + Math.cos(a) * r, getY() + y, getZ() + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
        for (LivingEntity e : foes(6))
        {
            Vec3 in = position().subtract(e.position()).multiply(1, 0, 1);
            Vec3 side = new Vec3(-in.z, 0, in.x).normalize().scale(0.15);
            e.setDeltaMovement(e.getDeltaMovement().add(in.normalize().scale(0.12)).add(side));
            e.hurtMarked = true;
            if (t % 10 == 0)
                strike(e, 3f, 2f);
        }
        if (t % 10 == 0)
            playSound(SoundEvents.ELYTRA_FLYING, 1f, 1.4f);
        if (cycloneLeft == 0)
        {
            playSound(SoundEvents.FIREWORK_ROCKET_LARGE_BLAST, 2f, 0.8f);
            for (LivingEntity e : foes(4))
            {
                strike(e, 6f, 4f);
                e.setDeltaMovement(e.getDeltaMovement().add(0, 1.1, 0));
                e.hurtMarked = true;
            }
        }
    }

    /** Sobe, gira lá em cima e cai: o impacto espalha todos. */
    private void diveTick(ServerLevel server)
    {
        int t = DIVE_TICKS - diveLeft;
        server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.5, getZ(), 2, 0.3, 0.3, 0.3, 0.01);
        if (t == 12)
        {
            setDeltaMovement(getDeltaMovement().multiply(0.5, 0, 0.5).add(0, -1.8, 0));
            hasImpulse = true;
        }
        if (t > 12 && (onGround() || diveLeft == 0))
        {
            diveLeft = 0;
            server.sendParticles(SpellFx.shockwave(SpellElement.AIR, true, 5f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 0.3, getZ(), 3, 1, 0.2, 1, 0);
            playSound(SoundEvents.GENERIC_EXPLODE, 1.2f, 1.5f);
            for (LivingEntity e : foes(5))
            {
                strike(e, 12f, 8f);
                Vec3 out = e.position().subtract(position()).multiply(1, 0, 1).normalize();
                e.setDeltaMovement(e.getDeltaMovement().add(out.x * 1.4, 0.6, out.z * 1.4));
                e.hurtMarked = true;
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        playAnim(SWING);
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
        {
            Vec3 out = living.position().subtract(position()).multiply(1, 0, 1).normalize();
            living.setDeltaMovement(living.getDeltaMovement().add(out.x * 0.6, 0.3, out.z * 0.6));
            living.hurtMarked = true;
        }
        return hit;
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide && !isFallen() && random.nextInt(6) == 0)
            level().addParticle(ParticleTypes.CLOUD, getRandomX(0.8), getY() + 0.2, getRandomZ(0.8), 0, 0.02, 0);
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
        return 1.3f;
    }
}

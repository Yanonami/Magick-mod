package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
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
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

/**
 * Patrono da Água: criaturinha de concha em espiral, olhos enormes, orelhas longas, nadadeiras de
 * tartaruga na frente e tentáculos de lula atrás. Anda devagar em terra; na água nada de verdade
 * (não boia até a superfície), inclinando o corpo para onde vai e batendo as nadadeiras.
 * Ataques:
 * - Tentáculos (corpo a corpo): agarra, puxa para perto e prende.
 * - Bolha d'água: estoura no alvo, fere e deixa lento.
 * - Maré: uma onda à frente que fere, apaga o fogo e empurra para longe.
 * - Gêiser: o chão sob o alvo borbulha e, logo depois, uma coluna d'água o arremessa para o alto.
 * - Redemoinho: rodopia e cria um redemoinho que arrasta e gira tudo em volta (maior na água).
 * - Nuvem de Tinta: jato de tinta de lula que cega, escurece e enfraquece quem está na frente.
 * - Investida: dispara como um jato d'água contra o alvo (bem mais rápido na água).
 * - Concha: quando está fraco, se fecha na concha: quase não sofre dano e se cura.
 * - Aura: o dono respira debaixo d'água e nada como um golfinho; monstros por perto ficam lentos.
 */
public class WaterPatronEntity extends PatronEntity
{
    private static final byte BUBBLE_EVENT = 60, TIDE_EVENT = 61, SHELL_EVENT = 62, GRAB_EVENT = 64,
            GEYSER_EVENT = 65, WHIRL_EVENT = 66, INK_EVENT = 67, CHARGE_EVENT = 68;
    public static final int BUBBLE_TICKS = 14, TIDE_TICKS = 24, SHELL_TICKS = 70, GRAB_TICKS = 16,
            GEYSER_TICKS = 22, WHIRL_TICKS = 50, INK_TICKS = 18, CHARGE_TICKS = 16;
    private static final int GEYSER_DELAY = 16;

    private int bubbleCooldown = 30, tideCooldown = 100, shellCooldown = 200, geyserCooldown = 80, whirlCooldown = 160,
            inkCooldown = 120, chargeCooldown = 60;
    private int shellLeft, tideLeft, whirlLeft, chargeLeft, geyserLeft;
    private Vec3 geyserAt, chargeDir;
    private final Set<Integer> chargeHit = new HashSet<>();

    private int bubbleStart = Integer.MIN_VALUE / 2, tideStart = Integer.MIN_VALUE / 2, shellStart = Integer.MIN_VALUE / 2,
            grabStart = Integer.MIN_VALUE / 2, geyserStart = Integer.MIN_VALUE / 2, whirlStart = Integer.MIN_VALUE / 2,
            inkStart = Integer.MIN_VALUE / 2, chargeStart = Integer.MIN_VALUE / 2;
    private float swimPitch, swimPitchO;

    public WaterPatronEntity(EntityType<? extends WaterPatronEntity> type, Level level)
    {
        super(type, level, BossEvent.BossBarColor.BLUE);
        setPathfindingMalus(BlockPathTypes.WATER, 0f);
        moveControl = new WaterPatronMoveControl(this);
        lookControl = new SmoothSwimmingLookControl(this, 20);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 280)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ATTACK_KNOCKBACK, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.7)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    /** Raríssimo, no mar, e nunca dois patronos da água perto um do outro. */
    public static boolean checkSpawn(EntityType<WaterPatronEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (reason == MobSpawnType.SPAWNER || reason == MobSpawnType.SPAWN_EGG)
            return true;
        return level.getDifficulty() != Difficulty.PEACEFUL && level.getFluidState(pos).is(FluidTags.WATER)
                && random.nextInt(60) == 0
                && level.getEntitiesOfClass(WaterPatronEntity.class, new AABB(pos).inflate(256)).isEmpty();
    }

    @Override
    protected void registerGoals()
    {
        super.registerGoals();
        // Sem a "boia": ela fazia o patrono subir e sair da água o tempo todo.
        goalSelector.removeAllGoals(goal -> goal instanceof FloatGoal || goal instanceof WaterAvoidingRandomStrollGoal);
        getNavigation().setCanFloat(false);
        goalSelector.addGoal(5, new RandomSwimmingGoal(this, 1.0, 30)
        {
            @Override
            public boolean canUse()
            {
                return !isBonded() && super.canUse();
            }
        });
    }

    @Override
    protected PathNavigation createNavigation(Level level)
    {
        return new AmphibiousPathNavigation(this, level);
    }

    @Override
    public boolean canBreatheUnderwater()
    {
        return true;
    }

    @Override
    public boolean isPushedByFluid()
    {
        return false;
    }

    @Override
    public int getMaxAirSupply()
    {
        return 6000;
    }

    @Override
    public void travel(Vec3 input)
    {
        if (isControlledByLocalInstance() && isInWater())
        {
            moveRelative(getSpeed(), input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.9));
            // Na beirada, dá um impulso para subir e sair da água.
            if (horizontalCollision && (getNavigation().isInProgress() || getTarget() != null))
                setDeltaMovement(getDeltaMovement().x, 0.3, getDeltaMovement().z);
            // Parado, afunda devagar até o fundo em vez de boiar.
            if (getTarget() == null && getNavigation().isDone())
                setDeltaMovement(getDeltaMovement().add(0, -0.004, 0));
        }
        else
            super.travel(input);
    }

    @Override
    public SpellElement element()
    {
        return SpellElement.WATER;
    }

    @Override
    protected double bondedMaxHealth()
    {
        return 110;
    }

    @Override
    protected void ownerAura(Player owner)
    {
        if (owner.isInWater())
        {
            owner.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 60, 0, true, false, true));
            owner.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 60, 0, true, false, true));
        }
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, owner.getBoundingBox().inflate(4), e -> e instanceof Enemy && canHarm(e)))
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0), this);
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.DRIPPING_WATER, owner.getX(), owner.getY() + 1.8, owner.getZ(), 2, 0.4, 0.1, 0.4, 0);
    }

    @Override
    protected void wildAura()
    {
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(4), this::canHarm))
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0), this);
    }

    public boolean isShelled()
    {
        return shellLeft > 0;
    }

    private float dmg(float wild, float bonded)
    {
        return isBonded() ? bonded : wild;
    }

    // ---------- ataques ----------

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        bubbleCooldown = Math.max(0, bubbleCooldown - 1);
        tideCooldown = Math.max(0, tideCooldown - 1);
        shellCooldown = Math.max(0, shellCooldown - 1);
        geyserCooldown = Math.max(0, geyserCooldown - 1);
        whirlCooldown = Math.max(0, whirlCooldown - 1);
        inkCooldown = Math.max(0, inkCooldown - 1);
        chargeCooldown = Math.max(0, chargeCooldown - 1);
        if (!(level() instanceof ServerLevel server))
            return;

        // O gêiser continua sozinho, mesmo enquanto ele faz outra coisa.
        if (geyserLeft > 0)
            geyserTick(server);

        if (shellLeft > 0)
        {
            shellLeft--;
            getNavigation().stop();
            if (shellLeft % 10 == 0)
                heal(isBonded() ? 3f : 5f);
            return;
        }
        if (tideLeft > 0)
        {
            tideLeft--;
            getNavigation().stop();
            if (tideLeft % 4 == 0)
                tidePulse(3 - tideLeft / 4);
            return;
        }
        if (whirlLeft > 0)
        {
            whirlLeft--;
            getNavigation().stop();
            whirlTick(server);
            return;
        }
        if (chargeLeft > 0)
        {
            chargeLeft--;
            chargeTick(server);
            return;
        }
        if (shellCooldown == 0 && getHealth() < getMaxHealth() * 0.4f && getTarget() != null)
        {
            shellCooldown = 400;
            shellLeft = SHELL_TICKS;
            level().broadcastEntityEvent(this, SHELL_EVENT);
            playSound(SoundEvents.SHULKER_CLOSE, 1.5f, 0.7f);
            return;
        }
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive())
            return;
        double d = distanceTo(target);
        boolean sees = hasLineOfSight(target);
        float pace = isBonded() ? 1f : 0.8f;
        if (!sees)
            return;

        if (d < 7)
        {
            // Perto: redemoinho, tinta ou maré (o que estiver pronto, um de cada vez).
            int pick = random.nextInt(3);
            for (int k = 0; k < 3; k++, pick = (pick + 1) % 3)
            {
                if (pick == 0 && whirlCooldown == 0 && d < 5)
                {
                    whirlCooldown = (int) (260 * pace) + random.nextInt(60);
                    whirlLeft = WHIRL_TICKS;
                    level().broadcastEntityEvent(this, WHIRL_EVENT);
                    playSound(SoundEvents.TRIDENT_RIPTIDE_3, 2f, 0.7f);
                    return;
                }
                if (pick == 1 && inkCooldown == 0)
                {
                    inkCooldown = (int) (220 * pace) + random.nextInt(60);
                    lookAt(target, 360f, 90f);
                    level().broadcastEntityEvent(this, INK_EVENT);
                    inkSpray(server, target);
                    return;
                }
                if (pick == 2 && tideCooldown == 0)
                {
                    tideCooldown = (int) (150 * pace) + random.nextInt(40);
                    tideLeft = 12;
                    level().broadcastEntityEvent(this, TIDE_EVENT);
                    playSound(SoundEvents.GENERIC_SPLASH, 2f, 0.6f);
                    playSound(SoundEvents.TRIDENT_RIPTIDE_2, 1.5f, 0.8f);
                    return;
                }
            }
        }
        if (d > 4 && d < 16 && chargeCooldown == 0 && random.nextInt(3) == 0)
        {
            chargeCooldown = (int) ((isInWater() ? 120 : 180) * pace) + random.nextInt(40);
            chargeLeft = CHARGE_TICKS;
            chargeDir = target.getBoundingBox().getCenter().subtract(position().add(0, getBbHeight() * 0.5, 0)).normalize();
            if (!isInWater())
                chargeDir = new Vec3(chargeDir.x, Math.max(0.15, chargeDir.y), chargeDir.z).normalize();
            chargeHit.clear();
            level().broadcastEntityEvent(this, CHARGE_EVENT);
            playSound(SoundEvents.TRIDENT_RIPTIDE_1, 2f, 1f);
            return;
        }
        if (d > 3 && d < 22 && geyserCooldown == 0 && geyserLeft == 0)
        {
            geyserCooldown = (int) (170 * pace) + random.nextInt(50);
            geyserLeft = GEYSER_DELAY + 6;
            geyserAt = target.position();
            level().broadcastEntityEvent(this, GEYSER_EVENT);
            playSound(SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_INSIDE, 2f, 0.8f);
            return;
        }
        if (bubbleCooldown == 0 && d > 3 && d < 22)
        {
            bubbleCooldown = (int) (45 * pace) + random.nextInt(20);
            level().broadcastEntityEvent(this, BUBBLE_EVENT);
            PatronBubbleEntity bubble = new PatronBubbleEntity(level(), this, dmg(8f, 6f));
            Vec3 mouth = position().add(Vec3.directionFromRotation(0, yBodyRot).scale(0.6)).add(0, 0.6, 0);
            bubble.setPos(mouth.x, mouth.y, mouth.z);
            Vec3 to = target.getEyePosition().subtract(mouth);
            bubble.shoot(to.x, to.y, to.z, 1.1f, 1f);
            level().addFreshEntity(bubble);
            playSound(SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, 2f, 1.4f);
        }
    }

    /** Cada pulso da maré avança mais longe: fere, apaga o fogo e empurra para longe. */
    private void tidePulse(int step)
    {
        Vec3 look = Vec3.directionFromRotation(0, getYHeadRot());
        double reach = 2 + step * 1.8;
        if (level() instanceof ServerLevel server)
            for (int i = -3; i <= 3; i++)
            {
                Vec3 side = new Vec3(-look.z, 0, look.x).scale(i * 0.5);
                Vec3 at = position().add(look.scale(reach)).add(side);
                server.sendParticles(ParticleTypes.SPLASH, at.x, at.y + 0.3, at.z, 8, 0.2, 0.3, 0.2, 0.1);
                server.sendParticles(SpellFx.mote(SpellElement.WATER, 1.2f), at.x, at.y + 0.6, at.z, 1, 0.1, 0.2, 0.1, 0.02);
            }
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(reach + 1), this::canHarm))
        {
            Vec3 to = e.position().subtract(position()).multiply(1, 0, 1);
            double dist = to.length();
            if (dist > reach + 1 || dist < 0.01 || to.normalize().dot(look.multiply(1, 0, 1).normalize()) < 0.45)
                continue;
            if (e.invulnerableTime > 10)
                continue;
            e.hurt(damageSources().mobAttack(this), dmg(6f, 4f));
            e.clearFire();
            Vec3 out = to.normalize();
            e.setDeltaMovement(e.getDeltaMovement().add(out.x * 1.1, 0.35, out.z * 1.1));
            e.hurtMarked = true;
        }
    }

    /** Gêiser: o chão borbulha onde o alvo estava e, depois, uma coluna d'água o arremessa. */
    private void geyserTick(ServerLevel server)
    {
        geyserLeft--;
        int t = GEYSER_DELAY + 6 - geyserLeft;
        Vec3 at = geyserAt;
        if (t < GEYSER_DELAY)
        {
            // Aviso: um círculo borbulhando (dá para fugir).
            for (int i = 0; i < 6; i++)
            {
                double a = random.nextDouble() * Math.PI * 2, r = random.nextDouble() * 1.4;
                server.sendParticles(ParticleTypes.BUBBLE_POP, at.x + Math.cos(a) * r, at.y + 0.1, at.z + Math.sin(a) * r, 1, 0, 0.05, 0, 0.02);
            }
            server.sendParticles(ParticleTypes.SPLASH, at.x, at.y + 0.1, at.z, 6, 0.8, 0, 0.8, 0.05);
            if (t % 5 == 0)
                server.playSound(null, at.x, at.y, at.z, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, getSoundSource(), 1.5f, 0.6f + t * 0.03f);
            return;
        }
        if (t == GEYSER_DELAY)
        {
            server.playSound(null, at.x, at.y, at.z, SoundEvents.PLAYER_SPLASH_HIGH_SPEED, getSoundSource(), 2f, 0.6f);
            server.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_EXPLODE, getSoundSource(), 0.6f, 1.6f);
            server.sendParticles(SpellFx.shockwave(SpellElement.WATER, true, 2f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(1.6, 0, 1.6).expandTowards(0, 5, 0), this::canHarm))
            {
                e.hurt(damageSources().mobAttack(this), dmg(8f, 5f));
                e.clearFire();
                e.setDeltaMovement(e.getDeltaMovement().x * 0.3, 1.15, e.getDeltaMovement().z * 0.3);
                e.hurtMarked = true;
            }
        }
        // A coluna d'água subindo.
        for (int y = 0; y < 10; y++)
        {
            double h = y * 0.55;
            server.sendParticles(ParticleTypes.SPLASH, at.x, at.y + h, at.z, 6, 0.45, 0.2, 0.45, 0.05);
            server.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, at.x, at.y + h, at.z, 2, 0.3, 0.2, 0.3, 0.05);
        }
        server.sendParticles(ParticleTypes.FALLING_WATER, at.x, at.y + 5.5, at.z, 12, 1.2, 0.2, 1.2, 0);
        server.sendParticles(SpellFx.mote(SpellElement.WATER, 1.3f), at.x, at.y + 2.5, at.z, 3, 0.4, 1.5, 0.4, 0.05);
    }

    /** Redemoinho: arrasta e gira tudo em volta, ferindo aos poucos. */
    private void whirlTick(ServerLevel server)
    {
        double radius = isInWater() ? 9 : 6;
        int t = WHIRL_TICKS - whirlLeft;
        for (int i = 0; i < 4; i++)
        {
            double a = t * 0.5 + i * Math.PI / 2, r = 1 + (t % 12) / 12.0 * (radius - 1);
            server.sendParticles(isInWater() ? ParticleTypes.BUBBLE : ParticleTypes.SPLASH,
                    getX() + Math.cos(a) * r, getY() + 0.3 + i * 0.25, getZ() + Math.sin(a) * r, 3, 0.1, 0.1, 0.1, 0.02);
            server.sendParticles(SpellFx.mote(SpellElement.WATER, 1f), getX() + Math.cos(-a) * r * 0.6, getY() + 0.8, getZ() + Math.sin(-a) * r * 0.6, 1, 0, 0, 0, 0);
        }
        if (t % 10 == 0)
            playSound(SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, 2f, 0.8f);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(radius, 2, radius), this::canHarm))
        {
            Vec3 to = position().subtract(e.position()).multiply(1, 0, 1);
            double dist = to.length();
            if (dist > radius || dist < 0.05)
                continue;
            Vec3 in = to.normalize();
            Vec3 around = new Vec3(-in.z, 0, in.x);
            double pull = dist > 1.6 ? 0.09 : -0.05;
            e.setDeltaMovement(e.getDeltaMovement().scale(0.6).add(around.scale(0.22)).add(in.scale(pull)).add(0, e.isInWater() ? 0.02 : 0, 0));
            e.hurtMarked = true;
            if (t % 10 == 0)
            {
                e.hurt(damageSources().mobAttack(this), dmg(3f, 2f));
                e.clearFire();
            }
        }
    }

    /** Nuvem de tinta: um jato em cone que cega, escurece e enfraquece. */
    private void inkSpray(ServerLevel server, LivingEntity target)
    {
        Vec3 eye = position().add(0, 0.7, 0);
        Vec3 dir = target.getEyePosition().subtract(eye).normalize();
        for (int i = 1; i <= 8; i++)
        {
            Vec3 at = eye.add(dir.scale(i));
            double spread = 0.15 + i * 0.12;
            server.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y, at.z, 10, spread, spread, spread, 0.02);
            if (i % 2 == 0)
                server.sendParticles(ParticleTypes.GLOW_SQUID_INK, at.x, at.y, at.z, 2, spread, spread, spread, 0.01);
        }
        playSound(SoundEvents.SQUID_SQUIRT, 2f, 0.6f);
        playSound(SoundEvents.GLOW_SQUID_SQUIRT, 1.5f, 0.8f);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(9), this::canHarm))
        {
            Vec3 to = e.getEyePosition().subtract(eye);
            if (to.length() > 9 || to.normalize().dot(dir) < 0.75)
                continue;
            e.hurt(damageSources().mobAttack(this), dmg(3f, 2f));
            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0), this);
            e.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0), this);
            e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 0), this);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), this);
        }
    }

    /** Investida: dispara como um jato d'água e atropela quem estiver no caminho. */
    private void chargeTick(ServerLevel server)
    {
        if (chargeDir == null)
            return;
        double speed = isInWater() ? 1.25 : 0.85;
        Vec3 v = chargeDir.scale(speed);
        if (!isInWater())
            v = new Vec3(v.x, Math.max(getDeltaMovement().y, chargeLeft > CHARGE_TICKS - 3 ? v.y : getDeltaMovement().y), v.z);
        setDeltaMovement(v);
        hurtMarked = true;
        getNavigation().stop();
        float yaw = (float) (Mth.atan2(chargeDir.z, chargeDir.x) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        Vec3 back = position().subtract(chargeDir.scale(0.8)).add(0, 0.5, 0);
        server.sendParticles(isInWater() ? ParticleTypes.BUBBLE : ParticleTypes.SPLASH, back.x, back.y, back.z, 8, 0.2, 0.2, 0.2, 0.05);
        server.sendParticles(ParticleTypes.CLOUD, back.x, back.y, back.z, 1, 0.1, 0.1, 0.1, 0.01);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.6), this::canHarm))
        {
            if (!chargeHit.add(e.getId()))
                continue;
            e.hurt(damageSources().mobAttack(this), dmg(10f, 7f));
            e.setDeltaMovement(e.getDeltaMovement().add(chargeDir.x * 1.3, 0.45, chargeDir.z * 1.3));
            e.hurtMarked = true;
            playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 1.5f, 0.6f);
            server.sendParticles(ParticleTypes.SPLASH, e.getX(), e.getY() + 1, e.getZ(), 30, 0.4, 0.4, 0.4, 0.2);
            chargeLeft = Math.min(chargeLeft, 2);
        }
        if (horizontalCollision)
            chargeLeft = 0;
    }

    @Override
    public boolean doHurtTarget(Entity target)
    {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living)
        {
            // Os tentáculos agarram e puxam para perto.
            level().broadcastEntityEvent(this, GRAB_EVENT);
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, 3), this);
            Vec3 in = position().subtract(target.position()).multiply(1, 0, 1);
            if (in.lengthSqr() > 1)
            {
                in = in.normalize().scale(0.35);
                target.setDeltaMovement(target.getDeltaMovement().add(in.x, 0.05, in.z));
                target.hurtMarked = true;
            }
            playSound(SoundEvents.SLIME_ATTACK, 1f, 0.6f);
        }
        return hit;
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        if (isShelled())
        {
            amount *= 0.2f;
            playSound(SoundEvents.SHULKER_HURT_CLOSED, 1f, 0.8f);
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;                                                                            // o gêiser e a investida o jogam longe
    }

    // ---------- cliente ----------

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (!level().isClientSide)
            return;
        // Nadando, o corpo inclina para onde ele vai.
        swimPitchO = swimPitch;
        Vec3 v = getDeltaMovement();
        double horizontal = v.horizontalDistance();
        float goal = isInWater() && !isFallen() && (horizontal > 0.02 || Math.abs(v.y) > 0.03)
                ? Mth.clamp((float) (Mth.atan2(v.y, Math.max(horizontal, 0.02)) * Mth.RAD_TO_DEG), -60f, 60f) : 0f;
        swimPitch += (goal - swimPitch) * 0.15f;
        if (isFallen())
            return;
        if (random.nextInt(8) == 0)
            level().addParticle(ParticleTypes.DRIPPING_WATER, getRandomX(0.5), getY() + 0.9, getRandomZ(0.5), 0, 0, 0);
        if (isInWater() && random.nextInt(3) == 0)
            level().addParticle(ParticleTypes.BUBBLE, getRandomX(0.6), getY() + 0.5, getRandomZ(0.6), 0, 0.05, 0);
    }

    @Override
    public float renderPitch(float partialTick)
    {
        return Mth.lerp(partialTick, swimPitchO, swimPitch);
    }

    @Override
    public float renderSpin(float partialTick)
    {
        float t = tickCount + partialTick - whirlStart;
        if (t < 0f || t > WHIRL_TICKS)
            return 0f;
        // Acelera no começo, desacelera no fim; termina numa volta inteira para não "pular".
        float p = t / WHIRL_TICKS;
        float eased = p * p * (3f - 2f * p);
        return eased * 360f * 7f;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        switch (id)
        {
            case BUBBLE_EVENT -> bubbleStart = tickCount;
            case TIDE_EVENT -> tideStart = tickCount;
            case SHELL_EVENT -> shellStart = tickCount;
            case GRAB_EVENT -> grabStart = tickCount;
            case GEYSER_EVENT -> geyserStart = tickCount;
            case WHIRL_EVENT -> whirlStart = tickCount;
            case INK_EVENT -> inkStart = tickCount;
            case CHARGE_EVENT -> chargeStart = tickCount;
            default -> super.handleEntityEvent(id);
        }
    }

    private static float progress(float age, int start, float length)
    {
        float t = (age - start) / length;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    public float bubbleAnim(float age)
    {
        return progress(age, bubbleStart, BUBBLE_TICKS);
    }

    public float tideAnim(float age)
    {
        return progress(age, tideStart, TIDE_TICKS);
    }

    public float shellAnim(float age)
    {
        return progress(age, shellStart, SHELL_TICKS);
    }

    public float grabAnim(float age)
    {
        return progress(age, grabStart, GRAB_TICKS);
    }

    public float geyserAnim(float age)
    {
        return progress(age, geyserStart, GEYSER_TICKS);
    }

    public float whirlAnim(float age)
    {
        return progress(age, whirlStart, WHIRL_TICKS);
    }

    public float inkAnim(float age)
    {
        return progress(age, inkStart, INK_TICKS);
    }

    public float chargeAnim(float age)
    {
        return progress(age, chargeStart, CHARGE_TICKS);
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return isFallen() ? null : SoundEvents.AXOLOTL_IDLE_AIR;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.AXOLOTL_HURT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.AXOLOTL_DEATH;
    }

    @Override
    public float getVoicePitch()
    {
        return 0.8f;
    }
}

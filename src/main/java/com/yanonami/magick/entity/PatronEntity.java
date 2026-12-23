package com.yanonami.magick.entity;

import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.skill.Skills;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.BossEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.Optional;
import java.util.UUID;

/**
 * Base dos Patronos, os dez guardiões dos elementos. Um patrono pode ser:
 * - Selvagem: nasce raríssimo, luta como um chefe (com barra de chefe). Quando a vida acaba ele
 *   não morre: fica caído no chão. Clicando com o direito, o jogador tenta conquistá-lo (o minijogo
 *   dos selos); são só 3 tentativas por patrono. Se todas falharem, ele morre e deixa um fragmento
 *   (4 fragmentos também dão o patrono). Se ninguém o conquistar, depois de um tempo ele se reergue.
 * - Ligado a um jogador: segue o dono para sempre, luta por ele e nunca o ataca. Não é salvo no
 *   mapa: o PatronManager o recria ao lado do dono. Se morrer, só volta com o ritual do altar.
 */
public abstract class PatronEntity extends PathfinderMob implements net.minecraft.world.entity.PlayerRideableJumping
{
    private static final EntityDataAccessor<Optional<UUID>> OWNER = SynchedEntityData.defineId(PatronEntity.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Boolean> FALLEN = SynchedEntityData.defineId(PatronEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ATTEMPTS = SynchedEntityData.defineId(PatronEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SACRIFICE = SynchedEntityData.defineId(PatronEntity.class, EntityDataSerializers.INT);
    /** Duração do sacrifício e o momento em que a adaga desce. */
    public static final int SACRIFICE_TICKS = 200;
    /** Fases do sacrifício: lâminas surgem, cravam, golpe final, colapso e clarão. */
    public static final int SAC_BLADES = 40, SAC_STABS = 84, SAC_STRIKE = 106, SAC_COLLAPSE = 160, SAC_FLASH = 188;
    private int sacrificeClientStart = Integer.MIN_VALUE;
    private static final EntityDataAccessor<Integer> FUR_COLOR = SynchedEntityData.defineId(PatronEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> MANE_COLOR = SynchedEntityData.defineId(PatronEntity.class, EntityDataSerializers.INT);
    public static final int MAX_ATTEMPTS = 3, FALLEN_TICKS = 20 * 60 * 5;

    private final MiniBossBar bossBar;
    private int fallenTicks;

    protected PatronEntity(EntityType<? extends PatronEntity> type, Level level, BossEvent.BossBarColor color)
    {
        super(type, level);
        bossBar = new MiniBossBar(this, color, 48);
        setPersistenceRequired();
        setMaxUpStep(1.1f);
    }

    public abstract SpellElement element();

    /** Vida máxima quando ligado a um jogador (a selvagem vem dos atributos). */
    protected abstract double bondedMaxHealth();

    /** Efeito passivo em volta do dono, a cada segundo. */
    protected abstract void ownerAura(Player owner);

    /** Efeito passivo do patrono selvagem, a cada segundo. */
    protected abstract void wildAura();

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(OWNER, Optional.empty());
        entityData.define(FALLEN, false);
        entityData.define(ATTEMPTS, MAX_ATTEMPTS);
        entityData.define(SACRIFICE, 0);
        entityData.define(FUR_COLOR, -1);
        entityData.define(MANE_COLOR, -1);
    }

    // ---------- estado ----------

    public boolean isBonded()
    {
        return entityData.get(OWNER).isPresent();
    }

    public @Nullable UUID ownerId()
    {
        return entityData.get(OWNER).orElse(null);
    }

    public @Nullable Player getOwner()
    {
        UUID id = ownerId();
        return id == null ? null : level().getPlayerByUUID(id);
    }

    public boolean isFallen()
    {
        return entityData.get(FALLEN);
    }

    public int attemptsLeft()
    {
        return entityData.get(ATTEMPTS);
    }

    /** Cor escolhida pelo dono para a pelagem (-1 = a original). */
    public int furColor()
    {
        return entityData.get(FUR_COLOR);
    }

    /** Cor escolhida pelo dono para a juba (-1 = a original). */
    public int maneColor()
    {
        return entityData.get(MANE_COLOR);
    }

    public boolean isSacrificing()
    {
        return entityData.get(SACRIFICE) > 0;
    }

    /**
     * Ticks desde o começo do sacrifício (com fração, para animar), ou 0 se não está sendo
     * sacrificado. No cliente conta pelo próprio relógio, para a animação não tremer.
     */
    public float sacrificeTime(float partialTick)
    {
        int t = entityData.get(SACRIFICE);
        if (t <= 0)
        {
            sacrificeClientStart = Integer.MIN_VALUE;
            return 0f;
        }
        if (!level().isClientSide)
            return t + partialTick;
        if (sacrificeClientStart == Integer.MIN_VALUE)
            sacrificeClientStart = tickCount - t;
        return Math.min(SACRIFICE_TICKS, tickCount + partialTick - sacrificeClientStart);
    }

    private static float ease(float x)
    {
        x = Mth.clamp(x, 0f, 1f);
        return x * x * (3f - 2f * x);
    }

    /** Quanto o patrono flutua (em blocos) no instante t do sacrifício. */
    public static float sacrificeRise(float t)
    {
        if (t < SAC_BLADES)
            return 0.6f * ease(t / SAC_BLADES);
        if (t < SAC_STRIKE)
            return 0.6f + 0.08f * Mth.sin((t - SAC_BLADES) * 0.15f);
        return 0.6f + 1.6f * ease((t - SAC_STRIKE) / (SAC_COLLAPSE - SAC_STRIKE));
    }

    /** Giro do corpo (graus): devagar no começo, cada vez mais rápido depois do golpe. */
    public static float sacrificeSpin(float t)
    {
        float spin = t * 2f;
        if (t > SAC_STRIKE)
            spin += (t - SAC_STRIKE) * (t - SAC_STRIKE) * 0.35f;
        return spin;
    }

    /** Tamanho (1 = normal): no colapso ele encolhe até virar um ponto de luz. */
    public static float sacrificeShrink(float t)
    {
        return t < SAC_COLLAPSE ? 1f : Math.max(0.03f, 1f - ease((t - SAC_COLLAPSE) / (SAC_FLASH - SAC_COLLAPSE)));
    }

    /** Quando a lâmina k (das 6 pequenas) aparece e quando ela crava. */
    public static int sacrificeBladeAppear(int k)
    {
        return SAC_BLADES + k * 6;
    }

    public static int sacrificeBladeStab(int k)
    {
        return SAC_STABS + k * 3;
    }

    // ---------- ajudas para os ataques ----------

    /** Dano de um ataque: selvagem bate mais forte que ao lado do dono. */
    protected float dmg(float wild, float bonded)
    {
        if (!isBonded())
            return wild;
        Player owner = getOwner();
        return owner == null ? bonded : (float) (bonded * Skills.patronDamageMult(owner, element()));
    }

    /**
     * Se pode usar a habilidade "slot": o selvagem usa todas; o do jogador, a primeira (0) e as liberadas
     * no ramo dele na árvore de habilidades.
     */
    protected boolean can(int slot)
    {
        if (!isBonded())
            return true;
        Player owner = getOwner();
        return owner != null && Skills.patronAbility(owner, element(), slot);
    }

    /** Recargas: ao lado do dono, os ataques voltam um pouco mais devagar que selvagem. */
    protected int pace(int ticks)
    {
        return (int) (ticks * (isBonded() ? 1f : 0.8f)) + random.nextInt(Math.max(1, ticks / 4));
    }

    /** Inimigos (quem ele pode ferir) a até "radius" blocos. */
    protected java.util.List<LivingEntity> foes(double radius)
    {
        return level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(radius),
                e -> e.distanceToSqr(this) <= radius * radius && canHarm(e));
    }

    /** Inimigos a até "radius" blocos de um ponto. */
    protected java.util.List<LivingEntity> foesAt(Vec3 at, double radius)
    {
        return level().getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(at, at).inflate(radius),
                e -> e.position().distanceToSqr(at) <= radius * radius && canHarm(e));
    }

    /** Se o alvo está no cone à frente (direção "dir", alcance e cosseno do meio-ângulo). */
    protected boolean inCone(LivingEntity e, Vec3 dir, double range, double cos)
    {
        Vec3 to = e.getBoundingBox().getCenter().subtract(position().add(0, getBbHeight() * 0.5, 0));
        return to.length() <= range && to.normalize().dot(dir.normalize()) >= cos;
    }

    /** Fere com um ataque do patrono. */
    protected boolean strike(LivingEntity e, float wild, float bonded)
    {
        return e.hurt(damageSources().mobAttack(this), dmg(wild, bonded));
    }

    // ---------- animações genéricas (eventos 70..79) ----------

    private final int[] animStart = new int[10];
    {
        java.util.Arrays.fill(animStart, Integer.MIN_VALUE / 2);
    }

    /** Servidor: toca a animação "id" (0..9) em todos os clientes. */
    protected void playAnim(int id)
    {
        level().broadcastEntityEvent(this, (byte) (70 + id));
    }

    /** Cliente: progresso (0..1) da animação "id", que dura "length" ticks; 0 fora dela. */
    public float anim(int id, float age, float length)
    {
        float t = (age - animStart[id]) / length;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id >= 70 && id < 80)
            animStart[id - 70] = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Cliente: giro extra do corpo (graus), para ataques em que o patrono rodopia. */
    public float renderSpin(float partialTick)
    {
        return 0f;
    }

    /** Cliente: inclinação do corpo (graus; negativo = nariz para baixo), para quem nada. */
    public float renderPitch(float partialTick)
    {
        return 0f;
    }

    /** O dono usou a Adaga Sacrificial: começa o sacrifício. */
    /** O altar de sacrifício onde a cerimônia acontece (só no servidor). */
    private @org.jetbrains.annotations.Nullable BlockPos sacrificeAltar;

    public boolean startSacrifice(ServerPlayer by, BlockPos altar)
    {
        if (!isBonded() || isSacrificing() || isFallen() || !by.getUUID().equals(ownerId()))
            return false;
        // Levado para cima do altar.
        sacrificeAltar = altar;
        if (level() instanceof ServerLevel server)
            server.sendParticles(SpellFx.mote(element(), 1.2f), getX(), getY() + 0.8, getZ(), 30, 0.4, 0.6, 0.4, 0.05);
        teleportTo(altar.getX() + 0.5, altar.getY() + 1, altar.getZ() + 0.5);
        setYRot(by.getYRot() + 180f);
        yBodyRot = getYRot();
        entityData.set(SACRIFICE, 1);
        setTarget(null);
        getNavigation().stop();
        playSound(SoundEvents.BEACON_DEACTIVATE, 1.5f, 0.6f);
        return true;
    }

    /**
     * O sacrifício, em fases (10 s):
     * 1. Despertar: o patrono para, flutua devagar e um círculo do elemento se abre no chão; um coração bate.
     * 2. Lâminas: seis adagas espectrais surgem uma a uma e giram em volta dele; o coração acelera.
     * 3. Golpes: as seis cravam, uma atrás da outra; uma adaga enorme desce do céu e crava por último. Silêncio.
     * 4. Ruptura: ele sobe girando cada vez mais rápido, a luz rasga o corpo em feixes e a energia escapa.
     * 5. Colapso: tudo é sugado para dentro e ele encolhe até virar uma esfera de luz.
     * 6. Fim: a esfera explode num clarão; o espírito voa até o dono e se apaga.
     */
    private void sacrificeTick(ServerLevel server)
    {
        int t = entityData.get(SACRIFICE) + 1;
        entityData.set(SACRIFICE, t);
        setDeltaMovement(0, Math.min(0, getDeltaMovement().y), 0);
        getNavigation().stop();
        SpellElement el = element();
        double cy = getY() + sacrificeRise(t) + getBbHeight() * 0.5 * sacrificeShrink(t);

        // Os braseiros do ritual lançam chamas de alma no patrono.
        if (sacrificeAltar != null && t < SAC_COLLAPSE && t % 3 == 0)
            for (int[] b : com.yanonami.magick.patron.SacrificeRitual.BRAZIERS)
            {
                Vec3 from = Vec3.atCenterOf(sacrificeAltar.offset(b[0], 0, b[1])).add(0, 0.4, 0);
                Vec3 to = new Vec3(getX(), cy, getZ());
                double phase = (t % 12) / 12.0;
                for (int k = 0; k < 3; k++)
                {
                    Vec3 at = from.lerp(to, (phase + k / 3.0) % 1.0).add(0, Math.sin(((phase + k / 3.0) % 1.0) * Math.PI) * 0.8, 0);
                    server.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME, at.x, at.y, at.z, 1, 0.02, 0.02, 0.02, 0);
                }
            }

        // 1. Círculo no chão, abrindo.
        if (t < SAC_STRIKE)
        {
            double r = 3.2 * ease(t / 30f);
            for (int i = 0; i < 3; i++)
            {
                double a = t * 0.3 + i * Math.PI * 2 / 3;
                server.sendParticles(SpellFx.mote(el, 1f), getX() + Math.cos(a) * r, getY() + 0.1, getZ() + Math.sin(a) * r, 1, 0, 0.02, 0, 0);
            }
            if (t % 4 == 0)
                server.sendParticles(SpellFx.spark(el, false, 0.6f), getX(), getY() + 0.1, getZ(), 6, r * 0.5, 0, r * 0.5, 0.01);
        }
        if (t == 1)
        {
            playSound(SoundEvents.BEACON_AMBIENT, 2f, 0.5f);
            playSound(SoundEvents.AMBIENT_CAVE.get(), 1.5f, 0.6f);
        }
        // Coração batendo, cada vez mais rápido, até o golpe final.
        int beat = t < SAC_BLADES ? 20 : t < SAC_STABS ? 12 : 7;
        if (t < SAC_STRIKE && t % beat == 0)
            playSound(SoundEvents.WARDEN_HEARTBEAT, 2f, 0.8f + t * 0.004f);

        // 2. As adagas surgindo.
        for (int k = 0; k < 6; k++)
            if (t == sacrificeBladeAppear(k))
            {
                playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 2f, 0.6f + k * 0.15f);
                if (k == 0)
                    playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 2f, 0.6f);
            }
        if (t > SAC_BLADES && t < SAC_STABS)
        {
            // Energia sendo puxada para o patrono.
            for (int i = 0; i < 2; i++)
            {
                double a = random.nextDouble() * Math.PI * 2, r = 3 + random.nextDouble();
                double x = Math.cos(a) * r, z = Math.sin(a) * r, y = random.nextDouble() * 2;
                server.sendParticles(SpellFx.mote(el, 0.9f), getX() + x, cy + y - 1, getZ() + z, 0, -x, 1 - y, -z, 0.08);
            }
        }

        // 3. Os golpes.
        for (int k = 0; k < 6; k++)
            if (t == sacrificeBladeStab(k) + 4)
            {
                playSound(SoundEvents.TRIDENT_HIT, 2f, 0.5f + k * 0.08f);
                server.sendParticles(SpellFx.spark(el, true, 0.9f), getX(), cy, getZ(), 12, 0.3, 0.3, 0.3, 0.2);
            }
        if (t == SAC_STRIKE - 12)
            playSound(SoundEvents.TRIDENT_RIPTIDE_3, 2.5f, 0.5f);
        if (t == SAC_STRIKE)
        {
            playSound(SoundEvents.TRIDENT_THUNDER, 3f, 0.7f);
            playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.5f);
            playSound(SoundEvents.SOUL_ESCAPE, 2.5f, 0.6f);
            server.sendParticles(SpellFx.shockwave(el, true, 4f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.shockwave(el, false, 6f), getX(), getY() + 0.15, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.spark(el, true, 1.2f), getX(), cy, getZ(), 40, 0.4, 0.6, 0.4, 0.35);
        }

        // 4. Ruptura: a energia escapa pelos rasgos de luz.
        if (t > SAC_STRIKE && t < SAC_COLLAPSE)
        {
            float f = (t - SAC_STRIKE) / (float) (SAC_COLLAPSE - SAC_STRIKE);
            int n = 2 + (int) (f * 6);
            for (int i = 0; i < n; i++)
            {
                Vec3 dir = new Vec3(random.nextGaussian(), random.nextGaussian(), random.nextGaussian()).normalize();
                server.sendParticles(SpellFx.mote(el, 1.2f), getX(), cy, getZ(), 0, dir.x, dir.y, dir.z, 0.25 + f * 0.3);
            }
            if (t % 6 == 0)
                server.sendParticles(SpellFx.spark(el, true, 0.8f), getX(), cy, getZ(), 6, 0.3, 0.3, 0.3, 0.3);
            if (t == SAC_STRIKE + 8)
                playSound(SoundEvents.WARDEN_SONIC_CHARGE, 2.5f, 0.8f);
            if (t % 14 == 0)
                playSound(SoundEvents.SOUL_ESCAPE, 2f, 0.5f + f);
            if (t == SAC_COLLAPSE - 10)
                playSound(SoundEvents.BEACON_DEACTIVATE, 2.5f, 0.5f);
        }

        // 5. Colapso: tudo é sugado para dentro.
        if (t >= SAC_COLLAPSE && t < SAC_FLASH)
        {
            for (int i = 0; i < 6; i++)
            {
                Vec3 dir = new Vec3(random.nextGaussian(), random.nextGaussian(), random.nextGaussian()).normalize().scale(3.5);
                server.sendParticles(SpellFx.mote(el, 1f), getX() + dir.x, cy + dir.y, getZ() + dir.z, 0, -dir.x, -dir.y, -dir.z, 0.12);
            }
            if (t == SAC_COLLAPSE)
                playSound(SoundEvents.PORTAL_TRIGGER, 1.5f, 1.6f);
        }

        // 6. O clarão e o fim.
        if (t >= SACRIFICE_TICKS)
        {
            server.sendParticles(SpellFx.shockwave(el, true, 7f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.shockwave(el, false, 9f), getX(), cy, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.mote(el, 1.8f), getX(), cy, getZ(), 120, 0.3, 0.3, 0.3, 0.45);
            server.sendParticles(SpellFx.spark(el, true, 1.4f), getX(), cy, getZ(), 60, 0.3, 0.3, 0.3, 0.6);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 0.7f);
            playSound(SoundEvents.TOTEM_USE, 1.5f, 0.6f);
            playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 2f, 0.5f);
            ServerPlayer owner = server.getServer().getPlayerList().getPlayer(ownerId());
            if (owner != null)
            {
                // O espírito voa até o dono e se apaga nele.
                Vec3 from = new Vec3(getX(), cy, getZ()), to = owner.getEyePosition();
                for (int i = 0; i <= 24; i++)
                {
                    Vec3 at = from.lerp(to, i / 24.0).add(0, Math.sin(i / 24.0 * Math.PI) * 1.5, 0);
                    server.sendParticles(SpellFx.mote(el, 1.4f), at.x, at.y, at.z, 2, 0.05, 0.05, 0.05, 0.01);
                }
                server.sendParticles(SpellFx.shockwave(el, true, 1.5f), owner.getX(), owner.getY() + 0.1, owner.getZ(), 1, 0, 0, 0, 0);
                PatronData.sacrifice(owner, el);
                Skills.forgetPatron(owner, el);
                Skills.addAffinity(owner, 25f);
                int harder = 1 << Math.min(20, PatronData.sacrifices(owner, el));
                owner.connection.send(new ClientboundSetTitlesAnimationPacket(10, 60, 30));
                owner.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("title.magick.patron.sacrificed")
                        .withStyle(s -> s.withColor(el.glowColor()))));
                owner.connection.send(new ClientboundSetSubtitleTextPacket(getDisplayName()));
                owner.sendSystemMessage(Component.translatable("message.magick.patron.sacrificed", getDisplayName(),
                        el.displayName(), harder));
            }
            discard();
        }
    }

    public void setColors(int fur, int mane)
    {
        entityData.set(FUR_COLOR, fur);
        entityData.set(MANE_COLOR, mane);
    }

    /** Prepara uma criatura nova como o patrono do jogador (com a vida guardada, ou cheia). */
    public void prepareBonded(ServerPlayer owner, float health)
    {
        entityData.set(OWNER, Optional.of(owner.getUUID()));
        entityData.set(FALLEN, false);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(bondedMaxHealth() * Skills.patronHealthMult(owner, element()));
        setHealth(health > 0f ? Math.min(health, getMaxHealth()) : getMaxHealth());
        setColors(PatronData.furColor(owner), PatronData.maneColor(owner));
    }

    /** Conquistado: este patrono selvagem passa a ser do jogador. */
    public void bondTo(ServerPlayer player)
    {
        bossBar.clear();
        setTarget(null);
        prepareBonded(player, 0f);
        PatronData.grant(player, element());
        PatronData.setEntityId(player, getUUID());
        PatronData.setHealth(player, getHealth());
        PatronData.sync(player);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(SpellFx.shockwave(element(), true, 4f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.mote(element(), 1.6f), getX(), getY() + 1, getZ(), 60, 0.8, 1, 0.8, 0.1);
        }
        playSound(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, 1f, 1f);
        player.sendSystemMessage(Component.translatable("message.magick.patron.conquered", getDisplayName()));
        Skills.addAffinity(player, 40f);
    }

    /** Uma tentativa de conquista que falhou; na última, o patrono morre e deixa um fragmento. */
    public void failAttempt(ServerPlayer player)
    {
        int left = attemptsLeft() - 1;
        entityData.set(ATTEMPTS, Math.max(0, left));
        playSound(SoundEvents.ENDER_EYE_DEATH, 1.5f, 0.6f);
        if (left > 0)
        {
            player.sendSystemMessage(Component.translatable("message.magick.patron.attempt_failed", left));
            return;
        }
        player.sendSystemMessage(Component.translatable("message.magick.patron.perished", getDisplayName()));
        Item fragment = Patrons.fragment(element());
        if (fragment != null)
            spawnAtLocation(new ItemStack(fragment));
        if (level() instanceof ServerLevel server)
            server.sendParticles(SpellFx.mote(element(), 1.6f), getX(), getY() + 0.6, getZ(), 60, 0.8, 0.5, 0.8, 0.08);
        playSound(SoundEvents.SOUL_ESCAPE, 2f, 0.6f);
        bossBar.clear();
        discard();
    }

    private void fall()
    {
        entityData.set(FALLEN, true);
        if (level() instanceof ServerLevel server && !isBonded())
            for (net.minecraft.server.level.ServerPlayer p : server.getEntitiesOfClass(net.minecraft.server.level.ServerPlayer.class, getBoundingBox().inflate(32)))
                com.yanonami.magick.advancement.ModTriggers.PATRON_FALLEN.trigger(p, element(), null, 0);
        fallenTicks = FALLEN_TICKS;
        setTarget(null);
        getNavigation().stop();
        clearFire();
        removeAllEffects();
        playSound(SoundEvents.RAVAGER_STUNNED, 2f, 0.6f);
        if (level() instanceof ServerLevel server)
        {
            ExperienceOrb.award(server, position(), 120);
            for (ServerPlayer player : server.players())
                if (player.distanceToSqr(this) < 48 * 48)
                    player.sendSystemMessage(Component.translatable("message.magick.patron.fallen", getDisplayName(), attemptsLeft()));
        }
    }

    private void rise()
    {
        entityData.set(FALLEN, false);
        setHealth(getMaxHealth() * 0.5f);
        playSound(SoundEvents.RAVAGER_ROAR, 2f, 0.8f);
    }

    // ---------- comportamento ----------

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(3, new FollowOwnerGoal());
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8)
        {
            @Override
            public boolean canUse()
            {
                return !isBonded() && super.canUse();
            }
        });
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 12f));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new DefendOwnerGoal());
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, p -> !isBonded()));
        targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false, this::isOwnersEnemy));
    }

    /** Monstros perto do dono (menos creepers, que explodiriam nele). */
    private boolean isOwnersEnemy(LivingEntity e)
    {
        Player owner = getOwner();
        return owner != null && e instanceof Enemy && !(e instanceof Creeper) && !(e instanceof PatronEntity) && e.distanceToSqr(owner) < 14 * 14;
    }

    /** Para os projéteis: o patrono leal só acerta inimigos. */
    public boolean canHarmTarget(LivingEntity e)
    {
        return canHarm(e);
    }

    /** Quem o patrono pode ferir com ataques em área: o selvagem, qualquer um; o leal, só inimigos. */
    protected boolean canHarm(LivingEntity e)
    {
        if (e == this || !e.isAlive() || isAlliedTo(e) || e instanceof PatronEntity && !isBonded())
            return false;
        if (!isBonded())
            return !(e instanceof Player p) || !p.isCreative() && !p.isSpectator();
        return e == getTarget() || e instanceof Enemy;
    }

    @Override
    public boolean isAlliedTo(Entity other)
    {
        UUID owner = ownerId();
        if (owner != null)
        {
            if (other.getUUID().equals(owner))
                return true;
            if (other instanceof PatronEntity patron && owner.equals(patron.ownerId()))
                return true;
        }
        return super.isAlliedTo(other);
    }

    @Override
    public boolean canAttack(LivingEntity target)
    {
        return !isAlliedTo(target) && super.canAttack(target);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        if (isBonded())
            bossBar.clear();
        else
            bossBar.tick(this);
        if (isSacrificing() && level() instanceof ServerLevel server)
        {
            sacrificeTick(server);
            return;
        }
        if (isFallen())
        {
            if (--fallenTicks <= 0)
                rise();
            return;
        }
        if (tickCount % 20 == 0)
        {
            Player owner = getOwner();
            if (isBonded())
            {
                // Sem o dono neste mundo (saiu do jogo ou foi para outra dimensão), some; o
                // PatronManager o recria ao lado dele.
                if (owner == null)
                {
                    discard();
                    return;
                }
                if (owner instanceof ServerPlayer sp && ownerKeepsMe(sp))
                    PatronData.setHealth(sp, getHealth());
                else
                {
                    discard();
                    return;
                }
                if (Skills.patronHas(owner, element(), "aura"))
                    ownerAura(owner);
                double maxHp = bondedMaxHealth() * Skills.patronHealthMult(owner, element());
                if (getAttribute(Attributes.MAX_HEALTH).getBaseValue() != maxHp)
                    getAttribute(Attributes.MAX_HEALTH).setBaseValue(maxHp);
                heal(0.5f);
            }
            else
                wildAura();
        }
    }

    /** Se este é mesmo o patrono atual do dono (evita cópias velhas). */
    private boolean ownerKeepsMe(ServerPlayer owner)
    {
        return PatronData.state(owner) == PatronData.State.ACTIVE && getUUID().equals(PatronData.entityId(owner));
    }

    @Override
    protected void customServerAiStep()
    {
        super.customServerAiStep();
        if (isVehicle())
        {
            setTarget(null);
            getNavigation().stop();
        }
        if (isBonded() && getTarget() != null)
        {
            Player owner = getOwner();
            if (owner != null && distanceToSqr(owner) > 20 * 20)
                setTarget(null);
        }
    }

    /** Leva o patrono para perto do dono (num lugar com chão e espaço livre). */
    public void teleportNear(Player owner)
    {
        for (int i = 0; i < 16; i++)
        {
            double a = random.nextDouble() * Math.PI * 2, d = 1.5 + random.nextDouble() * 2;
            BlockPos pos = BlockPos.containing(owner.getX() + Math.cos(a) * d, owner.getY(), owner.getZ() + Math.sin(a) * d);
            for (int dy = 1; dy >= -2; dy--)
            {
                BlockPos p = pos.above(dy);
                if (level().getBlockState(p.below()).isSolid() && level().noCollision(this, getType().getDimensions().makeBoundingBox(p.getX() + 0.5, p.getY(), p.getZ() + 0.5)))
                {
                    moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, getYRot(), getXRot());
                    getNavigation().stop();
                    return;
                }
            }
        }
        moveTo(owner.getX(), owner.getY(), owner.getZ(), getYRot(), getXRot());
        getNavigation().stop();
    }

    // ---------- vida, queda e morte ----------

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        if (isSacrificing() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY))
            return false;
        if (isFallen() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY))
            return false;
        Entity attacker = source.getEntity();
        if (attacker != null && isAlliedTo(attacker))
            return false;
        return super.hurt(source, amount);
    }

    /** O selvagem não morre quando a vida acaba: cai no chão, esperando ser conquistado. */
    @Override
    public void setHealth(float health)
    {
        if (health <= 0f && !level().isClientSide && !isBonded() && !isFallen() && getHealth() > 0f)
        {
            super.setHealth(1f);
            fall();
            return;
        }
        super.setHealth(health);
    }

    @Override
    public void die(DamageSource source)
    {
        if (isBonded() && level().getServer() != null)
        {
            ServerPlayer owner = level().getServer().getPlayerList().getPlayer(ownerId());
            if (owner != null && getUUID().equals(PatronData.entityId(owner)))
            {
                PatronData.setState(owner, PatronData.State.DEAD);
                PatronData.setHealth(owner, 0f);
                PatronData.sync(owner);
                owner.sendSystemMessage(Component.translatable("message.magick.patron.died", getDisplayName()));
            }
        }
        bossBar.clear();
        super.die(source);
    }

    @Override
    public boolean isImmobile()
    {
        return isFallen() || isSacrificing() || super.isImmobile();
    }

    @Override
    public int getExperienceReward()
    {
        return 0;
    }

    @Override
    protected boolean shouldDropLoot()
    {
        return false;
    }

    @Override
    public boolean shouldBeSaved()
    {
        return !isBonded() && super.shouldBeSaved();
    }

    @Override
    public boolean canChangeDimensions()
    {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distance)
    {
        return false;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source)
    {
        return false;
    }

    @Override
    public void remove(RemovalReason reason)
    {
        bossBar.clear();
        super.remove(reason);
    }

    // ---------- montaria (liberada na árvore do patrono) ----------

    private float pendingJump;

    @Override
    public @Nullable LivingEntity getControllingPassenger()
    {
        return getFirstPassenger() instanceof Player rider ? rider : super.getControllingPassenger();
    }

    @Override
    public double getPassengersRidingOffset()
    {
        return getBbHeight() * 0.78;
    }

    /** Voando (o de gravidade) ou nadando, o olhar do jogador também sobe e desce. */
    private boolean ridesFreely()
    {
        return isNoGravity() || isInWater();
    }

    @Override
    protected void tickRidden(Player rider, Vec3 input)
    {
        super.tickRidden(rider, input);
        setRot(rider.getYRot(), rider.getXRot() * 0.5f);
        yRotO = yBodyRot = yHeadRot = getYRot();
        if (pendingJump > 0 && onGround())
        {
            Vec3 v = getDeltaMovement();
            setDeltaMovement(v.x, 0.45 + pendingJump * 0.55, v.z);
            hasImpulse = true;
            pendingJump = 0;
        }
    }

    @Override
    protected Vec3 getRiddenInput(Player rider, Vec3 input)
    {
        float side = rider.xxa * 0.6f, forward = rider.zza;
        if (forward <= 0)
            forward *= 0.35f;
        double up = 0;
        if (ridesFreely() && forward > 0)
            up = -Math.sin(Math.toRadians(rider.getXRot())) * forward;
        return new Vec3(side, up, forward);
    }

    @Override
    protected float getRiddenSpeed(Player rider)
    {
        return (float) getAttributeValue(Attributes.MOVEMENT_SPEED) * (isNoGravity() ? 1.6f : 1.25f);
    }

    @Override
    public void onPlayerJump(int power)
    {
        if (!ridesFreely())
            pendingJump = power >= 90 ? 1f : 0.3f + 0.7f * power / 90f;
    }

    @Override
    public boolean canJump()
    {
        return isVehicle() && !isNoGravity();
    }

    @Override
    public void handleStartJump(int power) {}

    @Override
    public void handleStopJump() {}

    // ---------- conquista ----------

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand)
    {
        if (!isFallen() && hand == InteractionHand.MAIN_HAND && isBonded() && player.getUUID().equals(ownerId())
                && player.getItemInHand(hand).isEmpty() && !player.isSecondaryUseActive() && !isSacrificing() && !isVehicle())
        {
            if (!level().isClientSide)
            {
                if (Skills.patronHas(player, element(), "mount"))
                {
                    setTarget(null);
                    getNavigation().stop();
                    player.startRiding(this);
                }
                else
                    player.displayClientMessage(Component.translatable("message.magick.skill.mount_locked"), true);
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        if (!isFallen() || hand != InteractionHand.MAIN_HAND)
            return super.mobInteract(player, hand);
        if (level().isClientSide)
        {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.yanonami.magick.client.PatronClient.tryOpenConquest(this));
            return InteractionResult.SUCCESS;
        }
        if (com.yanonami.magick.devourer.QuorvathData.has(player))
            player.displayClientMessage(Component.translatable("message.magick.quorvath.no_patron"), true);
        else if (PatronData.state(player) != PatronData.State.NONE)
            player.displayClientMessage(Component.translatable("message.magick.patron.already_has"), true);
        return InteractionResult.CONSUME;
    }

    /** O resultado do minijogo dos selos, vindo do cliente. */
    public void conquestResult(ServerPlayer player, boolean success)
    {
        if (!isFallen() || attemptsLeft() <= 0 || distanceToSqr(player) > 10 * 10
                || PatronData.state(player) != PatronData.State.NONE)
            return;
        if (success)
            bondTo(player);
        else
            failAttempt(player);
    }

    // ---------- salvar ----------

    @Override
    public void addAdditionalSaveData(CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        UUID owner = ownerId();
        if (owner != null)
            tag.putUUID("Owner", owner);
        tag.putBoolean("Fallen", isFallen());
        tag.putInt("FallenTicks", fallenTicks);
        tag.putInt("Attempts", attemptsLeft());
        tag.putInt("FurColor", furColor());
        tag.putInt("ManeColor", maneColor());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Owner"))
            entityData.set(OWNER, Optional.of(tag.getUUID("Owner")));
        entityData.set(FALLEN, tag.getBoolean("Fallen"));
        fallenTicks = tag.getInt("FallenTicks");
        if (tag.contains("Attempts"))
            entityData.set(ATTEMPTS, tag.getInt("Attempts"));
        if (tag.contains("FurColor"))
            setColors(tag.getInt("FurColor"), tag.getInt("ManeColor"));
    }

    // ---------- objetivos ----------

    /** Segue o dono; se ficar longe demais, aparece do lado dele. */
    private class FollowOwnerGoal extends net.minecraft.world.entity.ai.goal.Goal
    {
        private Player owner;
        private int recalc;

        FollowOwnerGoal()
        {
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse()
        {
            owner = getOwner();
            if (owner == null || owner.isSpectator())
                return false;
            double d = distanceToSqr(owner);
            return d > (getTarget() == null ? 5 * 5 : 16 * 16);
        }

        @Override
        public boolean canContinueToUse()
        {
            return owner != null && owner.isAlive() && !owner.isSpectator() && distanceToSqr(owner) > 3 * 3;
        }

        @Override
        public void start()
        {
            recalc = 0;
        }

        @Override
        public void stop()
        {
            getNavigation().stop();
        }

        @Override
        public void tick()
        {
            getLookControl().setLookAt(owner, 10f, getMaxHeadXRot());
            if (--recalc > 0)
                return;
            recalc = 5;
            double d = distanceToSqr(owner);
            if (d > 22 * 22)
                teleportNear(owner);
            // Sem caminho (no meio da água, por exemplo): vai direto até o dono.
            else if (!getNavigation().moveTo(owner, d > 10 * 10 ? 1.6 : 1.3))
                getMoveControl().setWantedPosition(owner.getX(), owner.getY(), owner.getZ(), 1.3);
        }
    }

    /** Ataca quem feriu o dono e quem o dono atacou. */
    private class DefendOwnerGoal extends TargetGoal
    {
        private LivingEntity candidate;
        private int hurtByStamp, hurtStamp;

        DefendOwnerGoal()
        {
            super(PatronEntity.this, false);
            setFlags(EnumSet.of(Flag.TARGET));
        }

        @Override
        public boolean canUse()
        {
            Player owner = getOwner();
            if (owner == null)
                return false;
            LivingEntity a = owner.getLastHurtByMob();
            if (a != null && owner.getLastHurtByMobTimestamp() != hurtByStamp && canAttack(a, TargetingConditions.DEFAULT))
            {
                candidate = a;
                return true;
            }
            LivingEntity b = owner.getLastHurtMob();
            if (b != null && owner.getLastHurtMobTimestamp() != hurtStamp && canAttack(b, TargetingConditions.DEFAULT))
            {
                candidate = b;
                return true;
            }
            return false;
        }

        @Override
        public void start()
        {
            Player owner = getOwner();
            if (owner != null)
            {
                hurtByStamp = owner.getLastHurtByMobTimestamp();
                hurtStamp = owner.getLastHurtMobTimestamp();
            }
            mob.setTarget(candidate);
            super.start();
        }
    }
}

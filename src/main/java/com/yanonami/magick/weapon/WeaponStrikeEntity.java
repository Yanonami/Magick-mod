package com.yanonami.magick.weapon;

import com.yanonami.magick.entity.ForbiddenEffectEntity;
import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * O poder de uma arma arcana solto no mundo: uma cópia mágica da própria arma (desenhada por
 * client/weapon/WeaponStrikeRenderer) que cai, voa, gira... conforme {@link #weapon()}.
 */
public class WeaponStrikeEntity extends ForbiddenEffectEntity
{
    // Tempos (em ticks) que o desenho também usa.
    public static final int METEOR_HIT = 14, THROW_OUT = 14, HOOK_OUT = 12, BOLTS = 8, CLAW_HIT = 7, RIFT_PULL = 32, RIFT_HIT = 38, ROLL = 16, BURST = 19;
    public static final float ROSE_RADIUS = 5f;
    /** Chicote de Ossos: alcance do agarrão, a que distância o inimigo fica preso e por quanto tempo (ticks). */
    public static final double GRAB_REACH = 12, LEASH = 5;
    public static final int GRIP = 100;
    /** Evento de entidade: o machado bateu numa parede e estoura antes da hora (o cliente acerta o relógio). */
    private static final byte WALL = 60;
    private static final int[] CHORDS = {2, 10, 18};
    private static final double DASH = 9;

    private static final EntityDataAccessor<Integer> WEAPON = SynchedEntityData.defineId(WeaponStrikeEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(WeaponStrikeEntity.class, EntityDataSerializers.INT);
    /** Arco: quantos saltos a flecha ainda pode dar. Chicote: id do inimigo preso (0 = nenhum). */
    private static final EntityDataAccessor<Integer> STATE = SynchedEntityData.defineId(WeaponStrikeEntity.class, EntityDataSerializers.INT);
    /** Arco: saltos da flecha puxada até o fim e a que distância ela acha o próximo inimigo. */
    private static final int BOUNCES = 2;
    private static final double BOUNCE_REACH = 7;
    /** Direção do golpe; na investida, o deslocamento do começo ao fim. */
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(WeaponStrikeEntity.class, EntityDataSerializers.VECTOR3);

    /** Arco: o próximo alvo do salto. Corrente: quem foi fisgado, ou se ela cravou na parede e puxa o dono. */
    private @Nullable LivingEntity hooked;
    /** Arco: a força da flecha. Chicote: onde o inimigo estava, se já foi arremessado e quando pode bater de novo. */
    private float draw;
    private @Nullable Vec3 swungFrom;
    private boolean thrown;
    private int nextCrash;
    private double lastSpeed;
    private boolean anchored, returning;

    public WeaponStrikeEntity(EntityType<? extends WeaponStrikeEntity> type, Level level)
    {
        super(type, level);
        noCulling = true;
    }

    /** Solta o poder da arma nas mãos de "caster". */
    public static void unleash(ServerPlayer caster, ArcaneWeapon weapon)
    {
        if (weapon == ArcaneWeapon.AZURE_BOW)
        {
            shoot(caster, 1f, true);
            return;
        }
        ServerLevel level = caster.serverLevel();
        WeaponStrikeEntity strike = new WeaponStrikeEntity(ModEntities.WEAPON_STRIKE.get(), level);
        strike.entityData.set(WEAPON, weapon.ordinal());
        strike.entityData.set(OWNER, caster.getId());
        Vec3 look = caster.getLookAngle();
        Vec3 flat = Vec3.directionFromRotation(0, caster.getYRot());
        strike.aim(look);
        switch (weapon)
        {
            case STAR_SHATTERER, FROZEN_BRAMBLES, RIFT_PRISM -> strike.setup(caster, near(caster, 22));
            case STORM_STINGER -> {
                Vec3 from = caster.position(), to = dashEnd(level, caster, flat);
                strike.setup(caster, from);
                strike.aim(to.subtract(from));
                caster.teleportTo(to.x, to.y, to.z);
                caster.fallDistance = 0;
            }
            case PRISM_AXE -> {
                strike.setup(caster, caster.position().add(flat));
                strike.aim(flat);
            }
            case UMBRA_ROSE -> strike.setup(caster, caster.position());
            case SPINE_LASH -> {
                strike.setup(caster, caster.position());
                strike.hooked = grabbable(caster);
                if (strike.hooked != null)
                    strike.entityData.set(STATE, strike.hooked.getId());
            }
            default -> strike.setup(caster, caster.getEyePosition().add(look.scale(0.8)).add(0, -0.25, 0));
        }
        level.addFreshEntity(strike);
        strike.sound(switch (weapon)
        {
            case STAR_SHATTERER -> SoundEvents.BLAZE_SHOOT;
            case TIDE_CRESCENT, HALO_LANCE -> SoundEvents.TRIDENT_THROW;
            case TWIN_FANGS -> SoundEvents.CHAIN_PLACE;
            case STORM_STINGER -> SoundEvents.TRIDENT_RIPTIDE_1;
            case FROZEN_BRAMBLES -> SoundEvents.POWDER_SNOW_BREAK;
            case RIFT_PRISM -> SoundEvents.PORTAL_TRIGGER;
            case UMBRA_ROSE -> SoundEvents.AZALEA_LEAVES_BREAK;
            case PRISM_AXE -> SoundEvents.AMETHYST_BLOCK_CHIME;
            case WIND_HARP -> SoundEvents.PHANTOM_FLAP;
            case AZURE_BOW -> SoundEvents.ARROW_SHOOT;
            case SPINE_LASH -> SoundEvents.SKELETON_HURT;
        }, 1f, 1f);
    }

    /** Atira uma flecha do Arco Azul; a de corda toda puxada ("bouncing") salta entre inimigos. */
    public static void shoot(ServerPlayer caster, float draw, boolean bouncing)
    {
        WeaponStrikeEntity arrow = new WeaponStrikeEntity(ModEntities.WEAPON_STRIKE.get(), caster.level());
        arrow.entityData.set(WEAPON, ArcaneWeapon.AZURE_BOW.ordinal());
        arrow.entityData.set(OWNER, caster.getId());
        arrow.entityData.set(STATE, bouncing ? BOUNCES : 0);
        arrow.draw = draw;
        arrow.aim(caster.getLookAngle());
        arrow.setup(caster, caster.getEyePosition().add(0, -0.15, 0));
        caster.level().addFreshEntity(arrow);
        arrow.sound(SoundEvents.ARROW_SHOOT, 1f, 0.8f + draw * 0.5f);
    }

    /** O inimigo na mira que o Chicote de Ossos pode agarrar (igual no cliente e no servidor), ou nulo. */
    public static @Nullable LivingEntity grabbable(Player player)
    {
        Vec3 eye = player.getEyePosition(), end = eye.add(player.getLookAngle().scale(GRAB_REACH));
        HitResult wall = player.level().clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (wall.getType() != HitResult.Type.MISS)
            end = wall.getLocation();
        EntityHitResult found = ProjectileUtil.getEntityHitResult(player.level(), player, eye, end, new AABB(eye, end).inflate(1.5),
                e -> e instanceof LivingEntity living && living.isAlive() && !e.isSpectator() && !player.isAlliedTo(e)
                        && !(e instanceof Player p && p.isCreative()) && !(e instanceof PatronEntity patron && patron.isBonded()), 0.5f);
        return found == null ? null : (LivingEntity) found.getEntity();
    }

    /** Onde a investida termina: avança aos poucos (subindo um degrau se der) e para antes da primeira parede. */
    private static Vec3 dashEnd(ServerLevel level, ServerPlayer caster, Vec3 dir)
    {
        Vec3 at = caster.position();
        for (double d = 0; d < DASH; d += 0.5)
        {
            Vec3 next = at.add(dir.scale(0.5));
            if (!fits(level, caster, next) && !fits(level, caster, next = next.add(0, 1, 0)))
                break;
            at = next;
        }
        return at;
    }

    private static boolean fits(ServerLevel level, ServerPlayer caster, Vec3 at)
    {
        return level.noCollision(caster, caster.getBoundingBox().move(at.subtract(caster.position())));
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(WEAPON, 0);
        entityData.define(OWNER, 0);
        entityData.define(STATE, 0);
        entityData.define(AIM, new Vector3f(0, 0, 1));
    }

    public ArcaneWeapon weapon()
    {
        ArcaneWeapon[] all = ArcaneWeapon.values();
        return all[Math.floorMod(entityData.get(WEAPON), all.length)];
    }

    public int state()
    {
        return entityData.get(STATE);
    }

    public Vec3 aim()
    {
        return new Vec3(entityData.get(AIM));
    }

    private void aim(Vec3 v)
    {
        entityData.set(AIM, v.toVector3f());
    }

    public @Nullable Entity wielder()
    {
        return level().getEntity(entityData.get(OWNER));
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
        {
            SpellElement e = weapon().element;
            if (tickCount % 2 == 0 && weapon() != ArcaneWeapon.STORM_STINGER)
                level().addParticle(SpellFx.mote(e, 1f), getRandomX(1.5), getY() + random.nextDouble() * 1.5, getRandomZ(1.5), 0, 0.02, 0);
            return;
        }
        Entity owner = owner(server);
        if (owner == null || !owner.isAlive() || owner.level() != server || tickCount > weapon().life)
        {
            discard();
            return;
        }
        switch (weapon())
        {
            case STAR_SHATTERER -> meteor(server, owner);
            case TIDE_CRESCENT -> crescent(server, owner);
            case TWIN_FANGS -> hook(server, owner);
            case STORM_STINGER -> dash(server, owner);
            case FROZEN_BRAMBLES -> claw(server, owner);
            case RIFT_PRISM -> rift(server, owner);
            case HALO_LANCE -> lance(server, owner);
            case UMBRA_ROSE -> rose(server, owner);
            case PRISM_AXE -> wheel(server, owner);
            case WIND_HARP -> harp(server, owner);
            case AZURE_BOW -> arrow(server, owner);
            case SPINE_LASH -> puppet(server, owner);
        }
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == WALL)
            tickCount = ROLL;
        else
            super.handleEntityEvent(id);
    }

    // ---------- um método por arma ----------

    /** O martelo cai do céu no ponto mirado e estoura em fogo (não quebra blocos). */
    private void meteor(ServerLevel server, Entity owner)
    {
        if (tickCount != METEOR_HIT)
            return;
        for (LivingEntity e : foes(server, position(), 4.5))
        {
            strike(e, owner, 14f);
            e.setSecondsOnFire(5);
            shove(e, e.position().subtract(position()), 0.9, 0.45);
        }
        SpellFx.impact(server, SpellElement.FIRE, position().add(0, 0.6, 0), 2.2f);
        server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 0.5, getZ(), 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.LAVA, getX(), getY() + 0.3, getZ(), 24, 1.5, 0.2, 1.5, 0);
        sound(SoundEvents.GENERIC_EXPLODE, 1.4f, 0.8f);
    }

    /** A lua gira para a frente e volta para a mão, cortando na ida e na volta. */
    private void crescent(ServerLevel server, Entity owner)
    {
        if (!returning && (tickCount > THROW_OUT || !advance(aim().scale(1.15))))
        {
            returning = true;
            hit.clear();
        }
        if (returning)
        {
            Vec3 back = chest(owner).subtract(position());
            if (back.length() < 1.6)
            {
                sound(SoundEvents.TRIDENT_RETURN, 1f, 1.2f);
                discard();
                return;
            }
            setPos(position().add(back.normalize().scale(Math.min(back.length(), 1.4))));
        }
        for (LivingEntity e : touched(server, 1.3))
        {
            strike(e, owner, 7f);
            shove(e, returning ? owner.position().subtract(position()) : aim(), 0.5, 0.2);
            SpellFx.impact(server, SpellElement.WATER, e.getBoundingBox().getCenter(), 0.7f);
            sound(SoundEvents.PLAYER_SPLASH_HIGH_SPEED, 0.6f, 1.4f);
        }
    }

    /** A presa voa na corrente: fisga um inimigo e o traz, ou crava na parede e puxa o dono. */
    private void hook(ServerLevel server, Entity owner)
    {
        if (hooked == null && !anchored)
        {
            boolean free = advance(aim().scale(1.6));
            List<LivingEntity> found = touched(server, 0.7);
            if (!found.isEmpty())
            {
                hooked = found.get(0);
                strike(hooked, owner, 7f);
                sound(SoundEvents.CHAIN_BREAK, 1f, 0.8f);
            }
            else if (!free)
            {
                anchored = true;
                sound(SoundEvents.CHAIN_PLACE, 1.2f, 0.7f);
            }
            else if (tickCount > HOOK_OUT)
                discard();
            return;
        }
        if (hooked != null)
        {
            Vec3 way = chest(owner).subtract(hooked.position());
            if (!hooked.isAlive() || way.length() < 2.6)
            {
                if (hooked.isAlive())
                    hooked.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 2));
                discard();
                return;
            }
            pull(hooked, way, 1.1);
            setPos(hooked.getBoundingBox().getCenter());
            return;
        }
        Vec3 way = position().subtract(chest(owner));
        if (way.length() < 1.8 || tickCount > 40)
        {
            discard();
            return;
        }
        owner.setDeltaMovement(way.normalize().scale(1.1).add(0, 0.12, 0));
        owner.hurtMarked = true;
        owner.fallDistance = 0;
    }

    /** Investida: corta quem estava no caminho e, um instante depois, um raio cai em cada um. */
    private void dash(ServerLevel server, Entity owner)
    {
        Vec3 from = position().add(0, 0.9, 0), to = from.add(aim());
        if (tickCount == 1)
        {
            for (LivingEntity e : foes(server, from.lerp(to, 0.5), aim().length() / 2 + 2))
                if (e.getBoundingBox().inflate(0.9).clip(from, to).isPresent() || e.getBoundingBox().inflate(0.9).contains(from))
                {
                    hit.add(e.getId());
                    strike(e, owner, 6f);
                    server.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY(0.5), e.getZ(), 1, 0, 0, 0, 0);
                }
            sound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 1.5f);
        }
        if (tickCount != BOLTS)
            return;
        for (int id : hit)
            if (server.getEntity(id) instanceof LivingEntity e && e.isAlive())
            {
                strike(e, owner, 7f);
                LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(server);
                bolt.moveTo(e.position());
                bolt.setVisualOnly(true);
                server.addFreshEntity(bolt);
                SpellFx.impact(server, SpellElement.LIGHTNING, e.getBoundingBox().getCenter(), 1f);
            }
    }

    /** Uma garra gigante brota do chão e se fecha: fere e prende no gelo. */
    private void claw(ServerLevel server, Entity owner)
    {
        if (tickCount != CLAW_HIT)
            return;
        for (LivingEntity e : foes(server, position(), 3.4))
        {
            strike(e, owner, 10f);
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 70, 5));
            e.setTicksFrozen(Math.max(e.getTicksFrozen(), 200));
            pull(e, position().subtract(e.position()), 0.35);
        }
        SpellFx.impact(server, SpellElement.ICE, position().add(0, 1, 0), 1.8f);
        sound(SoundEvents.GLASS_BREAK, 1.2f, 0.6f);
    }

    /** Seis cópias da lâmina orbitam a fenda, que suga os inimigos; no fim todas cravam no centro. */
    private void rift(ServerLevel server, Entity owner)
    {
        if (tickCount <= RIFT_PULL)
        {
            for (LivingEntity e : foes(server, position(), 7))
            {
                Vec3 in = position().add(0, 0.8, 0).subtract(e.position());
                if (in.length() > 0.8)
                    pull(e, in, 0.32);
            }
            if (tickCount % 10 == 1)
                sound(SoundEvents.BEACON_AMBIENT, 1f, 0.6f + tickCount * 0.03f);
        }
        if (tickCount != RIFT_HIT)
            return;
        for (LivingEntity e : foes(server, position(), 4))
        {
            strike(e, owner, 13f);
            shove(e, Vec3.ZERO, 0, 0.7);
        }
        SpellFx.impact(server, SpellElement.GRAVITY, position().add(0, 1.2, 0), 2f);
        sound(SoundEvents.WARDEN_SONIC_BOOM, 0.8f, 1.5f);
    }

    /** A lança voa reta atravessando todos; cada um devolve vida ao dono. */
    private void lance(ServerLevel server, Entity owner)
    {
        boolean free = advance(aim().scale(1.8));
        for (LivingEntity e : touched(server, 0.9))
        {
            strike(e, owner, 10f);
            if (owner instanceof LivingEntity living)
                living.heal(2f);
            server.sendParticles(com.yanonami.magick.entity.CrimsonLashEntity.BLOOD, e.getX(), e.getY(0.6), e.getZ(), 24, 0.3, 0.4, 0.3, 0.1);
            sound(SoundEvents.TRIDENT_HIT, 1f, 0.7f);
        }
        if (!free)
        {
            SpellFx.impact(server, SpellElement.DEATH, position(), 1f);
            sound(SoundEvents.TRIDENT_HIT_GROUND, 1f, 0.8f);
            discard();
        }
    }

    /** A rosa aberta flutua sobre o dono: as pétalas cortam em volta e cada corte o cura um pouco. */
    private void rose(ServerLevel server, Entity owner)
    {
        setPos(owner.position());
        if (tickCount % 10 != 5)
            return;
        List<LivingEntity> foes = foes(server, position(), ROSE_RADIUS);
        for (LivingEntity e : foes)
        {
            strike(e, owner, 4f);
            server.sendParticles(ParticleTypes.CHERRY_LEAVES, e.getX(), e.getY(0.7), e.getZ(), 8, 0.4, 0.4, 0.4, 0);
        }
        if (!foes.isEmpty() && owner instanceof LivingEntity living)
            living.heal(1f);
        sound(SoundEvents.CHERRY_LEAVES_BREAK, 1f, 1f);
    }

    /** O machado rola como uma roda e, no fim, se parte em raios de todas as cores. */
    private void wheel(ServerLevel server, Entity owner)
    {
        if (tickCount <= ROLL)
        {
            // Sobe degraus, acompanha descidas; numa parede, para e já estoura.
            Vec3 next = position().add(aim().scale(0.85));
            if (blocked(next) && blocked(next = next.add(0, 1.05, 0)))
            {
                tickCount = ROLL;
                server.broadcastEntityEvent(this, WALL);
                return;
            }
            if (!blocked(next.add(0, -0.5, 0)))
                next = next.add(0, -0.5, 0);
            setPos(next);
            for (LivingEntity e : touched(server, 1.3))
            {
                strike(e, owner, 9f);
                shove(e, aim(), 0.6, 0.3);
                sound(SoundEvents.AMETHYST_CLUSTER_BREAK, 1f, 1.2f);
            }
        }
        if (tickCount != BURST)
            return;
        for (LivingEntity e : foes(server, position(), 5))
        {
            strike(e, owner, 9f);
            e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100));
        }
        SpellFx.impact(server, SpellElement.LIGHT, position().add(0, 1, 0), 2f);
        sound(SoundEvents.GLASS_BREAK, 1.2f, 1.3f);
    }

    /** Três acordes: ondas de som em cone que ferem e empurram. */
    private void harp(ServerLevel server, Entity owner)
    {
        for (int i = 0; i < CHORDS.length; i++)
        {
            if (tickCount != CHORDS[i])
                continue;
            Vec3 dir = aim();
            for (LivingEntity e : foes(server, position(), 10))
            {
                Vec3 way = e.getBoundingBox().getCenter().subtract(position());
                if (way.length() > 1.5 && way.normalize().dot(dir) < 0.6)
                    continue;
                strike(e, owner, 5f);
                shove(e, dir, 0.55, 0.18);
            }
            float[] notes = {0.8f, 1f, 1.35f};
            sound(SoundEvents.NOTE_BLOCK_HARP.value(), 2f, notes[i]);
            sound(SoundEvents.NOTE_BLOCK_HARP.value(), 2f, notes[i] * 1.26f);
            sound(SoundEvents.PHANTOM_FLAP, 0.8f, 1.4f);
        }
    }

    /** A flecha voa reta até o primeiro inimigo ou bloco; se ainda tem saltos, segue dali para outro inimigo, mais fraca. */
    private void arrow(ServerLevel server, Entity owner)
    {
        Vec3 from = position();
        if (hooked != null && hooked.isAlive())
            aim(hooked.getBoundingBox().getCenter().subtract(from).normalize());
        // O salto é mais lento e deixa um rastro, para dar para ver.
        boolean free = advance(aim().scale(hooked == null ? 2.6 : 1.3));
        for (int i = 0; hooked != null && i < 5; i++)
        {
            Vec3 at = from.lerp(position(), i / 5.0);
            server.sendParticles(SpellFx.mote(SpellElement.WATER, 1.2f), at.x, at.y, at.z, 1, 0, 0, 0, 0);
        }
        LivingEntity target = touched(server, 0.35).stream().min(Comparator.comparingDouble(e -> e.distanceToSqr(from))).orElse(null);
        if (free && target == null)
            return;
        if (target != null)
        {
            strike(target, owner, 3f + draw * 6f);
            setPos(target.getBoundingBox().getCenter());
        }
        // Só respingos: a onda de choque de SpellFx.impact desenharia círculos.
        server.sendParticles(ParticleTypes.SPLASH, getX(), getY(), getZ(), 14, 0.25, 0.25, 0.25, 0.1);
        sound(SoundEvents.ARROW_HIT, 1f, 1.2f + 0.2f * (BOUNCES - state()));
        hooked = target == null || state() == 0 ? null : foes(server, position(), BOUNCE_REACH).stream()
                .filter(e -> !hit.contains(e.getId()) && hostile(e, owner) && e.hasLineOfSight(target))
                .min(Comparator.comparingDouble(e -> e.distanceToSqr(target))).orElse(null);
        if (hooked == null)
        {
            discard();
            return;
        }
        entityData.set(STATE, state() - 1);
        draw -= 0.4f;
    }

    /**
     * A espinha prende um inimigo e ele vira o peso do chicote: fica no ponto para onde o dono olha, e tudo em que bate
     * com força (outros inimigos, chão, paredes) machuca os dois. Quando o dono solta, ele é arremessado.
     */
    private void puppet(ServerLevel server, Entity owner)
    {
        setPos(owner.position());
        LivingEntity e = hooked;
        if (e == null || !e.isAlive() || e.level() != server || e.distanceTo(owner) > GRAB_REACH * 2)
        {
            letGo(owner);
            discard();
            return;
        }
        if (tickCount == 1)
        {
            strike(e, owner, 4f);
            sound(SoundEvents.CHAIN_BREAK, 1.2f, 0.6f);
            if (yielding(e) < 0.3)
            {
                // Pesado demais para levantar: a espinha só rasga.
                strike(e, owner, 10f);
                letGo(owner);
                discard();
                return;
            }
        }
        Vec3 moved = swungFrom == null ? Vec3.ZERO : e.position().subtract(swungFrom);
        swungFrom = e.position();
        boolean crashed = tickCount >= nextCrash && crash(server, owner, e, moved);
        if (thrown)
        {
            if (crashed || tickCount > nextCrash + 40)
                discard();
            return;
        }
        boolean held = owner instanceof Player p && p.isUsingItem() && p.getUseItem().getItem() instanceof WeaponItem item
                && item.weapon() == ArcaneWeapon.SPINE_LASH;
        if (!held || tickCount > GRIP)
        {
            letGo(owner);
            thrown = true;
            entityData.set(STATE, 0);
            nextCrash = tickCount + 2;
            e.setDeltaMovement(owner.getLookAngle().scale(2).add(0, 0.25, 0));
            e.hurtMarked = true;
            sound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.2f, 0.6f);
            return;
        }
        Vec3 to = owner.getEyePosition().add(owner.getLookAngle().scale(LEASH)).subtract(e.getBoundingBox().getCenter()).scale(0.4);
        e.setDeltaMovement(to.length() > 1.6 ? to.normalize().scale(1.6) : to);
        e.hurtMarked = true;
        e.fallDistance = 0;
    }

    /** O inimigo preso (ou arremessado) bateu em alguém, no chão ou numa parede com velocidade suficiente? */
    private boolean crash(ServerLevel server, Entity owner, LivingEntity e, Vec3 moved)
    {
        // Na batida ele já parou: conta a maior velocidade entre este tick e o anterior.
        double speed = Math.max(moved.length(), lastSpeed);
        lastSpeed = moved.length();
        if (speed < 0.45)
            return false;
        float force = thrown ? 1.6f : 1f;
        List<LivingEntity> others = new ArrayList<>(foes(server, e.position(), thrown ? 3 : 4));
        others.removeIf(o -> o == e || !thrown && !o.getBoundingBox().inflate(0.5).intersects(e.getBoundingBox()));
        boolean wall = e.horizontalCollision || e.verticalCollision;
        boolean touching = others.stream().anyMatch(o -> o.getBoundingBox().inflate(0.4).intersects(e.getBoundingBox()));
        if (!wall && !touching)
            return false;
        for (LivingEntity o : others)
        {
            strike(o, owner, 7f * force);
            shove(o, o.position().subtract(e.position()).add(moved), 0.7, 0.35);
        }
        strike(e, owner, (wall ? 6f : 4f) * force);
        nextCrash = tickCount + 8;
        server.sendParticles(ParticleTypes.CRIT, e.getX(), e.getY(0.5), e.getZ(), 20, 0.4, 0.4, 0.4, 0.4);
        SpellFx.impact(server, SpellElement.DEATH, e.getBoundingBox().getCenter(), thrown ? 1.6f : 0.8f);
        server.playSound(null, e.blockPosition(), SoundEvents.SKELETON_HURT, SoundSource.PLAYERS, 1.2f, 0.6f);
        server.playSound(null, e.blockPosition(), SoundEvents.PLAYER_ATTACK_KNOCKBACK, SoundSource.PLAYERS, 1.2f, 0.7f);
        return true;
    }

    private static void letGo(Entity owner)
    {
        if (owner instanceof Player p && p.isUsingItem() && p.getUseItem().getItem() instanceof WeaponItem)
            p.stopUsingItem();
    }

    // ---------- ajudas ----------

    private boolean blocked(Vec3 at)
    {
        return !level().noCollision(this, new AABB(at, at).inflate(0.3, 0, 0.3).expandTowards(0, 0.9, 0));
    }
}

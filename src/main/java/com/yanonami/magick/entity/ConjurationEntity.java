package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.Comparator;
import java.util.List;

/** As conjurações: Trono de Olhos, Cartas do Bruxo, Fera de Almas, Trilha de Geodos, Rugido do Dragão e Abraço de Tinta (modelos de tools/Conjurations.java). */
public class ConjurationEntity extends ForbiddenEffectEntity
{
    public enum Kind
    {
        THRONE(SpellElement.LIGHT, 104), CARDS(SpellElement.AIR, 70), SOUL_BEAST(SpellElement.DEATH, 26), GEODES(SpellElement.EARTH, 52),
        DRAGON(SpellElement.FIRE, 56), INK(SpellElement.WATER, 48);

        public final SpellElement element;
        public final int life;

        Kind(SpellElement element, int life)
        {
            this.element = element;
            this.life = life;
        }
    }

    // Tempos (em ticks) que o desenho também usa.
    /** Trono: os disparos do olho e quando os anéis viram serra. */
    public static final int[] BEAMS = {18, 29, 40, 51};
    public static final int SAW = 62, CARDS = 8, GEODES = 7, GEODE_BURST = 46;
    /** Dragão: quando abre a boca e quando fecha. Tinta: quando agarra e quando esmaga. */
    public static final int ROAR = 12, HUSH = 48, GRAB = 8, SLAM = 36;
    public static final float INK_RADIUS = 4f;
    /** Marca de "nenhum alvo" em {@link #spot()}. */
    private static final Vector3f NOWHERE = new Vector3f(0, -9999, 0);

    private static final EntityDataAccessor<Integer> KIND = SynchedEntityData.defineId(ConjurationEntity.class, EntityDataSerializers.INT);
    /** Qual carta do baralho ou qual cacho da trilha (cada um espera a sua vez). */
    private static final EntityDataAccessor<Integer> INDEX = SynchedEntityData.defineId(ConjurationEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Vector3f> AIM = SynchedEntityData.defineId(ConjurationEntity.class, EntityDataSerializers.VECTOR3);
    /** Onde o olho do Trono acertou por último. */
    private static final EntityDataAccessor<Vector3f> SPOT = SynchedEntityData.defineId(ConjurationEntity.class, EntityDataSerializers.VECTOR3);

    public ConjurationEntity(EntityType<? extends ConjurationEntity> type, Level level)
    {
        super(type, level);
        noCulling = true;
    }

    public static void conjure(ServerPlayer caster, Kind kind)
    {
        Vec3 look = caster.getLookAngle(), flat = Vec3.directionFromRotation(0, caster.getYRot());
        switch (kind)
        {
            case THRONE -> spawn(caster, kind, 0, seat(caster).add(0, 1.5, 0), look);
            case CARDS -> {
                for (int i = 0; i < CARDS; i++)
                    spawn(caster, kind, i, orbit(caster, i, 0), look);
            }
            case SOUL_BEAST -> spawn(caster, kind, 0, caster.getEyePosition().add(look.scale(0.8)), look);
            case DRAGON -> spawn(caster, kind, 0, shoulder(caster), look);
            case INK -> spawn(caster, kind, 0, near(caster, 20), flat);
            case GEODES -> {
                // Cada cacho nasce no chão, um passo à frente do outro; uma parede ou um buraco interrompe a trilha.
                Vec3 at = caster.position();
                for (int i = 0; i < GEODES; i++)
                {
                    Vec3 next = at.add(flat.scale(2.1));
                    BlockHitResult ground = caster.level().clip(new ClipContext(next.add(0, 1.6, 0), next.add(0, -4, 0),
                            ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, caster));
                    if (ground.getType() == HitResult.Type.MISS || ground.isInside())
                        break;
                    at = ground.getLocation();
                    spawn(caster, kind, i, at, flat);
                }
            }
        }
    }

    private static void spawn(ServerPlayer caster, Kind kind, int index, Vec3 at, Vec3 aim)
    {
        ConjurationEntity e = new ConjurationEntity(ModEntities.CONJURATION.get(), caster.level());
        e.entityData.set(KIND, kind.ordinal());
        e.entityData.set(INDEX, index);
        e.aim(aim);
        e.setup(caster, at);
        caster.level().addFreshEntity(e);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(KIND, 0);
        entityData.define(INDEX, 0);
        entityData.define(AIM, new Vector3f(0, 0, 1));
        entityData.define(SPOT, NOWHERE);
    }

    public Kind kind()
    {
        return Kind.values()[Math.floorMod(entityData.get(KIND), Kind.values().length)];
    }

    public int index()
    {
        return entityData.get(INDEX);
    }

    public Vec3 aim()
    {
        return new Vec3(entityData.get(AIM));
    }

    private void aim(Vec3 v)
    {
        entityData.set(AIM, v.toVector3f());
    }

    /** O ponto que o olho do Trono fita, ou nulo se não há inimigo. */
    public @Nullable Vec3 spot()
    {
        Vector3f s = entityData.get(SPOT);
        return s.y < -5000 ? null : new Vec3(s);
    }

    /** Quando a carta deixa a roda em volta do dono. */
    public static int launch(int index)
    {
        return 10 + index * 3;
    }

    /** Quando o cacho da trilha rompe o chão. */
    public static int sprout(int index)
    {
        return index * 2;
    }

    @Override
    public void tick()
    {
        super.tick();
        Kind kind = kind();
        if (!(level() instanceof ServerLevel server))
        {
            if (kind != Kind.GEODES || tickCount > sprout(index()))
                level().addParticle(kind == Kind.SOUL_BEAST ? ParticleTypes.SOUL_FIRE_FLAME : kind == Kind.INK ? ParticleTypes.SQUID_INK : SpellFx.mote(kind.element, 0.8f),
                        getRandomX(1.5), getY() + random.nextDouble(), getRandomZ(1.5), 0, 0.02, 0);
            return;
        }
        Entity owner = owner(server);
        if (owner == null || !owner.isAlive() || owner.level() != server || tickCount > kind.life + (kind == Kind.GEODES ? sprout(index()) : 0))
        {
            discard();
            return;
        }
        switch (kind)
        {
            case THRONE -> throne(server, owner);
            case CARDS -> card(server, owner);
            case SOUL_BEAST -> beast(server, owner);
            case GEODES -> geode(server, owner);
            case DRAGON -> dragon(server, owner);
            case INK -> ink(server, owner);
        }
    }

    // ---------- um método por conjuração ----------

    /** O Trono paira sobre o dono e o olho dispara nos inimigos; no fim os anéis viram uma serra que os persegue. */
    private void throne(ServerLevel server, Entity owner)
    {
        if (tickCount == 1)
            sound(SoundEvents.BEACON_ACTIVATE, 1.5f, 1.5f);
        if (tickCount < SAW)
        {
            setPos(position().lerp(seat(owner), 0.3));
            for (int beam : BEAMS)
            {
                // O olho encontra o alvo um pouco antes de disparar.
                if (tickCount == beam - 5)
                {
                    LivingEntity target = nearest(server, owner, 20);
                    entityData.set(SPOT, target == null ? NOWHERE : chest(target).toVector3f());
                }
                Vec3 spot = spot();
                if (tickCount != beam || spot == null)
                    continue;
                for (LivingEntity e : foes(server, spot, 1.8))
                    strike(e, owner, 5f);
                SpellFx.impact(server, SpellElement.LIGHT, spot, 1f);
                sound(SoundEvents.GUARDIAN_ATTACK, 1.5f, 1.7f);
            }
            return;
        }
        if (tickCount == SAW)
            sound(SoundEvents.TRIDENT_RIPTIDE_2, 1.5f, 1.3f);
        LivingEntity target = nearest(server, owner, 18);
        Vec3 way = target != null ? chest(target).subtract(position()) : owner.getLookAngle();
        aim(way.normalize());
        advance(way.normalize().scale(Math.min(way.length(), 0.8)));
        if (tickCount % 4 != 0)
            return;
        for (LivingEntity e : foes(server, position().add(0, -1, 0), 2.6))
        {
            strike(e, owner, 3f);
            server.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY(0.6), e.getZ(), 1, 0.3, 0.2, 0.3, 0);
        }
        sound(SoundEvents.GRINDSTONE_USE, 0.6f, 1.8f);
    }

    private static Vec3 seat(Entity owner)
    {
        return owner.position().add(Vec3.directionFromRotation(0, owner.getYRot()).scale(1.5)).add(0, 3.4, 0);
    }

    /** As cartas giram em volta do dono e saem uma a uma atrás dos inimigos; cada naipe tem o seu efeito. */
    private void card(ServerLevel server, Entity owner)
    {
        int launch = launch(index());
        if (tickCount < launch)
        {
            setPos(orbit(owner, index(), tickCount));
            return;
        }
        if (tickCount == launch)
        {
            aim(owner.getEyePosition().add(owner.getLookAngle().scale(18)).subtract(position()).normalize());
            sound(SoundEvents.BOOK_PAGE_TURN, 1.2f, 1.5f);
        }
        LivingEntity target = nearest(server, owner, 12);
        if (target != null)
        {
            Vec3 to = chest(target).subtract(position()).normalize();
            if (to.dot(aim()) > 0.2)
                aim(aim().lerp(to, 0.3).normalize());
        }
        boolean free = advance(aim().scale(1.1));
        for (LivingEntity e : touched(server, 0.5))
        {
            strike(e, owner, 4f);
            switch (index() % 4)
            {
                case 0 -> e.setSecondsOnFire(4);
                case 1 -> e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2));
                case 2 -> {
                    if (owner instanceof LivingEntity living)
                        living.heal(1.5f);
                }
                default -> foes(server, e.position(), 5).stream().filter(o -> o != e && hostile(o, owner)).findFirst().ifPresent(o -> {
                    strike(o, owner, 3f);
                    SpellFx.crackle(server, SpellElement.LIGHTNING, chest(e), chest(o), random);
                });
            }
            SpellElement[] suits = {SpellElement.FIRE, SpellElement.ICE, SpellElement.DEATH, SpellElement.LIGHTNING};
            SpellFx.impact(server, suits[index() % 4], position(), 0.6f);
            free = false;
            break;
        }
        if (!free)
        {
            sound(SoundEvents.AMETHYST_BLOCK_HIT, 1f, 1.5f);
            discard();
        }
    }

    private static Vec3 orbit(Entity owner, int index, int age)
    {
        double a = index * Math.PI * 2 / CARDS + age * 0.16;
        return owner.position().add(Math.cos(a) * 1.6, 1.15, Math.sin(a) * 1.6);
    }

    /** A cabeça de almas avança mordendo e arrastando tudo; cada mordida devolve vida ao dono. */
    private void beast(ServerLevel server, Entity owner)
    {
        if (tickCount == 1)
            sound(SoundEvents.WARDEN_ROAR, 1.2f, 1.6f);
        if (!advance(aim().scale(0.85)))
        {
            // Descendo, ela resvala no chão e segue reta; de frente para uma parede, se desfaz.
            if (aim().y >= 0)
            {
                SpellFx.impact(server, SpellElement.DEATH, position(), 1.5f);
                discard();
                return;
            }
            setPos(position().add(0, 0.9, 0));
            aim(aim().multiply(1, 0, 1).add(0, 0.001, 0).normalize());
        }
        for (LivingEntity e : touched(server, 1.4))
        {
            strike(e, owner, 12f);
            pull(e, aim(), 1.2);
            if (owner instanceof LivingEntity living)
                living.heal(2f);
            server.sendParticles(ParticleTypes.SCULK_SOUL, e.getX(), e.getY(0.6), e.getZ(), 14, 0.3, 0.4, 0.3, 0.05);
            sound(SoundEvents.EVOKER_FANGS_ATTACK, 1.2f, 0.7f);
        }
    }

    /** O cacho rompe o chão erguendo quem está em cima; depois de um tempo estilhaça. */
    private void geode(ServerLevel server, Entity owner)
    {
        int age = tickCount - sprout(index());
        boolean burst = age == GEODE_BURST;
        if (age != 1 && !burst)
            return;
        for (LivingEntity e : foes(server, position(), burst ? 2.2 : 1.6))
        {
            strike(e, owner, burst ? 3f : 7f);
            shove(e, e.position().subtract(position()), burst ? 0.4 : 0.1, burst ? 0.2 : 0.5);
        }
        SpellFx.impact(server, SpellElement.EARTH, position().add(0, 0.6, 0), burst ? 1f : 0.7f);
        sound(burst ? SoundEvents.AMETHYST_CLUSTER_BREAK : SoundEvents.AMETHYST_BLOCK_CHIME, 1.3f, 0.7f + index() * 0.1f);
    }

    /** O dragão se ergue atrás do dono e ruge fogo para onde ele olha; enquanto isso, a aura o fortalece. */
    private void dragon(ServerLevel server, Entity owner)
    {
        setPos(position().lerp(shoulder(owner), 0.5));
        Vec3 eye = owner.getEyePosition(), look = owner.getLookAngle();
        aim(eye.add(look.scale(9)).subtract(position()).normalize());
        if (tickCount == 1 && owner instanceof LivingEntity living)
        {
            living.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 0));
            living.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 0));
        }
        if (tickCount == ROAR)
            sound(SoundEvents.ENDER_DRAGON_GROWL, 1.5f, 1.1f);
        if (tickCount < ROAR || tickCount >= HUSH)
            return;
        Vec3 mouth = position().add(aim().scale(2));
        for (int i = 0; i < 6; i++)
        {
            Vec3 v = aim().add(random.nextGaussian() * 0.12, random.nextGaussian() * 0.12, random.nextGaussian() * 0.12);
            server.sendParticles(ParticleTypes.FLAME, mouth.x, mouth.y, mouth.z, 0, v.x, v.y, v.z, 0.75);
        }
        if (tickCount % 4 != 0)
            return;
        sound(SoundEvents.FIRECHARGE_USE, 0.7f, 0.6f);
        for (LivingEntity e : foes(server, owner.position(), 11))
        {
            Vec3 way = e.getBoundingBox().getCenter().subtract(eye);
            if (way.normalize().dot(look) < 0.8)
                continue;
            // Sem o recuo do golpe: senão a primeira labareda já joga o alvo para fora do fogo.
            Vec3 motion = e.getDeltaMovement();
            strike(e, owner, 3f);
            e.setDeltaMovement(motion);
            e.setSecondsOnFire(4);
        }
    }

    private static Vec3 shoulder(Entity owner)
    {
        return owner.position().add(Vec3.directionFromRotation(0, owner.getYRot()).scale(-0.8)).add(0, 3.3, 0);
    }

    /** Tentáculos de tinta brotam de uma poça, erguem quem está nela e batem todos no chão, cegos. */
    private void ink(ServerLevel server, Entity owner)
    {
        if (tickCount == 1)
            sound(SoundEvents.SQUID_SQUIRT, 1.5f, 0.6f);
        if (tickCount < GRAB || tickCount > SLAM)
            return;
        List<LivingEntity> caught = foes(server, position(), INK_RADIUS);
        if (tickCount == GRAB)
        {
            for (LivingEntity e : caught)
                strike(e, owner, 4f);
            sound(SoundEvents.SLIME_ATTACK, 1.5f, 0.5f);
        }
        if (tickCount < SLAM)
        {
            // Segura cada um onde foi pego, acima do chão.
            for (LivingEntity e : caught)
            {
                Vec3 lift = new Vec3(0, getY() + 2.2 - e.getY(), 0);
                pull(e, lift, 0.3);
            }
            return;
        }
        for (LivingEntity e : caught)
        {
            strike(e, owner, 10f);
            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80));
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2));
            shove(e, Vec3.ZERO, 0, -1.2);
        }
        server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.4, getZ(), 60, 2, 0.2, 2, 0.1);
        SpellFx.impact(server, SpellElement.WATER, position().add(0, 0.5, 0), 2f);
        sound(SoundEvents.PLAYER_SPLASH_HIGH_SPEED, 1.5f, 0.6f);
    }

    /** O inimigo de verdade mais perto (as conjurações escolhem o alvo sozinhas: nunca um bicho manso). */
    private @Nullable LivingEntity nearest(ServerLevel server, Entity owner, double range)
    {
        return foes(server, position(), range).stream().filter(e -> hostile(e, owner))
                .min(Comparator.comparingDouble(e -> e.distanceToSqr(this))).orElse(null);
    }
}

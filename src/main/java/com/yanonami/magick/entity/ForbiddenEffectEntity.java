package com.yanonami.magick.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/** Base das magias proibidas que são uma coisa no mundo (não salvas, sem física, com dono e alvos). */
public abstract class ForbiddenEffectEntity extends Entity
{
    protected @Nullable UUID ownerId;
    /** Quem já foi atingido (ver {@link #touched}). */
    protected final Set<Integer> hit = new HashSet<>();

    protected ForbiddenEffectEntity(EntityType<?> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    protected void setup(Player owner, Vec3 at)
    {
        ownerId = owner.getUUID();
        setPos(at);
        Vec3 toward = owner.position().subtract(at);
        setYRot((float) Math.toDegrees(Math.atan2(-toward.x, toward.z)));
        yRotO = getYRot();
    }

    protected @Nullable Entity owner(ServerLevel server)
    {
        return ownerId != null ? server.getEntity(ownerId) : null;
    }

    /** Inimigos vivos num raio, alcançando até {@code height} acima do centro. */
    protected List<LivingEntity> foes(ServerLevel server, Vec3 center, double radius, double height)
    {
        Entity owner = owner(server);
        return server.getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(center, center).inflate(radius, 2, radius).expandTowards(0, height, 0),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative()) && e.position().multiply(1, 0, 1).distanceTo(center.multiply(1, 0, 1)) <= radius + 0.5
                        && !(e instanceof com.yanonami.magick.entity.PatronEntity pe && pe.isBonded() && owner != null && owner.getUUID().equals(pe.ownerId())));
    }

    /** Inimigos vivos num raio (sem o dono, aliados, espectadores e jogadores no criativo). */
    protected List<LivingEntity> foes(ServerLevel server, Vec3 center, double radius)
    {
        Entity owner = owner(server);
        return server.getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(center, center).inflate(radius, 4, radius),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative()) && e.position().distanceTo(center) <= radius + 0.5
                        && !(e instanceof com.yanonami.magick.entity.PatronEntity pe && pe.isBonded() && owner != null && owner.getUUID().equals(pe.ownerId())));
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }

    // ---------- ajudas dos golpes ----------

    /** Ponto no chão para onde o jogador olha, a no máximo "range" blocos. */
    protected static Vec3 near(Player caster, double range)
    {
        Vec3 at = PhoenixEntity.aim(caster), way = at.subtract(caster.position());
        if (way.length() <= range)
            return at;
        Vec3 cut = caster.position().add(way.normalize().scale(range));
        HitResult ground = caster.level().clip(new ClipContext(cut.add(0, 6, 0), cut.add(0, -30, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, caster));
        return ground.getType() == HitResult.Type.MISS ? cut : ground.getLocation();
    }

    protected void sound(SoundEvent sound, float volume, float pitch)
    {
        level().playSound(null, getX(), getY(), getZ(), sound, SoundSource.PLAYERS, volume, pitch);
    }

    protected static Vec3 chest(Entity e)
    {
        return e.position().add(0, e.getBbHeight() * 0.6, 0);
    }

    /** Anda "step"; se houver parede no caminho, para nela e devolve false. */
    protected boolean advance(Vec3 step)
    {
        Vec3 from = position(), to = from.add(step);
        HitResult wall = level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        boolean free = wall.getType() == HitResult.Type.MISS;
        setPos(free ? to : wall.getLocation().subtract(step.normalize().scale(0.1)));
        return free;
    }

    /** Inimigos tocados no trecho andado neste tick, cada um uma vez só. */
    protected List<LivingEntity> touched(ServerLevel server, double reach)
    {
        Vec3 from = new Vec3(xo, yo, zo), to = position();
        List<LivingEntity> found = new ArrayList<>();
        for (LivingEntity e : foes(server, to, reach + 5))
        {
            AABB box = e.getBoundingBox().inflate(reach);
            if ((box.contains(to) || box.clip(from, to).isPresent()) && hit.add(e.getId()))
                found.add(e);
        }
        return found;
    }

    protected void strike(LivingEntity e, Entity owner, float damage)
    {
        e.invulnerableTime = 0;
        e.hurt(damageSources().indirectMagic(this, owner), damage);
        e.invulnerableTime = 0;
    }

    protected static double yielding(LivingEntity e)
    {
        return 1 - Math.min(1, e.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
    }

    protected static void shove(LivingEntity e, Vec3 dir, double flat, double up)
    {
        Vec3 v = dir.multiply(1, 0, 1).normalize().scale(flat).add(0, up, 0).scale(yielding(e));
        e.push(v.x, v.y, v.z);
        e.hurtMarked = true;
    }

    protected static void pull(LivingEntity e, Vec3 way, double speed)
    {
        double k = yielding(e);
        if (k <= 0)
            return;
        e.setDeltaMovement(way.normalize().scale(Math.min(speed, way.length()) * k));
        e.hurtMarked = true;
        e.fallDistance = 0;
    }

    /** Se "e" é mesmo um inimigo de "owner", para os poderes que escolhem o alvo sozinhos (nunca um bicho manso ou outro jogador em paz). */
    public static boolean hostile(LivingEntity e, Entity owner)
    {
        if (e instanceof PatronEntity patron && patron.isBonded() || owner.isAlliedTo(e))
            return false;
        return e instanceof Enemy || e instanceof Mob mob && mob.getTarget() == owner
                || owner instanceof LivingEntity living && (living.getLastHurtMob() == e || living.getLastHurtByMob() == e);
    }
}

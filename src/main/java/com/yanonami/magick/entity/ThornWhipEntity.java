package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Chicote de Espinhos: uma vinha espinhenta sai da mão do jogador, estica até {@link #REACH} blocos
 * (ou até a parede) e estala em {@link #CRACK}: tudo ao longo dela leva dano, fica envenenado e é puxado
 * até o jogador, ficando enraizado por um instante. Depois a vinha recolhe. A entidade fica na mão do
 * jogador e guarda a direção do golpe na rotação.
 */
public class ThornWhipEntity extends Entity
{
    public static final int CRACK = 5, LIFE = 15;
    public static final float REACH = 9f;
    private static final float DAMAGE = 6f;

    private @Nullable UUID ownerId;

    public ThornWhipEntity(EntityType<? extends ThornWhipEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public ThornWhipEntity(Level level, Player owner)
    {
        this(ModEntities.THORN_WHIP.get(), level);
        ownerId = owner.getUUID();
        follow(owner);
        setYRot(owner.getYRot());
        setXRot(owner.getXRot());
        yRotO = getYRot();
        xRotO = getXRot();
    }

    @Override
    protected void defineSynchedData() {}

    private void follow(Entity owner)
    {
        if (owner instanceof Player p)
            setPos(SpellFx.handPosition(p));
    }

    public Vec3 facing()
    {
        return Vec3.directionFromRotation(getXRot(), getYRot());
    }

    /** Quanto a vinha está esticada (0..1) no tempo dado: estica rápido até o estalo e recolhe depois. */
    public static float extension(float age)
    {
        if (age < CRACK)
            return (float) Math.sin(age / CRACK * Math.PI / 2);
        return Math.max(0f, 1f - (age - CRACK - 2) / (LIFE - CRACK - 2));
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount > LIFE || owner == null)
        {
            discard();
            return;
        }
        follow(owner);
        if (tickCount == CRACK)
            crack(server, owner);
    }

    private void crack(ServerLevel server, Entity owner)
    {
        Vec3 from = position(), dir = facing();
        HitResult wall = server.clip(new ClipContext(from, from.add(dir.scale(REACH)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        double reach = wall.getType() == HitResult.Type.MISS ? REACH : wall.getLocation().distanceTo(from);
        Vec3 end = from.add(dir.scale(reach));
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().expandTowards(dir.scale(reach)).inflate(1.2),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !owner.isAlliedTo(e) && !(e instanceof Player p && p.isCreative())))
        {
            Vec3 c = e.getBoundingBox().getCenter();
            double t = Math.max(0, Math.min(reach, c.subtract(from).dot(dir)));
            if (c.distanceTo(from.add(dir.scale(t))) > 1.0 + e.getBbWidth() / 2)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
            e.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0));
            e.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), 25, 0));
            Vec3 pull = owner.position().subtract(e.position()).normalize().scale(Math.min(1.2, 0.35 + t * 0.12));
            e.setDeltaMovement(pull.x, 0.35, pull.z);
            e.hurtMarked = true;
            server.sendParticles(ParticleTypes.COMPOSTER, c.x, c.y, c.z, 12, 0.3, 0.4, 0.3, 0.05);
            server.sendParticles(SpellFx.spark(SpellElement.NATURE, true, 1f), c.x, c.y, c.z, 5, 0.3, 0.3, 0.3, 0.08);
        }
        server.sendParticles(ParticleTypes.COMPOSTER, end.x, end.y, end.z, 15, 0.3, 0.3, 0.3, 0.05);
        server.sendParticles(SpellFx.shockwave(SpellElement.NATURE, false, 1.2f), end.x, end.y, end.z, 1, 0, 0, 0, 0);
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 1.5f);
        playSound(SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, 1.5f, 0.6f);
        playSound(SoundEvents.FISHING_BOBBER_RETRIEVE, 1.2f, 0.6f);
    }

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
}

package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Dragão do Inverno: a cabeça de um dragão de cristal sai de um portal acima e atrás do jogador e o
 * acompanha, mirando para onde ele olha. Fases (o cliente usa as mesmas para animar):
 * surge até {@link #EMERGE}; sopra uma nevasca em cone até {@link #BREATH_END} (dano, lentidão e
 * congelamento a cada {@link #BREATH_EVERY} ticks); dá uma mordida em {@link #SNAP}; some até {@link #LIFE}.
 */
public class WinterDragonEntity extends Entity
{
    public static final int EMERGE = 14, BREATH_END = 74, SNAP = 80, LIFE = 98, BREATH_EVERY = 4;
    /** Escala do modelo e distância do pivô (pescoço) até a boca, em blocos. */
    public static final float SCALE = 1.6f, MOUTH = 1.3f;
    private static final double RANGE = 11, CONE = 0.86;
    private static final float BREATH_DAMAGE = 3f, SNAP_DAMAGE = 12f;

    private @Nullable UUID ownerId;

    public WinterDragonEntity(EntityType<? extends WinterDragonEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public WinterDragonEntity(Level level, Player owner)
    {
        this(ModEntities.WINTER_DRAGON.get(), level);
        ownerId = owner.getUUID();
        follow(owner);
        yRotO = getYRot();
        xRotO = getXRot();
    }

    @Override
    protected void defineSynchedData() {}

    private void follow(Entity owner)
    {
        Vec3 look = owner.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize();
        setPos(owner.getEyePosition().add(0, 1.3, 0).subtract(flat.scale(0.9)));
        setYRot(owner.getYRot());
        setXRot(Mth.clamp(owner.getXRot(), -35f, 40f));
    }

    public Vec3 facing()
    {
        return Vec3.directionFromRotation(getXRot(), getYRot());
    }

    public Vec3 mouth()
    {
        return position().add(facing().scale(MOUTH));
    }

    public boolean breathing()
    {
        return tickCount >= EMERGE && tickCount < BREATH_END;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        if (tickCount > LIFE || owner == null || !owner.isAlive())
        {
            discard();
            return;
        }
        follow(owner);
        Vec3 mouth = mouth(), dir = facing();

        if (tickCount == 1)
        {
            playSound(SoundEvents.GLASS_BREAK, 1.5f, 0.5f);
            playSound(SoundEvents.ENDER_DRAGON_GROWL, 0.8f, 1.6f);
        }
        if (tickCount == EMERGE)
            playSound(SoundEvents.ENDER_DRAGON_SHOOT, 1.5f, 0.6f);

        if (breathing())
        {
            // Nevasca: flocos e brilhos voando em cone a partir da boca.
            for (int i = 0; i < 10; i++)
            {
                Vec3 v = dir.add((random.nextDouble() - 0.5) * 0.35, (random.nextDouble() - 0.5) * 0.35, (random.nextDouble() - 0.5) * 0.35)
                        .normalize().scale(0.6 + random.nextDouble() * 0.5);
                server.sendParticles(ParticleTypes.SNOWFLAKE, mouth.x, mouth.y, mouth.z, 0, v.x, v.y, v.z, 1);
                if (i % 3 == 0)
                    server.sendParticles(ParticleTypes.CLOUD, mouth.x, mouth.y, mouth.z, 0, v.x * 0.7, v.y * 0.7, v.z * 0.7, 1);
            }
            if (tickCount % 3 == 0)
                server.sendParticles(SpellFx.mote(SpellElement.ICE, 1.3f), mouth.x + dir.x * 3, mouth.y + dir.y * 3, mouth.z + dir.z * 3,
                        4, 0.6, 0.6, 0.6, 0.05);
            if (tickCount % 8 == 0)
                playSound(SoundEvents.POWDER_SNOW_FALL, 1.5f, 0.5f);
            if ((tickCount - EMERGE) % BREATH_EVERY == 0)
                for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RANGE), e -> canHurt(e, owner)))
                {
                    Vec3 to = e.getBoundingBox().getCenter().subtract(mouth);
                    if (to.length() > RANGE || to.normalize().dot(dir) < CONE)
                        continue;
                    e.hurt(damageSources().indirectMagic(this, owner), BREATH_DAMAGE);
                    e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 3));
                    e.setTicksFrozen(Math.min(e.getTicksFrozen() + 30, e.getTicksRequiredToFreeze() + 160));
                }
        }
        if (tickCount == SNAP - 3)
            playSound(SoundEvents.ENDER_DRAGON_GROWL, 1.2f, 1.2f);
        if (tickCount == SNAP)
        {
            Vec3 bite = mouth.add(dir.scale(1.5));
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().move(dir.scale(2.5)).inflate(4), e -> canHurt(e, owner)))
            {
                if (e.getBoundingBox().getCenter().distanceTo(bite) > 4)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), SNAP_DAMAGE);
                e.setTicksFrozen(e.getTicksRequiredToFreeze() + 200);
                e.push(dir.x * 0.8, 0.3, dir.z * 0.8);
                e.hurtMarked = true;
            }
            server.sendParticles(SpellFx.shockwave(SpellElement.ICE, true, 3f), bite.x, bite.y, bite.z, 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.SNOWFLAKE, bite.x, bite.y, bite.z, 50, 1, 1, 1, 0.2);
            SpellFx.impact(server, SpellElement.ICE, bite, 1.2f);
            playSound(SoundEvents.GLASS_BREAK, 2f, 0.7f);
            playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1.5f, 0.6f);
        }
        if (tickCount == LIFE - 10)
        {
            server.sendParticles(ParticleTypes.SNOWFLAKE, getX(), getY(), getZ(), 60, 1, 0.8, 1, 0.1);
            playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.5f, 0.8f);
        }
    }

    private boolean canHurt(LivingEntity e, Entity owner)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !owner.isAlliedTo(e) && !(e instanceof Player p && p.isCreative());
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

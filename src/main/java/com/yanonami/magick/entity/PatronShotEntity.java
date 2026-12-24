package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Projétil dos patronos (Terra, Raio, Gelo, Gravidade, Morte): o visual é um item (pedra, cristal de
 * gelo, pérola...) e o efeito depende do elemento:
 * - Terra: pedra pesada, cai com gravidade e empurra forte.
 * - Raio: orbe lento que dá choques em quem passar perto e eletrocuta.
 * - Gelo: lasca que congela e deixa lento.
 * - Gravidade: orbe que, ao estourar, puxa todo mundo em volta para o centro.
 * - Morte: pétala que faz murchar (Wither) e apodrecer (Decadência).
 */
public class PatronShotEntity extends ThrowableItemProjectile
{
    private static final EntityDataAccessor<Byte> ELEMENT = SynchedEntityData.defineId(PatronShotEntity.class, EntityDataSerializers.BYTE);
    private float damage = 6f;

    public PatronShotEntity(EntityType<? extends PatronShotEntity> type, Level level)
    {
        super(type, level);
    }

    public PatronShotEntity(Level level, LivingEntity owner, SpellElement element, float damage, ItemStack look)
    {
        super(ModEntities.PATRON_SHOT.get(), owner, level);
        entityData.set(ELEMENT, (byte) element.ordinal());
        this.damage = damage;
        setItem(look);
    }

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(ELEMENT, (byte) SpellElement.EARTH.ordinal());
    }

    public SpellElement element()
    {
        return SpellElement.values()[entityData.get(ELEMENT)];
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.COBBLESTONE;
    }

    @Override
    protected float getGravity()
    {
        return element() == SpellElement.EARTH ? 0.03f : 0f;
    }

    @Override
    public void tick()
    {
        super.tick();
        SpellElement el = element();
        if (level().isClientSide)
        {
            level().addParticle(SpellFx.mote(el, 0.9f), getX(), getY() + 0.15, getZ(), 0, 0, 0);
            if (el == SpellElement.GRAVITY)
                level().addParticle(ParticleTypes.REVERSE_PORTAL, getX(), getY() + 0.15, getZ(), 0, 0, 0);
            return;
        }
        if (tickCount > 100)
        {
            discard();
            return;
        }
        // O orbe de raio dá choques em quem passa perto.
        if (el == SpellElement.LIGHTNING && tickCount % 5 == 0)
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3), this::harms))
            {
                SpellFx.crackle(level(), el, position(), e.getBoundingBox().getCenter(), random);
                e.hurt(damageSources().indirectMagic(this, getOwner()), 2f);
                e.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 40), getOwner());
            }
    }

    private boolean harms(LivingEntity e)
    {
        Entity owner = getOwner();
        if (!e.isAlive() || e == owner || owner != null && owner.isAlliedTo(e))
            return false;
        return !(owner instanceof PatronEntity patron) || patron.canHarmTarget(e);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        if (entity instanceof LivingEntity living && !harms(living))
            return false;
        return super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        Entity e = result.getEntity();
        Entity owner = getOwner();
        e.hurt(damageSources().mobProjectile(this, owner instanceof LivingEntity l ? l : null), damage);
        if (!(e instanceof LivingEntity living))
            return;
        switch (element())
        {
            case EARTH -> {
                Vec3 push = getDeltaMovement().multiply(1, 0, 1).normalize();
                living.setDeltaMovement(living.getDeltaMovement().add(push.x * 1.1, 0.4, push.z * 1.1));
                living.hurtMarked = true;
            }
            case LIGHTNING -> living.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 80, 1), owner);
            case ICE -> {
                living.setTicksFrozen(Math.min(living.getTicksRequiredToFreeze() + 120, living.getTicksFrozen() + 120));
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2), owner);
            }
            case DEATH -> {
                living.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 1), owner);
                living.addEffect(new MobEffectInstance(ModEffects.DECAY.get(), 80, 0), owner);
            }
            case NATURE -> living.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 1), owner);
            case LIGHT -> {
                living.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), owner);
                if (living.isInvertedHealAndHarm())
                    living.setSecondsOnFire(4);
            }
            case AIR -> {
                Vec3 push = getDeltaMovement().multiply(1, 0, 1).normalize();
                living.setDeltaMovement(living.getDeltaMovement().add(push.x * 0.8, 0.6, push.z * 0.8));
                living.hurtMarked = true;
            }
            default -> {}
        }
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!(level() instanceof ServerLevel server))
            return;
        SpellElement el = element();
        server.sendParticles(SpellFx.spark(el, true, 1f), getX(), getY(), getZ(), 16, 0.3, 0.3, 0.3, 0.2);
        switch (el)
        {
            case EARTH -> playSound(SoundEvents.STONE_BREAK, 1.5f, 0.7f);
            case LIGHTNING -> playSound(SoundEvents.TRIDENT_THUNDER, 0.6f, 1.6f);
            case ICE -> playSound(SoundEvents.GLASS_BREAK, 1.2f, 1.3f);
            case GRAVITY -> {
                // Implosão: puxa quem está perto para o centro.
                playSound(SoundEvents.ENDERMAN_TELEPORT, 1.5f, 0.5f);
                server.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY(), getZ(), 60, 1.5, 1.5, 1.5, 0.1);
                for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, new AABB(position(), position()).inflate(4), this::harms))
                {
                    Vec3 in = position().subtract(e.position());
                    e.setDeltaMovement(e.getDeltaMovement().add(in.normalize().scale(0.8)).add(0, 0.2, 0));
                    e.hurtMarked = true;
                    e.hurt(damageSources().indirectMagic(this, getOwner()), damage * 0.5f);
                }
            }
            case DEATH -> playSound(SoundEvents.SOUL_ESCAPE, 1.2f, 1.2f);
            default -> {}
        }
        discard();
    }
}

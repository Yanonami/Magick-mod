package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** Livro arremessado pelo Golem de Tomos: voa reto (sem gravidade) e faz o alvo flutuar (Levitação). */
public class FlyingTomeEntity extends ThrowableItemProjectile
{
    public FlyingTomeEntity(EntityType<? extends FlyingTomeEntity> type, Level level)
    {
        super(type, level);
    }

    public FlyingTomeEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.FLYING_TOME.get(), owner, level);
    }

    @Override
    protected Item getDefaultItem()
    {
        return Items.BOOK;
    }

    @Override
    protected float getGravity()
    {
        return 0f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (tickCount > 60 && !level().isClientSide)
            discard();
        if (level().isClientSide && tickCount % 2 == 0)
            level().addParticle(SpellFx.spark(SpellElement.GRAVITY, false, 0.6f), getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    protected boolean canHitEntity(Entity entity)
    {
        return !(entity instanceof TomeGolemEntity) && super.canHitEntity(entity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity victim)
        {
            victim.hurt(damageSources().mobProjectile(this, getOwner() instanceof LivingEntity living ? living : null), 4f);
            victim.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 30, 1), getOwner());
        }
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (level().isClientSide)
            return;
        playSound(SoundEvents.BOOK_PUT, 1f, 0.8f);
        if (level() instanceof ServerLevel server)
            server.sendParticles(SpellFx.mote(SpellElement.GRAVITY, 1f), getX(), getY(), getZ(), 8, 0.2, 0.2, 0.2, 0.05);
        discard();
    }
}

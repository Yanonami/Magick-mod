package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Semente do feitiço Flora. Ao acertar uma criatura, faz nascer uma {@link FloraTreeEntity}
 * em volta dela, que a prende (Enraizado) e envenena por 5 segundos.
 */
public class FloraSeedEntity extends ThrowableProjectile
{
    private static final int MAX_LIFE = 80;
    /** Tempo preso e envenenado, em ticks: o mesmo tempo que a árvore fica de pé antes de queimar. */
    public static final int HOLD_TICKS = FloraTreeEntity.GROW_TICKS + FloraTreeEntity.HOLD_TICKS;
    private static final int POISON_LEVEL = 1; // Veneno II

    public FloraSeedEntity(EntityType<? extends FloraSeedEntity> type, Level level)
    {
        super(type, level);
    }

    public FloraSeedEntity(Level level, LivingEntity owner)
    {
        super(ModEntities.FLORA_SEED.get(), owner, level);
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected float getGravity()
    {
        return 0.008f;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            SpellFx.trail(level(), SpellElement.NATURE, position().add(0, 0.15, 0), random);
            if (tickCount % 2 == 0)
                level().addParticle(ParticleTypes.COMPOSTER, getX(), getY() + 0.1, getZ(), 0, 0, 0);
            if (random.nextInt(4) == 0)
                level().addParticle(ParticleTypes.HAPPY_VILLAGER, getX(), getY() + 0.1, getZ(), 0, 0, 0);
        }
        else if (tickCount > MAX_LIFE)
        {
            discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result)
    {
        super.onHitEntity(result);
        if (level().isClientSide || !(result.getEntity() instanceof LivingEntity target))
            return;
        target.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), HOLD_TICKS, 0), getOwner());
        target.addEffect(new MobEffectInstance(MobEffects.POISON, HOLD_TICKS, POISON_LEVEL), getOwner());
        level().addFreshEntity(new FloraTreeEntity(level(), target));
        SpellFx.impact(level(), SpellElement.NATURE, target.getBoundingBox().getCenter(), 1f);
    }

    @Override
    protected void onHit(HitResult result)
    {
        super.onHit(result);
        if (!level().isClientSide)
        {
            if (level() instanceof ServerLevel server)
            {
                server.sendParticles(ParticleTypes.COMPOSTER, getX(), getY(), getZ(), 12, 0.2, 0.2, 0.2, 0.02);
                SpellFx.impact(server, SpellElement.NATURE, position(), 0.6f);
            }
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.AZALEA_LEAVES_PLACE, SoundSource.PLAYERS, 1f, 1f);
            discard();
        }
    }
}

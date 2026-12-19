package com.yanonami.magick.effect;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Queimadura: arde aos poucos e acumula. Cada acerto de chama fervente soma um acúmulo (o nível do
 * efeito); no 3º acúmulo o alvo explode: dano moderado e é jogado para trás. A explosão é só no
 * alvo e não usa a explosão do Minecraft, então não quebra blocos nem destrói itens no chão.
 */
public class BurnEffect extends MobEffect
{
    public static final int MAX_STACKS = 3;
    private static final int DURATION = 200;
    private static final float BURST_DAMAGE = 5f;

    public BurnEffect()
    {
        super(MobEffectCategory.HARMFUL, 0xE0561E);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier)
    {
        return duration % 4 == 0;
    }

    /** Brasas subindo (mais com mais acúmulos) e 1 de dano a cada 2 segundos. */
    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier)
    {
        if (!(entity.level() instanceof ServerLevel))
            return;
        SpellFx.aura(entity.level(), SpellElement.FIRE, entity, amplifier + 1);
        if (entity.tickCount % 40 == 0)
            entity.hurt(entity.damageSources().onFire(), 1f);
    }

    /** Soma um acúmulo de Queimadura; no terceiro, explode. */
    public static void addStack(LivingEntity target, @Nullable Entity attacker, @Nullable Entity source)
    {
        MobEffectInstance current = target.getEffect(ModEffects.BURN.get());
        int stacks = current == null ? 1 : current.getAmplifier() + 2;
        if (stacks >= MAX_STACKS)
        {
            target.removeEffect(ModEffects.BURN.get());
            burst(target, attacker, source);
        }
        else
            target.addEffect(new MobEffectInstance(ModEffects.BURN.get(), DURATION, stacks - 1), attacker);
    }

    private static void burst(LivingEntity target, @Nullable Entity attacker, @Nullable Entity source)
    {
        if (!(target.level() instanceof ServerLevel server))
            return;
        Vec3 center = target.getBoundingBox().getCenter();
        // Empurra para longe de quem atacou (ou de onde veio o golpe).
        Entity from = attacker != null ? attacker : source;
        Vec3 away = from == null ? target.getLookAngle().reverse() : center.subtract(from.position());
        away = new Vec3(away.x, 0, away.z);
        away = away.lengthSqr() < 1e-4 ? new Vec3(0, 0, 1) : away.normalize();

        // O acerto da chama acabou de acontecer: sem zerar isto, o dano da explosão seria ignorado.
        target.invulnerableTime = 0;
        target.hurt(target.damageSources().explosion(source, attacker), BURST_DAMAGE);
        target.setDeltaMovement(target.getDeltaMovement().add(away.x * 1.2, 0.5, away.z * 1.2));
        target.hurtMarked = true;

        SpellFx.impact(server, SpellElement.FIRE, center, 1.4f);
        server.sendParticles(ParticleTypes.EXPLOSION, center.x, center.y, center.z, 2, 0.3, 0.3, 0.3, 0);
        server.sendParticles(ParticleTypes.FLAME, center.x, center.y, center.z, 35, 0.3, 0.4, 0.3, 0.15);
        server.sendParticles(ParticleTypes.LAVA, center.x, center.y, center.z, 6, 0.2, 0.2, 0.2, 0);
        server.sendParticles(ParticleTypes.LARGE_SMOKE, center.x, center.y + 0.3, center.z, 8, 0.3, 0.3, 0.3, 0.02);
        server.playSound(null, center.x, center.y, center.z, SoundEvents.GENERIC_EXPLODE, SoundSource.HOSTILE, 0.7f, 1.5f);
        server.playSound(null, center.x, center.y, center.z, SoundEvents.FIRECHARGE_USE, SoundSource.HOSTILE, 1f, 0.7f);
    }
}

package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Revoada de Kaw'thruun (proibida, Ar): corvos espectrais giram em redemoinho, cercam cada inimigo bicando e cegando, e mergulham todos juntos. O preço: os mil olhos também olham para você (dano e náusea). */
public class KawthruunFlockSpell implements ForbiddenSpell
{
    @Override
    public Arcana arcana()
    {
        return Arcana.WINDBORN;
    }

    @Override
    public int manaCost()
    {
        return 70;
    }

    @Override
    public int cooldownTicks()
    {
        return 900;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new com.yanonami.magick.entity.KawthruunFlockEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.AIR, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço.
        caster.hurt(level.damageSources().magic(), 4f);
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 1));
        caster.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0));
        level.playSound(null, caster.blockPosition(), SoundEvents.PHANTOM_AMBIENT, SoundSource.PLAYERS, 1.5f, 0.5f);
    }
}

package com.yanonami.magick.spell;

import com.yanonami.magick.entity.LightningCrescentEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Meia-Lua de Raio: lança uma lâmina curva de eletricidade, reta, numa inclinação aleatória a cada vez. */
public class LightningCrescentSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 50;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        float roll = (level.random.nextFloat() * 2f - 1f) * 80f; // de -80° a 80°: deitada, inclinada ou quase em pé
        LightningCrescentEntity crescent = new LightningCrescentEntity(level, caster, roll);
        crescent.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, 1.8f, 0f);
        level.addFreshEntity(crescent);
        SpellFx.castBurst(level, SpellElement.LIGHTNING, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.TRIDENT_THUNDER, SoundSource.PLAYERS, 0.35f, 1.9f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1f, 1.4f);
    }
}

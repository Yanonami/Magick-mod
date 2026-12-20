package com.yanonami.magick.spell;

import com.yanonami.magick.entity.SearingSlashEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Corte Escaldante (Grau I): uma lâmina de fogo em meia-lua que atravessa e queima até quatro inimigos. */
public class SearingSlashSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 25;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        SearingSlashEntity slash = new SearingSlashEntity(level, caster);
        slash.setPos(caster.getX(), caster.getEyeY() - 0.5, caster.getZ());
        slash.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0f, 1.7f, 0f);
        level.addFreshEntity(slash);
        SpellFx.castBurst(level, SpellElement.FIRE, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1f, 0.8f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 0.7f, 1.4f);
    }
}

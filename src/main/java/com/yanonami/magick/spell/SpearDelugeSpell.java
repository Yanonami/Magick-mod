package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.SpearDelugeEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Dilúvio de Lanças (Grau III): um redemoinho no céu faz chover lanças gigantes de água no ponto mirado. */
public class SpearDelugeSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 80;
    }

    @Override
    public int cooldownTicks()
    {
        return 400;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new SpearDelugeEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.WATER, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.TRIDENT_RIPTIDE_3, SoundSource.PLAYERS, 1.2f, 0.8f);
    }
}

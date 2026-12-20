package com.yanonami.magick.spell;

import com.yanonami.magick.entity.GravityWraithEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Procissão dos Espíritos (Grau II): seis espíritos giram em volta do mago e mergulham um a um nos inimigos, erguendo-os e esmagando-os. */
public class GravityWraithSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 52;
    }

    @Override
    public int cooldownTicks()
    {
        return 220;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        for (int i = 0; i < GravityWraithEntity.COUNT; i++)
            level.addFreshEntity(new GravityWraithEntity(level, caster, i));
        SpellFx.castBurst(level, SpellElement.GRAVITY, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.SOUL_ESCAPE, SoundSource.PLAYERS, 1.5f, 0.6f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.VEX_AMBIENT, SoundSource.PLAYERS, 1f, 0.5f);
    }
}

package com.yanonami.magick.spell;

import com.yanonami.magick.entity.VerdantStoneEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Pedras Brotadas (Grau II): cinco rochas com musgo orbitam você e se lançam nos inimigos próximos. */
public class VerdantStonesSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 200;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        for (int i = 0; i < VerdantStoneEntity.COUNT; i++)
            level.addFreshEntity(new VerdantStoneEntity(level, caster, i));
        SpellFx.impact(level, SpellElement.NATURE, caster.position().add(0, 0.2, 0), 1.2f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.ROOTED_DIRT_BREAK, SoundSource.PLAYERS, 1.5f, 0.6f);
    }
}

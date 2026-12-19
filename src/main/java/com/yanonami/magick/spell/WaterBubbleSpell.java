package com.yanonami.magick.spell;

import com.yanonami.magick.entity.WaterBubbleEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/** Bolha d'Água: cria uma bolha sobre a cabeça que ataca sozinha por 30 s. Lançar de novo troca a bolha. */
public class WaterBubbleSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 600;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        for (WaterBubbleEntity old : level.getEntitiesOfClass(WaterBubbleEntity.class, caster.getBoundingBox().inflate(4),
                bubble -> bubble.owner() == caster))
            old.pop();
        WaterBubbleEntity bubble = new WaterBubbleEntity(level, caster);
        level.addFreshEntity(bubble);
        SpellFx.castBurst(level, SpellElement.WATER, bubble.position(), new Vec3(0, 1, 0));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundSource.PLAYERS, 1.5f, 1f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BUCKET_FILL, SoundSource.PLAYERS, 1f, 1.2f);
    }
}

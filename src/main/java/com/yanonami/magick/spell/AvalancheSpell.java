package com.yanonami.magick.spell;

import com.yanonami.magick.entity.AvalancheEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** Avalanche: uma onda de pedras de 5 blocos de largura rola pelo chão, atropelando tudo pela frente. */
public class AvalancheSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 60;
    }

    @Override
    public int cooldownTicks()
    {
        return 140;
    }

    @Override
    public boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        return BoulderSpell.groundAhead(level, caster, 1.5) != null || BoulderSpell.needGround(caster);
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        BlockPos ground = BoulderSpell.groundAhead(level, caster, 1.5);
        if (ground == null)
            return;
        Vec3 dir = BoulderSpell.flatLook(caster);
        Vec3 p = caster.position().add(dir.scale(1.5));
        Vec3 start = new Vec3(p.x, ground.getY() + 1, p.z);
        BlockState material = EarthFx.material(level, ground);
        level.addFreshEntity(new AvalancheEntity(level, caster, start, dir, material));

        Vec3 side = new Vec3(-dir.z, 0, dir.x);
        for (int i = -2; i <= 2; i += 2)
            EarthFx.crack(level, material, start.add(side.scale(i)), 15, 0.5);
        SpellFx.castBurst(level, SpellElement.EARTH, SpellFx.handPosition(caster), dir);
        level.playSound(null, start.x, start.y, start.z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.6f, 0.5f);
        level.playSound(null, start.x, start.y, start.z, SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.5f, 0.5f);
    }
}

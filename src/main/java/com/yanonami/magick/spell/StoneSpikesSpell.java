package com.yanonami.magick.spell;

import com.yanonami.magick.entity.StoneSpikeEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** Espinhos de Pedra: uma fileira de espinhos rompe o chão, um atrás do outro, na direção em que o mago olha. */
public class StoneSpikesSpell implements Spell
{
    private static final int COUNT = 10;
    private static final double SPACING = 1.15;
    private static final int STEP_TICKS = 2;

    @Override
    public int manaCost()
    {
        return 35;
    }

    @Override
    public int cooldownTicks()
    {
        return 50;
    }

    @Override
    public boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        return BoulderSpell.groundAhead(level, caster, 1.8) != null || BoulderSpell.needGround(caster);
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 dir = BoulderSpell.flatLook(caster);
        SpellFx.castBurst(level, SpellElement.EARTH, SpellFx.handPosition(caster), dir);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.ROOTED_DIRT_BREAK, SoundSource.PLAYERS, 1.2f, 0.5f);
        spike(level, caster, caster.position(), dir, 0, caster.getBlockY() - 1);
    }

    /** Ergue o espinho "index" e agenda o próximo, seguindo o relevo; para quando o chão acaba. */
    private static void spike(ServerLevel level, ServerPlayer caster, Vec3 origin, Vec3 dir, int index, int lastY)
    {
        if (index >= COUNT || caster.isRemoved())
            return;
        Vec3 p = origin.add(dir.scale(1.8 + index * SPACING));
        BlockPos ground = EarthFx.findGround(level, BlockPos.containing(p.x, lastY, p.z), 2, 3);
        if (ground == null)
            return;
        BlockState material = EarthFx.material(level, ground);
        Vec3 top = new Vec3(p.x, ground.getY() + 1, p.z);
        level.addFreshEntity(new StoneSpikeEntity(level, caster, top.x, top.y, top.z, material));
        EarthFx.crack(level, material, top, 10, 0.3);
        level.playSound(null, top.x, top.y, top.z, SoundEvents.POINTED_DRIPSTONE_LAND, SoundSource.PLAYERS, 1f, 0.6f + index * 0.04f);
        SpellScheduler.schedule(STEP_TICKS, () -> spike(level, caster, origin, dir, index + 1, ground.getY()));
    }
}

package com.yanonami.magick.spell;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/** Utilidades das magias de Terra: achar o chão, escolher a "matéria" (o próprio chão), poeira e tremor. */
public final class EarthFx
{
    private EarthFx() {}

    public static BlockParticleOption dust(BlockState state)
    {
        return new BlockParticleOption(ParticleTypes.BLOCK, state);
    }

    /** Chão firme: topo sólido e espaço livre em cima. */
    public static boolean isGround(Level level, BlockPos pos)
    {
        BlockState state = level.getBlockState(pos);
        if (state.isAir() || !state.isFaceSturdy(level, pos, Direction.UP))
            return false;
        BlockPos above = pos.above();
        return !level.getBlockState(above).isFaceSturdy(level, above, Direction.UP);
    }

    /** O bloco de chão na coluna de "near", procurando de "up" blocos acima até "down" abaixo. */
    public static @Nullable BlockPos findGround(Level level, BlockPos near, int up, int down)
    {
        for (int dy = up; dy >= -down; dy--)
        {
            BlockPos pos = near.offset(0, dy, 0);
            if (isGround(level, pos))
                return pos;
        }
        return null;
    }

    /** A matéria da magia: o próprio bloco do chão, se for um bloco comum; senão, pedra. */
    public static BlockState material(Level level, @Nullable BlockPos ground)
    {
        if (ground == null)
            return Blocks.STONE.defaultBlockState();
        BlockState state = level.getBlockState(ground);
        if (state.hasBlockEntity() || state.getDestroySpeed(level, ground) < 0 || !state.isCollisionShapeFullBlock(level, ground))
            return Blocks.STONE.defaultBlockState();
        return state;
    }

    /** Chão rachando: lascas do bloco, poeira e o som de terra se abrindo. */
    public static void crack(ServerLevel level, BlockState material, Vec3 at, int count, double spread)
    {
        level.sendParticles(dust(material), at.x, at.y, at.z, count, spread, 0.1, spread, 0.15);
        level.sendParticles(SpellFx.mote(SpellElement.EARTH, 1.2f), at.x, at.y + 0.2, at.z, count / 4, spread, 0.2, spread, 0.02);
        level.playSound(null, at.x, at.y, at.z, material.getSoundType().getBreakSound(), SoundSource.PLAYERS, 1f, 0.6f);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.ROOTED_DIRT_BREAK, SoundSource.PLAYERS, 0.8f, 0.7f);
    }
}

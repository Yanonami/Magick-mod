package com.yanonami.magick.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.Optional;

/**
 * Uma estrutura do mod: acha um lugar (chão firme e plano o bastante, fora da água; ou uma caverna funda) e põe uma
 * {@link MagickPiece} que constrói a {@link Blueprint} em código.
 */
public class MagickStructure extends Structure
{
    public static final Codec<MagickStructure> CODEC = RecordCodecBuilder.create(i -> i.group(
            settingsCodec(i),
            Codec.STRING.xmap(Blueprint::byId, b -> b.id).fieldOf("kind").forGetter(s -> s.kind)
    ).apply(i, MagickStructure::new));

    final Blueprint kind;

    public MagickStructure(StructureSettings settings, Blueprint kind)
    {
        super(settings);
        this.kind = kind;
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx)
    {
        int x = ctx.chunkPos().getMiddleBlockX(), z = ctx.chunkPos().getMiddleBlockZ();
        long seed = ctx.random().nextLong();
        if (kind.underground)
        {
            int y = -20 + ctx.random().nextInt(40);
            BlockPos at = new BlockPos(x, y, z);
            return Optional.of(new GenerationStub(at, b -> b.addPiece(new MagickPiece(kind, at, seed))));
        }
        var gen = ctx.chunkGenerator();
        int r = kind.radius, lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
        for (int[] c : new int[][] {{0, 0}, {-r, -r}, {r, -r}, {-r, r}, {r, r}})
        {
            int h = gen.getFirstOccupiedHeight(x + c[0], z + c[1], Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
            int floor = gen.getFirstOccupiedHeight(x + c[0], z + c[1], Heightmap.Types.OCEAN_FLOOR_WG, ctx.heightAccessor(), ctx.randomState());
            if (h != floor)
                return Optional.empty();                                     // água em cima do chão
            lo = Math.min(lo, h);
            hi = Math.max(hi, h);
        }
        if (hi - lo > kind.slope || lo < ctx.chunkGenerator().getSeaLevel())
            return Optional.empty();
        // O piso toma o lugar do bloco da superfície (a altura do mapa é o primeiro ar, um acima), então fica rente ao chão.
        BlockPos at = new BlockPos(x, gen.getFirstOccupiedHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState()) - 1, z);
        return Optional.of(new GenerationStub(at, b -> b.addPiece(new MagickPiece(kind, at, seed))));
    }

    @Override
    public StructureType<?> type()
    {
        return ModStructures.MAGICK.get();
    }
}

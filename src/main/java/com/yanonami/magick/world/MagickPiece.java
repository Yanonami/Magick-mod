package com.yanonami.magick.world;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

/** A peça única de uma estrutura do mod: guarda o tipo, a origem e a semente; constrói a parte de cada chunk. */
public class MagickPiece extends StructurePiece
{
    final Blueprint kind;
    final BlockPos origin;
    final long seed;

    public MagickPiece(Blueprint kind, BlockPos origin, long seed)
    {
        super(ModStructures.PIECE.get(), 0, box(kind, origin));
        this.kind = kind;
        this.origin = origin;
        this.seed = seed;
    }

    public MagickPiece(StructurePieceSerializationContext ctx, CompoundTag tag)
    {
        super(ModStructures.PIECE.get(), tag);
        kind = Blueprint.byId(tag.getString("Kind"));
        origin = BlockPos.of(tag.getLong("Origin"));
        seed = tag.getLong("Seed");
    }

    /** A caixa começa logo acima do piso: o "beard_thin" deixa o chão em volta rente ao piso (o terreno fica abaixo de minY). */
    static BoundingBox box(Blueprint kind, BlockPos o)
    {
        int r = kind.radius;
        return kind.underground ? new BoundingBox(o.getX() - r, o.getY() - r, o.getZ() - r, o.getX() + r, o.getY() + r, o.getZ() + r)
                : new BoundingBox(o.getX() - r, o.getY() + 1, o.getZ() - r, o.getX() + r, o.getY() + kind.height, o.getZ() + r);
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag)
    {
        tag.putString("Kind", kind.id);
        tag.putLong("Origin", origin.asLong());
        tag.putLong("Seed", seed);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator generator, RandomSource random,
            BoundingBox chunkBox, ChunkPos chunk, BlockPos pivot)
    {
        kind.build(new Build(level, chunkBox, origin, seed, kind.drape));
    }
}

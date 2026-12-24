package com.yanonami.magick.world;

import com.yanonami.magick.entity.WizardEntity;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

/**
 * Escreve uma estrutura em coordenadas relativas à origem (y = 0 é o piso), mas só dentro do chunk que está sendo
 * gerado. O sorteio ({@link #r}) depende só da semente e da posição, para todo chunk ver a mesma estrutura.
 */
public final class Build
{
    final WorldGenLevel level;
    final BoundingBox box;
    final BlockPos o;
    final long seed;
    /** Se cada coluna acompanha o chão daquele ponto (y = 0 é o bloco do topo do terreno ali). */
    final boolean drape;
    private final java.util.Map<Long, Integer> ground = new java.util.HashMap<>();

    Build(WorldGenLevel level, BoundingBox box, BlockPos origin, long seed)
    {
        this(level, box, origin, seed, false);
    }

    Build(WorldGenLevel level, BoundingBox box, BlockPos origin, long seed, boolean drape)
    {
        this.drape = drape;
        this.level = level;
        this.box = box;
        this.o = origin;
        this.seed = seed;
    }

    BlockPos at(int x, int y, int z)
    {
        if (drape)
            y += ground.computeIfAbsent(net.minecraft.world.level.ChunkPos.asLong(o.getX() + x, o.getZ() + z), k ->
                    level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, o.getX() + x, o.getZ() + z) - 1 - o.getY());
        return o.offset(x, y, z);
    }

    boolean inside(int x, int y, int z)
    {
        return box.isInside(at(x, y, z));
    }

    void set(int x, int y, int z, BlockState s)
    {
        BlockPos p = at(x, y, z);
        if (!box.isInside(p))
            return;
        level.setBlock(p, s, 2);
        Block b = s.getBlock();
        if (b instanceof CrossCollisionBlock || b instanceof WallBlock || b instanceof StairBlock)
            level.getChunk(p).markPosForPostprocessing(p);                    // cercas e vidros se ligam depois
    }

    void set(int x, int y, int z, Block b)
    {
        set(x, y, z, b.defaultBlockState());
    }

    BlockState get(int x, int y, int z)
    {
        return level.getBlockState(at(x, y, z));
    }

    void fill(int x1, int y1, int z1, int x2, int y2, int z2, BlockState s)
    {
        for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++)
            for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); y++)
                for (int z = Math.min(z1, z2); z <= Math.max(z1, z2); z++)
                    set(x, y, z, s);
    }

    void fill(int x1, int y1, int z1, int x2, int y2, int z2, Block b)
    {
        fill(x1, y1, z1, x2, y2, z2, b.defaultBlockState());
    }

    void air(int x1, int y1, int z1, int x2, int y2, int z2)
    {
        fill(x1, y1, z1, x2, y2, z2, Blocks.AIR);
    }

    /** Só as quatro paredes da caixa. */
    void walls(int x1, int y1, int z1, int x2, int y2, int z2, BlockState s)
    {
        fill(x1, y1, z1, x2, y2, z1, s);
        fill(x1, y1, z2, x2, y2, z2, s);
        fill(x1, y1, z1, x1, y2, z2, s);
        fill(x2, y1, z1, x2, y2, z2, s);
    }

    /** Coluna de "s" de y = -1 para baixo até achar chão firme (no máximo 12 blocos), para nada ficar flutuando. */
    void foundation(int x, int z, BlockState s)
    {
        for (int y = -1; y > -13; y--)
        {
            BlockState here = get(x, y, z);
            if (here.isSolidRender(level, at(x, y, z)) && here.getFluidState().isEmpty())
                return;
            set(x, y, z, s);
        }
    }

    void foundation(int x1, int z1, int x2, int z2, BlockState s)
    {
        for (int x = x1; x <= x2; x++)
            for (int z = z1; z <= z2; z++)
                foundation(x, z, s);
    }

    /** 0..1, fixo para (semente, x, y, z). */
    double r(int x, int y, int z)
    {
        long h = seed ^ (x * 0x9E3779B97F4A7C15L) ^ (y * 0xC2B2AE3D27D4EB4FL) ^ (z * 0x165667B19E3779F9L);
        h = (h ^ (h >>> 31)) * 0xBF58476D1CE4E5B9L;
        h = (h ^ (h >>> 29)) * 0x94D049BB133111EBL;
        return ((h ^ (h >>> 32)) >>> 11) / (double) (1L << 53);
    }

    boolean chance(int x, int y, int z, double p)
    {
        return r(x, y, z) < p;
    }

    /** Um número fixo da estrutura (0..n-1), para escolhas como o elemento. */
    int pick(int salt, int n)
    {
        return (int) (r(salt, -999, salt * 7) * n);
    }

    SpellElement element()
    {
        return SpellElement.values()[pick(1, SpellElement.values().length)];
    }

    void chest(int x, int y, int z, Direction facing, String table)
    {
        set(x, y, z, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing));
        if (inside(x, y, z))
            RandomizableContainerBlockEntity.setLootTable(level, level.getRandom(), at(x, y, z), new ResourceLocation("magick", "chests/" + table));
    }

    void spawner(int x, int y, int z, EntityType<?> type)
    {
        set(x, y, z, Blocks.SPAWNER);
        if (inside(x, y, z) && level.getBlockEntity(at(x, y, z)) instanceof SpawnerBlockEntity s)
            s.setEntityId(type, level.getRandom());
    }

    void wizard(int x, int y, int z, SpellElement element)
    {
        if (!inside(x, y, z))
            return;
        WizardEntity w = ModEntities.WIZARD.get().create(level.getLevel());
        if (w == null)
            return;
        BlockPos p = at(x, y, z);
        w.moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, (float) (r(x, y, z) * 360), 0);
        w.finalizeSpawn(level, level.getCurrentDifficultyAt(p), MobSpawnType.STRUCTURE, null, null);
        w.setElement(element);
        w.setPersistenceRequired();
        level.addFreshEntityWithPassengers(w);
    }

    /** Linha reta de blocos entre dois pontos. */
    void line(double x1, double y1, double z1, double x2, double y2, double z2, BlockState s)
    {
        int n = (int) Math.ceil(Math.max(Math.abs(x2 - x1), Math.max(Math.abs(y2 - y1), Math.abs(z2 - z1)))) + 1;
        for (int i = 0; i <= n; i++)
        {
            double t = i / (double) n;
            set((int) Math.round(x1 + (x2 - x1) * t), (int) Math.round(y1 + (y2 - y1) * t), (int) Math.round(z1 + (z2 - z1) * t), s);
        }
    }

    /**
     * Abre uma porta na parede (largura ímpar, centrada em x/z) e põe degraus por fora, no nível do piso, para entrar
     * andando sem pular; "door" (ou null) é a porta de madeira, só para largura 1.
     */
    void door(int x, int z, Direction out, int width, int height, Block step, @org.jetbrains.annotations.Nullable Block door)
    {
        Direction side = out.getClockWise();
        for (int i = -width / 2; i <= width / 2; i++)
        {
            int wx = x + side.getStepX() * i, wz = z + side.getStepZ() * i, fx = wx + out.getStepX(), fz = wz + out.getStepZ();
            air(wx, 1, wz, wx, height, wz);
            set(fx, 0, fz, s(step));                                       // rente ao piso e ao chão
            foundation(fx, fz, s(Blocks.COBBLESTONE));
            air(fx, 1, fz, fx, height, fz);
            air(fx + out.getStepX(), 1, fz + out.getStepZ(), fx + out.getStepX(), height, fz + out.getStepZ());
        }
        if (door != null && width == 1)
        {
            BlockState lower = door.defaultBlockState().setValue(net.minecraft.world.level.block.DoorBlock.FACING, out.getOpposite())
                    .setValue(net.minecraft.world.level.block.DoorBlock.HALF, net.minecraft.world.level.block.state.properties.DoubleBlockHalf.LOWER);
            set(x, 1, z, lower);
            set(x, 2, z, lower.setValue(net.minecraft.world.level.block.DoorBlock.HALF, net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER));
        }
    }

    /**
     * Telhado de duas águas de escadas sobre o retângulo (x1..x2, z1..z2) a partir de y; cumeeira ao longo de X (alongX)
     * ou de Z. As paredes das pontas (empena) em "end1"/"end2" (no outro eixo) são preenchidas com "gable".
     */
    void gable(int x1, int x2, int z1, int z2, int y, boolean alongX, Block stairs, BlockState cap, int end1, int end2, BlockState gable)
    {
        int a1 = alongX ? z1 : x1, a2 = alongX ? z2 : x2, b1 = alongX ? x1 : z1, b2 = alongX ? x2 : z2;
        for (int k = 0; a1 + k <= a2 - k; k++)
        {
            int lo = a1 + k, hi = a2 - k;
            for (int u = b1; u <= b2; u++)
            {
                if (lo == hi)
                    put(alongX, u, y + k, lo, cap);
                else
                {
                    put(alongX, u, y + k, lo, stairs(stairs, alongX ? Direction.SOUTH : Direction.EAST));
                    put(alongX, u, y + k, hi, stairs(stairs, alongX ? Direction.NORTH : Direction.WEST));
                }
            }
            for (int v = lo + 1; v < hi; v++)
            {
                put(alongX, end1, y + k, v, gable);
                put(alongX, end2, y + k, v, gable);
            }
        }
    }

    private void put(boolean alongX, int u, int y, int v, BlockState s)
    {
        if (alongX) set(u, y, v, s);
        else set(v, y, u, s);
    }

    /** A Mesa de Feitiçaria tem duas metades: a principal aqui e a outra à esquerda de quem olha a frente. */
    void sorceryTable(int x, int y, int z, Direction facing)
    {
        BlockState main = com.yanonami.magick.registry.ModBlocks.SORCERY_TABLE.get().defaultBlockState()
                .setValue(com.yanonami.magick.block.SorceryTableBlock.FACING, facing);
        Direction other = facing.getCounterClockWise();
        set(x, y, z, main);
        set(x + other.getStepX(), y, z + other.getStepZ(), main.setValue(com.yanonami.magick.block.SorceryTableBlock.PART, com.yanonami.magick.block.TablePart.SIDE));
    }

    /** Cama com o pé aqui e a cabeceira para "facing". */
    void bed(int x, int y, int z, Direction facing, Block bed)
    {
        BlockState foot = bed.defaultBlockState().setValue(net.minecraft.world.level.block.BedBlock.FACING, facing);
        set(x, y, z, foot);
        set(x + facing.getStepX(), y, z + facing.getStepZ(), foot.setValue(net.minecraft.world.level.block.BedBlock.PART, net.minecraft.world.level.block.state.properties.BedPart.HEAD));
    }

    static BlockState s(Block b)
    {
        return b.defaultBlockState();
    }

    static BlockState stairs(Block b, Direction facing)
    {
        return b.defaultBlockState().setValue(StairBlock.FACING, facing);
    }
}

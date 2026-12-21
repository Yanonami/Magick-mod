package com.yanonami.magick.arcana;

import com.yanonami.magick.Magick;
import com.yanonami.magick.block.ArcaneMirrorBlock;
import com.yanonami.magick.block.PactSealBlock;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import com.yanonami.magick.registry.ModBlocks;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChainBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.LightningRodBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;

/**
 * O mundo interior (dimensão magick:inner_seal, vazia e escura): cada jogador tem o seu pedaço, longe
 * dos outros, construído na primeira visita. Um corredor alagado e escuro, com canos nas paredes e
 * lanternas de alma, que dá num salão enorme cortado por um portão de grades com o selo no meio; do
 * outro lado, o demônio da Arcana. O espelho de volta fica no começo do corredor.
 */
public final class InnerSeal
{
    public static final ResourceKey<Level> LEVEL = ResourceKey.create(Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath(Magick.MODID, "inner_seal"));
    /** Versão do desenho: se mudar, o pedaço de quem voltar é refeito. */
    public static final int VERSION = 6;
    static final int SPACING = 1024, Y = 64;
    public static final int CORRIDOR_END = 34, HALL_START = 35, HALL_END = 80, GATE_Z = 50, DEMON_Z = 66, HALL_TOP = 92, HALF = 18;

    private InnerSeal() {}

    public static BlockPos origin(int slot)
    {
        return new BlockPos(slot * SPACING, Y, 0);
    }

    /** Onde o jogador aparece: no começo do corredor, de frente para o portão. */
    public static Vec3 arrival(int slot)
    {
        BlockPos o = origin(slot);
        return new Vec3(o.getX() + 0.5, o.getY(), o.getZ() + 3.5);
    }

    public static boolean nearOwnGate(ServerPlayer player)
    {
        int slot = ArcanaData.slot(player);
        if (player.level().dimension() != LEVEL || slot < 0)
            return false;
        BlockPos o = origin(slot);
        return player.position().distanceTo(new Vec3(o.getX() + 0.5, o.getY() + 2, o.getZ() + GATE_Z)) < 10;
    }

    /** Garante que o jogador tem o seu pedaço, construído na versão atual. */
    public static void prepare(ServerLevel inner, ServerPlayer player)
    {
        int slot = ArcanaData.slot(player);
        if (slot < 0)
        {
            slot = Slots.get(inner.getServer().overworld()).take();
            ArcanaData.setSlot(player, slot);
        }
        if (ArcanaData.built(player) != VERSION)
        {
            build(inner, origin(slot), ArcanaData.get(player), slot);
            ArcanaData.setBuilt(player, VERSION);
        }
    }

    // ---------- construção ----------

    private static void put(ServerLevel l, BlockPos o, int x, int y, int z, BlockState s)
    {
        l.setBlock(o.offset(x, y, z), s, Block.UPDATE_CLIENTS);
    }

    private static BlockState wall(RandomSource r)
    {
        int k = r.nextInt(20);
        return k < 3 ? Blocks.CRACKED_DEEPSLATE_TILES.defaultBlockState() : k < 5 ? Blocks.DEEPSLATE_BRICKS.defaultBlockState()
                : Blocks.DEEPSLATE_TILES.defaultBlockState();
    }

    static void build(ServerLevel l, BlockPos o, Arcana arcana, int slot)
    {
        RandomSource r = RandomSource.create(slot * 7919L + 13);
        BlockState floor = Blocks.POLISHED_DEEPSLATE.defaultBlockState(), water = Blocks.WATER.defaultBlockState(),
                air = Blocks.AIR.defaultBlockState(), band = Blocks.DARK_PRISMARINE.defaultBlockState();
        // Corredor: x -5..5 (paredes nas pontas), y -1..7 (chão e teto), z -1..CORRIDOR_END.
        for (int z = -1; z <= CORRIDOR_END; z++)
            for (int x = -5; x <= 5; x++)
                for (int y = -1; y <= 7; y++)
                {
                    boolean shell = y == -1 || y == 7 || Math.abs(x) == 5 || z == -1;
                    BlockState s = y == -1 ? floor : shell ? (y == 2 && z >= 0 ? band : wall(r)) : y == 0 ? water : air;
                    put(l, o, x, y, z, s);
                }
        // Canos ao longo das paredes: um grosso (correntes) e um fino de cobre, com juntas.
        for (int z = 0; z <= CORRIDOR_END; z++)
            for (int side : new int[] {-4, 4})
            {
                put(l, o, side, 5, z, Blocks.CHAIN.defaultBlockState().setValue(ChainBlock.AXIS, Direction.Axis.Z));
                put(l, o, side, 3, z, z % 6 == 0 ? Blocks.WAXED_OXIDIZED_CUT_COPPER.defaultBlockState()
                        : Blocks.LIGHTNING_ROD.defaultBlockState().setValue(LightningRodBlock.FACING, Direction.SOUTH));
            }
        for (int z = 4; z <= CORRIDOR_END; z += 8)
            put(l, o, 0, 6, z, Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true));
        // O espelho de volta, no fundo do corredor.
        BlockState mirror = ModBlocks.ARCANE_MIRROR.get().defaultBlockState().setValue(ArcaneMirrorBlock.FACING, Direction.SOUTH);
        put(l, o, 0, 0, 0, mirror.setValue(ArcaneMirrorBlock.HALF, DoubleBlockHalf.LOWER));
        put(l, o, 0, 1, 0, mirror.setValue(ArcaneMirrorBlock.HALF, DoubleBlockHalf.UPPER));

        // Salão: x -16..16, y -1..HALL_TOP-Y, z HALL_START..HALL_END.
        int top = HALL_TOP - Y;
        for (int z = HALL_START; z <= HALL_END; z++)
            for (int x = -HALF; x <= HALF; x++)
                for (int y = -1; y <= top; y++)
                {
                    boolean door = z == HALL_START && Math.abs(x) <= 4 && y >= 0 && y <= 6;
                    boolean shell = !door && (y == -1 || y == top || Math.abs(x) == HALF || z == HALL_START || z == HALL_END);
                    BlockState s = y == -1 ? floor : shell ? (y == 2 && z > HALL_START && z < HALL_END ? band : wall(r)) : y == 0 ? water : air;
                    put(l, o, x, y, z, s);
                }
        // Canos subindo pelas paredes do salão.
        for (int z = HALL_START + 3; z < HALL_END; z += 5)
            for (int side : new int[] {-HALF + 1, HALF - 1})
                for (int y = 1; y < top; y++)
                    put(l, o, side, y, z, Blocks.CHAIN.defaultBlockState().setValue(ChainBlock.AXIS, Direction.Axis.Y));
        // Lanternas penduradas na frente do portão.
        for (int x : new int[] {-8, 8})
            for (int z : new int[] {40, 46})
            {
                for (int y = top - 6; y < top; y++)
                    put(l, o, x, y, z, Blocks.CHAIN.defaultBlockState());
                put(l, o, x, top - 7, z, Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true));
            }
        // O portão: grades de parede a parede, pilares e viga escuros, e o selo no meio.
        BlockState bars = Blocks.IRON_BARS.defaultBlockState().setValue(IronBarsBlock.EAST, true).setValue(IronBarsBlock.WEST, true);
        for (int x = -HALF + 1; x <= HALF - 1; x++)
            for (int y = 0; y < top; y++)
            {
                boolean pillar = Math.abs(x) == 6 || Math.abs(x) == 12;
                BlockState s = y >= top - 2 ? Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState()
                        : pillar ? Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState()
                        : bars.setValue(IronBarsBlock.WATERLOGGED, y == 0)
                                .setValue(IronBarsBlock.EAST, Math.abs(x + 1) != 6 && Math.abs(x + 1) != 12)
                                .setValue(IronBarsBlock.WEST, Math.abs(x - 1) != 6 && Math.abs(x - 1) != 12);
                put(l, o, x, y, GATE_Z, s);
            }
        for (int i = 0; i < 9; i++)
            put(l, o, 1 - i % 3, 4 - i / 3, GATE_Z, ModBlocks.PACT_SEAL.get().defaultBlockState().setValue(PactSealBlock.PART, i));
        // Atrás do portão, o chão do elemento (brasas para o Fogo) e o demônio.
        BlockState accent = switch (arcana == null ? com.yanonami.magick.spell.SpellElement.DEATH : arcana.element)
        {
            case FIRE -> Blocks.MAGMA_BLOCK.defaultBlockState();
            case WATER -> Blocks.SEA_LANTERN.defaultBlockState();
            case EARTH -> Blocks.MOSSY_COBBLESTONE.defaultBlockState();
            case LIGHTNING -> Blocks.WAXED_OXIDIZED_COPPER.defaultBlockState();
            case ICE -> Blocks.PACKED_ICE.defaultBlockState();
            case GRAVITY -> Blocks.OBSIDIAN.defaultBlockState();
            case DEATH -> Blocks.SOUL_SOIL.defaultBlockState();
            case NATURE -> Blocks.MOSS_BLOCK.defaultBlockState();
            case LIGHT -> Blocks.SHROOMLIGHT.defaultBlockState();
            case AIR -> Blocks.CALCITE.defaultBlockState();
            default -> Blocks.CRYING_OBSIDIAN.defaultBlockState();
        };
        for (int z = GATE_Z + 1; z < HALL_END; z++)
            for (int x = -HALF + 1; x < HALF; x++)
                if (r.nextInt(7) == 0)
                    put(l, o, x, -1, z, accent);
        for (ArcanaDemonEntity old : l.getEntitiesOfClass(ArcanaDemonEntity.class, new net.minecraft.world.phys.AABB(o).inflate(96)))
            old.discard();
        if (arcana != null && arcana.awake())
        {
            ArcanaDemonEntity demon = new ArcanaDemonEntity(ModEntities.ARCANA_DEMON.get(), l);
            demon.setArcana(arcana);
            demon.moveTo(o.getX() + 0.5, o.getY(), o.getZ() + DEMON_Z + 0.5, 180f, 0f);
            l.addFreshEntity(demon);
        }
    }

    /** Contador dos pedaços já entregues (guardado no mundo principal). */
    static class Slots extends SavedData
    {
        private int next;

        static Slots get(ServerLevel overworld)
        {
            return overworld.getDataStorage().computeIfAbsent(Slots::load, Slots::new, "magick_inner_seal");
        }

        static Slots load(CompoundTag tag)
        {
            Slots s = new Slots();
            s.next = tag.getInt("next");
            return s;
        }

        int take()
        {
            setDirty();
            return next++;
        }

        @Override
        public CompoundTag save(CompoundTag tag)
        {
            tag.putInt("next", next);
            return tag;
        }
    }
}

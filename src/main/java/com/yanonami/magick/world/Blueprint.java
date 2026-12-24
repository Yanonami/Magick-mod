package com.yanonami.magick.world;

import com.yanonami.magick.registry.ModBlocks;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BellAttachType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * As estruturas do mod, cada uma construída em código. Coordenadas relativas à origem: y = 0 é o piso, a frente é -Z.
 * Toda porta tem degraus por fora no nível do chão ({@link Build#door}), para entrar andando.
 * shortcut: as estruturas nunca giram; girar exigiria trocar x/z e as direções dos blocos em {@link Build}.
 */
public enum Blueprint
{
    RITUAL_RUIN("ritual_ruin", 8, 8, 4, false, Blueprint::ritualRuin),
    SHRINE("shrine", 6, 11, 3, false, Blueprint::shrine),
    WITCH_HUT("witch_hut", 7, 14, 4, false, Blueprint::witchHut),
    WIZARD_VILLAGE("wizard_village", 26, 14, 6, false, Blueprint::village),
    MAGE_SCHOOL("mage_school", 17, 25, 6, false, Blueprint::school),
    CHAPEL("chapel", 10, 19, 4, false, Blueprint::chapel),
    DRAGON_BONES("dragon_bones", 22, 13, 5, false, Blueprint::dragonBones),
    MONSTER_NEST("monster_nest", 11, 0, 0, true, Blueprint::nest);

    public final String id;
    /** Metade da largura (a caixa vai de -radius a +radius), altura acima do piso e desnível aceito. */
    public final int radius, height, slope;
    public final boolean underground;
    /** Segue o relevo coluna a coluna, sem nivelar o terreno (ossada e ruína). */
    public final boolean drape;
    private final Consumer<Build> builder;

    Blueprint(String id, int radius, int height, int slope, boolean underground, Consumer<Build> builder)
    {
        this.id = id;
        this.radius = radius;
        this.height = height;
        this.slope = slope;
        this.underground = underground;
        this.drape = id.equals("dragon_bones") || id.equals("ritual_ruin");
        this.builder = builder;
    }

    void build(Build b)
    {
        builder.accept(b);
    }

    public static Blueprint byId(String id)
    {
        for (Blueprint b : values())
            if (b.id.equals(id))
                return b;
        throw new IllegalArgumentException("estrutura desconhecida: " + id);
    }

    private static BlockState s(Block b)
    {
        return b.defaultBlockState();
    }

    private static BlockState stone(Build b, int x, int y, int z)
    {
        double r = b.r(x, y, z);
        return s(r < 0.35 ? Blocks.CRACKED_STONE_BRICKS : r < 0.7 ? Blocks.MOSSY_STONE_BRICKS : Blocks.STONE_BRICKS);
    }

    private static BlockState candles(int n)
    {
        return Blocks.CANDLE.defaultBlockState().setValue(CandleBlock.CANDLES, n).setValue(CandleBlock.LIT, true);
    }

    private static BlockState hanging()
    {
        return Blocks.LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
    }

    private static BlockState log(Block b, Direction.Axis axis)
    {
        return b.defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis);
    }

    /** Um poste de cerca com lanterna em cima. */
    private static void lamp(Build b, int x, int z, int h)
    {
        b.set(x, 0, z, s(Blocks.STONE_BRICKS));
        b.foundation(x, z, s(Blocks.COBBLESTONE));
        b.fill(x, 1, z, x, h, z, s(Blocks.DARK_OAK_FENCE));
        b.set(x, h + 1, z, s(Blocks.LANTERN));
    }

    // ---------------------------------------------------------------- Ruína de ritual antigo

    /** Um círculo de pedras rúnicas quebrado: piso rachado, colunas caídas e um altar com um baú escondido embaixo. */
    private static void ritualRuin(Build b)
    {
        for (int x = -7; x <= 7; x++)
            for (int z = -7; z <= 7; z++)
            {
                double d = Math.sqrt(x * x + z * z);
                if (d > 7.3 || b.chance(x, 0, z, d > 5 ? 0.45 : 0.1))
                    continue;
                b.set(x, 0, z, stone(b, x, 0, z));
                b.foundation(x, z, s(Blocks.COBBLESTONE));
                b.air(x, 1, z, x, 6, z);
            }
        // O anel de pedras rúnicas, com falhas.
        for (int i = 0; i < 12; i++)
        {
            double a = i * Math.PI / 6;
            int x = (int) Math.round(5 * Math.cos(a)), z = (int) Math.round(5 * Math.sin(a));
            if (b.chance(i, 1, 0, 0.3))
                b.set(x, 0, z, s(Blocks.COBBLESTONE));
            else
                b.set(x, 1, z, s(ModBlocks.RUNE_STONE.get()));
        }
        // Quatro colunas quebradas, em alturas diferentes, com entulho em volta.
        for (int[] c : new int[][] {{-5, -5}, {5, -5}, {-5, 5}, {5, 5}})
        {
            int h = 1 + (int) (b.r(c[0], 2, c[1]) * 5);
            for (int y = 1; y <= h; y++)
                b.set(c[0], y, c[1], y == 5 ? s(ModBlocks.RUNE_PILLAR.get()) : stone(b, c[0], y, c[1]));
            if (h < 3)                                                            // a parte que caiu, deitada no chão
                for (int k = 1; k <= 3; k++)
                    b.set(c[0] - Integer.signum(c[0]) * k, 1, c[1], s(Blocks.COBBLESTONE));
            if (b.chance(c[0], 9, c[1], 0.5))
                b.set(c[0], h + 1, c[1], s(Blocks.COBWEB));
        }
        // O altar no centro e o baú embaixo dele.
        b.chest(0, 0, 0, Direction.NORTH, "ruin");
        b.set(0, 1, 0, s(Blocks.CHISELED_STONE_BRICKS));
        b.set(0, 2, 0, candles(1 + (int) (b.r(0, 2, 0) * 3)));
        b.set(1, 1, 0, s(ModBlocks.SOUL_BRAZIER.get()));
        b.set(-1, 1, 0, Blocks.SKELETON_SKULL.defaultBlockState());
        for (int i = 0; i < 6; i++)
        {
            int x = (int) (b.r(i, 5, 1) * 12) - 6, z = (int) (b.r(i, 5, 2) * 12) - 6;
            if (b.get(x, 0, z).isSolid() && b.get(x, 1, z).isAir())
                b.set(x, 1, z, b.chance(i, 5, 3, 0.5) ? s(Blocks.COBWEB) : s(Blocks.MOSSY_COBBLESTONE_SLAB));
        }
    }

    // ---------------------------------------------------------------- Santuário elemental

    /**
     * Um santuário de madeira de um elemento: base de pedra, piso elevado com degraus, postes e vigas, telhado de duas
     * águas, painel de vitral atrás do altar, portal na frente e lanternas de pedra.
     */
    private static void shrine(Build b)
    {
        SpellElement el = b.element();
        Palette p = Palette.of(el);
        Block stairs = Palette.roofStairs(el);
        BlockState planks = s(Palette.roofPlanks(el)), post = log(Blocks.DARK_OAK_LOG, Direction.Axis.Y);
        b.air(-6, 1, -6, 6, 11, 6);
        for (int x = -4; x <= 4; x++)
            for (int z = -4; z <= 4; z++)
            {
                b.set(x, 0, z, stone(b, x, 0, z));
                b.foundation(x, z, s(Blocks.STONE_BRICKS));
            }
        for (int x = -3; x <= 3; x++)
            for (int z = -3; z <= 3; z++)
                b.set(x, 1, z, (x + z & 1) == 0 ? s(Blocks.DARK_OAK_PLANKS) : planks);
        for (int x = -1; x <= 1; x++)
            b.set(x, 1, -4, Build.stairs(Blocks.STONE_BRICK_STAIRS, Direction.SOUTH));    // degraus da frente
        for (int[] c : new int[][] {{-3, -3}, {3, -3}, {-3, 3}, {3, 3}})
            b.fill(c[0], 2, c[1], c[0], 5, c[1], post);
        b.walls(-3, 6, -3, 3, 6, 3, log(Blocks.STRIPPED_DARK_OAK_LOG, Direction.Axis.X));
        b.gable(-4, 4, -4, 4, 7, true, stairs, planks, -3, 3, planks);
        b.set(-3, 8, 0, p.glass());
        b.set(3, 8, 0, p.glass());
        // Grade dos lados e o painel de vitral atrás do altar.
        for (int z = -2; z <= 2; z++)
        {
            b.set(-3, 2, z, s(Blocks.DARK_OAK_FENCE));
            b.set(3, 2, z, s(Blocks.DARK_OAK_FENCE));
        }
        b.fill(-2, 2, 3, 2, 5, 3, p.glass());
        b.fill(-2, 2, 3, 2, 2, 3, p.accent());
        // O altar, as velas, o tapete e as oferendas.
        b.set(0, 2, 1, p.accent());
        b.set(0, 3, 1, candles(4));
        b.set(-1, 2, 1, p.light());
        b.set(1, 2, 1, p.light());
        b.set(-1, 3, 1, candles(2));
        b.set(1, 3, 1, candles(2));
        for (int x = -1; x <= 1; x++)
            for (int z = -2; z <= 0; z++)
                b.set(x, 2, z, s(Palette.carpet(el)));
        b.set(-2, 2, -2, s(Blocks.POTTED_ALLIUM));
        b.set(2, 2, -2, s(Blocks.POTTED_BLUE_ORCHID));
        b.chest(2, 2, 2, Direction.WEST, "arcane");
        b.set(0, 5, -3, hanging());
        b.set(0, 5, 3, hanging());
        // O portal na frente e as lanternas de pedra.
        for (int x : new int[] {-2, 2})
        {
            b.fill(x, 1, -6, x, 4, -6, post);
            b.foundation(x, -6, s(Blocks.STONE_BRICKS));
        }
        b.fill(-3, 5, -6, 3, 5, -6, planks);
        b.set(-3, 5, -6, Build.stairs(stairs, Direction.EAST));
        b.set(3, 5, -6, Build.stairs(stairs, Direction.WEST));
        b.set(0, 4, -6, p.accent());
        for (int x : new int[] {-5, 5})
        {
            b.set(x, 1, -3, s(Blocks.STONE_BRICK_WALL));
            b.set(x, 2, -3, s(Blocks.CHISELED_STONE_BRICKS));
            b.set(x, 3, -3, s(Blocks.LANTERN));
            b.foundation(x, -3, s(Blocks.STONE_BRICKS));
        }
    }

    // ---------------------------------------------------------------- Casa de bruxo abandonada

    /**
     * A cabana de um bruxo sumido, sobre estacas: varanda com degraus, porta, janelas quebradas, chaminé, telhado de
     * escadas com buracos, caldeirão, estantes, cama, ervas e teias; abóboras e cogumelos em volta.
     */
    private static void witchHut(Build b)
    {
        BlockState plank = s(Blocks.DARK_OAK_PLANKS), stilt = log(Blocks.SPRUCE_LOG, Direction.Axis.Y), frame = log(Blocks.DARK_OAK_LOG, Direction.Axis.Y);
        b.air(-7, 1, -7, 7, 14, 7);
        for (int[] c : new int[][] {{-4, -4}, {4, -4}, {-4, 4}, {4, 4}, {0, 4}, {-4, 0}, {4, 0}, {-2, -6}, {2, -6}})
        {
            b.fill(c[0], 0, c[1], c[0], 1, c[1], stilt);
            b.foundation(c[0], c[1], stilt);
        }
        // Piso e varanda.
        for (int x = -4; x <= 4; x++)
            for (int z = -6; z <= 4; z++)
                if ((z >= -4 || Math.abs(x) <= 2) && !b.chance(x, 2, z, 0.04))
                    b.set(x, 2, z, z < -4 ? s(Blocks.SPRUCE_PLANKS) : b.chance(x, 7, z, 0.3) ? s(Blocks.STRIPPED_DARK_OAK_WOOD) : plank);
        for (int z = -6; z <= -5; z++)
        {
            b.set(-2, 3, z, s(Blocks.SPRUCE_FENCE));
            b.set(2, 3, z, s(Blocks.SPRUCE_FENCE));
        }
        b.set(-1, 3, -6, s(Blocks.SPRUCE_FENCE));
        b.set(1, 3, -6, s(Blocks.SPRUCE_FENCE));
        b.set(2, 4, -6, s(Blocks.SOUL_LANTERN));
        b.set(0, 2, -6, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.SOUTH));      // dois degraus até a varanda
        b.set(0, 1, -7, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.SOUTH));
        b.set(0, 0, -7, s(Blocks.COBBLESTONE));
        // Paredes com moldura de toras, janelas e buracos.
        for (int y = 3; y <= 6; y++)
            for (int x = -4; x <= 4; x++)
                for (int z = -4; z <= 4; z++)
                {
                    if (Math.abs(x) != 4 && Math.abs(z) != 4)
                        continue;
                    boolean post = Math.abs(x) == 4 && Math.abs(z) == 4 || x == 0 && Math.abs(z) == 4 || z == 0 && Math.abs(x) == 4;
                    boolean window = (y == 4 || y == 5) && (Math.abs(x) == 2 || Math.abs(z) == 2) && !post;
                    if (post)
                        b.set(x, y, z, frame);
                    else if (window)
                        b.set(x, y, z, b.chance(x, y, z, 0.35) ? s(Blocks.COBWEB) : b.chance(x, y + 9, z, 0.5) ? s(Blocks.AIR) : s(Blocks.BROWN_STAINED_GLASS_PANE));
                    else if (!b.chance(x, y, z, 0.08))
                        b.set(x, y, z, y == 3 ? s(Blocks.SPRUCE_PLANKS) : plank);
                }
        b.set(0, 3, -4, s(Blocks.DARK_OAK_DOOR).setValue(DoorBlock.FACING, Direction.SOUTH).setValue(DoorBlock.HALF, DoubleBlockHalf.LOWER).setValue(DoorBlock.OPEN, true));
        b.set(0, 4, -4, s(Blocks.DARK_OAK_DOOR).setValue(DoorBlock.FACING, Direction.SOUTH).setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER).setValue(DoorBlock.OPEN, true));
        // Telhado, viga do teto e chaminé.
        b.fill(-4, 7, 0, 4, 7, 0, log(Blocks.STRIPPED_DARK_OAK_LOG, Direction.Axis.X));
        b.gable(-5, 5, -5, 5, 7, true, Blocks.DARK_OAK_STAIRS, plank, -4, 4, s(Blocks.SPRUCE_PLANKS));
        for (int x = -5; x <= 5; x++)
            for (int y = 7; y <= 12; y++)
                for (int z = -5; z <= 5; z++)
                    if (b.get(x, y, z).getBlock() instanceof StairBlock && b.chance(x, y, z, 0.07))
                        b.set(x, y, z, s(Blocks.AIR));
        for (int y = 3; y <= 12; y++)
            b.set(4, y, 2, y % 3 == 0 ? s(Blocks.COBBLESTONE) : s(Blocks.MOSSY_COBBLESTONE));
        b.set(4, 13, 2, s(Blocks.CAMPFIRE).setValue(CampfireBlock.LIT, false));
        b.set(3, 3, 2, s(Blocks.FURNACE));
        // Dentro.
        b.set(2, 3, 2, s(Blocks.WATER_CAULDRON).setValue(LayeredCauldronBlock.LEVEL, 2));
        b.set(-2, 3, 3, s(Blocks.BREWING_STAND));
        for (int y = 3; y <= 5; y++)
            for (int z = -1; z <= 1; z++)
                b.set(-3, y, z, b.chance(z, y, -3, 0.25) ? s(Blocks.COBWEB) : s(Blocks.BOOKSHELF));
        b.set(-3, 6, 0, s(Blocks.CANDLE).setValue(CandleBlock.CANDLES, 3));
        b.bed(-3, 3, 2, Direction.SOUTH, Blocks.GRAY_BED);
        b.set(3, 3, -3, s(Blocks.CRAFTING_TABLE));
        b.chest(3, 3, -1, Direction.WEST, "arcane");
        b.set(-3, 3, -3, s(Blocks.POTTED_RED_MUSHROOM));
        b.set(2, 3, -3, s(Blocks.POTTED_FERN));
        b.set(1, 3, 3, Blocks.SKELETON_SKULL.defaultBlockState());
        b.set(0, 6, 0, s(Blocks.SOUL_LANTERN).setValue(LanternBlock.HANGING, true));
        b.set(-2, 6, 0, s(Blocks.CHAIN));
        b.set(2, 6, 0, s(Blocks.CHAIN));
        for (int i = 0; i < 10; i++)
        {
            int x = (int) (b.r(i, 3, 9) * 7) - 3, y = 3 + (int) (b.r(i, 4, 9) * 4), z = (int) (b.r(i, 5, 9) * 7) - 3;
            if (b.get(x, y, z).isAir())
                b.set(x, y, z, s(Blocks.COBWEB));
        }
        // Em volta: abóboras e cogumelos.
        b.set(-3, 1, -6, s(Blocks.CARVED_PUMPKIN).setValue(CarvedPumpkinBlock.FACING, Direction.NORTH));
        b.set(3, 1, 6, s(Blocks.PUMPKIN));
        for (int i = 0; i < 8; i++)
        {
            int x = (int) (b.r(i, 1, 4) * 13) - 6, z = (int) (b.r(i, 2, 4) * 13) - 6;
            if (b.get(x, 0, z).isSolid() && b.get(x, 1, z).isAir())
                b.set(x, 1, z, s(b.chance(i, 3, 4, 0.5) ? Blocks.RED_MUSHROOM : Blocks.BROWN_MUSHROOM));
        }
    }

    // ---------------------------------------------------------------- Vila de bruxos

    /**
     * Uma casa de bruxo inteira: base de pedra, paredes de tábuas com moldura de toras e viga, janelas, telhado de
     * escadas da cor do elemento do dono, chaminé com fogueira, forro, cama, estante, baú, caldeirão e um caminho até
     * a rua. A porta fica para o norte ou para o sul.
     */
    private static void house(Build b, int cx, int cz, int w, int d, Direction door, SpellElement el, int pathZ)
    {
        Palette p = Palette.of(el);
        BlockState plank = s(Blocks.SPRUCE_PLANKS), post = log(Blocks.DARK_OAK_LOG, Direction.Axis.Y);
        Block roof = Palette.roofStairs(el);
        BlockState roofCap = s(Palette.roofPlanks(el));
        int fz = door == Direction.SOUTH ? cz + d : cz - d, back = door == Direction.SOUTH ? cz - d + 1 : cz + d - 1, in = door == Direction.SOUTH ? -1 : 1;
        b.air(cx - w - 1, 1, cz - d - 1, cx + w + 2, 13, cz + d + 1);
        b.foundation(cx - w, cz - d, cx + w, cz + d, s(Blocks.COBBLESTONE));
        b.fill(cx - w, 0, cz - d, cx + w, 0, cz + d, s(Blocks.STONE_BRICKS));
        b.fill(cx - w + 1, 0, cz - d + 1, cx + w - 1, 0, cz + d - 1, s(Blocks.OAK_PLANKS));
        for (int y = 1; y <= 4; y++)
            for (int x = cx - w; x <= cx + w; x++)
                for (int z = cz - d; z <= cz + d; z++)
                {
                    if (x != cx - w && x != cx + w && z != cz - d && z != cz + d)
                        continue;
                    boolean corner = (x == cx - w || x == cx + w) && (z == cz - d || z == cz + d), mid = x == cx && z != fz || z == cz;
                    BlockState s = y == 1 ? stone(b, x, y, z) : y == 4 ? log(Blocks.STRIPPED_DARK_OAK_LOG, x == cx - w || x == cx + w ? Direction.Axis.Z : Direction.Axis.X)
                            : corner || mid ? post : plank;
                    if (corner)
                        s = post;
                    b.set(x, y, z, s);
                }
        // Janelas (duas por parede comprida) e vasos no peitoril.
        for (int x : new int[] {cx - w + 1, cx + w - 1})
            for (int z : new int[] {cz - d, cz + d})
                if (z != fz || x != cx)
                    b.set(x, 2, z, p.glass());
        b.set(cx - w, 2, cz - 1, s(Blocks.GLASS_PANE));
        b.set(cx - w, 2, cz + 1, s(Blocks.GLASS_PANE));
        b.set(cx + w, 2, cz - 1, s(Blocks.GLASS_PANE));
        b.set(cx + w, 2, cz + 1, s(Blocks.GLASS_PANE));
        b.door(cx, fz, door, 1, 2, Blocks.COBBLESTONE, Blocks.SPRUCE_DOOR);
        b.set(cx + 1, 3, fz, p.light());                                     // a luz acima da porta
        // Forro, telhado e chaminé.
        b.fill(cx - w + 1, 5, cz - d + 1, cx + w - 1, 5, cz + d - 1, plank);
        boolean alongX = w >= d;
        b.gable(cx - w - 1, cx + w + 1, cz - d - 1, cz + d + 1, 5, alongX, roof, roofCap,
                alongX ? cx - w : cz - d, alongX ? cx + w : cz + d, plank);
        int top = 5 + (alongX ? d : w) + 2;
        for (int y = 0; y <= top; y++)
            b.set(cx + w + 1, y, cz, s(y % 4 == 0 ? Blocks.STONE_BRICKS : Blocks.BRICKS));
        b.foundation(cx + w + 1, cz, s(Blocks.BRICKS));
        b.set(cx + w + 1, top + 1, cz, s(Blocks.CAMPFIRE));
        b.set(cx + w - 1, 1, cz, s(Blocks.FURNACE));
        // Móveis.
        b.bed(cx - w + 1, 1, back - in, door.getOpposite(), Palette.bed(el));
        b.set(cx + w - 1, 1, back, s(Blocks.BOOKSHELF));
        b.set(cx + w - 1, 2, back, s(Blocks.BOOKSHELF));
        b.set(cx + w - 1, 3, back, s(Blocks.CANDLE).setValue(CandleBlock.CANDLES, 2).setValue(CandleBlock.LIT, true));
        b.chest(cx, 1, back, door, "arcane");
        b.set(cx + w - 1, 1, fz + in, s(Blocks.CAULDRON));
        b.set(cx - w + 1, 1, fz + in, s(Blocks.CRAFTING_TABLE));
        b.set(cx - w + 1, 2, fz + in, s(Blocks.BREWING_STAND));
        for (int x = cx - 1; x <= cx + 1; x++)
            b.set(x, 1, cz, s(Palette.carpet(el)));
        b.set(cx, 4, cz, hanging());
        // O caminho da porta até a rua.
        for (int z = fz - 2 * in; (pathZ - z) * -in > 0; z -= in)
            if (b.get(cx, 1, z).isAir())
                b.set(cx, 0, z, s(b.chance(cx, 0, z, 0.25) ? Blocks.COARSE_DIRT : Blocks.DIRT_PATH));
        b.wizard(cx + 1, 1, cz - in, el);
    }

    /** Um poço de pedra com telhadinho. */
    private static void well(Build b, int cx, int cz)
    {
        b.air(cx - 2, 1, cz - 2, cx + 2, 6, cz + 2);
        for (int x = cx - 1; x <= cx + 1; x++)
            for (int z = cz - 1; z <= cz + 1; z++)
            {
                boolean mid = x == cx && z == cz;
                for (int y = -4; y <= 1; y++)
                    b.set(x, y, z, mid ? (y <= 0 ? s(Blocks.WATER) : s(Blocks.AIR)) : y == 1 ? s(Blocks.STONE_BRICK_WALL) : s(Blocks.STONE_BRICKS));
            }
        for (int[] c : new int[][] {{-1, -1}, {1, -1}, {-1, 1}, {1, 1}})
            b.fill(cx + c[0], 2, cz + c[1], cx + c[0], 3, cz + c[1], s(Blocks.SPRUCE_FENCE));
        b.gable(cx - 1, cx + 1, cz - 1, cz + 1, 4, true, Blocks.SPRUCE_STAIRS, s(Blocks.SPRUCE_PLANKS), cx - 1, cx + 1, s(Blocks.SPRUCE_PLANKS));
        b.set(cx, 3, cz, s(Blocks.CHAIN));
    }

    /** Uma barraca de feira: postes, toldo de lã, barris e um baú. */
    private static void stall(Build b, int cx, int cz, Block wool)
    {
        b.air(cx - 2, 1, cz - 2, cx + 2, 5, cz + 2);
        b.fill(cx - 2, 0, cz - 2, cx + 2, 0, cz + 2, s(Blocks.SPRUCE_PLANKS));
        b.foundation(cx - 2, cz - 2, cx + 2, cz + 2, s(Blocks.DIRT));
        for (int[] c : new int[][] {{-1, -1}, {1, -1}, {-1, 1}, {1, 1}})
            b.fill(cx + c[0], 1, cz + c[1], cx + c[0], 2, cz + c[1], s(Blocks.OAK_FENCE));
        for (int x = cx - 2; x <= cx + 2; x++)
            for (int z = cz - 1; z <= cz + 1; z++)
                b.set(x, 3, z, s((x + z & 1) == 0 ? wool : Blocks.WHITE_WOOL));
        b.set(cx - 1, 1, cz + 1, s(Blocks.BARREL));
        b.set(cx, 1, cz + 1, s(Blocks.OAK_SLAB));
        b.set(cx, 2, cz + 1, s(Blocks.POTTED_CORNFLOWER));
        b.set(cx + 1, 1, cz + 1, s(Blocks.BARREL));
        b.set(cx + 1, 2, cz + 1, s(Blocks.BARREL));
        b.set(cx, 1, cz - 2, s(Blocks.HAY_BLOCK));
    }

    /**
     * A vila: praça com círculo de runas e braseiro, bancos, ruas em cruz com postes de luz, seis casas (cada uma de
     * um elemento), poço, barraca de feira, horta cercada com compostor, campo de treino com alvos e canteiros.
     */
    private static void village(Build b)
    {
        for (int i = -25; i <= 25; i++)
            for (int k = -1; k <= 1; k++)
            {
                BlockState path = s(b.chance(i, 0, k, 0.2) ? Blocks.COARSE_DIRT : b.chance(i, 1, k, 0.1) ? Blocks.GRAVEL : Blocks.DIRT_PATH);
                b.set(i, 0, k, path);
                b.set(k, 0, i, path);
                b.air(i, 1, k, i, 4, k);
                b.air(k, 1, i, k, 4, i);
            }
        // A praça.
        b.air(-6, 1, -6, 6, 6, 6);
        for (int x = -6; x <= 6; x++)
            for (int z = -6; z <= 6; z++)
            {
                double d = Math.sqrt(x * x + z * z);
                if (d <= 6.4)
                    b.set(x, 0, z, d > 5.5 ? s(Blocks.STONE_BRICKS) : d > 3.5 && d <= 4.4 ? s(ModBlocks.RUNE_STONE.get())
                            : (x + z & 1) == 0 ? s(Blocks.POLISHED_ANDESITE) : s(Blocks.ANDESITE));
            }
        b.set(0, 1, 0, s(ModBlocks.SOUL_BRAZIER.get()).setValue(com.yanonami.magick.block.SoulBrazierBlock.LIT, true));
        for (int[] c : new int[][] {{-4, -4}, {4, -4}, {-4, 4}, {4, 4}})
            lamp(b, c[0], c[1], 3);
        b.set(-5, 1, -2, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.WEST));     // bancos virados para o centro
        b.set(-5, 1, 2, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.WEST));
        b.set(5, 1, -2, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.EAST));
        b.set(5, 1, 2, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.EAST));
        // Postes ao longo das ruas.
        for (int i = 9; i <= 23; i += 7)
        {
            lamp(b, i, 2, 2);
            lamp(b, -i, -2, 2);
            lamp(b, 2, -i, 2);
            lamp(b, -2, i, 2);
        }
        // As casas.
        house(b, -12, -13, 3, 3, Direction.SOUTH, SpellElement.values()[b.pick(11, 10)], -1);
        house(b, 12, -13, 4, 3, Direction.SOUTH, SpellElement.values()[b.pick(12, 10)], -1);
        house(b, -12, 13, 3, 3, Direction.NORTH, SpellElement.values()[b.pick(13, 10)], 1);
        house(b, 12, 13, 3, 4, Direction.NORTH, SpellElement.values()[b.pick(14, 10)], 1);
        house(b, -21, -9, 3, 3, Direction.SOUTH, SpellElement.values()[b.pick(15, 10)], -1);
        house(b, 21, -9, 2, 3, Direction.SOUTH, SpellElement.values()[b.pick(18, 10)], -1);
        well(b, 7, -7);
        stall(b, -7, -7, Palette.carpet(SpellElement.values()[b.pick(19, 10)]) == Blocks.WHITE_CARPET ? Blocks.LIGHT_BLUE_WOOL : Blocks.RED_WOOL);
        // A horta cercada.
        b.air(16, 1, 3, 24, 4, 9);
        for (int x = 16; x <= 24; x++)
            for (int z = 3; z <= 9; z++)
            {
                boolean edge = x == 16 || x == 24 || z == 3 || z == 9;
                b.foundation(x, z, s(Blocks.DIRT));
                if (edge)
                {
                    b.set(x, 0, z, s(Blocks.GRASS_BLOCK));
                    if (!(z == 3 && x == 20))
                        b.set(x, 1, z, s(Blocks.OAK_FENCE));
                }
                else if (z == 6)
                    b.set(x, 0, z, s(Blocks.WATER));
                else
                {
                    b.set(x, 0, z, s(Blocks.FARMLAND));
                    Block crop = x % 3 == 0 ? Blocks.CARROTS : x % 3 == 1 ? Blocks.WHEAT : Blocks.POTATOES;
                    b.set(x, 1, z, crop.defaultBlockState().setValue(CropBlock.AGE, (int) (b.r(x, 1, z) * 8)));
                }
            }
        b.set(20, 1, 2, s(Blocks.COMPOSTER));
        b.set(18, 1, 2, s(Blocks.HAY_BLOCK));
        b.set(19, 1, 2, s(Blocks.HAY_BLOCK));
        // O campo de treino: alvos em postes, fardos e uma coluna rúnica.
        b.air(-24, 1, 3, -16, 5, 9);
        for (int x = -24; x <= -16; x++)
            for (int z = 3; z <= 9; z++)
            {
                b.set(x, 0, z, s(b.chance(x, 0, z, 0.3) ? Blocks.COARSE_DIRT : Blocks.GRASS_BLOCK));
                b.foundation(x, z, s(Blocks.DIRT));
            }
        for (int x = -23; x <= -17; x += 3)
        {
            b.set(x, 1, 8, s(Blocks.OAK_FENCE));
            b.set(x, 2, 8, s(Blocks.TARGET));
            b.set(x, 1, 4, s(Blocks.HAY_BLOCK));
        }
        b.set(-20, 1, 6, s(ModBlocks.RUNE_PILLAR.get()));
        // Canteiros de flores.
        Block[] flowers = {Blocks.POPPY, Blocks.DANDELION, Blocks.ALLIUM, Blocks.AZURE_BLUET, Blocks.CORNFLOWER, Blocks.OXEYE_DAISY};
        for (int[] c : new int[][] {{-8, 3}, {8, -3}, {3, 8}, {-3, -8}})
            for (int dx = 0; dx < 2; dx++)
                for (int dz = 0; dz < 2; dz++)
                {
                    int x = c[0] + dx, z = c[1] + dz;
                    b.set(x, 0, z, s(Blocks.GRASS_BLOCK));
                    b.foundation(x, z, s(Blocks.DIRT));
                    b.set(x, 1, z, s(flowers[(int) (b.r(x, 1, z) * flowers.length)]));
                }
        b.wizard(2, 1, 3, SpellElement.values()[b.pick(16, 10)]);
        b.wizard(-3, 1, -2, SpellElement.values()[b.pick(17, 10)]);
        b.wizard(-20, 1, 5, SpellElement.values()[b.pick(20, 10)]);
    }

    // ---------------------------------------------------------------- Escola de magia

    /**
     * A escola de um elemento, de madeira e com dois andares: embaixo a sala de aula (carteiras, quadro, Mesa Arcana e
     * Mesa de Feitiçaria, estantes), uma escada até o andar de cima com a biblioteca e o dormitório; telhado de escadas
     * da cor do elemento, vitrais, torre com escada de mão e mirante, e o caminho da entrada com postes.
     */
    private static void school(Build b)
    {
        SpellElement el = b.element();
        Palette p = Palette.of(el);
        int X = 11, Z = 7;
        BlockState plank = s(Blocks.SPRUCE_PLANKS), post = log(Blocks.DARK_OAK_LOG, Direction.Axis.Y), floor2 = s(Blocks.OAK_PLANKS);
        BlockState beamX = log(Blocks.STRIPPED_DARK_OAK_LOG, Direction.Axis.X), beamZ = log(Blocks.STRIPPED_DARK_OAK_LOG, Direction.Axis.Z);
        b.air(-16, 1, -16, 16, 25, 10);
        b.foundation(-X, -Z, X, Z, s(Blocks.STONE_BRICKS));
        for (int x = -X; x <= X; x++)
            for (int z = -Z; z <= Z; z++)
            {
                boolean edge = Math.abs(x) == X || Math.abs(z) == Z;
                b.set(x, 0, z, edge ? s(Blocks.STONE_BRICKS) : (x + z & 1) == 0 ? s(Blocks.DARK_OAK_PLANKS) : floor2);
                b.set(x, 6, z, edge ? (Math.abs(z) == Z ? beamX : beamZ) : floor2);
                b.set(x, 12, z, edge ? (Math.abs(z) == Z ? beamX : beamZ) : plank);
            }
        // Paredes dos dois andares: base de pedra, tábuas, postes de tora a cada 4 blocos.
        for (int y = 1; y <= 11; y++)
        {
            if (y == 6)
                continue;
            b.walls(-X, y, -Z, X, y, Z, y == 1 ? s(Blocks.STONE_BRICKS) : plank);
            for (int x = -X; x <= X; x += 4)
            {
                b.set(x, y, -Z, post);
                b.set(x, y, Z, post);
            }
            b.set(X, y, -Z, post);
            b.set(X, y, Z, post);
            for (int z = -Z; z <= Z; z += 7)
            {
                b.set(-X, y, z, post);
                b.set(X, y, z, post);
            }
        }
        // Janelas dos dois andares.
        for (int base : new int[] {2, 8})
        {
            for (int x = -X + 2; x < X; x += 4)
                for (int y = base; y <= base + 2; y++)
                    for (int dx = 0; dx <= 1; dx++)
                    {
                        b.set(x + dx, y, -Z, p.glass());
                        b.set(x + dx, y, Z, p.glass());
                    }
            for (int z : new int[] {-4, -3, 3, 4})
                for (int y = base; y <= base + 2; y++)
                {
                    b.set(-X, y, z, p.glass());
                    b.set(X, y, z, p.glass());
                }
        }
        // A entrada: porta larga com degraus, placa do elemento e luzes.
        b.door(0, -Z, Direction.NORTH, 3, 4, Blocks.STONE_BRICKS, null);
        b.fill(-1, 5, -Z, 1, 5, -Z, p.accent());
        b.set(-2, 4, -Z, p.light());
        b.set(2, 4, -Z, p.light());
        for (int z = -Z - 3; z >= -15; z--)
            for (int x = -1; x <= 1; x++)
            {
                b.set(x, 0, z, s(b.chance(x, 0, z, 0.3) ? Blocks.STONE_BRICKS : Blocks.POLISHED_ANDESITE));
                b.foundation(x, z, s(Blocks.COBBLESTONE));
            }
        lamp(b, -2, -11, 2);
        lamp(b, 2, -11, 2);
        lamp(b, -2, -15, 2);
        lamp(b, 2, -15, 2);
        // Telhado de duas águas e as empenas com janela.
        b.gable(-X - 1, X + 1, -Z - 1, Z + 1, 13, true, Palette.roofStairs(el), s(Palette.roofPlanks(el)), -X, X, plank);
        for (int x : new int[] {-X, X})
        {
            b.set(x, 15, 0, p.glass());
            b.set(x, 16, 0, p.glass());
            b.set(x, 14, 0, p.light());
        }
        // Térreo: sala de aula.
        for (int x : new int[] {-8, -5, -2, 2, 5, 8})
            for (int z : new int[] {-3, 0})
                b.set(x, 1, z, Blocks.LECTERN.defaultBlockState().setValue(LecternBlock.FACING, Direction.NORTH));
        for (int z = -5; z <= 4; z++)
            b.set(0, 1, z, s(Palette.carpet(el)));
        b.walls(-5, 1, Z - 1, 5, 5, Z - 1, log(Blocks.DARK_OAK_LOG, Direction.Axis.X));
        b.fill(-4, 2, Z - 1, 4, 4, Z - 1, s(Blocks.BLACK_TERRACOTTA));            // o quadro
        b.fill(-4, 1, Z - 1, 4, 1, Z - 1, s(Blocks.BOOKSHELF));
        b.set(-3, 1, Z - 2, s(ModBlocks.ARCANE_TABLE.get()));
        b.sorceryTable(3, 1, Z - 2, Direction.NORTH);
        for (int z = -5; z <= 5; z++)
            if (Math.abs(z) < 3 || Math.abs(z) == 5)
                for (int y = 1; y <= 3; y++)
                {
                    b.set(-X + 1, y, z, s(Blocks.BOOKSHELF));
                    b.set(X - 1, y, z, s(Blocks.BOOKSHELF));
                }
        b.chest(-X + 1, 1, 4, Direction.EAST, "arcane");
        for (int x = -8; x <= 8; x += 4)                                  // luzes no teto do térreo
            for (int z = -4; z <= 4; z += 4)
                if (b.get(x, 6, z).isSolid())
                    b.set(x, 6, z, p.light());
        // A escada até o andar de cima, com o vão e o corrimão.
        for (int i = 0; i <= 5; i++)
        {
            b.set(3 + i, 1 + i, -Z + 1, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.EAST));
            for (int y = 2 + i; y <= 6 + i && y <= 6; y++)
                if (i < 5)
                    b.set(3 + i, y, -Z + 1, s(Blocks.AIR));
        }
        b.air(3, 6, -Z + 1, 7, 6, -Z + 1);
        for (int x = 3; x <= 7; x++)
            b.set(x, 7, -Z + 2, s(Blocks.SPRUCE_FENCE));
        // Andar de cima: biblioteca a oeste, dormitório a leste.
        for (int z : new int[] {-3, 0, 3})
            for (int x = -9; x <= -3; x++)
                if (x != -6)
                {
                    b.set(x, 7, z, s(Blocks.BOOKSHELF));
                    b.set(x, 8, z, s(Blocks.BOOKSHELF));
                }
        b.set(-6, 7, 5, s(Blocks.ENCHANTING_TABLE));
        b.set(-8, 7, 5, s(Blocks.CANDLE).setValue(CandleBlock.CANDLES, 3).setValue(CandleBlock.LIT, true));
        b.set(-4, 7, 5, s(Blocks.CANDLE).setValue(CandleBlock.CANDLES, 3).setValue(CandleBlock.LIT, true));
        for (int x = 3; x <= 9; x += 2)
            b.bed(x, 7, Z - 2, Direction.SOUTH, Palette.bed(el));
        b.chest(X - 1, 7, -2, Direction.WEST, "arcane");
        b.set(X - 1, 7, 0, s(Blocks.BREWING_STAND));
        b.set(X - 1, 7, 1, s(Blocks.BREWING_STAND));
        for (int x = 2; x <= 9; x++)
            b.set(x, 7, 2, s(Palette.carpet(el)));
        for (int x = -8; x <= 8; x += 4)
            for (int z = -4; z <= 4; z += 4)
                b.set(x, 12, z, p.light());
        for (int x = -9; x <= 9; x += 6)
            b.set(x, 11, 0, hanging());
        // A torre no canto da frente.
        int tx = -13, tz = -9;
        for (int y = 0; y <= 18; y++)
            for (int x = tx - 2; x <= tx + 2; x++)
                for (int z = tz - 2; z <= tz + 2; z++)
                {
                    boolean wall = Math.abs(x - tx) == 2 || Math.abs(z - tz) == 2, corner = Math.abs(x - tx) == 2 && Math.abs(z - tz) == 2;
                    if (y == 0 || y == 18)
                        b.set(x, y, z, s(Blocks.STONE_BRICKS));
                    else if (wall)
                        b.set(x, y, z, corner ? post : y <= 2 ? s(Blocks.STONE_BRICKS) : y % 6 == 0 ? beamX : plank);
                    else
                        b.set(x, y, z, s(Blocks.AIR));
                }
        b.foundation(tx - 2, tz - 2, tx + 2, tz + 2, s(Blocks.STONE_BRICKS));
        for (int y = 1; y <= 18; y++)
            b.set(tx + 1, y, tz + 1, s(Blocks.LADDER).setValue(LadderBlock.FACING, Direction.NORTH));
        b.door(tx, tz - 2, Direction.NORTH, 1, 2, Blocks.COBBLESTONE, Blocks.SPRUCE_DOOR);
        for (int y = 5; y <= 15; y += 5)
        {
            b.set(tx, y, tz - 2, p.glass());
            b.set(tx - 2, y, tz, p.glass());
        }
        // O mirante: postes, grade, telhado em pirâmide e a luz do elemento.
        for (int[] c : new int[][] {{-2, -2}, {2, -2}, {-2, 2}, {2, 2}})
            b.fill(tx + c[0], 19, tz + c[1], tx + c[0], 21, tz + c[1], post);
        for (int x = tx - 2; x <= tx + 2; x++)
            for (int z = tz - 2; z <= tz + 2; z++)
                if ((Math.abs(x - tx) == 2 || Math.abs(z - tz) == 2) && b.get(x, 19, z).isAir())
                    b.set(x, 19, z, s(Blocks.SPRUCE_FENCE));
        b.set(tx + 1, 19, tz + 1, s(Blocks.AIR));
        for (int k = 0; k <= 3; k++)
            b.fill(tx - 3 + k, 22 + k, tz - 3 + k, tx + 3 - k, 22 + k, tz + 3 - k, s(Palette.roofPlanks(el)));
        b.set(tx, 21, tz, p.light());
        b.set(tx, 25, tz, p.accent());
        // Alunos e professores.
        for (int[] w : new int[][] {{-6, 1, -1}, {6, 1, -1}, {0, 1, 3}, {-4, 1, -5}, {-6, 7, 1}, {6, 7, 0}})
            b.wizard(w[0], w[1], w[2], el);
    }

    // ---------------------------------------------------------------- Igreja

    /**
     * Uma igreja de pedra: porta larga e alta com degraus, nave com bancos e tapete, altar com velas, vitrais, torre do
     * sino e, ao lado, um cemitério murado com lápides, covas, flores e velas.
     */
    private static void chapel(Build b)
    {
        int X = 4, Z1 = -8, Z2 = 6, H = 6;
        b.air(-10, 1, -10, 10, 19, 8);
        b.foundation(-X, Z1, X, Z2, s(Blocks.COBBLESTONE));
        for (int x = -X; x <= X; x++)
            for (int z = Z1; z <= Z2; z++)
                b.set(x, 0, z, x == 0 ? s(Blocks.RED_WOOL) : s(Blocks.POLISHED_ANDESITE));
        for (int y = 1; y <= H; y++)
            for (int x = -X; x <= X; x++)
                for (int z = Z1; z <= Z2; z++)
                    if (Math.abs(x) == X || z == Z1 || z == Z2)
                        b.set(x, y, z, Math.abs(x) == X && (z - Z1) % 4 == 0 ? s(Blocks.CHISELED_STONE_BRICKS) : stone(b, x, y, z));
        // Vitrais nos lados e o grande atrás do altar.
        for (int z = Z1 + 2; z < Z2; z += 4)
            for (int y = 2; y <= 4; y++)
            {
                b.set(-X, y, z, s(Blocks.YELLOW_STAINED_GLASS));
                b.set(X, y, z, s(Blocks.YELLOW_STAINED_GLASS));
            }
        for (int x = -1; x <= 1; x++)
            for (int y = 2; y <= 5; y++)
                b.set(x, y, Z2, s(x == 0 && y >= 3 ? Blocks.WHITE_STAINED_GLASS : Blocks.LIGHT_BLUE_STAINED_GLASS));
        // A porta: três de largura e quatro de altura, com moldura e degraus.
        b.door(0, Z1, Direction.NORTH, 3, 4, Blocks.STONE_BRICKS, null);
        for (int y = 1; y <= 5; y++)
        {
            b.set(-2, y, Z1, s(Blocks.CHISELED_STONE_BRICKS));
            b.set(2, y, Z1, s(Blocks.CHISELED_STONE_BRICKS));
        }
        b.fill(-1, 5, Z1, 1, 5, Z1, s(Blocks.CHISELED_STONE_BRICKS));
        for (int z = Z1 - 2; z >= -10; z--)
            for (int x = -1; x <= 1; x++)
            {
                b.set(x, 0, z, s(Blocks.STONE_BRICKS));
                b.foundation(x, z, s(Blocks.COBBLESTONE));
            }
        lamp(b, -3, Z1 - 2, 1);
        lamp(b, 3, Z1 - 2, 1);
        // Telhado de duas águas ao longo da nave.
        b.gable(-X - 1, X + 1, Z1 - 1, Z2 + 1, H + 1, false, Blocks.DEEPSLATE_TILE_STAIRS, s(Blocks.DEEPSLATE_TILES), Z1, Z2, s(Blocks.STONE_BRICKS));
        // Bancos virados para o altar.
        for (int z = Z1 + 3; z <= Z2 - 4; z += 2)
            for (int x : new int[] {-3, -2, -1, 1, 2, 3})
                b.set(x, 1, z, Build.stairs(Blocks.SPRUCE_STAIRS, Direction.NORTH));
        // O altar.
        b.fill(-1, 1, Z2 - 2, 1, 1, Z2 - 2, s(Blocks.QUARTZ_BLOCK));
        b.set(-1, 2, Z2 - 2, candles(3));
        b.set(1, 2, Z2 - 2, candles(3));
        b.set(0, 2, Z2 - 2, Blocks.LECTERN.defaultBlockState().setValue(LecternBlock.FACING, Direction.NORTH));
        b.set(-3, 1, Z2 - 1, candles(4));
        b.chest(3, 1, Z2 - 1, Direction.WEST, "chapel");
        for (int z = Z1 + 3; z < Z2; z += 4)
        {
            b.set(-X + 1, H, z, hanging());
            b.set(X - 1, H, z, hanging());
        }
        // A torre do sino sobre a entrada.
        for (int y = H + 1; y <= 13; y++)
            b.walls(-2, y, Z1, 2, y, Z1 + 3, stone(b, 0, y, 0));
        b.air(-1, H + 1, Z1 + 1, 1, 13, Z1 + 2);
        for (int y = 11; y <= 12; y++)
        {
            b.set(0, y, Z1, s(Blocks.AIR));
            b.set(0, y, Z1 + 3, s(Blocks.AIR));
            b.set(-2, y, Z1 + 1, s(Blocks.AIR));
            b.set(2, y, Z1 + 2, s(Blocks.AIR));
        }
        b.fill(-2, 14, Z1, 2, 14, Z1 + 3, s(Blocks.STONE_BRICKS));
        b.set(0, 13, Z1 + 1, Blocks.BELL.defaultBlockState().setValue(BellBlock.ATTACHMENT, BellAttachType.CEILING).setValue(BellBlock.FACING, Direction.NORTH));
        for (int k = 0; k <= 2; k++)
            b.fill(-1 + k, 15 + k, Z1 + 1, 1 - k, 15 + k, Z1 + 2, s(Blocks.DEEPSLATE_TILES));
        b.set(0, 18, Z1 + 1, s(Blocks.GOLD_BLOCK));
        // O cemitério ao lado: chão de grama, muro, lápides, covas, flores e velas.
        for (int x = 6; x <= 9; x++)
            for (int z = Z1; z <= Z2; z++)
            {
                b.set(x, 0, z, s(b.chance(x, 0, z, 0.25) ? Blocks.PODZOL : Blocks.GRASS_BLOCK));
                b.foundation(x, z, s(Blocks.DIRT));
                if (x == 9 || z == Z1 || z == Z2)
                    b.set(x, 1, z, s(b.chance(x, 1, z, 0.4) ? Blocks.MOSSY_COBBLESTONE_WALL : Blocks.COBBLESTONE_WALL));
            }
        b.set(6, 1, Z1, s(Blocks.AIR));                                       // a entrada do cemitério
        for (int z = Z1 + 2; z <= Z2 - 3; z += 3)
        {
            b.set(7, 1, z, b.chance(7, 1, z, 0.5) ? s(Blocks.CHISELED_STONE_BRICKS) : s(Blocks.MOSSY_STONE_BRICKS));
            b.set(7, 2, z, s(Blocks.STONE_BRICK_SLAB));
            b.set(7, 0, z + 1, s(Blocks.COARSE_DIRT));
            b.set(7, 0, z + 2, s(Blocks.COARSE_DIRT));
            b.set(8, 1, z + 1, b.chance(8, 1, z, 0.5) ? candles(1) : s(Blocks.POPPY));
            b.set(6, 1, z + 2, s(b.chance(6, 1, z, 0.5) ? Blocks.LILY_OF_THE_VALLEY : Blocks.OXEYE_DAISY));
        }
        b.wizard(0, 1, Z2 - 4, SpellElement.LIGHT);
    }

    // ---------------------------------------------------------------- Ossada de dragão

    private static BlockState bone(Direction.Axis axis)
    {
        return Blocks.BONE_BLOCK.defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis);
    }

    private static BlockState fang(boolean down)
    {
        return Blocks.POINTED_DRIPSTONE.defaultBlockState().setValue(PointedDripstoneBlock.TIP_DIRECTION, down ? Direction.DOWN : Direction.UP);
    }

    /**
     * O esqueleto enorme de um dragão deitado e meio enterrado, de asas abertas: crânio detalhado (focinho, narinas,
     * órbitas, sobrancelhas, crista, chifres curvos, espinhos nas bochechas, dentes e a mandíbula aberta no chão),
     * pescoço e coluna com espinhos, costelas altas, cauda curva, quatro patas com garras e as duas asas.
     */
    private static void dragonBones(Build b)
    {
        BlockState bx = bone(Direction.Axis.X), by = bone(Direction.Axis.Y), bz = bone(Direction.Axis.Z);
        // A coluna: cauda baixa e curva, costas altas, pescoço descendo até o crânio.
        for (int x = -21; x <= 13; x++)
        {
            int y = x < -9 ? 1 + (x + 21) / 2 : x <= 7 ? 7 : 7 - (x - 7) / 2;
            int z = x < -9 ? (int) Math.round(3 * Math.sin((x + 9) * 0.28)) : 0;
            b.set(x, y, z, bx);
            if (x % 2 == 0 && x > -14)
                b.set(x, y + 1, z, by);                                       // as pontas das vértebras
            if (x % 2 == 0 && x > -8 && x < 7)
                b.set(x, y + 2, z, s(Blocks.BONE_BLOCK));
        }
        // Costelas altas dos dois lados, algumas quebradas.
        for (int x = -7; x <= 5; x += 2)
            for (int side : new int[] {-1, 1})
                for (int i = 0; i <= 14; i++)
                {
                    if (b.chance(x * side, i, 3, x == -1 ? 0.5 : 0.08))
                        continue;
                    double t = i / 14.0;
                    int z = side * (int) Math.round(1 + 6.5 * Math.sin(t * Math.PI * 0.55)), y = (int) Math.round(7 * Math.cos(t * Math.PI / 2));
                    b.set(x, Math.max(0, y), z, bz);
                }
        // O crânio.
        for (int x = 14; x <= 18; x++)
            for (int y = 2; y <= 6; y++)
                for (int z = -3; z <= 3; z++)
                    if (!(Math.abs(z) == 3 && (y == 6 || y == 2)) && !(x == 14 && Math.abs(z) == 3))
                        b.set(x, y, z, bx);
        for (int x = 19; x <= 21; x++)                                         // o focinho, afinando
        {
            int half = x == 21 ? 1 : 2;
            for (int y = 3; y <= (x == 21 ? 4 : 5); y++)
                for (int z = -half; z <= half; z++)
                    b.set(x, y, z, bx);
        }
        for (int side : new int[] {-1, 1})
        {
            b.air(16, 5, side * 3, 17, 5, side * 3);                            // as órbitas, fundas
            b.air(16, 4, side * 3, 16, 4, side * 3);
            b.set(17, 6, side * 3, bz);                                          // a sobrancelha saliente
            b.set(16, 7, side * 3, bz);
            b.set(21, 4, side, s(Blocks.AIR));                                 // as narinas
            b.line(15, 3, side * 3, 13, 3, side * 6, bz);                        // os espinhos das bochechas
            b.line(17, 2, side * 4, 16, 2, side * 6, bz);
            // Os chifres, curvando para trás e para fora.
            b.line(16, 7, side * 2, 14, 9, side * 4, by);
            b.line(14, 9, side * 4, 11, 10, side * 5, bx);
            b.line(11, 10, side * 5, 8, 9, side * 5, bx);
            b.set(7, 8, side * 5, by);
        }
        for (int x = 14; x <= 18; x++)
            b.set(x, 7, 0, x % 2 == 0 ? by : bx);                               // a crista
        b.set(15, 8, 0, by);
        b.set(17, 8, 0, by);
        b.fill(15, 1, -2, 20, 1, 2, s(Blocks.AIR));
        for (int x = 16; x <= 20; x += 2)                                  // os dentes de cima, pendurados
            for (int side : new int[] {-1, 1})
                b.set(x, x >= 19 ? 2 : 1, side * 2, fang(true));
        // A mandíbula aberta no chão, com os dentes de baixo.
        for (int x = 14; x <= 22; x++)
            for (int side : new int[] {-1, 1})
            {
                int z = side * (x >= 21 ? 1 : 3);
                b.set(x, 0, z, bx);
                if (x % 2 == 1 && x <= 21)
                    b.set(x, 1, side * (x >= 21 ? 1 : 2), fang(false));
            }
        b.fill(22, 0, -1, 22, 0, 1, bz);
        // As asas: braço até o pulso e cinco dedos longos que descem até o chão.
        for (int side : new int[] {-1, 1})
        {
            b.line(4, 8, side * 2, 0, 11, side * 9, bz);
            b.line(0, 11, side * 9, -5, 10, side * 15, bz);
            for (int f = 0; f < 5; f++)
            {
                int ex = -2 - f * 4, ez = side * (12 + (f % 2) * 4 + (f == 2 ? 4 : 0));
                b.line(-5, 10, side * 15, ex, 0, Math.max(-21, Math.min(21, ez)), by);
            }
            b.set(-5, 11, side * 15, s(Blocks.BONE_BLOCK));
        }
        // As patas com garras.
        for (int side : new int[] {-1, 1})
        {
            b.line(6, 6, side * 2, 8, 3, side * 5, by);
            b.line(8, 3, side * 5, 9, 0, side * 7, by);
            b.line(-8, 6, side * 2, -10, 3, side * 5, by);
            b.line(-10, 3, side * 5, -10, 0, side * 8, by);
            for (int c = -1; c <= 1; c++)
            {
                b.set(10, 1, side * 7 + c, fang(false));
                b.set(-11, 1, side * 8 + c, fang(false));
            }
        }
        b.chest(-1, 1, 0, Direction.EAST, "ruin");
        b.set(-3, 1, 3, Blocks.SKELETON_SKULL.defaultBlockState());
        b.set(2, 1, -4, s(Blocks.COBWEB));
        b.set(3, 1, 4, s(Blocks.COBWEB));
    }

    // ---------------------------------------------------------------- Caverna de ninhos

    private static final java.util.List<Supplier<? extends EntityType<?>>> NEST_BEASTS = java.util.List.of(
            ModEntities.EMBER_SALAMANDER, ModEntities.FROST_BEETLE, ModEntities.VOID_SNAIL, ModEntities.GLASS_SENTINEL,
            ModEntities.MOLE_SAPPER, ModEntities.SPARK_FERRET, ModEntities.RIME_WRAITH, ModEntities.SPORE_SHAMBLER);

    /** Uma caverna funda em forma de bolha com ninhos de criaturas do mod: chão de terra e ossos, dois geradores e um baú. */
    private static void nest(Build b)
    {
        double rx = 9.5, ry = 5, rz = 9.5;
        for (int x = -10; x <= 10; x++)
            for (int z = -10; z <= 10; z++)
            {
                double f = 1 - (x / rx) * (x / rx) - (z / rz) * (z / rz) - (b.r(x, 0, z) - 0.5) * 0.15;
                if (f <= 0)
                    continue;
                int half = (int) Math.round(ry * Math.sqrt(f));
                int bottom = -half / 2;                                         // o chão é mais raso que o teto
                for (int y = bottom; y <= half; y++)
                    if (!b.get(x, y, z).is(Blocks.BEDROCK))
                        b.set(x, y, z, s(Blocks.AIR));
                double r = b.r(x, bottom - 1, z);
                b.set(x, bottom - 1, z, s(r < 0.4 ? Blocks.COARSE_DIRT : r < 0.7 ? Blocks.MUD : r < 0.9 ? Blocks.ROOTED_DIRT : Blocks.BONE_BLOCK));
                if (r > 0.93)
                    b.set(x, bottom, z, s(Blocks.BONE_BLOCK));
                else if (r < 0.05)
                    b.set(x, bottom, z, Blocks.SKELETON_SKULL.defaultBlockState());
                else if (r > 0.8 && r < 0.86)
                    b.set(x, bottom, z, s(Blocks.COBWEB));
            }
        int n = NEST_BEASTS.size();
        b.spawner(-4, -2, 0, NEST_BEASTS.get(b.pick(21, n)).get());
        b.spawner(4, -2, 1, NEST_BEASTS.get(b.pick(22, n)).get());
        // Montes de ninho em volta dos geradores.
        for (int[] c : new int[][] {{-4, 0}, {4, 1}})
            for (int dx = -1; dx <= 1; dx++)
                for (int dz = -1; dz <= 1; dz++)
                    if ((dx != 0 || dz != 0) && b.get(c[0] + dx, -2, c[1] + dz).isAir())
                        b.set(c[0] + dx, -2, c[1] + dz, s(b.chance(dx, c[0], dz, 0.5) ? Blocks.HAY_BLOCK : Blocks.MOSS_BLOCK));
        b.chest(0, -2, -3, Direction.SOUTH, "ruin");
    }
}

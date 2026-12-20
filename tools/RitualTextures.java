import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Texturas do ritual do patrono (16x16): Pedra Rúnica (traço reto) e Angular (curva), apagadas e
 * acesas, Pilar Rúnico, Altar do Patrono e o Fragmento do Patrono do Fogo.
 *
 * O topo das pedras é desenhado no giro 0: a reta é o lado norte do anel (vai de oeste a leste,
 * com as chamas apontando para o sul, onde fica o altar); a curva é o canto noroeste (liga o leste
 * ao sul, com a chama apontando para o sudeste).
 *
 * Uso: java tools/RitualTextures.java src/main/resources/assets/magick/textures
 */
public class RitualTextures
{
    static final Random R = new Random(77);
    static final int STONE = 0x3E3A46, LINE_DARK = 0x1C1820, LINE_EDGE = 0x5C5668;
    static final int LIT_CORE = 0xFFE7A0, LIT = 0xFFB040, LIT_HALO = 0xE0601C;

    public static void main(String[] args) throws Exception
    {
        File blocks = new File(args[0], "block"), items = new File(args[0], "item");
        write(blocks, "rune_stone_side", side());
        write(blocks, "rune_stone_top", top(false, false));
        write(blocks, "rune_stone_top_lit", top(false, true));
        write(blocks, "rune_stone_corner_top", top(true, false));
        write(blocks, "rune_stone_corner_top_lit", top(true, true));
        write(blocks, "rune_pillar_side", pillarSide());
        write(blocks, "rune_pillar_top", pillarTop());
        write(blocks, "patron_altar_top", altarTop());
        write(blocks, "patron_altar_side", altarSide());
        write(items, "fire_patron_fragment", fireFragment());
        write(items, "water_patron_fragment", waterFragment());
        write(items, "earth_patron_fragment", earthFragment());
        write(items, "lightning_patron_fragment", lightningFragment());
        write(items, "ice_patron_fragment", iceFragment());
        write(items, "gravity_patron_fragment", gravityFragment());
        write(items, "death_patron_fragment", deathFragment());
        write(items, "sacrificial_dagger", art(new String[] {
                "..............*.",
                ".............bB.",
                "............bBb.",
                "...........bBb..",
                "..........bBb...",
                ".........bBb....",
                "....g...bBb.....",
                "....gg.bBb......",
                ".....gRBb.......",
                "......ggg.......",
                ".....hgg.g......",
                "....hH...g......",
                "...hH...........",
                "..hH............",
                ".pH.............",
                ".pp............."}));
        write(new File(args[0], "gui"), "patron_ritual", ritualMap());
        write(blocks, "sacrificial_altar_top", sacrificialAltarTop());
        write(blocks, "sacrificial_altar_side", sacrificialAltarSide());
        write(blocks, "bloodstone_side", bloodstone(false));
        write(blocks, "bloodstone_top", bloodstone(true));
        write(blocks, "soul_brazier_iron", brazierIron());
        write(blocks, "soul_brazier_coals", brazierCoals(false));
        write(blocks, "soul_brazier_coals_lit", brazierCoals(true));
        write(new File(args[0], "gui"), "sacrifice_ritual", sacrificeMap());
    }

    static int noise(int c, int amt)
    {
        int d = R.nextInt(amt * 2 + 1) - amt;
        return rgb(((c >> 16) & 255) + d, ((c >> 8) & 255) + d, (c & 255) + d);
    }

    static int shade(int c, int d)
    {
        return rgb(((c >> 16) & 255) + d, ((c >> 8) & 255) + d, (c & 255) + d);
    }

    static int rgb(int r, int g, int b)
    {
        return 0xFF000000 | (clamp(r) << 16) | (clamp(g) << 8) | clamp(b);
    }

    static int clamp(int v)
    {
        return Math.max(0, Math.min(255, v));
    }

    /** Pedra escura lapidada, com bisel claro em cima/esquerda e escuro embaixo/direita. */
    static BufferedImage stone()
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = noise(STONE, 6);
                if (x == 0 || y == 0) c = shade(c, 18);
                if (x == 15 || y == 15) c = shade(c, -22);
                img.setRGB(x, y, c);
            }
        return img;
    }

    static BufferedImage side()
    {
        BufferedImage img = stone();
        // Uma runa gravada no meio.
        int[][] rune = {{7, 4}, {8, 4}, {7, 5}, {7, 6}, {8, 6}, {9, 6}, {7, 7}, {7, 8}, {6, 9}, {8, 9}, {5, 10}, {9, 10}, {7, 11}};
        for (int[] p : rune)
            img.setRGB(p[0], p[1], 0xFF000000 | LINE_DARK);
        return img;
    }

    static boolean onLine(boolean corner, int x, int y)
    {
        if (!corner)
            return y == 7 || y == 8;
        double d = Math.hypot(16 - (x + 0.5), 16 - (y + 0.5));
        return d >= 7 && d < 9;
    }

    static boolean onFlame(boolean corner, int x, int y)
    {
        if (!corner)
        {
            for (int fx : new int[] {3, 12})
            {
                if (y == 9 && Math.abs(x - fx) <= 1) return true;
                if (y == 10 && Math.abs(x - fx) <= 1) return true;
                if ((y == 11 || y == 12) && x == fx) return true;
            }
            // A chama do meio, maior.
            if ((y == 9 || y == 10) && Math.abs(x - 7.5) <= 1.5) return true;
            if ((y == 11 || y == 12) && (x == 7 || x == 8)) return true;
            return y == 13 && x == 8;
        }
        // Na curva: a chama aponta para o sudeste, para dentro do anel.
        int[][] flame = {{10, 10}, {11, 10}, {10, 11}, {11, 11}, {12, 11}, {11, 12}, {12, 12}, {13, 13}};
        for (int[] p : flame)
            if (p[0] == x && p[1] == y) return true;
        return false;
    }

    static BufferedImage top(boolean corner, boolean lit)
    {
        BufferedImage img = stone();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                boolean line = onLine(corner, x, y), flame = onFlame(corner, x, y);
                if (!line && !flame)
                {
                    // Brilho em volta do traço aceso.
                    if (lit && (near(corner, x, y)))
                        img.setRGB(x, y, rgb(0x70, 0x3A, 0x26));
                    continue;
                }
                if (lit)
                    img.setRGB(x, y, 0xFF000000 | (line && (corner ? Math.abs(Math.hypot(16 - x - 0.5, 16 - y - 0.5) - 8) < 0.6 : y == 7) ? LIT_CORE : flame ? LIT_HALO : LIT));
                else
                    img.setRGB(x, y, 0xFF000000 | (flame ? LINE_EDGE : LINE_DARK));
            }
        // Pontinhos do lado de fora do anel.
        int dot = 0xFF000000 | (lit ? LIT_HALO : LINE_DARK);
        if (!corner)
        {
            img.setRGB(5, 3, dot);
            img.setRGB(10, 3, dot);
        }
        else
            img.setRGB(4, 4, dot);
        return img;
    }

    static boolean near(boolean corner, int x, int y)
    {
        for (int dy = -1; dy <= 1; dy++)
            for (int dx = -1; dx <= 1; dx++)
            {
                int nx = x + dx, ny = y + dy;
                if (nx >= 0 && ny >= 0 && nx < 16 && ny < 16 && (onLine(corner, nx, ny) || onFlame(corner, nx, ny)))
                    return true;
            }
        return false;
    }

    static BufferedImage pillarSide()
    {
        BufferedImage img = stone();
        for (int y = 2; y < 14; y++)
        {
            boolean gap = y % 4 == 1;
            img.setRGB(7, y, 0xFF000000 | (gap ? LINE_DARK : LIT));
            img.setRGB(8, y, 0xFF000000 | (gap ? LINE_DARK : y % 4 == 3 ? LIT_CORE : LIT_HALO));
        }
        for (int x = 0; x < 16; x++)
        {
            img.setRGB(x, 0, 0xFF000000 | shade(STONE, 30));
            img.setRGB(x, 15, 0xFF000000 | shade(STONE, -30));
        }
        return img;
    }

    static BufferedImage pillarTop()
    {
        BufferedImage img = stone();
        for (int y = 6; y < 10; y++)
            for (int x = 6; x < 10; x++)
                img.setRGB(x, y, 0xFF000000 | ((x == 7 || x == 8) && (y == 7 || y == 8) ? LIT_CORE : LIT_HALO));
        return img;
    }

    static BufferedImage altarTop()
    {
        BufferedImage img = stone();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                double d = Math.hypot(x + 0.5 - 8, y + 0.5 - 8);
                if (d < 3) img.setRGB(x, y, 0xFF000000 | noise(0x1A1418, 4));                // o encaixe do catalisador
                else if (d < 4) img.setRGB(x, y, 0xFF000000 | LIT);
                else if (d >= 5.5 && d < 6.5) img.setRGB(x, y, 0xFF000000 | ((x + y) % 3 == 0 ? LIT_CORE : LIT_HALO));
            }
        return img;
    }

    static BufferedImage altarSide()
    {
        BufferedImage img = stone();
        for (int x = 0; x < 16; x++)
        {
            img.setRGB(x, 1, 0xFF000000 | LIT_HALO);
            img.setRGB(x, 14, 0xFF000000 | LIT_HALO);
            if (x % 4 == 1)
                for (int y = 5; y < 11; y++)
                    img.setRGB(x, y, 0xFF000000 | (y == 7 || y == 8 ? LIT : LINE_DARK));
        }
        return img;
    }

    /** Pixel art com paleta fixa por letra. */
    static BufferedImage art(String[] rows)
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = switch (rows[y].charAt(x))
                {
                    // concha da água
                    case 'd' -> noise(0x0E2A5A, 4);
                    case 's' -> noise(0x1E5AB4, 6);
                    case 'L' -> noise(0x3C8AE0, 6);
                    case 'S' -> noise(0x2A70C8, 5);
                    case 'k' -> noise(0x123A7A, 4);
                    case '*' -> 0xC0F4FF;
                    case ' ' -> 0x5AF0D8;
                    // adaga: lâmina de obsidiana com fio de ametista, guarda de ouro, rubi e cabo escuro
                    case 'b' -> noise(0x2A1E3A, 4);
                    case 'B' -> noise(0xB48CF0, 6);
                    case 'g' -> noise(0xE8B830, 6);
                    case 'R' -> 0xE02040;
                    case 'h' -> noise(0x3A2418, 4);
                    case 'H' -> noise(0x6A4430, 4);
                    case 'p' -> noise(0xE8B830, 4);
                    default -> 0;
                };
                img.setRGB(x, y, c == 0 ? 0 : 0xFF000000 | c);
            }
        return img;
    }

    /**
     * O sigilo montado, visto de cima (80x80), para o Compêndio: o anel de pedras acesas giradas
     * certo, o altar no meio e o topo dos pilares sobre os cantos.
     */
    static BufferedImage ritualMap()
    {
        BufferedImage edge = top(false, true), corner = top(true, true), altar = altarTop(), pillar = pillarTop();
        BufferedImage out = new BufferedImage(80, 80, BufferedImage.TYPE_INT_ARGB);
        for (int dz = -2; dz <= 2; dz++)
            for (int dx = -2; dx <= 2; dx++)
            {
                boolean ring = Math.max(Math.abs(dx), Math.abs(dz)) == 2, isCorner = Math.abs(dx) == 2 && Math.abs(dz) == 2;
                BufferedImage t;
                int turn;
                if (ring)
                {
                    t = isCorner ? corner : edge;
                    turn = isCorner ? (dx < 0 ? (dz < 0 ? 0 : 3) : (dz < 0 ? 1 : 2)) : dz == -2 ? 0 : dx == 2 ? 1 : dz == 2 ? 2 : 3;
                }
                else if (dx == 0 && dz == 0)
                {
                    t = altar;
                    turn = 0;
                }
                else
                    continue;
                for (int y = 0; y < 16; y++)
                    for (int x = 0; x < 16; x++)
                    {
                        int sx = x, sy = y;
                        for (int r = 0; r < turn; r++)
                        {
                            int nx = 15 - sy;
                            sy = sx;
                            sx = nx;
                        }
                        out.setRGB((dx + 2) * 16 + sx, (dz + 2) * 16 + sy, t.getRGB(x, y));
                    }
                if (isCorner)
                    for (int y = 4; y < 12; y++)
                        for (int x = 4; x < 12; x++)
                        {
                            boolean border = x == 4 || y == 4 || x == 11 || y == 11;
                            out.setRGB((dx + 2) * 16 + x, (dz + 2) * 16 + y, border ? 0xFF1C1820 : pillar.getRGB(x + 2 - 2, y));
                        }
            }
        return out;
    }

    // ---------- ritual de sacrifício ----------

    static final int BLACK = 0x2A2228, MORTAR = 0x141016, BLOOD = 0x8A1018, BLOOD_L = 0xC8222E;

    static BufferedImage img16()
    {
        return new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
    }

    static void px(BufferedImage img, int x, int y, int rgb)
    {
        img.setRGB(x, y, 0xFF000000 | rgb);
    }

    /** Topo do Altar de Sacrifício: pedra negra com um círculo e sulcos de sangue até o ralo central. */
    static BufferedImage sacrificialAltarTop()
    {
        BufferedImage img = img16();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                double dx = x - 7.5, dy = y - 7.5, r = Math.hypot(dx, dy);
                int c = noise(BLACK, 5);
                if (Math.abs(r - 6.2) < 0.6) c = noise(BLOOD, 6);                                   // círculo
                if ((x == 7 || x == 8) && r < 6 || (y == 7 || y == 8) && r < 6) c = noise(BLOOD, 6); // sulcos em cruz
                if (Math.abs(Math.abs(dx) - Math.abs(dy)) < 0.6 && r > 2 && r < 5.5) c = noise(shade(BLOOD, -20), 5);
                if (r < 1.6) c = r < 0.8 ? 0x0A0406 : noise(BLOOD_L, 6);                             // ralo
                if (x == 0 || y == 0 || x == 15 || y == 15) c = noise(MORTAR, 3);
                px(img, x, y, c);
            }
        return img;
    }

    /** Lateral do Altar: tijolos negros, faixa de runas vermelhas em cima e sangue escorrendo. */
    static BufferedImage sacrificialAltarSide()
    {
        BufferedImage img = img16();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c;
                if (y < 4)
                    c = y == 2 && (x % 4 == 1 || x % 4 == 2) ? noise(BLOOD_L, 5) : (y == 0 || y == 3 ? noise(MORTAR, 3) : noise(shade(BLACK, 8), 4));
                else
                {
                    int row = (y - 4) / 3, off = row % 2 == 0 ? 0 : 3;
                    boolean mortar = (y - 4) % 3 == 2 || (x + off) % 6 == 0;
                    c = mortar ? noise(MORTAR, 3) : noise(BLACK, 6);
                    if ((x == 4 && y < 9) || (x == 11 && y < 7) || (x == 12 && y >= 7 && y < 8)) c = noise(BLOOD, 6); // gotas escorrendo
                }
                px(img, x, y, c);
            }
        return img;
    }

    /** Pedra de Sangue: pedra rubro-negra com veios e um glifo entalhado. */
    static BufferedImage bloodstone(boolean top)
    {
        BufferedImage img = img16();
        String[] glyph = {
                "................",
                "................",
                "................",
                "......#..#......",
                ".......##.......",
                "......#..#......",
                ".......##.......",
                "........#.......",
                "...#....#....#..",
                "....#...#...#...",
                ".....#..#..#....",
                "......#####.....",
                "........#.......",
                "................",
                "................",
                "................"};
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = noise(0x3A1216, 6);
                if (((x * 3 + y * 5) % 11 == 0) || ((x + 2 * y) % 13 == 0 && y % 2 == 0)) c = noise(0x7A1E26, 6); // veios
                if (glyph[y].charAt(x) == '#') c = top ? noise(BLOOD_L, 5) : noise(0x1A0608, 3);
                if (!top && (y == 0 || y == 15)) c = noise(MORTAR, 3);
                if (top && (x == 0 || y == 0 || x == 15 || y == 15)) c = noise(shade(0x3A1216, -14), 3);
                px(img, x, y, c);
            }
        return img;
    }

    /** Ferro escuro do braseiro, com faixas e rebites. */
    static BufferedImage brazierIron()
    {
        BufferedImage img = img16();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = noise(0x2E2A30, 5);
                if (y % 4 == 0) c = noise(0x46404A, 4);
                if (y % 4 == 1 && x % 4 == 2) c = noise(0x7A7280, 4);                              // rebites
                px(img, x, y, c);
            }
        return img;
    }

    /** Brasas do braseiro: cinza (apagado) ou brasas de alma acesas. */
    static BufferedImage brazierCoals(boolean lit)
    {
        BufferedImage img = img16();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int n = R.nextInt(10);
                int c = lit ? (n < 3 ? 0x9AF8FF : n < 6 ? 0x3AC8E0 : n < 8 ? 0x1A6A88 : 0x0E2A36)
                        : (n < 4 ? noise(0x5A5458, 6) : n < 7 ? noise(0x3A3438, 5) : noise(0x8A8288, 5));
                px(img, x, y, c);
            }
        return img;
    }

    /** O desenho do ritual de sacrifício visto de cima, para o Compêndio. */
    static BufferedImage sacrificeMap()
    {
        BufferedImage altar = sacrificialAltarTop(), stone = bloodstone(true), coals = brazierCoals(true), iron = brazierIron();
        BufferedImage out = new BufferedImage(80, 80, BufferedImage.TYPE_INT_ARGB);
        for (int dz = -2; dz <= 2; dz++)
            for (int dx = -2; dx <= 2; dx++)
            {
                boolean corner = Math.abs(dx) == 2 && Math.abs(dz) == 2, edge = !corner && (dx == 0 || dz == 0) && Math.max(Math.abs(dx), Math.abs(dz)) == 2;
                for (int y = 0; y < 16; y++)
                    for (int x = 0; x < 16; x++)
                    {
                        int c;
                        if (dx == 0 && dz == 0) c = altar.getRGB(x, y);
                        else if (edge) c = stone.getRGB(x, y);
                        else if (corner)
                        {
                            boolean bowl = x >= 3 && x <= 12 && y >= 3 && y <= 12, rim = bowl && (x == 3 || x == 12 || y == 3 || y == 12);
                            c = !bowl ? 0 : rim ? iron.getRGB(x, y) : coals.getRGB(x, y);
                        }
                        else c = 0;
                        out.setRGB((dx + 2) * 16 + x, (dz + 2) * 16 + y, c);
                    }
            }
        return out;
    }

    // ---------- fragmentos dos patronos: uma parte marcante de cada um ----------

    /** Desenho por letras: pares (letra, cor); cor com o bit 1<<24 não leva ruído. */
    static BufferedImage sprite(String[] rows, Object... pal)
    {
        BufferedImage img = img16();
        for (int y = 0; y < 16; y++)
        {
            if (rows[y].length() != 16)
                throw new IllegalStateException("linha " + y + " com " + rows[y].length() + " colunas");
            for (int x = 0; x < 16; x++)
            {
                char ch = rows[y].charAt(x);
                for (int i = 0; i < pal.length; i += 2)
                    if ((Character) pal[i] == ch)
                    {
                        int c = (Integer) pal[i + 1];
                        px(img, x, y, (c & (1 << 24)) != 0 ? c & 0xFFFFFF : noise(c, 4));
                    }
            }
        }
        return img;
    }

    static final int EXACT = 1 << 24;

    /** Ignárok: o chifre de carneiro dourado em espiral, com a ponta em chamas. */
    static BufferedImage fireFragment()
    {
        return sprite(new String[] {
                "................",
                "....oooooo......",
                "..ooggggGGoo....",
                ".ogggGGGGdGGo...",
                ".ogGGoooooddGo..",
                "ogGGo.....odGo..",
                "ogGo..ooo..oGo..",
                "ogGo.oGGdo.oGo..",
                "ogGdooGooo.oGo..",
                ".oGdo.oo..oGdo..",
                ".oGGdooooGGdo.y.",
                "..odGGGGGGdo.yfy",
                "...oodddddo.yfFf",
                ".....ooooo.yfFFo",
                "............oFo.",
                "................"},
                'o', 0x3A2A1E, 'g', 0xF0D488, 'G', 0xD8AC60, 'd', 0x9A7440,
                'y', 0xFFE070 | EXACT, 'f', 0xFFB030 | EXACT, 'F', 0xFF6A10 | EXACT);
    }

    /** Nautília: a carapaça em espiral, azul-galáxia com estrelinhas e a borda branca da abertura. */
    static BufferedImage waterFragment()
    {
        BufferedImage img = img16();
        Random r = new Random(5);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                double dx = x - 7.0, dy = y - 7.5, rad = Math.hypot(dx, dy);
                double a = Math.atan2(dy, dx);
                double max = 6.6 + (a > 0.2 && a < 2.2 ? 0.8 : 0);                                     // a última volta sai um pouco
                if (rad > max + 0.6)
                    continue;
                int c;
                if (rad > max - 0.4)
                    c = noise(0x0A1E46, 3);                                                             // contorno
                else if (a > 0.3 && a < 1.9 && rad > max - 2.2)
                    c = noise(rad > max - 1.2 ? 0xF0ECE4 : 0xD8C8A8, 3);                                // lábio branco da abertura
                else
                {
                    double turn = (rad - (a + Math.PI) / (2 * Math.PI) * 2.4) / 2.4;
                    double frac = turn - Math.floor(turn);
                    if (frac < 0.22)
                        c = noise(0x0E2A5A, 3);                                                         // sulco da espiral
                    else if (r.nextInt(14) == 0)
                        c = r.nextBoolean() ? 0xC0F4FF : 0x5AF0D8;                                       // estrelinhas
                    else
                        c = noise(frac < 0.6 ? 0x3C8AE0 : 0x1E5AB4, 5);
                }
                px(img, x, y, c);
            }
        return img;
    }

    /** Akatsuchi: a máscara de bico branca, com pintura vermelha e os olhos acesos. */
    static BufferedImage earthFragment()
    {
        return sprite(new String[] {
                "................",
                "....oooooooo....",
                "...owwwwwwwwo...",
                "..owrrrwwrrrwo..",
                "..owwwwwwwwwwo..",
                "..owkkwwwwkkwo..",
                "..owkywwwwykwo..",
                "..orwwwwwwwwro..",
                "..orwwwWWwwwro..",
                "...owwwWWwwwo...",
                "....oowWWwoo....",
                "......oWWo......",
                "......owWo......",
                ".......oWo......",
                ".......oro......",
                "........o......."},
                'o', 0x3A2A2A, 'w', 0xF2EEE6, 'W', 0xCFC8B8, 'r', 0xC02820, 'k', 0x140C0C | EXACT, 'y', 0xFFC030 | EXACT);
    }

    /** Raiku: o chapéu de palha com as orelhas de lebre saindo dele. */
    static BufferedImage lightningFragment()
    {
        return sprite(new String[] {
                "................",
                "....kk....kk....",
                "....bb....bb....",
                "....be....eb....",
                "....be....eb....",
                "....bb.oo.bb....",
                ".....oosSoo.....",
                "....osSsSSso....",
                "...osSsSsSSso...",
                "..osSsSsSsSSso..",
                ".orrrrrrrrrrrro.",
                "osSsSsSsSsSsSsSo",
                ".oooooooooooooo.",
                "................",
                "................",
                "................"},
                'o', 0x3A2A14, 's', 0xE0BC6C, 'S', 0xB08A40, 'r', 0xB82A24, 'b', 0x5E7CBE, 'e', 0xF2C838, 'k', 0x1E2440);
    }

    /** Yukiha: o coração de gelo, com brilho e reflexos. */
    static BufferedImage iceFragment()
    {
        return sprite(new String[] {
                "................",
                "................",
                "..oooo....oooo..",
                ".owllco..occbbo.",
                ".owlcccoocccbbo.",
                ".olccccccccccbo.",
                ".olcccccccccbdo.",
                ".occcccccccbbdo.",
                "..occcccccbbdo..",
                "...occcccbbdo...",
                "....occcbbdo....",
                ".....occbdo.....",
                "......obdo......",
                ".......oo.......",
                "................",
                "................"},
                'o', 0x2A5A8A, 'w', 0xFFFFFF | EXACT, 'l', 0xDFF6FF | EXACT, 'c', 0xBEEBFF, 'b', 0x8AD4F4, 'd', 0x5AB0E0);
    }

    /** Nebrax: o buraco negro da barriga, com o disco de acreção brilhando e estrelas em volta. */
    static BufferedImage gravityFragment()
    {
        BufferedImage img = img16();
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                double dx = x - 7.5, dy = (y - 7.5) * 1.15, r = Math.hypot(dx, dy);
                int c;
                if (r < 1.6) c = 0x000000;
                else if (r < 2.6) c = 0xF070E0;
                else if (r < 3.6) c = (x + y) % 2 == 0 ? 0x5AE0F0 : 0xA080FF;
                else if (r < 5.0) c = noise(0x4A3A66, 4);
                else if (r < 5.9) c = noise(0x2A2040, 3);
                else if (r < 6.6) c = 0x1A1028;
                else
                    continue;
                px(img, x, y, c);
            }
        px(img, 1, 1, 0xE8E0FF);
        px(img, 14, 2, 0xE8E0FF);
        px(img, 13, 14, 0xE8E0FF);
        px(img, 2, 13, 0xA080FF);
        return img;
    }

    /** Higan: a higanbana, o lírio vermelho dos mortos, com as pétalas recurvadas e os estames longos. */
    static BufferedImage deathFragment()
    {
        return sprite(new String[] {
                "..s.........s...",
                "...s..s..s.s....",
                "....s.s.s.s.....",
                ".r...sssss...r..",
                ".Rr..rrsrr..rR..",
                "..Rrr.rrr.rrR...",
                "....rrrRrrr.....",
                "...rr.RrR.rr....",
                "..rR...g...Rr...",
                "..R....g....R...",
                ".......g........",
                "........g.......",
                "........g.......",
                ".......g........",
                ".......g........",
                "......gg........"},
                'r', 0xE0283A, 'R', 0x9A1424, 's', 0xFF8090 | EXACT, 'g', 0x3A6A2A);
    }

    static void write(File dir, String name, BufferedImage img) throws Exception
    {
        dir.mkdirs();
        ImageIO.write(img, "png", new File(dir, name + ".png"));
    }
}

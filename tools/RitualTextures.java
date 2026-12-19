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
        write(items, "fire_patron_fragment", fragment());
        write(items, "water_patron_fragment", art(new String[] {
                "................",
                "......dddd......",
                "....ddsLLsdd....",
                "...dsLLssLLsd...",
                "..dsLsSSSSsLsd..",
                "..dLsS*kkSsLLd..",
                ".dsLSkkssk*sLsd.",
                ".dLsSkSLsk SLd..",
                ".dLsSk*ssk SLd..",
                ".dsLsSkkkkSsLd..",
                "..dsLsSSSSsLd...",
                "..dLLssLLssd....",
                "...ddsLLsdd.....",
                ".....dddd.......",
                "................",
                "................"}));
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

    /** Lasca de cristal de brasa com o coração amarelo e um fiapo de chama em cima. */
    static BufferedImage fragment()
    {
        String[] art = {
                "........F.......",
                ".......FYF......",
                "........F.......",
                ".......dcd......",
                "......dcYcd.....",
                ".....dcYYYcd....",
                "....dccYWYccd...",
                "....dcYYWYYcd...",
                "...dccYYYYYccd..",
                "...dcccYYYcccd..",
                "....dcccYcccd...",
                ".....dcccccd....",
                "......dcccd.....",
                ".......dcd......",
                "........d.......",
                "................"};
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = switch (art[y].charAt(x))
                {
                    case 'd' -> noise(0x7A1E0E, 6);
                    case 'c' -> noise(x < 8 ? 0xE0501C : 0xC03A14, 8);
                    case 'Y' -> noise(0xFFB030, 8);
                    case 'W' -> 0xFFF2C0;
                    case 'F' -> 0xFF8A20;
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

    static void write(File dir, String name, BufferedImage img) throws Exception
    {
        dir.mkdirs();
        ImageIO.write(img, "png", new File(dir, name + ".png"));
    }
}

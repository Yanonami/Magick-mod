import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import java.util.Random;

/**
 * Texturas dos metais (16x16): o cristal de cada minério (camada transparente desenhada por cima da
 * pedra do jogo base), o minério bruto, o lingote e os ícones das peças de armadura.
 *
 * Uso: javac -encoding UTF-8 -d build/tools tools/MetalTextures.java
 *      java -cp build/tools MetalTextures src/main/resources/assets/magick/textures
 */
public class MetalTextures
{
    /** id, escuro, médio, claro, brilho. */
    static final Object[][] METALS = {
            {"ignium", 0x7A1A06, 0xD8500E, 0xFF9A2A, 0xFFE27A},
            {"abyssium", 0x0A2A52, 0x1A62AA, 0x3AA6E0, 0xB0F2FF},
            {"terranite", 0x3E2A14, 0x7E5A2E, 0xB8894A, 0xEED0A0},
            {"fulgurite", 0x5E5006, 0xC8A80E, 0xFFE63A, 0xFFFFC8},
            {"glacium", 0x2A587A, 0x68AED6, 0xB0E6FF, 0xF4FFFF},
            {"gravium", 0x260C46, 0x5622A4, 0x9858EE, 0xE2CCFF},
            {"sanguinite", 0x44060C, 0x8C101C, 0xD62438, 0xFF9090},
            {"verdium", 0x0C3612, 0x1C7628, 0x46BE46, 0xBEF2A6},
            {"solarium", 0x7E5E0C, 0xDCB424, 0xFFE070, 0xFFFFE6},
            {"zephyrite", 0x34625E, 0x76BCB2, 0xB8F0E6, 0xF6FFFC}};

    public static void main(String[] args) throws Exception
    {
        File block = new File(args[0], "block"), item = new File(args[0], "item");
        for (Object[] m : METALS)
        {
            String id = (String) m[0];
            int[] pal = {(int) m[1], (int) m[2], (int) m[3], (int) m[4]};
            Random r = new Random(id.hashCode());
            ImageIO.write(ore(pal, r), "png", new File(block, id + "_ore_overlay.png"));
            ImageIO.write(raw(pal, r), "png", new File(item, "raw_" + id + ".png"));
            ImageIO.write(ingot(pal), "png", new File(item, id + "_ingot.png"));
        }
        armor(item, "ember_fiend", Map.of('o', 0x0E0A0E, 'd', 0x221C22, 'b', 0x3A2E34, 'l', 0x5E4A52, 'a', 0xFF7418, 'h', 0x161216,
                'k', 0x080608, 'x', 0xFFD25A), EMBER_HELMET);
        armor(item, "blood_wraith", Map.of('o', 0x060406, 'd', 0x120E12, 'b', 0x241B24, 'l', 0x3E3040, 'a', 0xE0162A, 'k', 0x040304,
                'x', 0xFF6A6A, 'h', 0xD6CDCA), WRAITH_HELMET);
        armor(item, "void_knight", Map.of('o', 0x0E0D14, 'd', 0x222030, 'b', 0x3A3748, 'l', 0x66627E, 'a', 0xA860FF, 's', 0x9A96B4,
                'k', 0x08080C, 'x', 0xE6CCFF, 'h', 0x9A96B4), VOID_HELMET);
        armor(item, "sun_paladin", Map.of('o', 0x6A5420, 'd', 0xB2AEA6, 'b', 0xE2E0DA, 'l', 0xFAFAF6, 'a', 0xFFE070, 'g', 0xDDAE3E,
                'k', 0x2A2622, 'x', 0xFFFFE0), SUN_HELMET);
        armor(item, "storm_wanderer", Map.ofEntries(Map.entry('o', 0x10141E), Map.entry('d', 0x161C2C), Map.entry('b', 0x26304A),
                Map.entry('l', 0x3A4766), Map.entry('a', 0xFFE63A), Map.entry('x', 0xFFFFFF), Map.entry('k', 0x0A0C12), Map.entry('h', 0xD2B26A),
                Map.entry('s', 0xEAD49A), Map.entry('t', 0x9A7A3A), Map.entry('w', 0x3A2C12)), STORM_HELMET);
        armor(item, "raven_mantle", Map.of('o', 0x0C0E16, 'd', 0x1C2232, 'b', 0x2A3650, 'l', 0x46628E, 'a', 0xB8F0E6, 'k', 0x0A0A10,
                'x', 0x3A3A44), RAVEN_HELMET);
        armor(item, "frostfur", Map.of('o', 0x2A3444, 'd', 0x5E6E84, 'b', 0x9EB0C4, 'l', 0xD2DEEA, 'a', 0x8ADCFF, 'k', 0x1A2230,
                's', 0xBDEFFF, 'f', 0xECEBE6, 'x', 0xE6FBFF), FROST_HELMET);
        armor(item, "rockbone", Map.of('o', 0x1E1A16, 'd', 0x3A322C, 'b', 0x5A5048, 'l', 0xD8CCAA, 'a', 0xF0A030, 'k', 0x1A1410,
                'x', 0xFFE08A, 'h', 0xC8BC9A), EARTH_HELMET);
        armor(item, "tidecrest", Map.of('o', 0x0A2E2C, 'd', 0x14504E, 'b', 0x2A8A86, 'l', 0x5AC0B0, 'a', 0x6AF0FF, 'k', 0x0A1A1A,
                'x', 0xE8F0EA, 'c', 0xE06A5A), WATER_HELMET);
        armor(item, "thornwarden", Map.of('o', 0x141C0C, 'd', 0x2A3A18, 'b', 0x4A6A2A, 'l', 0x6A8A3A, 'a', 0x9AF060, 'k', 0x0E140A,
                'x', 0xE0FFB0, 't', 0x5A4028), NATURE_HELMET);
    }

    // ---------- minérios ----------

    /**
     * Como os minérios do jogo base: vários grupinhos pequenos e irregulares (2 a 5 pixels) espalhados,
     * cada pixel num tom (brilho, claro, médio, escuro) conforme a posição no grupo; sem contorno.
     */
    static BufferedImage ore(int[] pal, Random r)
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        boolean[][] used = new boolean[16][16];
        int[][] spots = {{2, 2}, {9, 1}, {13, 5}, {5, 6}, {10, 8}, {2, 10}, {7, 12}, {13, 13}};
        for (int[] s : spots)
        {
            int x = s[0] + r.nextInt(3) - 1, y = s[1] + r.nextInt(3) - 1;
            int size = 3 + r.nextInt(4);
            java.util.List<int[]> cells = new java.util.ArrayList<>();
            for (int i = 0; i < size * 3 && cells.size() < size; i++)
            {
                if (x >= 0 && y >= 0 && x < 16 && y < 16 && !used[x][y] && !touchesOther(used, cells, x, y))
                {
                    used[x][y] = true;
                    cells.add(new int[] {x, y});
                }
                int d = r.nextInt(4);
                if (d == 0) x++;
                else if (d == 1) x--;
                else if (d == 2) y++;
                else y--;
                if (!cells.isEmpty() && r.nextInt(3) == 0)
                {
                    int[] c = cells.get(r.nextInt(cells.size()));
                    x = c[0];
                    y = c[1];
                }
            }
            int minSum = Integer.MAX_VALUE, maxSum = Integer.MIN_VALUE;
            for (int[] c : cells)
            {
                minSum = Math.min(minSum, c[0] + c[1]);
                maxSum = Math.max(maxSum, c[0] + c[1]);
            }
            for (int[] c : cells)
            {
                int k = c[0] + c[1];
                int col = k == minSum ? pal[3] : k == maxSum && cells.size() > 2 ? pal[0] : r.nextInt(3) == 0 ? pal[2] : pal[1];
                set(img, c[0], c[1], col);
            }
        }
        return img;
    }

    /** Se o pixel encosta num grupo vizinho (para os grupos não se colarem). */
    static boolean touchesOther(boolean[][] used, java.util.List<int[]> mine, int x, int y)
    {
        for (int dx = -1; dx <= 1; dx++)
            for (int dy = -1; dy <= 1; dy++)
            {
                int nx = x + dx, ny = y + dy;
                if (nx < 0 || ny < 0 || nx >= 16 || ny >= 16 || !used[nx][ny])
                    continue;
                boolean own = false;
                for (int[] c : mine)
                    own |= c[0] == nx && c[1] == ny;
                if (!own)
                    return true;
            }
        return false;
    }

    static BufferedImage raw(int[] pal, Random r)
    {
        String[] g = {
                "................",
                "................",
                "................",
                "........ooo.....",
                "......oohlmoo...",
                ".....ohlmmmmdo..",
                "..ooolmmhmmmdo..",
                ".ohhlmmmmmmddo..",
                ".olmmmmdmmmmdoo.",
                ".olmmhmmmmmhmdo.",
                ".ommmmmmmmmmmdo.",
                "..odmmmddmmmddo.",
                "..oddmdddddddo..",
                "...oodddooodo...",
                ".....ooo...oo...",
                "................"};
        return grid(g, Map.of('o', shade(pal[0], -40), 'd', pal[0], 'm', pal[1], 'l', pal[2], 'h', pal[3]), r);
    }

    static BufferedImage ingot(int[] pal)
    {
        String[] g = {
                "................",
                "................",
                "................",
                "................",
                "................",
                "......oooooooo..",
                ".....ohhllllldo.",
                "....ohlllllldmo.",
                "...ollllllldmmo.",
                "..oooooooooommo.",
                "..ommmmmmmmodmo.",
                "..ommmmmmmmodo..",
                "..oddddddddoo...",
                "..oooooooooo....",
                "................",
                "................"};
        return grid(g, Map.of('o', shade(pal[0], -40), 'd', pal[0], 'm', pal[1], 'l', pal[2], 'h', pal[3]), new Random(1));
    }

    // ---------- armaduras ----------

    static final String[] EMBER_HELMET = {
            "................",
            "h..............h",
            ".h............h.",
            ".hh..oooooo..hh.",
            "..hhobbbbbbohh..",
            "...obllbbbbdo...",
            "...oblbbbbbdo...",
            "...obbbbbbbdo...",
            "...oaaobboaao...",
            "...obbbbbbbdo...",
            "...obdadadbdo...",
            "...obbbbbbbdo...",
            "....oddddddo....",
            "................",
            "................",
            "................"};

    static final String[] WRAITH_HELMET = {
            "................",
            "......oooo......",
            "....oobbbboo....",
            "...obbbbbbbbo...",
            "..obbbllbbbbbo..",
            "..obboooooobbo..",
            "..obokkkkkkobo..",
            "..obokakkakobo..",
            "..obokxkkkkobo..",
            "..obbokkkkobbo..",
            ".obbbbokkobbbbo.",
            ".obbbbbbbbbbbbo.",
            "..oddddddddddo..",
            "................",
            "................",
            "................"};

    static final String[] VOID_HELMET = {
            "..........ss....",
            "........sss.....",
            ".......so.......",
            "....oooooooo....",
            "...obbbbsbbbo...",
            "..sobllbsbbdos..",
            "...obbbbsbbdo...",
            "...oaaobsoaao...",
            "...obbbbsbbdo...",
            "...obkbkbkbdo...",
            "...obbbbbbbdo...",
            "....oddddddo....",
            "................",
            "................",
            "................",
            "................"};

    static final String[] SUN_HELMET = {
            "................",
            "....aaaaaaaa....",
            "................",
            "....oooooooo....",
            "...obbbggbbbo...",
            "...ogggggggdo...",
            "...oaakggkaao...",
            "...obbbggbbdo...",
            "...oblbggbbdo...",
            "...obbbggbbdo...",
            "...obbbggbbdo...",
            "....oddddddo....",
            "................",
            "................",
            "................",
            "................"};

    static final String[] STORM_HELMET = {
            "................",
            ".......ww.......",
            "......whsw......",
            ".....whsshw.....",
            "....whsshhsw....",
            "...whhsshhhsw...",
            "..wthhhhhhhhtw..",
            ".wttttttttttttw.",
            "wwwwwwwwwwwwwwww",
            "....obbbbbbo....",
            "....obakkabo....",
            "....obbbbbbo....",
            ".....oooooo.....",
            "................",
            "................",
            "................"};

    static final String[] RAVEN_HELMET = {
            "................",
            "......oooo......",
            "....oobbbboo....",
            "...obbllbbbbo...",
            "..obbbbbbbbbbo..",
            "..obbokkkkobbo..",
            "..obokakkakobo..",
            "..obokkxxkkobo..",
            "..obbokxxkobbo..",
            "..obbbbxxbbbbo..",
            ".obbbbbbxbbbbbo.",
            ".oddddddddddddo.",
            "................",
            "................",
            "................",
            "................"};

    static final String[] FROST_HELMET = {
            "...s...ss...s...",
            "...s..ssss..s...",
            "...oooooooooo...",
            "...obbbbbbbbo...",
            "...oblbbbbbdo...",
            "...oaaaaaaaao...",
            "...obbbkkbbdo...",
            "...obbbkkbbdo...",
            "...obbbbbbbdo...",
            "..ffffffffffff..",
            "..ffffffffffff..",
            "................",
            "................",
            "................",
            "................",
            "................"};

    static final String[] EARTH_HELMET = {
            "................",
            "hh............hh",
            "h.h..........h.h",
            ".hh.oooooooo.hh.",
            "..hobbbbbbbbohh.",
            "...obllllllbo...",
            "...olkkllkklo...",
            "...olaakkaalo...",
            "...olllkklllo...",
            "...olkxkxkxlo...",
            "...obbbbbbbbo...",
            "....oddddddo....",
            "................",
            "................",
            "................",
            "................"};

    static final String[] NATURE_HELMET = {
            "..t..........t..",
            "...t...oo...t...",
            "...ttoobboott...",
            "....obbbbbbo....",
            "...obblbbbbbo...",
            "..obbbbbbbbbbo..",
            "..obokkkkkkobo..",
            "..obokakkakobo..",
            "..obokkkkkkobo..",
            "..obbokkkkobbo..",
            ".obbbbbbbbbbbbo.",
            ".oddddddddddddo.",
            "................",
            "................",
            "................",
            "................"};

    static final String[] WATER_HELMET = {
            ".......cc.......",
            "......cccc......",
            "......occo......",
            "....oooooooo....",
            "...obbbbbbbbo...",
            "...oblbbbbbdo...",
            "...oaaobboaao...",
            "..cobbbxxbbdoc..",
            "..cobbbxxbbdoc..",
            "...obbbxxbbdo...",
            "....oddddddo....",
            "................",
            "................",
            "................",
            "................",
            "................"};

    static final String[] CHEST = {
            "................",
            "..ooo......ooo..",
            ".obbbo....obbbo.",
            ".obllboooobbbdo.",
            ".obbbbbbbbbbbdo.",
            "..oobbbabbbboo..",
            "...obbaxabbbo...",
            "...obbbabbbbo...",
            "...obbbbbbbbo...",
            "...oddbbbbddo...",
            "...obbbbbbbbo...",
            "...obdbbbbdbo...",
            "....oddddddo....",
            "................",
            "................",
            "................"};

    static final String[] LEGS = {
            "................",
            "................",
            "...oooooooooo...",
            "...oddddaddddo..",
            "...obbbbbbbbbo..",
            "...obbbooobbbo..",
            "...obbo..obbbo..",
            "...olbo..olbbo..",
            "...obbo..obbbo..",
            "...obao..obabo..",
            "...obbo..obbbo..",
            "...obdo..obddo..",
            "...oooo..ooooo..",
            "................",
            "................",
            "................"};

    static final String[] BOOTS = {
            "................",
            "................",
            "................",
            "................",
            "................",
            "...oooo..oooo...",
            "...obbo..obbo...",
            "...olbo..olbo...",
            "...obbo..obbo...",
            "...oaao..oaao...",
            "..obbbo.obbbo...",
            ".obbbbo.obbbbo..",
            ".oddddo.oddddo..",
            ".oooooo.oooooo..",
            "................",
            "................"};

    static void armor(File item, String id, Map<Character, Integer> pal, String[] helmet) throws Exception
    {
        Random r = new Random(id.hashCode());
        ImageIO.write(grid(helmet, pal, r), "png", new File(item, id + "_helmet.png"));
        ImageIO.write(grid(CHEST, pal, r), "png", new File(item, id + "_chestplate.png"));
        ImageIO.write(grid(LEGS, pal, r), "png", new File(item, id + "_leggings.png"));
        ImageIO.write(grid(BOOTS, pal, r), "png", new File(item, id + "_boots.png"));
    }

    // ---------- ajudas ----------

    static BufferedImage grid(String[] rows, Map<Character, Integer> pal, Random r)
    {
        if (rows.length != 16)
            throw new IllegalArgumentException("16 linhas: " + rows.length);
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
        {
            if (rows[y].length() != 16)
                throw new IllegalArgumentException("linha " + y + " com " + rows[y].length() + ": " + rows[y]);
            for (int x = 0; x < 16; x++)
            {
                char ch = rows[y].charAt(x);
                if (ch == '.')
                    continue;
                Integer c = pal.get(ch);
                if (c == null)
                    throw new IllegalArgumentException("cor '" + ch + "'");
                int d = ch == 'o' || ch == 'a' || ch == 'x' ? 0 : r.nextInt(9) - 4;
                set(img, x, y, shade(c, d));
            }
        }
        return img;
    }

    static void set(BufferedImage img, int x, int y, int rgb)
    {
        if (x >= 0 && y >= 0 && x < img.getWidth() && y < img.getHeight())
            img.setRGB(x, y, 0xFF000000 | rgb);
    }

    static int shade(int c, int d)
    {
        int r = Math.max(0, Math.min(255, ((c >> 16) & 255) + d));
        int g = Math.max(0, Math.min(255, ((c >> 8) & 255) + d));
        int b = Math.max(0, Math.min(255, (c & 255) + d));
        return (r << 16) | (g << 8) | b;
    }
}

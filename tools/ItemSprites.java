import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * Todos os ícones de item (16x16) no mesmo estilo: silhuetas gordinhas, contorno escuro na cor do próprio material
 * (não preto), luz vindo do alto à esquerda, sombra embaixo à direita e rampas de cor com a matiz deslocada (sombra
 * mais fria, luz mais quente).
 * Cada ícone é uma grade de 16x16: '.' é vazio, letra minúscula é um material sombreado sozinho (a cor do material é o
 * tom do meio), a mesma letra maiúscula é o brilho desse material, e os outros caracteres são cores chapadas (olhos
 * acesos, joias, detalhes escuros). O contorno é posto em volta da silhueta, então os desenhos ficam nas colunas e
 * linhas 1..14.
 * As páginas de magia: o papel (page_paper, cinza, pintado na cor do elemento pelo jogo) é desenhado aqui, e a tinta de
 * cada página (os desenhos de PageIcons, MorePages etc.) ganha a cor de tinta nova e uma sombra; rodar de novo não
 * acumula a sombra.
 * Rode depois das ferramentas antigas que também escrevem ícones (MetalTextures, EssenceItems, RitualTextures,
 * Conjurations, Theater, PageIcons...): este é o dono dos ícones de item.
 * Uso: javac -encoding UTF-8 -d build/tools tools/ItemSprites.java
 *      java -cp build/tools ItemSprites src/main/resources/assets/magick/textures/item
 */
public class ItemSprites
{
    static File dir;

    public static void main(String[] args) throws Exception
    {
        dir = new File(args[0]);
        metals();
        armor();
        elements();
        fragments();
        testItems();
        jewels();
        misc();
        pages();
    }

    // ---------------------------------------------------------------- desenho

    /** Rampa de 5 tons a partir do tom do meio: contorno, sombra, meio, luz, brilho. */
    static int[] ramp(int base)
    {
        float[] hsb = Color.RGBtoHSB(base >> 16 & 255, base >> 8 & 255, base & 255, null);
        float h = hsb[0], s = hsb[1], b = hsb[2];
        boolean gray = s < 0.06f;
        return new int[] {
                hsb(gray ? h : toward(h, 0.70f, 0.05f), gray ? s : Math.min(1, s + 0.18f), Math.max(0.04f, b * 0.34f)),
                hsb(gray ? h : toward(h, 0.70f, 0.025f), gray ? s : Math.min(1, s + 0.08f), b * 0.7f),
                base,
                hsb(gray ? h : toward(h, 0.13f, 0.025f), gray ? s : s * 0.85f, Math.min(1, b * 1.2f + 0.07f)),
                hsb(gray ? h : toward(h, 0.13f, 0.04f), s * 0.45f, Math.min(1, b * 1.35f + 0.3f))};
    }

    static float toward(float h, float target, float amount)
    {
        float d = target - h;
        if (d > 0.5f) d -= 1;
        if (d < -0.5f) d += 1;
        float step = Math.min(Math.abs(d), amount) * Math.signum(d);
        return (h + step + 1) % 1;
    }

    static int hsb(float h, float s, float b)
    {
        return Color.HSBtoRGB(h, s, b) & 0xFFFFFF;
    }

    static int darken(int c, float k)
    {
        return (int) ((c >> 16 & 255) * k) << 16 | (int) ((c >> 8 & 255) * k) << 8 | (int) ((c & 255) * k);
    }

    static Map<Character, Integer> pal(Object... kv)
    {
        Map<Character, Integer> m = new HashMap<>();
        m.put('#', 0x1A1220);
        for (int i = 0; i < kv.length; i += 2)
            m.put((Character) kv[i], (Integer) kv[i + 1]);
        return m;
    }

    static boolean shaded(char c)
    {
        return Character.isLetter(c);
    }

    static char key(char c)
    {
        return Character.toLowerCase(c);
    }

    /** Desenha a grade com a paleta e grava textures/item/<id>.png. */
    static void sprite(String id, Map<Character, Integer> pal, String... rows) throws Exception
    {
        write(id, render(id, pal, rows));
    }

    static BufferedImage render(String id, Map<Character, Integer> pal, String... rows)
    {
        if (rows.length > 16)
            throw new IllegalArgumentException(id + ": " + rows.length + " linhas");
        char[][] g = new char[16][16];
        for (int y = 0; y < 16; y++)
        {
            String r = y < rows.length ? rows[y] : "";
            if (!r.isEmpty() && r.length() != 16)
                throw new IllegalArgumentException(id + ": linha " + y + " tem " + r.length() + " colunas: " + r);
            for (int x = 0; x < 16; x++)
                g[y][x] = x < r.length() ? r.charAt(x) : '.';
        }
        Map<Character, int[]> ramps = new HashMap<>();
        for (char[] row : g)
            for (char c : row)
                if (c != '.' && !ramps.containsKey(key(c)))
                {
                    Integer base = pal.get(key(c));
                    if (base == null)
                        throw new IllegalArgumentException(id + ": sem cor para '" + c + "'");
                    ramps.put(key(c), shaded(c) ? ramp(base) : new int[] {darken(base, 0.4f), base, base, base, base});
                }
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                char c = g[y][x];
                if (c == '.')
                {
                    // Contorno: a cor mais escura do vizinho (de preferência o de baixo, que é o lado da sombra).
                    int[][] around = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
                    for (int[] d : around)
                    {
                        char n = at(g, x + d[0], y + d[1]);
                        if (n != '.')
                        {
                            img.setRGB(x, y, 0xFF000000 | ramps.get(key(n))[0]);
                            break;
                        }
                    }
                    continue;
                }
                int[] r = ramps.get(key(c));
                int tone;
                if (!shaded(c))
                    tone = 2;
                else if (Character.isUpperCase(c))
                    tone = 4;
                else
                {
                    boolean lit = !same(g, c, x, y - 1) || !same(g, c, x - 1, y);
                    boolean dark = !same(g, c, x, y + 1) || !same(g, c, x + 1, y);
                    tone = lit && !dark ? 3 : dark && !lit ? 1 : 2;
                }
                img.setRGB(x, y, 0xFF000000 | r[tone]);
            }
        return img;
    }

    static char at(char[][] g, int x, int y)
    {
        return x < 0 || y < 0 || x > 15 || y > 15 ? '.' : g[y][x];
    }

    static boolean same(char[][] g, char c, int x, int y)
    {
        return key(at(g, x, y)) == key(c);
    }

    static void write(String id, BufferedImage img) throws Exception
    {
        ImageIO.write(img, "png", new File(dir, id + ".png"));
    }

    // ---------------------------------------------------------------- metais

    static final Object[][] METALS = {
            {"ignium", 0xD8500E, 0xFF9A2A}, {"abyssium", 0x1A62AA, 0x3AA6E0}, {"terranite", 0x7E5A2E, 0xB8894A},
            {"fulgurite", 0xC8A80E, 0xFFE63A}, {"glacium", 0x68AED6, 0xB0E6FF}, {"gravium", 0x5622A4, 0x9858EE},
            {"sanguinite", 0x8C101C, 0xD62438}, {"verdium", 0x1C7628, 0x46BE46}, {"solarium", 0xE0841A, 0xFFB648},
            {"zephyrite", 0x4E9A90, 0x9ADCD2}};

    static void metals() throws Exception
    {
        for (Object[] m : METALS)
        {
            int dark = (Integer) m[1], light = (Integer) m[2];
            sprite(m[0] + "_ingot", pal('a', light, 'b', dark, 'c', darken(dark, 0.75f)),
                    "................",
                    "................",
                    "................",
                    "................",
                    "......aaaaaaa...",
                    ".....aAAaaaaac..",
                    "....aaaaaaaacc..",
                    "...bbbbbbbbbcc..",
                    "...bBbbbbbbbcc..",
                    "...bbbbbbbbbc...",
                    "...bbbbbbbbb....",
                    "................");
            sprite("raw_" + m[0], pal('a', light, 'b', dark, 's', 0x6E6A70),
                    "................",
                    "................",
                    "................",
                    ".....aaa........",
                    "....aAaaa.aa....",
                    "...aaaaaaaAaa...",
                    "...aaaaabbaaaa..",
                    "..saaaabbbaaaa..",
                    "..ssaaaaaaaaab..",
                    "..sabbaaaaaabb..",
                    "...abbaaaaabbs..",
                    "....bbbaaabbss..",
                    "......bbbbss....",
                    "................");
        }
    }

    // ---------------------------------------------------------------- armaduras

    static final String[] PLATE = {
            "................",
            "..aaaa....aaaa..",
            ".aAaaab..baaaaa.",
            ".aaaaabbbbaaaaa.",
            ".aaaaaaaaaaaaaa.",
            ".aaa.aaaaaa.aaa.",
            ".aa.aaa11aaa.aa.",
            "....aaaaaaaa....",
            "....aaaaaaaa....",
            "....bbbbbbbb....",
            "....aaaaaaaa....",
            "....aaaaaaaa....",
            ".....aaaaaa.....",
            "................"};
    static final String[] ROBE = {
            "................",
            "..aaaa....aaaa..",
            ".aAaaab..baaaaa.",
            ".aaaaabbbbaaaaa.",
            ".aaaaaaaaaaaaaa.",
            ".aaaaaaaaaaaaaa.",
            ".aa.aaa11aaa.aa.",
            ".aa.aaaaaaaa.aa.",
            "....aaaaaaaa....",
            "....bbbbbbbb....",
            "...aaaaaaaaaa...",
            "...aaaaaaaaaa...",
            "...a.aa.aa.aa...",
            "......a....a....",
            "................"};
    static final String[] LEGS = {
            "................",
            "................",
            "...bbbbbbbbbb...",
            "...aAaaaaaaaa...",
            "...aaaa11aaaa...",
            "...aaaa..aaaa...",
            "...aaaa..aaaa...",
            "...abba..abba...",
            "...aaaa..aaaa...",
            "...aaaa..aaaa...",
            "...aaaa..aaaa...",
            "...aaaa..aaaa...",
            "...bbbb..bbbb...",
            "................"};
    static final String[] BOOTS = {
            "................",
            "................",
            "................",
            "................",
            "...aaa....aaa...",
            "...aAa....aaa...",
            "...bbb....bbb...",
            "...aaa....aaa...",
            "...aaa....aaa...",
            "..aaaa....aaaa..",
            ".aaaaa....aaaaa.",
            ".bbbbb....bbbbb.",
            "................"};

    static void armor() throws Exception
    {
        set("blood_wraith", true, 0x3A2E3A, 0xA01828, 0xFF4A4A,
                "................",
                "......aaaa......",
                "....aaAaaaaa....",
                "...aaaaaaaaaa...",
                "..aaaaaaaaaaaa..",
                "..aaa######aaa..",
                "..aa########aa..",
                "..aa#1####1#aa..",
                "..aa########aa..",
                "..aaa######aaa..",
                "..aaaa####aaaa..",
                "...aaaaaaaaaa...",
                "...bbbbbbbbbb...",
                "....bbbbbbbb....",
                "................");
        set("ember_fiend", false, 0x4A3C42, 0xC8501A, 0xFFB040,
                "................",
                ".c............c.",
                ".cc..........cc.",
                "..cc.aaaaaa.cc..",
                "..ccaaAaaaaacc..",
                "...aaaaaaaaaa...",
                "...aaaaaaaaaa...",
                "...a11111111a...",
                "...aa#aaaa#aa...",
                "...aaaaaaaaaa...",
                "...aa#a##a#aa...",
                "....aaaaaaaa....",
                "....bbbbbbbb....",
                "................");
        set("frostfur", false, 0x9EB0C4, 0xECEBE6, 0x8ADCFF,
                "................",
                ".....bbbbbb.....",
                "...bbBbbbbbbb...",
                "..bbbbbbbbbbbb..",
                "..bbaaaaaaaabb..",
                ".bbbaAaaaaaabbb.",
                ".bba########abb.",
                ".bba#1####1#abb.",
                ".bba########abb.",
                ".bbbaaaaaaaabbb.",
                "..bbbbbbbbbbbb..",
                "..b.bb.bb.bb.b..",
                "................");
        set("raven_mantle", true, 0x2A3650, 0x46628E, 0xB8F0E6,
                "................",
                ".......aa.......",
                ".....aaAaaa.....",
                "....aaaaaaaa....",
                "...aaaaaaaaaa...",
                "..aaa######aaa..",
                "..aa#1####1#aa..",
                "..aa###cc###aa..",
                ".baaa##cc##aaab.",
                ".baaaa#cc#aaaab.",
                "bbaaaaa.c.aaaabb",
                ".b.aaaa..aaaa.b.",
                "...b.aa..aa.b...",
                "................");
        set("rockbone", false, 0x6A5F55, 0xD8CCAA, 0xF0A030,
                "................",
                ".bb..........bb.",
                ".bb..........bb.",
                "..bb.aaaaaa.bb..",
                "...baaAaaaaab...",
                "...aaaaaaaaaa...",
                "...aaaaaaaaaa...",
                "...a##aaaa##a...",
                "...a#1aaaa1#a...",
                "...aaaa##aaaa...",
                "...aa#aaaa#aa...",
                "....a#a##a#a....",
                ".....aaaaaa.....",
                "................");
        set("storm_wanderer", true, 0x26304A, 0xD2B26A, 0xFFE63A,
                "................",
                ".......bb.......",
                "......bBbb......",
                ".....bbbbbb.....",
                "....bbbbbbbb....",
                "....bbbbbbbb....",
                "...aaaaaaaaaa...",
                "...aaaaa1aaaa...",
                ".cccccccccccccc.",
                "..cccccccccccc..",
                "....##1##1##....",
                ".....######.....",
                "................");
        set("sun_paladin", false, 0xE2E0DA, 0xDDAE3E, 0xFFF4A0,
                "................",
                "...b...bb...b...",
                "....b..bb..b....",
                ".....bbbbbb.....",
                "....baaaaaab....",
                "...aaAaaaaaaa...",
                "...aaaaaaaaaa...",
                "...bbbbbbbbbb...",
                "...a###aa###a...",
                "...a#1#aa#1#a...",
                "...aaaaaaaaaa...",
                "...aaa#aa#aaa...",
                "....aa#aa#aa....",
                ".....bbbbbb.....",
                "................");
        set("thornwarden", true, 0x4A6A2A, 0x6A4A2C, 0x9AF060,
                "................",
                "....b......b....",
                ".....b.aa.b.....",
                ".....aaAaaa.....",
                "....aaaaaaaa....",
                "...baaaaaaaab...",
                "..aaa######aaa..",
                "..aa#1####1#aa..",
                ".baa########aab.",
                "..aaa######aaa..",
                "..aaaa####aaaa..",
                "...aaaaaaaaaa...",
                "...c.c.cc.c.c...",
                "................");
        set("tidecrest", false, 0x2A8A86, 0x5AC0B0, 0x6AF0FF,
                "................",
                ".......bb.......",
                "......bBbb......",
                "......bbbb......",
                ".....aabbaa.....",
                "....aaAabbaa....",
                "...aaaaaaaaaa...",
                "...aaaaaaaaaa...",
                "...a##aaaa##a...",
                "...a#1a##a1#a...",
                "...aaaa##aaaa...",
                "..caaaaaaaaaac..",
                "..cc.aaaaaa.cc..",
                "................");
        set("void_knight", false, 0x3A3748, 0x66627E, 0xA860FF,
                "................",
                ".......bb.......",
                ".....aaBaaa.....",
                "....aaaaaaaa....",
                "...aAaaaaaaaa...",
                "...aaaaaaaaaa...",
                "...a11111111a...",
                "...aaaaaaaaaa...",
                "...aa#a##a#aa...",
                "...aa#a##a#aa...",
                "...aaaaaaaaaa...",
                "....aaaaaaaa....",
                "....bbbbbbbb....",
                "................");
    }

    /** Um conjunto: o elmo é próprio de cada um; o peito (placa ou manto), as calças e as botas seguem o molde. */
    static void set(String id, boolean robe, int main, int trim, int glow, String... helmet) throws Exception
    {
        Map<Character, Integer> p = pal('a', main, 'b', trim, '1', glow, 'c', helmetExtra(id));
        sprite(id + "_helmet", p, helmet);
        sprite(id + "_chestplate", p, robe ? ROBE : PLATE);
        sprite(id + "_leggings", p, LEGS);
        sprite(id + "_boots", p, BOOTS);
    }

    static int helmetExtra(String id)
    {
        return switch (id)
        {
            case "ember_fiend" -> 0x6A5A50;
            case "raven_mantle" -> 0x9AA4B8;
            case "storm_wanderer" -> 0xB8964E;
            case "thornwarden" -> 0x6ACC3A;
            case "tidecrest" -> 0xE06A5A;
            default -> 0x808080;
        };
    }

    // ---------------------------------------------------------------- itens de elemento

    static void elements() throws Exception
    {
        sprite("glacial_crystal", pal('a', 0xB0E6FF, 'b', 0x68AED6, 'c', 0x6A7A8A),
                "................",
                "........a.......",
                ".......aAb......",
                ".......aab......",
                "....a..aab......",
                "...aAb.aab..a...",
                "...aab.aab.aAb..",
                "...aab.aab.aab..",
                "...aabaaabbaab..",
                "....aaaaaabbab..",
                "....ccccccccc...",
                "...ccccccccccc..",
                "....ccccccccc...",
                "................");
        sprite("storm_crystal", pal('a', 0xE8C820, 'b', 0x9A7A10, '1', 0xFFFFE0),
                "................",
                ".......aa.......",
                "......aAab......",
                ".....aaaabb.....",
                ".....aa1abb.....",
                "....aaa1aabb....",
                "....aa11aabb....",
                "....aaa11abb....",
                "....aaaa1abb....",
                "....aaa1aabb....",
                ".....aa1abb.....",
                ".....aaaabb.....",
                "......aabb......",
                ".......ab.......",
                "................");
        sprite("sun_shard", pal('a', 0xFFC848, 'b', 0xE0841A, '1', 0xFFF0A0),
                "................",
                ".......1........",
                "...1...aa...1...",
                "......aAab......",
                ".....aaaabb.....",
                "....aaaaabbb....",
                ".1.aaaaaaabbb.1.",
                "....aaaaabbb....",
                ".....aaaabb.....",
                "......aabb......",
                "...1...ab...1...",
                ".......1........",
                "................");
        sprite("stone_heart", pal('a', 0x7E6A54, '1', 0xFFB040),
                "................",
                "................",
                "...aaa....aaa...",
                "..aAaaa..aaaaa..",
                ".aaaaaaaaaaaaaa.",
                ".aaaaaa1aaaaaaa.",
                ".aaaaa1aaaaaaaa.",
                ".aaaaa11aaaaaaa.",
                "..aaaaaa1aaaaa..",
                "...aaaaa1aaaa...",
                "....aaaa11aa....",
                ".....aaaaaa.....",
                "......aaaa......",
                ".......aa.......",
                "................");
        sprite("living_seed", pal('a', 0xA0703A, 'b', 0x6A4422, 'l', 0x6ACC3A, 's', 0x4A8A2A),
                "................",
                ".........ll.....",
                "..ll....lLl.....",
                ".lLll..lll......",
                "..llll.ll.......",
                "....llss........",
                ".......s........",
                ".....aaaaa......",
                "....aAaaaab.....",
                "...aaaaaaabb....",
                "...aaaaaaabb....",
                "...aaaaaaabb....",
                "....aaaaabb.....",
                ".....abbbb......",
                "................");
        sprite("eternal_ember", pal('f', 0xFF7418, 'y', 0xFFD050, 'a', 0x3A2A2A, 'b', 0x22181A, '1', 0xFF8A20),
                "................",
                ".......f........",
                "......ff..f.....",
                ".....fFf.ff.....",
                "....ffyfffff....",
                "....fyyyyyff....",
                ".....fyyyff.....",
                "....aaaaaaaa....",
                "...aAaa1aaaab...",
                "..aaa1aaaa1abb..",
                "..aaaaaa1aaabb..",
                "..aa1aaaaaaabb..",
                "...aaaaa1aabb...",
                "....bbbbbbbb....",
                "................");
        sprite("wind_feather", pal('a', 0xB8F0E6, 'b', 0x76BCB2, 's', 0xF6FFFC),
                "................",
                "...........aa...",
                "..........aAab..",
                ".........aaaab..",
                "........aaaabb..",
                ".......aaaabb...",
                "......aaasbb....",
                ".....aaasbb.....",
                "....aaasbb......",
                "...aaasbb.......",
                "...aasbb........",
                "...asb..........",
                "..s.............",
                ".s..............",
                "................");
        sprite("void_core", pal('a', 0x9858EE, 'b', 0x5622A4, '1', 0xE2CCFF, '#', 0x14081E),
                "................",
                "................",
                ".....aaaaaa.....",
                "...aaAAaaaaab...",
                "..aaAaaaaaaabb..",
                "..aaaa####aabb..",
                ".aaaa######aabb.",
                ".aaa###11###abb.",
                ".aaa###11###abb.",
                ".aaaa######aabb.",
                "..aaaa####aabb..",
                "..aaaaaaaaabbb..",
                "...aaaaaabbbb...",
                ".....bbbbbb.....",
                "................");
        sprite("cursed_bone", pal('a', 0xE8E0C8, 'b', 0xB0A488, '1', 0x9A5AF0),
                "................",
                "...........aa...",
                "..........aAaa..",
                "..........aaaa..",
                ".........aaab...",
                "........aab.....",
                ".......a1b......",
                "......aab.......",
                ".....a1b........",
                "....aab.........",
                "..aaab..........",
                ".aaaa...........",
                ".aaab...........",
                "..ab............",
                "................");
        sprite("aquatic_carapace", pal('a', 0x2A9A8A, 'b', 0x14605A, 'c', 0xE06A5A),
                "................",
                "................",
                "......aaaa......",
                "....aaAaaaaa....",
                "...aaabaabaaa...",
                "..aaaabaabaaaa..",
                "..aabaabaabaaa..",
                ".aaabaabaabaaaa.",
                ".aabaaabaaabaaa.",
                ".aabaaabaaabaaa.",
                "..aaaaabaaaaaa..",
                "...aaaabaaaaa...",
                ".....cccccc.....",
                "......cccc......",
                "................");
    }

    // ---------------------------------------------------------------- fragmentos de patrono

    static void fragments() throws Exception
    {
        Object[][] f = {{"fire", 0xE0601A, 0xFFE070}, {"water", 0x2A70C8, 0x9AE8FF}, {"earth", 0x8A6A3A, 0xF0C060},
                {"lightning", 0xD8B820, 0xFFFFC0}, {"ice", 0x7AC8E8, 0xF0FFFF}, {"gravity", 0x6A3AB8, 0xE0C0FF},
                {"death", 0x4A5A4A, 0x9AFF9A}, {"nature", 0x3A9A3A, 0xD8FF90}, {"light", 0xE0B050, 0xFFFFE0},
                {"air", 0x8AC8DA, 0xF4FFFF}};
        for (Object[] e : f)
        {
            int c = (Integer) e[1];
            sprite(e[0] + "_patron_fragment", pal('a', c, 'b', darken(c, 0.65f), '1', (Integer) e[2]),
                    "................",
                    "........aa......",
                    ".......aAa......",
                    "......aaaab.....",
                    ".....aaaaabb....",
                    "....aaaa1aabb...",
                    "...aaaa111abbb..",
                    "...aaaaa1aabbb..",
                    "..aaaaaaaaabbb..",
                    "..aaaaaaaabbb...",
                    "...aaaaaabbb....",
                    "....aaaabbb.....",
                    ".....aabb.......",
                    "......bb........",
                    "................");
        }
    }

    // ---------------------------------------------------------------- joias

    /** Anel, colar e bracelete de cada elemento: o metal do elemento ("m") com a pedra do elemento ("g"). */
    static void testItems() throws Exception
    {
        sprite("test_hourglass", pal('w', 0x8A5A30, 'g', 0xC8E8F0, 's', 0xF0C850),
                "................",
                "....wWWWWWw.....",
                "....wwwwwww.....",
                ".....gGGGg......",
                ".....gsSsg......",
                "......gsg.......",
                ".......s........",
                ".......s........",
                "......gsg.......",
                ".....gGsGg......",
                ".....gsSsg......",
                ".....gSSsg......",
                "....wWWWWWw.....",
                "....wwwwwww.....",
                "................",
                "................");
        sprite("test_chalice", pal('c', 0xD8A038, 'm', 0x4A7AF0),
                "................",
                "................",
                "...cCCCCCCc.....",
                "...cmMMMmmc.....",
                "...cmMmmmmc.....",
                "....cmmmmc......",
                ".....cmmc.......",
                "......cc........",
                "......Cc........",
                "......Cc........",
                ".....cCcc.......",
                "....cCCccc......",
                "....cccccc......",
                "................",
                "................",
                "................");
    }

    static void jewels() throws Exception
    {
        Object[][] e = {{"ignium", 0xC8742A, 0xFF5A1A}, {"abyssium", 0x3A6AA8, 0x5AD8F0}, {"terranite", 0x9A7A4A, 0x6AC84A},
                {"fulgurite", 0xC8B040, 0x7AE8FF}, {"glacium", 0xA8D0E8, 0x8AF0FF}, {"gravium", 0x5A4A7A, 0xC070FF},
                {"sanguinite", 0x7A2A30, 0xFF3A4A}, {"verdium", 0x5A8A3A, 0xF070C0}, {"solarium", 0xE0B050, 0xFFF4A0},
                {"zephyrite", 0xB8D8D0, 0x6AF0D0}};
        for (Object[] m : e)
        {
            var p = pal('m', (Integer) m[1], 'g', (Integer) m[2]);
            sprite(m[0] + "_ring", p,
                    "................",
                    "................",
                    "......gGg.......",
                    ".....gGGgg......",
                    "......ggg.......",
                    ".....mMMmm......",
                    "....mm...mm.....",
                    "...mM.....mm....",
                    "...mM.....mm....",
                    "...mm.....mm....",
                    "....mm...mm.....",
                    ".....mmmmm......",
                    "................",
                    "................",
                    "................",
                    "................");
            sprite(m[0] + "_necklace", p,
                    "................",
                    "..m.........m...",
                    "..m.........m...",
                    "...m.......m....",
                    "...m.......m....",
                    "....m.....m.....",
                    ".....m...m......",
                    "......mMm.......",
                    ".....mgGgm......",
                    "....mgGGggm.....",
                    "....mggggggm....",
                    ".....mggggm.....",
                    "......mggm......",
                    ".......mm.......",
                    "................",
                    "................");
            sprite(m[0] + "_bracelet", p,
                    "................",
                    "................",
                    "................",
                    "....mMMMMMmm....",
                    "...mMm.gG.mmm...",
                    "..mMm..gg..mmm..",
                    "..mm........mm..",
                    "..mm........mm..",
                    "..mm........mm..",
                    "..mmm..gg..mmm..",
                    "...mmm.gg.mmm...",
                    "....mmmmmmmm....",
                    "................",
                    "................",
                    "................",
                    "................");
        }
    }

    // ---------------------------------------------------------------- outros

    static void misc() throws Exception
    {
        sprite("arcane_compendium", pal('a', 0x5A2E8A, 'g', 0xE0B050, 'p', 0xEEE4CC, '1', 0x9AE8FF),
                "................",
                "................",
                "..aaaaaaaaaaa...",
                "..gAaaaaaaaagp..",
                "..aaaaaaaaaaap..",
                "..aaaaa1aaaaap..",
                "..aaaa111aaaap..",
                "..aaaaa1aaaaap..",
                "..aaaaaaaaaaap..",
                "..aaaaaaaaaaap..",
                "..aaaaaaaaaaap..",
                "..gaaaaaaaaagp..",
                "..aaaaaaaaaaap..",
                "...ppppppppppp..",
                "................");
        sprite("arcane_mirror", pal('g', 0xC99A44, 'm', 0x6A8AC8),
                "................",
                ".....gggggg.....",
                "....gmmmmmmg....",
                "...gmmmmmmmmg...",
                "...gmMmmmmmmg...",
                "..gmmMmmmmmmmg..",
                "..gmmmMmmmmmmg..",
                "..gmmmmMmmmmmg..",
                "..gmmmmmmmmmmg..",
                "...gmmmmmmmmg...",
                "...gmmmmmmmmg...",
                "....gmmmmmmg....",
                ".....gggggg.....",
                ".......gg.......",
                ".....gggggg.....",
                "................");
        // Bússola de Patronos: caixa de ouro, mostrador de ametista com as quatro marcas e o ponteiro de luz.
        sprite("patron_compass", pal('g', 0xE0B050, 'a', 0x7A4AC8, 'd', 0x3A2460, '1', 0xFFF0A0, '2', 0xF070E0),
                "................",
                ".......gg.......",
                ".....gGggg......",
                "....gaaaaag.....",
                "...gaad1daag....",
                "..gaaad1daaag...",
                "..gaaa111aaag...",
                "..g2aa121aa2g...",
                "..gaaad1daaag...",
                "..gaaadddaaag...",
                "...gaaaaaaag....",
                "....gaa2aag.....",
                ".....ggggg......",
                "................",
                "................",
                "................");
        sprite("sacrificial_dagger",pal('b', 0xC8C8D0, 'r', 0x8A1020, 'g', 0xE0B050, 'h', 0xD8CCAA, '1', 0xE0162A),
                "................",
                "............bb..",
                "...........bBb..",
                "..........bbb...",
                ".........brb....",
                "........brb.....",
                ".......brb......",
                "...g..bbb.......",
                "....gbbb........",
                ".....gg.........",
                "....hgg.........",
                "...hh..g........",
                "..hh............",
                ".1h.............",
                "................");
        // Manto de carne viva: tentáculos saindo dos ombros, espinhos de osso, costelas e o coração aceso no peito.
        sprite("crimson_vestige", pal('a', 0xA01828, 't', 0xD8283E, 'h', 0xE8DCC0, '1', 0xFF4A5E, '2', 0xFFD0C8, 'v', 0x5A0818),
                "t..............t",
                ".t............t.",
                ".tt..h....h..tt.",
                "..tt.hh..hh.tt..",
                "...taaaaaaaat...",
                "..aAaaavvaaaaa..",
                ".aaahah11hahaaa.",
                ".aaahah12hahaaa.",
                ".aaaahh11hhaaaa.",
                ".aaahahaahahaaa.",
                ".aaaaahaahaaaaa.",
                ".aaaaaaaaaaaaaa.",
                ".aa.aaaaaaa.aaa.",
                ".a..a.aa.a..a.a.",
                "....t..a...t....",
                "................");
        sprite("crystal_wings", pal('a', 0xE070F0, 'b', 0x8A4AE0, '1', 0xFFE0F0),
                "................",
                "................",
                ".aa..........aa.",
                ".aAa........aaa.",
                ".aaaa......aaaa.",
                "..aaaa....aaaa..",
                "..abaa.11.aaba..",
                "..aaba.11.abaa..",
                "...aab....baa...",
                "...aaa....aaa...",
                "...ab......ba...",
                "....a......a....",
                "................");
        sprite("ember_wings", pal('a', 0xE04A10, 'b', 0x3A1A12, '1', 0xFFD060, '2', 0xFF8A20),
                "................",
                ".1............1.",
                ".b2..........2b.",
                ".bab........bab.",
                "bAaab......baAab",
                "baaaab....baaaab",
                ".baaab.11.baaab.",
                "..baab.11.baab..",
                "..2bab....bab2..",
                "...baa....aab...",
                "...2b......b2...",
                "....1......1....",
                "................",
                "................",
                "................",
                "................");
        sprite("storm_wings", pal('a', 0x2A3A60, 'b', 0x7AD8FF, '1', 0xFFFFFF),
                "................",
                ".b............b.",
                ".ab..........ba.",
                ".aab........baa.",
                "baAab......baAab",
                "baaab......baaab",
                ".bAab..11..baAb.",
                "..baab.11.baab..",
                "...bab....bab...",
                "...1ab....ba1...",
                "....b......b....",
                "................",
                "................",
                "................",
                "................",
                "................");
        sprite("titan_gauntlets", pal('a', 0x7A6C5A, 'b', 0x4A4038, '1', 0xF0B050),
                "................",
                "................",
                "..bbb......bbb..",
                "..aAa......aAa..",
                "..a1a......a1a..",
                "..aaa......aaa..",
                ".aaaaa....aaaaa.",
                ".aA1aa....aa1Aa.",
                ".aaaaa....aaaaa.",
                ".abab......baba.",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................");
        sprite("frost_gauntlets", pal('a', 0x5A9AC8, 'b', 0xC8F4FF, '1', 0xFFFFFF),
                "................",
                "..b..........b..",
                ".b.aa......aa.b.",
                "..aAa......aAa..",
                ".baaa......aaab.",
                "..a1a......a1a..",
                ".baaa......aaab.",
                ".aaaaa....aaaaa.",
                ".aAaaa....aaaAa.",
                ".b.b.b....b.b.b.",
                "................",
                "................",
                "................",
                "................",
                "................",
                "................");
        sprite("shadow_cape", pal('a', 0x1A1424, 'b', 0x2A2238, '1', 0x9A5AF0, '2', 0xC890FF),
                "................",
                "....bbbbbbbb....",
                "...bbb.22.bbb...",
                "...aAa....aAa...",
                "...aaaa..aaaa...",
                "..aaa1aaaa1aaa..",
                "..aaaaaaaaaaaa..",
                "..aaAaaa1aaaaa..",
                ".aaaaaaaaaaaaaa.",
                ".aaa1aaaaaa1aaa.",
                ".a.aaa.aa.aaa.a.",
                ".1..a..1...a..1.",
                "................",
                "................",
                "................",
                "................");
        sprite("gale_cape", pal('a', 0xD0E8F8, 'b', 0x4A8AC8, '1', 0xFFFFFF, 'c', 0x9ACAE8),
                "................",
                "....bbbbbbbb....",
                "...bbb.11.bbbb..",
                "...aAa....aAabb.",
                "...aaaa..aaaa.b.",
                "..aaacaaaacaaa..",
                "..aAaaaaaaaaaa..",
                "..aaacaaaacaaa..",
                ".aaaaaaaaaaaaaa.",
                ".aaacaaaaaacaaa.",
                ".1a1a1a11a1a1a1.",
                "................",
                "................",
                "................",
                "................",
                "................");
        sprite("velmorath_mask", pal('a', 0x5A2A8A, 'b', 0x8A1A2A, 'c', 0xE8E2EE, 'g', 0xE0B050, '1', 0xFFE08A, '2', 0x9A5AF0),
                "................",
                ".1............1.",
                ".aa..........cc.",
                "..aa...11...cc..",
                "...aa..bb..cc...",
                "...aaa.bb.ccc...",
                "....aaabbbccc...",
                "....aaabbbcc....",
                "...gggggggggg...",
                "...g2gg2gg2gg...",
                "...gggggggggg...",
                "................");
        // Máscara de obsidiana com coroa de espinhos, olhos fundos acesos, a rachadura violeta e o capuz atrás.
        sprite("void_mask", pal('a', 0x2A2438, 'b', 0x5A4E7E, 's', 0x16121E, '1', 0xF0DCFF, '2', 0xA060F8, '#', 0x050308),
                "................",
                ".......22.......",
                "...2...bb...2...",
                "...b..bBbb..b...",
                "..sbbbbbbbbbbs..",
                ".ssaAaaaaaaaass.",
                ".sabbbbaabbbbas.",
                ".sa###abba###as.",
                ".sa#1#abba#1#2s.",
                ".saa##abba##2as.",
                "..saaaabbaa2as..",
                "..saa######aas..",
                "...saaaaaaaas...",
                "....ssaaaass....",
                ".....ssssss.....",
                "................");
        sprite("theater_ticket", pal('a', 0xC0182C, 'g', 0xE0B050, '1', 0xFFE070, '#', 0x5A0A14),
                "................",
                "................",
                "................",
                ".aaaaaaaaaaaaaa.",
                ".aAaaaa#aaaaaaa.",
                "..aggaaaaaa1aa..",
                "..aggaa#aa111a..",
                "..aggaaaaaa1aa..",
                ".aaaaaa#aaaaaaa.",
                ".aaaaaaaaaaaaaa.",
                "................");
    }

    // ---------------------------------------------------------------- páginas

    static final int INK = 0x2A1820, SHADOW = 0x48000000;

    static void pages() throws Exception
    {
        // O papel é cinza: o jogo o multiplica pela cor do elemento. Canto dobrado no alto à direita.
        sprite("page_paper", pal('p', 0xE8E8E8, 'f', 0xB4B4B4),
                "................",
                "..pPpppppppf....",
                "..ppppppppppf...",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "..pppppppppppp..",
                "...pppp.pppppp..",
                "................");
        File[] files = dir.listFiles((d, n) -> n.endsWith("_page.png"));
        for (File file : files)
        {
            BufferedImage src = ImageIO.read(file);
            if (src.getWidth() != 16)
                continue;
            BufferedImage out = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            boolean[][] ink = new boolean[16][16];
            for (int y = 0; y < 16; y++)
                for (int x = 0; x < 16; x++)
                    ink[y][x] = (src.getRGB(x, y) >>> 24) == 255;
            for (int y = 0; y < 16; y++)
                for (int x = 0; x < 16; x++)
                {
                    if (ink[y][x])
                    {
                        // A borda de cima/esquerda do traço um pouco mais clara: tinta molhada.
                        boolean edge = y > 0 && !ink[y - 1][x] && x > 0 && !ink[y][x - 1];
                        out.setRGB(x, y, 0xFF000000 | (edge ? 0x4A2C38 : INK));
                    }
                    else if (x > 0 && y > 0 && ink[y - 1][x - 1] && x <= 13 && y <= 14)
                        out.setRGB(x, y, SHADOW);
                }
            ImageIO.write(out, "png", file);
        }
    }

}

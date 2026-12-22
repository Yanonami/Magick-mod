import java.io.File;

/**
 * Velmorath, Aquele Atrás do Véu (o chefe do ovo do dragão), e a fenda de olhos por onde ele sai. Usa o MobKit e as
 * ajudas de tools/Weapons.java. É desenhado com mais pixels por bloco que as outras criaturas (o jogo o reduz).
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Weapons.java tools/Boss.java
 *   java -cp build/tools Boss src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias]
 */
public class Boss extends Weapons
{
    static final int INK = 0x100E18, BLACK = 0x1A1722, GOLD_C = 0xC99A44, GOLD_L = 0xF0D080, VIOLET_L = 0x8A5CFF,
            IVORY = 0xE8D6B8, IVORY_D = 0xA88A66, SUN = 0xFF9A20, SUN_L = 0xFFE890, SUN_D = 0xD8400C,
            VOID = 0x130D1C, PLUM = 0x221734, PLUM_L = 0x3E2C5E, STEEL = 0x6E6884;

    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]), prev = args.length > 2 ? new File(args[2]) : null;
        m = new Model("velmorath", "Velmorath", 512, 512);
        serial = 0;
        velmorath(m.part("all", null, 0, 0, 0));
        build(m, textures, java, prev);
        m = new Model("velmorath_rift", "VelmorathRift", 512, 512);
        serial = 0;
        rift(m.part("all", null, 0, 0, 0));
        build(m, textures, java, prev);
    }

    // ---------- pinturas ----------

    static final Painter GILT = (f, x, y, w, h) -> noise(f == Face.TOP || y == 0 ? GOLD_L : y == h - 1 ? 0x8A5E24 : GOLD_C, 6);
    /** Metal escuro e gasto (fivelas, joelheiras, garras). */
    static final Painter IRON = (f, x, y, w, h) -> noise(f == Face.TOP || y == 0 ? 0x9C96B0 : y == h - 1 ? 0x3A3648 : STEEL, 7);
    /** Couro das luvas, mais claro nas juntas. */
    static final Painter GLOVE = (f, x, y, w, h) -> noise(y == 0 ? 0x6C5F88 : y == h - 1 && h > 3 ? STEEL : 0x372B4C, 4);

    /** Pano pesado, roxo quase preto, com dobras; "frayed" rasga a barra em tiras. */
    static Painter cloth(int seed, boolean frayed)
    {
        return (f, x, y, w, h) -> {
            if (frayed && f != Face.TOP && y >= h - 1 - Math.floorMod(x * 5 + seed * 3, 7)) return CLEAR;
            if (f == Face.TOP || f == Face.BOTTOM) return noise(VOID, 2);
            double fold = 0.5 + 0.5 * Math.sin(x * 1.25 + seed * 1.7 + y * 0.09);
            return noise(mix(f == Face.BACK ? VOID : mix(VOID, PLUM, 0.5), PLUM_L, fold * fold * 0.8), 4);
        };
    }

    /** Pele de bicho na borda do manto. */
    static Painter fur(int seed)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM || y >= h - 1 - Math.floorMod(x * 3 + seed * 5, 3)) return CLEAR;
            return noise(mix(0x2A2036, 0x8C7E9C, Math.floorMod(x * 7 + y * 3 + seed, 5) / 5.0), 10);
        };
    }

    /** Couraça: placas de couro sobrepostas; "buckles" põe a fileira de fivelas no meio e as correias cruzadas. */
    static Painter plate(int seed, boolean buckles)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.TOP || f == Face.BOTTOM) return noise(VOID, 3);
            int band = Math.floorMod(y + seed, 5);
            if (buckles && f == Face.FRONT)
            {
                int c = Math.abs(2 * x - (w - 1)) / 2;
                if (c <= 1 && band >= 1 && band <= 3) return band == 2 && c == 0 ? VOID : noise(STEEL, 10);
                if (Math.abs(c - y * 0.7 - 1) < 0.8) return noise(0x4A3A5E, 5);
            }
            if (y == h / 2 && Math.floorMod(x + seed, 6) == 2) return noise(STEEL, 8);
            return noise(band == 0 ? PLUM_L : band == 4 ? VOID : mix(PLUM, BLACK, band / 4.0), 4);
        };
    }

    // ---------- a máscara de teatro ----------

    /** Metades de 9 x 18, do meio do rosto (esquerda) para fora: '#' é a máscara, 'o' o traço e '.' o vazio. */
    static final String[] HAPPY = {
            ".......##",
            "....#####",
            "#########",
            "#########",
            "#########",
            "###oooo##",
            "##oo##oo#",
            "##o####o#",
            "#########",
            "#########",
            "######oo#",
            "###ooooo#",
            "ooooooo##",
            "ooooo###.",
            "#######..",
            "######...",
            "####.....",
            "##......."}, SAD = {
            ".......##",
            "....#####",
            "#########",
            "#########",
            "##oo#####",
            "###ooo###",
            "####oooo#",
            "######oo#",
            "#########",
            "#########",
            "#########",
            "ooo######",
            "#oooo####",
            "###ooo##.",
            "#####oo..",
            "######...",
            "####.....",
            "##......."};

    /** Uma metade: s = -1 é a triste (preta, traço branco aceso), 1 é a feliz (branca, traço preto). */
    static Painter theater(int s)
    {
        String[] art = s < 0 ? SAD : HAPPY;
        return (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK) return CLEAR;
            int k = (f == Face.FRONT) == (s > 0) ? x : w - 1 - x;
            char c = art[y].charAt(k);
            if (c == '.') return CLEAR;
            if (f == Face.BACK) return noise(0x2A2234, 4);
            if (c == 'o') return s < 0 ? glow(0xF4EEFF) : 0x0C0A12;
            boolean rim = y == 0 || y == h - 1 || k == w - 1 || art[y - 1].charAt(k) == '.' || art[y + 1].charAt(k) == '.' || art[y].charAt(k + 1) == '.';
            return noise(rim ? (s < 0 ? 0x4A3A6A : 0x5C5068) : s < 0 ? 0x14101C : 0x9A92A6, 3) | (s > 0 && !rim ? glow(0) : 0);
        };
    }

    /** Pele de marfim rachada, com luz de sol nas rachaduras. */
    static final Painter SAINT = (f, x, y, w, h) -> {
        if (Math.floorMod(x * 3 + y * 2 + (y / 5) * x, 11) == 0 && y > 0) return glow(noise(SUN, 10));
        return noise(x == 0 ? IVORY_D : y == h - 1 ? 0xC4AA84 : IVORY, 5);
    };

    /** Escama escura do peixe-abissal, com a gengiva por dentro. */
    static Painter jaw(Face inside)
    {
        return (f, x, y, w, h) -> {
            if (f == inside)
            {
                double r = Math.hypot((x - w / 2.0 + 0.5) / w, (y - h / 2.0 + 0.5) / h);
                return noise(r < 0.3 ? 0x2A0A12 : 0x6A1C2A, 10);
            }
            if (Math.floorMod(x * 5 + y * 3, 43) == 0) return glow(VIOLET_L);
            return noise((x / 2 + y) % 3 == 0 ? 0x3E384C : 0x24202E, 5);
        };
    }

    static final Painter TOOTH = (f, x, y, w, h) -> noise(mix(0xFFF6E0, 0x9A7C58, y / (double) Math.max(1, h - 1)), 5);

    /** Uma letra de fogo num pedaço da faixa de runas. */
    static Painter rune(int n)
    {
        int[] glyphs = {0x4E4E4, 0xE4A4A, 0x4AEA4, 0xA4E44, 0xEA8AE, 0x46C46, 0x4A4AE, 0xE848E};
        int g = glyphs[n % glyphs.length];
        return (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK) return glow(SUN_D);
            if (y == 0 || y == h - 1) return glow(noise(SUN, 12));
            int gx = x - (w - 4) / 2, gy = y - 1;
            if (gx >= 0 && gx < 4 && gy >= 0 && gy < 5 && (g >> (19 - gy * 4 - gx) & 1) == 1) return glow(SUN_L);
            return noise(0x2A0C08, 4);
        };
    }

    // ---------- o chefe ----------

    static void velmorath(Part all)
    {
        Part hips = named("hips", all, 0, -22, 0, 0, 0, 0);
        hips.box(-7, 0, -4, 14, 5, 8, 0f, plate(0, false));
        hips.box(-7, -1, -4, 14, 2, 8, 0.4f, (f, x, y, w, h) -> noise(0x3A2C4C, 5));
        hips.box(-2, -1.5f, -4.8f, 4, 3, 1, 0f, (f, x, y, w, h) -> edge(x, y, w, h) ? noise(STEEL, 8) : VOID);
        hips.box(-3, 5, -3, 6, 3, 6, 0f, cloth(1, false));
        // Pernas compridas de boneca, em pano enrolado e placas de couro.
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Part thigh = named("thigh_" + n, hips, s * 5, 1, 0, 0, 0, 0);
            thigh.box(-3.5f, 0, -3.5f, 7, 12, 7, 0.2f, plate(s + 1, false));
            thigh.box(-3, 11, -3, 6, 11, 6, 0f, cloth(s + 2, false));
            Part shin = named("shin_" + n, thigh, 0, 22, 0, 0, 0, 0);
            shin.box(-2.5f, -2, -4, 5, 5, 2, 0f, IRON);
            shin.box(-3, 0, -3, 6, 13, 6, 0f, plate(s + 3, false));
            shin.box(-2.5f, 12, -2.5f, 5, 8, 5, 0f, plate(s + 2, false));
            rod(shin, 12.5f, 6, 1, 6, 0f, IRON);
            Part foot = named("foot_" + n, shin, 0, 20, 0, 0, 0, 0);
            foot.box(-2.5f, 0, -4, 5, 3, 7, 0f, plate(1, false));
            foot.box(-1.5f, 1, -8, 3, 2, 4, 0f, IRON);
        }
        Part torso = named("torso", hips, 0, 0, 0, 0, 0, 0);
        up(torso, 10, 9, 7, 0f, plate(0, true));
        torso.box(-6.5f, -18, -4.5f, 13, 9, 9, 0f, plate(1, true));
        torso.box(-8, -26, -5, 16, 9, 10, 0f, plate(2, true));
        rod(torso, -35, 5, 10, 5, 0f, cloth(0, false));
        mantle(torso);

        jaws(torso);
        lure(torso);
        head(torso);

        // A capa: seis tiras largas e esfarrapadas nas costas.
        for (int i = 0; i < 6; i++)
        {
            double k = i - 2.5;
            Part r = named("rag" + i, torso, k * 3, -25, 6 - Math.abs(k) * 0.5, 11, -k * 7, -k * 3);
            r.box(-3.5f, 0, -0.5f, 7, 24, 1, (i % 2) * 0.1f, cloth(i, false));
            named("tail" + i, r, 0, 23.6, 0, 6, 0, 0).box(-3.5f, 0, -0.5f, 7, 20 + i * 5 % 7, 1, (i % 2) * 0.1f, cloth(i, true));
        }
        arm(torso, "r", -1);
        arm(torso, "l", 1);
        // Dois braços de santo, que só aparecem quando o véu cai.
        for (int i = 0; i < 2; i++)
        {
            int s = i % 2 == 0 ? -1 : 1;
            Part a = named("xarm" + i, torso, s * 6, -20, 4, 0, 0, s * -118);
            rod(a, 0, 3, 20, 3, 0f, SAINT);
            at(a, 0, 0, 0, 0, 0, 0).box(-2, -2, -2, 4, 5, 4, 0f, SAINT);
            Part b = named("xfore" + i, a, 0, 19.5, 0, -30, 0, s * -20);
            b.box(-1.5f, 0, -1.5f, 3, 19, 3, -0.2f, SAINT);
            rod(b, 15, 4, 2, 4, 0f, GILT);
            Part h = named("xhand" + i, b, 0, 18.5, 0, -20, 0, 0);
            h.box(-2.5f, 0, -1, 5, 5, 2, 0f, SAINT);
            for (int k = 0; k < 4; k++)
            {
                Part g = at(h, -2 + k * 1.33, 4.6, 0, -14 - k * 3, 0, (1.5 - k) * 9);
                g.box(-0.5f, 0, -0.5f, 1, 5, 1, 0f, SAINT);
                at(g, 0, 4.7, 0, -22, 0, 0).box(-0.5f, 0, -0.5f, 1, 5, 1, -0.1f, SAINT);
            }
            at(h, s * -2.4, 1.5, 0, -10, 0, s * 48).box(-0.5f, 0, -0.5f, 1, 6, 1, 0f, SAINT);
        }
        // Faixas de runas em volta das pernas.
        for (int r = 0; r < 2; r++)
        {
            Part ring = named("runes" + r, all, 0, r == 0 ? 6 : 17, 0, r == 0 ? 7 : -5, 0, r == 0 ? -5 : 4);
            double radius = r == 0 ? 22 : 31;
            int n = r == 0 ? 18 : 25;
            // A faixa de fora é aberta, como uma serpente.
            for (int i = 0; i < (r == 0 ? n : n - 6); i++)
            {
                double a = 360.0 * i / n;
                at(ring, -Math.sin(rad(a)) * radius, 0, -Math.cos(rad(a)) * radius, 0, a, 0).box(-4, -3.5f, -0.5f, 8, 7, 1, -0.25f, RUNES[i % 8]);
            }
        }
    }

    static final Painter[] RUNES = {rune(0), rune(1), rune(2), rune(3), rune(4), rune(5), rune(6), rune(7)};

    /** O manto: duas voltas de pano no pescoço, pele na borda e uma ponta caindo em diagonal no peito. */
    static void mantle(Part torso)
    {
        Part c = named("mantle", torso, 0, -26, 0, 0, 0, 0);
        for (int i = 0; i < 8; i++)
        {
            double a = 45 * i, x = -Math.sin(rad(a)), z = -Math.cos(rad(a));
            at(c, x * 5.6, 0, z * 5.6, 10, a, i % 2 * 5 - 2).box(-3.5f, -3, -1, 7, 5, 2, (i % 2) * 0.1f, cloth(i, false));
            at(c, x * 7.4, 2.4, z * 7, 16, a, 3 - i % 2 * 6).box(-4, -2, -1.2f, 8, 5, 2, (i % 2) * 0.1f, cloth(i + 3, false));
            at(c, x * 8.2, 4, z * 7.8, -14, a, 0).box(-4, 0, -1, 8, 4, 2, (i % 2) * 0.1f, fur(i));
        }
        int[] fall = {18, 15, 11, 8, 5};
        for (int i = 0; i < 5; i++)
        {
            Part p = named("drape" + i, c, -6.4 + i * 3.2, 4, -7.4 + Math.abs(i - 2) * 0.5, -5, (2 - i) * 7, 0);
            p.box(-2.2f, 0, -0.5f, 4, fall[i], 1, (i % 2) * 0.1f, cloth(i + 2, false));
            p.box(-2.2f, fall[i] - 1, -0.9f, 4, 4, 1, 0.1f, fur(i + 1));
        }
    }

    static void arm(Part torso, String n, int s)
    {
        Part a = named("arm_" + n, torso, s * 9.6, -23, 0, 0, 0, s * -9);
        // Manga de couro com cintas.
        a.box(-2.5f, -2.5f, -2.5f, 5, 6, 5, 0f, plate(0, false));
        rod(a, 3, 6, 1, 6, 0f, IRON);
        rod(a, 4, 5, 11, 5, 0f, cloth(s + 4, false));
        rod(a, 9, 6, 2, 6, -0.2f, plate(4, false));
        Part b = named("fore_" + n, a, 0, 14.5, 0, -12, 0, 0);
        // Manopla de placas, com um espinho no cotovelo.
        rod(b, 0, 5, 12, 5, -0.1f, plate(1, false));
        for (int k = 0; k < 3; k++)
            rod(b, 3 + k * 3, 6 + k % 2, 2, 6 + k % 2, 0f, plate(k + 4, false));
        up(at(b, 0, 1, 2.5, -120, 0, 0), 2, 5, 2, -0.2f, IRON);
        Part h = named("hand_" + n, b, 0, 12, 0, 0, 0, 0);
        h.box(-2.5f, 0, -1, 5, 5, 2, 0f, GLOVE);
        for (int k = 0; k < 4; k++)
        {
            int len = k == 1 || k == 2 ? 5 : 4;
            Part g = named("finger_" + n + k, h, -1.95 + k * 1.3, 4.7, 0, -5, 0, (1.5 - k) * 4);
            g.box(-0.5f, 0, -0.5f, 1, len, 1, 0.08f, GLOVE);
            named("tip_" + n + k, g, 0, len, 0, -7, 0, 0).box(-0.5f, 0, -0.5f, 1, 5, 1, 0f, GLOVE);
        }
        named("thumb_" + n, h, s * -2.4, 1.2, 0, -10, 0, s * 38).box(-0.5f, 0, -0.5f, 1, 6, 1, 0.1f, GLOVE);
    }

    static void head(Part torso)
    {
        Part head = named("head", torso, 0, -34, -1, 0, 0, 0);
        // Atrás da máscara não há crânio: um oco negro com um sol dentro.
        Painter hollow = (f, x, y, w, h) -> f == Face.FRONT ? 0x050308 : noise(BLACK, 3);
        head.box(-6, -12, -2, 12, 12, 8, 0f, hollow);
        head.box(-5, -13, -1, 10, 14, 8, -0.2f, hollow);
        Part sun = named("sun", head, 0, -6.5, -3, 0, 0, 0);
        sun.box(-3, -3, -1, 6, 6, 2, 0f, (f, x, y, w, h) -> edge(x, y, w, h) ? glow(SUN) : glow(SUN_L));
        at(sun, 0, 0, 0.1, 0, 0, 45).box(-3, -3, -1, 6, 6, 2, 0f, (f, x, y, w, h) -> glow(edge(x, y, w, h) ? SUN : SUN_L));
        for (int i = 0; i < 12; i++)
        {
            Part p = named("flame" + i, sun, Math.sin(rad(30 * i)) * 3, -Math.cos(rad(30 * i)) * 3, 0.4, 0, 0, 30 * i);
            up(p, 3, i % 2 == 0 ? 8 : 6, 1, 0f, (f, x, y, w, h) -> y < h / 2 && x != 1 ? CLEAR : glow(noise(y < 2 ? SUN_D : y < h - 3 ? SUN : SUN_L, 10)));
        }
        // A máscara de teatro, em duas metades que abrem como portas: a triste e a feliz.
        for (int s : new int[] {-1, 1})
        {
            Part half = named(s < 0 ? "mask_r" : "mask_l", head, s * 8.6, -5, -3.6, 0, 0, 0);
            Part tilt = at(half, 0, s < 0 ? 0.6 : 0, 0, 0, 0, s * 5);
            float x0 = s < 0 ? -0.4f : -8.6f;
            tilt.box(x0, -9.5f, s < 0 ? -2 : -2.4f, 9, 18, 1, 0f, theater(s));
            // A mesma forma mais atrás dá espessura à porcelana.
            tilt.box(x0, -9.5f, s < 0 ? -1.2f : -1.6f, 9, 18, 1, 0.12f, (f, x, y, w, h) -> theater(s).paint(Face.BACK, f == Face.FRONT ? w - 1 - x : x, y, w, h) == CLEAR || f != Face.FRONT && f != Face.BACK ? CLEAR : noise(s < 0 ? 0x2A2040 : 0x8C8498, 4));
        }
        hat(head);
        // Auréola de ouro, com raios desiguais.
        Part halo = named("halo", head, 0, -9, 9, 0, 0, 0);
        ring(halo, 0, 0, 19, 32, 4, 2, 1, 0f, (f, x, y, w, h) -> glow(noise(y == 0 ? SUN_L : GOLD_C, 8)));
        ring(halo, 0, 0, 15.5, 26, 4, 1, 1, -0.1f, GILT);
        for (int i = 0; i < 24; i++)
        {
            int len = i % 6 == 0 ? 11 : i % 2 == 0 ? 7 : 4;
            up(at(halo, Math.sin(rad(15 * i)) * 19.5, -Math.cos(rad(15 * i)) * 19.5, 0, 0, 0, 15 * i), i % 6 == 0 ? 2 : 1, len, 1, 0f,
                    glowing(0xFFF6C8, SUN_L, GOLD_C, 0xA87830));
        }
    }

    /** Chapéu de bobo da corte: faixa de couro em pontas e quatro chifres moles de feltro, com friso de ouro e guizos. */
    static void hat(Part head)
    {
        Part hat = named("hat", head, 0, -15.5, 1.4, 0, 0, 0);
        hat.box(-6.5f, -5, -5.5f, 13, 6, 11, 0f, cloth(2, false));
        hat.box(-7, -3, -6, 14, 5, 12, 0.2f, (f, x, y, w, h) -> f == Face.TOP || f == Face.BOTTOM ? CLEAR
                : y < Math.abs(Math.floorMod(x, 7) - 3) ? CLEAR : y == h - 1 || y == Math.abs(Math.floorMod(x, 7) - 3) ? noise(GOLD_C, 8) : noise(0x7A5A3C, 7));
        Painter bell = (f, x, y, w, h) -> y == h / 2 ? noise(0x7A5418, 5) : noise(y == 0 ? GOLD_L : GOLD_C, 8);
        double[][] horns = {{-3.6, -2.2, -26, 8, -33}, {3.6, -2.2, 26, 8, 33}, {-2.4, 2.6, -8, -16, -26}, {2.4, 2.6, 8, -16, 26}};
        int[] width = {7, 6, 4, 3}, len = {7, 7, 6, 5};
        for (int i = 0; i < 4; i++)
        {
            double[] n = horns[i];
            Part p = named("horn" + i + "_0", hat, n[0], -3.4, n[1], n[3], 0, n[2]);
            for (int j = 0; j < 4; j++)
            {
                if (j > 0)
                    p = named("horn" + i + "_" + j, p, 0, -len[j - 1] + 0.8, 0, 0, 0, n[4]);
                int w = width[j];
                up(p, w, len[j], w - 1, 0f, (f, x, y, ww, h) -> f == Face.FRONT && x == ww / 2 ? noise(GOLD_C, 10) : noise(x == 0 ? VOID : mix(PLUM, BLACK, 0.4), 4));
            }
            named("bell" + i, p, 0, -4.6, 0, 0, 0, 0).box(-1.5f, -3, -1.5f, 3, 3, 3, 0f, bell);
        }
    }

    /** As ombreiras: uma cabeça de peixe-abissal em cada ombro, viradas um pouco para fora. */
    static void jaws(Part torso)
    {
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Part base = at(torso, s * 11.5, -25.5, 4, 0, s * -24, s * 10);
            Part up = named("jaw_up_" + n, base, 0, 0, 0, -8, 0, 0);
            up.box(-5, -5, -11, 10, 5, 12, 0f, jaw(Face.BOTTOM));
            up.box(-4, -4, -14, 8, 4, 4, 0f, jaw(Face.BOTTOM));
            up.box(-3.5f, -6.5f, -8, 7, 2, 8, 0f, jaw(Face.BACK));
            for (int i = 0; i < 3; i++)
                up(at(up, 0, -6, -6 + i * 3, 30, 0, 0), 1, 4, 1, 0f, TOOTH);
            Part low = named("jaw_low_" + n, base, 0, 0, 0, 12, 0, 0);
            low.box(-4.5f, 0, -11, 9, 3, 12, 0f, jaw(Face.TOP));
            low.box(-3.5f, 0, -14.5f, 7, 2, 4, 0f, jaw(Face.TOP));
            // Dentes compridos e tortos: os da frente são os maiores.
            for (int i = 0; i < 5; i++)
            {
                double x = -3.2 + i * 1.6;
                at(up, x, -0.5, -13.3, -8, 0, x * 2).box(-0.5f, 0, -0.5f, 1, i % 2 == 0 ? 6 : 4, 1, 0f, TOOTH);
                up(at(low, x * 0.9, 0.5, -13.8, 10, 0, x * -2), 1, i % 2 == 1 ? 6 : 4, 1, 0f, TOOTH);
            }
            for (int k : new int[] {-1, 1})
                for (int i = 0; i < 3; i++)
                {
                    at(up, k * 4.5, -0.5, -10 + i * 3, 0, 0, k * -8).box(-0.5f, 0, -0.5f, 1, 5 - i, 1, 0f, TOOTH);
                    up(at(low, k * 4, 0.5, -8.5 + i * 3, 0, 0, k * 10), 1, 5 - i, 1, 0f, TOOTH);
                }
        }
    }

    /** A isca: uma haste espinhosa que passa por cima da cabeça e segura uma lanterna com alguém dentro. */
    static void lure(Part torso)
    {
        Part p = named("lure0", torso, 0, -20, 5, 0, 0, 0);
        Painter stalk = (f, x, y, w, h) -> noise(y % 3 == 0 ? 0x4A4258 : 0x2A2634, 5);
        int[] bend = {24, -2, 14, 24, 30, 32, 30, 24};
        for (int i = 0; i < 9; i++)
        {
            if (i > 0)
                p = named("lure" + i, p, 0, -8.7, 0, bend[i - 1] * (i == 1 ? 0.2 : 1), 0, 0);
            int w = i < 3 ? 3 : 2;
            up(p, w, 9, w, i * -0.03f, stalk);
            if (i % 2 == 1)
                up(at(p, 0, -5, 0.6, -60, 0, 0), 1, 4, 1, -0.1f, TOOTH);
        }
        Part l = named("lantern", p, 0, -8.6, 0, 0, 0, 0);
        l.box(-0.5f, 0, -0.5f, 1, 3, 1, 0f, GILT);
        l.box(-2.5f, 3, -2.5f, 5, 1, 5, 0f, GILT);
        l.box(-3.5f, 4, -3.5f, 7, 2, 7, 0f, GILT);
        for (int sx : new int[] {-1, 1})
            for (int sz : new int[] {-1, 1})
                l.box(sx * 3 - 0.5f, 6, sz * 3 - 0.5f, 1, 10, 1, 0f, GILT);
        l.box(-3, 6, -3, 6, 10, 6, 0f, (f, x, y, w, h) -> f == Face.TOP || f == Face.BOTTOM || (x + y) % 3 != 0 ? CLEAR : glow(0xFFC860));
        l.box(-3.5f, 16, -3.5f, 7, 1, 7, 0f, GILT);
        l.box(-1.5f, 17, -1.5f, 3, 2, 3, 0f, GILT);
        // A figurinha presa.
        l.box(-1, 10, -1, 2, 6, 2, 0f, (f, x, y, w, h) -> glow(0xFFF6D8));
        l.box(-1, 7.6f, -1, 2, 2, 2, 0.2f, (f, x, y, w, h) -> glow(0xFFFFFF));
    }

    // ---------- a fenda no céu ----------

    /** Os olhos da fenda: centro x, y, meia largura, meia altura e inclinação (em pixels do painel de 120 x 230). */
    static final double[][] EYES = {{88, 24, 15, 10, -34}, {104, 58, 9, 13, -20}, {74, 62, 19, 14, -14}, {44, 86, 22, 17, -26}, {85, 104, 15, 15, 24},
            {55, 124, 20, 12, -28}, {22, 128, 11, 15, 14}, {40, 156, 20, 14, -22}, {70, 164, 15, 13, 30}, {24, 184, 13, 11, -30}, {46, 197, 15, 9, -18}};

    static void rift(Part all)
    {
        // Contorno: uma chama de carne inclinada, com pontas nas bordas.
        Painter flesh = (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK) return CLEAR;
            if (f == Face.BACK) x = w - 1 - x;
            double t = y / (double) h, mid = 100 - 78 * t + 9 * Math.sin(t * 9), half = 34 * Math.pow(Math.sin(Math.PI * Math.min(1, t * 0.94 + 0.03)), 0.6);
            double jag = 4 * Math.abs(Math.sin(y * 0.42)) + 3 * Math.abs(Math.sin(y * 0.17 + 1));
            double d = half - jag - Math.abs(x - mid);
            if (d < 0) return CLEAR;
            if (d < 2.5) return 0x060408;
            // Tendões brancos passando entre os olhos.
            double near = 9;
            for (double[] e : EYES)
                near = Math.min(near, eye(e, x, y));
            if (near < 1.14) return noise(near < 1.06 ? 0x040306 : 0x120E18, 2);
            double strand = Math.sin((x + y * 0.55) * 0.24 + 1.4 * Math.sin(y * 0.09)) + 0.5 * Math.sin((x - y * 0.4) * 0.5);
            if (strand < -1.12) return noise(0x0A080E, 2);
            if (Math.floorMod(x * 13 + y * 7 + (x * y) % 5, 23) == 0) return 0x181420;
            return glow(noise(strand < -0.85 ? 0x9A8FA8 : 0xF0ECF2, 5));
        };
        all.box(-60, -115, -1, 120, 230, 2, flesh);
        // Borda viva: farpas negras em volta, em duas camadas.
        for (int i = 0; i < 26; i++)
        {
            double t = (i + 0.5) / 26, y = t * 230, mid = 100 - 78 * t + 9 * Math.sin(t * 9), half = 34 * Math.pow(Math.sin(Math.PI * Math.min(1, t * 0.94 + 0.03)), 0.6) - 4;
            int s = i % 2 == 0 ? -1 : 1;
            up(named("barb" + i, all, mid + s * half - 60, y - 115, i % 4 < 2 ? 1 : -1, 0, 0, s * (70 + 25 * Math.sin(i * 2.1))), 4, 12 + i % 3 * 4, 1, 0f,
                    (f, x, y2, w, h) -> Math.abs(x - 1.5) > 0.6 + 1.4 * y2 / h ? CLEAR : noise(y2 < 3 ? 0xD8D0DC : 0x0A080E, 3));
        }
        // Pedaços soltos da faixa de runas (o jogo os enfileira em roda).
        for (int i = 0; i < 8; i++)
            named("rune" + i, null, 0, 0, 0, 0, 0, 0).box(-4, -3.5f, -0.5f, 8, 7, 1, -0.25f, RUNES[i]);
        for (int i = 0; i < EYES.length; i++)
        {
            double[] e = EYES[i];
            int hw = (int) Math.ceil(e[2]), hh = (int) Math.ceil(e[3]), kind = i % 3;
            Part eye = named("eye" + i, all, e[0] - 60, e[1] - 115, -1.5, 0, 0, e[4]);
            eye.box(-hw, -hh, -0.5f, hw * 2, hh * 2, 1, (f, x, y, w, h) -> {
                if (f != Face.FRONT) return CLEAR;
                double u = (x + 0.5 - hw) / hw, v = (y + 0.5 - hh) / hh, lid = 1 - u * u;
                if (Math.abs(v) > lid) return CLEAR;
                return Math.abs(v) > lid - 0.2 ? 0x050307 : glow(noise(kind == 0 ? 0xD8D4DC : kind == 1 ? 0x8E8698 : 0xF4F0F4, 4));
            });
            int r = Math.max(4, Math.min(hw, hh) - 4);
            Part iris = named("iris" + i, eye, 0, 0, -1, 0, 0, 0);
            iris.box(-r, -r, -0.5f, r * 2, r * 2, 1, (f, x, y, w, h) -> {
                if (f != Face.FRONT) return CLEAR;
                double q = Math.hypot(x + 0.5 - r, y + 0.5 - r) / r;
                if (q > 1) return CLEAR;
                if (q > 0.82) return 0x08060A;
                if (q < 0.2) return glow(kind == 2 ? 0xFFFFFF : SUN_L);
                if (q < 0.48) return 0x060408;
                return glow(noise(kind == 0 ? 0x9A8CC8 : kind == 1 ? SUN : 0x7A6AE0, 14));
            });
        }
    }

    /** Distância elíptica (1 = na borda) de um ponto do painel até um olho. */
    static double eye(double[] e, double x, double y)
    {
        double a = Math.toRadians(-e[4]), dx = x - e[0], dy = y - e[1];
        double u = (dx * Math.cos(a) - dy * Math.sin(a)) / e[2], v = (dx * Math.sin(a) + dy * Math.cos(a)) / e[3];
        return Math.hypot(u, v);
    }
}

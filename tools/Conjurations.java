import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Modelos das conjurações (o Trono, o Baralho, a Fera de Almas e o Geodo) e das relíquias de vestir (Máscara do Vazio
 * e Vestígio Carmesim, com os ícones). Usa as ajudas de Weapons.java e o corpo de Armors.java.
 * Conjurações: centro na origem, frente em -Z. Relíquias: partes do HumanoidModel (tendril* e flame* o jogo anima).
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Weapons.java tools/Armors.java tools/Conjurations.java
 *   java -cp build/tools Conjurations src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias] [rascunho]
 */
public class Conjurations extends Weapons
{
    static File scratch;

    public static void main(String[] args) throws Exception
    {
        assets = new File(args[0]);
        java = new File(args[1]);
        preview = args.length > 2 ? new File(args[2]) : null;
        scratch = args.length > 3 ? new File(args[3]) : null;
        conjure("conj_throne", "ConjThrone", Conjurations::throne);
        conjure("conj_card", "ConjCard", Conjurations::cards);
        conjure("conj_soul_beast", "ConjSoulBeast", Conjurations::soulBeast);
        conjure("conj_geode", "ConjGeode", Conjurations::geode);
        conjure("conj_dragon", "ConjDragon", Conjurations::dragon);
        conjure("conj_ink", "ConjInk", Conjurations::ink);
        conjure("conj_vertebra", "ConjVertebra", Conjurations::vertebra);
        relic("crystal_wings", "ArmorCrystalWings", Conjurations::crystalWings);
        icon("crystal_wings", WINGS_ICON);
        relic("void_mask", "ArmorVoidMask", Conjurations::voidMask);
        relic("crimson_vestige", "ArmorCrimsonVestige", Conjurations::vestige);
        icon("void_mask", MASK_ICON);
        icon("crimson_vestige", VESTIGE_ICON);
        relic("velmorath_mask", "ArmorVelmorathMask", Conjurations::velmorathMask);
        icon("velmorath_mask", JESTER_ICON);
    }

    // ---------- Relíquia: Máscara de Velmorath (a máscara de teatro e o chapéu de bobo do chefe) ----------


    /** Losangos de arlequim (roxo, preto e um fio de ouro), para o capuz e o chapéu. */
    static Painter harlequin(int a, int b)
    {
        return (f, x, y, w, h) -> {
            int u = Math.floorMod(x + y, 4), v = Math.floorMod(x - y, 4);
            if (u == 0 && v == 0 && Math.floorMod(x, 8) == 0) return noise(0xC99A44, 8);
            return noise(Math.floorMod((x + y) / 4 + (x - y + 400) / 4, 2) == 0 ? a : b, 4);
        };
    }

    static void velmorathMask(Model model)
    {
        Part head = model.get("head");
        Painter hood = harlequin(0x2A1F3C, 0x120E18);
        head.box(-4, -8, -4, 8, 8, 8, 0.6f, (f, x, y, w, h) -> f == Face.FRONT ? CLEAR : hood.paint(f, x, y, w, h));
        // Chapéu de bobo: faixa de ouro com losangos e três pontas compridas que caem curvando, cada uma com guizo.
        head.box(-5, -10, -5, 10, 3, 10, 0.1f, (f, x, y, w, h) -> f == Face.TOP ? noise(0x2A1F3C, 4)
                : Math.floorMod(x, 3) == 1 && y == 1 ? glow(Math.floorMod(x / 3, 2) == 0 ? 0x9A5AF0 : 0xE04A5A) : noise(y == 0 ? 0xF0D080 : 0xC99A44, 7));
        Painter bell = (f, x, y, w, h) -> y == h / 2 ? noise(0x7A5418, 5) : f == Face.FRONT && x == 0 && y == 0 ? glow(0xFFF0B0) : noise(y == 0 ? 0xF0D080 : 0xC99A44, 8);
        double[][] horns = {{-3, 0, -50, 0}, {3, 0, 50, 0}, {0, 3, 0, -50}};
        int[][] colors = {{0x5A2A8A, 0x120E18}, {0xE8E2EE, 0x120E18}, {0x8A1A2A, 0x120E18}};
        for (int i = 0; i < horns.length; i++)
        {
            double[] n = horns[i];
            Painter felt = harlequin(colors[i][0], colors[i][1]);
            Part p = named("horn" + i + "_0", head, n[0], -9.5, n[1], n[3], 0, n[2]);
            up(p, 4, 4, 4, 0f, felt);
            p = named("horn" + i + "_1", p, 0, -3.6, 0, n[3] * 0.6, 0, n[2] * 0.6);
            up(p, 3, 4, 3, 0f, felt);
            p = named("horn" + i + "_2", p, 0, -3.6, 0, n[3] * 0.7, 0, n[2] * 0.7);
            up(p, 2, 4, 2, 0f, felt);
            named("bell" + i, p, 0, -4, 0, 0, 0, 0).box(-1.5f, -3, -1.5f, 3, 3, 3, 0f, bell);
        }
    }

    static final String[] JESTER_ICON = {
            "................", ".g............g.", ".vp..........WW.", "..pp...gg...WW..", "...pp.mmmm.WW...", "...ppmmmmmmWW...",
            "....pmmmmmmW....", "...gggggggggg...", "...gpgrgpgrgpg..", "...gggggggggg...", "...kk......kk...", "...kd......dk...",
            "...kd......dk...", "...kk......kk...", "................", "................"};

    static void conjure(String id, String cls, Forge forge) throws Exception
    {
        m = new Model(id, cls, 128, 128);
        serial = 0;
        forge.shape(m.part("all", null, 0, 0, 0));
        build(m, assets, java, preview);
    }

    static void relic(String id, String cls, Armors.Dress dress) throws Exception
    {
        m = Armors.skeleton(new Model("armor_" + id, cls, 128, 128));
        serial = 0;
        dress.add(m);
        build(m, assets, java, null);
        if (preview == null || scratch == null)
            return;
        new File(scratch, "entity").mkdirs();
        m = Armors.skeleton(new Model("armor_" + id, "Preview" + cls, 256, 256));
        serial = 0;
        Armors.mannequin(m);
        dress.add(m);
        build(m, scratch, scratch, preview);
    }

    // ---------- Luz: o Trono (olho dentro de anéis dourados) ----------

    static void throne(Part all)
    {
        Painter eye = (f, x, y, w, h) -> {
            if (f != Face.FRONT)
                return Math.floorMod(x * 3 + y * 5, 9) == 0 ? noise(0xE0A090, 6) : glow(noise(0xF4EEE4, 4));
            double d = Math.hypot(x - (w - 1) / 2.0, y - (h - 1) / 2.0);
            return d < 1 ? 0x0A1E20 : d < 2.3 ? glow(0x5AF0E0) : d < 3.1 ? glow(0x1E9AA0) : glow(noise(0xF4EEE4, 4));
        };
        Part ball = named("eye", all, 0, 0, 0, 0, 0, 0);
        ball.box(-4, -4, -4, 8, 8, 8, 0f, eye);
        ball.box(-3, -3, -4, 6, 6, 8, 0.6f, (f, x, y, w, h) -> f == Face.FRONT ? CLEAR : noise(0xEFE6DA, 5));
        Painter gold = (f, x, y, w, h) -> x == w / 2 && (f == Face.TOP || f == Face.FRONT || f == Face.BACK) ? glow(0xFFE890)
                : noise(y == 0 ? 0xF0C050 : 0xB07A28, 8);
        double[][] tilt = {{90, 0, 0}, {20, 60, 0}, {25, -50, 20}};
        for (int r = 0; r < 3; r++)
        {
            Part ring = named("ring" + r, all, 0, 0, 0, tilt[r][0], tilt[r][1], tilt[r][2]);
            double radius = 9 + r * 2.6;
            int n = 16 + r * 4, len = (int) Math.ceil(2 * Math.PI * radius / n) + 1;
            ring(ring, 0, 0, radius, n, len, 1, 2, r * 0.05f, gold);
            // Olhinhos cravados no anel.
            for (int i = 0; i < 4; i++)
            {
                double a = 90 * i + r * 30;
                at(ring, Math.sin(rad(a)) * radius, -Math.cos(rad(a)) * radius, 0, 0, 0, a).box(-1, -1, -1.5f, 2, 2, 3, 0.1f,
                        (f, x, y, w, h) -> f == Face.TOP || f == Face.BOTTOM ? noise(0xB07A28, 5) : glow((x + y) % 2 == 0 ? 0x5AF0E0 : 0xFFFFFF));
            }
        }
        // Quatro asas de pena, em X.
        Painter feather = (f, x, y, w, h) -> y == 0 ? glow(0xFFF2B8) : glow(noise(x == w / 2 ? 0xD8C8A0 : 0xFBF6EA, 5));
        for (int i = 0; i < 4; i++)
        {
            Part wing = named("wing" + i, all, 0, 0, 3, 0, 0, 45 + i * 90);
            for (int k = 0; k < 5; k++)
                up(at(wing, 0, -14, k * 0.25, 0, 0, (k - 2) * 15), 3, 14 - Math.abs(k - 2) * 3, 1, -0.25f - k * 0.01f, feather);
        }
        // Chama de cima.
        up(named("flame0", all, 0, -5, 0, 0, 0, 0), 2, 6, 2, 0f, glowing(0xD0FFF8, 0x5AF0E0, 0x1E9AA0));
    }

    // ---------- Ar: as cartas do bruxo, uma peça por naipe ----------

    static final String[][] SUITS = {
            {".....", "..X..", ".XX..", ".XXX.", "XXXXX", "XXXXX", ".XXX."},   // chama
            {"X.X.X", ".XXX.", "XXXXX", ".XXX.", "X.X.X", ".....", "....."},   // gelo
            {".....", ".X.X.", "XXXXX", "XXXXX", ".XXX.", "..X..", "....."},   // coração
            {"...X.", "..XX.", ".XX..", "XXXXX", "..XX.", ".XX..", ".X..."}};  // raio

    static final int[] SUIT_COLORS = {0xFF7A2A, 0x6FD3FF, 0xFF4A6A, 0xFFE24A};

    static void cards(Part all)
    {
        for (int s = 0; s < 4; s++)
        {
            int suit = s;
            named("suit" + s, all, 0, 0, 0, 0, 0, 0).box(-4.5f, -6.5f, -0.5f, 9, 13, 1, -0.35f, (f, x, y, w, h) -> {
                if (f != Face.FRONT && f != Face.BACK || edge(x, y, w, h))
                    return glow(0xFFD86A);
                if (f == Face.BACK)
                    return (x + y) % 3 == 0 ? glow(0xB8862E) : noise(0x2A1E3A, 4);
                int cx = x - 2, cy = y - 3;
                if (cx >= 0 && cx < 5 && cy >= 0 && cy < 7 && SUITS[suit][cy].charAt(cx) == 'X')
                    return glow(SUIT_COLORS[suit]);
                return glow(noise(0xF6ECD0, 5));
            });
        }
    }

    // ---------- Morte: a Fera de Almas (só a cabeça, feita de fogo-fátuo) ----------

    static void soulBeast(Part all)
    {
        Painter soul = (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 2 + y * 3 + x * y, 11);
            return k == 0 ? glow(0xD0FFF0) : k < 3 ? glow(0x3AE0B0) : noise(mix(0x1E9A84, 0x0E4A48, y / (double) Math.max(1, h)), 8);
        };
        Painter bone = (f, x, y, w, h) -> glow(noise(y == h - 1 ? 0xEAFFF8 : 0x9FF0DC, 6));
        Part head = named("head", all, 0, 0, 0, 0, 0, 0);
        head.box(-6, -6, -4, 12, 10, 12, 0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 3 && y <= 4 && (x >= 1 && x <= 3 || x >= 8 && x <= 10))
                return glow(0xFFFFFF);
            return soul.paint(f, x, y, w, h);
        });
        head.box(-4, -3, -14, 8, 5, 10, 0f, soul);
        head.box(-4.5f, -4, -5, 9, 2, 3, 0f, soul);
        for (int i = 0; i < 4; i++)
            for (int s : new int[] {-1, 1})
                head.box(s * 3.4f - 0.5f, 2, -13.5f + i * 2.6f, 1, i == 0 ? 4 : 2, 1, 0f, bone);
        Part jaw = named("jaw", all, 0, 3, 0, 0, 0, 0);
        jaw.box(-3.5f, 0, -12, 7, 3, 14, 0f, soul);
        for (int i = 0; i < 4; i++)
            for (int s : new int[] {-1, 1})
                jaw.box(s * 2.9f - 0.5f, -2, -11.5f + i * 2.6f, 1, 2, 1, 0f, bone);
        // Chifres para trás e juba de almas.
        for (int s : new int[] {-1, 1})
        {
            Part horn = at(head, s * 4, -5, 2, -50, 0, s * 25);
            up(horn, 3, 6, 3, 0f, bone);
            Part h2 = at(horn, 0, -5.4, 0, -35, 0, 0);
            up(h2, 2, 6, 2, 0f, bone);
            up(at(h2, 0, -5.4, 0, 35, 0, 0), 1, 5, 1, 0f, bone);
        }
        Painter wisp = glowing(0x0E6A60, 0x1EB090, 0x3AE0B0, 0xA0FFE0);
        for (int i = 0; i < 10; i++)
        {
            double a = i * 36;
            Part w = named("wisp" + i, head, Math.sin(rad(a)) * 5, -1 - Math.cos(rad(a)) * 4, 7, -78, 0, 0);
            up(w, 3, 9 + i % 3 * 3, 2, -0.1f, wisp);
        }
    }

    // ---------- Terra: um cacho do geodo ----------

    static void geode(Part all)
    {
        Painter gem = (f, x, y, w, h) -> {
            double t = y / (double) Math.max(1, h - 1);
            int c = t < 0.35 ? mix(0xFFD0F0, 0xF05AC0, t / 0.35) : mix(0xF05AC0, 0x4A1E8A, (t - 0.35) / 0.65);
            if (x == 0) c = shade(c, 40);
            return t < 0.5 ? glow(noise(c, 6)) : noise(c, 6);
        };
        double[][] shards = {{0, 0, 0, 0, 5, 18}, {3, 1, 14, 28, 3, 13}, {-3, 0, -10, -30, 4, 12}, {1, 3, -32, 6, 3, 11}, {-1, -3, 30, -8, 3, 14}, {4, -2, 24, 48, 2, 8}, {-4, 2, -25, -52, 2, 9}};
        for (double[] s : shards)
        {
            int w = (int) s[4], h = (int) s[5];
            Part p = at(all, s[0], 1, s[1], s[2], 0, s[3]);
            up(p, w, h, w, 0f, gem);
            up(at(p, 0, -h + 0.3, 0, 0, 45, 0), Math.max(1, w - 2), 3, Math.max(1, w - 2), 0f, glowing(0xFFF0FC, 0xFFA0E0));
        }
        for (int i = 0; i < 5; i++)
            at(all, Math.sin(i * 1.25) * 5, 0, Math.cos(i * 1.25) * 5, 0, i * 40, 0).box(-2, -1.5f, -2, 4, 3, 4, 0f, metal(0x5A5048));
    }

    // ---------- Fogo: o dragão da aura (cabeça e pescoço) ----------

    static void dragon(Part all)
    {
        Painter scale = (f, x, y, w, h) -> {
            int k = Math.floorMod(x + (y / 2 % 2) * 2, 4);
            return y % 2 == 0 && k == 0 ? glow(0xFFB060) : k == 1 ? glow(0xE02A14) : noise(mix(0xA0160E, 0x3A0608, y / (double) Math.max(1, h)), 7);
        };
        Painter horn = glowing(0xFFF0C0, 0xFFB040, 0xE0401A);
        Part head = named("head", all, 0, 0, 0, 0, 0, 0);
        head.box(-5, -5, -4, 10, 8, 10, 0f, (f, x, y, w, h) -> f == Face.FRONT && y == 2 && (x == 1 || x == 2 || x == 7 || x == 8)
                || f != Face.FRONT && f != Face.BACK && f != Face.TOP && f != Face.BOTTOM && y == 2 && x >= 2 && x <= 4 ? glow(0xFFFFD0) : scale.paint(f, x, y, w, h));
        head.box(-3.5f, -3, -15, 7, 4, 11, 0f, scale);
        head.box(-3, -4, -15, 6, 1, 3, 0f, scale);
        for (int s : new int[] {-1, 1})
        {
            at(head, s * 4, -5, -3, 14, 0, s * 12).box(-1, -1, -3, 2, 2, 7, 0f, scale);
            for (int i = 0; i < 4; i++)
                head.box(s * 2.9f - 0.5f, 1, -14.5f + i * 2.8f, 1, i == 0 ? 4 : 2, 1, 0f, horn);
            Part h1 = at(head, s * 3.5, -4.5, 4, -62, 0, s * 22);
            up(h1, 3, 7, 3, 0f, horn);
            Part h2 = at(h1, 0, -6.4, 0, 22, 0, s * -12);
            up(h2, 2, 7, 2, 0f, horn);
            up(at(h2, 0, -6.4, 0, 20, 0, 0), 1, 6, 1, 0f, horn);
            up(at(head, s * 5, 1, 4, -70, 0, s * 60), 2, 7, 1, 0f, horn);
            // Bigodes.
            up(named(s > 0 ? "wisp0" : "wisp1", head, s * 3.4, -1, -13, -80, 0, s * 55), 1, 12, 1, -0.1f, glowing(0xE02A14, 0xFF7A2A, 0xFFE0A0));
        }
        Part jaw = named("jaw", all, 0, 2.5, 1, 0, 0, 0);
        jaw.box(-3, 0, -14, 6, 2, 17, 0f, scale);
        for (int i = 0; i < 4; i++)
            for (int s : new int[] {-1, 1})
                jaw.box(s * 2.4f - 0.5f, -2, -13.5f + i * 2.8f, 1, 2, 1, 0f, horn);
        Part neck = head;
        for (int i = 0; i < 6; i++)
        {
            neck = named("neck" + i, neck, 0, 0, i == 0 ? 4 : 6.4, i == 0 ? -10 : -17, 0, 0);
            int w = 8 - i / 2;
            neck.box(-w / 2f, -w / 2f, 0, w, w, 7, i * -0.05f, scale);
            up(named("wisp" + (i + 2), neck, 0, -w / 2f, 3, -50, 0, 0), 2, 8 - i / 2, 1, 0f, glowing(0xE02A14, 0xFF7A2A, 0xFFC060));
        }
    }

    // ---------- Água: um tentáculo de tinta (o jogo desenha vários) ----------

    static void ink(Part all)
    {
        Painter pool = (f, x, y, w, h) -> {
            if (f != Face.TOP && f != Face.BOTTOM) return CLEAR;
            double d = Math.hypot(x - 7.5, y - 7.5), a = Math.atan2(y - 7.5, x - 7.5), r = 6.4 + Math.sin(a * 5) * 1.3;
            return d > r ? CLEAR : d > r - 1 ? 0x3A2E5C : noise(0x08060E, 3);
        };
        named("pool", all, 0, 0, 0, 0, 0, 0).box(-8, -0.5f, -8, 16, 1, 16, 0f, pool);
        Painter arm = (f, x, y, w, h) -> {
            if (f == Face.FRONT && w >= 3 && x == w / 2 && y % 3 == 1) return glow(0xB8A0F0); // ventosas
            if (x == 0 && y % 4 != 0) return glow(0x4A3A78);
            return noise(0x0C0814, 4);
        };
        int[] widths = {6, 6, 5, 4, 4, 3, 2, 1};
        Part p = all;
        for (int i = 0; i < widths.length; i++)
        {
            p = named("seg" + i, p, 0, i == 0 ? 0 : -5.5, 0, 0, 0, 0);
            up(p, widths[i], 6, widths[i], 0f, arm);
        }
    }

    // ---------- Um elo do Chicote de Ossos esticado (sobe em -Y; o jogo enfileira vários) ----------

    static void vertebra(Part all)
    {
        Painter bone = (f, x, y, w, h) -> noise(y == h - 1 ? 0x9A8468 : x == 0 ? 0xF0E6CC : 0xD8C8A6, 7);
        up(all, 3, 3, 3, 0f, bone);
        up(at(all, 0, -2.8, 0, 0, 0, 0), 1, 2, 1, 0.2f, glowing(0xE0182E));
        up(at(all, 0, -1, 1.4, -55, 0, 0), 1, 3, 1, 0f, bone);
        for (int s : new int[] {-1, 1})
            up(at(all, s * 1.2, -1, 0, 0, 0, s * 62), 1, 5, 1, 0f, (f, x, y, w, h) -> y == 0 ? glow(0xFF4A5A) : noise(mix(0xF4ECD8, 0xA08868, y / (double) h), 6));
    }

    // ---------- Relíquia: Asas de Cristal ----------

    static void crystalWings(Model model)
    {
        Part body = model.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 0.8f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && Math.abs(2 * x - (w - 1)) + 2 * Math.abs(y - 4) <= 3) return glow(0xFFC8FF);
            boolean strap = f == Face.FRONT || f == Face.BACK ? Math.abs(Math.abs(2 * x - (w - 1)) / 2.0 - Math.abs(y - 4) * 0.9) < 1 && y < 9 : y < 2;
            return strap ? noise(0x5A4A86, 6) : CLEAR;
        });
        Painter gem = (f, x, y, w, h) -> {
            double t = y / (double) Math.max(1, h - 1);
            int c = mix(0xF0A0FF, 0x5A2AB8, t);
            return x == 0 ? glow(shade(c, 45)) : (x + y) % 5 == 0 ? glow(c) : noise(c, 8);
        };
        double[][] shards = {{14, 23, 4}, {36, 21, 4}, {58, 18, 3}, {80, 15, 3}, {102, 11, 3}, {124, 8, 2}};
        for (int s : new int[] {-1, 1})
        {
            Part wing = named(s > 0 ? "wing_left" : "wing_right", body, s * 1.5, 3, 3, 0, s * -22, 0);
            for (int i = 0; i < shards.length; i++)
            {
                int w = (int) shards[i][2], h = (int) shards[i][1];
                Part p = at(wing, s * 1.5, i * 0.4, i * 0.3, 0, 0, s * shards[i][0]);
                up(p, w, h, 1, i * -0.03f, gem);
                up(at(p, 0, -h + 0.4, 0, 0, 0, 0), w - 1, 3, 1, i * -0.03f - 0.02f, glowing(0xFFE8FF, 0xF0A0FF));
            }
            at(wing, s, 0, 0.5, 0, 0, 45).box(-1.5f, -1.5f, -1.5f, 3, 3, 3, 0f, glowing(0xFFE8FF, 0xE070F0, 0x8A4AE0));
        }
    }

    static final String[] WINGS_ICON = {
            ".p............p.", ".cp..........pc.", ".ccp........pcc.", "pvcc........ccvp", "ccvcc......ccvcc", "vccvcc....ccvccv",
            ".vccvcp..pcvccv.", "pcvccvc..cvccvcp", ".ccvccvwwvccvcc.", "..vcvccwwccvcv..", ".pccvcvccvcvccp.", "...vccv..vccv...",
            "..pcvc....cvcp..", "...cv......vc...", "...p........p...", "................"};

    // ---------- Relíquia: Máscara do Vazio ----------

    /** O rosto da máscara (9x9): obsidiana, olhos fundos com pupilas acesas, a rachadura violeta e a boca em fenda. */
    static final String[] VOID_FACE = {
            "kkkkkkkkk",
            "kbbbkbbbk",
            "koEokoEok",
            "koookooqk",
            "kkkknkkqk",
            "kckknkqck",
            "kkkkkkqkk",
            "kkmmmmmkk",
            ".kkkkkkk."};

    static void voidMask(Model model)
    {
        Part head = model.get("head");
        // Capuz de pano escuro com pontos violeta; a frente fica por conta da máscara.
        head.box(-4, -8, -4, 8, 8, 8, 0.6f, (f, x, y, w, h) -> f == Face.FRONT ? CLEAR
                : f == Face.TOP && x == w / 2 ? noise(0x2A1F3C, 3) : noise(y == 0 ? 0x1C1826 : Math.floorMod(x, 3) == 0 ? 0x14101C : 0x0C0A12, 3));
        Painter obsidian = (f, x, y, w, h) -> noise(f == Face.TOP ? 0x3A3250 : y == 0 ? 0x2E2840 : 0x1A1624, 4);
        Part mask = named("mask", head, 0, -4, -5.2, 0, 0, 0);
        mask.box(-4.5f, -4.5f, 0, 9, 9, 1, 0f, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return obsidian.paint(f, x, y, w, h);
            return switch (VOID_FACE[y].charAt(x))
            {
                case 'b' -> noise(0x3A3250, 4);
                case 'o' -> 0x020204;
                case 'E' -> glow(0xF0DCFF);
                case 'q' -> glow(0x9A5AF0);
                case 'n' -> noise(0x2A2438, 4);
                case 'c' -> noise(0x262034, 4);
                case 'm' -> glow(0x2A0E4A);
                case '.' -> CLEAR;
                default -> noise(0x1A1624, 4);
            };
        });
        // Relevo: testa saltada, nariz e maçãs do rosto.
        mask.box(-4, -3.2f, -0.8f, 8, 1, 1, 0f, obsidian);
        mask.box(-0.5f, -1.5f, -0.9f, 1, 3, 1, 0f, obsidian);
        for (int s : new int[] {-1, 1})
            at(mask, s * 2.8, 1.2, -0.5, 0, s * 20, 0).box(-1, -0.5f, -0.5f, 2, 1, 1, 0f, obsidian);
        // Coroa de espinhos de obsidiana, o do meio mais alto, cada um com a ponta acesa.
        for (int i = -2; i <= 2; i++)
        {
            Part spike = at(head, i * 1.7, -8.4, -4.2, -12, 0, i * 14);
            up(spike, 2, 2 + (2 - Math.abs(i)), 2, 0f, obsidian);
            Part tip = at(spike, 0, -(2 + (2 - Math.abs(i))) + 0.2, 0, -8, 0, 0);
            up(tip, 1, 2 + (2 - Math.abs(i)), 1, 0f, (f, x, y, w, h) -> y == 0 ? glow(0xC890FF) : noise(0x2E2840, 4));
        }
        // Mechas de sombra soltas do capuz, afinando até a ponta violeta.
        Painter smoke = (f, x, y, w, h) -> noise(Math.floorMod(y, 3) == 0 ? 0x1A1428 : 0x0A080E, 3);
        double[][] at = {{-3, -8, 1, -20, -15, 5}, {0, -8.6, 1.5, -30, 0, 6}, {3, -8, 1, -20, 15, 5}, {-4.6, -5, 2, -60, -25, 6}, {4.6, -5, 2, -60, 25, 6},
                {-3, -6, 4.6, -75, -10, 7}, {0, -7, 4.6, -68, 0, 8}, {3, -6, 4.6, -75, 10, 7}, {-2, -2, 4.6, -100, -12, 6}, {2, -2, 4.6, -100, 12, 6}};
        for (int i = 0; i < at.length; i++)
        {
            int len = (int) at[i][5];
            Part flame = named("flame" + i, head, at[i][0], at[i][1], at[i][2], at[i][3], 0, at[i][4]);
            up(flame, 3, len, 2, -0.05f, smoke);
            Part mid = at(flame, 0, -len + 0.3, 0, 14, 0, i % 2 == 0 ? 12 : -12);
            up(mid, 2, len - 1, 1, 0f, smoke);
            up(at(mid, 0, -len + 1.3, 0, 16, 0, i % 2 == 0 ? 14 : -14), 1, 3, 1, 0f, (f, x, y, w, h) -> glow(y == 0 ? 0xC890FF : 0x5A24A8));
        }
    }

    // ---------- Relíquia: Vestígio Carmesim (sangue vivo agarrado ao corpo) ----------

    static void vestige(Model model)
    {
        Part body = model.get("body");
        // Carne viva: veias acesas serpenteando, mais clara no alto.
        Painter flesh = (f, x, y, w, h) -> {
            int vein = Math.floorMod(x + (int) Math.round(Math.sin(y * 0.9 + x * 0.5) * 1.5), 4);
            if (vein == 0) return glow(y % 5 == 0 ? 0xFF5A6A : 0xC0142E);
            return noise(y == 0 ? 0x8A1426 : vein == 2 ? 0x4A0616 : 0x5E0A1C, 6);
        };
        Painter bone = (f, x, y, w, h) -> noise(y == 0 || f == Face.TOP ? 0xF0E6D0 : 0xC8BC9A, 5);
        body.box(-4, 0, -2, 8, 12, 4, 0.6f, flesh);
        // Costelas de osso abraçando o peito.
        for (int i = 0; i < 4; i++)
            for (int s : new int[] {-1, 1})
                at(body, s * 2.4, 2.6 + i * 1.9, -2.8, 0, 0, s * (-12 - i * 6)).box(-1.5f, -0.5f, -0.5f, 3, 1, 1, 0f, bone);
        body.box(-0.5f, 2, -3.1f, 1, 8, 1, 0f, bone);
        // O coração no peito, com veias acesas saindo dele.
        Part heart = named("heart", body, 0, 4, -3.4, 0, 0, 0);
        heart.box(-1.5f, -1.5f, -0.8f, 3, 3, 2, 0f, (f, x, y, w, h) -> glow(x == 1 && y == 1 ? 0xFFD0C8 : y == 0 ? 0xFF6A7A : 0xE0183A));
        for (int s : new int[] {-1, 1})
        {
            at(heart, s * 1.6, -1.2, 0, 0, 0, s * 40).box(-0.5f, -2, -0.5f, 1, 2, 1, 0f, (f, x, y, w, h) -> glow(0xC0142E));
            at(heart, s * 1.2, 1.6, 0, 0, 0, s * -35).box(-0.5f, 0, -0.5f, 1, 3, 1, 0f, (f, x, y, w, h) -> glow(0xA0122A));
        }
        // Gola carnuda em volta do pescoço, com dobras.
        body.box(-5, -1.2f, -3.2f, 10, 3, 6, 0.2f, (f, x, y, w, h) -> x % 3 == 1 && y == 0 ? glow(0xE0183A) : noise(y == 0 ? 0x8A1426 : 0x5A0818, 6));
        // Ombreiras com três espinhos de osso cada.
        for (int s : new int[] {-1, 1})
        {
            Part sh = at(body, s * 5.2, 0.6, 0, 0, 0, s * -18);
            sh.box(-2.5f, -1.5f, -3, 5, 3, 6, 0.1f, flesh);
            sh.box(-2, -2.3f, -2.5f, 4, 1, 5, 0f, (f, x, y, w, h) -> noise(0x8A1426, 6));
            for (int k = 0; k < 3; k++)
            {
                Part thorn = at(sh, s * 0.8, -2, -2 + k * 2, -10 + k * 10, 0, s * 35);
                up(thorn, 1, 3, 1, 0.1f, bone);
                up(at(thorn, 0, -2.8, 0, 0, 0, s * 25), 1, 2, 1, -0.1f, bone);
            }
        }
        // Capa rasgada nas costas.
        named("cape", body, 0, 0.5, 2.8, 4, 0, 0).box(-4.5f, 0, 0, 9, 15, 1, 0f, (f, x, y, w, h) -> {
            if (y >= h - 1 - Math.floorMod(x * 7 + 3, 4)) return CLEAR;
            return flesh.paint(f, x, y, w, h);
        });
        // Seis tentáculos nas costas, cada um em quatro gomos que afinam (tendril<i> a tendril<i+18>), com ventosas e uma garra de osso na ponta.
        Painter lash = (f, x, y, w, h) -> {
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y % 2 == 1) return noise(0xF07A8A, 5);
            if (f == Face.FRONT && x == w / 2 && y % 3 != 0) return glow(0xFF2A4A);
            return noise(y == 0 ? 0x8A1426 : 0x6A0A1C, 7);
        };
        double[][] roots = {{-3, 2, -120, -45}, {3, 2, -120, 45}, {-3, 5, -100, -70}, {3, 5, -100, 70}, {-2.5, 9, -75, -35}, {2.5, 9, -75, 35}};
        for (int i = 0; i < 6; i++)
        {
            double side = Math.signum(roots[i][0]);
            Part t = named("tendril" + i, body, roots[i][0], roots[i][1], 3.4, 0, 0, 0);
            t = at(t, 0, 0, 0, roots[i][2] + 60, 0, roots[i][3]);
            up(t, 3, 5, 3, 0f, lash);
            t = named("tendril" + (i + 6), t, 0, -4.6, 0, 25, 0, side * 18);
            up(t, 3, 5, 2, -0.1f, lash);
            t = named("tendril" + (i + 12), t, 0, -4.8, 0, 28, 0, side * -28);
            up(t, 2, 5, 2, -0.1f, lash);
            t = named("tendril" + (i + 18), t, 0, -4.7, 0, 30, 0, side * -30);
            up(t, 1, 5, 1, 0.1f, glowing(0xFFB0A0, 0xFF2A4A, 0xA0122A));
            up(at(t, 0, -4.6, 0, 40, 0, side * 20), 1, 2, 1, 0f, bone);
        }
        // Mangas de carne com esporões de osso.
        for (boolean left : new boolean[] {false, true})
        {
            Part arm = model.get(left ? "left_arm" : "right_arm");
            int s = left ? 1 : -1;
            arm.box(left ? -1 : -3, -2, -2, 4, 8, 4, 0.6f, (f, x, y, w, h) -> y >= h - 1 - Math.floorMod(x * 5, 3) ? CLEAR : flesh.paint(f, x, y, w, h));
            arm.box(left ? -1.5f : -3.5f, 5, -2.5f, 5, 1, 5, 0f, (f, x, y, w, h) -> glow(0xC0142E));
            for (int i = 0; i < 3; i++)
                up(at(arm, s * 2.6, 0.5 + i * 2, 0, 0, 0, s * (60 + i * 10)), 1, 3 - i / 2, 1, 0f, bone);
        }
    }

    // ---------- ícones das relíquias ----------

    static final String[] MASK_ICON = {
            "......p.........", "...p..dp..p.....", "...dp.dd.pd..p..", "....dddddddpd...", "...ddddddddddp..", "..dkkkkkkkkddd..",
            "..kkkppppkkkddp.", "..kkpkkkkpkkdd..", "..kpkkwwkpkkddp.", "..kpkwwkkpkkdd..", "..kkpkkkpkkkdd..", "..kkkppkkpkkd...",
            "...kkkkkkkkdd...", "....kkkkkkdd....", ".....kkkkd......", "................"};

    static final String[] VESTIGE_ICON = {
            "r..............r", ".r............r.", ".rm..........mr.", "..mm........mm..", "r..dmm....mmd..r", ".m.ddmmmmmmdd.m.",
            ".mmddrmmmmrddmm.", "...ddmrrrrmdd...", "...ddmrwwrmdd...", "....dmrrrrmd....", "....ddmrrmdd....", ".r..rdmddmdr..r.",
            "..mm.dmddmd.mm..", "..m..drddrd..m..", ".r....d..d....r.", "................"};

    static void icon(String id, String[] rows) throws Exception
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = switch (rows[y].charAt(x))
                {
                    case 'k' -> 0x050409; case 'd' -> id.equals("void_mask") ? 0x1E1828 : 0x3A0612; case 'p' -> 0x8A4AE0; case 'w' -> 0xFFE0F0;
                    case 'c' -> 0xE070F0; case 'v' -> 0x6A34C0; case 'm' -> 0x86102A; case 'r' -> 0xF02A4A; case 'g' -> 0xE0B050; case 'W' -> 0xEEE8F4; default -> -1;
                };
                if (c >= 0)
                    img.setRGB(x, y, 0xFF000000 | c);
            }
        ImageIO.write(img, "png", new File(assets, "item/" + id + ".png"));
    }
}

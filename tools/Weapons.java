import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Locale;

/**
 * As armas arcanas do mod, uma por elemento, em 3D (usa o MobKit, como as criaturas e as armaduras).
 * O cabo fica na origem (a mão), a ponta para CIMA (-Y) e o fio para +X.
 *
 * Nomes de partes animadas pelo jogo (client/weapon/WeaponModels): halo* (gira em Y), orbit* (flutua), flame*
 * (tremula), chain* e ribbon* (balançam), finger* (fecha ao usar), petal* / tip* (abrem ao usar), rib_left / rib_right
 * (abrem ao usar), string* e veil* (só aparecem abertas), wing_left / wing_right (batem),
 * cord* e nock* (corda e flecha do arco, puxadas ao usar).
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Weapons.java
 *   java -cp build/tools Weapons src/main/resources/assets/magick src/main/java/com/yanonami/magick/client/mesh [prévias]
 * Também escreve models/item/&lt;id&gt;.json, com a escala do inventário calculada pelo tamanho do modelo.
 */
public class Weapons extends MobKit
{
    interface Forge { void shape(Part root); }

    static File assets, java, preview;
    static Model m;
    static int serial;

    public static void main(String[] args) throws Exception
    {
        assets = new File(args[0]);
        java = new File(args[1]);
        preview = args.length > 2 ? new File(args[2]) : null;
        make("star_shatterer", "StarShatterer", Weapons::starShatterer);
        make("tide_crescent", "TideCrescent", Weapons::tideCrescent);
        make("twin_fangs", "TwinFangs", Weapons::twinFangs);
        make("storm_stinger", "StormStinger", Weapons::stormStinger);
        make("frozen_brambles", "FrozenBrambles", Weapons::frozenBrambles);
        make("rift_prism", "RiftPrism", Weapons::riftPrism);
        make("halo_lance", "HaloLance", Weapons::haloLance);
        make("umbra_rose", "UmbraRose", Weapons::umbraRose);
        make("prism_axe", "PrismAxe", Weapons::prismAxe);
        make("wind_harp", "WindHarp", Weapons::windHarp);
        make("azure_bow", "AzureBow", Weapons::azureBow);
        make("spine_lash", "SpineLash", Weapons::spineLash);
    }

    static void make(String id, String cls, Forge forge) throws Exception
    {
        m = new Model("weapon_" + id, cls, 128, 128);
        serial = 0;
        forge.shape(m.part("weapon", null, 0, 0, 0));
        build(m, new File(assets, "textures"), java, preview);
        itemModel(id);
    }

    /** Modelo do item: desenhado pelo código, com as posições na mão e o encaixe no inventário. */
    static void itemModel(String id) throws Exception
    {
        // A manopla é a mão direita: vira meia volta para a palma olhar para dentro e as costas (a joia) para fora.
        boolean glove = id.equals("frozen_brambles");
        int hand = glove ? -90 : 90, view = glove ? -118 : 62, lean = glove ? -15 : 15;
        String front = glove ? "0, 180, 45" : "0, 0, -45", behind = glove ? "0, 0, -45" : "0, 180, 45";
        // No inventário a arma fica na diagonal (45 graus): acha a caixa dela nessa vista.
        double a = Math.toRadians(-45), x0 = 1e9, x1 = -1e9, y0 = 1e9, y1 = -1e9;
        for (Part p : m.parts)
        {
            if (p.name.startsWith("string") || p.name.startsWith("veil"))
                continue; // só aparecem com a arma aberta
            for (Box b : p.boxes)
                for (double[] c : corners(b))
                {
                    double[] v = toModel(p, c);
                    if (glove) v[0] = -v[0];
                    double x = v[0] * Math.cos(a) + v[1] * Math.sin(a), y = v[0] * Math.sin(a) - v[1] * Math.cos(a);
                    x0 = Math.min(x0, x); x1 = Math.max(x1, x); y0 = Math.min(y0, y); y1 = Math.max(y1, y);
                }
        }
        double top = 1e9;
        for (Part p : m.parts)
            for (Box b : p.boxes)
                for (double[] c : corners(b))
                    top = Math.min(top, toModel(p, c)[1]);
        double fp = Math.min(0.6, 15 / -top); // em primeira pessoa, a ponta sempre cabe na tela
        boolean bow = id.equals("azure_bow");
        int pitch = bow ? -4 : -30, tilt = bow ? 0 : -10; // o arco fica em pé na mão
        if (bow)
        {
            view = 78;
            lean = 6;
            fp = 0.42;
        }
        double s = 15.5 / Math.max(x1 - x0, y1 - y0), cx = -(x0 + x1) / 2 * s, cy = -(y0 + y1) / 2 * s;
        String json = String.format(Locale.ROOT, """
                {
                  "parent": "minecraft:builtin/entity",
                  "gui_light": "front",
                  "textures": {"particle": "minecraft:block/iron_block"},
                  "display": {
                    "thirdperson_righthand": {"rotation": [%d, %d, 0], "translation": [0, -1, 0], "scale": [0.9, 0.9, 0.9]},
                    "thirdperson_lefthand": {"rotation": [%d, %d, 0], "translation": [0, -1, 0], "scale": [0.9, 0.9, 0.9]},
                    "firstperson_righthand": {"rotation": [%d, %d, %d], "translation": [0.5, 3, 0], "scale": [%.3f, %.3f, %.3f]},
                    "firstperson_lefthand": {"rotation": [%d, %d, %d], "translation": [0.5, 3, 0], "scale": [%.3f, %.3f, %.3f]},
                    "ground": {"translation": [0, 3, 0], "scale": [0.45, 0.45, 0.45]},
                    "gui": {"rotation": [%s], "translation": [%.3f, %.3f, 0], "scale": [%.4f, %.4f, %.4f]},
                    "fixed": {"rotation": [%s], "translation": [%.3f, %.3f, 0], "scale": [%.4f, %.4f, %.4f]}
                  }
                }
                """, tilt, hand, tilt, hand, pitch, view, lean, fp, fp, fp, pitch, view, lean, fp, fp, fp, front, cx, cy, s, s, s, behind, -cx, cy, s, s, s);
        Files.writeString(new File(assets, "models/item/" + id + ".json").toPath(), json, StandardCharsets.UTF_8);
    }

    // ---------- ajudas ----------

    static float rad(double deg)
    {
        return (float) Math.toRadians(deg);
    }

    /** Peça sem animação, com nome automático. */
    static Part at(Part parent, double x, double y, double z, double rx, double ry, double rz)
    {
        return m.part("s" + serial++, parent, (float) x, (float) y, (float) z, rad(rx), rad(ry), rad(rz));
    }

    static Part named(String name, Part parent, double x, double y, double z, double rx, double ry, double rz)
    {
        return m.part(name, parent, (float) x, (float) y, (float) z, rad(rx), rad(ry), rad(rz));
    }

    /** Caixa em pé: a base no pivô da peça, subindo h. */
    static Part up(Part p, int w, int h, int d, float inflate, Painter paint)
    {
        return p.box(-w / 2f, -h, -d / 2f, w, h, d, inflate, paint);
    }

    /** Caixa centrada em x e z, de y até y + h (y para baixo). */
    static Part rod(Part p, float y, int w, int h, int d, float inflate, Painter paint)
    {
        return p.box(-w / 2f, y, -d / 2f, w, h, d, inflate, paint);
    }

    /** Curva: segmentos encadeados, cada um dobrando "step" graus em relação ao anterior (positivo = para o fio). */
    static Part curve(Part parent, double x, double y, double start, double step, int[] widths, int h, int d, float inflate, Painter paint)
    {
        Part p = at(parent, x, y, 0, 0, 0, start);
        for (int i = 0; i < widths.length; i++)
        {
            if (i > 0)
                p = at(p, 0, -h + 0.6, 0, 0, 0, step);
            up(p, widths[i], h, d, inflate - i * 0.004f, paint);
        }
        return p;
    }

    /** Anel de caixas no plano XY (z = profundidade) em volta de (x, y). */
    static void ring(Part parent, double x, double y, double r, int n, int w, int h, int d, float inflate, Painter paint)
    {
        for (int i = 0; i < n; i++)
        {
            double a = 360.0 * i / n;
            at(parent, x + Math.sin(rad(a)) * r, y - Math.cos(rad(a)) * r, 0, 0, 0, a).box(-w / 2f, -h / 2f, -d / 2f, w, h, d, inflate + (i % 2) * 0.01f, paint);
        }
    }

    static Painter metal(int base)
    {
        return (f, x, y, w, h) -> {
            int c = noise(base, 5);
            if (f == Face.TOP || x == 0 && w > 1) c = shade(c, 28);
            if (f == Face.BOTTOM || x == w - 1 && w > 1) c = shade(c, -24);
            return c;
        };
    }

    static Painter glowing(int... tones)
    {
        return (f, x, y, w, h) -> glow(tones[Math.min(tones.length - 1, (h <= 1 ? 0 : y) * tones.length / Math.max(1, h))]);
    }

    static Painter wrap(int a, int b)
    {
        return (f, x, y, w, h) -> f == Face.TOP || f == Face.BOTTOM ? noise(b, 3) : noise(Math.floorMod(x + y, 3) == 0 ? b : a, 5);
    }

    static final Painter GOLD = metal(0xD8A038), BRONZE = metal(0x9A6636), SILVER = metal(0xB4BECC), DARK = metal(0x2A2830);

    // ---------- Água: Arco Azul ----------

    /** Em pé na mão (braços em Y), atira para +X. A corda são as peças cord0 e cord1, que o jogo puxa até a flecha (nock0). */
    static void azureBow(Part root)
    {
        rod(root, -4, 2, 8, 3, 0f, wrap(0x24407A, 0x16264C));
        for (int y : new int[] {-5, 4})
            rod(root, y, 3, 1, 4, 0f, SILVER);
        Part gem = at(root, 1.4, 0, 0, 0, 0, 45);
        gem.box(-1, -1, -2, 2, 2, 4, 0.1f, glowing(0xC8F4FF, 0x3AA0FF));
        Painter limb = (f, x, y, w, h) -> (f == Face.SIDE_A || f == Face.SIDE_B || w < 2) ? noise(0x4A78B8, 6)
                : x == w / 2 && y % 3 != 0 ? glow(0x3AA0FF) : noise(y == 0 ? 0xA8C4E4 : 0x26407C, 6);
        for (int s : new int[] {-1, 1})
        {
            // Braço de cima (s = -1) e de baixo: vão para a frente e voltam para a corda.
            Part side = at(root, 0, s * 4.5, 0, s > 0 ? 180 : 0, 0, 0);
            Part tip = curve(side, 0, 0, 28, -20, new int[] {4, 4, 3, 2, 2}, 5, 2, 0f, limb);
            up(at(tip, 0, -4.4, 0, 0, 0, 75), 1, 4, 1, 0.1f, SILVER);
            // Barbatanas de energia na frente do braço.
            for (int i = 0; i < 3; i++)
                up(at(side, 3 + i * 0.9, -2.5 - i * 4.2, 0, 0, 0, 62 - i * 14), 1, 5 - i, 1, 0f, i == 0 ? SILVER : glowing(0xC8F4FF, 0x5AD0FF, 0x2F8CFF));
        }
        Painter cord = glowing(0xBFEFFF);
        named("cord0", root, CORD_X, -CORD_Y, 0, 0, 0, 0).box(-0.5f, 0, -0.5f, 1, CORD_Y, 1, -0.3f, cord);
        named("cord1", root, CORD_X, CORD_Y, 0, 0, 0, 0).box(-0.5f, -CORD_Y, -0.5f, 1, CORD_Y, 1, -0.3f, cord);
        Part arrow = named("nock0", root, CORD_X, 0, 0, 0, 0, 0);
        arrow.box(0, -0.5f, -0.5f, 18, 1, 1, -0.05f, (f, x, y, w, h) -> glow(x > w * 2 / 3 ? 0xFFFFFF : x > w / 3 ? 0x9FE4FF : 0x3AA0FF));
        for (int s : new int[] {-1, 1})
        {
            up(at(arrow, 18, s * 0.2, 0, 0, 0, 90 + s * 150), 1, 4, 1, 0f, glowing(0x5AD0FF, 0xFFFFFF));
            up(at(arrow, 1, 0, 0, 0, 0, s < 0 ? -50 : -130), 1, 3, 1, 0f, glowing(0x2F8CFF));
        }
    }

    /** Pontas da corda do Arco Azul (iguais em client/weapon/WeaponModels). */
    static final int CORD_X = -4, CORD_Y = 21;

    // ---------- Morte: Chicote de Ossos (uma espinha com lâminas de costela) ----------

    static void spineLash(Part root)
    {
        Painter bone = (f, x, y, w, h) -> noise(y == h - 1 ? 0x9A8468 : x == 0 ? 0xF0E6CC : 0xD8C8A6, 7);
        rod(root, -4, 2, 13, 2, 0f, wrap(0x4A1420, 0x2A0A12));
        rod(root, 9, 3, 2, 3, 0f, bone);
        up(at(root, 0, 11, 0, 0, 0, 180), 1, 3, 1, 0f, bone);
        // Caveira na guarda.
        Part skull = at(root, 0, -4, 0, 0, 0, 0);
        skull.box(-3, -6, -3, 6, 5, 6, 0f, (f, x, y, w, h) -> f == Face.FRONT && (y == 2 || y == 3) && (x == 1 || x == 4) ? glow(0xFF2A4A) : bone.paint(f, x, y, w, h));
        skull.box(-2, -1, -2.6f, 4, 2, 4, 0f, (f, x, y, w, h) -> y == 0 && x % 2 == 1 ? 0x2A1810 : bone.paint(f, x, y, w, h));
        for (int s : new int[] {-1, 1})
            curve(skull, s * 2.6, -4.5, s * 70, s * -35, new int[] {2, 1, 1}, 3, 1, 0f, bone);
        Part v = skull;
        for (int i = 0; i < 9; i++)
        {
            v = named("chain" + i, v, 0, i == 0 ? -5.8 : -3.7, 0, 0, 0, i == 0 ? -8 : 3.5);
            int w = i < 6 ? 3 : 2;
            up(v, w, 3, w, 0f, bone);
            up(at(v, 0, -2.8, 0, 0, 0, 0), 1, 1, 1, 0.2f, glowing(0xE0182E));
            int len = 6 - i / 2;
            for (int s : new int[] {-1, 1})
                up(at(v, s * w * 0.4, -1, 0, 0, 0, s * 58), 1, len, 1, i * -0.01f, (f, x, y, a, h) -> y == 0 ? glow(0xFF4A5A) : noise(mix(0xF4ECD8, 0xA08868, y / (double) h), 6));
        }
        Part tip = at(v, 0, -3, 0, 0, 0, 0);
        up(tip, 3, 5, 1, 0f, bone);
        up(at(tip, 0, -4.8, 0, 0, 0, 0), 1, 5, 1, 0.1f, glowing(0xFFB0A0, 0xE0182E, 0x8A1020));
    }

    // ---------- Fogo: Estilhaçadora Estelar (um cometa preso num cabo) ----------

    static void starShatterer(Part root)
    {
        rod(root, -16, 2, 28, 2, 0f, wrap(0x4A2A3A, 0x2E1826));
        for (int y : new int[] {-15, -5, 5})
            rod(root, y, 3, 1, 3, 0f, BRONZE);
        rod(root, 11, 3, 3, 3, 0.2f, BRONZE);
        rod(root, 14, 1, 1, 1, 0.3f, glowing(0xFFD25A));
        // Garras de bronze que prendem o núcleo.
        for (int s : new int[] {-1, 1})
            curve(root, s, -15, s * 50, s * -38, new int[] {2, 2, 1}, 4, 2, 0f, BRONZE);
        // Núcleo: um pedaço de estrela morta, rachado de lava (duas caixas cruzadas fazem a bola).
        Painter core = (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 5 + y * 3 + f.ordinal() * 2 + x * y, 7);
            return k == 0 ? glow(0xFFE08A) : k == 1 ? glow(0xFF7418) : noise(0x2A1418, 5);
        };
        at(root, 0, -21, 0, 0, 0, 0).box(-3, -3, -3, 6, 6, 6, 0.3f, core);
        at(root, 0, -21, 0, 0, 45, 45).box(-3, -3, -3, 6, 6, 6, 0f, core);
        // A cauda: arco de fogo em volta do núcleo, que engrossa até a cabeça.
        Painter comet = (f, x, y, w, h) -> {
            double t = w <= 1 ? 0.5 : x / (double) (w - 1);
            return glow(noise(t < 0.25 ? 0xFFF0B0 : t < 0.55 ? 0xFFB030 : t < 0.8 ? 0xFF6A14 : 0xC82C0A, 6));
        };
        int[] widths = {1, 2, 2, 3, 3, 4, 4, 5, 5, 5, 4};
        for (int i = 0; i < widths.length; i++)
        {
            double a = -230 + i * 27;
            double r = 6.8 + widths[i] * 0.45;
            Part seg = at(root, Math.sin(rad(a)) * r, -21 - Math.cos(rad(a)) * r, 0, 0, 0, a - 90);
            // Girada: o lado interno (claro) fica virado para o núcleo.
            seg.box(-widths[i] / 2f, -2.5f, -(widths[i] > 3 ? 1.5f : 1f), widths[i], 5, widths[i] > 3 ? 3 : 2, i * 0.006f, comet);
        }
        // Línguas de fogo saindo da cauda.
        for (int i = 0; i < 8; i++)
        {
            double a = -205 + i * 32, r = 8 + Math.min(i, 6) * 0.4;
            Part f = named("flame" + i, root, Math.sin(rad(a)) * r, -21 - Math.cos(rad(a)) * r, 0, 0, 0, a - 42);
            up(f, i > 2 ? 2 : 1, i > 2 ? 6 : 4, 1, 0f, glowing(0xD8400C, 0xFF7418, 0xFFB030, 0xFFD25A));
            if (i > 2)
                at(f, 0, -5.6, 0, 0, 0, -22).box(-0.5f, -3, -0.5f, 1, 3, 1, -0.05f, glowing(0xA8280A, 0xD8400C));
        }
        for (int i = 0; i < 3; i++)
            named("orbit" + i, root, 5 - i * 6, -34 + i * 2, 0, 20, 30, 45).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, i * 0.2f, glowing(0xFFB030));
    }

    // ---------- Água: Crescente da Maré ----------

    static void tideCrescent(Part root)
    {
        rod(root, -14, 2, 26, 2, 0f, wrap(0x2B2C4E, 0x191A30));
        for (int y : new int[] {-13, -3, 7})
            rod(root, y, 3, 1, 3, 0f, SILVER);
        up(at(root, 0, 12, 0, 0, 0, 180), 1, 4, 1, 0.3f, SILVER);
        Painter tide = (f, x, y, w, h) -> {
            if ((f == Face.FRONT || f == Face.BACK) && w >= 3 && x == w / 2 && y % 4 != 3)
                return glow(0x48E0E8); // runas
            return noise(x == 0 || x == w - 1 ? 0x3A6AD0 : 0x1C3C94, 6);
        };
        rod(root, -17, 6, 4, 4, 0f, tide);
        rod(root, -17.5f, 7, 1, 5, 0f, SILVER);
        Painter curl = glowing(0xB0FFF4, 0x48E0E8, 0x2FA8E0);
        for (int s : new int[] {-1, 1})
        {
            // Chifre da lua: sai para o lado e sobe.
            Part end = curve(root, s * 2, -14.5, s * 82, s * -17, new int[] {5, 5, 5, 4, 4, 3, 2}, 4, 2, 0f, tide);
            // Voluta de chama d'água na ponta.
            Part c = at(end, 0, -3.6, 0, 0, 0, s * 35);
            up(c, 2, 3, 1, 0.1f, curl);
            Part c2 = at(c, 0, -2.8, 0, 0, 0, s * 60);
            up(c2, 1, 3, 1, 0.1f, curl);
            up(at(c2, 0, -2.8, 0, 0, 0, s * 60), 1, 2, 1, 0f, curl);
            Part f1 = named("flame" + (s > 0 ? 0 : 1), end, 0, -3, 0, 0, 0, s * -28);
            up(f1, 1, 5, 1, 0f, curl);
            // Espinhos de prata por baixo.
            for (int i = 0; i < 2; i++)
                up(at(root, s * (4.5 + i * 3.6), -13.2 - i * 1.6, 0, 0, 0, s * (150 - i * 18)), 1, 4, 1, i * -0.1f, SILVER);
        }
        // Gota presa entre os chifres.
        Part drop = named("orbit0", root, 0, -24, 0, 0, 0, 45);
        drop.box(-1.5f, -1.5f, -1.5f, 3, 3, 3, 0f, (f, x, y, w, h) -> glow(noise(x + y < 2 ? 0xEAFFFF : 0x48C8F0, 8)));
        named("orbit1", root, 2.6, -28, 0, 0, 0, 45).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.1f, glowing(0x9FF4FF));
        named("orbit2", root, -2.4, -20.5, 0, 0, 0, 45).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.1f, glowing(0x9FF4FF));
    }

    // ---------- Terra: Presas Acorrentadas ----------

    /** Lâmina em folha com o miolo de filigrana que vai do verde ao âmbar. */
    static Painter leaf(int from, int to)
    {
        return (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK || w < 3)
                return noise(0xC2C4BE, 8);
            if (x == 0 || x == w - 1)
                return noise(0xD6D8D0, 6);
            int c = mix(to, from, y / (double) h);
            return Math.floorMod(x * 3 + y * 2 + (y / 2) * x, 5) == 0 ? glow(shade(c, 70)) : glow(noise(shade(c, -30), 6));
        };
    }

    static void fang(Part p, Painter inlay, boolean big)
    {
        if (big)
        {
            up(p, 5, 6, 1, 0.1f, inlay);
            up(at(p, 0, -5.8, 0, 0, 0, 0), 7, 6, 1, 0.08f, inlay);
            up(at(p, 0, -11.6, 0, 0, 0, 0), 5, 5, 1, 0.05f, inlay);
            up(at(p, 0, -16.4, 0, 0, 0, 0), 3, 4, 1, 0f, inlay);
            up(at(p, 0, -20.2, 0, 0, 0, 0), 1, 3, 1, 0f, SILVER);
            up(at(p, 3, -7, 0, 0, 0, 40), 1, 4, 1, 0f, SILVER);
        }
        else
        {
            up(p, 3, 5, 1, 0.05f, inlay);
            up(at(p, 0, -4.8, 0, 0, 0, 0), 2, 3, 1, 0f, SILVER);
            up(at(p, 0, -7.6, 0, 0, 0, 0), 1, 2, 1, 0f, SILVER);
        }
    }

    static void twinFangs(Part root)
    {
        rod(root, -3, 2, 7, 2, 0f, wrap(0x2C5A78, 0x1A3448));
        rod(root, -4, 3, 1, 3, 0f, BRONZE);
        rod(root, 4, 3, 1, 3, 0f, BRONZE);
        // Argola de bronze entre o cabo e a lâmina, com a engrenagem de lado.
        ring(root, 0, -8, 3.4, 10, 3, 1, 2, 0f, BRONZE);
        for (int i = 0; i < 5; i++)
        {
            double a = 200 + i * 35;
            up(at(root, Math.sin(rad(a)) * 4, -8 - Math.cos(rad(a)) * 4, 0, 0, 0, a), 1, 2, 1, 0.1f, metal(0x5A4A3A));
        }
        named("orbit0", root, 0, -8, 0, 0, 0, 45).box(-1, -1, -1, 2, 2, 2, 0f, glowing(0xFFC060, 0xE07A20));
        fang(at(root, 0, -11.6, 0, 0, 0, 0), leaf(0x4FA03A, 0xD8781E), true);
        // Corrente saindo do cabo, com a presa menor na ponta.
        Part link = root;
        for (int i = 0; i < 7; i++)
        {
            link = named("chain" + i, link, 0, i == 0 ? 5 : 2.3, 0, 0, 0, i == 0 ? -35 : i < 4 ? -26 : 20);
            Part side = at(link, 0, 0, 0, 0, i % 2 * 90, 0);
            side.box(-1, 0, -0.5f, 1, 3, 1, -0.2f, BRONZE);
            side.box(0, 0, -0.5f, 1, 3, 1, -0.2f, BRONZE);
        }
        Part small = at(link, 0, 2.6, 0, 0, 0, 180);
        rod(small, -1, 2, 1, 2, 0.1f, BRONZE);
        fang(small, leaf(0xD8781E, 0x4FA03A), false);
    }

    // ---------- Raio: Ferrão da Tempestade (katana-libélula) ----------

    static void stormStinger(Part root)
    {
        rod(root, -4, 2, 13, 2, 0f, (f, x, y, w, h) -> {
            int k = Math.floorMod(y + (x == 0 ? 0 : 2), 4);
            return k < 2 ? noise(0x1C1824, 3) : noise(0xD8D4E0, 6);
        });
        rod(root, 9, 3, 2, 3, 0f, SILVER);
        // Guarda: pernas de inseto de prata que abraçam a mão.
        rod(root, -6, 4, 2, 3, 0f, SILVER);
        Painter shell = (f, x, y, w, h) -> noise(y == 0 ? 0xE8F0F4 : 0x9AA6B8, 6);
        for (int s : new int[] {-1, 1})
        {
            Part leg = curve(root, s, -5, s * 75, s * 30, new int[] {2, 2, 1, 1}, 3, 1, 0.1f, shell);
            up(at(leg, 0, -2.6, 0, 0, 0, s * 20), 1, 2, 1, 0f, glowing(0xC83AE0));
            curve(root, s * 0.5, -6, s * 50, s * -30, new int[] {1, 1, 1}, 3, 1, 0.1f, shell);
        }
        // Lâmina curva: cristal violeta translúcido, com o fio quase branco.
        Painter blade = (f, x, y, w, h) -> {
            if (w < 2) return glow(0xF4E0FF);
            if (x == w - 1) return glow(noise(0xF6EAFF, 4));
            if (x == 0) return noise(0x4A1E78, 6);
            return Math.floorMod(x + y * 2, 5) == 0 ? glow(0xC88AFF) : noise(0x8A44D0, 8);
        };
        Part tip = curve(root, 0, -6, 4, -5, new int[] {3, 3, 3, 3, 3, 3, 2, 1}, 4, 1, 0f, blade);
        up(at(tip, 0, -3.6, 0, 0, 0, -8), 1, 2, 1, -0.15f, glowing(0xFFFFFF));
        // Vértebras de cristal nas costas da lâmina.
        for (int i = 0; i < 6; i++)
            up(at(root, -1.6 - i * i * 0.07, -9 - i * 3.3, 0, 0, 0, -48 - i * 5), 1, 3, 1, -i * 0.05f, glowing(0xE8B8FF, 0x9A50E0));
        // Asas de libélula na guarda.
        for (int s : new int[] {-1, 1})
        {
            Part w = named(s > 0 ? "wing_right" : "wing_left", root, 0, -5, s * 1.4, 0, s > 0 ? -90 : 90, 0);
            Painter wing = (f, x, y, a, b) -> f != Face.FRONT && f != Face.BACK ? CLEAR
                    : Math.floorMod(x * 2 + y, 4) == 0 || edge(x, y, a, b) ? glow(0xFFE86A) : Math.floorMod(x + y, 2) == 0 ? glow(0xE0C8FF) : CLEAR;
            up(at(w, 0, 0, 0, 0, 0, 58), 3, 9, 1, -0.4f, wing);
            up(at(w, 0, 0, 0, 0, 0, 95), 2, 7, 1, -0.4f, wing);
        }
        // Fitas no pomo.
        for (int i = 0; i < 2; i++)
        {
            Part r = named("ribbon" + i, root, 0, 11, 0, 0, 0, i == 0 ? 25 : -20);
            r.box(-0.5f, 0, -0.5f, 1, 5, 1, -0.2f, glowing(0xD04AF0, 0x7A2AC0));
            named("ribbon" + (i + 2), r, 0, 4.6, 0, 0, 0, i == 0 ? -30 : 30).box(-0.5f, 0, -0.5f, 1, 5, 1, -0.25f, glowing(0x7A2AC0, 0xF0A0FF));
        }
    }

    // ---------- Gelo: Garra de Espinhos Gélidos ----------

    static void frozenBrambles(Part root)
    {
        Painter plate = (f, x, y, w, h) -> {
            int c = noise(0x1E4A4E, 7);
            if (edge(x, y, w, h)) c = noise(0x3A7A78, 6);
            return Math.floorMod(x * 3 + y * 5, 11) == 0 ? shade(c, 40) : c;
        };
        // Manopla em volta do punho.
        root.box(-3, -2, -3, 6, 5, 6, 0f, plate);
        rod(root, 3, 7, 2, 7, 0f, plate);
        rod(root, 5, 6, 2, 6, 0.3f, metal(0x2A3E44));
        // Joia nas costas da mão.
        at(root, 0, 0.5, 3.4, 0, 0, 45).box(-1.5f, -1.5f, -0.5f, 3, 3, 1, 0f, (f, x, y, w, h) -> glow(noise(x == 1 && y == 1 ? 0xF4FFFF : 0x5AC8F0, 6)));
        Painter claw = (f, x, y, w, h) -> {
            double t = y / (double) Math.max(1, h - 1);
            return t < 0.3 ? glow(0xD8FBFF) : noise(mix(0x58C0C8, 0x1C5258, t), 6);
        };
        Painter chain = metal(0x5A7A80);
        double[][] fingers = {{-2.7, -14, 0}, {-0.9, -4, 0}, {0.9, 5, 0}, {2.7, 15, 0}, {3.2, 60, 1}};
        for (int i = 0; i < fingers.length; i++)
        {
            boolean thumb = fingers[i][2] > 0;
            Part f = named("finger" + i, root, fingers[i][0], thumb ? 1 : -2, thumb ? 0 : -0.5, 0, 0, fingers[i][1]);
            // Elos, falange, elo e a garra: presos por corrente, como um anel de cinco dedos.
            up(f, 1, 3, 1, 0f, chain);
            Part knuckle = at(f, 0, -2.6, 0, 8, 0, 0);
            up(knuckle, 2, thumb ? 2 : 3, 2, 0.1f, plate);
            up(at(knuckle, 0, -1, 1, -60, 0, 0), 1, 2, 1, 0f, claw);
            Part link = named("finger" + (i + 5), knuckle, 0, thumb ? -2 : -3, 0, 10, 0, 0);
            up(link, 1, 2, 1, 0f, chain);
            Part nail = at(link, 0, -1.6, 0, 12, 0, 0);
            up(nail, 2, 4, 2, 0.15f, claw);
            Part nail2 = at(nail, 0, -3.8, 0, 14, 0, 0);
            up(nail2, 1, 4, 1, 0.2f, claw);
            up(at(nail2, 0, -3.8, 0, 12, 0, 0), 1, 2, 1, -0.15f, claw);
        }
        // Sarças de gelo crescendo do bracelete.
        for (int i = 0; i < 6; i++)
        {
            double a = i * 60 + 20;
            Part b = at(root, Math.sin(rad(a)) * 3.4, 4, Math.cos(rad(a)) * 3.4, 0, a, 0);
            up(at(b, 0, 0, 0, -115 - i % 2 * 20, 0, 0), 1, 3 + i % 2, 1, 0f, claw);
        }
    }

    // ---------- Gravidade: Lâmina da Fenda ----------

    static void riftPrism(Part root)
    {
        rod(root, -3, 2, 11, 2, 0f, wrap(0x1A1620, 0x3A3046));
        rod(root, 8, 3, 1, 3, 0f, DARK);
        rod(root, -5, 6, 2, 4, 0f, metal(0x3A1E48));
        rod(root, -6, 4, 1, 3, 0f, metal(0x6A2A80));
        // Lâmina: véus de magenta, ciano e branco torcidos em diagonal.
        Painter veil = (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 2 + y + f.ordinal(), 9);
            int c = k < 2 ? 0xF04AE8 : k < 4 ? 0xD8C8FF : k < 6 ? 0x7AE4F8 : k == 6 ? 0xFFFFFF : 0xA878F0;
            return glow(noise(c, 6));
        };
        Part p = at(root, 0, -5.6, 0, 0, 0, 0);
        int[] w = {3, 4, 4, 5, 4, 5};
        for (int i = 0; i < w.length; i++)
        {
            // Cada gomo gira um pouco: a lâmina parece torcida.
            p = at(p, i % 2 == 0 ? 0.4 : -0.4, i == 0 ? 0 : -3.7, 0, 0, i == 0 ? 0 : 9, i % 2 == 0 ? 4 : -4);
            up(p, w[i], 4, 2, -0.2f + i * 0.01f, veil);
        }
        Painter magenta = glowing(0xFFB0FF, 0xF04AE8, 0xB828C8);
        // Ponta aberta em dois ganchos.
        Part hook = curve(p, 1, -3.4, 10, 28, new int[] {3, 2, 1}, 4, 2, -0.25f, veil);
        up(at(hook, 0, -3.4, 0, 0, 0, 40), 1, 3, 1, 0f, magenta);
        Part hook2 = curve(p, -1, -3.4, -8, -24, new int[] {2, 2}, 4, 2, -0.3f, veil);
        up(at(hook2, 0, -3.4, 0, 0, 0, -45), 1, 4, 1, 0f, magenta);
        // Filetes escorrendo dos lados.
        double[][] drips = {{2, -10, 60, 28}, {-2, -13, -55, -30}, {2.4, -19, 50, 34}, {-2.4, -22, -62, -26}, {2.2, -26, 65, 25}};
        for (double[] d : drips)
            curve(root, d[0], d[1], d[2], d[3] * -1, new int[] {1, 1, 1}, 3, 1, -0.05f, magenta);
        // Cacos soltos, presos só pela gravidade.
        double[][] shards = {{6, -14, 30}, {-6, -18, -20}, {6.5, -24, 50}, {-6.5, -28, 15}, {4.5, -8, -35}};
        for (int i = 0; i < shards.length; i++)
            up(named("orbit" + i, root, shards[i][0], shards[i][1], 0, 0, 0, shards[i][2]), 1 + i % 2, 3, 1, 0f, veil);
    }

    // ---------- Morte: Lança do Halo Carmesim ----------

    static void haloLance(Part root)
    {
        Painter red = (f, x, y, w, h) -> w > 2 && (f == Face.FRONT || f == Face.BACK) && edge(x, y, w, h) ? noise(0x2A0408, 3)
                : Math.floorMod(x * 3 + y * 5, 8) == 0 ? glow(0xFF4A4A) : noise(0xC00E1A, 10);
        Painter hot = glowing(0xFF9A8A, 0xF0202A, 0xB00812);
        rod(root, -14, 2, 24, 2, -0.2f, red);
        // Laços torcidos no cabo.
        for (int i = 0; i < 4; i++)
        {
            double y = 4 - i * 5.2;
            for (int s : new int[] {-1, 1})
            {
                up(at(root, s * 0.6, y, 0, 0, i * 45, s * 38), 1, 3, 1, 0f, red);
                up(at(root, s * 2.2, y - 2.2, 0, 0, i * 45, s * -38), 1, 3, 1, 0f, red);
            }
        }
        // Ponta: um espinho longo com farpas.
        Part tip = at(root, 0, -13, 0, 0, 0, 0);
        up(tip, 3, 5, 3, 0f, red);
        Part t2 = at(tip, 0, -4.8, 0, 0, 0, 0);
        up(t2, 5, 4, 2, 0f, red);
        Part t3 = at(t2, 0, -3.8, 0, 0, 0, 0);
        up(t3, 4, 5, 2, -0.1f, red);
        Part t4 = at(t3, 0, -4.8, 0, 0, 0, 0);
        up(t4, 2, 6, 1, 0.1f, hot);
        up(at(t4, 0, -5.8, 0, 0, 0, 0), 1, 5, 1, 0f, hot);
        for (int s : new int[] {-1, 1})
        {
            up(at(t2, s * 2, -1, 0, 0, 0, s * 125), 1, 5, 1, 0.1f, red);
            up(at(t3, s * 1.6, -2, 0, 0, 0, s * 60), 1, 3, 1, 0f, hot);
        }
        // O halo com espinhos, girando em volta da haste.
        Part halo = named("halo0", root, 0, -11, 0, 8, 0, 0);
        for (int i = 0; i < 12; i++)
        {
            double a = i * 30;
            Part seg = at(halo, Math.sin(rad(a)) * 6, 0, Math.cos(rad(a)) * 6, 0, a, 0);
            seg.box(-2, -1, -1, 4, 2, 2, (i % 2) * 0.02f, red);
            if (i % 2 == 0)
            {
                Part spike = at(seg, 0, 0, 0.6, -90, 0, 0);
                up(spike, 1, i % 4 == 0 ? 5 : 3, 1, 0.1f, hot);
            }
        }
        // Asas rasgadas de osso, com veias de sangue.
        Painter membrane = (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK) return noise(0xB8A898, 6);
            if (y < 2 - x % 2) return CLEAR; // borda rasgada
            return Math.floorMod(x * 4 + y * 3, 9) == 0 ? glow(0xE0202A) : noise(0xD8CCBC, 9);
        };
        for (int s : new int[] {-1, 1})
        {
            Part wing = named(s > 0 ? "wing_right" : "wing_left", root, s, 6, 0, 0, 0, 0);
            for (int i = 0; i < 3; i++)
                up(at(wing, 0, i * 1.2, 0, 0, 0, s * (50 + i * 32)), 3, 9 - i * 2, 1, -0.3f - i * 0.02f, membrane);
        }
        up(at(root, 0, 10, 0, 0, 0, 180), 1, 5, 1, 0.2f, hot);
    }

    // ---------- Natureza: Rosa da Umbra (guarda-chuva que abre em flor) ----------

    static void umbraRose(Part root)
    {
        Painter wood = wrap(0x6A4024, 0x4A2A16);
        rod(root, -26, 1, 32, 1, 0.1f, wood);
        // Cabo em gancho.
        Part hook = curve(root, 0, 5.5, 180, -36, new int[] {2, 2, 2, 2, 1}, 3, 2, -0.2f, wood);
        up(at(hook, 0, -2.6, 0, 0, 0, 0), 1, 1, 1, 0.3f, GOLD);
        rod(root, -5, 2, 1, 2, 0.2f, GOLD);
        // Folhas na base da flor.
        for (int i = 0; i < 4; i++)
            up(at(at(root, 0, -6.5, 0, 0, i * 90 + 22, 0), 0, 0, -0.6, 62, 0, 0), 2, 4, 1, -0.25f,
                    (f, x, y, w, h) -> noise(x == 0 ? 0x4E8A34 : 0x36682A, 7));
        // Ponteira: miolo da rosa que brilha.
        rod(root, -28, 3, 3, 3, 0f, (f, x, y, w, h) -> glow(noise((x + y) % 2 == 0 ? 0xFF5A9A : 0xD0204A, 8)));
        up(at(root, 0, -27.5, 0, 0, 0, 0), 1, 5, 1, 0f, glowing(0xFFE0F4, 0xFF5AB0));
        Painter petal = (f, x, y, w, h) -> {
            int c = mix(0xE02A44, 0x7A0A1E, y / (double) Math.max(1, h - 1));
            if (x == w / 2) c = shade(c, -18);
            return noise(x == 0 || x == w - 1 ? shade(c, 26) : c, 6);
        };
        Painter rim = (f, x, y, w, h) -> {
            if (f != Face.BOTTOM && f != Face.TOP && y == h - 1)
                return x == 0 || x == w - 1 ? CLEAR : glow(noise(0xFF6A8A, 8));
            return petal.paint(f, x, h - 1 - y, w, h);
        };
        // Oito pétalas de fora penduradas da ponteira (o jogo as levanta) e quatro de dentro, menores.
        for (int i = 0; i < 12; i++)
        {
            boolean inner = i >= 8;
            Part hub = at(root, 0, inner ? -26.6 : -25.6, 0, 0, inner ? (i - 8) * 90 + 22 : i * 45, 0);
            Part p = named("petal" + i, hub, 0, 0, -1, -4, 0, 0);
            p.box(inner ? -2 : -3, 0, -0.5f, inner ? 4 : 6, inner ? 5 : 8, 1, -0.25f - i % 2 * 0.04f, petal);
            named("tip" + i, p, 0, inner ? 4.6 : 7.5, 0, 3, 0, 0)
                    .box(inner ? -3 : -5, 0, -0.5f, inner ? 6 : 10, inner ? 4 : 8, 1, -0.25f - i % 2 * 0.04f, rim);
        }
    }

    // ---------- Luz: Machado Vitral ----------

    static final int[] GLASS = {0xF04A5A, 0xFF9A2A, 0xFFE04A, 0x5AD85A, 0x3AC8F0, 0x5A6AF0, 0xC85AF0};

    static void prismAxe(Part root)
    {
        rod(root, -22, 2, 34, 2, 0f, wrap(0x24365A, 0x141E38));
        for (int y : new int[] {-10, 0, 9})
            rod(root, y, 3, 1, 3, 0f, GOLD);
        rod(root, 12, 3, 2, 3, 0f, GOLD);
        up(at(root, 0, -22, 0, 0, 0, 0), 1, 4, 1, 0.3f, GOLD);
        rod(root, -20, 4, 6, 4, 0f, metal(0x20222E));
        for (int side : new int[] {1, -1})
        {
            int n = side > 0 ? 7 : 4, h = side > 0 ? 11 : 6, w = side > 0 ? 4 : 3;
            double open = side > 0 ? 17 : 19;
            for (int i = 0; i < n; i++)
            {
                double a = side * 90 + (i - (n - 1) / 2.0) * open;
                Part panel = at(root, side * 1.2, -17, 0, 0, 0, a);
                int hue = i * (side > 0 ? 1 : 2);
                // Cacos de vidro entre veios de chumbo.
                Painter glass = (f, x, y, pw, ph) -> {
                    if (f != Face.FRONT && f != Face.BACK || x == 0 || y % 4 == 3)
                        return noise(0x181A24, 3);
                    int c = GLASS[Math.floorMod(hue + y / 4 * 2 + (x > pw / 2 ? 1 : 0), 7)];
                    return glow(noise((x + y) % 5 == 0 ? shade(c, 60) : c, 8));
                };
                up(panel, w, h, 1, 0.1f + i % 2 * 0.03f, glass);
                // Aro escuro com o fio de luz.
                Part rim = at(panel, 0, -h + 0.2, 0, 0, 0, 0);
                up(rim, w + (side > 0 ? 1 : 0), 2, 2, i % 2 * 0.03f, (f, x, y, pw, ph) -> f == Face.TOP || y == 0 ? glow(0xFFF6D0) : noise(0x20222E, 4));
            }
        }
        // Lasquinhas de luz soltas.
        for (int i = 0; i < 5; i++)
        {
            int c = GLASS[i];
            named("orbit" + i, root, new double[] {15, 13, 16, -10, 8}[i], new double[] {-27, -6, -16, -23, -31}[i], 0, 0, 0, 45)
                    .box(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.25f, (f, x, y, w, h) -> glow(c));
        }
    }

    // ---------- Ar: Espada-Harpa ----------

    static void windHarp(Part root)
    {
        rod(root, -3, 2, 10, 2, 0f, wrap(0x7A4A38, 0x54301F));
        rod(root, 7, 3, 2, 3, 0f, SILVER);
        up(at(root, 0, 9, 0, 0, 0, 180), 1, 2, 1, 0f, SILVER);
        rod(root, -6, 4, 3, 3, 0f, BRONZE);
        named("orbit0", root, 0, -4.5, -1.8, 0, 0, 45).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.3f, glowing(0x9FF0DC));
        // Guarda em asas.
        Painter feather = (f, x, y, w, h) -> noise(y == 0 ? 0xF0E8E0 : x == w / 2 ? 0xA07860 : 0xC8A892, 6);
        for (int s : new int[] {-1, 1})
        {
            Part wing = named(s > 0 ? "wing_right" : "wing_left", root, s * 1.5, -4.5, 0, 0, 0, 0);
            for (int i = 0; i < 4; i++)
                up(at(wing, 0, i * 0.5, 0, 0, 0, s * (62 + i * 15)), 2, 8 - i * 2, 1, -0.1f - i * 0.03f, feather);
        }
        // As duas metades da lâmina: abrem como uma harpa.
        for (int s : new int[] {-1, 1})
        {
            Painter half = (f, x, y, w, h) -> {
                boolean outer = s > 0 ? x == w - 1 : x == 0;
                if (f != Face.FRONT && f != Face.BACK || w < 2) return noise(0xE4ECEA, 6);
                if (outer) return noise(0xF2FAF8, 4);
                return y % 5 == 2 ? glow(0x9FF0DC) : noise(0x8A4A3A, 9);
            };
            Part rib = named(s > 0 ? "rib_right" : "rib_left", root, s, -6, 0, 0, 0, 0);
            rib.box(-1, -9, -0.5f, 2, 9, 1, 0.1f, half);
            rib.box(s > 0 ? -1 : 0, -18, -0.5f, 1, 9, 1, 0.12f, half);
            rib.box(-1, -14, -0.5f, 2, 5, 1, 0.08f, half);
            rib.box(-1, -23, -0.5f, 2, 5, 1, 0.1f, half);
            rib.box(s > 0 ? -1 : 0, -26, -0.5f, 1, 3, 1, 0.05f, SILVER);
            up(at(rib, s * 0.8, -20, 0, 0, 0, s * 55), 1, 3, 1, 0f, SILVER);
        }
        // Cordas (o jogo estica cada uma até as duas metades) e a fita vermelha no meio.
        for (int i = 0; i < 6; i++)
            named("string" + i, root, 0, -11 - i * 3.2, 0, 0, 0, 0).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, -0.35f, glowing(0xEAFFF8));
        Part v = root;
        for (int i = 0; i < 5; i++)
        {
            v = named("veil" + i, v, 0, i == 0 ? -6 : -3.8, 0, 0, 0, 0);
            up(v, 1, 4, 1, -0.1f, glowing(0xE05A4A, 0xB02A2A));
        }
    }
}

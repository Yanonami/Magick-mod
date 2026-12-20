import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * As armaduras do mod: cada conjunto tem três modelos 3D sobre o corpo do jogador (mesmas partes e pivôs
 * do HumanoidModel): "upper" (capacete na cabeça; peitoral no corpo e braços), "legs" (cinto e saias no
 * corpo; coxas nas pernas) e "feet" (botas nas pernas). Separados porque o jogo mostra o corpo tanto com o
 * peitoral quanto com as calças, e as pernas tanto com as calças quanto com as botas.
 *
 * Nomes de partes animadas pelo jogo (client/armor/ArmorModel): cape, cape2, wing_left, wing_right,
 * tasset_front, tasset_back, plume, flame0..flame9.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Armors.java
 *   java -cp build/tools Armors src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias] [rascunho]
 * Com as duas pastas extras, também desenha cada conjunto inteiro num manequim (prévia de conferência).
 */
public class Armors extends MobKit
{
    interface Dress { void add(Model m); }

    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]);
        File preview = args.length > 2 ? new File(args[2]) : null;
        File scratch = args.length > 3 ? new File(args[3]) : null;
        set("ember_fiend", "EmberFiend", Armors::emberUpper, Armors::emberLegs, Armors::emberFeet, textures, java, preview, scratch);
        set("blood_wraith", "BloodWraith", Armors::wraithUpper, Armors::wraithLegs, Armors::wraithFeet, textures, java, preview, scratch);
        set("void_knight", "VoidKnight", Armors::voidUpper, Armors::voidLegs, Armors::voidFeet, textures, java, preview, scratch);
        set("sun_paladin", "SunPaladin", Armors::sunUpper, Armors::sunLegs, Armors::sunFeet, textures, java, preview, scratch);
        set("storm_wanderer", "StormWanderer", Armors::stormUpper, Armors::stormLegs, Armors::stormFeet, textures, java, preview, scratch);
        set("raven_mantle", "RavenMantle", Armors::ravenUpper, Armors::ravenLegs, Armors::ravenFeet, textures, java, preview, scratch);
        set("frostfur", "Frostfur", Armors::frostUpper, Armors::frostLegs, Armors::frostFeet, textures, java, preview, scratch);
        set("rockbone", "Rockbone", Armors::earthUpper, Armors::earthLegs, Armors::earthFeet, textures, java, preview, scratch);
        set("tidecrest", "Tidecrest", Armors::waterUpper, Armors::waterLegs, Armors::waterFeet, textures, java, preview, scratch);
        set("thornwarden", "Thornwarden", Armors::natureUpper, Armors::natureLegs, Armors::natureFeet, textures, java, preview, scratch);
    }

    static void set(String id, String cls, Dress upper, Dress legs, Dress feet, File textures, File java, File preview, File scratch) throws Exception
    {
        build(model("armor_" + id + "_upper", "Armor" + cls + "Upper", 128, 128, upper), textures, java, null);
        build(model("armor_" + id + "_legs", "Armor" + cls + "Legs", 64, 64, legs), textures, java, null);
        build(model("armor_" + id + "_feet", "Armor" + cls + "Feet", 64, 64, feet), textures, java, null);
        if (preview != null && scratch != null)
        {
            new File(scratch, "entity").mkdirs();
            Model full = skeleton(new Model(id, "Preview" + cls, 256, 256));
            mannequin(full);
            upper.add(full);
            legs.add(full);
            feet.add(full);
            build(full, scratch, scratch, preview);
        }
    }

    static Model model(String id, String cls, int w, int h, Dress dress)
    {
        Model m = skeleton(new Model(id, cls, w, h));
        dress.add(m);
        return m;
    }

    /** As sete partes do HumanoidModel, nos pivôs do jogador. */
    static Model skeleton(Model m)
    {
        m.part("head", null, 0, 0, 0);
        m.part("hat", null, 0, 0, 0);
        m.part("body", null, 0, 0, 0);
        m.part("right_arm", null, -5, 2, 0);
        m.part("left_arm", null, 5, 2, 0);
        m.part("right_leg", null, -1.9f, 12, 0);
        m.part("left_leg", null, 1.9f, 12, 0);
        return m;
    }

    /** O corpo do jogador em cinza, só para a prévia. */
    static void mannequin(Model m)
    {
        Painter skin = (f, x, y, w, h) -> noise(0x9A9490, 3);
        m.get("head").box(-4, -8, -4, 8, 8, 8, skin);
        m.get("body").box(-4, 0, -2, 8, 12, 4, skin);
        m.get("right_arm").box(-3, -2, -2, 4, 12, 4, skin);
        m.get("left_arm").box(-1, -2, -2, 4, 12, 4, skin);
        m.get("right_leg").box(-2, 0, -2, 4, 12, 4, skin);
        m.get("left_leg").box(-2, 0, -2, 4, 12, 4, skin);
    }

    // ---------- ajudas ----------

    /** Caixa espelhada para o lado esquerdo (x trocado de sinal). */
    static void mirror(Part p, float x, float y, float z, int w, int h, int d, float inflate, Painter painter)
    {
        p.box(-x - w, y, z, w, h, d, inflate, painter);
    }

    static Part sidePart(Model m, String name, Part parent, boolean left, float px, float py, float pz, float rx, float ry, float rz)
    {
        return left ? m.part(name, parent, -px, py, pz, rx, -ry, -rz) : m.part(name, parent, px, py, pz, rx, ry, rz);
    }

    static void sideBox(Part p, boolean left, float x, float y, float z, int w, int h, int d, float inflate, Painter painter)
    {
        if (left)
            mirror(p, x, y, z, w, h, d, inflate, painter);
        else
            p.box(x, y, z, w, h, d, inflate, painter);
    }

    static final Map<String, boolean[][]> MASKS = new HashMap<>();

    /** Rachaduras: caminhos aleatórios que descem pela face (mesmo desenho para a mesma face e tamanho). */
    static boolean[][] cracks(String key, int w, int h, int count)
    {
        return MASKS.computeIfAbsent(key + ":" + w + "x" + h, k -> {
            Random r = new Random(k.hashCode());
            boolean[][] m = new boolean[w][h];
            for (int c = 0; c < count; c++)
            {
                int x = r.nextInt(w), y = r.nextInt(Math.max(1, h / 2));
                int len = (w + h) / 2 + r.nextInt(5);
                for (int i = 0; i < len && y < h; i++)
                {
                    if (x >= 0 && x < w)
                        m[x][y] = true;
                    int dir = r.nextInt(5);
                    if (dir < 3) y++;
                    else if (dir == 3) x++;
                    else x--;
                }
            }
            return m;
        });
    }

    static boolean at(boolean[][] m, int x, int y)
    {
        return x >= 0 && y >= 0 && x < m.length && y < m[0].length && m[x][y];
    }

    static boolean near(boolean[][] m, int x, int y)
    {
        return at(m, x - 1, y) || at(m, x + 1, y) || at(m, x, y - 1) || at(m, x, y + 1);
    }

    /** Borda de pano rasgada: alguns pixels da última fileira (ou das duas últimas) somem. */
    static boolean torn(int x, int y, int h, int depth, int seed)
    {
        int cut = Math.floorMod(x * 7 + seed * 13 + (x * x) % 5, depth + 2);
        return y >= h - cut;
    }

    // =====================================================================
    // Fogo: Demônio de Brasa. Placas de obsidiana com rachaduras de lava, chifres, chamas nos ombros.
    // =====================================================================

    static final int OBS = 0x221C22, OBS_LIGHT = 0x3A2E34, OBS_EDGE = 0x4A3A3E, HEAT = 0x5A1A0E;
    static final int LAVA = 0xFF7418, LAVA_CORE = 0xFFD25A, LAVA_DEEP = 0xD8400C;

    static int lava(int x, int y)
    {
        int k = Math.floorMod(x * 3 + y * 5, 7);
        return k == 0 ? LAVA_CORE : k < 4 ? LAVA : LAVA_DEEP;
    }

    static Painter ember(String key, int density)
    {
        return (f, x, y, w, h) -> {
            boolean[][] c = cracks("ember" + key + f, w, h, w * h >= 20 ? Math.max(1, w * h / (density * 5)) : 0);
            if (f != Face.BOTTOM && c[x][y])
                return glow(lava(x, y));
            if (f != Face.BOTTOM && near(c, x, y))
                return noise(HEAT, 4);
            int col = noise(f == Face.TOP ? OBS_LIGHT : OBS, 4);
            if (edge(x, y, w, h))
                col = noise(OBS_EDGE, 3);
            return col;
        };
    }

    static final Painter HORN = (f, x, y, w, h) -> {
        if (f == Face.TOP)
            return glow(LAVA);
        return y == 0 && f != Face.BOTTOM ? noise(0x4A2A24, 4) : noise(0x161216, 3);
    };

    static final Painter FLAME = (f, x, y, w, h) -> {
        if (f == Face.BOTTOM)
            return glow(LAVA_DEEP);
        if (f == Face.TOP)
            return glow(LAVA_CORE);
        double t = h <= 1 ? 1 : y / (double) (h - 1);
        return glow(t < 0.35 ? LAVA_CORE : t < 0.7 ? LAVA : LAVA_DEEP);
    };

    static void emberUpper(Model m)
    {
        Part head = m.get("head");
        // Elmo fechado: viseira com fenda em brasa e grade da boca.
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && (x == 1 || x == 2 || x == 5 || x == 6))
                    return glow(x == 2 || x == 5 ? LAVA_CORE : LAVA);
                if (y == 2 && (x == 2 || x == 5))
                    return noise(OBS_EDGE, 2); // sobrancelha angulosa
                if ((y == 5 || y == 6) && x >= 2 && x <= 5)
                    return x % 2 == 0 ? glow(LAVA_DEEP) : 0x120E12;
                if (x == 3 || x == 4)
                    return y < 3 ? noise(OBS_EDGE, 3) : noise(OBS, 3);
            }
            return ember("helm", 18).paint(f, x, y, w, h);
        });
        // Testa saliente.
        head.box(-4.5f, -6.4f, -5.4f, 9, 1, 1, (f, x, y, w, h) -> noise(OBS_EDGE, 4));
        // Chifres: três segmentos que sobem e se curvam para trás.
        for (boolean left : new boolean[] {false, true})
        {
            String s = left ? "l" : "r";
            Part h1 = sidePart(m, "horn_" + s, head, left, -4.4f, -6.5f, -1.5f, -0.45f, 0, -0.55f);
            h1.box(-1, -4, -1, 2, 4, 2, HORN);
            Part h2 = sidePart(m, "horn_" + s + "2", h1, left, 0, -3.6f, 0, -0.55f, 0, 0.25f);
            h2.box(-1, -3, -1, 2, 3, 2, HORN);
            Part h3 = sidePart(m, "horn_" + s + "3", h2, left, 0, -2.8f, 0, -0.6f, 0, 0.25f);
            h3.box(-0.5f, -3, -0.5f, 1, 3, 1, HORN);
        }
        // Crista de espinhos no topo.
        for (int i = 0; i < 3; i++)
            head.box(-0.5f, -10.6f + i * 0.4f, -2.5f + i * 2.4f, 1, 2, 1, (f, x, y, w, h) -> f == Face.TOP ? glow(LAVA) : noise(OBS_EDGE, 3));

        Part body = m.get("body");
        // Couraça com o núcleo de lava no peito.
        body.box(-4, 0, -2, 8, 12, 4, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                int dx = Math.abs(2 * x - 7), dy = Math.abs(y - 3);
                if (dx + 2 * dy <= 3)
                    return glow(dx + 2 * dy <= 1 ? LAVA_CORE : LAVA);
                if (dx + 2 * dy <= 5)
                    return noise(HEAT, 4);
                if (y == 7 || y == 9)
                    return noise(0x120E12, 2); // placas do abdômen
            }
            return ember("chest", 14).paint(f, x, y, w, h);
        });
        // Espinhos nas costas.
        for (int i = 0; i < 3; i++)
            body.box(-0.5f - (i == 0 ? 0.5f : 0), 1.5f + i * 3.2f, 3, i == 0 ? 2 : 1, 2, 2, (f, x, y, w, h) -> f == Face.BACK ? glow(LAVA) : noise(OBS_EDGE, 3));

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            String s = left ? "l" : "r";
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.0f, ember("arm", 16));
            // Ombreira em duas camadas.
            sideBox(arm, left, -4.5f, -3.6f, -3.5f, 6, 3, 7, 0, ember("pauldron", 12));
            sideBox(arm, left, -5, -1, -3, 2, 3, 6, 0, ember("pauldron2", 10));
            // Lâminas do antebraço.
            sideBox(arm, left, -6, 4.5f, -0.5f, 2, 1, 1, 0, HORN);
            sideBox(arm, left, -6, 7, -0.5f, 2, 1, 1, 0, HORN);
            // Chamas saindo da ombreira (o jogo faz tremular).
            int base = left ? 3 : 0;
            Part f0 = sidePart(m, "flame" + base, arm, left, -2, -3.6f, 0, 0, 0, -0.2f);
            f0.box(-1, -4, -1, 2, 4, 2, FLAME);
            f0.box(-0.5f, -6, -0.5f, 1, 2, 1, FLAME);
            Part f1 = sidePart(m, "flame" + (base + 1), arm, left, -3.5f, -3.6f, -2.2f, -0.2f, 0, -0.35f);
            f1.box(-0.5f, -3, -0.5f, 1, 3, 1, FLAME);
            Part f2 = sidePart(m, "flame" + (base + 2), arm, left, -3.5f, -3.6f, 2.2f, 0.2f, 0, -0.35f);
            f2.box(-0.5f, -3, -0.5f, 1, 3, 1, FLAME);
        }
    }

    static void emberLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> f == Face.FRONT && x >= 4 && x <= 5 ? glow(LAVA) : noise(0x161216, 3));
        Part front = m.part("tasset_front", body, 0, 12, -3.2f);
        front.box(-3, 0, -0.5f, 6, 4, 1, ember("tasset", 8));
        Part back = m.part("tasset_back", body, 0, 12, 3.2f);
        back.box(-3, 0, -0.5f, 6, 4, 1, ember("tasset", 8));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 7, 4, 0.55f, ember("thigh", 12));
            // Joelheira com espinho.
            leg.box(-2, 5.5f, -3.2f, 4, 3, 1, ember("knee", 6));
            leg.box(-0.5f, 6, -4.4f, 1, 1, 1, HORN);
        }
    }

    static void emberFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.0f, ember("greave", 12));
            leg.box(-2, 10.5f, -4.4f, 4, 2, 1, 0.25f, ember("toe", 6));
            leg.box(-0.5f, 11, 3, 1, 1, 2, HORN);
            Part flame = sidePart(m, "flame" + (left ? 1 : 0), leg, left, -2.6f, 6.5f, 0, 0, 0, -0.3f);
            flame.box(-0.5f, -3, -0.5f, 1, 3, 1, FLAME);
        }
    }

    // =====================================================================
    // Morte: Espectro de Sangue. Capuz e casaco negros com veios de sangue, capa rasgada e asas pálidas
    // com veias vermelhas.
    // =====================================================================

    static final int CLOTH = 0x18131A, CLOTH_LIGHT = 0x2A2129, CLOTH_DARK = 0x0C090D, BLOOD_DIM = 0x5E0E16;
    static final int BLOOD_GLOW = 0xE0162A, BLOOD_CORE = 0xFF5A5A;
    static final int FEATHER = 0xD6CDCA, FEATHER_DARK = 0xA2938F, FEATHER_TIP = 0x6E6260;

    static Painter cloth(String key, int veins)
    {
        return (f, x, y, w, h) -> {
            boolean[][] c = cracks("cloth" + key + f, w, h, veins);
            if (veins > 0 && f != Face.BOTTOM && f != Face.TOP && c[x][y])
                return y % 4 == 0 ? glow(BLOOD_GLOW) : BLOOD_DIM;
            int col = noise(CLOTH, 3);
            if (x % 3 == 1 && f != Face.TOP && f != Face.BOTTOM)
                col = noise(CLOTH_DARK, 2); // dobras
            if (f == Face.TOP)
                col = noise(CLOTH_LIGHT, 3);
            return col;
        };
    }

    static Painter ragged(String key, int veins, int depth)
    {
        Painter base = cloth(key, veins);
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return CLEAR;
            if (f != Face.TOP && torn(x, y, h, depth, key.length()))
                return CLEAR;
            return base.paint(f, x, y, w, h);
        };
    }

    /**
     * Asa: plano fino (só frente e costas) recortado em forma de asa, com penas e veias de sangue.
     * {@code rootLeft}: na face da frente, a raiz da asa fica no lado esquerdo da textura.
     */
    static Painter wing(boolean rootLeft)
    {
        return (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK)
                return CLEAR;
            boolean left = (f == Face.FRONT) == rootLeft;
            int u = left ? x : w - 1 - x; // distância da raiz
            double top = 9 - u * 0.6;
            double bottom = h - 1 - u * 0.45 - (u % 3 == 2 ? 2.5 : 0);
            if (y < top || y > bottom || (u < 2 && (y < 8 || y > 18)))
                return CLEAR;
            // veias saindo da raiz
            for (int i = 0; i < 4; i++)
            {
                double vy = 12 + i * 1.8 + u * (i - 1.4) * 0.5;
                if (Math.abs(y - vy) < 0.5 && u > 1 && (u + i) % 7 != 0)
                    return glow(u < 5 ? BLOOD_CORE : BLOOD_GLOW);
            }
            double depth = (y - top) / Math.max(1, bottom - top);
            int col = depth > 0.78 ? FEATHER_TIP : depth > 0.55 ? FEATHER_DARK : FEATHER;
            if ((u + y / 2) % 3 == 0)
                col = shade(col, -18); // linhas das penas
            return noise(col, 4);
        };
    }

    static void wraithUpper(Model m)
    {
        Part head = m.get("head");
        // Capuz fundo: só os olhos em brasa (e lágrimas de sangue) aparecem.
        head.box(-4, -8, -4, 8, 8, 8, 1.25f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && !edge(x, y, w, h))
            {
                if (y == 3 && (x == 2 || x == 5))
                    return glow(BLOOD_CORE);
                if (y == 3 && (x == 1 || x == 6))
                    return glow(BLOOD_GLOW);
                if ((y == 4 || y == 5) && (x == 2 || x == 5) && (y == 4 || x == 5))
                    return glow(BLOOD_DIM);
                return noise(0x060406, 2);
            }
            return cloth("hood", 0).paint(f, x, y, w, h);
        });
        // Ponta do capuz caída para trás.
        Part tip = m.part("hood_tip", head, 0, -9, 2.5f, 0.7f, 0, 0);
        tip.box(-2, -1, 0, 4, 2, 4, cloth("tip", 0));

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.05f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && (x == 3 || x == 4) && y > 1)
                return y % 3 == 0 ? noise(0x6A5A50, 3) : noise(CLOTH_DARK, 2); // fecho
            return cloth("coat", 1).paint(f, x, y, w, h);
        });
        // Manto curto nos ombros.
        body.box(-5.5f, -0.6f, -3.3f, 11, 3, 7, ragged("mantle", 1, 1));
        // Capa em duas partes (balançam).
        Part cape = m.part("cape", body, 0, 0.5f, 3.4f);
        cape.box(-5, 0, 0, 10, 14, 1, (f, x, y, w, h) -> f == Face.BOTTOM ? CLEAR : cloth("cape", 2).paint(f, x, y, w, h));
        Part cape2 = m.part("cape2", cape, 0, 14, 0);
        cape2.box(-5, 0, 0, 10, 6, 1, ragged("cape2", 1, 3));
        // Asas pálidas com veias de sangue.
        Part wl = m.part("wing_left", body, 1.5f, 2, 4.6f, 0, -0.4f, -0.2f);
        wl.box(0, -15, 0, 20, 27, 1, wing(true));
        Part wr = m.part("wing_right", body, -1.5f, 2, 4.6f, 0, 0.4f, 0.2f);
        wr.box(-20, -15, 0, 20, 27, 1, wing(false));

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.05f, cloth("sleeve", 1));
            // Punho largo e rasgado.
            sideBox(arm, left, -3.5f, 6.5f, -2.5f, 5, 4, 5, 0.75f, ragged("cuff", 1, 1));
            // Tira de sangue no braço.
            sideBox(arm, left, -3, 2, -2, 4, 1, 4, 1.2f, (f, x, y, w, h) -> x % 2 == 0 ? glow(BLOOD_GLOW) : BLOOD_DIM);
        }
    }

    static void wraithLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> y == 0 && x % 3 == 0 ? glow(BLOOD_GLOW) : noise(0x4A0A12, 4));
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-2.5f, 0, -0.5f, 5, 10, 1, ragged("sash", 2, 2));
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3.5f, 0, -0.5f, 7, 9, 1, ragged("sash2", 1, 2));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 12, 4, 0.5f, (f, x, y, w, h) -> y == 3 || y == 7 ? noise(0x3A2A22, 3) : cloth("pants", 1).paint(f, x, y, w, h));
        }
    }

    static void wraithFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 7, -2, 4, 5, 4, 0.9f, (f, x, y, w, h) -> {
                if (y == 1 && f != Face.TOP && f != Face.BOTTOM)
                    return x % 2 == 0 ? glow(BLOOD_GLOW) : BLOOD_DIM;
                return noise(f == Face.TOP ? 0x2A2026 : 0x140F12, 3);
            });
            leg.box(-1.5f, 10.5f, -4.2f, 3, 2, 1, 0.2f, (f, x, y, w, h) -> noise(0x140F12, 3));
        }
    }

    // =====================================================================
    // Gravidade: Cavaleiro do Vazio. Aço escuro com fios de prata, elmo de crista curva, ombreiras
    // pesadas em camadas, o anel do vazio no peito e capa rasgada.
    // =====================================================================

    static final int STEEL = 0x2C2A36, STEEL_LIGHT = 0x403D4E, STEEL_DARK = 0x18171F, SILVER = 0x8E89A6;
    static final int VOID = 0xA860FF, VOID_CORE = 0xE6CCFF, VOID_DEEP = 0x5A24A8;

    static Painter steel(boolean trim)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return noise(STEEL_DARK, 3);
            if (trim && y == 0 && f != Face.TOP)
                return noise(SILVER, 6);
            if (edge(x, y, w, h))
                return noise(STEEL_LIGHT, 3);
            int col = noise(f == Face.TOP ? STEEL_LIGHT : STEEL, 4);
            if (y == 1 && f != Face.TOP)
                col = shade(col, 12);
            return col;
        };
    }

    static final Painter VOID_GLOW = (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? VOID : VOID_CORE);

    static void voidUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && (x == 1 || x == 2 || x == 5 || x == 6))
                    return glow(x == 2 || x == 5 ? VOID_CORE : VOID);
                if (x == 3 || x == 4)
                    return y == 0 ? noise(SILVER, 4) : noise(STEEL_LIGHT, 3); // nervura do meio
                if (y >= 5 && y <= 6 && (x + y) % 2 == 0)
                    return 0x0A090E; // furos de respiro
            }
            return steel(true).paint(f, x, y, w, h);
        });
        // Crista curva, da testa para trás.
        Part c1 = m.part("crest", head, 0, -9, -3, -0.25f, 0, 0);
        c1.box(-0.5f, -4, -1.5f, 1, 4, 3, steel(true));
        Part c2 = m.part("crest2", c1, 0, -3.6f, 0, -0.65f, 0, 0);
        c2.box(-0.5f, -4, -1.5f, 1, 4, 3, steel(true));
        Part c3 = m.part("crest3", c2, 0, -3.6f, 0, -0.75f, 0, 0);
        c3.box(-0.5f, -4, -1, 1, 4, 2, (f, x, y, w, h) -> y == 0 ? glow(VOID) : noise(SILVER, 5));
        // Chifres curtos apontados para a frente.
        for (boolean left : new boolean[] {false, true})
        {
            Part horn = sidePart(m, "horn_" + (left ? "l" : "r"), head, left, -5, -5.5f, -1.5f, -0.35f, 0.35f, 0);
            horn.box(-0.5f, -0.5f, -4, 1, 1, 4, (f, x, y, w, h) -> noise(SILVER, 6));
        }

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                int d = Math.abs(2 * x - 7) / 2 + Math.abs(y - 4);
                if (d == 3)
                    return glow(VOID); // o losango do vazio
                if (d <= 1)
                    return glow(d == 0 ? VOID_CORE : VOID_DEEP);
                if (y == 9 || y == 11)
                    return noise(STEEL_DARK, 2);
            }
            return steel(true).paint(f, x, y, w, h);
        });
        Part cape = m.part("cape", body, 0, 0.3f, 3.2f);
        cape.box(-4.5f, 0, 0, 9, 14, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return CLEAR;
            if (f == Face.BACK && Math.abs(x - 4) + Math.abs(y - 6) == 3)
                return glow(VOID_DEEP); // runa da gravidade
            return noise(x % 3 == 0 ? 0x16121E : 0x201A2A, 3);
        });
        Part cape2 = m.part("cape2", cape, 0, 14, 0);
        cape2.box(-4.5f, 0, 0, 9, 7, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM || (f != Face.TOP && torn(x, y, h, 3, 4)))
                return CLEAR;
            return noise(x % 3 == 0 ? 0x16121E : 0x201A2A, 3);
        });

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.0f, steel(false));
            // Ombreira pesada em três camadas, com espinho.
            sideBox(arm, left, -4.5f, -3.6f, -3.5f, 6, 3, 7, 0, steel(true));
            sideBox(arm, left, -5, -1.1f, -3.2f, 3, 3, 6, 0, steel(true));
            sideBox(arm, left, -5.3f, 1.4f, -2.8f, 2, 2, 5, 0, steel(true));
            sideBox(arm, left, -3, -5.6f, -0.5f, 1, 2, 1, 0, (f, x, y, w, h) -> noise(SILVER, 5));
            // Punho largo da manopla, com uma pedra do vazio.
            sideBox(arm, left, -4.5f, 6, -3.5f, 7, 2, 7, 0, (f, x, y, w, h) -> {
                if (f == Face.FRONT && y == 0 && (x == 3))
                    return glow(VOID);
                return steel(true).paint(f, x, y, w, h);
            });
        }
    }

    static void voidLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && (x == 4 || x == 5))
                return noise(SILVER, 5); // fivela
            return noise(0x1E1A16, 3);
        });
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-3.5f, 0, -0.5f, 7, 5, 1, (f, x, y, w, h) -> y == 2 ? noise(STEEL_DARK, 2) : steel(true).paint(f, x, y, w, h));
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3.5f, 0, -0.5f, 7, 5, 1, steel(true));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 7, 4, 0.55f, steel(false));
            leg.box(-2.5f, 5.3f, -3.3f, 5, 3, 1, steel(true));
            leg.box(-0.5f, 6, -4.5f, 1, 1, 1, (f, x, y, w, h) -> glow(VOID));
        }
    }

    static void voidFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.0f, steel(true));
            leg.box(-1.5f, 11, -5, 3, 1, 2, 0.25f, steel(false));
            leg.box(-2.5f, 6.5f, -3.4f, 5, 2, 1, steel(true));
        }
    }

    // =====================================================================
    // Luz: Paladino Solar. Placas brancas com friso dourado, cruz no elmo, auréola, o sol no peito e
    // capa branca de barra dourada.
    // =====================================================================

    static final int WHITE = 0xE2E0DA, WHITE_LIGHT = 0xF6F6F2, WHITE_SHADE = 0xB2AEA6, GOLD = 0xDDAE3E, GOLD_DARK = 0x9A7020;
    static final int SUN = 0xFFE070, SUN_CORE = 0xFFFFE0;

    static Painter white(boolean trim)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return noise(WHITE_SHADE, 3);
            if (trim && y == 0 && f != Face.TOP)
                return noise(GOLD, 6);
            if (trim && y == h - 1 && h > 2 && f != Face.TOP)
                return noise(GOLD_DARK, 4);
            int c = noise(f == Face.TOP ? WHITE_LIGHT : WHITE, 3);
            if (edge(x, y, w, h))
                c = shade(c, -14);
            return c;
        };
    }

    static final Painter GOLDEN = (f, x, y, w, h) -> noise(f == Face.TOP || y == 0 ? 0xF0C858 : GOLD, 5);
    static final Painter HALO = (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? SUN : SUN_CORE);

    static void sunUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && (x == 1 || x == 2 || x == 5 || x == 6))
                    return glow(x == 2 || x == 5 ? SUN_CORE : SUN);
                if (y == 3)
                    return 0x2A2622; // a fenda
                if ((x == 3 || x == 4) && y != 3 || y == 2)
                    return noise(GOLD, 5); // a cruz dourada
            }
            return white(true).paint(f, x, y, w, h);
        });
        // Auréola inclinada sobre a cabeça.
        Part halo = m.part("halo", head, 0, -11.5f, 1, -0.3f, 0, 0);
        halo.box(-3, 0, -4, 6, 1, 1, HALO);
        halo.box(-3, 0, 3, 6, 1, 1, HALO);
        halo.box(-4, 0, -3, 1, 1, 6, HALO);
        halo.box(3, 0, -3, 1, 1, 6, HALO);
        // Asinhas douradas dos lados do elmo.
        for (boolean left : new boolean[] {false, true})
        {
            Part fin = sidePart(m, "fin_" + (left ? "l" : "r"), head, left, -5, -5, 0.5f, -0.35f, 0, -0.35f);
            fin.box(-0.5f, -5, -1, 1, 5, 3, white(true));
            fin.box(-0.5f, -7, 0, 1, 2, 2, GOLDEN);
        }

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                double d = Math.hypot(x - 3.5, y - 4);
                if (d < 1.6)
                    return glow(d < 0.8 ? SUN_CORE : SUN);
                if ((x == 3 || x == 4) && Math.abs(y - 4) <= 3 || y == 4 && d <= 3.6)
                    return glow(SUN);
                if (d < 3.6 && (x + y) % 2 == 0)
                    return noise(GOLD, 4);
            }
            return white(true).paint(f, x, y, w, h);
        });
        Part cape = m.part("cape", body, 0, 0.3f, 3.2f);
        cape.box(-4.5f, 0, 0, 9, 14, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return CLEAR;
            if (x == 0 || x == w - 1)
                return noise(GOLD, 4);
            if (f == Face.BACK && Math.hypot(x - 4, y - 5) < 1.6)
                return noise(GOLD, 4);
            return noise(x % 3 == 0 ? 0xD6D4CE : 0xEDEBE6, 3);
        });
        Part cape2 = m.part("cape2", cape, 0, 14, 0);
        cape2.box(-4.5f, 0, 0, 9, 7, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return CLEAR;
            if (x == 0 || x == w - 1 || y == h - 1)
                return noise(GOLD, 4);
            return noise(x % 3 == 0 ? 0xD6D4CE : 0xEDEBE6, 3);
        });

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.0f, white(false));
            sideBox(arm, left, -4.5f, -3.6f, -3.5f, 6, 3, 7, 0, white(true));
            sideBox(arm, left, -5, -1.1f, -3, 3, 2, 6, 0, white(true));
            sideBox(arm, left, -3.5f, -5.6f, -1.5f, 1, 2, 3, 0, GOLDEN);
            sideBox(arm, left, -4.5f, 6, -3.5f, 7, 2, 7, 0, white(true));
        }
    }

    static void sunLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> f == Face.FRONT && (x == 4 || x == 5) ? glow(SUN) : noise(GOLD_DARK, 4));
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-2.5f, 0, -0.5f, 5, 9, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return CLEAR;
            if (x == 0 || x == w - 1 || y == h - 1)
                return noise(GOLD, 4);
            if (Math.abs(x - 2) + Math.abs(y - 3) <= 1)
                return glow(SUN);
            return noise(0xEDEBE6, 3);
        });
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3, 0, -0.5f, 6, 8, 1, (f, x, y, w, h) -> f == Face.BOTTOM ? CLEAR : x == 0 || x == w - 1 || y == h - 1 ? noise(GOLD, 4) : noise(0xEDEBE6, 3));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 7, 4, 0.55f, white(false));
            leg.box(-2, 5.5f, -3.2f, 4, 3, 1, white(true));
        }
    }

    static void sunFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.0f, white(true));
            leg.box(-2, 10.5f, -4.4f, 4, 2, 1, 0.25f, GOLDEN);
        }
    }

    // =====================================================================
    // Raio: Andarilho da Tempestade. Chapéu de palha cônico, casaco longo azul-noite com alamares, faixa
    // amarela, mochila com para-raios (faísca na ponta) e espada nas costas.
    // =====================================================================

    static final int NAVY = 0x26304A, NAVY_LIGHT = 0x3A4766, NAVY_DARK = 0x161C2C, STRAW = 0xD2B26A, STRAW_DARK = 0x9A7A3A;
    static final int STRAW_LIGHT = 0xEAD49A, SASH = 0xD8B820, SPARK = 0xFFF06A, SPARK_CORE = 0xFFFFFF, COPPER = 0xC07A44, WOOD = 0x6A4A2A;

    static final Painter STRAW_P = (f, x, y, w, h) -> {
        if (f == Face.BOTTOM)
            return noise(STRAW_DARK, 4);
        int c = (x + (f == Face.TOP ? y : 0)) % 2 == 0 ? STRAW : STRAW_LIGHT;
        if (f == Face.TOP && (Math.abs(x - w / 2) + Math.abs(y - h / 2)) % 3 == 0)
            c = STRAW_DARK; // trama em anéis
        return noise(c, 5);
    };

    static Painter coat(boolean hem)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return hem ? CLEAR : noise(NAVY_DARK, 3);
            if (hem && y == h - 1)
                return noise(SASH, 4);
            int c = noise(f == Face.TOP ? NAVY_LIGHT : NAVY, 3);
            if (x % 4 == 0 && f != Face.TOP)
                c = noise(NAVY_DARK, 2);
            return c;
        };
    }

    static final Painter SPARK_P = (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? SPARK : SPARK_CORE);

    static void stormUpper(Model m)
    {
        Part head = m.get("head");
        // Máscara de pano: só os olhos elétricos.
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 4 && (x == 2 || x == 5))
                return glow(SPARK_CORE);
            if (f == Face.FRONT && y == 4 && (x == 1 || x == 6))
                return glow(SPARK);
            if (f == Face.FRONT && y >= 5 && y % 2 == 1)
                return noise(NAVY_LIGHT, 3);
            return coat(false).paint(f, x, y, w, h);
        });
        // Chapéu de palha em camadas.
        head.box(-8, -9.6f, -8, 16, 1, 16, STRAW_P);
        head.box(-6, -10.6f, -6, 12, 1, 12, (f, x, y, w, h) -> f != Face.TOP && f != Face.BOTTOM ? noise(SASH, 4) : STRAW_P.paint(f, x, y, w, h));
        head.box(-4, -11.6f, -4, 8, 1, 8, STRAW_P);
        head.box(-2, -12.6f, -2, 4, 1, 4, STRAW_P);
        head.box(-0.5f, -14.4f, -0.5f, 1, 2, 1, (f, x, y, w, h) -> y == 0 ? glow(SPARK) : noise(COPPER, 5));
        // Talismã pendurado na aba, atrás.
        Part charm = m.part("plume", head, 0, -9, 7.5f);
        charm.box(-0.5f, 0, -0.5f, 1, 4, 1, (f, x, y, w, h) -> noise(0xA02020, 4));
        charm.box(-1, 4, -0.5f, 2, 3, 1, (f, x, y, w, h) -> (f == Face.FRONT || f == Face.BACK) && y == 1 ? glow(SPARK) : noise(0xE8E0C8, 3));

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.05f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && (y == 2 || y == 4 || y == 6) && (x == 2 || x == 5))
                return noise(0xD8CCA8, 3); // alamares
            if (f == Face.FRONT && (y == 2 || y == 4 || y == 6) && (x == 3 || x == 4))
                return noise(0x8A7A5A, 3);
            return coat(false).paint(f, x, y, w, h);
        });
        // Faixa amarela com o nó do lado.
        body.box(-5, 9, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> noise(x % 3 == 0 ? 0xB89A18 : SASH, 4));
        body.box(3.5f, 10, -3.6f, 2, 3, 1, (f, x, y, w, h) -> noise(SASH, 4));
        // Abas do casaco (balançam com o passo).
        Part front = m.part("tasset_front", body, 0, 11.5f, -3.2f);
        front.box(-4, 0, -0.5f, 8, 9, 1, coat(true));
        Part back = m.part("tasset_back", body, 0, 11.5f, 3.2f);
        back.box(-4, 0, -0.5f, 8, 10, 1, coat(true));
        // Mochila de madeira, para-raios de cobre e a espada atravessada.
        body.box(-3.5f, 1, 3.2f, 7, 7, 3, (f, x, y, w, h) -> edge(x, y, w, h) ? noise(WOOD, 5) : noise(0x4A3626, 4));
        body.box(2, -9, 4.5f, 1, 11, 1, (f, x, y, w, h) -> y % 3 == 0 ? noise(0xE09A60, 4) : noise(COPPER, 5));
        body.box(1.5f, -6, 4, 2, 1, 2, (f, x, y, w, h) -> noise(COPPER, 5));
        body.box(1.5f, -3, 4, 2, 1, 2, (f, x, y, w, h) -> noise(COPPER, 5));
        Part spark = m.part("flame0", body, 2.5f, -9, 5);
        spark.box(-1, -2, -1, 2, 2, 2, SPARK_P);
        Part sword = m.part("sword", body, 0, 4.5f, 6.6f, 0, 0, 0.95f);
        sword.box(-0.5f, -10, -0.5f, 1, 14, 1, (f, x, y, w, h) -> y < 2 ? noise(0x3A3A40, 3) : noise(0xC8CCD4, 4));
        sword.box(-0.5f, 4, -0.5f, 1, 5, 1, (f, x, y, w, h) -> y % 2 == 0 ? noise(0x8A1A1A, 4) : noise(0x2A2020, 3));
        sword.box(-1.5f, 3.5f, -0.5f, 3, 1, 1, (f, x, y, w, h) -> noise(SASH, 4));

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.05f, coat(false));
            sideBox(arm, left, -3.5f, 6, -2.5f, 5, 4, 5, 0.8f, coat(true));
            // Ombreira laqueada.
            sideBox(arm, left, -4.5f, -3.4f, -3, 5, 2, 6, 0, (f, x, y, w, h) -> y == h - 1 && f != Face.TOP ? noise(SASH, 4) : noise(0x1E2638, 3));
        }
    }

    static Painter wraps(int band)
    {
        return (f, x, y, w, h) -> y % 3 == 0 && f != Face.TOP && f != Face.BOTTOM ? noise(band, 4) : noise(NAVY_DARK, 3);
    }

    static void stormLegs(Model m)
    {
        for (boolean left : new boolean[] {false, true})
            m.get(left ? "left_leg" : "right_leg").box(-2, 0, -2, 4, 12, 4, 0.5f, wraps(0x7A8296));
    }

    static void stormFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 7, -2, 4, 5, 4, 0.9f, (f, x, y, w, h) -> y >= 3 ? STRAW_P.paint(f, x, y, w, h) : wraps(0xB8B0A0).paint(f, x, y, w, h));
            leg.box(-1.5f, 10.5f, -4.2f, 3, 2, 1, 0.2f, STRAW_P);
        }
    }

    // =====================================================================
    // Ar: Manto do Corvo. Capuz de penas com máscara de bico, gola e capa longa de penas azul-noite,
    // couro com fivelas e garras de prata nas botas.
    // =====================================================================

    static final int RAVEN = 0x1C2232, RAVEN_MID = 0x2A3650, RAVEN_BLUE = 0x46628E, RAVEN_SHINE = 0x7896C2;
    static final int LEATHER = 0x3A2E26, LEATHER_DARK = 0x241C18, WIND = 0xB8F0E6, WIND_CORE = 0xF0FFFC, CLAW = 0xA8B0BC;

    static Painter feathers(int depth)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return depth > 0 ? CLEAR : noise(RAVEN, 3);
            if (depth > 0 && f != Face.TOP && torn(x, y, h, depth, w))
                return CLEAR;
            // penas compridas lado a lado, com as pontas desencontradas
            int col = x / 2, tip = Math.floorMod(y + col * 3, 5);
            int c = x % 2 == 0 ? RAVEN_BLUE : RAVEN_MID;
            if (tip == 0)
                c = RAVEN;
            else if (tip == 1 && x % 2 == 0)
                c = RAVEN_SHINE;
            return noise(c, 3);
        };
    }

    static final Painter LEATHER_P = (f, x, y, w, h) -> noise(f == Face.TOP ? 0x4A3A30 : y % 5 == 4 ? LEATHER_DARK : LEATHER, 3);
    static final Painter CLAW_P = (f, x, y, w, h) -> noise(CLAW, 6);

    static void ravenUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.2f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && !edge(x, y, w, h))
            {
                if (y == 3 && (x == 2 || x == 5))
                    return glow(WIND_CORE);
                if (y == 3 && (x == 1 || x == 6))
                    return glow(WIND);
                return noise(0x14121A, 2); // máscara
            }
            return feathers(0).paint(f, x, y, w, h);
        });
        // Bico da máscara, um pouco caído.
        Part beak = m.part("beak", head, 0, -3.5f, -5.2f, 0.25f, 0, 0);
        beak.box(-1.5f, -1, -3, 3, 2, 3, (f, x, y, w, h) -> noise(f == Face.TOP ? 0x4A4A56 : 0x2A2A32, 3));
        beak.box(-1, -0.5f, -5, 2, 1, 2, (f, x, y, w, h) -> noise(0x2A2A32, 3));
        // Penacho de penas para trás.
        Part plume = m.part("plume", head, 0, -8.6f, 2.5f, 0.5f, 0, 0);
        plume.box(-1.5f, -0.5f, 0, 3, 1, 6, feathers(0));
        Part plume2 = m.part("plume2", head, 0, -7.2f, 4, 0.2f, 0, 0);
        plume2.box(-1, -0.5f, 0, 2, 1, 4, feathers(0));

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.05f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x == (y + 1) * 8 / 13)
                return y == 6 ? noise(0xB0B8C4, 4) : noise(LEATHER_DARK, 2); // correia cruzada
            return LEATHER_P.paint(f, x, y, w, h);
        });
        body.box(-6, -1, -4, 12, 4, 8, feathers(1));
        Part cape = m.part("cape", body, 0, 0.5f, 4.2f);
        cape.box(-5.5f, 0, 0, 11, 14, 1, (f, x, y, w, h) -> f == Face.BOTTOM ? CLEAR : feathers(0).paint(f, x, y, w, h));
        Part cape2 = m.part("cape2", cape, 0, 14, 0);
        cape2.box(-5.5f, 0, 0, 11, 7, 1, (f, x, y, w, h) -> f == Face.BOTTOM ? CLEAR : feathers(0).paint(f, x, y, w, h));
        Part cape3 = m.part("cape3", cape2, 0, 7, 0);
        cape3.box(-5, 0, 0, 10, 4, 1, feathers(3));

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.05f, LEATHER_P);
            sideBox(arm, left, -4.8f, -3.4f, -3.6f, 6, 4, 7, 0, feathers(1));
            sideBox(arm, left, -5.2f, 0, -3.2f, 3, 3, 6, 0, feathers(1));
            sideBox(arm, left, -3, 5, -2, 4, 1, 4, 1.25f, (f, x, y, w, h) -> x == 1 ? noise(0xB0B8C4, 4) : noise(LEATHER_DARK, 2));
        }
    }

    static void ravenLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> f == Face.FRONT && (x == 4 || x == 5) ? noise(0xB0B8C4, 4) : noise(LEATHER_DARK, 3));
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-3, 0, -0.5f, 6, 8, 1, feathers(2));
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3.5f, 0, -0.5f, 7, 9, 1, feathers(2));
        for (boolean left : new boolean[] {false, true})
            m.get(left ? "left_leg" : "right_leg").box(-2, 0, -2, 4, 12, 4, 0.5f, LEATHER_P);
    }

    static void ravenFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 7, -2, 4, 5, 4, 0.9f, (f, x, y, w, h) -> y == 1 ? noise(0xB0B8C4, 4) : noise(LEATHER_DARK, 3));
            leg.box(-1.6f, 11, -4.6f, 1, 1, 2, CLAW_P);
            leg.box(0.6f, 11, -4.6f, 1, 1, 2, CLAW_P);
            leg.box(-0.5f, 11, 2.8f, 1, 1, 2, CLAW_P);
        }
    }

    // =====================================================================
    // Gelo: Cavaleiro da Geada. Aço azulado, coroa de cristais de gelo, gola de pele branca, lascas de
    // gelo nas ombreiras e capa azul com barra de pele.
    // =====================================================================

    static final int ISTEEL = 0x9EB0C4, ISTEEL_LIGHT = 0xD2DEEA, ISTEEL_DARK = 0x5E6E84, FUR = 0xECEBE6, FUR_SHADE = 0xC4C3BA;
    static final int ICE = 0x8ADCFF, ICE_CORE = 0xE6FBFF, ICE_DEEP = 0x3A8AC8;

    static Painter icesteel(boolean trim)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return noise(ISTEEL_DARK, 3);
            if (trim && y == 0 && f != Face.TOP)
                return noise(ISTEEL_LIGHT, 4);
            int c = noise(f == Face.TOP ? ISTEEL_LIGHT : ISTEEL, 4);
            if (edge(x, y, w, h))
                c = noise(ISTEEL_DARK, 3);
            return c;
        };
    }

    static Painter fur(int depth)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return depth > 0 ? CLEAR : noise(FUR_SHADE, 4);
            if (depth > 0 && f != Face.TOP && torn(x, y, h, depth, w + 3))
                return CLEAR;
            return noise(R.nextInt(4) == 0 ? FUR_SHADE : FUR, 7);
        };
    }

    static final Painter CRYSTAL = (f, x, y, w, h) -> glow(y == 0 || f == Face.TOP ? ICE_CORE : (x + y) % 3 == 0 ? ICE : ICE_DEEP);

    static void frostUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && x >= 1 && x <= 6)
                    return glow(x == 1 || x == 6 ? ICE : ICE_CORE); // visor em T
                if ((x == 3 || x == 4) && y > 3 && y < 7)
                    return 0x1A2230;
            }
            return icesteel(true).paint(f, x, y, w, h);
        });
        // Coroa de cristais.
        head.box(-4.5f, -9.6f, -4.5f, 9, 1, 9, icesteel(true));
        head.box(-0.5f, -13.5f, -4.5f, 1, 4, 1, CRYSTAL);
        head.box(-2.5f, -12.5f, -4.5f, 1, 3, 1, CRYSTAL);
        head.box(1.5f, -12.5f, -4.5f, 1, 3, 1, CRYSTAL);
        head.box(-4.5f, -11.5f, -1.5f, 1, 2, 1, CRYSTAL);
        head.box(3.5f, -11.5f, -1.5f, 1, 2, 1, CRYSTAL);
        head.box(-4.5f, -12.5f, 2, 1, 3, 1, CRYSTAL);
        head.box(3.5f, -12.5f, 2, 1, 3, 1, CRYSTAL);
        head.box(-0.5f, -12.5f, 3.5f, 1, 3, 1, CRYSTAL);

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                int d = Math.abs(2 * x - 7) / 2 + Math.abs(y - 5);
                if (d <= 2)
                    return glow(d == 0 ? ICE_CORE : d == 1 ? ICE : ICE_DEEP); // cristal no peito
                if (y == 9 || y == 11)
                    return noise(ISTEEL_DARK, 2);
            }
            return icesteel(true).paint(f, x, y, w, h);
        });
        // Gola de pele grossa.
        body.box(-6, -1.5f, -4, 12, 4, 8, fur(1));
        Part cape = m.part("cape", body, 0, 0.5f, 4);
        cape.box(-5, 0, 0, 10, 14, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return CLEAR;
            if (f == Face.BACK && (Math.abs(x - 4.5) < 0.6 && Math.abs(y - 6) <= 3 || Math.abs(y - 6) == 0 && Math.abs(x - 4.5) <= 3
                    || Math.abs(x - 4.5) - 0.5 == Math.abs(y - 6) && Math.abs(y - 6) <= 2))
                return noise(0xC8E6F4, 4); // floco de neve
            return noise(x % 3 == 0 ? 0x3E4E66 : 0x4A5C76, 3);
        });
        Part cape2 = m.part("cape2", cape, 0, 14, 0);
        cape2.box(-5, 0, 0, 10, 5, 1, fur(2));

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.0f, icesteel(false));
            sideBox(arm, left, -4.5f, -3.6f, -3.5f, 6, 3, 7, 0, icesteel(true));
            sideBox(arm, left, -5, -0.8f, -3, 3, 2, 6, 0, fur(0));
            sideBox(arm, left, -4, -6.4f, -1, 1, 3, 1, 0, CRYSTAL);
            sideBox(arm, left, -2.5f, -5.6f, 1.2f, 1, 2, 1, 0, CRYSTAL);
            sideBox(arm, left, -3, -5.6f, -2.6f, 1, 2, 1, 0, CRYSTAL);
            sideBox(arm, left, -3.5f, 6, -2.5f, 5, 2, 5, 0.8f, fur(0));
        }
    }

    static void frostLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> f == Face.FRONT && (x == 4 || x == 5) ? glow(ICE) : noise(0x2A3444, 3));
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-3.5f, 0, -0.5f, 7, 5, 1, icesteel(true));
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3.5f, 0, -0.5f, 7, 5, 1, icesteel(true));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 7, 4, 0.55f, icesteel(false));
            leg.box(-2.5f, 5.3f, -3.3f, 5, 3, 1, icesteel(true));
            leg.box(-0.5f, 6, -4.5f, 1, 1, 1, CRYSTAL);
        }
    }

    static void frostFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.0f, icesteel(true));
            leg.box(-2, 6, -2, 4, 2, 4, 1.5f, fur(1));
            leg.box(-1.5f, 11, -5, 3, 1, 2, 0.25f, icesteel(false));
        }
    }

    // =====================================================================
    // Terra: Baluarte de Rocha. Placas de pedra pesadas, elmo-caveira com chifres de carneiro, costelas
    // de osso no peito, caveiras nas ombreiras e brilho âmbar nas órbitas.
    // =====================================================================

    static final int ROCK = 0x5A5048, ROCK_DARK = 0x3A322C, ROCK_LIGHT = 0x7A6E62, BONE = 0xD8CCAA, BONE_SHADE = 0xA89A78;
    static final int AMBER = 0xF0A030, AMBER_CORE = 0xFFE08A;

    static Painter rock(boolean trim)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return noise(ROCK_DARK, 4);
            int c = noise(f == Face.TOP ? ROCK_LIGHT : ROCK, 7);
            if (Math.floorMod(x * 5 + y * 3 + w, 11) == 0)
                c = noise(ROCK_DARK, 3); // lascas
            if (trim && edge(x, y, w, h))
                c = noise(ROCK_DARK, 4);
            return c;
        };
    }

    static final Painter BONE_P = (f, x, y, w, h) -> noise(f == Face.BOTTOM ? BONE_SHADE : y == h - 1 && h > 1 ? BONE_SHADE : BONE, 5);

    /** Caveira: órbitas escuras com brilho âmbar e dentes na face da frente. */
    static Painter skull(int eyeRow)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                boolean eyeL = x >= 1 && x <= w / 2 - 1, eyeR = x >= w - w / 2 && x <= w - 2;
                if (y == eyeRow && (eyeL || eyeR))
                    return x == w / 2 - 1 || x == w - w / 2 ? glow(AMBER_CORE) : glow(AMBER);
                if (y == eyeRow - 1 && (eyeL || eyeR))
                    return 0x1A1410;
                if (y == h - 1 && x > 0 && x < w - 1)
                    return x % 2 == 0 ? 0x2A2018 : noise(BONE, 3); // dentes
            }
            return BONE_P.paint(f, x, y, w, h);
        };
    }

    static void earthUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> f == Face.FRONT ? skull(4).paint(f, x, y, w, h) : rock(true).paint(f, x, y, w, h));
        head.box(-4.5f, -6.6f, -5.4f, 9, 1, 1, rock(false));
        // Chifres de carneiro, enrolando para trás e para baixo.
        for (boolean left : new boolean[] {false, true})
        {
            String s = left ? "l" : "r";
            Part h1 = sidePart(m, "horn_" + s, head, left, -4.6f, -7, 0, 0, 0, -0.9f);
            h1.box(-1.5f, -3, -1.5f, 3, 3, 3, BONE_P);
            Part h2 = sidePart(m, "horn_" + s + "2", h1, left, 0, -2.5f, 0, 0.9f, 0, -0.5f);
            h2.box(-1, -3, -1, 2, 3, 2, BONE_P);
            Part h3 = sidePart(m, "horn_" + s + "3", h2, left, 0, -2.6f, 0, 1.1f, 0, 0);
            h3.box(-1, -3, -1, 2, 3, 2, BONE_P);
            Part h4 = sidePart(m, "horn_" + s + "4", h3, left, 0, -2.6f, 0, 1.1f, 0, 0.2f);
            h4.box(-0.5f, -2, -0.5f, 1, 2, 1, BONE_P);
        }

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.0f, rock(true));
        // Costelas de osso em relevo e o esterno.
        body.box(-0.5f, 0.5f, -3.9f, 1, 9, 1, BONE_P);
        for (int i = 0; i < 4; i++)
        {
            int w = i < 3 ? 8 : 6;
            body.box(-w / 2f, 1.5f + i * 2, -3.7f, w, 1, 1, BONE_P);
        }
        body.box(-1, 4.5f, -4.4f, 2, 1, 1, (f, x, y, w, h) -> glow(AMBER)); // coração de âmbar
        // Coluna nas costas.
        for (int i = 0; i < 4; i++)
            body.box(-1, 0.5f + i * 3, 3, 2, 2, 1, BONE_P);

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            String s = left ? "l" : "r";
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.0f, rock(false));
            sideBox(arm, left, -4.5f, -3.6f, -3.5f, 6, 3, 7, 0, rock(true));
            // Caveira na ombreira, olhando para fora e para a frente.
            Part sk = sidePart(m, "skull_" + s, arm, left, -3, -4.6f, -0.5f, 0, 0.5f, 0);
            sk.box(-2.5f, -3, -2.5f, 5, 4, 5, skull(1));
            sideBox(arm, left, -4.8f, 5.5f, -3.3f, 7, 3, 7, 0, rock(true));
        }
    }

    static void earthLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.3f, (f, x, y, w, h) -> f == Face.FRONT && (x == 4 || x == 5) ? glow(AMBER) : noise(ROCK_DARK, 4));
        Part front = m.part("tasset_front", body, 0, 12, -3.4f);
        front.box(-3.5f, 0, -0.5f, 7, 5, 1, rock(true));
        front.box(-1, 1, -1.2f, 2, 3, 1, BONE_P);
        Part back = m.part("tasset_back", body, 0, 12, 3.4f);
        back.box(-3.5f, 0, -0.5f, 7, 5, 1, rock(true));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 7, 4, 0.6f, rock(false));
            leg.box(-2.5f, 5, -3.4f, 5, 3, 1, BONE_P);
        }
    }

    static void earthFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.1f, rock(true));
            leg.box(-2.5f, 10.5f, -4.6f, 5, 2, 1, 0.25f, rock(false));
            leg.box(-1.5f, 11, -5.4f, 1, 1, 1, BONE_P);
            leg.box(0.5f, 11, -5.4f, 1, 1, 1, BONE_P);
        }
    }

    // =====================================================================
    // Água: Crista das Marés. Escamas verde-azuladas, barbatana no elmo, guelras, ombreiras de concha em
    // espiral, pérola brilhando no peito e capa de algas.
    // =====================================================================

    static final int TEAL = 0x2A8A86, TEAL_LIGHT = 0x5AC0B0, TEAL_DARK = 0x14504E, PEARL = 0xE8F0EA, CORAL = 0xE06A5A;
    static final int AQUA = 0x6AF0FF, AQUA_CORE = 0xD8FFFF;

    static Painter scales(boolean trim)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return noise(TEAL_DARK, 3);
            if (trim && y == 0 && f != Face.TOP)
                return noise(PEARL, 4);
            // escamas em meia-lua: fileiras de 2 de altura, desencontradas
            int cell = Math.floorMod(x + (y / 2 % 2) * 2, 3);
            int c = y % 2 == 1 && cell != 1 ? 0x1E6E6A : y % 2 == 0 && cell == 1 ? TEAL_LIGHT : TEAL;
            return noise(c, 4);
        };
    }

    /** Barbatana: plano fino recortado, com raios. {@code up}: cresce para cima (crista) ou para trás. */
    static final Painter FIN = (f, x, y, w, h) -> {
        if (f != Face.SIDE_A && f != Face.SIDE_B)
            return CLEAR;
        double edgeY = h - 1 - x * (h - 1.0) / Math.max(1, w - 1) * 0.9;
        if (y < h - 1 - edgeY - 0.01 && y < h - 2)
            return CLEAR;
        return x % 2 == 0 ? noise(CORAL, 6) : noise(0xF0A090, 6);
    };

    static final Painter SEAWEED = (f, x, y, w, h) -> {
        if (f == Face.BOTTOM || f != Face.TOP && torn(x, y, h, 3, 7))
            return CLEAR;
        return noise(x % 2 == 0 ? 0x1E5A3A : 0x2A7046, 4);
    };

    static void waterUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && (x == 1 || x == 2 || x == 5 || x == 6))
                    return glow(x == 2 || x == 5 ? AQUA_CORE : AQUA);
                if (y >= 4 && (x == 3 || x == 4))
                    return noise(PEARL, 3);
            }
            return scales(true).paint(f, x, y, w, h);
        });
        // Crista: barbatana do alto da testa até a nuca.
        head.box(-0.5f, -13, -4, 1, 4, 9, (f, x, y, w, h) -> {
            if (f != Face.SIDE_A && f != Face.SIDE_B)
                return f == Face.TOP ? noise(CORAL, 5) : CLEAR;
            int u = f == Face.SIDE_A ? x : w - 1 - x; // da frente para trás, conforme o lado
            double top = Math.abs(u - 5) * 0.6;
            if (y < top)
                return CLEAR;
            return u % 2 == 0 ? noise(CORAL, 6) : noise(0xF0A090, 6);
        });
        // Guelras nas bochechas.
        for (boolean left : new boolean[] {false, true})
            sideBox(head, left, -5.6f, -5, -2, 1, 4, 4, 0, (f, x, y, w, h) -> y % 2 == 0 ? noise(0x9AE0D0, 4) : noise(TEAL_DARK, 3));

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.0f, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                double d = Math.hypot(x - 3.5, y - 4);
                if (d < 1.2)
                    return glow(AQUA_CORE); // a pérola
                if (d < 2.2)
                    return noise(PEARL, 4);
            }
            return scales(true).paint(f, x, y, w, h);
        });
        Part cape = m.part("cape", body, 0, 0.5f, 3.3f);
        cape.box(-4.5f, 0, 0, 9, 13, 1, (f, x, y, w, h) -> f == Face.BOTTOM ? CLEAR : noise(x % 2 == 0 ? 0x1E5A3A : 0x2A7046, 4));
        Part cape2 = m.part("cape2", cape, 0, 13, 0);
        cape2.box(-4.5f, 0, 0, 9, 7, 1, SEAWEED);

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.0f, scales(false));
            // Concha em espiral na ombreira (três voltas, cada uma menor).
            Painter shell = (f, x, y, w, h) -> noise((x + y) % 3 == 0 ? 0xD8B890 : (x + y) % 3 == 1 ? 0xF0DCC0 : 0xB89060, 5);
            sideBox(arm, left, -5, -4, -3, 6, 4, 6, 0, shell);
            sideBox(arm, left, -5.6f, -3.2f, -2, 3, 3, 4, 0, shell);
            sideBox(arm, left, -6.2f, -2.6f, -1, 2, 2, 2, 0, (f, x, y, w, h) -> glow(AQUA));
            // Barbatana no antebraço.
            sideBox(arm, left, -4.4f, 3, 0, 1, 6, 3, 0, (f, x, y, w, h) -> f == Face.SIDE_A || f == Face.SIDE_B ? (y >= x * 2 ? noise(x % 2 == 0 ? TEAL_LIGHT : 0x9AE0D0, 5) : CLEAR) : CLEAR);
        }
    }

    static void waterLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> f == Face.FRONT && (x == 4 || x == 5) ? noise(PEARL, 3) : noise(TEAL_DARK, 3));
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-3, 0, -0.5f, 6, 6, 1, scales(false));
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3.5f, 0, -0.5f, 7, 6, 1, scales(false));
        for (boolean left : new boolean[] {false, true})
            m.get(left ? "left_leg" : "right_leg").box(-2, 0, -2, 4, 8, 4, 0.55f, scales(false));
    }

    static void waterFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.0f, scales(true));
            // Barbatana no tornozelo, para fora.
            sideBox(leg, left, -3.6f, 6, -1, 1, 4, 4, 0, (f, x, y, w, h) -> f == Face.SIDE_A || f == Face.SIDE_B ? (y <= 3 - x / 2 + 1 ? noise(x % 2 == 0 ? TEAL_LIGHT : 0x9AE0D0, 5) : CLEAR) : CLEAR);
        }
    }

    // =====================================================================
    // Natureza: Guardião dos Espinhos. Capuz de musgo com galhos e olhos verdes, casca e musgo cheios de
    // espinhos, ombreiras espinhosas, garras de madeira e raízes nas botas.
    // =====================================================================

    static final int MOSS = 0x4A6A2A, MOSS_LIGHT = 0x6A8A3A, MOSS_DARK = 0x2A3A18, BARK = 0x5A4028, BARK_DARK = 0x3A2A18;
    static final int THORN_TIP = 0xC8B888, LEAF_GLOW = 0x9AF060, LEAF_CORE = 0xE0FFB0;

    static Painter moss(int depth)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM)
                return depth > 0 ? CLEAR : noise(MOSS_DARK, 3);
            if (depth > 0 && f != Face.TOP && torn(x, y, h, depth, w + 1))
                return CLEAR;
            int k = R.nextInt(6);
            return noise(k == 0 ? MOSS_DARK : k < 3 ? MOSS_LIGHT : MOSS, 6);
        };
    }

    static final Painter BARK_P = (f, x, y, w, h) -> {
        if (f == Face.TOP || f == Face.BOTTOM)
            return noise(BARK_DARK, 4);
        int c = x % 2 == 0 ? BARK : BARK_DARK;
        if (R.nextInt(5) == 0)
            c = MOSS; // musgo crescendo na casca
        return noise(c, 5);
    };

    static final Painter THORN = (f, x, y, w, h) -> noise(f == Face.FRONT || f == Face.TOP ? THORN_TIP : BARK_DARK, 5);

    /** Espinho de 1x1x2 apontando para a direção dada (x, y ou z, com sinal). */
    static void thorn(Part p, float x, float y, float z, char axis)
    {
        switch (axis)
        {
            case 'z' -> p.box(x, y, z - 2, 1, 1, 2, THORN);
            case 'Z' -> p.box(x, y, z, 1, 1, 2, THORN);
            case 'x' -> p.box(x - 2, y, z, 2, 1, 1, THORN);
            case 'X' -> p.box(x, y, z, 2, 1, 1, THORN);
            default -> p.box(x, y - 2, z, 1, 2, 1, THORN);
        }
    }

    static void natureUpper(Model m)
    {
        Part head = m.get("head");
        head.box(-4, -8, -4, 8, 8, 8, 1.2f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && !edge(x, y, w, h))
            {
                if (y == 4 && (x == 2 || x == 5))
                    return glow(LEAF_CORE);
                if (y == 4 && (x == 1 || x == 6))
                    return glow(LEAF_GLOW);
                return noise(0x0E140A, 2);
            }
            return moss(0).paint(f, x, y, w, h);
        });
        // Galhos saindo do capuz, como chifres.
        for (boolean left : new boolean[] {false, true})
        {
            String s = left ? "l" : "r";
            Part b1 = sidePart(m, "branch_" + s, head, left, -3, -9, 0, -0.3f, 0, -0.4f);
            b1.box(-0.5f, -4, -0.5f, 1, 4, 1, BARK_P);
            Part b2 = sidePart(m, "branch_" + s + "2", b1, left, 0, -3.5f, 0, 0, 0, -0.7f);
            b2.box(-0.5f, -3, -0.5f, 1, 3, 1, BARK_P);
            b1.box(-0.5f, -2.5f, -0.5f, 1, 1, 1, (f, x, y, w, h) -> glow(LEAF_GLOW)); // broto
            Part b3 = sidePart(m, "branch_" + s + "3", b1, left, 0, -2, 0, 0, 0, 0.8f);
            b3.box(-0.5f, -2, -0.5f, 1, 2, 1, BARK_P);
        }
        thorn(head, -2, -9.2f, -5.2f, 'z');
        thorn(head, 1, -9.2f, -5.2f, 'z');

        Part body = m.get("body");
        body.box(-4, 0, -2, 8, 12, 4, 1.05f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && Math.abs(2 * x - 7) / 2 + Math.abs(y - 4) <= 1)
                return glow(Math.abs(2 * x - 7) / 2 + Math.abs(y - 4) == 0 ? LEAF_CORE : LEAF_GLOW); // semente viva
            return BARK_P.paint(f, x, y, w, h);
        });
        // Manto de musgo nos ombros.
        body.box(-5.5f, -0.8f, -3.5f, 11, 3, 7, moss(1));
        // Espinhos no peito e nas costas.
        thorn(body, -3.5f, 2, -3.1f, 'z');
        thorn(body, 2.5f, 3, -3.1f, 'z');
        thorn(body, -2.5f, 8, -3.1f, 'z');
        thorn(body, 1.5f, 9, -3.1f, 'z');
        thorn(body, -2.5f, 3, 3.1f, 'Z');
        thorn(body, 1.5f, 5, 3.1f, 'Z');
        thorn(body, -0.5f, 8, 3.1f, 'Z');
        // Cipós pendurados atrás (balançam).
        Part cape = m.part("cape", body, 0, 1, 3.4f);
        cape.box(-4, 0, 0, 8, 12, 1, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM || x % 3 == 2 || f != Face.TOP && torn(x, y, h, 4, x))
                return CLEAR;
            return y % 4 == 3 ? noise(0x5AA83A, 5) : noise(0x2E5A1E, 4);
        });

        for (boolean left : new boolean[] {false, true})
        {
            Part arm = m.get(left ? "left_arm" : "right_arm");
            sideBox(arm, left, -3, -2, -2, 4, 12, 4, 1.05f, BARK_P);
            sideBox(arm, left, -4.6f, -3.6f, -3.6f, 6, 4, 7, 0, moss(1));
            // Espinhos da ombreira para fora e para cima.
            Part sp = sidePart(m, "spikes_" + (left ? "l" : "r"), arm, left, 0, 0, 0, 0, 0, 0);
            if (left)
            {
                thorn(sp, 4.6f, -2.5f, -2, 'X');
                thorn(sp, 4.6f, -1, 1, 'X');
                thorn(sp, 1, -3.6f, 0, 'y');
                thorn(sp, 3, -3.6f, -2, 'y');
            }
            else
            {
                thorn(sp, -4.6f, -2.5f, -2, 'x');
                thorn(sp, -4.6f, -1, 1, 'x');
                thorn(sp, -2, -3.6f, 0, 'y');
                thorn(sp, -4, -3.6f, -2, 'y');
            }
            // Garras de madeira.
            for (int i = 0; i < 3; i++)
                sideBox(arm, left, -2.7f + i * 1.3f, 9.5f, -3.4f, 1, 3, 1, 0, THORN);
            sideBox(arm, left, -3, 5, -2, 4, 1, 4, 1.2f, (f, x, y, w, h) -> noise(0x2E5A1E, 4));
        }
    }

    static void natureLegs(Model m)
    {
        Part body = m.get("body");
        body.box(-5, 10, -3, 10, 2, 6, 0.2f, (f, x, y, w, h) -> noise(x % 2 == 0 ? 0x2E5A1E : 0x3E6A26, 4));
        Part front = m.part("tasset_front", body, 0, 12, -3.3f);
        front.box(-3, 0, -0.5f, 6, 7, 1, moss(2));
        Part back = m.part("tasset_back", body, 0, 12, 3.3f);
        back.box(-3.5f, 0, -0.5f, 7, 8, 1, moss(2));
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 0, -2, 4, 8, 4, 0.55f, BARK_P);
            thorn(leg, -0.5f, 6, -2.6f, 'z');
        }
    }

    static void natureFeet(Model m)
    {
        for (boolean left : new boolean[] {false, true})
        {
            Part leg = m.get(left ? "left_leg" : "right_leg");
            leg.box(-2, 6, -2, 4, 6, 4, 1.0f, BARK_P);
            // Raízes como dedos.
            leg.box(-2.2f, 11, -4.8f, 1, 1, 2, BARK_P);
            leg.box(-0.5f, 11, -5.2f, 1, 1, 2, BARK_P);
            leg.box(1.2f, 11, -4.8f, 1, 1, 2, BARK_P);
            leg.box(-2, 6, -2, 4, 1, 4, 1.4f, moss(0));
        }
    }
}

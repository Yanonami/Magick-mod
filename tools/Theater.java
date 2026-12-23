import java.awt.image.BufferedImage;
import java.io.File;

/**
 * O Teatro de Tessaloth: o demônio titereiro (Tessaloth, só da cintura para cima, saindo do fosso atrás do palco) e a
 * marionete dele, a coelha Pompom (fofa; ao virar a boca se abre na barriga inteira, com dentes, língua e olhos
 * vermelhos). Usa o MobKit e as ajudas de tools/Weapons.java.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Weapons.java tools/Theater.java
 *   java -cp build/tools Theater src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias]
 */
public class Theater extends Weapons
{
    static final int FUR = 0xF4F0EC, FUR_D = 0xD8D0CC, PINK = 0xF4A6B8, PINK_D = 0xD87A92, BLOOD = 0xB01022, BLOOD_D = 0x6A0612,
            GUM = 0x8A1830, GUM_D = 0x4A0818, TOOTH = 0xF2ECDA, NOSE = 0xF0A040,
            SKIN = 0x2C1E36, SKIN_L = 0x4A345A, BONE = 0xE8E2D6, BONE_D = 0xB8AE9C, WOOD = 0x7A5230, WOOD_L = 0xA87848, RED = 0xA01428;

    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]), prev = args.length > 2 ? new File(args[2]) : null;
        m = new Model("pompom", "Pompom", 256, 256);
        serial = 0;
        pompom(m.part("all", null, 0, 0, 0));
        build(m, textures, java, prev);
        m = new Model("tessaloth", "Tessaloth", 512, 512);
        serial = 0;
        tessaloth(m.part("all", null, 0, 0, 0));
        build(m, textures, java, prev);
        ticket(new File(textures, "item/theater_ticket.png"));
        props(new File(textures, "entity/theater_props.png"), new File(textures, "entity/theater_curtain.png"));
    }

    /**
     * Folha dos objetos de cena (32x32): a carta em (0,0) 10x14, a bola de enchimento em (12,0) 8x8 e a agulha em
     * (24,0) 2x32. A cortina (32x64): veludo vermelho em dobras verticais com franja de ouro embaixo.
     */
    static void props(File sheet, File curtain) throws Exception
    {
        BufferedImage img = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        String[] heart = {"..........", "..........", "..........", "...r..r...", "..rrrrrr..", "..rrrrrr..", "...rrrr...", "....rr....",
                "..........", "..........", "..........", ".........."};
        for (int y = 0; y < 14; y++)
            for (int x = 0; x < 10; x++)
            {
                boolean border = x == 0 || y == 0 || x == 9 || y == 13;
                boolean h = y >= 1 && y <= 12 && heart[y - 1].charAt(x) == 'r';
                boolean corner = (x == 1 && y == 1) || (x == 8 && y == 12);
                img.setRGB(x, y, 0xFF000000 | (border ? 0xB0182C : h || corner ? 0xD0202E : 0xF4F0E8));
            }
        for (int y = 0; y < 8; y++)
            for (int x = 0; x < 8; x++)
            {
                double d = Math.hypot(x - 3.5, y - 3.5);
                if (d < 3.8)
                    img.setRGB(12 + x, y, 0xFF000000 | (Math.floorMod(x * 3 + y * 5, 4) == 0 ? 0xF4F0EC : d < 2 ? 0xE0303E : 0xA0101E));
            }
        for (int y = 0; y < 32; y++)
            for (int x = 0; x < 2; x++)
            {
                boolean eye = y >= 2 && y <= 4 && x == 1;
                if (!eye)
                    img.setRGB(24 + x, y, 0xFF000000 | (y > 28 ? 0x707888 : x == 0 ? 0xE8ECF4 : 0xA8B0C0));
            }
        javax.imageio.ImageIO.write(img, "png", sheet);
        BufferedImage c = new BufferedImage(32, 64, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 64; y++)
            for (int x = 0; x < 32; x++)
            {
                int rgb;
                if (y >= 58)
                    rgb = (x + (y - 58)) % 2 == 0 && y < 63 ? 0xE8B84A : y == 58 ? 0xC99A44 : 0x6A0E1E;
                else
                {
                    double fold = Math.cos(x / 32.0 * Math.PI * 4);
                    rgb = mix(0x4A0816, 0xB01828, 0.5 + 0.45 * fold);
                    rgb = noise(rgb, 4);
                }
                c.setRGB(x, y, 0xFF000000 | rgb);
            }
        javax.imageio.ImageIO.write(c, "png", curtain);
    }

    /** O Convite do Teatro: um bilhete vermelho com bordas de ouro picotadas e a carinha da Pompom. */
    static final String[] TICKET = {
            "................", "................", "................", ".gggggggggggggg.", ".grrrrrrrrrrrrg.", "grrwrrrrrkkrrrrg",
            "rrwwwrrrkrrkrrrr", "grrwrrrrkkrkrrrg", "grrrrrrrkrrkrrrg", "rrrrrrrrrkkrrrrr", "grrrrrrrrrrrrrrg", ".grrrrrrrrrrrrg.",
            ".gggggggggggggg.", "................", "................", "................"};

    static void ticket(File out) throws Exception
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = switch (TICKET[y].charAt(x)) { case 'g' -> 0xE8B84A; case 'r' -> 0xB0182C; case 'w' -> 0xF4F0EC; case 'k' -> 0x3A0610; default -> -1; };
                if (c >= 0)
                    img.setRGB(x, y, 0xFF000000 | c);
            }
        javax.imageio.ImageIO.write(img, "png", out);
    }

    // ---------- pinturas ----------

    /** Pelúcia branca com manchas de sangue espalhadas (como as da referência) e uma costura em volta da cintura. */
    static Painter plush(int seed, boolean seamBottom, boolean seamTop)
    {
        return (f, x, y, w, h) -> {
            if (seamBottom && y == h - 1 || seamTop && y == 0)
                return Math.floorMod(x, 3) == 1 ? 0x5A3A3A : noise(FUR_D, 3);
            int k = Math.floorMod((x / 4) * 7 + (y / 4) * 13 + seed * 5 + f.ordinal() * 11, 71);
            if (k < 2) return noise(k == 0 ? BLOOD : BLOOD_D, 6);
            if (k == 2 && Math.floorMod(x * 3 + y, 4) == 0) return noise(BLOOD, 8);
            return noise(Math.floorMod(x * 5 + y * 3, 11) == 0 ? FUR_D : FUR, 3);
        };
    }

    /** Céu da boca e gengiva: aparecem só com a boca aberta. */
    static final Painter GUMS = (f, x, y, w, h) -> noise(Math.floorMod(y, 4) == 0 ? GUM_D : Math.floorMod(x * 3 + y, 9) == 0 ? BLOOD : GUM, 8);
    static final Painter FANG = (f, x, y, w, h) -> noise(mix(TOOTH, 0xB8A27A, y / (double) Math.max(1, h - 1)), 4);
    static final Painter RFANG = (f, x, y, w, h) -> noise(mix(0xB8A27A, TOOTH, y / (double) Math.max(1, h - 1)), 4);
    static final Painter TONGUE = (f, x, y, w, h) -> f == Face.TOP && x == w / 2 ? noise(GUM, 6) : noise(f == Face.BOTTOM ? 0xA83048 : 0xE0506A, 6);

    // ---------- Pompom ----------

    static void pompom(Part all)
    {
        Part body = named("body", all, 0, 4, 0, 0, 0, 0);
        // Metade de cima da bola (com o rosto); o fundo dela é o céu da boca.
        // A dobradiça fica atrás (z = 13), como a do queixo: a tampa da cabeça abre para cima.
        Part top = at(named("top", body, 0, 0, 13, 0, 0, 0), 0, 0, -13, 0, 0, 0);
        Painter upper = plush(1, true, false);
        top.box(-17, -16, -15, 34, 16, 30, 0f, (f, x, y, w, h) -> f == Face.BOTTOM ? GUMS.paint(f, x, y, w, h) : upper.paint(f, x, y, w, h));
        top.box(-15, -19, -13, 30, 3, 26, 0f, plush(2, false, false));
        top.box(-12, -21, -10, 24, 2, 20, 0f, plush(3, false, false));
        // Bochechas rosadas e o nariz.
        for (int s : new int[] {-1, 1})
            top.box(s * 11 - 3, -6, -15.2f, 6, 3, 1, 0f, (f, x, y, w, h) -> f == Face.FRONT ? noise(PINK, 6) : CLEAR);
        named("nose", top, 0, -7, -15, 0, 0, 0).box(-2, -1, -1, 4, 3, 1, 0f, (f, x, y, w, h) -> noise(y == 0 ? 0xFFD070 : NOSE, 6));
        // A boquinha em "w" logo abaixo do nariz.
        top.box(-3, -4, -15.25f, 6, 2, 1, 0f, (f, x, y, w, h) -> f != Face.FRONT ? CLEAR : (y == 0 ? x == 0 || x == 5 : x == 1 || x == 4 || x == 2 || x == 3) && !(y == 1 && (x == 2 || x == 3)) ? 0x5A2A3A : CLEAR);
        // Olhos de botão (fofa) e, por cima, os olhos vermelhos (bizarra), escondidos até a virada.
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Part eye = named("eye_" + n, top, s * 8, -10, -15, 0, 0, 0);
            eye.box(-3, -3, -1, 6, 6, 1, 0f, (f, x, y, w, h) -> {
                if (x == 1 && y == 1) return glow(0xFFFFFF);
                boolean hole = (x == 2 || x == 3) && (y == 2 || y == 3);
                return hole ? 0x2A2A34 : noise(0x14121A, 3);
            });
            // Olho esbugalhado e redondo: anel vermelho com veias, íris amarela, pupila pequena e um brilho.
            Part mad = named("mad_" + n, top, s * 8, -10, -15.2, 0, 0, 0);
            mad.box(-4, -4, -1.5f, 8, 8, 2, 0f, (f, x, y, w, h) -> {
                double d = Math.hypot(x - 3.5, (f == Face.FRONT ? y : 3.5) - 3.5);
                if (f != Face.FRONT) return d > 3.6 ? CLEAR : noise(0x8A1018, 5);
                if (d > 4.1) return CLEAR;
                if (d > 3.1) return glow(Math.floorMod(x * 5 + y * 3, 4) == 0 ? 0x6A0610 : 0xC8141E);
                return glow(Math.floorMod(x + y * 2, 5) == 0 ? 0xF08A1A : 0xFFD43A);
            });
            at(mad, 0, 0, -1.6, 0, 0, 0).box(-1, -1, -0.5f, 2, 2, 1, 0f, (f, x, y, w, h) -> x == 0 && y == 0 && f == Face.FRONT ? glow(0xFFFFFF) : 0x0A0206);
            // Pálpebra caída e rasgada por cima, para dar o olhar de loucura.
            at(mad, 0, -4.2, -1.2, 0, 0, s * 14).box(-4.5f, -1, -1, 9, 2, 2, 0f, plush(15, false, false));
            // Dentes de cima, presos no céu da boca (escondidos dentro do queixo enquanto ela está fechada).
        }
        for (int i = 0; i < 11; i++)
        {
            double x = -15 + i * 3;
            boolean big = i == 1 || i == 9;
            Part t = at(top, x, 0, -13.5, 0, 0, 0);
            t.box(-1, 0, -1, 2, big ? 9 : 5, 2, 0f, FANG);
        }
        for (int s : new int[] {-1, 1})
            for (int i = 0; i < 5; i++)
                at(top, s * 15.5, 0, -9 + i * 4.5, 0, 0, 0).box(-1, 0, -1, 2, 4, 2, 0f, FANG);
        // Orelhas compridas, cada uma em dois gomos, com o laço na esquerda.
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Painter ear = (f, x, y, w, h) -> f == Face.FRONT && x > 0 && x < w - 1 && y > 0 ? noise(PINK, 5) : plush(4 + s, false, false).paint(f, x, y, w, h);
            Part e0 = named("ear_" + n, top, s * 7, -20, 2, 0, 0, s * 12);
            up(e0, 7, 14, 3, 0f, ear);
            Part e1 = named("ear2_" + n, e0, 0, -13.4, 0, -10, 0, s * 8);
            up(e1, 7, 12, 3, -0.05f, ear);
            at(e1, 0, -12, 0, 0, 0, 0).box(-2.5f, -2, -1.5f, 5, 2, 3, 0f, plush(6, false, false));
            if (s > 0)
            {
                Painter ribbon = (f, x, y, w, h) -> noise(y == 0 ? 0xE83A4A : 0xB8142A, 6);
                at(e0, 0, -2, 0, 0, 0, 0).box(-4, -2, -2, 8, 3, 4, 0.1f, ribbon);
                at(e0, -5, -3, -1, 0, 0, 25).box(-3, -3, -1, 6, 5, 2, 0f, ribbon);
                at(e0, 5, -3, -1, 0, 0, -25).box(-3, -3, -1, 6, 5, 2, 0f, ribbon);
            }
        }
        // O gancho de metal no topo, onde o fio do titereiro prende.
        named("hook_top", top, 0, -21, 0, 0, 0, 0).box(-1, -3, -1, 2, 3, 2, 0f, SILVER);
        // Metade de baixo: o queixo, que gira para trás na dobradiça e vira a boca enorme da barriga.
        Part jaw = named("jaw", body, 0, 0, 13, 0, 0, 0);
        Painter lower = plush(7, false, true);
        jaw.box(-17, 0, -28, 34, 13, 30, 0f, (f, x, y, w, h) -> f == Face.TOP ? GUMS.paint(f, x, y, w, h) : lower.paint(f, x, y, w, h));
        jaw.box(-15, 13, -26, 30, 3, 26, 0f, plush(8, false, false));
        jaw.box(-12, 16, -23, 24, 2, 20, 0f, plush(9, false, false));
        for (int i = 0; i < 10; i++)
        {
            double x = -13.5 + i * 3;
            boolean big = i == 0 || i == 9;
            at(jaw, x, 0, -26.5, 0, 0, 0).box(-1, big ? -8 : -4, -1, 2, big ? 8 : 4, 2, 0f, RFANG);
        }
        for (int s : new int[] {-1, 1})
            for (int i = 0; i < 4; i++)
                at(jaw, s * 15.5, 0, -22 + i * 4.5, 0, 0, 0).box(-1, -3, -1, 2, 3, 2, 0f, RFANG);
        // A língua: seis gomos deitados no queixo, a ponta para a frente (-Z).
        Part tongue = named("tongue0", jaw, 0, -1, -6, 0, 0, 0);
        for (int i = 0; i < 6; i++)
        {
            if (i > 0)
                tongue = named("tongue" + i, tongue, 0, 0, -7.6, 0, 0, 0);
            int w = i == 5 ? 7 : 8 - i / 2;
            tongue.box(-w / 2f, -1.5f, -8, w, 3, 8, -i * 0.01f, TONGUE);
        }
        // Patinhas e pés curtos.
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Part arm = named("arm_" + n, body, s * 16, -2, -4, 0, 0, s * -25);
            arm.box(-3, 0, -3, 6, 9, 6, 0f, plush(10 + s, false, false));
            arm.box(-2, 8, -3.2f, 4, 1, 1, 0f, (f, x, y, w, h) -> noise(PINK, 5));
            named("hook_" + n, arm, 0, 9, 0, 0, 0, 0).box(-1, 0, -1, 2, 2, 2, 0f, SILVER);
            Part leg = named("leg_" + n, body, s * 9, 16, -2, 0, 0, 0);
            leg.box(-4, 0, -6, 8, 4, 9, 0f, (f, x, y, w, h) -> f == Face.BOTTOM ? noise(PINK, 5) : plush(12 + s, false, false).paint(f, x, y, w, h));
        }
        // O pompom do rabo.
        named("tail", body, 0, 4, 15, 0, 0, 0).box(-4, -4, -1, 8, 8, 6, 0.2f, plush(14, false, false));
    }

    // ---------- Tessaloth ----------

    /** Pele roxa quase preta, com as costelas marcadas. */
    static Painter skin(boolean ribs)
    {
        return (f, x, y, w, h) -> {
            if (ribs && (f == Face.FRONT || f == Face.SIDE_A || f == Face.SIDE_B) && Math.floorMod(y, 4) == 0 && y > 2 && y < h - 3)
                return noise(SKIN_L, 4);
            if (Math.floorMod(x * 7 + y * 5, 31) == 0) return glow(0x8A2A5A);
            return noise(f == Face.TOP ? SKIN_L : SKIN, 4);
        };
    }

    /** O rosto de porcelana: seis olhos vermelhos, rachaduras e um sorriso costurado de orelha a orelha. */
    static final Painter FACE = (f, x, y, w, h) -> {
        if (f != Face.FRONT)
            return noise(f == Face.TOP ? BONE : BONE_D, 4);
        int cx = x - w / 2;
        int[][] eyes = {{-4, 4}, {4, 4}, {-5, 7}, {5, 7}, {-3, 1}, {3, 1}};
        for (int[] e : eyes)
            if (Math.abs(cx - e[0]) <= (Math.abs(e[0]) == 5 ? 0 : 1) && y == e[1])
                return glow(Math.abs(cx - e[0]) == 0 ? 0xFFE04A : 0xE0141E);
        // Sorriso: uma curva de y=12 no meio a y=10 nos cantos.
        int smile = 12 - (cx * cx) / 18;
        if (Math.abs(cx) <= 6 && y == smile) return 0x120A12;
        if (Math.abs(cx) <= 6 && (y == smile - 1 || y == smile + 1) && Math.floorMod(cx, 2) == 0) return 0x3A1A22;
        if (Math.floorMod(x * 3 + y * 7, 23) == 0 || x == 2 && y > 3 && y < 9) return 0x8A8070;
        return noise(BONE, 4);
    };

    /** Veludo vermelho do fraque, com dobras e a barra de ouro embaixo. */
    static Painter velvet(int seed)
    {
        return (f, x, y, w, h) -> {
            if (y == h - 1 && h > 3) return noise(0xD8A840, 8);
            int k = Math.floorMod(x * 2 + seed, 5);
            return noise(k == 0 ? 0x4A0816 : k == 1 ? 0x8A1426 : 0x6A0E1E, 5);
        };
    }

    static final Painter GLOVE = (f, x, y, w, h) -> noise(y == 0 && h > 2 ? 0xD8D0C4 : 0xF2EEE6, 3);
    static final Painter BONES = (f, x, y, w, h) -> noise(y == 0 ? BONE : BONE_D, 5);

    static void tessaloth(Part all)
    {
        Part waist = named("waist", all, 0, 24, 0, 0, 0, 0);
        waist.box(-9, -6, -5, 18, 12, 10, 0f, skin(false));
        Part torso = named("torso", waist, 0, -6, 0, 0, 0, 0);
        torso.box(-10, -24, -6, 20, 24, 12, 0f, skin(true));
        // Colete de losangos com botões de ouro e a corrente do relógio.
        torso.box(-6, -22, -6.6f, 12, 22, 1, 0f, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return noise(0x16121C, 3);
            if (x == w / 2 && y % 4 == 2) return glow(0xF0C860);
            return noise(Math.floorMod((x + y) / 3 + (x - y + 60) / 3, 2) == 0 ? 0x1A1420 : 0x2A1A34, 3);
        });
        for (int i = 0; i < 7; i++)
            at(torso, -5 + i * 1.4, -12 + Math.sin(i / 6.0 * Math.PI) * 3, -7, 0, 0, 0).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0f, (f, x, y, w, h) -> glow(0xE0B050));
        at(torso, 4, -10, -7.2, 0, 0, 0).box(-1.5f, -1.5f, -0.5f, 3, 3, 1, 0f, (f, x, y, w, h) -> x == 1 && y == 1 ? 0x101010 : glow(0xF0D080));
        // O fraque vermelho: as duas abas da frente, as costas e as caudas compridas que caem no fosso.
        for (int s : new int[] {-1, 1})
        {
            at(torso, s * 8.5, -24, -6.4, 0, s * -8, 0).box(-2.5f, 0, -0.5f, 5, 24, 1, 0f, velvet(s + 2));
            at(torso, s * 10.2, -24, 0, 0, 0, 0).box(-0.5f, 0, -6, 1, 22, 12, 0f, velvet(s + 4));
            Part tail = named("coat_tail_" + (s < 0 ? "r" : "l"), torso, s * 4.5, -2, 6.4, 8, 0, s * 4);
            tail.box(-4.5f, 0, -0.5f, 9, 20, 1, 0f, velvet(s + 6));
            named("coat_tail2_" + (s < 0 ? "r" : "l"), tail, 0, 19.5, 0, 6, 0, 0).box(-4, 0, -0.5f, 8, 16, 1, 0f, (f, x, y, w, h) -> y >= h - 2 - Math.floorMod(x * 3, 4) ? CLEAR : velvet(s + 8).paint(f, x, y, w, h));
        }
        torso.box(-10.5f, -24, 5.6f, 21, 22, 1, 0f, velvet(9));
        // Costelas saindo pelo rasgo do lado e espinhos de osso nas costas.
        for (int s : new int[] {-1, 1})
            for (int i = 0; i < 4; i++)
                at(torso, s * 10.6, -19 + i * 4, -2, 0, 0, s * -8).box(-0.5f, -0.5f, -3, 1, 1, 6, 0f, BONES);
        for (int i = 0; i < 6; i++)
            at(torso, 0, -27 + i * 4.2, 6.6, -55, 0, 0).box(-1, -5 + i / 3, -1, 2, 5 - i / 3, 2, 0f, BONES);
        // Ombreiras de ouro com franja.
        torso.box(-14, -29, -7, 28, 6, 14, 0f, velvet(3));
        for (int s : new int[] {-1, 1})
        {
            Part ep = at(torso, s * 13, -29.5, 0, 0, 0, s * 10);
            ep.box(-4, -1, -5, 8, 2, 10, 0f, (f, x, y, w, h) -> noise(f == Face.TOP ? 0xF0D080 : 0xC99A44, 8));
            for (int k = 0; k < 6; k++)
                at(ep, s * 3.6, 1, -4 + k * 1.6, 0, 0, 0).box(-0.5f, 0, -0.5f, 1, 4, 1, 0f, (f, x, y, w, h) -> noise(y == h - 1 ? 0xF0D080 : 0xB08030, 6));
        }
        // Gola franzida de arlequim, com a gravata-borboleta vermelha na frente.
        Part ruff = named("ruff", torso, 0, -29, 0, 0, 0, 0);
        for (int i = 0; i < 22; i++)
        {
            double a = 360.0 * i / 22;
            boolean dark = i % 2 == 0;
            at(ruff, Math.sin(rad(a)) * 9.5, 0, Math.cos(rad(a)) * 7.5, 25, a, 0).box(-2.5f, -3, -1, 5, 5, 2, i * 0.002f,
                    (f, x, y, w, h) -> noise(dark ? 0x1A1420 : BONE, 4));
        }
        for (int s : new int[] {-1, 1})
            at(ruff, s * 2.6, 2, -8, 0, 0, s * 12).box(-2, -1.5f, -1, 4, 3, 2, 0f, (f, x, y, w, h) -> noise(y == 0 ? 0xE02A3A : 0xA01428, 5));
        at(ruff, 0, 2, -8.4, 0, 0, 0).box(-1, -1, -1, 2, 2, 2, 0f, (f, x, y, w, h) -> glow(0xF0C860));
        Part neck = named("neck", torso, 0, -30, 0, 0, 0, 0);
        up(neck, 6, 7, 6, 0f, skin(false));
        Part head = named("head", neck, 0, -6.5, -1, 0, 0, 0);
        head.box(-7, -17, -6, 14, 13, 12, 0f, FACE);
        // Queixo comprido, separado, com a fileira de dentes de verdade e os pontos da costura.
        Part jaw = named("jaw", head, 0, -4, 2, 0, 0, 0);
        jaw.box(-6, 0, -8, 12, 5, 10, 0f, (f, x, y, w, h) -> f == Face.TOP ? noise(0x3A0A16, 5) : noise(y == h - 1 ? BONE_D : BONE, 4));
        for (int i = 0; i < 9; i++)
        {
            at(head, -5.3 + i * 1.33, -4, -6.1, 0, 0, 0).box(-0.5f, 0, -0.5f, 1, 2, 1, 0f, FANG);
            at(jaw, -5.3 + i * 1.33, 0, -8.1, 0, 0, 0).box(-0.5f, -1.5f, -0.5f, 1, 2, 1, 0f, RFANG);
        }
        for (int i = 0; i < 5; i++)
            at(head, -4.8 + i * 2.4, -4.5, -6.3, 0, 0, 0).box(-0.5f, -0.5f, -0.5f, 1, 2, 1, 0f, (f, x, y, w, h) -> 0x1A0A10);
        // Cabelo preto e ralo caindo por baixo da cartola.
        for (int i = 0; i < 7; i++)
        {
            double a = -70 + i * 23;
            Part strand = named("hair" + i, head, Math.sin(rad(a)) * 7, -16, Math.cos(rad(a)) * 5.5 + 1, 0, 0, 0);
            strand.box(-1, 0, -1, 2, 12 + (i * 5) % 6, 2, 0f, (f, x, y, w, h) -> noise(y > h - 3 ? 0x2A2A34 : 0x0E0C12, 3));
        }
        // Chifres de carneiro com anéis, curvando para trás.
        for (int s : new int[] {-1, 1})
        {
            Part h = named("horn_" + (s < 0 ? "r" : "l"), head, s * 6.5, -14, 2, 0, 0, s * 35);
            curve(h, 0, 0, 0, s * 30, new int[] {5, 5, 4, 4, 3, 3, 2}, 6, 5, 0f,
                    (f, x, y, w, h2) -> noise(y % 3 == 0 ? 0x5A4838 : y == 0 ? 0x4A3A30 : 0x2A2018, 5));
        }
        // Cartola alta e torta (a do truque), com faixa vermelha, fivela, uma carta presa e um rasgo de onde sai luz.
        Part hat = named("hat", head, 1, -17, 0, 0, 0, 10);
        hat.box(-10, -1, -9, 20, 1, 18, 0f, (f, x, y, w, h) -> noise(f == Face.BOTTOM ? 0x5A0A18 : 0x16121C, 3));
        hat.box(-6, -16, -6, 12, 15, 12, 0f, (f, x, y, w, h) -> {
            if (f == Face.TOP) return noise(0x241E2C, 3);
            if (f == Face.BOTTOM) return 0x050307;
            if (y >= h - 4 && y < h - 1) return noise(RED, 6);
            if (f == Face.SIDE_B && x > 4 && x < 8 && y > 3 && y < 7) return glow(0xB04AF0);
            return noise(Math.floorMod(x * 3 + y, 13) == 0 ? 0x2A2434 : 0x1C1724, 3);
        });
        hat.box(-6.5f, -17, -6.5f, 13, 1, 13, 0f, (f, x, y, w, h) -> noise(0x2A2434, 3));
        at(hat, 0, -2.5, -6.3, 0, 0, 0).box(-1.5f, -1.5f, -0.5f, 3, 3, 1, 0f, (f, x, y, w, h) -> x == 1 && y == 1 ? 0x1A0A10 : glow(0xF0C860));
        at(hat, 3.5, -6, -6.4, 0, 0, -12).box(-2, -3, -0.5f, 4, 6, 1, 0f, (f, x, y, w, h) -> f == Face.FRONT && x == 1 && (y == 1 || y == 3) || f == Face.FRONT && x == 2 && y == 2 ? 0xC01020 : noise(0xF4EEE4, 2));
        // Braços compridos de manga vermelha, luvas brancas com garras e anéis. A direita segura a cruz dos fios.
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Part arm = named("arm_" + n, torso, s * 14, -26, 0, 0, 0, 0);
            arm.box(-3, 0, -3, 6, 22, 6, 0f, velvet(s + 11));
            Part fore = named("fore_" + n, arm, 0, 21.5, 0, 0, 0, 0);
            fore.box(-2.5f, 0, -2.5f, 5, 16, 5, 0f, velvet(s + 13));
            fore.box(-3, 14, -3, 6, 4, 6, 0f, (f, x, y, w, h) -> noise(y == 0 ? 0xF0D080 : Math.floorMod(x, 2) == 0 ? 0xC99A44 : 0xE8E2D6, 6));
            fore.box(-2, 17, -2, 4, 3, 4, 0f, GLOVE);
            Part hand = named("hand_" + n, fore, 0, 19.5, 0, 0, 0, 0);
            hand.box(-3.5f, 0, -1.5f, 7, 6, 3, 0f, (f, x, y, w, h) -> f == Face.FRONT && y == 2 && x % 2 == 1 ? noise(0xC8C0B4, 3) : GLOVE.paint(f, x, y, w, h));
            for (int k = 0; k < 4; k++)
            {
                Part g = named("finger_" + n + k, hand, -2.7 + k * 1.8, 5.5, 0, 0, 0, (1.5 - k) * 6);
                g.box(-0.5f, 0, -0.5f, 1, 6, 1, 0.2f, GLOVE);
                if (k == 1 || k == 3)
                    g.box(-0.5f, 2, -0.5f, 1, 1, 1, 0.45f, k == 1 ? (f, x, y, w, h) -> glow(0xB04AF0) : (f, x, y, w, h) -> noise(0xF0C860, 6));
                Part g2 = at(g, 0, 5.8, 0, 18, 0, 0);
                g2.box(-0.5f, 0, -0.5f, 1, 5, 1, 0.1f, GLOVE);
                at(g2, 0, 4.8, 0, 22, 0, 0).box(-0.5f, 0, -0.5f, 1, 4, 1, 0f, (f, x, y, w, h) -> noise(y > 1 ? 0x0A080C : 0x2C1E36, 3));
            }
            at(hand, s * 3.8, 1.5, 0, 0, 0, s * 40).box(-0.5f, 0, -0.5f, 1, 5, 1, 0.2f, GLOVE);
            if (s < 0)
            {
                // A cruz dos fios: madeira entalhada com pontas de prata e um olho no meio.
                Part control = named("control", hand, 0, 9, 0, 0, 0, 0);
                Painter wood = (f, x, y, w, h) -> noise(Math.floorMod(x + y * 3, 5) == 0 ? WOOD : WOOD_L, 6);
                control.box(-13, -1, -1, 26, 2, 2, 0f, wood);
                control.box(-1, -1, -11, 2, 2, 22, 0.05f, wood);
                control.box(-2, -2, -2, 4, 4, 4, 0f, (f, x, y, w, h) -> f == Face.TOP && x > 0 && x < 3 && y > 0 && y < 3 ? glow(0xE0141E) : noise(WOOD, 6));
                double[][] ends = {{-13, 0, 0}, {13, 0, 0}, {0, 0, -11}, {0, 0, 11}};
                for (int k = 0; k < 4; k++)
                {
                    at(control, ends[k][0], 0, ends[k][2], 0, 0, 0).box(-1.5f, -1.5f, -1.5f, 3, 3, 3, 0f, SILVER);
                    named("ctrl" + k, control, ends[k][0], 1.5, ends[k][2], 0, 0, 0).box(-0.5f, 0, -0.5f, 1, 1, 1, 0f, SILVER);
                }
            }
        }
    }
}

import java.io.File;

/**
 * Os mobs da segunda leva (um ou dois por elemento, para todos terem três): modelo 3D e pintura.
 * Usa as ajudas de Mobs.java (solid, fringe, glowing). Chão em y = 24, frente em -Z.
 * As peças com nome são as que client/beast/*Model anima; o resto é detalhe preso a elas.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Mobs.java tools/Bestiary.java
 *   java -cp build/tools Bestiary src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias]
 */
public class Bestiary extends Mobs
{
    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]);
        File preview = args.length > 2 ? new File(args[2]) : null;
        build(geodeTortoise(), textures, java, preview);
        build(moleSapper(), textures, java, preview);
        build(sparkFerret(), textures, java, preview);
        build(stormJelly(), textures, java, preview);
        build(rimeWraith(), textures, java, preview);
        build(glacierRam(), textures, java, preview);
        build(reefCrab(), textures, java, preview);
        build(orbitMoth(), textures, java, preview);
        build(sporeShambler(), textures, java, preview);
        build(sunStag(), textures, java, preview);
        build(kiteSerpent(), textures, java, preview);
    }

    /** Cor com luz de cima: topo mais claro, base mais escura, lados escurecendo para baixo. */
    static int lit(Face f, int y, int h, int base, int n)
    {
        int d = switch (f)
        {
            case TOP -> 14;
            case BOTTOM -> -22;
            default -> (int) Math.round(6 - 16.0 * y / Math.max(1, h - 1));
        };
        return noise(shade(base, d), n);
    }

    static Painter litP(int base, int n)
    {
        return (f, x, y, w, h) -> lit(f, y, h, base, n);
    }

    /** Pernas de quadrúpede em (±x, y, ±z), com coxa, canela e casco/pata com dedos. */
    static void legs(Model m, Part parent, float x, float y, float z, int w, int len, Painter p, Painter hoof)
    {
        String[] names = {"leg_fr", "leg_fl", "leg_br", "leg_bl"};
        for (int i = 0; i < 4; i++)
        {
            float sx = i % 2 == 0 ? -1 : 1, sz = i < 2 ? -1 : 1;
            Part leg = m.part(names[i], parent, x * sx, y, z * sz);
            int thigh = Math.max(1, len / 2);
            leg.box(-w / 2f - 0.5f, -1, -w / 2f - 0.5f, w + 1, thigh + 1, w + 1, p);          // coxa mais grossa
            leg.box(-w / 2f, thigh, -w / 2f, w, len - thigh - 1, w, p);
            leg.box(-w / 2f - 0.25f, len - 1, -w / 2f - 0.75f, w + 0.5f, 1, w + 0.75f, hoof);
        }
    }

    // =====================================================================
    // Terra: Tartaruga Geodo, o casco é um geodo rachado com cristais por dentro.
    // =====================================================================

    static final int GT_STONE = 0x6E6660, GT_STONE_D = 0x4A4440, GT_MOSS = 0x5A7A3A, GT_SKIN = 0x7A8A6A, GT_BELLY = 0xC8B890;

    static Model geodeTortoise()
    {
        Model m = new Model("geode_tortoise", "GeodeTortoise", 128, 128);
        Painter shell = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(GT_BELLY, 4);
            int n = Math.floorMod(x * 7 + y * 13 + f.ordinal() * 3, 17);
            if (n == 0) return noise(GT_MOSS, 6);
            if (n == 5 && f == Face.TOP) return noise(shade(GT_MOSS, 18), 6);
            if ((x % 4 == 0) || (y % 4 == 0 && f == Face.TOP)) return noise(GT_STONE_D, 4);    // juntas das placas
            return lit(f, y, h, GT_STONE, 5);
        };
        Painter skin = (f, x, y, w, h) -> {
            if ((x + y * 2) % 4 == 0) return noise(shade(GT_SKIN, -18), 3);                  // escamas
            return lit(f, y, h, GT_SKIN, 4);
        };
        Painter crack = (f, x, y, w, h) -> f == Face.TOP && Math.abs(x - w / 2.0 + Math.sin(y * 0.9) * 1.5) < 1.3
                ? glow((x + y) % 3 == 0 ? 0xE0C8FF : 0x9A5AE8) : shell.paint(f, x, y, w, h);
        Part body = m.part("body", null, 0, 17, 0);
        body.box(-7, -4, -8, 14, 5, 16, shell);
        body.box(-7.5f, -1, -8.5f, 15, 1, 17, (f, x, y, w, h) -> noise(f == Face.TOP ? GT_STONE : shade(GT_STONE_D, -8), 3));  // aba do casco
        body.box(-6, -7, -7, 12, 3, 14, crack);
        body.box(-4, -8, -5, 8, 1, 10, crack);
        body.box(-6, 1, -7, 12, 1, 14, (f, x, y, w, h) -> noise((x + y) % 3 == 0 ? shade(GT_BELLY, -20) : GT_BELLY, 3));
        // Placas soltas e pedrinhas no casco, e musgo pendurado na borda.
        body.box(-6.5f, -6, 3, 3, 2, 3, shell);
        body.box(3.5f, -5.5f, -6, 3, 2, 3, shell);
        body.box(4, -7.5f, 2, 2, 1, 2, (f, x, y, w, h) -> noise(GT_MOSS, 6));
        for (int k = 0; k < 6; k++)
            body.box(-6 + k * 2.4f, 0, k % 2 == 0 ? -8.75f : 8, 1, 2, 0.75f, (f, x, y, w, h) -> noise(y == 0 ? GT_MOSS : shade(GT_MOSS, -15), 4));
        // Cristais saindo da rachadura (a peça anima: brilham e crescem quando ela se fecha).
        Part crystals = m.part("crystals", body, 0, -8, 0);
        int[][] cs = {{-1, -5, -2, 2, 5, 2}, {1, -3, 1, 1, 3, 1}, {-2, -2, 2, 1, 2, 1}, {0, -2, -4, 1, 2, 1}, {-1, -4, 3, 2, 4, 1},
                {1, -2, -2, 1, 2, 1}, {-2, -3, -1, 1, 3, 1}, {0, -1, 4, 1, 1, 1}};
        for (int i = 0; i < cs.length; i++)
        {
            int[] c = cs[i];
            int tone = i % 3 == 0 ? 0xB070FF : i % 3 == 1 ? 0x6AE0D8 : 0xF070C0;
            crystals.box(c[0], c[1], c[2], c[3], c[4], c[5], (f, x, y, w, h) -> glow(y == 0 ? 0xF8F0FF : x == 0 ? shade(tone, 30) : tone));
        }
        Part head = m.part("head", body, 0, -1, -8);
        head.box(-2.5f, -2.5f, -5, 5, 4, 5, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 0 || x == 4)) return glow(0xF0B030);
            if (f == Face.FRONT && y == 0 && (x == 0 || x == 4)) return noise(0x3A3630, 2);   // sobrancelha de pedra
            return skin.paint(f, x, y, w, h);
        });
        head.box(-2, -3.5f, -4, 4, 1, 3, shell);                                                // placa de pedra na testa
        head.box(-1.5f, 0.5f, -6, 3, 1, 1.5f, solid(0x3A3A2A, 3));                              // bico
        head.box(-1, 1.5f, -5.5f, 2, 0.5f, 1, solid(0x2A2A20, 2));
        head.box(-2.5f, 1.5f, -4, 5, 1, 3, (f, x, y, w, h) -> noise(GT_BELLY, 3));              // papada
        head.box(-3, -1, -2, 6, 3, 2, skin);                                                    // pescoço enrugado
        Part tail = m.part("tail", body, 0, -1, 8);
        tail.box(-1, -1, 0, 2, 2, 3, skin);
        tail.box(-0.5f, -0.5f, 3, 1, 1, 2, skin);
        tail.box(-0.5f, -1.5f, 0.5f, 1, 1, 1, glowing(0xB070FF));
        legs(m, null, 5, 19, 5, 3, 5, skin, (f, x, y, w, h) -> f == Face.FRONT && x % 2 == 0 ? noise(0xD8D0B8, 2) : noise(0x3A3630, 3));
        return m;
    }

    // =====================================================================
    // Terra: Toupeira Sapadora, cava por baixo da terra com capacete de mineiro.
    // =====================================================================

    static Model moleSapper()
    {
        Model m = new Model("mole_sapper", "MoleSapper", 128, 128);
        Painter fur = (f, x, y, w, h) -> {
            if ((x * 3 + y) % 7 == 0) return noise(0x2A2026, 3);
            return lit(f, y, h, 0x3E3238, 4);
        };
        Painter pink = litP(0xE8A0A8, 3);
        Painter leather = (f, x, y, w, h) -> (x + y * 3) % 9 == 0 && f == Face.FRONT ? noise(0xB0B4B8, 2) : lit(f, y, h, 0x6A4424, 4);
        Part body = m.part("body", null, 0, 16, 0, -0.3f, 0, 0);
        body.box(-4, -7, -3, 8, 8, 6, (f, x, y, w, h) -> f == Face.FRONT && x > 1 && x < w - 2 && y > 2 ? noise(0x5A4A50, 4) : fur.paint(f, x, y, w, h));
        body.box(-3.5f, 0, -2.5f, 7, 3, 5, fur);                                                // quadril
        body.box(-3, -2, 3, 6, 3, 1, fur);
        // Alças de couro, cinto com dinamite e mochila de pá.
        body.box(-4.25f, -7.25f, -3.25f, 1.5f, 8, 6.5f, leather);
        body.box(2.75f, -7.25f, -3.25f, 1.5f, 8, 6.5f, leather);
        body.box(-4.5f, -0.5f, -3.5f, 9, 1.5f, 7, leather);
        body.box(-3, -1, -4.5f, 1, 3, 1, (f, x, y, w, h) -> f == Face.TOP ? glow(0xFFC040) : noise(0xC02A22, 3));
        body.box(-1.6f, -1, -4.5f, 1, 3, 1, (f, x, y, w, h) -> f == Face.TOP ? glow(0xFFC040) : noise(0xC02A22, 3));
        body.box(2, -1.5f, -4.25f, 2, 2, 1, solid(0xB08420, 3));                                // fivela
        body.box(-3, -6, 3, 6, 6, 2, leather);                                                  // mochila
        Part shovel = m.part("shovel", body, 1.5f, -6, 4.5f, 0, 0, 0.5f);
        shovel.box(-0.5f, -6, -0.5f, 1, 9, 1, (f, x, y, w, h) -> noise(0x7A5430, 3));
        shovel.box(-1.5f, -9, -0.75f, 3, 3, 0.5f, (f, x, y, w, h) -> noise(y == 0 ? 0xD0D4D8 : 0x8A9098, 3));
        Part head = m.part("head", body, 0, -7, -1, 0.3f, 0, 0);
        head.box(-3, -4, -4, 6, 5, 5, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 4)) return 0x0C0A0C;             // olhinhos fechados
            if (f == Face.FRONT && y == 3 && (x == 1 || x == 4)) return noise(0x6A5A60, 2);
            return fur.paint(f, x, y, w, h);
        });
        head.box(-2, -1, -5.5f, 4, 2, 2, fur);                                                  // bochechas
        head.box(-1, -1.5f, -7, 2, 2, 3, (f, x, y, w, h) -> f == Face.FRONT ? noise(0xE88AA0, 4) : pink.paint(f, x, y, w, h));
        // A estrela do focinho: tentáculos rosas em volta do nariz.
        for (int k = 0; k < 6; k++)
        {
            double a = k * Math.PI / 3;
            head.box((float) (Math.cos(a) * 1.4) - 0.5f, -0.5f + (float) (Math.sin(a) * 1.2) - 0.5f, -7.75f, 1, 1, 1, (f, x, y, w, h) -> noise(0xF4A8B8, 3));
        }
        head.box(-1.5f, 0.5f, -5, 3, 1, 1, (f, x, y, w, h) -> f == Face.FRONT && x % 2 == 0 ? 0xF8F4E8 : 0x3A2A2E);     // dentinhos
        // Capacete de mineiro com a lanterna acesa.
        head.box(-3.5f, -5.5f, -4.5f, 7, 2, 6, (f, x, y, w, h) -> lit(f, y, h, 0xD8A830, 4));
        head.box(-2.5f, -6.5f, -3.5f, 5, 1, 4, (f, x, y, w, h) -> lit(f, y, h, 0xE8B838, 3));
        head.box(-4, -4, -5, 8, 0.5f, 7, (f, x, y, w, h) -> noise(0xA07818, 3));                // aba
        head.box(-1.5f, -5.5f, -5.25f, 3, 2.5f, 1, solid(0x6A6460, 2));
        head.box(-1, -5, -5.75f, 2, 1.5f, 0.5f, (f, x, y, w, h) -> glow(0xFFF4C0));
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part arm = m.part(s == 0 ? "arm_r" : "arm_l", body, 4.5f * sx, -5, -1, 0, 0, 0.2f * sx);
            arm.box(-1.5f, 0, -1.5f, 3, 5, 3, fur);
            arm.box(-2, -0.5f, -2, 4, 2, 4, fur);                                               // ombro peludo
            arm.box(-2.5f, 5, -3, 5, 1, 5, pink);                                               // palma larga de cavar
            for (int k = 0; k < 4; k++)                                                         // garras
                arm.box(-2.25f + k * 1.2f, 5.5f, -3.75f, 0.9f, 2.5f, 1, (f, x, y, w, h) -> noise(y == 0 ? 0xE8E0C8 : 0xA89878, 3));
        }
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part leg = m.part(s == 0 ? "leg_r" : "leg_l", null, 2 * sx, 18, 1);
            leg.box(-1.5f, 0, -1.5f, 3, 5, 3, fur);
            leg.box(-1.75f, 5, -2.75f, 3.5f, 1, 4.5f, pink);
            for (int k = 0; k < 3; k++)
                leg.box(-1.25f + k * 1.1f, 5.25f, -3.25f, 0.75f, 0.75f, 0.75f, solid(0xD8D0B8, 2));
        }
        return m;
    }

    // =====================================================================
    // Relâmpago: Furão Faísca, comprido, com um raio azul no lombo.
    // =====================================================================

    static Model sparkFerret()
    {
        Model m = new Model("spark_ferret", "SparkFerret", 128, 128);
        Painter fur = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0xF4EEE0, 3);
            if (f == Face.TOP && Math.abs(x - w / 2.0 - (y % 4 < 2 ? 0.6 : -0.6)) < 0.7) return glow(0x6AD8FF);   // raio no lombo
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y >= h - 1) return noise(0xF4EEE0, 3);
            if ((x * 3 + y * 2) % 7 == 0) return noise(0xB05A18, 3);
            return lit(f, y, h, 0xE08A34, 4);
        };
        Painter cream = litP(0xF4EEE0, 3);
        Painter dark = litP(0x3A2A20, 3);
        Part body = m.part("body", null, 0, 19, 0);
        body.box(-2, -2, -6, 4, 4, 12, fur);
        body.box(-2.25f, -2.25f, -6.5f, 4.5f, 3, 4, fur);                                     // ombros
        body.box(-1.5f, 0.5f, -7, 3, 2, 3, cream);                                             // peito branco
        // Faíscas eriçadas no lombo (pelos em pé).
        for (int k = 0; k < 5; k++)
            body.box(-0.5f + (k % 2 == 0 ? -0.6f : 0.6f), -3.5f + (k % 2) * 0.5f, -4.5f + k * 2.2f, 1, 1.5f, 1, glowing(k % 2 == 0 ? 0x6AD8FF : 0xEAFBFF));
        // Coleira com sino de cobre.
        body.box(-2.5f, -2.5f, -6.25f, 5, 1, 1, solid(0x2A5A9A, 3));
        body.box(-0.75f, -1.75f, -6.75f, 1.5f, 1.5f, 1, (f, x, y, w, h) -> glow(0xE8A040));
        Part head = m.part("head", body, 0, -1, -6);
        head.box(-2, -2, -4, 4, 3, 4, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 0 || x == 3)) return glow(0xFFE84A);
            if (f == Face.FRONT && y == 0) return dark.paint(f, x, y, w, h);                 // máscara
            if (f == Face.FRONT && y == 2) return noise(0xF4EEE0, 3);
            return fur.paint(f, x, y, w, h);
        });
        head.box(-2.5f, -1, -3, 1, 2, 2, cream);                                                // bochechas
        head.box(1.5f, -1, -3, 1, 2, 2, cream);
        head.box(-1, -0.5f, -5.5f, 2, 2, 2, (f, x, y, w, h) -> f == Face.FRONT && y == 0 ? 0x2A1A14 : noise(0xF4EEE0, 3));
        head.box(-0.5f, -0.75f, -5.75f, 1, 0.75f, 0.5f, solid(0xE88AA0, 2));                   // narizinho
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            head.box(sx < 0 ? -2 : 0.75f, -3, -2, 1.25f, 1.25f, 1, (f, x, y, w, h) -> f == Face.FRONT ? noise(0xE8A8B8, 2) : fur.paint(f, x, y, w, h));
            head.box(sx < 0 ? -1.75f : 1, -4, -1.75f, 0.75f, 1, 0.5f, glowing(0x6AD8FF));        // faísca na orelha
            for (int k = 0; k < 2; k++)                                                          // bigodes
                head.box(sx < 0 ? -3.5f : 1.5f, 0.25f + k * 0.5f, -5, 2, 0.25f, 0.25f, solid(0xF8F8F8, 1));
        }
        Part tail = m.part("tail", body, 0, -1, 6, -0.3f, 0, 0);
        tail.box(-1, -1, 0, 2, 2, 4, fur);
        tail.box(-1.25f, -1.25f, 2, 2.5f, 2.5f, 2, fur);
        Part tip = m.part("tail_tip", tail, 0, 0, 4);
        tip.box(-1.5f, -1.5f, 0, 3, 3, 4, (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? 0xFFE84A : 0x6AD8FF));
        tip.box(-1, -1, 4, 2, 2, 1, glowing(0xFFFFFF));
        tip.box(-0.5f, -2.5f, 1, 1, 1, 2, glowing(0xFFE84A));                                  // raio em zigue-zague saindo da ponta
        tip.box(-0.5f, 1.5f, 2.5f, 1, 1, 2, glowing(0x6AD8FF));
        legs(m, null, 1.5f, 21, 4.5f, 2, 3, fur, dark);
        return m;
    }

    // =====================================================================
    // Relâmpago: Água-viva Tempestade, um sino de nuvem com tentáculos de raio.
    // =====================================================================

    static Model stormJelly()
    {
        Model m = new Model("storm_jelly", "StormJelly", 128, 128);
        Painter cloud = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return glow((x + y) % 3 == 0 ? 0x6AD8FF : 0x3A5A8A);
            int n = Math.floorMod(x * 5 + y * 3, 11);
            int base = n < 3 ? 0x9AA4B4 : n < 6 ? 0xC4CCD8 : 0xE0E6EE;
            return lit(f, y, h, base, 4);
        };
        Painter dark = (f, x, y, w, h) -> {
            if ((x * 7 + y * 3) % 13 == 0) return glow(0xFFE84A);                              // relâmpagos dentro da nuvem
            return lit(f, y, h, 0x5A6478, 4);
        };
        Part bell = m.part("bell", null, 0, 8, 0);
        bell.box(-6, -4, -6, 12, 5, 12, cloud);
        bell.box(-4, -6, -4, 8, 2, 8, cloud);
        bell.box(-2, -7, -2, 4, 1, 4, cloud);
        // Fofuras de nuvem nas bordas, mais escuras por baixo (nuvem de chuva).
        bell.box(-7, -2, -3, 2, 3, 6, cloud);
        bell.box(5, -2, -3, 2, 3, 6, cloud);
        bell.box(-3, -2, -7, 6, 3, 2, cloud);
        bell.box(-3, -2, 5, 6, 3, 2, cloud);
        bell.box(-5, -5, 1, 3, 2, 3, cloud);
        bell.box(2, -5, -4, 3, 2, 3, cloud);
        bell.box(-5.5f, 0, -5.5f, 11, 1, 11, dark);
        bell.box(-5, 1, -5, 10, 1, 10, (f, x, y, w, h) -> glow(edge(x, y, w, h) ? 0xFFE84A : 0x4A7ACA));
        // O núcleo: um coração de raio visível por baixo do sino.
        bell.box(-2, -1, -2, 4, 3, 4, 0.2f, (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? 0xFFFFFF : 0x8AE8FF));
        bell.box(-1, 2, -1, 2, 1, 2, glowing(0xFFE84A));
        // Gotas de chuva penduradas.
        for (int k = 0; k < 6; k++)
        {
            double a = k * Math.PI / 3 + 0.5;
            bell.box((float) (Math.cos(a) * 5.5) - 0.25f, 2, (float) (Math.sin(a) * 5.5) - 0.25f, 0.5f, 1.5f, 0.5f, glowing(0x9AD8FF));
        }
        for (int i = 0; i < 8; i++)
        {
            double a = i * Math.PI / 4;
            int tone = i % 2 == 0 ? 0xFFE84A : 0x8AE8FF;
            Part t = m.part("tentacle" + i, bell, (float) (Math.cos(a) * 3.8), 1.5f, (float) (Math.sin(a) * 3.8));
            t.box(-0.5f, 0, -0.5f, 1, 7, 1, (f, x, y, w, h) -> glow(y % 3 == 0 ? 0xFFFFFF : tone));
            t.box(-0.75f, 2, -0.75f, 1.5f, 1, 1.5f, glowing(0x3A5A8A));                         // nós do tentáculo
            Part b = m.part("tentacle" + i + "b", t, 0, 7, 0);
            b.box(-0.5f, 0, -0.5f, 1, 6, 1, (f, x, y, w, h) -> glow(y % 2 == 0 ? tone : 0x3A5A8A));
            b.box(i % 2 == 0 ? 0.5f : -1.5f, 2, -0.5f, 1, 1, 1, glowing(tone));                  // galho de raio
            b.box(-0.75f, 5.5f, -0.75f, 1.5f, 1, 1.5f, glowing(0xFFFFFF));                        // faísca na ponta
        }
        return m;
    }

    // =====================================================================
    // Gelo: Espectro de Geada, capuz e manto flutuando, máscara de gelo e garras de pingente.
    // =====================================================================

    static Model rimeWraith()
    {
        Model m = new Model("rime_wraith", "RimeWraith", 128, 128);
        Painter cloth = (f, x, y, w, h) -> {
            double t = (double) y / Math.max(1, h - 1);
            if ((x * 3 + y * 7) % 31 == 0) return noise(0xEAF6FF, 2);                          // geada grudada
            if (x % 3 == 0 && f != Face.TOP) return noise(shade(mix(0x6A8AB4, 0x2A3A5A, t * 0.6), -14), 3);   // dobras
            return lit(f, y, h, mix(0x6A8AB4, 0x2A3A5A, t * 0.6), 4);
        };
        Painter frost = (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0xEAF6FF : 0xC8E4F4, 2);
        Painter ice = (f, x, y, w, h) -> glow(y == 0 || x == 0 ? 0xEAFBFF : 0x8AD4F4);
        Part body = m.part("body", null, 0, 5, 0);
        body.box(-4, 0, -2.5f, 8, 9, 5, cloth);
        body.box(-5, 9, -3, 10, 7, 6, fringe(cloth));
        body.box(-4.5f, -0.5f, -3, 9, 2, 6, frost);                                              // gola de geada
        body.box(-1, 2, -3, 2, 5, 0.5f, (f, x, y, w, h) -> glow(y % 2 == 0 ? 0x6AE8FF : 0x3A8ACA));   // a "veia" de gelo do peito
        body.box(-4.5f, 6, -3, 9, 1, 6, solid(0x2A3A5A, 3));                                     // faixa
        body.box(-1, 5.5f, -3.5f, 2, 2, 1, ice);                                                 // broche de gelo
        for (int k = 0; k < 7; k++)                                                              // pingentes da barra
            body.box(-4.5f + k * 1.5f, 16, (k % 2 == 0) ? -3 : 2, 1, 2 + k % 3, 1, glowing(k % 2 == 0 ? 0xBEEBFF : 0x8AD4F4));
        body.box(-3, 16, -1, 6, 1, 2, fringe(cloth));
        Part head = m.part("head", null, 0, 5, 0);
        head.box(-4, -8, -4, 8, 8, 8, cloth);
        head.box(-4.5f, -8.5f, -2, 9, 8, 6, cloth);                                              // capuz em volta
        head.box(-3, -6.5f, -4.5f, 6, 6, 1, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return noise(0xDDEEFA, 2);
            if (y == 2 && (x == 1 || x == 4)) return glow(0x6AE8FF);
            if (y == 1 && (x == 1 || x == 4)) return 0x3A5A7A;                                  // sobrancelhas tristes
            if (y == 4 && x >= 2 && x <= 3) return 0x2A3A5A;
            if (x == 2 && y == 0) return noise(0x9ACAEA, 2);                                     // rachadura da máscara
            return noise(0xEAF6FF, 2);
        });
        head.box(-3.5f, -7.5f, -4.75f, 7, 1, 1, ice);                                            // tiara de gelo
        for (int k = 0; k < 3; k++)
            head.box(-2.5f + k * 2, -9.5f + (k == 1 ? -1 : 0), -4.5f, 1, 2 + (k == 1 ? 1 : 0), 1, ice);
        head.box(-1, -10, 0, 2, 2, 3, cloth);                                                    // ponta do capuz
        head.box(-0.5f, -10.5f, 3, 1, 1, 2, cloth);
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part arm = m.part(s == 0 ? "arm_r" : "arm_l", null, 5 * sx, 6, 0, 0, 0, 0.15f * sx);
            arm.box(-1.5f, 0, -1.5f, 3, 7, 3, fringe(cloth));
            arm.box(-2, -0.5f, -2, 4, 2, 4, frost);                                              // ombreira de geada
            arm.box(-2, 5, -2, 4, 2, 4, fringe(cloth));                                          // manga larga
            arm.box(-1, 6.5f, -1, 2, 1, 2, solid(0xB8D8EC, 2));                                  // mão pálida
            for (int k = 0; k < 3; k++)
                arm.box(-1.2f + k * 1.1f, 7, -0.5f, 0.8f, 4 - k % 2, 0.8f, glowing(k == 1 ? 0xDFF6FF : 0x9FDCF6));
        }
        for (int k = 0; k < 3; k++)
        {
            Part sh = m.part("shard" + k, null, 0, 8, 0);
            sh.box(-0.5f, -1.5f, -0.5f, 1, 3, 1, 0.1f, glowing(k == 1 ? 0xDFF6FF : 0x9FDCF6));
            sh.box(-1, -0.5f, -0.25f, 2, 1, 0.5f, glowing(0xEAFBFF));                            // estrela de gelo
            sh.box(-0.25f, -2.25f, -0.25f, 0.5f, 0.75f, 0.5f, glowing(0xFFFFFF));
        }
        return m;
    }

    // =====================================================================
    // Gelo: Carneiro Glacial, lã gelada e chifres de gelo enrolados.
    // =====================================================================

    static Model glacierRam()
    {
        Model m = new Model("glacier_ram", "GlacierRam", 128, 128);
        Painter wool = (f, x, y, w, h) -> {
            int n = Math.floorMod(x * 3 + y * 5 + f.ordinal(), 7);
            if (n == 0) return noise(0xB8D8F0, 3);                                               // cristais de gelo na lã
            if (n == 3 && f == Face.TOP) return glow(0xD8F4FF);
            return lit(f, y, h, n < 3 ? 0xE8F2FA : 0xF6FAFE, 3);
        };
        Painter face = (f, x, y, w, h) -> {
            if ((x + y) % 3 == 0) return noise(0x5A6A7A, 3);
            return lit(f, y, h, 0x6E7E8E, 3);
        };
        Painter horn = (f, x, y, w, h) -> noise(y % 2 == 0 ? 0xA8C8E0 : 0x88A8C8, 3);            // anéis do chifre
        Painter ice = (f, x, y, w, h) -> glow(y == 0 || x == 0 ? 0xEAFBFF : 0x8AD4F4);
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-5, -5, -8, 10, 9, 16, wool);
        // Tufos de lã para ficar fofo, e o lombo coberto de gelo.
        body.box(-5.5f, -4, -6, 11, 7, 4, wool);
        body.box(-5.5f, -4, 2, 11, 7, 4, wool);
        body.box(-3, -6, -6, 6, 1, 12, (f, x, y, w, h) -> f == Face.TOP && (x + y) % 3 == 0 ? glow(0xBEEBFF) : wool.paint(f, x, y, w, h));
        body.box(-4, -5.5f, -9, 8, 7, 2, fringe(wool));                                          // peitoral
        for (int k = 0; k < 5; k++)                                                              // pingentes de gelo na barriga
            body.box(-3 + k * 1.5f, 4, -4 + (k % 2) * 6, 1, 1.5f + k % 2, 1, glowing(0xBEEBFF));
        // Sino de gelo no pescoço.
        body.box(-1, 1, -10, 2, 2, 1.5f, ice);
        body.box(-3, -1, -9.5f, 6, 1, 1, solid(0x3A6A9A, 3));
        Part head = m.part("head", body, 0, -3, -8);
        head.box(-2.5f, -3, -6, 5, 5, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 0 || x == 4)) return glow(0x6AD8FF);
            if (f == Face.FRONT && y == 3 && (x == 1 || x == 3)) return noise(0x2A3440, 2);    // narinas
            return face.paint(f, x, y, w, h);
        });
        head.box(-2, -1, -7, 4, 3, 1.5f, face);                                                  // focinho
        head.box(-1.5f, 2, -6.5f, 3, 1.5f, 3, (f, x, y, w, h) -> noise(0xE8F2FA, 3));            // barbicha
        head.box(-3, -4, -3, 6, 2, 4, wool);                                                     // topete
        head.box(-2, -5, -2, 4, 1, 2, wool);
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            head.box(sx < 0 ? -4.5f : 2.5f, -1.5f, -2.5f, 2, 1, 1.5f, face);                      // orelhas caídas
            Part hn = m.part(s == 0 ? "horn_r" : "horn_l", head, 2.5f * sx, -3, -1, 0, 0, 0);
            hn.box(sx < 0 ? -2 : 0, -2.5f, -1.5f, 2.5f, 2.5f, 4.5f, horn);                        // base grossa
            hn.box(sx < 0 ? -3 : 1, -1.5f, 2.5f, 2, 4.5f, 2, horn);                              // descendo atrás
            hn.box(sx < 0 ? -3.5f : 1.5f, 2.5f, -0.5f, 2, 2, 3, horn);                           // voltando para frente
            hn.box(sx < 0 ? -3 : 1, 3, -2.5f, 1.5f, 1.5f, 2, ice);                                // ponta de gelo
            hn.box(sx < 0 ? -2.75f : 1.75f, 3.25f, -3.5f, 1, 1, 1, ice);
            hn.box(sx < 0 ? -2.5f : 0.5f, -3.25f, 0, 1, 1, 1, ice);                              // cristal crescendo no chifre
        }
        legs(m, null, 3, 16, 5.5f, 3, 8, face, (f, x, y, w, h) -> f == Face.FRONT && x == 1 ? 0x1A2028 : noise(0x2A3440, 3));
        Part tail = m.part("tail", body, 0, -3, 8);
        tail.box(-1.5f, 0, 0, 3, 3, 2, wool);
        tail.box(-1, 0.5f, 1.5f, 2, 2, 1, wool);
        return m;
    }

    // =====================================================================
    // Água: Caranguejo Recife, com corais nas costas e uma garra enorme.
    // =====================================================================

    static Model reefCrab()
    {
        Model m = new Model("reef_crab", "ReefCrab", 128, 128);
        Painter shell = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0xF0C8A8, 3);
            if ((x * 3 + y) % 5 == 0) return noise(0xA8381E, 3);                                 // pintas
            if (f == Face.TOP && (x * 2 + y * 5) % 11 == 0) return noise(0xF08A5A, 3);
            return lit(f, y, h, 0xD0582E, 4);
        };
        Painter belly = litP(0xF0C8A8, 3);
        Painter tip = (f, x, y, w, h) -> noise(0x3A1A14, 2);
        Part body = m.part("body", null, 0, 19, 0);
        body.box(-5, -3, -4, 10, 4, 8, shell);
        body.box(-4, -4, -3, 8, 1, 6, shell);                                                    // domo da carapaça
        body.box(-5.5f, -2, -3, 1, 2, 6, shell);                                                 // bordas serrilhadas
        body.box(4.5f, -2, -3, 1, 2, 6, shell);
        for (int k = 0; k < 4; k++)
        {
            body.box(-5.75f, -2.5f, -2.5f + k * 1.6f, 0.75f, 0.75f, 0.75f, tip);
            body.box(5, -2.5f, -2.5f + k * 1.6f, 0.75f, 0.75f, 0.75f, tip);
        }
        body.box(-3, 1, -3, 6, 1, 6, belly);
        body.box(-2, -1, -4.5f, 4, 2, 1, (f, x, y, w, h) -> f == Face.FRONT && y == 1 ? noise(0x5A1A14, 2) : belly.paint(f, x, y, w, h));   // boca
        // Jardim de corais, anêmona e uma conchinha.
        int[][] coral = {{-4, -7, -2, 1, 3, 1, 0xF06A9A}, {-3, -6, 1, 2, 2, 2, 0x9A5AE0}, {1, -8, -1, 1, 4, 1, 0x4AD8C8}, {2, -6, 1, 2, 2, 1, 0xF0A03A},
                {-1, -6, 2, 1, 2, 1, 0xF06A9A}, {3, -7, -3, 1, 3, 1, 0x9A5AE0}, {0, -5, -2, 2, 1, 2, 0x4AD8C8}, {-5, -8, -2, 1, 1, 1, 0xF06A9A},
                {0, -9, -1, 1, 1, 1, 0x4AD8C8}, {2, -8, -1, 1, 1, 1, 0x4AD8C8}, {-2, -5, -3, 1, 1, 1, 0xF0E03A}};
        for (int[] c : coral)
        {
            int tone = c[6];
            body.box(c[0], c[1], c[2], c[3], c[4], c[5], (f, x, y, w, h) -> y == 0 ? glow(shade(tone, 30)) : noise(tone, 6));
        }
        body.box(-3.5f, -5, -1, 1, 1, 1, glowing(0xFFF4B0));                                     // pérola
        for (int k = 0; k < 5; k++)                                                              // anêmona
            body.box(-1.75f + k * 0.8f, -6 - (k % 2), 0, 0.5f, 2 + k % 2, 0.5f, glowing(k % 2 == 0 ? 0xF070E0 : 0xFFB0F0));
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part eye = m.part(s == 0 ? "eye_r" : "eye_l", body, 1.5f * sx, -3, -3.5f);
            eye.box(-0.5f, -3, -0.5f, 1, 3, 1, shell);
            eye.box(-1, -4.5f, -1, 2, 1.5f, 2, (f, x, y, w, h) -> f == Face.TOP ? noise(0x1A1A1A, 2) : y == 0 && x == 0 ? glow(0xFFFFFF) : glow(0xFFE84A));
        }
        // Garra grande (direita) e a pequena (esquerda), com a pinça de baixo solta para estalar.
        Part clawR = m.part("claw_r", body, -5, -1, -3, 0, 0.5f, 0);
        clawR.box(-1, -1, -4, 2, 2, 4, shell);
        clawR.box(-1.5f, -1.5f, -5, 3, 3, 1.5f, shell);                                          // junta
        clawR.box(-2.5f, -2.5f, -9, 5, 3, 5, shell);
        clawR.box(-2, -3.5f, -8, 4, 1, 3, (f, x, y, w, h) -> noise(0xF06A9A, 5));                 // coral na garra grande
        clawR.box(-2.5f, -2.5f, -10.5f, 5, 2, 1.5f, (f, x, y, w, h) -> f == Face.BOTTOM ? noise(0xF0E8D8, 2) : shell.paint(f, x, y, w, h));
        clawR.box(-2, -0.75f, -10.75f, 4, 0.75f, 1, tip);                                         // dentes de cima
        Part pr = m.part("pincer_r", clawR, 0, 0.5f, -4);
        pr.box(-2, 0, -5, 4, 1, 5, belly);
        pr.box(-2, 1, -6.5f, 4, 0.75f, 1.5f, tip);
        Part clawL = m.part("claw_l", body, 5, -1, -3, 0, -0.4f, 0);
        clawL.box(-1, -1, -3, 2, 2, 3, shell);
        clawL.box(-1.5f, -1.5f, -6, 3, 2, 3, shell);
        clawL.box(-1.5f, -1.5f, -7, 3, 1.5f, 1, tip);
        Part pl = m.part("pincer_l", clawL, 0, 0.5f, -3);
        pl.box(-1, 0, -3, 2, 1, 3, belly);
        pl.box(-1, 0, -4, 2, 0.75f, 1, tip);
        for (int i = 0; i < 6; i++)
        {
            float sx = i < 3 ? -1 : 1;
            float z = -2 + (i % 3) * 2;
            Part leg = m.part("leg" + i, body, 5 * sx, 0, z, 0, 0, sx * 0.9f);
            leg.box(sx < 0 ? -3 : 0, -0.75f, -0.75f, 3, 1.5f, 1.5f, shell);                      // coxa
            leg.box(sx < 0 ? -5.5f : 3, -0.5f, -0.5f, 2.5f, 1, 1, shell);
            leg.box(sx < 0 ? -6.5f : 5.5f, -0.25f, -0.25f, 1, 0.5f, 0.5f, tip);                    // ponta afiada
        }
        return m;
    }

    // =====================================================================
    // Gravidade: Mariposa Órbita, peluda, de asas cor de noite, com pedrinhas girando em volta.
    // =====================================================================

    static Model orbitMoth()
    {
        Model m = new Model("orbit_moth", "OrbitMoth", 128, 128);
        Painter fuzz = (f, x, y, w, h) -> {
            if ((x + y) % 3 == 0) return noise(0x6A5A7A, 5);
            return lit(f, y, h, 0x8A7A9A, 5);
        };
        Painter wing = (f, x, y, w, h) -> {
            if (f != Face.TOP && f != Face.BOTTOM) return noise(0x2A1E44, 3);
            double cx = w * 0.6, cy = h * 0.5, r = Math.hypot(x - cx, (y - cy) * 1.2);
            if (r < 1.2) return glow(0xF070E0);                                                  // olho da asa
            if (r < 2.2) return glow(0x5AE0F0);
            if (r < 2.8) return noise(0x1A1230, 2);
            if (R.nextInt(30) == 0) return glow(0xE8E0FF);                                       // estrelinhas
            if (edge(x, y, w, h)) return noise(0x1A1230, 3);
            return noise(mix(0x3A2A66, 0x6A4AA8, (double) x / w), 4);
        };
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-2, -2, -3, 4, 4, 5, fuzz);
        body.box(-2.5f, -2.5f, -3.5f, 5, 2.5f, 3, fringe((f, x, y, w, h) -> noise(0xE8E0F0, 3)));   // gola de pelo
        body.box(-1.5f, -2.75f, -1, 3, 1, 3, (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? 0xC08AFF : 0x7A4AD8));  // runa no tórax
        for (int s = 0; s < 2; s++)                                                              // perninhas
            for (int k = 0; k < 3; k++)
                body.box(s == 0 ? -2.5f : 2, 1.5f, -2 + k * 1.5f, 0.5f, 2, 0.5f, solid(0x3A2E48, 2));
        Part ab = m.part("abdomen", body, 0, 0, 2, 0.3f, 0, 0);
        ab.box(-1.5f, -1.5f, 0, 3, 3, 6, (f, x, y, w, h) -> noise(y % 2 == 0 ? 0x5A4A6A : 0x9A8AAA, 4));
        ab.box(-1, -1, 6, 2, 2, 1.5f, (f, x, y, w, h) -> glow(0xC08AFF));                        // ferrão de luz
        Part head = m.part("head", body, 0, -1, -3);
        head.box(-1.5f, -1.5f, -3, 3, 3, 3, fuzz);
        for (int s = 0; s < 2; s++)                                                              // olhos compostos grandes
            head.box(s == 0 ? -2 : 0.75f, -1.25f, -3.25f, 1.25f, 1.75f, 1.75f, (f, x, y, w, h) -> (x + y) % 2 == 0 ? glow(0xD8AAFF) : glow(0x8A5AE8));
        head.box(-0.5f, 1, -3.5f, 1, 1, 1, solid(0x3A2E48, 2));                                 // tromba enrolada
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part ant = m.part(s == 0 ? "antenna_r" : "antenna_l", head, 1 * sx, -1.5f, -2, -0.4f, 0, 0.3f * sx);
            ant.box(-0.25f, -5, -0.25f, 0.5f, 5, 0.5f, solid(0x6A5A7A, 2));
            for (int k = 0; k < 4; k++)                                                          // antena de pena
                ant.box(-1.25f, -4.5f + k * 1.1f, 0, 2.5f, 0.5f, 0.25f, solid(k % 2 == 0 ? 0xB8A8C8 : 0xD8C8E8, 3));
            ant.box(-0.5f, -5.75f, -0.5f, 1, 1, 1, glowing(0xC08AFF));
            Part w1 = m.part(s == 0 ? "wing_r" : "wing_l", body, 2 * sx, -1.5f, -1);
            w1.box(sx < 0 ? -10 : 0, -0.5f, -5, 10, 1, 8, wing);
            w1.box(sx < 0 ? -12 : 10, -0.5f, -6, 2, 0.5f, 3, wing);                               // ponta em gancho
            Part w2 = m.part(s == 0 ? "hwing_r" : "hwing_l", body, 2 * sx, -1, 2);
            w2.box(sx < 0 ? -7 : 0, -0.5f, 0, 7, 1, 6, wing);
            w2.box(sx < 0 ? -4 : 2, -0.25f, 6, 2, 0.5f, 4, wing);                                 // cauda da asa
        }
        for (int k = 0; k < 4; k++)
        {
            Part st = m.part("stone" + k, null, 0, 12, 0);
            st.box(-1, -1, -1, 2, 2, 2, (f, x, y, w, h) -> x == 0 && y == 0 ? glow(0xB070FF) : noise(0x3A3440, 4));
            st.box(-0.5f, -1.5f, -0.5f, 1, 0.5f, 1, solid(0x5A5460, 3));
            st.box(-1.75f, -0.1f, -1.75f, 3.5f, 0.2f, 3.5f, (f, x, y, w, h) -> edge(x, y, w, h) ? glow(0x7A4AD8) : CLEAR);   // anel orbital
        }
        return m;
    }

    // =====================================================================
    // Natureza: Cogumelo Errante, chapéu enorme com pintas que brilham.
    // =====================================================================

    static Model sporeShambler()
    {
        Model m = new Model("spore_shambler", "SporeShambler", 128, 128);
        Painter stalk = (f, x, y, w, h) -> {
            if ((x * 5 + y) % 7 == 0) return noise(0xC8B898, 3);
            if (x % 3 == 0 && f != Face.TOP) return noise(0xD8C8A8, 2);                          // fibras
            return lit(f, y, h, 0xE8DCC0, 3);
        };
        Painter cap = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise((x + y) % 2 == 0 ? 0xD8C8A8 : 0xB8A888, 3);       // lamelas
            int n = Math.floorMod(x * 7 + y * 11 + f.ordinal() * 5, 23);
            if (n < 2) return glow(0x7AF0C0);                                                    // pintas que brilham
            if (n < 4) return noise(0xF0E8D8, 3);                                                // pintas brancas
            return lit(f, y, h, (x + y) % 4 == 0 ? 0x7A2A20 : 0x9A3A28, 5);
        };
        Painter moss = (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0x4A7A3A : 0x5A8A42, 4);
        Part body = m.part("body", null, 0, 16, 0);
        body.box(-3.5f, -10, -2.5f, 7, 10, 5, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 5)) return glow(0x7AF0C0);         // olhos no tronco
            if (f == Face.FRONT && y == 1 && (x == 1 || x == 5)) return noise(0x6A5A3A, 2);
            if (f == Face.FRONT && y >= 5 && y <= 6 && x >= 2 && x <= 4) return y == 5 ? 0x3A2A1A : 0x2A1A10;   // boca
            return stalk.paint(f, x, y, w, h);
        });
        body.box(-4, -8, -3, 8, 1.5f, 6, fringe((f, x, y, w, h) -> noise(0xF0F0E8, 3)));        // anel (véu) do cogumelo
        body.box(-4, -2, -3, 8, 3, 6, fringe((f, x, y, w, h) -> noise(0xF0F0E8, 3)));           // micélio
        body.box(-3, -5, 2.25f, 3, 3, 1, moss);                                                  // musgo nas costas
        body.box(1, -3, -3, 2, 2, 1, moss);
        // Cogumelinhos crescendo nas costas.
        body.box(-2, -7, 2.5f, 1, 2, 1, solid(0xE8DCC0, 2));
        body.box(-2.75f, -8, 2, 2.5f, 1, 2, (f, x, y, w, h) -> f == Face.TOP ? glow(0x7AF0C0) : noise(0x9A3A28, 3));
        Part capP = m.part("cap", body, 0, -10, 0);
        capP.box(-7, -4, -7, 14, 4, 14, cap);
        capP.box(-7.5f, -1, -7.5f, 15, 1, 15, cap);                                              // aba caída
        capP.box(-5, -6, -5, 10, 2, 10, cap);
        capP.box(-3, -7, -3, 6, 1, 6, cap);
        for (int k = 0; k < 8; k++)                                                              // franja de esporos pendurada
        {
            double a = k * Math.PI / 4;
            capP.box((float) (Math.cos(a) * 6.5) - 0.5f, 0, (float) (Math.sin(a) * 6.5) - 0.5f, 1, 1.5f, 1, glowing(0x7AF0C0));
        }
        capP.box(3, -8, -1, 2, 2, 2, (f, x, y, w, h) -> f == Face.TOP ? glow(0xC0FFE0) : noise(0xF0E8D8, 3));   // verruga grande
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part arm = m.part(s == 0 ? "arm_r" : "arm_l", body, 4.5f * sx, -9, 0, 0, 0, 0.1f * sx);
            arm.box(-1.5f, 0, -1.5f, 3, 9, 3, fringe(stalk));
            arm.box(-1, -2, -1, 2, 2, 2, (f, x, y, w, h) -> f == Face.TOP ? glow(0x7AF0C0) : noise(0x9A3A28, 4));  // cogumelinho no ombro
            arm.box(-1.5f, -2.5f, -1.5f, 3, 0.5f, 3, (f, x, y, w, h) -> noise(0x9A3A28, 4));
            for (int k = 0; k < 3; k++)                                                          // dedos de raiz
                arm.box(-1.25f + k * 1, 9, -0.5f, 0.75f, 2 + k % 2, 0.75f, solid(0x8A7A58, 3));
        }
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part leg = m.part(s == 0 ? "leg_r" : "leg_l", null, 2 * sx, 16, 0);
            leg.box(-1.5f, 0, -1.5f, 3, 7, 3, stalk);
            leg.box(-2, 7, -2.5f, 4, 1, 4, solid(0x6A5A3A, 3));                                  // raízes
            leg.box(-2.5f, 7.25f, -3.25f, 1, 0.75f, 1.5f, solid(0x5A4A2A, 2));
            leg.box(1.5f, 7.25f, 1, 1, 0.75f, 1.5f, solid(0x5A4A2A, 2));
        }
        return m;
    }

    // =====================================================================
    // Luz: Cervo Solar, branco, com chifres de ouro que brilham e um halo.
    // =====================================================================

    static Model sunStag()
    {
        Model m = new Model("sun_stag", "SunStag", 128, 128);
        Painter coat = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0xFFF4DA, 2);
            if (f == Face.TOP && (x * 5 + y * 3) % 13 == 0) return glow(0xFFE8A0);              // pintas de luz no lombo
            return lit(f, y, h, (x * 3 + y * 5) % 11 == 0 ? 0xF0E4C8 : 0xFAF6EE, 3);
        };
        Painter gold = (f, x, y, w, h) -> glow(y == 0 ? 0xFFF4B0 : x == 0 ? 0xFFE070 : 0xF0C040);
        Painter cloth = (f, x, y, w, h) -> (x + y) % 4 == 0 ? glow(0xF0C040) : lit(f, y, h, 0x3A6AC8, 3);
        Part body = m.part("body", null, 0, 11, 0);
        body.box(-3.5f, -4, -8, 7, 7, 15, coat);
        body.box(-4, -4.5f, -7, 8, 4, 5, coat);                                                  // ombros
        body.box(-3, -3, -9, 6, 6, 2, fringe((f, x, y, w, h) -> noise(0xFFFDF6, 2)));          // peito fofo
        // Manta azul com bordado de ouro no lombo.
        body.box(-4, -4.25f, -3, 8, 4, 6, cloth);
        body.box(-4.25f, -0.5f, -3, 0.5f, 1, 6, glowing(0xF0C040));
        body.box(3.75f, -0.5f, -3, 0.5f, 1, 6, glowing(0xF0C040));
        body.box(-1, -4.75f, -1, 2, 0.5f, 2, glowing(0xFFF4B0));                                // sol bordado
        Part tail = m.part("tail", body, 0, -3, 7, 0.5f, 0, 0);
        tail.box(-1, 0, 0, 2, 3, 2, (f, x, y, w, h) -> glow(0xFFF4B0));
        tail.box(-1.5f, 0.5f, 0.5f, 3, 2, 1, fringe((f, x, y, w, h) -> noise(0xFFFDF6, 2)));
        Part neck = m.part("neck", body, 0, -2, -7, -0.6f, 0, 0);
        neck.box(-1.5f, -6, -1.5f, 3, 7, 3, coat);
        neck.box(-2, -2, -2, 4, 3, 2, fringe((f, x, y, w, h) -> noise(0xFFFDF6, 2)));          // juba do pescoço
        neck.box(-2, -1, -1.5f, 4, 1, 3, glowing(0xF0C040));                                     // colar de ouro
        neck.box(-0.5f, 0, -2, 1, 1, 0.5f, glowing(0xFFFFFF));
        Part head = m.part("head", neck, 0, -6, 0, 0.6f, 0, 0);
        head.box(-2, -3, -5, 4, 4, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 0 || x == 3)) return glow(0xFFC830);
            if (f == Face.FRONT && y == 2 && (x == 0 || x == 3)) return noise(0xD8C8A8, 2);
            return coat.paint(f, x, y, w, h);
        });
        head.box(-1.5f, -1.5f, -6.5f, 3, 2, 2, (f, x, y, w, h) -> f == Face.FRONT && y == 0 && x == 1 ? 0x3A2A20 : noise(0xF0E4C8, 2));
        head.box(-0.5f, -3.25f, -4.5f, 1, 0.5f, 2, glowing(0xF0C040));                          // marca de sol na testa
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            head.box(sx < 0 ? -4 : 2, -3, -1, 2, 1, 1, (f, x, y, w, h) -> f == Face.FRONT ? noise(0xF0C8B0, 2) : coat.paint(f, x, y, w, h));  // orelhas
            Part antler = m.part(s == 0 ? "antler_r" : "antler_l", head, 1.5f * sx, -3, -1, -0.2f, 0, 0.35f * sx);
            antler.box(-0.5f, -6, -0.5f, 1, 6, 1, gold);
            antler.box(sx < 0 ? -2.5f : 0.5f, -4, -0.5f, 2, 1, 1, gold);
            antler.box(sx < 0 ? -2.5f : 1.5f, -6, -0.5f, 1, 2, 1, gold);
            antler.box(-0.5f, -8, 0.5f, 1, 2, 1, gold);
            antler.box(sx < 0 ? -1.5f : 0.5f, -9, -0.5f, 1, 2, 1, gold);
            antler.box(sx < 0 ? 0 : -1, -7, -1.5f, 1, 1, 1, gold);                                // galho para a frente
            antler.box(sx < 0 ? -3 : 2, -7, -0.5f, 1, 1, 1, gold);
            antler.box(sx < 0 ? -3.25f : 2.25f, -7.75f, -0.25f, 0.5f, 0.75f, 0.5f, glowing(0xFFFFFF));   // pontinhas brilhando
            antler.box(-0.25f, -10, -0.25f, 0.5f, 1, 0.5f, glowing(0xFFFFFF));
        }
        Part halo = m.part("halo", head, 0, -9, 0);
        for (int k = 0; k < 14; k++)
        {
            double a = k * Math.PI / 7;
            halo.box((float) (Math.cos(a) * 3.5) - 0.5f, -0.5f, (float) (Math.sin(a) * 3.5) - 0.5f, 1, 1, 1, glowing(k % 2 == 0 ? 0xFFF4B0 : 0xF0C040));
        }
        for (int k = 0; k < 4; k++)                                                              // raios do halo
        {
            double a = k * Math.PI / 2 + Math.PI / 4;
            halo.box((float) (Math.cos(a) * 4.75) - 0.25f, -0.25f, (float) (Math.sin(a) * 4.75) - 0.25f, 0.5f, 0.5f, 0.5f, glowing(0xFFFFFF));
        }
        legs(m, null, 2.5f, 14, 5.5f, 2, 10, coat, glowing(0xF0C040));
        return m;
    }

    // =====================================================================
    // Ar: Serpente Pipa, de papel e seda como uma pipa, com fitas na cauda.
    // =====================================================================

    static Model kiteSerpent()
    {
        Model m = new Model("kite_serpent", "KiteSerpent", 128, 128);
        int[] panels = {0xD83A2A, 0xF0C040, 0x2AA8A0, 0xF4F0E4};
        Painter stick = (f, x, y, w, h) -> noise(0x4A3020, 2);
        Painter red = (f, x, y, w, h) -> {
            if (f == Face.TOP && (x + y) % 3 == 0) return noise(0xF0C040, 3);
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y % 3 == 0) return noise(0xA82A1E, 2);  // dobras do papel
            return lit(f, y, h, 0xD83A2A, 3);
        };
        Part head = m.part("head", null, 0, 12, 0);
        head.box(-3, -3, -5, 6, 5, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 1 && (x == 1 || x == 4)) return glow(0x7AF0FF);
                if (y == 0 && (x == 0 || x == 5)) return 0x1A1A1A;                              // sobrancelhas pintadas
                if (y == 3) return noise(0xF4F0E4, 2);
                if (y == 4 && x % 2 == 0) return 0xF8F8F8;                                       // dentes pintados
            }
            return red.paint(f, x, y, w, h);
        });
        head.box(-2, -2, -5.75f, 4, 2, 1, (f, x, y, w, h) -> noise(0xF0C040, 3));                 // focinho dourado
        head.box(-1.5f, -1.75f, -6, 0.75f, 0.75f, 0.25f, solid(0x1A1A1A, 1));
        head.box(0.75f, -1.75f, -6, 0.75f, 0.75f, 0.25f, solid(0x1A1A1A, 1));
        head.box(-3.5f, -4, -1, 7, 1, 3, fringe((f, x, y, w, h) -> noise(0xF4F0E4, 2)));         // crina de papel
        Part jaw = m.part("jaw", head, 0, 2, -1);
        jaw.box(-2.5f, 0, -4, 5, 1, 4, (f, x, y, w, h) -> noise(0xF4F0E4, 2));
        jaw.box(-2, -0.5f, -4, 4, 0.5f, 1, solid(0xF8F8F8, 1));
        jaw.box(-1, 1, -3, 2, 2, 1, fringe((f, x, y, w, h) -> noise(0xF0C040, 3)));             // barbicha
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            head.box(sx < 0 ? -6 : 3, -4, -1, 3, 1, 1, (f, x, y, w, h) -> noise(0xF0C040, 3));   // bigodes de papel
            head.box(sx < 0 ? -8 : 6, -4.5f, -1, 2, 1, 0.5f, fringe((f, x, y, w, h) -> noise(0x2AA8A0, 3)));
            head.box(sx < 0 ? -2.5f : 1.5f, -6, 0, 1, 3, 1, stick);                             // varetas
            head.box(sx < 0 ? -3 : 1, -7, -0.5f, 2, 1.5f, 2, (f, x, y, w, h) -> noise(0xF0C040, 3));   // pompons
            head.box(sx < 0 ? -4 : 3, -2, 1.5f, 1, 3, 2, (f, x, y, w, h) -> noise(0x2AA8A0, 3));   // orelhas-leque
        }
        Part prev = head;
        float z = 2;
        for (int i = 0; i < 6; i++)
        {
            int size = Math.max(2, 5 - i / 2);
            int tone = panels[i % panels.length], alt = panels[(i + 1) % panels.length];
            Part seg = m.part("seg" + i, prev, 0, 0, z);
            seg.box(-size / 2f, -size / 2f, 0, size, size, 5, (f, x, y, w, h) -> {
                if (f == Face.TOP && Math.abs(x - (w - 1) / 2.0) + Math.abs(y - 2) < 1.6) return noise(alt, 3);   // losango da pipa
                if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == 0) return noise(0x1A1A1A, 2);
                return lit(f, y, h, tone, 3);
            });
            seg.box(-0.25f, -size / 2f - 0.5f, 0, 0.5f, 0.5f, 5, stick);                            // vareta do lombo
            seg.box(-0.5f, -size / 2f - 1.5f, 1.5f, 1, 1, 2, fringe((f, x, y, w, h) -> noise(alt, 3)));   // crista
            if (i == 1)
                for (int s = 0; s < 2; s++)
                {
                    float sx = s == 0 ? -1 : 1;
                    Part wg = m.part(s == 0 ? "wing_r" : "wing_l", seg, size / 2f * sx, -1, 1);
                    wg.box(sx < 0 ? -7 : 0, -0.5f, 0, 7, 1, 4, (f, x, y, w, h) -> (x + y) % 3 == 0 ? noise(0x2AA8A0, 3) : noise(0xF4F0E4, 2));
                    wg.box(sx < 0 ? -10 : 7, -0.25f, 0.5f, 3, 0.5f, 3, (f, x, y, w, h) -> noise(0xD83A2A, 3));
                    wg.box(sx < 0 ? -10 : 0, -0.75f, 1.75f, 10, 0.5f, 0.5f, stick);               // vareta da asa
                    wg.box(sx < 0 ? -11 : 10, 0, 1.5f, 1, 3, 0.5f, fringe((f, x, y, w, h) -> noise(0xF0C040, 3)));
                }
            prev = seg;
            z = 5;
        }
        for (int k = 0; k < 2; k++)
        {
            int tone = k == 0 ? 0xD83A2A : 0x2AA8A0;
            Part rb = m.part("ribbon" + k, prev, k == 0 ? -0.8f : 0.8f, 0, 5);
            rb.box(-0.5f, -0.5f, 0, 1, 1, 10, fringe((f, x, y, w, h) -> noise(tone, 3)));
            rb.box(-1, -0.25f, 9, 2, 0.5f, 2, (f, x, y, w, h) -> noise(0xF0C040, 3));            // laço na ponta
        }
        return m;
    }
}

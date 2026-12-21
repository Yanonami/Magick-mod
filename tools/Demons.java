import java.io.File;

/**
 * Os demônios das Arcanas, presos atrás do portão do mundo interior: gigantes (o jogo desenha cada um
 * bem maior), com a camada de brilho para os olhos, a boca e as veias.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Demons.java
 *   java -cp build/tools Demons src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [pasta-das-prévias]
 */
public class Demons extends MobKit
{
    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]);
        File preview = args.length > 2 ? new File(args[2]) : null;
        build(emberDemon(), textures, java, preview);
        build(vulkharHand(), textures, java, preview);
        build(waterDemon(), textures, java, preview);
        build(earthDemon(), textures, java, preview);
        build(lightningDemon(), textures, java, preview);
        build(iceDemon(), textures, java, preview);
        build(gravityDemon(), textures, java, preview);
        build(deathDemon(), textures, java, preview);
        build(natureDemon(), textures, java, preview);
        build(lightDemon(), textures, java, preview);
        build(airDemon(), textures, java, preview);
        build(auraelMask(), textures, java, preview);
        build(kawthruunCrow(), textures, java, preview);
        build(sylmorrowMaiden(), textures, java, preview);
        build(nhalgorHead(), textures, java, preview);
        build(hrimvaldSkull(), textures, java, preview);
        build(oubliathEye(), textures, java, preview);
        build(gorrumakEye(), textures, java, preview);
        build(zhaerakHound(), textures, java, preview);
    }

    // =====================================================================
    // Vulkhar (Fogo): colosso de basalto com veias de magma, chifres de carneiro enrolados, um
    // núcleo de brasa no peito e grilhões nos pulsos com correntes arrebentadas.
    // =====================================================================

    static final int BASALT = 0x2C2426, BASALT_DARK = 0x1A1416, BASALT_LIGHT = 0x40353A,
            MAGMA = 0xFF6A10, MAGMA_HOT = 0xFFC04A, MAGMA_DEEP = 0xC2300A,
            HORN = 0x4A3A30, HORN_DARK = 0x2E241E, HORN_RING = 0x6A5444, IRON_D = 0x3A3A40, IRON_L = 0x5C5C66, RUST = 0x6E3A1E;

    /** Pele de basalto com veias de magma tortas (mais grossas na frente) e placas mais escuras. */
    static Painter basalt(int seed, int veins)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 31 + y * 17 + seed * 7, 29);
            boolean vein = veins > 0 && f != Face.TOP && f != Face.BOTTOM
                    && (Math.floorMod(x + (y / 2) + seed, veins + 13) == 0 && Math.floorMod(y + seed, 6) > 1
                        || Math.floorMod(y + x / 3 + seed, veins + 17) == 0 && Math.floorMod(x, 5) > 1);
            if (vein)
                return glow(noise(k < 7 ? MAGMA_HOT : k < 20 ? MAGMA : MAGMA_DEEP, 10));
            if (edge(x, y, w, h)) return noise(BASALT_DARK, 4);
            if (f == Face.TOP) return noise(BASALT_LIGHT, 6);
            return noise(k < 6 ? BASALT_DARK : k > 23 ? BASALT_LIGHT : BASALT, 5);
        };
    }

    /** Chifre: anéis claros cruzando, a ponta acesa (tip = a face/borda onde fica a ponta). */
    static Painter horn(boolean tip)
    {
        return (f, x, y, w, h) -> {
            if (tip && (f == Face.FRONT || f == Face.BACK || y >= h - 2))
                return glow(noise(y >= h - 1 ? MAGMA_HOT : MAGMA, 8));
            if ((x + y) % 3 == 0) return noise(HORN_RING, 6);
            return noise(edge(x, y, w, h) ? HORN_DARK : HORN, 6);
        };
    }

    static Painter iron()
    {
        return (f, x, y, w, h) -> {
            if (y == 0 || y == h - 1) return noise(IRON_L, 6);
            if ((x * 5 + y * 3) % 11 == 0) return noise(RUST, 8);
            return noise(IRON_D, 5);
        };
    }

    static Model emberDemon()
    {
        Model m = new Model("ember_demon", "EmberDemon", 256, 256);
        Part body = m.part("body", null, 0, 4, 2);
        body.box(-10, -20, -6, 20, 20, 13, basalt(1, 4));                               // barriga e quadril
        body.box(-11, -2, -7, 22, 4, 15, basalt(2, 0));                                 // cinto de placas
        // Pernas grossas meio dobradas.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part leg = m.part(n + "_leg", body, 7 * s, 0, 0);
            leg.box(-4.5f, 0, -4.5f, 9, 11, 9, basalt(3 + side, 5));
            Part shin = m.part(n + "_shin", leg, 0, 11, 0);
            shin.box(-4, 0, -4, 8, 8, 8, basalt(5 + side, 4));
            shin.box(-5, 7, -8, 10, 2, 12, basalt(7 + side, 0));                       // pé de casco largo
        }
        // Peito largo e curvado para frente, com o núcleo de brasa.
        Part chest = m.part("chest", body, 0, -20, 0, 0.18f, 0, 0);
        chest.box(-14, -13, -9, 28, 14, 18, basalt(9, 3));
        chest.box(-9, -16, -6, 18, 3, 12, basalt(10, 0));                               // nuca e trapézio
        chest.box(-4, -10, -9.6f, 8, 8, 1, (f, x, y, w, h) -> {                         // núcleo no peito
            double d = Math.hypot(x - 3.5, y - 3.5);
            if (d < 1.6) return glow(0xFFF2C0);
            if (d < 3.0) return glow(noise(MAGMA_HOT, 8));
            if (d < 4.0) return glow(noise(MAGMA, 10));
            return noise(BASALT_DARK, 4);
        });
        Part core = m.part("core", chest, 0, -6, -9.8f);
        core.box(-2, -2, -0.6f, 4, 4, 1, (f, x, y, w, h) -> glow(0xFFF6D8));
        // Cabeça de carneiro: crânio, focinho comprido, mandíbula com brasa por dentro.
        Part head = m.part("head", chest, 0, -13, -10);
        head.box(-7, -11, -8, 14, 11, 11, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 4 && y <= 5 && (x >= 2 && x <= 4 || x >= 9 && x <= 11))
                return glow(y == 4 ? 0xFFF2B0 : MAGMA_HOT);                            // olhos fundos
            if (f == Face.FRONT && y == 3 && (x >= 2 && x <= 4 || x >= 9 && x <= 11)) return noise(BASALT_DARK, 2);
            return basalt(11, 6).paint(f, x, y, w, h);
        });
        head.box(-4, -6, -14, 8, 6, 6, (f, x, y, w, h) -> {                            // focinho
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 6)) return glow(MAGMA);    // narinas acesas
            return basalt(12, 0).paint(f, x, y, w, h);
        });
        Part jaw = m.part("jaw", head, 0, 0, -4);
        jaw.box(-4.5f, 0, -10, 9, 3, 10, (f, x, y, w, h) -> {
            if (f == Face.TOP) return x == 0 || x == w - 1 ? noise(0xE8D8B8, 8) : glow(noise(MAGMA, 12)); // dentes e garganta
            return basalt(13, 0).paint(f, x, y, w, h);
        });
        head.box(-4.5f, -1, -14, 9, 1, 10, (f, x, y, w, h) -> {                        // dentes de cima
            if (f == Face.BOTTOM) return (x + y) % 2 == 0 ? noise(0xE8D8B8, 8) : glow(MAGMA_DEEP);
            return noise(BASALT_DARK, 4);
        });
        // Chifres de carneiro enrolados ao lado da cabeça: saem para o lado, vão para trás, descem e voltam para frente.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part h = m.part(n + "_horn", head, 6 * s, -9, -3);
            h.box(side == 0 ? -6 : 0, -2, -3, 6, 6, 6, horn(false));
            h.box(side == 0 ? -9 : 4, -3, 1, 5, 7, 6, horn(false));
            h.box(side == 0 ? -9 : 4, 4, 3, 5, 6, 5, horn(false));
            h.box(side == 0 ? -8.5f : 4.5f, 8, -3, 4, 4, 6, horn(false));
            h.box(side == 0 ? -8 : 5, 9, -6, 3, 3, 3, horn(true));
        }
        // Braços longos de gorila, grilhões nos pulsos e correntes arrebentadas balançando.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part shoulder = m.part(n + "_arm", chest, 18 * s, -9, 0);
            shoulder.box(-5, -5, -6, 10, 8, 12, basalt(14 + side, 3));                 // ombro de pedra
            shoulder.box(-4.5f, 0, -4.5f, 9, 16, 9, basalt(16 + side, 4));
            Part fore = m.part(n + "_forearm", shoulder, 0, 16, 0, -0.2f, 0, 0);
            fore.box(-4, 0, -4, 8, 15, 8, basalt(18 + side, 4));
            fore.box(-5, 6, -5, 10, 4, 10, iron());                                      // grilhão
            Painter fist = basalt(20 + side, 5);
            fore.box(-5.5f, 14, -6.5f, 11, 7, 11, (f, x, y, w, h) -> {                 // punho com garras
                if (f == Face.FRONT && y >= h - 2 && x % 3 == 1) return noise(0xD8C8A8, 8);
                return fist.paint(f, x, y, w, h);
            });
            Part chain = m.part(n + "_chain", fore, 4.5f * s, 9, 0);
            chain.box(-1, 0, -1, 2, 12, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        }
        // Cauda grossa com a ponta em brasa.
        Part tail = m.part("tail", body, 0, -3, 7, -0.6f, 0, 0);
        tail.box(-3, -3, 0, 6, 6, 10, basalt(22, 4));
        Part tail2 = m.part("tail2", tail, 0, 0, 9, 0.5f, 0, 0);
        tail2.box(-2, -2, 0, 4, 4, 10, basalt(23, 3));
        Part tail3 = m.part("tail3", tail2, 0, 0, 9, 0.4f, 0, 0);
        tail3.box(-1.5f, -1.5f, 0, 3, 3, 7, horn(true));
        return m;
    }

    /** Mão de Vulkhar: o antebraço do demônio com o grilhão, descendo de uma fenda, e a mão aberta de garras para baixo. */
    static Model vulkharHand()
    {
        Model m = new Model("vulkhar_hand", "VulkharHand", 128, 128);
        Part arm = m.part("arm", null, 0, 2, 0);
        arm.box(-5, -34, -5, 10, 34, 10, basalt(31, 3));
        Part cuff = m.part("cuff", arm, 0, 0, 0);
        cuff.box(-6, -14, -6, 12, 5, 12, iron());                                           // grilhão
        Part chain = m.part("chain", cuff, 6, -12, 0);
        chain.box(-1, 0, -1, 2, 14, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        Part hand = m.part("hand", arm, 0, 0, 0);
        hand.box(-7, 0, -7, 14, 10, 14, basalt(32, 5));
        float[][] at = {{-5, -5}, {5, -5}, {-5, 5}, {5, 5}, {0, -6}};
        for (int i = 0; i < at.length; i++)
        {
            Part finger = m.part("finger" + i, hand, at[i][0], 9, at[i][1]);
            finger.box(-1.5f, 0, -1.5f, 3, 9, 3, basalt(33 + i, 0));
            finger.box(-1, 8, -1, 2, 5, 2, (f, x, y, w, h) -> y >= h - 2 ? glow(noise(MAGMA_HOT, 8)) : noise(0xD8C8A8, 8));
        }
        return m;
    }

    // =====================================================================
    // Nhalgor, o Afogador (Água): leviatã das fossas com corpo de enguia enrolado no chão, cabeça
    // enorme de peixe-diabo com dentes de agulha, uma isca de luz pendurada na testa, braços finos
    // com nadadeiras e mãos de membrana; manchas que brilham no escuro.
    // =====================================================================

    static final int ABYSS = 0x13262E, ABYSS_DARK = 0x0A161B, ABYSS_LIGHT = 0x22404A, BELLY = 0x6A8086, BELLY_D = 0x4E6066,
            BIOLUM = 0x5AF0FF, BIOLUM_D = 0x1FA8C8, BONE = 0xE6E0CC, GUM = 0x5A1E2A;

    static Painter abyss(int seed, boolean belly)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 23 + y * 11 + seed * 5, 31);
            if (f != Face.TOP && f != Face.BOTTOM && Math.floorMod(x * 7 + y * 5 + seed, 37) == 0)
                return glow(noise(k < 10 ? BIOLUM : BIOLUM_D, 8));
            if (belly && f == Face.FRONT) return noise(y % 3 == 0 ? BELLY_D : BELLY, 5);
            if (edge(x, y, w, h)) return noise(ABYSS_DARK, 3);
            if (f == Face.TOP) return noise(ABYSS_LIGHT, 5);
            return noise(k < 7 ? ABYSS_DARK : k > 25 ? ABYSS_LIGHT : ABYSS, 4);
        };
    }

    static Painter fang()
    {
        return (f, x, y, w, h) -> noise(y == 0 || y == h - 1 ? 0xC8C0A8 : BONE, 6);
    }

    static Painter fin()
    {
        return (f, x, y, w, h) -> {
            if ((x + y) % 4 == 0) return noise(ABYSS_DARK, 3);
            if (y == h - 1 || x == w - 1) return glow(noise(BIOLUM_D, 10));
            return noise(0x1C4050, 6);
        };
    }

    static Model waterDemon()
    {
        Model m = new Model("water_demon", "WaterDemon", 256, 256);
        // Corpo de enguia enrolado no chão.
        Part coil = m.part("coil", null, 0, 24, 2);
        coil.box(-15, -7, -11, 30, 7, 24, abyss(1, false));
        coil.box(-12, -11, -8, 24, 4, 18, abyss(2, false));
        Part tail = m.part("tail", coil, 13, -4, 10, 0, -0.6f, 0);
        tail.box(-4, -3, 0, 8, 6, 12, abyss(3, false));
        Part tail2 = m.part("tail2", tail, 0, 0, 11, 0, -0.7f, 0);
        tail2.box(-3, -2.5f, 0, 6, 5, 11, abyss(4, false));
        Part tail3 = m.part("tail3", tail2, 0, 0, 10, 0, -0.7f, 0);
        tail3.box(-2, -2, 0, 4, 4, 9, abyss(5, false));
        tail3.box(-0.5f, -5, 4, 1, 10, 7, fin());                                          // nadadeira da cauda
        // Tronco subindo do rolo, barriga clara.
        Part body = m.part("body", coil, 0, -10, -2);
        body.box(-9, -22, -7, 18, 22, 14, abyss(6, true));
        body.box(-1, -26, 4, 2, 22, 7, fin());                                             // crista das costas
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            Part gill = m.part((side == 0 ? "right" : "left") + "_gill", body, 9 * s, -18, -2);
            gill.box(side == 0 ? -1 : 0, 0, -3, 1, 8, 6, (f, x, y, w, h) -> y % 2 == 0 ? glow(noise(0xC84A5A, 8)) : noise(GUM, 6));
        }
        // Cabeça enorme: crânio, olhos mortos dos lados, mandíbula de baixo saindo para frente com agulhas.
        Part head = m.part("head", body, 0, -21, -2);
        head.box(-11, -14, -17, 22, 13, 19, (f, x, y, w, h) -> {
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y >= 4 && y <= 6 && x >= 4 && x <= 6)
                return glow(x == 5 && y == 5 ? 0xFFFFFF : 0xB8F4FF);
            return abyss(7, false).paint(f, x, y, w, h);
        });
        head.box(-11, -1, -17, 22, 1, 19, (f, x, y, w, h) -> f == Face.BOTTOM ? noise(GUM, 6) : noise(ABYSS_DARK, 3));
        for (int i = 0; i < 9; i++)                                                         // presas de cima
            head.box(-9.5f + i * 2.3f, -1, -16.5f + (i % 2), 1, 4 + (i % 3), 1, fang());
        Part jaw = m.part("jaw", head, 0, -1, 1);
        jaw.box(-11.5f, 0, -20, 23, 5, 21, (f, x, y, w, h) -> {
            if (f == Face.TOP) return glow(noise(x % 5 == 0 ? BIOLUM_D : GUM, 8));         // boca com brilho no fundo
            return abyss(8, true).paint(f, x, y, w, h);
        });
        for (int i = 0; i < 10; i++)                                                        // agulhas de baixo
            jaw.box(-10.5f + i * 2.3f, -5 - (i % 3), -19.5f + (i % 2), 1, 5 + (i % 3), 1, fang());
        // A isca: haste curva saindo da testa com a lâmpada de luz na ponta.
        Part lure = m.part("lure", head, 0, -14, -12, -0.4f, 0, 0);
        lure.box(-0.5f, -11, -0.5f, 1, 11, 1, abyss(9, false));
        Part lure2 = m.part("lure2", lure, 0, -11, 0, -1.2f, 0, 0);
        lure2.box(-0.5f, -9, -0.5f, 1, 9, 1, abyss(10, false));
        Part bulb = m.part("bulb", lure2, 0, -9, 0);
        bulb.box(-2, -2, -2, 4, 4, 4, (f, x, y, w, h) -> glow(x == 1 && y == 1 ? 0xFFFFFF : BIOLUM));
        // Braços finos com nadadeiras e mãos de membrana.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 11 * s, -19, -1);
            arm.box(-2.5f, -2, -2.5f, 5, 14, 5, abyss(11 + side, false));
            arm.box(side == 0 ? -3 : 2, 0, 1, 1, 12, 6, fin());
            Part fore = m.part(n + "_forearm", arm, 0, 12, 0, -0.5f, 0, 0);
            fore.box(-2, 0, -2, 4, 11, 4, abyss(13 + side, false));
            fore.box(-3, 4, -3, 6, 3, 6, iron());                                           // grilhão
            Part hand = m.part(n + "_hand", fore, 0, 11, 0, 0.5f, 0, 0);
            hand.box(-4.5f, 0, -5, 9, 2, 9, (f, x, y, w, h) -> (x + y) % 3 == 0 ? noise(ABYSS_DARK, 3) : noise(0x2A5866, 6));
            for (int c = 0; c < 4; c++)
                hand.box(-4 + c * 2.5f, 1, -7, 1, 1, 4, fang());                             // garras
            Part chain = m.part(n + "_chain", fore, 3.5f * s, 6, 0);
            chain.box(-1, 0, -1, 2, 14, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        }
        return m;
    }

    // =====================================================================
    // Gorrumak, de Mil Olhos (Terra): titã de pedregulhos curvado como um gorila, andando sobre os
    // punhos; olhos âmbar espalhados pelo corpo todo (cada um pisca sozinho), musgo e cristais nas costas.
    // =====================================================================

    static final int STONE = 0x6A645C, STONE_D = 0x45413C, STONE_L = 0x8C857A, MOSS = 0x4E6A2E, MOSS_L = 0x6A8A3A,
            AMBER = 0xFFB030, AMBER_HOT = 0xFFE890, CRYSTAL = 0xE08A2A;

    static Painter boulder(int seed)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 13 + y * 29 + seed * 3, 27);
            if (f == Face.TOP && k < 14) return noise(k < 6 ? MOSS_L : MOSS, 7);
            if (Math.floorMod(x * 3 + y + seed, 11) == 0 && Math.floorMod(y, 3) != 0) return noise(0x2E2A26, 3);   // fendas
            if (edge(x, y, w, h)) return noise(STONE_D, 4);
            return noise(k < 6 ? STONE_D : k > 21 ? STONE_L : STONE, 6);
        };
    }

    static Painter eye()
    {
        return (f, x, y, w, h) -> {
            if (f != Face.FRONT) return noise(0x3A2A1A, 4);
            boolean pupil = Math.abs(x - (w - 1) / 2.0) < 0.6 + (w > 3 ? 0.5 : 0);
            return glow(pupil ? 0x2A1000 : (y == 0 ? AMBER_HOT : AMBER));
        };
    }

    static Model earthDemon()
    {
        Model m = new Model("earth_demon", "EarthDemon", 256, 256);
        Part body = m.part("body", null, 0, 2, 4, 0.35f, 0, 0);
        body.box(-12, -18, -9, 24, 18, 17, boulder(1));
        body.box(-10, -24, -6, 20, 6, 14, boulder(2));                                     // corcunda
        body.box(-8, -2, -7, 16, 6, 13, boulder(3));                                      // quadril
        for (int i = 0; i < 5; i++)                                                         // cristais nas costas
            body.box(-8 + i * 4, -28 - (i % 2) * 3, 1 + (i % 3), 2, 5 + (i % 2) * 3, 2,
                    (f, x, y, w, h) -> glow(noise(y == 0 ? AMBER_HOT : CRYSTAL, 10)));
        // Pernas curtas e grossas.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part leg = m.part(n + "_leg", body, 7 * s, 2, 1, -0.35f, 0, 0);
            leg.box(-5, 0, -5, 10, 10, 10, boulder(4 + side));
            Part shin = m.part(n + "_shin", leg, 0, 10, 0);
            shin.box(-4.5f, 0, -4.5f, 9, 11, 9, boulder(6 + side));
            shin.box(-5.5f, 9, -7, 11, 3, 12, boulder(8 + side));
        }
        // Cabeça pequena afundada entre os ombros, cheia de olhos.
        Part head = m.part("head", body, 0, -16, -9, -0.35f, 0, 0);
        head.box(-6, -8, -8, 12, 9, 10, boulder(10));
        head.box(-7, -9, -5, 14, 3, 8, boulder(11));                                       // testa
        Part jaw = m.part("jaw", head, 0, 1, -3);
        jaw.box(-5, 0, -5, 10, 3, 7, (f, x, y, w, h) -> f == Face.TOP ? glow(noise(CRYSTAL, 10)) : boulder(12).paint(f, x, y, w, h));
        // Braços enormes apoiados nos punhos.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 15 * s, -14, -4, -0.35f, 0, 0);
            arm.box(-6, -5, -6, 12, 9, 12, boulder(13 + side));                            // ombro
            arm.box(-4.5f, 0, -4.5f, 9, 17, 9, boulder(15 + side));
            Part fore = m.part(n + "_forearm", arm, 0, 16, 0, -0.1f, 0, 0);
            fore.box(-5.5f, 0, -5.5f, 11, 13, 11, boulder(17 + side));
            fore.box(-6, 4, -6, 12, 3, 12, iron());                                          // grilhão
            fore.box(-7, 12, -7, 14, 8, 14, boulder(19 + side));                            // punho
            Part chain = m.part(n + "_chain", fore, 6.5f * s, 6, 0);
            chain.box(-1, 0, -1, 2, 14, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        }
        // Os olhos (cada um é uma peça, para piscar sozinho).
        float[][] eyes = {
                // peça-mãe 0=cabeça 1=tronco 2=braço dir 3=braço esq, x, y, z, tamanho
                {0, -3.5f, -5, -8.6f, 3}, {0, 1.5f, -5, -8.6f, 3}, {0, -1, -2, -8.6f, 2}, {0, 3.5f, -2.5f, -8.6f, 2}, {0, -5, -2, -8.6f, 2},
                {1, -7, -14, -9.6f, 3}, {1, 3, -12, -9.6f, 3}, {1, -2, -7, -9.6f, 4}, {1, 6, -5, -9.6f, 2}, {1, -9, -4, -9.6f, 2},
                {1, 7, -16, -9.6f, 2}, {2, -2, 6, -5.1f, 2}, {2, 0, 11, -5.1f, 3}, {3, -1, 4, -5.1f, 3}, {3, 1, 12, -5.1f, 2}};
        for (int i = 0; i < eyes.length; i++)
        {
            float[] e = eyes[i];
            Part parent = e[0] == 0 ? head : e[0] == 1 ? body : m.get(e[0] == 2 ? "right_arm" : "left_arm");
            int sz = (int) e[4];
            Part p = m.part("eye" + i, parent, e[1] + sz / 2f, e[2] + sz / 2f, e[3]);
            p.box(-sz / 2f, -sz / 2f, -0.5f, sz, sz, 1, eye());
        }
        return m;
    }

    // =====================================================================
    // Zhaerak, o Cão da Tempestade (Raio): cão gigante sentado nas patas de trás, pelagem de ardósia
    // com veias de raio, juba de espinhos, três olhos, coleira de ferro com corrente.
    // =====================================================================

    static final int SLATE = 0x2E3440, SLATE_D = 0x1C2028, SLATE_L = 0x454E5E, BOLT = 0x7AD8FF, BOLT_HOT = 0xE8FAFF, SPIKE = 0x5A6478;

    static Painter stormFur(int seed, boolean veins)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 17 + y * 7 + seed * 11, 23);
            boolean vein = veins && f != Face.TOP && f != Face.BOTTOM
                    && Math.floorMod(x - y + seed, 13) == 0 && Math.floorMod(y + seed, 4) != 0;
            if (vein) return glow(noise(k < 8 ? BOLT_HOT : BOLT, 8));
            if (f == Face.TOP && y % 2 == 0) return noise(SLATE_L, 5);
            if (y % 3 == 0 && x % 2 == 0) return noise(SLATE_D, 4);                         // tufos
            return noise(k < 5 ? SLATE_D : k > 18 ? SLATE_L : SLATE, 5);
        };
    }

    static Painter stormSpike()
    {
        return (f, x, y, w, h) -> y == 0 ? glow(noise(BOLT, 8)) : noise(y < 3 ? SPIKE : SLATE_D, 6);
    }

    static Model lightningDemon()
    {
        Model m = new Model("lightning_demon", "LightningDemon", 256, 256);
        // Ancas no chão e o peito erguido (sentado).
        Part hips = m.part("hips", null, 0, 17, 8);
        hips.box(-10, -7, -8, 20, 14, 18, stormFur(1, true));
        Part tail = m.part("tail", hips, 0, 2, 10, 1.2f, 0, 0);
        tail.box(-2.5f, -2.5f, 0, 5, 5, 10, stormFur(2, false));
        Part tail2 = m.part("tail2", tail, 0, 0, 9, -0.6f, 0, 0);
        tail2.box(-2, -2, 0, 4, 4, 10, stormFur(3, true));
        tail2.box(-1, -4, 3, 2, 2, 6, stormSpike());
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part haunch = m.part(n + "_haunch", hips, 9 * s, -1, 2);
            haunch.box(-3.5f, -5, -6, 7, 11, 14, stormFur(4 + side, true));
            Part paw = m.part(n + "_hind_paw", haunch, 0, 6, -6);
            paw.box(-3.5f, -1, -7, 7, 2, 9, stormFur(6 + side, false));
        }
        Part chest = m.part("chest", hips, 0, -5, -4, 0.12f, 0, 0);
        chest.box(-9, -22, -8, 18, 22, 15, stormFur(8, true));
        for (int i = 0; i < 7; i++)                                                         // juba de espinhos
            chest.box(-7 + i * 2.2f, -27 + Math.abs(i - 3), -2 + (i % 2) * 3, 2, 7 - Math.abs(i - 3), 2, stormSpike());
        // Patas da frente retas até o chão.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part leg = m.part(n + "_front_leg", chest, 6 * s, -6, -4, -0.12f, 0, 0);
            leg.box(-3, -2, -3, 6, 17, 6, stormFur(10 + side, true));
            Part paw = m.part(n + "_front_paw", leg, 0, 15, 0);
            paw.box(-3.5f, 0, -6, 7, 3, 8, stormFur(12 + side, false));
            for (int c = 0; c < 3; c++)
                paw.box(-2.5f + c * 2, 1, -7.5f, 1, 2, 2, fang());
        }
        // Coleira com corrente.
        Part collar = m.part("collar", chest, 0, -19, -1);
        collar.box(-8, -2, -7, 16, 4, 14, iron());
        Part chain = m.part("chain", collar, 0, 2, -7);
        chain.box(-1, 0, -1, 2, 16, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        // Cabeça de cão: crânio, focinho comprido, três olhos, orelhas pontudas, mandíbula.
        Part head = m.part("head", chest, 0, -21, -4, -0.12f, 0, 0);
        head.box(-6, -9, -8, 12, 10, 10, (f, x, y, w, h) -> {
            if (f == Face.FRONT && ((y == 4 && (x == 2 || x == 3 || x == 8 || x == 9)) || (y == 1 && (x == 5 || x == 6))))
                return glow(BOLT_HOT);
            return stormFur(14, false).paint(f, x, y, w, h);
        });
        head.box(-3.5f, -5, -16, 7, 5, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y <= 1 && x >= 2 && x <= 4) return noise(0x101218, 2);   // nariz
            return stormFur(15, false).paint(f, x, y, w, h);
        });
        head.box(-3.5f, 0, -16, 7, 1, 8, (f, x, y, w, h) -> f == Face.BOTTOM && x % 2 == 0 ? noise(BONE, 6) : noise(SLATE_D, 3));
        Part jaw = m.part("jaw", head, 0, 0, -8);
        jaw.box(-3, 0, -8, 6, 3, 8, (f, x, y, w, h) -> f == Face.TOP ? (x % 2 == 0 ? noise(BONE, 6) : glow(noise(BOLT, 10))) : stormFur(16, false).paint(f, x, y, w, h));
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            Part ear = m.part((side == 0 ? "right" : "left") + "_ear", head, 4.5f * s, -9, -3, -0.2f, 0, 0.25f * s);
            ear.box(-1.5f, -7, -1, 3, 7, 2, (f, x, y, w, h) -> y < 2 ? glow(noise(BOLT, 8)) : stormFur(17, false).paint(f, x, y, w, h));
        }
        return m;
    }

    /** Olhar de Gorrumak: um olho de pedra gigante saindo do chão, com pálpebras de rocha. */
    static Model gorrumakEye()
    {
        Model m = new Model("gorrumak_eye", "GorrumakEye", 256, 128);
        Part base = m.part("base", null, 0, 24, 0);
        base.box(-14, -6, -14, 28, 6, 28, boulder(31));
        Part ball = m.part("ball", base, 0, -18, 0);
        ball.box(-11, -11, -11, 22, 22, 22, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return noise(0x3A2A1A, 5);
            double d = Math.hypot(x - 10.5, y - 10.5);
            if (d < 2.2 && Math.abs(x - 10.5) < 1.2) return glow(0x1A0800);                 // pupila de fenda
            if (d < 2.2) return glow(noise(0xFF7010, 8));
            if (d < 7) return glow(noise(d < 4.5 ? AMBER_HOT : AMBER, 10));                 // íris
            if (d < 8) return glow(noise(0xC06010, 8));
            return noise(0xD8C8A0, 8);                                                       // branco amarelado
        });
        ball.box(-12, -12, -10, 24, 24, 22, boulder(34));                                   // casca de rocha atrás
        Part upper = m.part("upper_lid", ball, 0, -11, -11);
        upper.box(-12, -1, -2, 24, 12, 3, boulder(32));
        Part lower = m.part("lower_lid", ball, 0, 11, -11);
        lower.box(-12, -11, -2, 24, 12, 3, boulder(33));
        return m;
    }

    /** Caçada de Zhaerak: o cão da tempestade correndo (espectral), patas estendidas. */
    static Model zhaerakHound()
    {
        Model m = new Model("zhaerak_hound", "ZhaerakHound", 128, 128);
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-5, -5, -9, 10, 10, 20, stormFur(41, true));
        for (int i = 0; i < 5; i++)
            body.box(-1, -8 - (i % 2), -8 + i * 3, 2, 3 + (i % 2), 2, stormSpike());
        Part head = m.part("head", body, 0, -2, -9);
        head.box(-4, -4, -7, 8, 8, 8, (f, x, y, w, h) -> f == Face.FRONT && y == 3 && (x == 1 || x == 6) ? glow(BOLT_HOT) : stormFur(42, false).paint(f, x, y, w, h));
        head.box(-2.5f, -1, -13, 5, 4, 6, stormFur(43, false));
        Part jaw = m.part("jaw", head, 0, 3, -7);
        jaw.box(-2, 0, -6, 4, 2, 6, (f, x, y, w, h) -> f == Face.TOP ? glow(noise(BOLT, 8)) : stormFur(44, false).paint(f, x, y, w, h));
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            Part ear = m.part((side == 0 ? "right" : "left") + "_ear", head, 3 * s, -4, -2);
            ear.box(-1, -5, -1, 2, 5, 2, (f, x, y, w, h) -> y < 2 ? glow(BOLT) : stormFur(45, false).paint(f, x, y, w, h));
        }
        String[] legs = {"front_right", "front_left", "back_right", "back_left"};
        for (int i = 0; i < 4; i++)
        {
            Part leg = m.part(legs[i] + "_leg", body, (i % 2 == 0 ? -3 : 3), 4, i < 2 ? -6 : 8);
            leg.box(-2, 0, -2, 4, 9, 4, stormFur(46 + i, true));
        }
        Part tail = m.part("tail", body, 0, -3, 11, 0.6f, 0, 0);
        tail.box(-1.5f, -1.5f, 0, 3, 3, 10, stormFur(50, true));
        return m;
    }

    /**
     * Cabeça de Nhalgor para a Bocarra: crânio afunilado de peixe-diabo com sobrancelhas de osso,
     * mandíbula de baixo enorme saindo para frente, dentes de agulha nas duas fileiras, boca com brilho,
     * nadadeiras em leque dos lados e a isca na testa. O fundo do crânio fica na origem (gira para cima).
     */
    static Model nhalgorHead()
    {
        Model m = new Model("nhalgor_head", "NhalgorHead", 256, 128);
        Part head = m.part("head", null, 0, 20, 6);
        head.box(-9, -10, -14, 18, 10, 14, abyss(51, false));                               // crânio
        head.box(-10, -12, -11, 20, 3, 8, (f, x, y, w, h) -> noise(f == Face.TOP ? 0x2E4A52 : ABYSS_DARK, 4));  // sobrancelhas
        head.box(-7, -8, -21, 14, 8, 7, abyss(52, false));                                  // focinho
        head.box(-7, -1, -21, 14, 1, 21, (f, x, y, w, h) -> f == Face.BOTTOM ? glow(noise(x % 4 == 0 ? BIOLUM : GUM, 8)) : noise(ABYSS_DARK, 3));
        for (int side = 0; side < 2; side++)                                                 // olhos pequenos e mortos
        {
            float s = side == 0 ? -1 : 1;
            head.box(side == 0 ? -9.4f : 8.4f, -7, -10, 1, 2, 2, (f, x, y, w, h) -> glow(y == 0 ? 0xFFFFFF : 0xB8F4FF));
        }
        for (int i = 0; i < 6; i++)                                                          // agulhas de cima
            head.box(-6 + i * 2.4f, 0, -20.5f + (i % 2) * 0.6f, 1, 4 + (i % 3), 1, fang());
        for (int i = 0; i < 5; i++)                                                          // agulhas dos lados
        {
            head.box(-6.8f, 0, -14 + i * 2.6f, 1, 3 + (i % 2), 1, fang());
            head.box(5.8f, 0, -14 + i * 2.6f, 1, 3 + (i % 2), 1, fang());
        }
        Part jaw = m.part("jaw", head, 0, 0, -1);
        jaw.box(-9, 0, -24, 18, 5, 24, (f, x, y, w, h) -> {
            if (f == Face.TOP) return glow(noise((x + y) % 5 == 0 ? BIOLUM : x % 3 == 0 ? BIOLUM_D : GUM, 8));
            return abyss(53, true).paint(f, x, y, w, h);
        });
        jaw.box(-10, 2, -26, 20, 4, 4, abyss(54, false));                                    // queixo saltado
        for (int i = 0; i < 8; i++)                                                          // presas de baixo, maiores
            jaw.box(-8.5f + i * 2.4f, -6 - (i % 3), -25 + (i % 2) * 0.6f, 1, 6 + (i % 3), 1, fang());
        for (int i = 0; i < 6; i++)
        {
            jaw.box(-8.5f, -4, -20 + i * 3, 1, 4 + (i % 2), 1, fang());
            jaw.box(7.5f, -4, -20 + i * 3, 1, 4 + (i % 2), 1, fang());
        }
        for (int side = 0; side < 2; side++)                                                 // nadadeiras em leque
        {
            float s = side == 0 ? -1 : 1;
            Part fin = m.part((side == 0 ? "right" : "left") + "_fin", head, 9 * s, -5, -4, 0, 0.5f * s, 0);
            fin.box(side == 0 ? -10 : 0, -6, -1, 10, 12, 1, fin());
        }
        Part lure = m.part("lure", head, 0, -11, -12, 0.4f, 0, 0);
        lure.box(-0.5f, -12, -0.5f, 1, 12, 1, abyss(55, false));
        Part lure2 = m.part("lure2", lure, 0, -12, 0, 1.3f, 0, 0);
        lure2.box(-0.5f, -7, -0.5f, 1, 7, 1, abyss(56, false));
        Part bulb = m.part("bulb", lure2, 0, -7, 0);
        bulb.box(-2, -2, -2, 4, 4, 4, (f, x, y, w, h) -> glow(x == 1 && y == 1 ? 0xFFFFFF : BIOLUM));
        return m;
    }

    // =====================================================================
    // Hrimvald, o Crânio Branco (Gelo): fera magra e alta, agachada, com crânio de alce no lugar da
    // cabeça e chifres enormes de gelo; pelagem de geada, braços compridos com garras, costelas à mostra.
    // =====================================================================

    static final int FROST = 0xC8D4DC, FROST_D = 0x8C9CAA, FROST_L = 0xE8F0F4, HIDE = 0x3A4652, HIDE_D = 0x242C36,
            ICE = 0x8CE0FF, ICE_HOT = 0xE0FAFF, SKULL = 0xE8E2D2, SKULL_D = 0xB0A890;

    static Painter frostHide(int seed)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 19 + y * 13 + seed * 7, 29);
            if (f == Face.TOP || y < 2) return noise(k < 12 ? FROST_L : FROST, 6);                 // geada por cima
            if (y % 3 == 0 && (x + seed) % 2 == 0) return noise(FROST_D, 5);                         // pelos
            if (Math.floorMod(x * 3 + y * 7 + seed, 41) == 0) return glow(noise(ICE, 10));                // cristais
            return noise(k < 8 ? HIDE_D : HIDE, 5);
        };
    }

    static Painter skull()
    {
        return (f, x, y, w, h) -> {
            if ((x * 7 + y * 3) % 13 == 0) return noise(SKULL_D, 6);
            return noise(edge(x, y, w, h) ? SKULL_D : SKULL, 5);
        };
    }

    static Painter ice()
    {
        return (f, x, y, w, h) -> glow(noise((x + y) % 4 == 0 ? ICE_HOT : ICE, 10));
    }

    static Model iceDemon()
    {
        Model m = new Model("ice_demon", "IceDemon", 256, 256);
        Part body = m.part("body", null, 0, 2, 3, 0.45f, 0, 0);
        body.box(-8, -20, -6, 16, 20, 12, frostHide(1));
        body.box(-7, -16, -6.6f, 14, 12, 1, (f, x, y, w, h) -> y % 3 == 0 && x > 1 && x < w - 2 ? noise(SKULL, 6) : noise(HIDE_D, 4)); // costelas
        body.box(-9, -23, -5, 18, 4, 11, frostHide(2));                                          // ombros
        for (int i = 0; i < 5; i++)                                                               // espinhos de gelo nas costas
            body.box(-1, -22 + i * 4, 5 + (i % 2), 2, 3, 4 + (i % 2) * 2, ice());
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part leg = m.part(n + "_leg", body, 5 * s, 0, 0, -1.0f, 0, 0);
            leg.box(-3, 0, -3, 6, 12, 6, frostHide(3 + side));
            Part shin = m.part(n + "_shin", leg, 0, 12, 0, 1.4f, 0, 0);
            shin.box(-2.5f, 0, -2.5f, 5, 13, 5, frostHide(5 + side));
            Part hoof = m.part(n + "_hoof", shin, 0, 13, 0, -0.85f, 0, 0);
            hoof.box(-3, 0, -5, 6, 3, 7, (f, x, y, w, h) -> noise(HIDE_D, 4));
        }
        // Pescoço comprido e o crânio de alce com a mandíbula solta e os chifres de gelo.
        Part neck = m.part("neck", body, 0, -21, -3, -0.9f, 0, 0);
        neck.box(-3, -10, -3, 6, 10, 6, frostHide(7));
        Part head = m.part("head", neck, 0, -10, 0, 0.45f, 0, 0);
        head.box(-4.5f, -6, -6, 9, 7, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 2 && y <= 3 && (x >= 1 && x <= 2 || x >= 6 && x <= 7)) return glow(y == 2 ? ICE_HOT : ICE); // órbitas
            return skull().paint(f, x, y, w, h);
        });
        head.box(-2.5f, -4, -15, 5, 5, 9, (f, x, y, w, h) -> f == Face.FRONT && y >= 1 && y <= 2 && (x == 1 || x == 3) ? noise(0x1A1A1A, 2) : skull().paint(f, x, y, w, h));
        Part jaw = m.part("jaw", head, 0, 1, -5);
        jaw.box(-2.5f, 0, -10, 5, 2, 10, (f, x, y, w, h) -> f == Face.TOP && x % 2 == 0 ? noise(SKULL_D, 6) : skull().paint(f, x, y, w, h));
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part a1 = m.part(n + "_antler", head, 4 * s, -5, -2, -0.3f, 0, 0.9f * s);
            a1.box(-1, -10, -1, 2, 10, 2, ice());
            a1.box(-0.5f, -7, -5, 1, 1, 4, ice());                                                  // galho para frente
            Part a2 = m.part(n + "_antler2", a1, 0, -10, 0, 0, 0, -0.8f * s);
            a2.box(-1, -10, -1, 2, 10, 2, ice());
            a2.box(side == 0 ? -5 : 1, -6, -0.5f, 4, 1, 1, ice());                                    // galho para fora
            a2.box(-0.5f, -9, -0.5f, 1, 1, 5, ice());
            Part a3 = m.part(n + "_antler3", a2, 0, -10, 0, 0.3f, 0, -0.5f * s);
            a3.box(-0.5f, -8, -0.5f, 1, 8, 1, ice());
            a3.box(-0.5f, -5, -3, 1, 1, 3, ice());
        }
        // Braços longos, finos, com garras de gelo e grilhões.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 10 * s, -20, -1, -0.45f, 0, 0);
            arm.box(-2.5f, -2, -2.5f, 5, 17, 5, frostHide(8 + side));
            Part fore = m.part(n + "_forearm", arm, 0, 16, 0, -0.2f, 0, 0);
            fore.box(-2, 0, -2, 4, 16, 4, frostHide(10 + side));
            fore.box(-3, 5, -3, 6, 3, 6, iron());
            Part hand = m.part(n + "_hand", fore, 0, 16, 0);
            hand.box(-3, 0, -3, 6, 3, 6, frostHide(12));
            for (int c = 0; c < 4; c++)
                hand.box(-2.5f + c * 1.6f, 3, -3, 1, 5, 1, ice());
            Part chain = m.part(n + "_chain", fore, 3 * s, 7, 0);
            chain.box(-1, 0, -1, 2, 14, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        }
        return m;
    }

    // =====================================================================
    // Oubliath, o Olho Anelado (Gravidade): colosso de pedra do vazio flutuando, sem pernas (a parte de
    // baixo se desfaz em pedaços), cuja cabeça é um único olho enorme; três anéis giram em volta dele e
    // fragmentos orbitam o corpo. Braços compridos com mãos abertas.
    // =====================================================================

    static final int VOID = 0x1C1428, VOID_D = 0x0E0A16, VOID_L = 0x2E2442, ARC = 0xB070FF, ARC_HOT = 0xEAD0FF, RING = 0x6A5A8A;

    static Painter voidStone(int seed)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 11 + y * 23 + seed * 5, 31);
            if (Math.floorMod(x * 5 + y * 3 + seed, 37) == 0 && f != Face.TOP) return glow(noise(k < 10 ? ARC_HOT : ARC, 10));
            if (edge(x, y, w, h)) return noise(VOID_D, 3);
            if (f == Face.TOP) return noise(VOID_L, 5);
            return noise(k < 8 ? VOID_D : k > 26 ? VOID_L : VOID, 4);
        };
    }

    static Painter ringPaint()
    {
        return (f, x, y, w, h) -> (x + y) % 5 == 0 ? glow(noise(ARC, 10)) : noise((x / 2) % 2 == 0 ? RING : 0x4A3E64, 5);
    }

    static Model gravityDemon()
    {
        Model m = new Model("gravity_demon", "GravityDemon", 256, 256);
        Part body = m.part("body", null, 0, 4, 0);
        body.box(-11, -20, -7, 22, 16, 14, voidStone(1));
        body.box(-8, -4, -5, 16, 6, 10, voidStone(2));                                           // cintura se desfazendo
        body.box(-5, 2, -3, 10, 4, 6, voidStone(3));
        for (int i = 0; i < 6; i++)                                                                // pedaços soltos embaixo
        {
            Part frag = m.part("frag" + i, body, (i % 3 - 1) * 6f, 9 + (i / 3) * 5, (i % 2 == 0 ? -2 : 2));
            frag.box(-1.5f, -1.5f, -1.5f, 3 - (i % 2), 3, 3 - (i % 2), voidStone(4 + i));
        }
        // O olho no lugar da cabeça, com pálpebras de pedra e os três anéis.
        Part eye = m.part("eye", body, 0, -28, -1);
        eye.box(-7, -7, -7, 14, 14, 14, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return voidStone(10).paint(f, x, y, w, h);
            double d = Math.hypot(x - 6.5, y - 6.5);
            if (d < 1.8) return glow(0x050008);
            if (d < 4.2) return glow(noise(d < 3 ? ARC_HOT : ARC, 10));
            if (d < 5.2) return glow(noise(0x6A2AC0, 8));
            return noise(0xD0C8DC, 6);
        });
        Part lid = m.part("lid", eye, 0, -7, -7);
        lid.box(-7.5f, -0.5f, -0.6f, 15, 6, 1, voidStone(11));
        for (int i = 0; i < 3; i++)
        {
            Part ring = m.part("ring" + i, eye, 0, 0, 0, 0.5f + i * 0.6f, i * 1.1f, i * 0.45f);
            int r = 10 + i * 3;
            int seg = (int) Math.ceil(2 * r * Math.tan(Math.PI / 12)) + 1;
            for (int k = 0; k < 12; k++)                                                          // anel de 12 lados
            {
                Part piece = m.part("ring" + i + "_" + k, ring, 0, 0, 0, 0, (float) (k * Math.PI / 6), 0);
                piece.box(-seg / 2f, -0.5f, r - 1, seg, 1, 2, ringPaint());
            }
        }
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 14 * s, -17, 0);
            arm.box(-4, -4, -4, 8, 7, 8, voidStone(12 + side));
            arm.box(-3, 0, -3, 6, 16, 6, voidStone(14 + side));
            Part fore = m.part(n + "_forearm", arm, 0, 16, 0, -0.3f, 0, 0);
            fore.box(-2.5f, 0, -2.5f, 5, 14, 5, voidStone(16 + side));
            fore.box(-3.5f, 4, -3.5f, 7, 3, 7, iron());
            Part hand = m.part(n + "_hand", fore, 0, 14, 0);
            hand.box(-3.5f, 0, -3.5f, 7, 3, 7, voidStone(18));
            for (int c = 0; c < 4; c++)
                hand.box(-3 + c * 2f, 3, -3, 1, 5, 1, (f, x, y, w, h) -> y >= h - 1 ? glow(ARC) : noise(VOID_L, 4));
            Part chain = m.part(n + "_chain", fore, 3.5f * s, 6, 0);
            chain.box(-1, 0, -1, 2, 14, 2, (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6));
        }
        return m;
    }

    // =====================================================================
    // Morvessa, das Cem Correntes (Morte): espectro esquelético alto que flutua, com véu rasgado e
    // coroa de ossos, costelas com um coração vermelho aceso, seis braços de osso e correntes em tudo.
    // =====================================================================

    static final int SHROUD = 0x2A1A22, SHROUD_D = 0x160C12, SHROUD_L = 0x40283A, BLOOD = 0xD01830, BLOOD_HOT = 0xFF6070;

    static Painter shroud(int seed)
    {
        return (f, x, y, w, h) -> {
            if (y == h - 1 && (x + seed) % 3 == 0) return CLEAR;                                     // barra rasgada
            if (y >= h - 2 && (x + seed) % 5 == 0) return CLEAR;
            if (x % 4 == seed % 4) return noise(SHROUD_D, 3);                                         // dobras
            return noise((x + y + seed) % 7 == 0 ? SHROUD_L : SHROUD, 4);
        };
    }

    static Painter bone()
    {
        return (f, x, y, w, h) -> noise((x + y) % 4 == 0 ? SKULL_D : SKULL, 6);
    }

    static Painter chainLinks()
    {
        return (f, x, y, w, h) -> y % 3 == 2 ? CLEAR : noise(y % 3 == 0 ? IRON_L : IRON_D, 6);
    }

    static Painter cavity()
    {
        return (f, x, y, w, h) -> (x * 3 + y * 5) % 11 == 0 ? glow(noise(0x600810, 8)) : noise(0x0A0306, 3);
    }

    static Painter smallSkull()
    {
        return (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 0 || x == w - 1)) return glow(BLOOD);
            if (f == Face.FRONT && y == h - 1 && x % 2 == 0) return noise(0x1A1012, 2);
            return bone().paint(f, x, y, w, h);
        };
    }

    static Model deathDemon()
    {
        Model m = new Model("death_demon", "DeathDemon", 256, 256);
        Part body = m.part("body", null, 0, -10, 0);
        // Quadril do manto com o cinto de correntes e um crânio de fivela.
        body.box(-8, 0, -6, 16, 12, 12, shroud(1));
        body.box(-8.5f, 2, -6.5f, 17, 2, 13, chainLinks());
        body.box(-2, 1, -7.5f, 4, 4, 2, smallSkull());
        Part robe = m.part("robe", body, 0, 12, 0);
        robe.box(-10, 0, -8, 20, 9, 16, shroud(2));
        Part robe2 = m.part("robe2", robe, 0, 9, 0);
        robe2.box(-12, 0, -10, 24, 5, 20, shroud(5));
        for (int i = 0; i < 10; i++)                                                                // tiras rasgadas da barra
        {
            double a = i * Math.PI * 2 / 10;
            Part t = m.part("tatter" + i, robe2, (float) Math.sin(a) * 10.5f, 5, (float) Math.cos(a) * 8.5f, 0, (float) a, 0);
            t.box(-2, 0, -0.5f, 4, 6 + (i % 3) * 2, 1, shroud(10 + i));
        }
        // Peito: a caixa torácica aberta, com o coração e as veias lá dentro.
        Part chest = m.part("chest", body, 0, 0, 0);
        chest.box(-7, -16, -4, 14, 16, 8, cavity());
        chest.box(-1, -17, 3, 2, 18, 2, bone());                                                   // coluna
        for (int v = 0; v < 6; v++)
            chest.box(-1.5f, -16 + v * 3, 4.5f, 3, 1, 1, bone());                                    // vértebras saltadas
        chest.box(-1, -15, -5, 2, 10, 1, bone());                                                  // esterno
        for (int r = 0; r < 5; r++)                                                                 // costelas
        {
            float y = -14 + r * 2.4f; int half = 7 - (r + 1) / 2;
            chest.box(-half - 0.5f, y, -4.5f, half - 1, 1, 1, bone());
            chest.box(1.5f, y, -4.5f, half - 1, 1, 1, bone());
            chest.box(-half - 0.5f, y + 0.5f, -4, 1, 1, 7, bone());
            chest.box(half - 0.5f, y + 0.5f, -4, 1, 1, 7, bone());
        }
        chest.box(-9, -17, -5, 18, 3, 10, bone());                                                 // clavículas e ombros
        Part heart = m.part("heart", chest, 0, -9, -1);
        heart.box(-2, -2, -1.5f, 4, 4, 3, (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? BLOOD_HOT : BLOOD));
        heart.box(-4, -3, -0.5f, 8, 1, 1, (f, x, y, w, h) -> glow(noise(BLOOD, 10)));               // veias
        heart.box(-0.5f, -6, -0.5f, 1, 4, 1, (f, x, y, w, h) -> glow(noise(BLOOD, 10)));
        // Gola de ossos em leque atrás da cabeça.
        Part collar = m.part("collar", chest, 0, -16, 3);
        for (int i = 0; i < 9; i++)
        {
            float a = (i - 4) * 0.32f;
            Part spike = m.part("collar" + i, collar, (float) Math.sin(a) * 5, 0, 0, 0.25f, 0, a);
            spike.box(-0.5f, -13 + Math.abs(i - 4) * 2, -0.5f, 1, 13 - Math.abs(i - 4) * 2, 1, bone());
        }
        // Ombros: um crânio em cada.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            chest.box(side == 0 ? -12 : 8, -19, -3, 4, 4, 4, smallSkull());
            chest.box(side == 0 ? -11.5f : 9.5f, -21, -1.5f, 1, 3, 1, bone());
        }
        // Cabeça: crânio comprido, maçãs do rosto, órbitas acesas, dentes; capuz por trás; coroa.
        Part head = m.part("head", chest, 0, -17, -1);
        head.box(-4, -11, -4.5f, 8, 11, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 4 && y <= 5 && (x >= 1 && x <= 2 || x >= 5 && x <= 6)) return glow(y == 4 ? BLOOD_HOT : BLOOD);
            if (f == Face.FRONT && y == 7 && x >= 3 && x <= 4) return noise(0x1A1012, 2);            // nariz
            if (f == Face.FRONT && y >= 9 && x % 2 == 1) return noise(0xF4F0E4, 3);                  // dentes de cima
            if (f == Face.FRONT && y >= 9) return noise(0x1A1012, 2);
            return bone().paint(f, x, y, w, h);
        });
        head.box(-5, -6, -4, 1, 2, 4, bone());                                                     // maçãs do rosto
        head.box(4, -6, -4, 1, 2, 4, bone());
        head.box(-5.5f, -12.5f, -2, 11, 14, 8, shroud(4));                                         // capuz
        head.box(-6, -1, 0, 12, 8, 6, shroud(6));                                                  // capuz caindo nos ombros
        for (int i = 0; i < 7; i++)                                                                 // coroa
            head.box(-4.5f + i * 1.5f, -15 - (i % 2) * 2 - (i == 3 ? 3 : 0), -3.5f, 1, 4 + (i % 2) * 2 + (i == 3 ? 3 : 0), 1, bone());
        head.box(-4.5f, -12, -4, 9, 1, 1, (f, x, y, w, h) -> x % 3 == 1 ? glow(BLOOD) : noise(0x8A7A60, 5));
        Part jaw = m.part("jaw", head, 0, 0, -2);
        jaw.box(-3.5f, 0, -2.5f, 7, 3, 5, (f, x, y, w, h) -> f == Face.FRONT && y == 0 && x % 2 == 0 ? noise(0xF4F0E4, 3) : bone().paint(f, x, y, w, h));
        // Auréola de correntes atrás da cabeça.
        Part halo = m.part("halo", head, 0, -7, 5, 1.5708f, 0, 0);
        int r = 10, seg = (int) Math.ceil(2 * r * Math.tan(Math.PI / 14)) + 1;
        for (int k = 0; k < 14; k++)
        {
            Part piece = m.part("halo" + k, halo, 0, 0, 0, 0, (float) (k * Math.PI / 7), 0);
            piece.box(-seg / 2f, -0.5f, r - 0.5f, seg, 1, 1, (f, x, y, w, h) -> x % 2 == 0 ? noise(IRON_L, 6) : noise(IRON_D, 6));
            if (k % 2 == 0)
                piece.box(-0.5f, -1, r + 0.5f, 1, 2, 2, bone());                                      // espinhos de osso na auréola
        }
        // Seis braços de osso: úmero, cotovelo, rádio e ulna, grilhão, mão com quatro dedos, corrente com crânio.
        String[] names = {"arm0", "arm1", "arm2"};
        for (int pair = 0; pair < 3; pair++)
            for (int side = 0; side < 2; side++)
            {
                float s = side == 0 ? -1 : 1;
                String n = (side == 0 ? "right_" : "left_") + names[pair];
                Part arm = m.part(n, chest, 9 * s, -15 + pair * 5, 0, -0.2f - pair * 0.15f, 0, (0.35f + pair * 0.35f) * -s);
                int len = 13 - pair * 2;
                arm.box(-1, -1, -1, 2, len, 2, bone());
                arm.box(-1.5f, -2, -1.5f, 3, 2, 3, bone());                                           // cabeça do osso
                Part fore = m.part(n + "_fore", arm, 0, len, 0, -0.5f, 0, 0);
                fore.box(-1.5f, -1, -1.5f, 3, 2, 3, bone());                                         // cotovelo
                fore.box(-1.2f, 0, -0.5f, 1, len - 1, 1, bone());                                     // rádio
                fore.box(0.2f, 0, -0.5f, 1, len - 1, 1, bone());                                      // ulna
                fore.box(-2, len - 5, -2, 4, 2, 4, iron());                                           // grilhão
                Part hand = m.part(n + "_hand", fore, 0, len - 1, 0);
                hand.box(-1.5f, 0, -1, 3, 2, 2, bone());
                for (int c = 0; c < 4; c++)
                {
                    hand.box(-2 + c * 1.1f, 2, -0.5f, 1, 3, 1, bone());
                    hand.box(-2 + c * 1.1f, 5, -1.2f, 1, 2, 1, bone());
                }
                Part chain = m.part(n + "_chain", fore, 0, len - 4, 0);
                int cl = 10 + pair * 3;
                chain.box(-1, 0, -1, 2, cl, 2, chainLinks());
                chain.box(-1.5f, cl, -1.5f, 3, 3, 3, smallSkull());
            }
        return m;
    }

    /** Sopro de Hrimvald: o crânio de alce de gelo com os chifres, que solta o sopro (a origem fica na nuca). */
    static Model hrimvaldSkull()
    {
        Model m = new Model("hrimvald_skull", "HrimvaldSkull", 128, 128);
        Part head = m.part("head", null, 0, 20, 4);
        head.box(-4.5f, -6, -6, 9, 7, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 2 && y <= 3 && (x >= 1 && x <= 2 || x >= 6 && x <= 7)) return glow(ICE_HOT);
            return skull().paint(f, x, y, w, h);
        });
        head.box(-2.5f, -4, -15, 5, 5, 9, (f, x, y, w, h) -> f == Face.FRONT && y >= 1 && y <= 2 && (x == 1 || x == 3) ? noise(0x1A1A1A, 2) : skull().paint(f, x, y, w, h));
        Part jaw = m.part("jaw", head, 0, 1, -5);
        jaw.box(-2.5f, 0, -10, 5, 2, 10, (f, x, y, w, h) -> f == Face.TOP ? glow(noise(ICE, 10)) : skull().paint(f, x, y, w, h));
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part a1 = m.part(n + "_antler", head, 4 * s, -5, -2, -0.3f, 0, 0.9f * s);
            a1.box(-1, -10, -1, 2, 10, 2, ice());
            a1.box(-0.5f, -7, -5, 1, 1, 4, ice());
            Part a2 = m.part(n + "_antler2", a1, 0, -10, 0, 0, 0, -0.8f * s);
            a2.box(-1, -10, -1, 2, 10, 2, ice());
            a2.box(side == 0 ? -5 : 1, -6, -0.5f, 4, 1, 1, ice());
            a2.box(-0.5f, -9, -0.5f, 1, 1, 5, ice());
            Part a3 = m.part(n + "_antler3", a2, 0, -10, 0, 0.3f, 0, -0.5f * s);
            a3.box(-0.5f, -8, -0.5f, 1, 8, 1, ice());
        }
        return m;
    }

    /** Olho de Oubliath: o olho do vazio com a pálpebra de pedra e três anéis girando. */
    static Model oubliathEye()
    {
        Model m = new Model("oubliath_eye", "OubliathEye", 128, 128);
        Part eye = m.part("eye", null, 0, 16, 0);
        eye.box(-7, -7, -7, 14, 14, 14, (f, x, y, w, h) -> {
            if (f != Face.BOTTOM) return voidStone(60).paint(f, x, y, w, h);
            double d = Math.hypot(x - 6.5, y - 6.5);
            if (d < 1.8) return glow(0x050008);
            if (d < 4.2) return glow(noise(d < 3 ? ARC_HOT : ARC, 10));
            if (d < 5.2) return glow(noise(0x6A2AC0, 8));
            return noise(0xD0C8DC, 6);
        });
        Part lid = m.part("lid", eye, 0, 7, 0);
        lid.box(-7.5f, -0.4f, -7.5f, 15, 1, 15, voidStone(61));
        for (int i = 0; i < 3; i++)
        {
            Part ring = m.part("ring" + i, eye, 0, 0, 0, i * 0.5f, i * 1.1f, i * 0.4f);
            int r = 10 + i * 3;
            int seg = (int) Math.ceil(2 * r * Math.tan(Math.PI / 12)) + 1;
            for (int k = 0; k < 12; k++)
            {
                Part piece = m.part("ring" + i + "_" + k, ring, 0, 0, 0, 0, (float) (k * Math.PI / 6), 0);
                piece.box(-seg / 2f, -0.5f, r - 1, seg, 1, 2, ringPaint());
            }
        }
        return m;
    }

    // =====================================================================
    // Sylmorrow, a Árvore Podre (Natureza): tronco curvado e podre com um rosto rachado e olhos de
    // fungo, coroa de galhos secos com musgo pendurado, braços de raiz com garras, raízes no lugar
    // das pernas, cogumelos acesos pelo corpo.
    // =====================================================================

    static final int BARK = 0x3A2A1C, BARK_D = 0x22180E, BARK_L = 0x5A4430, MOSS_D = 0x2E4418,
            SPORE = 0x9CFF6A, SPORE_HOT = 0xE0FFB0, ROT = 0x2A2418;

    static Painter bark(int seed)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 13 + y * 7 + seed * 11, 37);
            if (f == Face.TOP) return noise(k < 15 ? MOSS : MOSS_D, 6);
            if (Math.floorMod(x * 5 + y * 3 + seed, 47) == 0) return glow(noise(SPORE, 10));           // fungo aceso
            if (y < 2 && k < 14) return noise(MOSS, 6);
            if ((x + seed) % 3 == 0) return noise(BARK_D, 4);                                         // sulcos
            return noise(k < 6 ? ROT : k > 30 ? BARK_L : BARK, 5);
        };
    }

    static Painter mossStrand()
    {
        return (f, x, y, w, h) -> y >= h - 1 && x % 2 == 0 ? CLEAR : noise(y % 3 == 0 ? MOSS_D : MOSS, 8);
    }

    static Painter mushroom()
    {
        return (f, x, y, w, h) -> f == Face.BOTTOM ? glow(SPORE_HOT) : glow(noise((x + y) % 3 == 0 ? SPORE_HOT : SPORE, 8));
    }

    static Model natureDemon()
    {
        Model m = new Model("nature_demon", "NatureDemon", 256, 256);
        Part body = m.part("body", null, 0, 22, 2, 0.12f, 0, 0);
        body.box(-9, -42, -7, 18, 44, 14, bark(1));
        body.box(-11, -6, -9, 22, 8, 18, bark(9));                                                  // base larga do tronco
        body.box(-10, -34, -8, 20, 3, 16, (f, x, y, w, h) -> y == 1 && x % 2 == 0 ? noise(IRON_L, 5) : noise(IRON_D, 5)); // corrente no tronco
        body.box(-6, -24, -7.5f, 3, 3, 1, mushroom());
        body.box(4, -38, -7.5f, 2, 2, 1, mushroom());
        body.box(8, -30, -3, 2, 3, 3, mushroom());
        body.box(-11, -14, -2, 2, 3, 3, mushroom());
        body.box(3, -10, -9.5f, 3, 2, 1, mushroom());
        // Raízes no lugar das pernas, espalhadas no chão.
        for (int i = 0; i < 8; i++)
        {
            double a = i * Math.PI * 2 / 8 + 0.2;
            int len = 14 + (i % 3) * 3;
            Part root = m.part("root" + i, body, (float) Math.sin(a) * 7, -10 + (i % 2) * 2, (float) Math.cos(a) * 5, -0.4f, (float) a, 0);
            root.box(-3, -3, -2, 6, 6, len, bark(20 + i));                                          // raiz grossa saindo do tronco
            root.box(-2, -4, 2, 2, 1, 3, mushroom());
            Part mid = m.part("root" + i + "b", root, 0, 0, len - 2, -0.45f, (i % 2 == 0 ? 0.2f : -0.2f), 0);
            mid.box(-2.5f, -2.5f, 0, 5, 5, 11, bark(30 + i));
            Part tip = m.part("root" + i + "c", mid, 0, 0, 10, -0.5f, 0, 0);
            tip.box(-1.5f, -1.5f, 0, 3, 3, 8, bark(40 + i));                                        // ponta entrando no chão
        }
        // Cabeça: o rosto rachado no tronco, olhos de fungo, boca de lascas.
        Part head = m.part("head", body, 0, -42, -2);
        head.box(-7, -12, -6, 14, 12, 12, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 3 && y <= 5 && (x >= 2 && x <= 4 || x >= 9 && x <= 11))
                return y == 4 && (x == 3 || x == 10) ? glow(SPORE_HOT) : glow(noise(SPORE, 8));      // olhos
            if (f == Face.FRONT && y >= 8 && x >= 3 && x <= 10) return y == 8 && x % 2 == 0 ? noise(BARK_L, 4) : noise(0x0A0804, 2);
            if (f == Face.FRONT && (x == 6 || x == 7) && y < 3) return noise(0x0A0804, 2);          // rachadura
            return bark(2).paint(f, x, y, w, h);
        });
        Part jaw = m.part("jaw", head, 0, -1, -2);
        jaw.box(-5, 0, -4.5f, 10, 3, 6, (f, x, y, w, h) -> f == Face.TOP ? noise(0x0A0804, 2) : f == Face.FRONT && y == 0 && x % 2 == 0 ? noise(BARK_L, 4) : bark(3).paint(f, x, y, w, h));
        // Coroa de galhos secos com musgo pendurado.
        for (int i = 0; i < 6; i++)
        {
            float a = (i - 2.5f) * 0.4f;
            Part br = m.part("branch" + i, head, (i - 2.5f) * 2.4f, -11, (i % 2) * 2f, -0.2f + (i % 2) * 0.3f, 0, a);
            br.box(-1, -12 + (i % 2) * 3, -1, 2, 12 - (i % 2) * 3, 2, bark(40 + i));
            Part br2 = m.part("branch" + i + "b", br, 0, -12 + (i % 2) * 3, 0, 0, 0, a * 1.4f);
            br2.box(-0.5f, -8, -0.5f, 1, 8, 1, bark(50 + i));
            br.box(i < 3 ? -5 : 1, -8, -0.5f, 4, 1, 1, bark(60 + i));
            Part moss = m.part("moss" + i, br, i < 3 ? -4 : 4, -8, 0);
            moss.box(-0.5f, 0, -0.5f, 1, 6 + (i % 3) * 2, 1, mossStrand());
        }
        // Braços de raiz compridos com garras.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 11 * s, -39, -1, -0.35f, 0, 0.15f * s);
            arm.box(-3, -3, -3, 6, 6, 6, bark(70 + side));
            arm.box(-2.5f, 0, -2.5f, 5, 17, 5, bark(72 + side));
            arm.box(side == 0 ? -4 : 2, -4, -1, 2, 3, 2, mushroom());
            Part fore = m.part(n + "_forearm", arm, 0, 17, 0, -0.3f, 0, 0);
            fore.box(-2, 0, -2, 4, 16, 4, bark(74 + side));
            fore.box(-3, 5, -3, 6, 3, 6, iron());
            Part hand = m.part(n + "_hand", fore, 0, 16, 0);
            hand.box(-3, 0, -3, 6, 3, 6, bark(76));
            for (int c = 0; c < 4; c++)
            {
                hand.box(-3 + c * 1.8f, 3, -3, 1, 6, 1, bark(80 + c));
                hand.box(-3 + c * 1.8f, 8, -4, 1, 1, 2, (f, x, y, w, h) -> noise(BARK_D, 3));
            }
            Part chain = m.part(n + "_chain", fore, 3 * s, 7, 0);
            chain.box(-1, 0, -1, 2, 14, 2, chainLinks());
        }
        return m;
    }

    // =====================================================================
    // Aurael, o Serafim Caído (Luz): ajoelhado, armadura de ouro rachada com luz vazando, rosto
    // coberto por uma máscara lisa com olhos pintados, auréola quebrada, três pares de asas (umas
    // inteiras, outras queimadas e partidas), mãos acorrentadas.
    // =====================================================================

    static final int GOLD = 0xD8A838, GOLD_D = 0x9A7020, GOLD_L = 0xF4D878, HOLY = 0xFFF4C0, HOLY_HOT = 0xFFFFFF,
            FEATHER = 0xF0ECE0, FEATHER_D = 0xC8C0B0, ASH = 0x3A3430, SKIN = 0xE8D8C8;

    static Painter gold(int seed)
    {
        return (f, x, y, w, h) -> {
            if (Math.floorMod(x * 7 + y * 3 + seed, 23) == 0 || (x + y * 2 + seed) % 29 == 0) return glow(noise(HOLY, 8)); // rachaduras com luz
            if (edge(x, y, w, h)) return noise(GOLD_D, 4);
            if (f == Face.TOP) return noise(GOLD_L, 5);
            return noise((x + seed) % 5 == 0 ? GOLD_L : GOLD, 5);
        };
    }

    static Painter feathers(int seed, boolean burnt)
    {
        return (f, x, y, w, h) -> {
            if (burnt && y > h * 0.6 && (x + y + seed) % 3 != 0) return y >= h - 1 && x % 2 == 0 ? CLEAR : noise(ASH, 6);
            if (y >= h - 1 && x % 2 == 1) return CLEAR;                                               // pontas das penas
            if (y % 3 == 0) return noise(FEATHER_D, 5);
            return noise(FEATHER, 4);
        };
    }

    static Painter cloth(int seed)
    {
        return (f, x, y, w, h) -> {
            if (x == 0 || x == w - 1 || y == h - 1) return noise(GOLD, 5);                            // barra de ouro
            if (y >= h - 2 && (x + seed) % 3 == 0) return CLEAR;
            if (f == Face.FRONT && x == w / 2 && y % 4 == 1) return glow(HOLY);                        // runas
            return noise((x + seed) % 3 == 0 ? FEATHER_D : FEATHER, 4);
        };
    }

    static Painter gauntlet()
    {
        return (f, x, y, w, h) -> y % 2 == 0 ? noise(GOLD_D, 4) : gold(70).paint(f, x, y, w, h);
    }

    static Model lightDemon()
    {
        Model m = new Model("light_demon", "LightDemon", 256, 256);
        Part body = m.part("body", null, 0, 14, 0, 0.12f, 0, 0);
        // Tronco em camadas: cota por baixo, peitoral com o sol rachado, cinto, tabardo na frente e atrás.
        body.box(-7, -22, -4.5f, 14, 22, 9, (f, x, y, w, h) -> (x + y) % 2 == 0 ? noise(0x8A7A60, 4) : noise(0x6A5A40, 4));
        body.box(-8, -22, -5.5f, 16, 12, 11, gold(1));
        body.box(-5, -19, -6.2f, 10, 8, 1, (f, x, y, w, h) -> {
            double d = Math.hypot(x - 4.5, y - 3.5);
            if (d < 2.2) return glow(d < 1.2 ? HOLY_HOT : HOLY);
            if (Math.abs(Math.atan2(y - 3.5, x - 4.5) % (Math.PI / 4)) < 0.2 && d < 4.5) return glow(noise(HOLY, 8));   // raios do sol
            return noise(GOLD_D, 4);
        });
        body.box(-7.5f, -10, -5, 15, 4, 10, gold(2));                                              // abdômen em placas
        body.box(-8, -6, -5.5f, 16, 2, 11, (f, x, y, w, h) -> x % 4 == 0 ? glow(HOLY) : noise(0x5A3A1A, 4));  // cinto
        body.box(-3, -6, -6.5f, 6, 3, 1, gold(3));                                                 // fivela
        Part tabard = m.part("tabard", body, 0, -4, -5.5f);
        tabard.box(-4, 0, -0.5f, 8, 14, 1, cloth(1));
        Part tabardBack = m.part("tabard_back", body, 0, -4, 5);
        tabardBack.box(-5, 0, -0.5f, 10, 16, 1, cloth(2));
        // Ombreiras em camadas com uma asinha de ouro.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            body.box(side == 0 ? -12 : 7, -24, -5, 5, 4, 10, gold(4 + side));
            body.box(side == 0 ? -12.5f : 8.5f, -21, -4.5f, 4, 3, 9, gold(6 + side));
            body.box(side == 0 ? -13 : 11, -28, -1, 2, 5, 1, (f, x, y, w, h) -> noise(y % 2 == 0 ? GOLD_L : GOLD, 4));
        }
        // Ajoelhado: coxas para frente com joelheiras, canelas no chão com grevas.
        for (int side = 0; side < 2; side++)
        {
            String n = side == 0 ? "right" : "left";
            float s = side == 0 ? -1 : 1;
            Part leg = m.part(n + "_leg", body, 4.5f * s, 0, 0, -1.45f, 0, 0);
            leg.box(-3, 0, -3, 6, 11, 6, (f, x, y, w, h) -> noise(x % 2 == 0 ? FEATHER : FEATHER_D, 4));
            leg.box(-3.5f, 2, -3.5f, 7, 6, 7, gold(8 + side));
            leg.box(-3, 10, -4, 6, 3, 3, gold(10 + side));                                          // joelheira
            Part shin = m.part(n + "_shin", leg, 0, 11, 0, 1.45f, 0, 0);
            shin.box(-2.5f, 0, -2.5f, 5, 3, 12, gold(12 + side));
            shin.box(-2, -1, 8, 4, 1, 4, gold(14 + side));
        }
        // Cabeça: máscara com moldura de ouro e rachaduras, coroa de raios, cabelo de luz escorrendo.
        Part head = m.part("head", body, 0, -24, -1);
        head.box(-4.5f, -10, -4.5f, 9, 10, 9, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return glow(noise(HOLY, 6));
            if (x == 0 || x == w - 1 || y == 0) return noise(GOLD, 4);                              // moldura
            if (y == 4 && (x >= 1 && x <= 3 || x >= 5 && x <= 7)) return noise(0x201008, 2);         // olhos fechados
            if (y >= 5 && (x == 2 || x == 6)) return glow(y % 2 == 0 ? HOLY_HOT : HOLY);             // lágrimas
            if ((x == 4 && y < 4) || (x == 5 && y == 3)) return glow(HOLY);                           // rachadura
            if (y == 8 && x >= 3 && x <= 5) return noise(0x201008, 2);
            return noise(0xF4F0E8, 3);
        });
        head.box(-5, -11, -1, 10, 3, 6, gold(16));                                                 // tiara
        for (int i = 0; i < 9; i++)                                                                 // coroa de raios de sol
        {
            float a = (i - 4) * 0.32f;
            Part ray = m.part("ray" + i, head, (float) Math.sin(a) * 4, -10, 3, 0.25f, 0, a);
            ray.box(-0.5f, -8 + Math.abs(i - 4), -0.5f, 1, 8 - Math.abs(i - 4), 1, (f, x, y, w, h) -> glow(y == 0 ? HOLY_HOT : 0xFFE080));
        }
        for (int i = 0; i < 6; i++)                                                                 // cabelo de luz escorrendo
        {
            Part hair = m.part("hair" + i, head, -4 + i * 1.6f, -8, 4.5f, 0.15f, 0, 0);
            hair.box(-0.75f, 0, -0.5f, 1.5f > 1 ? 1 : 1, 16 + (i % 3) * 3, 1, (f, x, y, w, h) -> glow(noise(y % 4 == 0 ? HOLY_HOT : HOLY, 6)));
        }
        Part jaw = m.part("jaw", head, 0, -1, -4);
        jaw.box(-2, 0, -0.6f, 4, 1, 1, (f, x, y, w, h) -> noise(0x201008, 2));
        // Auréola dupla quebrada, com espinhos.
        Part halo = m.part("halo", head, 0, -8, 7, 1.5708f, 0, 0);
        for (int ringI = 0; ringI < 2; ringI++)
        {
            int r = ringI == 0 ? 10 : 7, count = ringI == 0 ? 16 : 12;
            int seg = (int) Math.ceil(2 * r * Math.tan(Math.PI / count)) + 1;
            for (int k = 0; k < count; k++)
            {
                if (ringI == 0 && (k == 3 || k == 4 || k == 11)) continue;                           // pedaços que faltam
                if (ringI == 1 && k == 7) continue;
                Part piece = m.part("halo" + ringI + "_" + k, halo, 0, 0, 0, 0, (float) (k * Math.PI * 2 / count), 0);
                piece.box(-seg / 2f, -0.5f, r - 1, seg, 1, 2, (f, x, y, w, h) -> glow(noise(x % 3 == 0 ? HOLY_HOT : 0xFFE080, 6)));
                if (ringI == 0 && k % 2 == 0)
                    piece.box(-0.5f, -0.5f, r + 1, 1, 1, 3, (f, x, y, w, h) -> glow(HOLY_HOT));
            }
        }
        // Três pares de asas com osso de ouro, coberteiras e penas grandes: o de cima inteiro, o do meio partido, o de baixo queimado.
        for (int pair = 0; pair < 3; pair++)
            for (int side = 0; side < 2; side++)
            {
                float s = side == 0 ? -1 : 1;
                String n = (side == 0 ? "right" : "left") + "_wing" + pair;
                Part wing = m.part(n, body, 4 * s, -20 + pair * 6, 4, 0.2f + pair * 0.15f, 0.45f * s, (0.5f - pair * 0.45f) * -s);
                int len = pair == 1 ? 12 : 18 - pair * 2;
                boolean burnt = pair == 2;
                wing.box(side == 0 ? -len : 0, -2, -1, len, 3, 2, gold(10 + pair));
                wing.box(side == 0 ? -len : 0, 1, -0.5f, len, 5, 1, feathers(pair * 5 + side, false));      // coberteiras
                wing.box(side == 0 ? -len : 0, 3, 0.5f, len, 10 + (pair == 0 ? 4 : 0), 1, feathers(pair * 2 + side, burnt));
                for (int g = 0; g < 3; g++)
                    wing.box((side == 0 ? -len : 0) + g * len / 3f + 1, -2.5f, -1.5f, 1, 1, 3, (f, x, y, w, h) -> glow(HOLY));   // gemas
                Part tip = m.part(n + "_tip", wing, len * s, 0, 0, 0, 0, pair == 1 ? 0.9f * -s : 0.4f * s);
                int tl = pair == 1 ? 6 : 14 - pair * 2;
                tip.box(side == 0 ? -tl : 0, -1.5f, -0.5f, tl, 2, 1, gold(14 + pair));
                tip.box(side == 0 ? -tl : 0, 0.5f, -0.5f, tl, 4, 1, feathers(pair * 7 + side, pair != 0));
                tip.box(side == 0 ? -tl : 0, 2.5f, 0.5f, tl, 14 - pair * 3, 1, feathers(pair * 3 + side, pair != 0));
                if (pair == 1)                                                                       // osso partido aparecendo
                    tip.box(side == 0 ? -tl - 2 : tl, -1.5f, -0.5f, 2, 1, 1, (f, x, y, w, h) -> noise(SKULL, 4));
            }
        // Braços: braçadeiras de ouro, manoplas, mãos juntas em oração, acorrentadas.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 10 * s, -21, 0, -0.5f, 0, 0.1f * s);
            arm.box(-2.5f, -2, -2.5f, 5, 14, 5, (f, x, y, w, h) -> noise(x % 2 == 0 ? FEATHER : FEATHER_D, 4));
            arm.box(-3, 3, -3, 6, 6, 6, gold(20 + side));
            Part fore = m.part(n + "_forearm", arm, 0, 13, 0, -0.9f, 0.75f * s, 0);
            fore.box(-2, 0, -2, 4, 11, 4, (f, x, y, w, h) -> noise(SKIN, 4));
            fore.box(-2.5f, 1, -2.5f, 5, 7, 5, gauntlet());                                         // braçadeira
            fore.box(-3, 7, -3, 6, 2, 6, iron());                                                   // grilhão
            Part hand = m.part(n + "_hand", fore, 0, 11, 0);
            hand.box(-2, 0, -1.5f, 4, 3, 3, gauntlet());
            for (int c = 0; c < 4; c++)                                                             // dedos
                hand.box(-2 + c, 3, -1, 1, 4 - Math.abs(c - 1.5f) > 3 ? 4 : 3, 1, (f, x, y, w, h) -> noise(y == 0 ? GOLD : SKIN, 4));
            hand.box(side == 0 ? 1.5f : -2.5f, 1, -1.5f, 1, 3, 1, (f, x, y, w, h) -> noise(SKIN, 4)); // polegar
            Part chain = m.part(n + "_chain", fore, 3 * s, 8, 0);
            chain.box(-1, 0, -1, 2, 14, 2, chainLinks());
        }
        return m;
    }

    // =====================================================================
    // Kaw'thruun, o Corvo de Mil Olhos (Ar): corvo colossal agachado sobre garras, penas negras com
    // brilho azulado, bico comprido, três olhos na cabeça e dezenas de olhos abertos nas asas.
    // =====================================================================

    static final int CROW = 0x14141E, CROW_D = 0x08080E, CROW_SHEEN = 0x2A3A5A, BEAK = 0x2A2830, BEAK_L = 0x4A4650,
            CROW_EYE = 0xB8E8FF, CROW_EYE_HOT = 0xFFFFFF, TALON = 0x3A3438;

    static Painter crowFeathers(int seed, boolean eyes)
    {
        return (f, x, y, w, h) -> {
            if (eyes && f != Face.TOP && Math.floorMod(x * 5 + y * 11 + seed, 43) == 0)                 // olhos abertos nas penas
                return glow(CROW_EYE_HOT);
            if (eyes && f != Face.TOP && (Math.floorMod((x - 1) * 5 + y * 11 + seed, 43) == 0 || Math.floorMod((x + 1) * 5 + y * 11 + seed, 43) == 0))
                return glow(CROW_EYE);
            if (y % 3 == 0) return noise(CROW_D, 3);
            if ((x + y + seed) % 7 == 0) return noise(CROW_SHEEN, 6);
            return noise(CROW, 3);
        };
    }

    static Model airDemon()
    {
        Model m = new Model("air_demon", "AirDemon", 256, 256);
        Part body = m.part("body", null, 0, 3.5f, 2, 0.5f, 0, 0);
        body.box(-9, -20, -8, 18, 20, 16, crowFeathers(1, true));
        body.box(-7, -18, -9, 14, 14, 1, crowFeathers(2, false));                                 // peito
        body.box(-10, -12, -9, 20, 3, 18, (f, x, y, w, h) -> y == 1 && x % 2 == 0 ? noise(IRON_L, 5) : noise(IRON_D, 5));
        // Patas com garras.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part leg = m.part(n + "_leg", body, 5 * s, 0, 2, -0.9f, 0, 0);
            leg.box(-3, 0, -3, 6, 8, 6, crowFeathers(3 + side, false));
            Part shin = m.part(n + "_shin", leg, 0, 8, 0, 0.4f, 0, 0);
            shin.box(-1.5f, 0, -1.5f, 3, 12, 3, (f, x, y, w, h) -> noise(y % 2 == 0 ? TALON : BEAK, 4));
            Part foot = m.part(n + "_foot", shin, 0, 12, 0);
            for (int t = 0; t < 3; t++)
                foot.box(-2.5f + t * 2, 0, -7, 1, 2, 7, (f, x, y, w, h) -> noise(TALON, 4));
            foot.box(-0.5f, 0, 0, 1, 2, 4, (f, x, y, w, h) -> noise(TALON, 4));
        }
        // Cauda em leque.
        Part tail = m.part("tail", body, 0, -2, 7, 0.9f, 0, 0);
        for (int i = 0; i < 5; i++)
            tail.box(-5 + i * 2, 0, -1, 2, 16 - Math.abs(i - 2) * 2, 1, crowFeathers(5 + i, i % 2 == 0));
        // Pescoço, cabeça com três olhos, crista e o bico comprido.
        Part neck = m.part("neck", body, 0, -18, -6, -0.6f, 0, 0);
        neck.box(-4, -8, -4, 8, 8, 8, crowFeathers(10, false));
        Part head = m.part("head", neck, 0, -8, 0, 0.4f, 0, 0);
        head.box(-5, -9, -6, 10, 9, 10, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 2 && y <= 3 && (x == 2 || x == 7)) return glow(y == 2 ? CROW_EYE_HOT : CROW_EYE);
            if (f == Face.FRONT && y >= 0 && y <= 1 && x >= 4 && x <= 5) return glow(y == 0 ? CROW_EYE_HOT : CROW_EYE);   // terceiro olho
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y >= 3 && y <= 4 && x >= 3 && x <= 4) return glow(CROW_EYE);
            return crowFeathers(11, false).paint(f, x, y, w, h);
        });
        for (int i = 0; i < 4; i++)                                                                 // crista
            head.box(-0.5f, -12 + i, 1 + i * 1.5f, 1, 4, 1, crowFeathers(12 + i, false));
        head.box(-2.5f, -6, -14, 5, 3, 8, (f, x, y, w, h) -> noise(y == 0 ? BEAK_L : BEAK, 4));       // bico de cima
        head.box(-1.5f, -4, -17, 3, 2, 3, (f, x, y, w, h) -> noise(BEAK_L, 4));                    // ponta curva
        Part jaw = m.part("jaw", head, 0, -3, -6);
        jaw.box(-2, 0, -9, 4, 2, 9, (f, x, y, w, h) -> f == Face.TOP ? noise(0x5A1A20, 6) : noise(BEAK, 4));
        // Asas dobradas, cheias de olhos (fazem o papel dos braços).
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            String n = side == 0 ? "right" : "left";
            Part arm = m.part(n + "_arm", body, 9 * s, -18, 0, 0.2f, 0, 0.15f * s);
            arm.box(side == 0 ? -3 : 0, -2, -6, 3, 16, 14, crowFeathers(20 + side, true));
            Part fore = m.part(n + "_forearm", arm, 0, 15, 0, 0.2f, 0, 0);
            fore.box(side == 0 ? -2.5f : 0, 0, -5, 2, 14, 13, crowFeathers(22 + side, true));
            Part hand = m.part(n + "_hand", fore, 0, 14, 0);
            for (int p = 0; p < 5; p++)                                                             // penas primárias
                hand.box(side == 0 ? -2 : 0, 0, -4 + p * 2.4f, 1, 9 + (p % 2) * 3, 2, crowFeathers(24 + p, p % 2 == 0));
            fore.box(side == 0 ? -3.5f : 0.5f, 5, -3, 3, 3, 4, iron());
            Part chain = m.part(n + "_chain", fore, 3 * s, 7, 0);
            chain.box(-1, 0, -1, 2, 14, 2, chainLinks());
        }
        return m;
    }

    /** Lágrimas de Aurael: a máscara chorosa do serafim com o cabelo de luz e um par de asas em volta. */
    static Model auraelMask()
    {
        Model m = new Model("aurael_mask", "AuraelMask", 128, 128);
        Part head = m.part("head", null, 0, 16, 0);
        head.box(-6, -8, -6, 12, 14, 12, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 5 && (x >= 2 && x <= 4 || x >= 7 && x <= 9)) return noise(0x302010, 2);
            if (f == Face.FRONT && y >= 6 && (x == 3 || x == 8)) return glow(y % 2 == 0 ? HOLY_HOT : HOLY);
            if (f == Face.FRONT && y == 11 && x >= 4 && x <= 7) return noise(0x302010, 2);
            if (f == Face.FRONT && (x + y * 3) % 17 == 0) return glow(HOLY);                          // rachaduras
            if (f == Face.FRONT) return noise(0xF4F0E8, 3);
            return glow(noise(y % 3 == 0 ? HOLY_HOT : HOLY, 6));
        });
        head.box(-7, -9, 1, 14, 18, 6, (f, x, y, w, h) -> glow(noise(y % 3 == 0 ? HOLY_HOT : HOLY, 6)));   // cabelo de luz
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            Part wing = m.part((side == 0 ? "right" : "left") + "_wing", head, 6 * s, -4, 2, 0, 0.3f * s, -0.4f * s);
            wing.box(side == 0 ? -16 : 0, -2, -1, 16, 3, 2, gold(80 + side));
            wing.box(side == 0 ? -16 : 0, 1, -0.5f, 16, 14, 1, feathers(side, false));
        }
        return m;
    }

    /** Revoada de Kaw'thruun: um corvo espectral pequeno de asas abertas, com olhos acesos. */
    static Model kawthruunCrow()
    {
        Model m = new Model("kawthruun_crow", "KawthruunCrow", 64, 64);
        Part body = m.part("body", null, 0, 20, 0);
        body.box(-1.5f, -1.5f, -3, 3, 3, 6, crowFeathers(1, false));
        body.box(-1, -3, -5, 2, 2, 2, (f, x, y, w, h) -> f == Face.FRONT ? glow(CROW_EYE_HOT) : f == Face.SIDE_A || f == Face.SIDE_B ? glow(CROW_EYE) : noise(CROW, 3));
        body.box(-0.5f, -2.5f, -7, 1, 1, 2, (f, x, y, w, h) -> noise(BEAK_L, 4));
        body.box(-1.5f, -0.5f, 3, 3, 1, 3, crowFeathers(2, false));
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            Part wing = m.part((side == 0 ? "right" : "left") + "_wing", body, 1.5f * s, -1, -1);
            Painter fp = crowFeathers(3 + side, false);
            wing.box(side == 0 ? -7 : 0, 0, -2, 7, 1, 5, (f, x, y, w, h) -> f == Face.TOP && x == 3 && y == 2 ? glow(CROW_EYE_HOT) : fp.paint(f, x, y, w, h));
        }
        return m;
    }

    static final int WOOD = 0x5A4028, WOOD_D = 0x3A2818, WOOD_L = 0x7A5A38, THORN = 0x2A1E12, SAP = 0x9A2A10;

    /** Tábuas de madeira velha: veios verticais, nós, musgo nas bordas e fungo aceso aqui e ali. */
    static Painter planks(int seed)
    {
        return (f, x, y, w, h) -> {
            int k = Math.floorMod(x * 17 + y * 5 + seed * 13, 41);
            if (Math.floorMod(x * 7 + y * 11 + seed, 59) == 0) return glow(noise(SPORE, 10));
            if (f == Face.TOP && k < 20) return noise(MOSS_D, 6);
            if (x % 4 == 3) return noise(WOOD_D, 4);                                                 // junta entre tábuas
            if (k == 3 || k == 4) return noise(0x2A1C10, 3);                                          // nós
            if (y == 0 || y == h - 1) return noise(WOOD_D, 4);
            return noise(k < 10 ? WOOD_L : WOOD, 5);
        };
    }

    static Painter thorn()
    {
        return (f, x, y, w, h) -> noise(y == 0 && x == 0 ? 0x6A1A10 : THORN, 4);
    }

    /**
     * Dama de Sylmorrow: um sarcófago de madeira podre em pé, com rosto entalhado de olhos de fungo,
     * gola franzida, e duas portas cheias de espinhos de madeira por dentro, presas por dobradiças
     * nas laterais da frente.
     */
    static Model sylmorrowMaiden()
    {
        Model m = new Model("sylmorrow_maiden", "SylmorrowMaiden", 128, 128);
        Part back = m.part("back", null, 0, 24, 0);
        back.box(-8, -2, -6, 16, 2, 12, planks(1));                                                 // base
        back.box(-8, -32, 3, 16, 30, 2, planks(2));                                                 // costas
        back.box(-8, -32, -1, 1, 30, 4, planks(3));                                                 // laterais
        back.box(7, -32, -1, 1, 30, 4, planks(4));
        back.box(-8, -34, -1, 16, 2, 6, planks(5));                                                 // tampo
        for (int r = 0; r < 4; r++)                                                                 // espinhos nas costas
            for (int c = 0; c < 3; c++)
                back.box(-4.5f + c * 4, -28 + r * 7 + (c % 2) * 2, 1, 1, 1, 2, thorn());
        for (int i = 0; i < 3; i++)                                                                 // cintas de raiz
            back.box(-8.5f, -26 + i * 10, -1.5f, 17, 2, 7, bark(90 + i));
        // Cabeça entalhada: capuz arredondado, rosto de madeira com olhos de fungo, gola franzida.
        Part head = m.part("head", back, 0, -34, 1);
        head.box(-5, -10, -3, 10, 10, 6, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return planks(6).paint(f, x, y, w, h);
            if (y >= 3 && y <= 4 && (x >= 2 && x <= 3 || x >= 6 && x <= 7)) return y == 3 ? glow(SPORE_HOT) : glow(SPORE);  // olhos
            if (x >= 4 && x <= 5 && y >= 4 && y <= 6) return noise(WOOD_L, 4);                       // nariz
            if (y == 8 && x >= 3 && x <= 6) return noise(0x1A1008, 2);                               // boca
            if (y == 9 && (x == 3 || x == 6)) return glow(noise(SAP, 8));                            // seiva escorrendo
            return noise((x + y) % 5 == 0 ? WOOD_D : WOOD_L, 4);
        });
        head.box(-6, -11, -2, 12, 3, 6, planks(7));                                                 // capuz
        head.box(-6, -9, -2, 1, 9, 5, planks(8));
        head.box(5, -9, -2, 1, 9, 5, planks(9));
        head.box(-1, -14, -1, 2, 4, 2, planks(10));                                                 // ponta do capuz
        head.box(-7, -1, -4, 14, 2, 8, (f, x, y, w, h) -> x % 2 == 0 ? noise(WOOD_L, 4) : noise(WOOD_D, 4));  // gola franzida
        // Portas: meia casca de frente com espinhos por dentro, dobradiça na lateral.
        for (int side = 0; side < 2; side++)
        {
            float s = side == 0 ? -1 : 1;
            Part door = m.part((side == 0 ? "right" : "left") + "_door", back, 8 * s, 0, -1);
            float x0 = side == 0 ? 0 : -8;
            door.box(x0, -32, -5, 8, 30, 1, planks(11 + side));                                     // frente
            door.box(side == 0 ? 0 : -1, -32, -5, 1, 30, 4, planks(13 + side));                     // lateral
            door.box(x0, -34, -5, 8, 2, 4, planks(15 + side));
            for (int r = 0; r < 5; r++)                                                             // espinhos para dentro
                for (int c = 0; c < 2; c++)
                    door.box(x0 + 2 + c * 3.5f, -29 + r * 5.5f + c * 2, -4, 1, 1, 3, thorn());
            for (int i = 0; i < 3; i++)
                door.box(x0 - 0.5f, -26 + i * 10, -5.5f, 9, 2, 1, bark(95 + i + side));               // cintas
            door.box(side == 0 ? -0.5f : -0.5f, -20, -5.6f, 1, 1, 1, (f, x, y, w, h) -> noise(IRON_L, 4)); // dobradiça
        }
        return m;
    }
}

import java.io.File;

/**
 * As criaturas do mod: modelo 3D (partes e caixas) e pintura de cada uma, numa descrição só.
 * Gera textura, camada de brilho, classe do modelo (client/mesh) e prévias.
 *
 * Uso (na pasta do projeto):
 *   javac -d build/tools tools/MobKit.java tools/Mobs.java
 *   java -cp build/tools Mobs src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [pasta-das-prévias]
 */
public class Mobs extends MobKit
{
    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]);
        File preview = args.length > 2 ? new File(args[2]) : null;
        build(panSpider(), textures, java, preview);
        build(furnaceKnight(), textures, java, preview);
        build(paleKraken(), textures, java, preview);
        build(frogWanderer(), textures, java, preview);
        build(shadowMaw(), textures, java, preview);
        build(shadowAlpha(), textures, java, preview);
        build(inkKnight(), textures, java, preview);
        build(inkBlob(), textures, java, preview);
        build(carnivorousDryad(), textures, java, preview);
        build(groveKnight(), textures, java, preview);
        build(tomeGolem(), textures, java, preview);
        build(bladePenitent(), textures, java, preview);
        build(flyingBlade(), textures, java, preview);
        build(canineSister(), textures, java, preview);
        build(wanderingLantern(), textures, java, preview);
        build(stiltReaper(), textures, java, preview);
        build(appleJester(), textures, java, preview);
        build(frostCat(), textures, java, preview);
        build(thunderBard(), textures, java, preview);
        build(mossColossus(), textures, java, preview);
        build(firePatron(), textures, java, preview);
        build(waterPatron(), textures, java, preview);
    }

    // =====================================================================
    // Aranha-Frigideira (Fogo): frigideira de ferro com ovo fritando, cabo de rabo e 8 pernas.
    // =====================================================================

    static final int IRON = 0x2E2E33, IRON_LIGHT = 0x46464E, IRON_DARK = 0x1C1C20, OIL = 0x6A5A2A;

    static Model panSpider()
    {
        Model m = new Model("pan_spider", "PanSpider", 64, 64);
        Painter iron = (f, x, y, w, h) -> {
            int c = noise(IRON, 5);
            if (f == Face.BOTTOM) return noise(IRON_DARK, 4);
            if (y == 0 && f != Face.TOP) c = noise(IRON_LIGHT, 5);
            return c;
        };
        Part body = m.part("body", null, 0, 17, 0);
        // Fundo da frigideira: ferro, com o óleo e o ovo em cima; olhinhos vermelhos na frente.
        body.box(0, 0, -6, -1, -6, 12, 3, 12, (f, x, y, w, h) -> {
            if (f == Face.TOP)
            {
                double dx = x - 5.5, dy = y - 5.5;
                double r = Math.hypot(dx, dy);
                int c = r < 5 ? noise(mix(IRON_DARK, OIL, 0.35), 6) : noise(IRON_DARK, 4);
                if (R.nextInt(16) == 0 && r < 5) c = 0xC8A84A; // gotas de óleo brilhando
                return c;
            }
            if (f == Face.FRONT && y == 1 && (x == 3 || x == 5 || x == 6 || x == 8))
                return glow(x == 5 || x == 6 ? 0xFF3A2A : 0xD02A20);
            if (f == Face.BOTTOM)
            {
                // Fundo queimado de fogo: anéis concêntricos.
                double r = Math.hypot(x - 5.5, y - 5.5);
                return (int) r % 2 == 0 ? noise(0x2A2220, 4) : noise(IRON_DARK, 3);
            }
            int c = iron.paint(f, x, y, w, h);
            if (y == h - 1) c = shade(c, -8);
            return c;
        });
        // Borda: paredinhas em volta.
        Painter rim = (f, x, y, w, h) -> f == Face.TOP ? noise(IRON_LIGHT, 6) : noise(IRON, 5);
        body.box(0, 16, -6, -2, -6, 12, 1, 1, rim);
        body.box(0, 16, -6, -2, 5, 12, 1, 1, rim);
        body.box(0, 19, -6, -2, -5, 1, 1, 10, rim);
        body.box(0, 19, 5, -2, -5, 1, 1, 10, rim);
        // Boca do fogão (só nas acesas): anel de chamas embaixo da frigideira.
        Part burner = m.part("burner", body, 0, 2.5f, 0);
        burner.box(0, 44, -3, 0, -3, 6, 1, 6, (f, x, y, w, h) -> {
            if (f == Face.TOP || f == Face.BOTTOM)
            {
                double r = Math.hypot(x - 2.5, y - 2.5);
                return r > 1.6 ? glow(R.nextBoolean() ? 0xFF8A1E : 0xFFC23A) : glow(0x3A8AFF);
            }
            return glow(x % 2 == 0 ? 0xFF8A1E : 0xFFC23A);
        });

        // Ovo fritando.
        Part egg = m.part("egg", body, 1, -1, 0);
        egg.box(30, 16, -2.5f, -1, -2.5f, 5, 1, 5, (f, x, y, w, h) -> {
            if (f == Face.TOP && edge(x, y, w, h) && R.nextInt(3) == 0) return 0xE8D8A8; // bordinha tostada
            return noise(0xF4F0E4, 4);
        });
        egg.box(50, 16, -1, -2, -1, 2, 1, 2, (f, x, y, w, h) -> f == Face.TOP && x == 0 && y == 0 ? 0xFFE89A : noise(0xF2A81E, 6));

        // Cabo: sai para trás, um pouco para cima, como um rabo; argola na ponta.
        Part handle = m.part("handle", body, 0, 0, 6, 0.3f, 0, 0);
        handle.box(0, 31, -1, -1, 0, 2, 2, 9, (f, x, y, w, h) -> {
            int c = noise(IRON, 5);
            if ((f == Face.TOP || f == Face.SIDE_A || f == Face.SIDE_B) && (x % 3 == 0) && f != Face.TOP) c = IRON_LIGHT;
            return c;
        });
        handle.box(24, 31, -1.5f, -1.5f, 9, 3, 3, 2, (f, x, y, w, h) -> {
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && x == 0 && y == 1) return 0x101012; // furo da argola
            return noise(IRON_LIGHT, 6);
        });

        // Pernas: 4 de cada lado, cada uma com coxa (para fora e para cima) e canela (descendo até o chão).
        Painter legUpper = (f, x, y, w, h) -> {
            int c = noise(0x24242A, 4);
            if (f == Face.TOP) c = noise(0x3A3A44, 4);
            if (x == 0 && (f == Face.TOP || f == Face.FRONT || f == Face.BACK)) c = 0x5A2A22; // junta
            return c;
        };
        Painter legLower = (f, x, y, w, h) -> {
            int c = noise(0x24242A, 4);
            if (y == h - 1) c = 0x101012; // pontinha
            if (y == 0) c = 0x5A2A22;
            return c;
        };
        float[] zs = {-4.5f, -1.5f, 1.5f, 4.5f};
        float[] spread = {-0.6f, -0.2f, 0.2f, 0.6f};
        for (int i = 0; i < 4; i++)
        {
            Part r = m.part("right_leg" + i, body, -5.5f, 1, zs[i], 0, spread[i], 0.95f);
            r.box(36, 31, -6, -0.5f, -0.5f, 6, 1, 1, 0.15f, legUpper);
            Part rl = m.part("right_shin" + i, r, -6, 0, 0, 0, 0, -0.65f);
            rl.box(36, 34, -0.5f, 0, -0.5f, 1, 11, 1, 0.1f, legLower);
            Part l = m.part("left_leg" + i, body, 5.5f, 1, zs[i], 0, -spread[i], -0.95f);
            l.box(36, 31, 0, -0.5f, -0.5f, 6, 1, 1, 0.15f, legUpper);
            Part ll = m.part("left_shin" + i, l, 6, 0, 0, 0, 0, 0.65f);
            ll.box(36, 34, -0.5f, 0, -0.5f, 1, 11, 1, 0.1f, legLower);
        }
        return m;
    }

    // =====================================================================
    // Cavaleiro Fornalha (Fogo): fogão de aço azulado andando, janela de fogo no peito com um
    // rostinho, chaminé, braços de cano, espada curta e uma grelha de forno como escudo.
    // =====================================================================

    static final int STEEL = 0x4A5868, STEEL_LIGHT = 0x66788A, STEEL_DARK = 0x2E3842, COPPER = 0xB0683A, COPPER_DARK = 0x7A4224;

    static Model furnaceKnight()
    {
        Model m = new Model("furnace_knight", "FurnaceKnight", 128, 64);
        Painter steel = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(STEEL_DARK, 4);
            int c = noise(STEEL, 5);
            if (f == Face.TOP) return noise(STEEL_LIGHT, 5);
            if (y == 0) c = noise(STEEL_LIGHT, 4);
            if (y == h - 1) c = shade(c, -12);
            if ((x == 0 || x == w - 1) && (y == 1 || y == h - 2)) c = 0x9AA8B4; // rebites
            if (R.nextInt(22) == 0) c = noise(0x7A5A40, 6); // ferrugem
            return c;
        };
        Painter copper = (f, x, y, w, h) -> {
            int c = noise(COPPER, 6);
            if (y % 4 == 0) c = COPPER_DARK; // anéis do cano
            if (f == Face.TOP || f == Face.BOTTOM) c = noise(COPPER_DARK, 5);
            return c;
        };
        Painter soot = (f, x, y, w, h) -> noise(0x24282E, 4);

        Part body = m.part("body", null, 0, 14, 0);
        // Corpo do fogão, com a janela de fogo na frente (o rostinho fica em brasa, brilhando).
        body.box(-5, -10, -4, 10, 10, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x >= 2 && x <= 7 && y >= 2 && y <= 6)
            {
                if (x == 2 || x == 7 || y == 2 || y == 6) return 0x1E2228; // moldura
                boolean eye = y == 3 && (x == 3 || x == 6);
                boolean mouth = y == 5 && (x == 4 || x == 5);
                if (eye || mouth) return glow(0x5A1A08);
                return glow(R.nextInt(3) == 0 ? 0xFFC03A : 0xFF8A22);
            }
            if (f == Face.FRONT && y == 8 && x >= 3 && x <= 6) return x % 2 == 0 ? 0x1E2228 : STEEL_LIGHT; // grade de ventilação
            if (f == Face.FRONT && y == 0 && (x == 2 || x == 4 || x == 6)) return x == 4 ? 0xD84A2A : 0xE8C040; // botões
            return steel.paint(f, x, y, w, h);
        });
        // Portinhola da janela (abre para baixo e cospe o fogo).
        Part hatch = m.part("hatch", body, 0, -3, -4);
        hatch.box(-3, -5, -1, 6, 5, 1, (f, x, y, w, h) -> {
            if (f == Face.FRONT || f == Face.BACK)
            {
                if (edge(x, y, w, h)) return noise(STEEL_DARK, 3);
                return x % 2 == 1 ? glow(0xFF9A2A) : 0x2A2E34; // grade com o fogo atrás
            }
            return noise(STEEL_DARK, 3);
        });
        // Tampo, com bocas do fogão e a chaminé de cobre.
        Part head = m.part("head", body, 0, -10, 0);
        head.box(-5.5f, -1.5f, -4.5f, 11, 2, 9, (f, x, y, w, h) -> {
            if (f == Face.TOP)
            {
                double a = Math.hypot(x - 3, y - 4), b = Math.hypot(x - 7.5, y - 4);
                if (Math.abs(a - 1.8) < 0.6 || Math.abs(b - 1.8) < 0.6) return 0x1A1C20; // bocas
                return noise(STEEL_LIGHT, 4);
            }
            return noise(STEEL_DARK, 4);
        });
        Part chimney = m.part("chimney", head, 3, -1.5f, 2);
        chimney.box(-1, -7, -1, 2, 7, 2, copper);
        chimney.box(-1.5f, -8, -1.5f, 3, 1, 3, (f, x, y, w, h) -> f == Face.TOP ? 0x14161A : noise(COPPER_DARK, 5));

        // Braços de cano: ombro de aço, cano de cobre e a mão de luva.
        Painter glove = (f, x, y, w, h) -> noise(0x3A3028, 5);
        Painter shoulder = (f, x, y, w, h) -> {
            int c = steel.paint(f, x, y, w, h);
            return f == Face.TOP && edge(x, y, w, h) ? 0x9AA8B4 : c;
        };
        Part rightArm = m.part("right_arm", body, -6.5f, -8, 0);
        rightArm.box(-2, -1.5f, -2, 4, 3, 4, shoulder);
        rightArm.box(-1, 1.5f, -1, 2, 8, 2, copper);
        rightArm.box(-1.5f, 9.5f, -1.5f, 3, 3, 3, glove);
        Part leftArm = m.part("left_arm", body, 6.5f, -8, 0);
        leftArm.box(-2, -1.5f, -2, 4, 3, 4, shoulder);
        leftArm.box(-1, 1.5f, -1, 2, 8, 2, copper);
        leftArm.box(-1.5f, 9.5f, -1.5f, 3, 3, 3, glove);

        // Lança-garfo: cabo comprido de cobre e um garfo de aço de quatro dentes na ponta
        // (aponta para "cima" no espaço dela; a rotação a deixa para a frente, deitada).
        Part fork = m.part("fork", rightArm, 0, 11, 0, 1.4f, 0, 0);
        fork.box(-0.5f, -12, -0.5f, 1, 20, 1, (f, x, y, w, h) -> y % 5 == 0 ? COPPER_DARK : noise(COPPER, 6));
        fork.box(-1, 6, -1, 2, 2, 2, (f, x, y, w, h) -> noise(STEEL_DARK, 4)); // ponteira do cabo
        Painter steelBright = (f, x, y, w, h) -> {
            if (f == Face.FRONT || f == Face.TOP) return y == 0 ? 0xF0F4F6 : noise(0xC8D2DA, 5);
            return noise(0x9AA6B0, 5);
        };
        fork.box(-1, -14, -1, 2, 2, 2, steelBright);       // pescoço
        fork.box(-4, -16, -0.5f, 8, 2, 1, steelBright);    // travessa
        for (int i = 0; i < 4; i++)
            fork.box(-4 + i * 2.33f, -24, -0.5f, 1, 8, 1, (f, x, y, w, h) -> {
                if (y == 0) return 0xF4F8FA; // pontas afiadas
                return (f == Face.FRONT || f == Face.BACK) ? noise(0xD0D8E0, 4) : noise(0x9AA6B0, 4);
            });

        // Grelha de forno como escudo, presa por fora do braço esquerdo.
        Part shield = m.part("shield", leftArm, 2.5f, 6, 0);
        shield.box(0, -6, -5, 1, 12, 10, (f, x, y, w, h) -> {
            if (f == Face.SIDE_A || f == Face.SIDE_B)
            {
                if (edge(x, y, w, h)) return noise(0x8A949C, 4);
                if (x % 2 == 0 || y == h / 2) return noise(0x6A747C, 4);
                return CLEAR;
            }
            return noise(0x8A949C, 4);
        });

        // Pernas: cano grosso e bota de ferro fundido.
        Part rightLeg = m.part("right_leg", null, -2.6f, 14, 0);
        Part leftLeg = m.part("left_leg", null, 2.6f, 14, 0);
        for (Part leg : new Part[]{rightLeg, leftLeg})
        {
            leg.box(-1.5f, 0, -1.5f, 3, 7, 3, copper);
            leg.box(-2, 7, -3, 4, 3, 5, (f, x, y, w, h) -> {
                if (f == Face.FRONT && y == 0) return STEEL_LIGHT;
                return noise(STEEL_DARK, 4);
            });
        }
        return m;
    }

    // =====================================================================
    // Kraken Pálido (Água): corpo blindado de placas claras, crista larga com olhos que brilham,
    // mandíbulas, seis tentáculos com nadadeiras de folha e dois braços longos para agarrar.
    // =====================================================================

    static final int PALE = 0xC6D6DC, PALE_SHADE = 0x93A9B4, PALE_DARK = 0x5E7684, PALE_LIGHT = 0xE4EEF0;

    static Painter plates(int period)
    {
        return (f, x, y, w, h) -> {
            int c = noise(PALE, 6);
            if (f == Face.BOTTOM) c = noise(PALE_LIGHT, 5);
            else if (f != Face.TOP && y > h * 2 / 3) c = noise(PALE_SHADE, 5);
            int along = f == Face.TOP || f == Face.BOTTOM ? y : x;
            if (period > 0 && along % period == period - 1) c = noise(PALE_DARK, 5); // juntas das placas
            if (R.nextInt(18) == 0) c = PALE_LIGHT;
            return c;
        };
    }

    static Model paleKraken()
    {
        Model m = new Model("pale_kraken", "PaleKraken", 128, 128);
        // Corpo longo em três partes que dobram: manto da frente, abdômen e cauda.
        Part body = m.part("body", null, 0, 13, -4);
        body.box(-6, -5, -8, 12, 10, 14, plates(4));
        body.box(-1.5f, -7, -7, 3, 2, 12, (f, x, y, w, h) -> f == Face.TOP && x % 3 == 2 ? PALE_DARK : noise(PALE_LIGHT, 5));
        Part abdomen = m.part("abdomen", body, 0, 0.5f, 6);
        abdomen.box(-5, -4.5f, 0, 10, 9, 12, plates(4));
        abdomen.box(-1, -6, 1, 2, 2, 10, (f, x, y, w, h) -> f == Face.TOP && x % 3 == 2 ? PALE_DARK : noise(PALE_LIGHT, 5));
        Part tail = m.part("tail", abdomen, 0, 0.5f, 12);
        tail.box(-4, -3.5f, 0, 8, 7, 9, plates(3));

        // Cabeça comprida: crânio, focinho e a crista larga com os olhos nas pontas.
        Part head = m.part("head", body, 0, -1, -8);
        head.box(-5, -4, -8, 10, 8, 8, plates(3));
        head.box(-3, -2.5f, -13, 6, 5, 5, plates(3));
        head.box(-9, -6, -7, 18, 3, 4, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 1 || x == 2 || x == w - 2 || x == w - 3)) return glow(0x7AF8F0);
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == 1 && x == 1) return glow(0x7AF8F0);
            return plates(3).paint(f, x, y, w, h);
        });
        Painter fang = (f, x, y, w, h) -> y == h - 1 ? 0xF4F2E8 : noise(PALE_SHADE, 5);
        Part jawL = m.part("jaw_left", head, 2, 2.5f, -12);
        jawL.box(-1, 0, -2, 2, 4, 3, fang);
        Part jawR = m.part("jaw_right", head, -2, 2.5f, -12);
        jawR.box(-1, 0, -2, 2, 4, 3, fang);

        // Tentáculos: saem da cauda, 5 segmentos cada, a ponta com uma nadadeira em folha.
        Painter seg = plates(7);
        Painter fin = (f, x, y, w, h) -> {
            if (f == Face.TOP || f == Face.BOTTOM)
            {
                if (x == w / 2) return noise(PALE_DARK, 4); // nervura
                return noise(x < w / 2 ? PALE_LIGHT : PALE, 6);
            }
            return noise(PALE_SHADE, 4);
        };
        float[][] roots = {{-3, -1.5f}, {3, -1.5f}, {-3.5f, 2}, {3.5f, 2}, {-1.2f, 3}, {1.2f, 3}};
        int[] size = {3, 3, 2, 2, 2};
        for (int t = 0; t < roots.length; t++)
        {
            Part prev = tail;
            float px = roots[t][0], py = roots[t][1], pz = 8;
            for (int s = 0; s < size.length; s++)
            {
                int sz = size[s];
                Part p = m.part("tentacle" + t + "_" + s, prev, px, py, pz);
                p.box(-sz / 2f, -sz / 2f, 0, sz, sz, 7, seg);
                if (s == size.length - 1)
                    p.box(-2.5f, -0.5f, 4, 5, 1, 7, fin);
                prev = p;
                px = 0; py = 0; pz = 7;
            }
        }
        // Braços de agarrar: mais longos, saem dos lados do manto.
        for (int side = 0; side < 2; side++)
        {
            Part prev = body;
            float px = side == 0 ? -6 : 6, py = 3, pz = -3;
            for (int s = 0; s < 6; s++)
            {
                int sz = s < 2 ? 3 : 2;
                Part p = m.part((side == 0 ? "right" : "left") + "_arm" + s, prev, px, py, pz);
                p.box(-sz / 2f, -sz / 2f, 0, sz, sz, 7, seg);
                if (s == 5)
                    p.box(-1.5f, -1.5f, 7, 3, 3, 2, (f, x, y, w, h) -> noise(PALE_DARK, 6)); // garra
                prev = p;
                px = 0; py = 0; pz = 7;
            }
        }
        return m;
    }

    // =====================================================================
    // Andarilho Sapo (Água): sapo andarilho de capuz e manto, faixas nos braços, olhos grandes
    // e uma katana nas costas que ele saca quando briga.
    // =====================================================================

    static final int FROG = 0x5E9A3A, FROG_DARK = 0x3C6A24, FROG_BELLY = 0xD8D08A, CLOTH = 0xC8B898, CLOTH_DARK = 0x9A8A6C;

    static Model frogWanderer()
    {
        Model m = new Model("frog_wanderer", "FrogWanderer", 64, 64);
        Painter skin = (f, x, y, w, h) -> {
            int c = noise(FROG, 6);
            if (f == Face.TOP) c = noise(FROG_DARK, 5);
            if (R.nextInt(12) == 0) c = noise(FROG_DARK, 4); // pintinhas
            return c;
        };
        Painter cloth = (f, x, y, w, h) -> {
            int c = noise(CLOTH, 5);
            if ((x + y) % 5 == 0) c = noise(CLOTH_DARK, 4); // trama
            if (y == h - 1) c = noise(CLOTH_DARK, 4);
            return c;
        };

        Part body = m.part("body", null, 0, 18, 0);
        body.box(-4, -7, -3, 8, 7, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x >= 2 && x <= 5) return noise(FROG_BELLY, 5);
            if ((f == Face.FRONT || f == Face.BACK) && x == y + 1) return noise(0x5A3A24, 4); // alça da bainha
            if (y == 5) return noise(0x6A4A32, 4); // cinto
            return skin.paint(f, x, y, w, h);
        });
        // Manto: costas e laterais, aberto na frente.
        Part cloak = m.part("cloak", body, 0, -7, 0);
        cloak.box(-5, 0, 3, 10, 9, 1, cloth);
        cloak.box(-5, 0, -3, 1, 8, 6, cloth);
        cloak.box(4, 0, -3, 1, 8, 6, cloth);

        Part head = m.part("head", body, 0, -7, 0);
        head.box(-4.5f, -4, -4.5f, 9, 4, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 2 && x >= 1 && x <= 7) return noise(0x2A4A18, 3); // boca
            if (f == Face.FRONT && y == 3) return noise(FROG_BELLY, 5);
            return skin.paint(f, x, y, w, h);
        });
        Painter eye = (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (x == 1 && y == 1) return 0x101010;
                if (edge(x, y, w, h) && y == 0) return FROG_DARK;
                return noise(0xE8C83A, 5);
            }
            return skin.paint(f, x, y, w, h);
        };
        Part eyeR = m.part("right_eye", head, -2.5f, -4, -2.5f);
        eyeR.box(-1.5f, -2, -1.5f, 3, 3, 3, eye);
        Part eyeL = m.part("left_eye", head, 2.5f, -4, -2.5f);
        eyeL.box(-1.5f, -2, -1.5f, 3, 3, 3, eye);
        // Capuz por cima, aberto na frente.
        head.box(-5, -7, -3.5f, 10, 7, 7, 0.2f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 1 && x >= 1 && x <= 8) return CLEAR;
            if (f == Face.BOTTOM) return CLEAR;
            return cloth.paint(f, x, y, w, h);
        });
        // Papo que infla.
        Part throat = m.part("throat", head, 0, 0, -3.5f);
        throat.box(-2.5f, -0.5f, -0.5f, 5, 2, 2, (f, x, y, w, h) -> noise(FROG_BELLY, 6));

        // Braços com faixas de pano.
        Painter sleeve = (f, x, y, w, h) -> {
            if (y >= h - 2) return skin.paint(f, x, y, w, h);
            return y % 2 == 0 ? noise(0x7A5A3E, 4) : noise(CLOTH_DARK, 4);
        };
        Part rightArm = m.part("right_arm", body, -5.5f, -6, 0);
        rightArm.box(-1.5f, -1, -1.5f, 3, 8, 3, sleeve);
        Part leftArm = m.part("left_arm", body, 5.5f, -6, 0);
        leftArm.box(-1.5f, -1, -1.5f, 3, 8, 3, sleeve);

        // Katana: na mão (quando briga) e nas costas (quando passeia).
        Painter grip = (f, x, y, w, h) -> y % 2 == 0 ? 0x2A1A14 : 0x8A2A22;
        Painter guard = (f, x, y, w, h) -> noise(0xB8963A, 6);
        Painter blade = (f, x, y, w, h) -> x == 0 && (f == Face.FRONT || f == Face.BACK) ? 0xF2F6F8 : noise(0xBAC4CC, 4);
        Part handSword = m.part("hand_sword", rightArm, 0, 6, 0, 1.5f, 0, 0);
        handSword.box(-0.5f, -1, -0.5f, 1, 3, 1, grip);
        handSword.box(-1, -2, -1, 2, 1, 2, guard);
        handSword.box(-0.5f, -13, -0.5f, 1, 11, 1, blade);
        Part backSword = m.part("back_sword", body, 0, -3, 3.8f, 0, 0, 0.75f);
        backSword.box(-0.5f, -9, -0.5f, 1, 3, 1, grip);
        backSword.box(-1, -6, -1, 2, 1, 2, guard);
        backSword.box(-0.5f, -5, -0.5f, 1, 11, 1, blade);

        // Pernas de sapo dobradas, pés de nadadeira.
        Part rightLeg = m.part("right_leg", null, -2.5f, 18, 0.5f);
        Part leftLeg = m.part("left_leg", null, 2.5f, 18, 0.5f);
        for (Part leg : new Part[]{rightLeg, leftLeg})
        {
            leg.box(-1.5f, 0, -2.5f, 3, 4, 5, skin);
            leg.box(-2, 4, -4.5f, 4, 2, 5, (f, x, y, w, h) -> {
                if (f == Face.TOP && y == 0 && x % 2 == 1) return CLEAR == 0 ? 0 : noise(0x7AB44A, 4);
                return noise(0x6AA442, 5);
            });
        }
        return m;
    }

    // =====================================================================
    // Bocarra Sombria (Morte): fera gorducha de pelo preto desgrenhado, sem olhos, cuja cabeça é
    // só uma bocarra que brilha verde-água por dentro; juba fofa, franja de pelo na barriga,
    // espinhos de pelo nas costas, patas grossas e rabo peludo.
    // =====================================================================

    static final int FUR = 0x16181C, FUR_LIGHT = 0x2A2F38, MAW = 0x3AF0C8, MAW_DEEP = 0x149C84, FANG = 0xC8FFF2;

    static Painter fur()
    {
        return (f, x, y, w, h) -> {
            int c = noise(FUR, 4);
            if (f == Face.TOP && R.nextInt(4) == 0) c = noise(FUR_LIGHT, 5);
            if ((x * 7 + y * 3) % 5 == 0) c = noise(FUR_LIGHT, 4); // mechas
            return c;
        };
    }

    /** Pelo com a borda de baixo em franjas (fios soltos). */
    static Painter fringe()
    {
        Painter fur = fur();
        return (f, x, y, w, h) -> {
            if ((f == Face.FRONT || f == Face.BACK || f == Face.SIDE_A || f == Face.SIDE_B) && y >= h - 2 && (x * 5 + y) % 3 != 0)
                return CLEAR;
            if (f == Face.BOTTOM && (x + y) % 2 == 0) return CLEAR;
            return fur.paint(f, x, y, w, h);
        };
    }

    static Model shadowMaw()
    {
        Model m = new Model("shadow_maw", "ShadowMaw", 128, 64);
        Painter fur = fur(), fringe = fringe();
        Part body = m.part("body", null, 0, 12, 1);
        body.box(-5, -5, -7, 10, 9, 14, fur);                // barrigão
        body.box(-5.5f, 2, -6, 11, 3, 12, fringe);           // franja da barriga
        // Juba fofa em volta do pescoço.
        Part ruff = m.part("ruff", body, 0, -1, -6);
        ruff.box(-6.5f, -5.5f, -2.5f, 13, 12, 4, fringe);
        // Espinhos de pelo eriçado nas costas.
        Part spikes = m.part("spikes", body, 0, -5, 0);
        spikes.box(-3, -3, -5, 2, 3, 3, fur);
        spikes.box(0.5f, -4, -3, 2, 4, 3, fur);
        spikes.box(-2.5f, -3, 0.5f, 3, 3, 3, fur);
        spikes.box(0.5f, -2, 3, 2, 2, 3, fur);

        // Cabeça = bocarra: mandíbula de cima (céu da boca brilhando) e a de baixo que abre.
        Part head = m.part("head", body, 0, 0, -8);
        head.box(-5, -4.5f, -8, 10, 6, 8, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return edge(x, y, w, h) ? glow(FANG) : glow(y < 3 ? MAW : MAW_DEEP);
            if (f == Face.FRONT && y == h - 1) return x % 2 == 0 ? glow(FANG) : FUR;
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == h - 1) return x % 2 == 1 ? glow(FANG) : FUR;
            if (f == Face.FRONT && y == 1 && (x == 2 || x == 7)) return noise(0x0C0C0E, 2); // narinas
            return fur.paint(f, x, y, w, h);
        });
        Part jaw = m.part("jaw", head, 0, 1.5f, 0);
        jaw.box(-4.5f, 0, -7.5f, 9, 3, 8, (f, x, y, w, h) -> {
            if (f == Face.TOP) return edge(x, y, w, h) ? glow(FANG) : glow(y > 5 ? MAW_DEEP : MAW);
            if (f == Face.FRONT && y == 0) return x % 2 == 1 ? glow(FANG) : FUR;
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == 0) return x % 2 == 0 ? glow(FANG) : FUR;
            return fur.paint(f, x, y, w, h);
        });
        jaw.box(-4, 3, -6.5f, 8, 2, 6, fringe); // barbicha desgrenhada

        Part tail = m.part("tail", body, 0, -3, 7, -0.45f, 0, 0);
        tail.box(-2, -2, 0, 4, 4, 6, fur);
        tail.box(-2.5f, -2.5f, 5, 5, 5, 4, fringe);

        Painter paw = (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == h - 1 && x % 2 == 0) return 0xA8B0B8; // garras
            return noise(0x0C0D10, 3);
        };
        float[][] legs = {{-3.2f, -4}, {3.2f, -4}, {-3.2f, 5}, {3.2f, 5}};
        String[] names = {"front_right_leg", "front_left_leg", "back_right_leg", "back_left_leg"};
        for (int i = 0; i < 4; i++)
        {
            Part p = m.part(names[i], null, legs[i][0], 15, legs[i][1]);
            p.box(-1.5f, 0, -1.5f, 3, 8, 3, fur);
            p.box(-2, 7, -2.5f, 4, 2, 4, paw);
        }
        return m;
    }

    // =====================================================================
    // Alfa de Mil Olhos (Morte): o líder do bando de Bocarras. Fera alta e corcunda, de pelo
    // feito de fios pretos, coberta de olhos que brilham ciano; gavinhas de pelo se agitando nas
    // costas e um focinho comprido que brilha na ponta.
    // =====================================================================

    static final int EYE = 0x48E0FF, EYE_DARK = 0x166A8A;

    /** Pelo de fios pretos salpicado de olhos brilhantes (amêndoas de 2 pixels com pupila). */
    static Painter eyedFur(int density)
    {
        Painter fur = fur();
        return (f, x, y, w, h) -> {
            if (f != Face.BOTTOM && y % 3 == 1)
            {
                int seed = Math.floorMod((x / 2) * 31 + (y / 3) * 17 + f.ordinal() * 7 + w * 3, density);
                if (seed == 0)
                    return x % 2 == 0 ? glow(EYE) : glow(EYE_DARK);
            }
            return fur.paint(f, x, y, w, h);
        };
    }

    static Model shadowAlpha()
    {
        Model m = new Model("shadow_alpha", "ShadowAlpha", 128, 128);
        Painter eyed = eyedFur(5), fringe = fringe(), fur = fur();
        // Corpo inclinado: ombros altos, quadril baixo (como uma hiena).
        Part body = m.part("body", null, 0, 7, 0, -0.22f, 0, 0);
        body.box(-6, -6, -10, 12, 12, 19, eyed);
        body.box(-6.5f, 4, -9, 13, 3, 17, fringe);
        Part hump = m.part("hump", body, 0, -5, -6);
        hump.box(-7, -5, -5, 14, 9, 10, eyedFur(4));
        // Gavinhas de pelo nas costas: dois segmentos cada, se agitando.
        float[][] tendrils = {{-4, -3}, {0, -5}, {4, -3}, {-3, 2}, {3, 2}, {-5, 6}, {1, 7}, {5, 9}};
        for (int i = 0; i < tendrils.length; i++)
        {
            Part base = i < 5 ? hump : body;
            float bz = i < 5 ? tendrils[i][1] : tendrils[i][1] - 4;
            Part t0 = m.part("tendril" + i + "_0", base, tendrils[i][0], i < 5 ? -4.5f : -5.5f, bz, -0.4f, 0, tendrils[i][0] * 0.08f);
            t0.box(-0.5f, -7, -0.5f, 1, 7, 1, fur);
            Part t1 = m.part("tendril" + i + "_1", t0, 0, -7, 0, -0.5f, 0, 0);
            t1.box(-0.5f, -6, -0.5f, 1, 6, 1, fur);
        }

        // Cabeça baixa com focinho comprido que brilha na ponta.
        Part head = m.part("head", body, 0, -1, -10, 0.55f, 0, 0);
        head.box(-4, -4, -8, 8, 8, 8, eyed);
        head.box(-2.5f, -2.5f, -15, 5, 4, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT) return glow(y < 2 ? 0x9AF4FF : EYE);
            if (f != Face.BOTTOM && f != Face.TOP && x >= w - 2) return glow(EYE);
            return fur.paint(f, x, y, w, h);
        });
        Part jaw = m.part("jaw", head, 0, 1.5f, -8);
        jaw.box(-2, 0, -7, 4, 2, 7, (f, x, y, w, h) -> {
            if (f == Face.TOP) return x % 2 == 0 ? glow(0xD8FFFF) : glow(MAW_DEEP);
            return fur.paint(f, x, y, w, h);
        });

        // Pernas compridas: as da frente mais altas.
        String[] sides = {"right", "left"};
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -4.5f : 4.5f;
            Part front = m.part("front_" + sides[s] + "_leg", null, sx, 9, -7);
            front.box(-2, 0, -2, 4, 9, 4, eyedFur(6));
            Part fl = m.part("front_" + sides[s] + "_shin", front, 0, 9, 0);
            fl.box(-1.5f, 0, -1.5f, 3, 6, 3, fur);
            fl.box(-2, 4, -3, 4, 2, 4, (f, x, y, w, h) -> f == Face.FRONT && x % 2 == 0 ? 0xA8B0B8 : noise(0x0C0D10, 3));
            Part back = m.part("back_" + sides[s] + "_leg", null, sx, 12, 7);
            back.box(-2.5f, 0, -2.5f, 5, 7, 5, eyedFur(6));
            Part bl = m.part("back_" + sides[s] + "_shin", back, 0, 7, 1);
            bl.box(-1.5f, 0, -1.5f, 3, 5, 3, fur);
            bl.box(-2, 3, -3, 4, 2, 4, (f, x, y, w, h) -> f == Face.FRONT && x % 2 == 0 ? 0xA8B0B8 : noise(0x0C0D10, 3));
        }
        // Rabo de fios.
        Part tail = m.part("tail", body, 0, -3, 9, -0.7f, 0, 0);
        tail.box(-1, -1, 0, 2, 2, 7, fur);
        Part tail1 = m.part("tail_tip", tail, 0, 0, 7, 0.4f, 0, 0);
        tail1.box(-1.5f, -1.5f, 0, 3, 3, 6, fringe);
        return m;
    }

    // =====================================================================
    // Cavaleiro Nanquim (Morte): baixinho e parrudo, com um tinteiro enorme de elmo (tinta até a
    // metade do vidro, olhos grandes e expressivos), cachecol 3D manchado de tintas com as pontas
    // esvoaçando, casacão de botões, luvas grandes, mochila de pincéis e um pincel-lança gigante.
    // =====================================================================

    static final int NAVY = 0x22304A, NAVY_DARK = 0x141C2C, INK = 0x0E1220, INK_GLASS = 0x34446A;
    static final int[] SPLASH = {0xE04A4A, 0xF0C03A, 0x4AC0E8, 0x7AD04A, 0xD060C0};

    static Painter scarf()
    {
        return (f, x, y, w, h) -> {
            int c = noise(0xE8E0CC, 5);
            if ((x + y) % 4 == 0) c = noise(0xCFC6B0, 4); // trama
            if (R.nextInt(7) == 0) c = noise(SPLASH[R.nextInt(SPLASH.length)], 10);
            return c;
        };
    }

    static Model inkKnight()
    {
        Model m = new Model("ink_knight", "InkKnight", 128, 128);
        Painter coat = (f, x, y, w, h) -> {
            int c = noise(NAVY, 5);
            if (y == h - 1) c = noise(NAVY_DARK, 4);
            if (R.nextInt(26) == 0) c = noise(INK, 3); // respingos
            if (R.nextInt(60) == 0) c = noise(SPLASH[R.nextInt(SPLASH.length)], 8);
            return c;
        };
        Painter boot = (f, x, y, w, h) -> y >= h - 2 ? noise(0x16161A, 4) : noise(0x2A2A30, 4);
        Part rightLeg = m.part("right_leg", null, -3, 19, 0);
        rightLeg.box(-2, 0, -2.5f, 4, 5, 5, boot);
        Part leftLeg = m.part("left_leg", null, 3, 19, 0);
        leftLeg.box(-2, 0, -2.5f, 4, 5, 5, boot);

        // Casacão barrigudo.
        Part body = m.part("body", null, 0, 19, 0);
        body.box(-6, -11, -4.5f, 12, 11, 9, (f, x, y, w, h) -> {
            if (y == 8) return x == w / 2 ? 0xD8B048 : noise(0x3A2A1E, 4); // cinto e fivela
            if (f == Face.FRONT && (x == 3 || x == 8) && y < 8 && y % 3 == 1) return 0xD8B048; // botões
            if (f == Face.FRONT && (x == 5 || x == 6) && y < 8) return noise(NAVY_DARK, 3); // abertura
            return coat.paint(f, x, y, w, h);
        });
        body.box(-6.5f, -3, -5, 13, 3, 10, coat); // barra do casaco

        // Cachecol 3D: anel grosso no pescoço e duas pontas compridas esvoaçando.
        Painter scarf = scarf();
        Part scarfRing = m.part("scarf", body, 0, -11, 0);
        scarfRing.box(-6.5f, -2.5f, -5.5f, 13, 4, 11, scarf);
        Part tailA = m.part("scarf_front0", scarfRing, -3, 1.5f, -5.5f);
        tailA.box(-1.5f, 0, -1, 3, 5, 1, scarf);
        Part tailA1 = m.part("scarf_front1", tailA, 0, 5, 0);
        tailA1.box(-1.5f, 0, -1, 3, 5, 1, (f, x, y, w, h) -> y == h - 1 && x == 1 ? CLEAR : scarf.paint(f, x, y, w, h));
        Part tailB = m.part("scarf_back0", scarfRing, 3, 0, 5.5f);
        tailB.box(-1.5f, 0, 0, 3, 1, 5, scarf);
        Part tailB1 = m.part("scarf_back1", tailB, 0, 0, 5);
        tailB1.box(-1.5f, 0, 0, 3, 1, 5, scarf);
        Part tailB2 = m.part("scarf_back2", tailB1, 0, 0, 5);
        tailB2.box(-1.5f, 0, 0, 3, 1, 4, (f, x, y, w, h) -> (f == Face.TOP || f == Face.BOTTOM) && y == h - 1 && x != 1 ? CLEAR : scarf.paint(f, x, y, w, h));

        // Tinteiro enorme: vidro com tinta até a metade, olhões, rótulo e pingos escorrendo.
        Part head = m.part("head", scarfRing, 0, -2.5f, 0);
        head.box(-5.5f, -10, -5.5f, 11, 10, 11, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 3 && y <= 5)
            {
                boolean le = x >= 2 && x <= 4, re = x >= 6 && x <= 8;
                if (le || re)
                {
                    int ex = le ? x - 2 : x - 6;
                    if (y == 3) return glow(0x2A3A5A); // pálpebra
                    if (ex == 1) return glow(0x10141C); // pupila
                    return glow(ex == 0 ? 0xF4FBFF : 0x8AE8FF);
                }
            }
            if (f == Face.TOP) return noise(INK, 3);
            if (y == 7 && f != Face.BOTTOM) return noise(0xE8E0CC, 4); // rótulo
            if (y == 8 && f != Face.BOTTOM) return x % 3 == 0 ? 0xA83A2A : noise(0xE8E0CC, 4);
            boolean ink = y >= 5;
            int c = ink ? noise(INK, 3) : noise(INK_GLASS, 4);
            if (!ink && (f == Face.FRONT || f == Face.SIDE_A) && x == 1 && y < 4) c = 0x8A9ABA; // reflexo
            if (y == 5 && !ink) c = 0x1A2440;
            if (y < 5 && (x * 3 + f.ordinal()) % 7 == 0 && y >= 1) c = noise(INK, 3); // pingos escorrendo
            return c;
        });
        head.box(-4, -12, -4, 8, 2, 8, (f, x, y, w, h) -> noise(INK_GLASS, 4));     // ombro do vidro
        head.box(-2.5f, -14, -2.5f, 5, 2, 5, (f, x, y, w, h) -> noise(0x2A3450, 4)); // gargalo
        head.box(-3, -17, -3, 6, 3, 6, (f, x, y, w, h) -> {
            if (f == Face.TOP && (x + y) % 3 == 0) return noise(0x7A5A36, 4);
            return noise(0xA8844E, 6); // rolha
        });
        Part plume = m.part("plume", head, 1, -17, 0, -0.35f, 0, 0.3f);
        plume.box(-0.5f, -12, -0.5f, 1, 12, 1, (f, x, y, w, h) -> noise(0xF0E6D8, 4));
        plume.box(-0.5f, -12, -2.5f, 1, 9, 2, (f, x, y, w, h) -> noise(y % 3 == 0 ? 0xA82A1E : 0xD8442E, 6));
        plume.box(-0.5f, -12, 0.5f, 1, 9, 2, (f, x, y, w, h) -> noise(y % 3 == 0 ? 0xA82A1E : 0xD8442E, 6));
        plume.box(-0.5f, -13, -1, 1, 1, 2, (f, x, y, w, h) -> glow(0x4AC0E8)); // ponta molhada

        // Mochila de pincéis.
        Part pack = m.part("backpack", body, 0, -10, 4.5f);
        pack.box(-5, 0, 0, 10, 10, 5, (f, x, y, w, h) -> {
            int c = noise(0x3A3A44, 5);
            if (y == 2 || y == 7) c = noise(0x5A4A3A, 4); // alças
            if (R.nextInt(14) == 0) c = noise(SPLASH[R.nextInt(SPLASH.length)], 8);
            return c;
        });
        int[][] brushes = {{-4, 7, 0}, {-2, 10, 1}, {0, 6, 2}, {2, 9, 3}, {3, 5, 4}};
        for (int[] b : brushes)
        {
            int color = SPLASH[b[2]];
            pack.box(b[0], -b[1], 1 + (b[2] % 3), 1, b[1], 1, (f, x, y, w, h) -> y < 2 ? glow(color) : y == 2 ? 0xB8B8C0 : noise(0x8A5A32, 5));
        }

        // Braços curtos e grossos com luvões.
        Painter glove = (f, x, y, w, h) -> {
            int c = noise(0xE8E4DA, 4);
            if (R.nextInt(8) == 0) c = noise(SPLASH[R.nextInt(SPLASH.length)], 8);
            return c;
        };
        for (int side = 0; side < 2; side++)
        {
            String s = side == 0 ? "right" : "left";
            Part arm = m.part(s + "_arm", body, side == 0 ? -7.5f : 7.5f, -9, 0);
            arm.box(-2.5f, -2, -2.5f, 5, 4, 5, coat);
            arm.box(-2, 2, -2, 4, 5, 4, coat);
            arm.box(-2.5f, 7, -2.5f, 5, 4, 5, glove);
        }

        // Pincel-lança gigante, em pé na mão direita.
        Part brush = m.part("brush", m.parts.stream().filter(p -> p.name.equals("right_arm")).findFirst().orElseThrow(), 0, 9, 0);
        brush.box(-1, -20, -1, 2, 24, 2, (f, x, y, w, h) -> y % 7 == 0 ? noise(0x5A3A22, 4) : noise(0x9A6A3A, 5));
        brush.box(-1.5f, -23, -1.5f, 3, 3, 3, (f, x, y, w, h) -> noise(0xC8C8D0, 6));
        brush.box(-2, -30, -2, 4, 7, 4, (f, x, y, w, h) -> {
            if (y < 3) return glow(R.nextBoolean() ? 0x4AC0E8 : 0x2A8AC8);
            return noise(0x2A2018, 5);
        });
        return m;
    }

    // =====================================================================
    // Borrão (Morte): bolha de tinta viva que acompanha o Cavaleiro Nanquim.
    // =====================================================================

    static Model inkBlob()
    {
        Model m = new Model("ink_blob", "InkBlob", 64, 32);
        Painter ink = (f, x, y, w, h) -> {
            int c = noise(0x1A2A4A, 5);
            if (f == Face.TOP) c = noise(0x2A4A7A, 6);
            if (R.nextInt(10) == 0) c = noise(0x3A6AAA, 6); // brilho molhado
            return c;
        };
        Part body = m.part("body", null, 0, 24, 0);
        body.box(-3.5f, -6, -3.5f, 7, 6, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 5)) return glow(0x7AF8E8);
            if (f == Face.FRONT && y == 4 && x >= 2 && x <= 4) return glow(0x3AA8C8); // sorrisinho
            return ink.paint(f, x, y, w, h);
        });
        Part top = m.part("top", body, 0, -6, 0);
        top.box(-2.5f, -2, -2.5f, 5, 2, 5, ink);
        top.box(-1, -3, -1, 2, 1, 2, ink);
        // Pingos escorrendo.
        body.box(-4, -2, -1, 1, 2, 2, ink);
        body.box(3, -3, 0, 1, 3, 1, ink);
        return m;
    }

    // =====================================================================
    // Dríade Carnívora (Natureza): mulher-planta esguia cuja cabeça é uma planta carnívora,
    // braços de cipó com botões-armadilha cor-de-rosa e saia de folhas. Disfarçada, vira um arbusto.
    // =====================================================================

    static final int LEAF = 0x5A9A2E, LEAF_DARK = 0x3A6A1E, LEAF_LIGHT = 0x8AC84A, PINK = 0xE0507A, PINK_LIGHT = 0xF8A0B8;

    static Painter leaves()
    {
        return (f, x, y, w, h) -> {
            int c = noise(LEAF, 7);
            if ((x + y * 2) % 4 == 0) c = noise(LEAF_DARK, 5); // nervuras
            if (R.nextInt(9) == 0) c = noise(LEAF_LIGHT, 6);
            return c;
        };
    }

    static Model carnivorousDryad()
    {
        Model m = new Model("carnivorous_dryad", "CarnivorousDryad", 128, 64);
        Painter leaf = leaves();
        Painter thorns = (f, x, y, w, h) -> y % 3 == 0 && x % 2 == 0 ? 0x2A1A14 : noise(LEAF_DARK, 5);

        // Saia de folhas: núcleo e quatro abas que balançam.
        Part skirt = m.part("skirt", null, 0, 13, 0);
        skirt.box(-3, 0, -3, 6, 11, 6, leaf);
        Painter flap = (f, x, y, w, h) -> {
            if (y == h - 1 && x % 2 == 1) return CLEAR; // ponta recortada
            return leaf.paint(f, x, y, w, h);
        };
        m.part("flap_front", skirt, 0, 0, -3).box(-3.5f, 0, -1, 7, 10, 1, flap);
        m.part("flap_back", skirt, 0, 0, 3).box(-3.5f, 0, 0, 7, 10, 1, flap);
        m.part("flap_right", skirt, -3, 0, 0).box(-1, 0, -3.5f, 1, 10, 7, flap);
        m.part("flap_left", skirt, 3, 0, 0).box(0, 0, -3.5f, 1, 10, 7, flap);

        Part body = m.part("body", null, 0, 13, 0);
        body.box(-2.5f, -9, -1.5f, 5, 9, 3, (f, x, y, w, h) -> {
            if ((x + y) % 4 == 0) return noise(PINK, 8); // veias cor-de-rosa
            return thorns.paint(f, x, y, w, h) == 0x2A1A14 && f == Face.FRONT ? noise(LEAF_DARK, 4) : noise(LEAF, 6);
        });
        // Pétalas no peito e nos ombros.
        body.box(-3.5f, -9.5f, -2, 7, 2, 4, (f, x, y, w, h) -> noise(R.nextBoolean() ? PINK : PINK_LIGHT, 6));

        Part neck = m.part("neck", body, 0, -9, 0);
        neck.box(-1, -4, -1, 2, 4, 2, thorns);
        // Cabeça-armadilha: duas metades com dentes, abrindo na dobradiça de trás.
        Part head = m.part("head", neck, 0, -4, 1.5f);
        Painter lobeOut = (f, x, y, w, h) -> {
            int c = noise(LEAF, 6);
            if (f == Face.FRONT || edge(x, y, w, h)) c = noise(PINK, 8);
            return c;
        };
        Painter teeth = (f, x, y, w, h) -> x % 2 == 0 ? noise(0xF0F0D8, 4) : CLEAR;
        Part upper = m.part("trap_upper", head, 0, 0, 0);
        upper.box(-3.5f, -2, -8, 7, 2, 8, (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return edge(x, y, w, h) ? noise(PINK, 6) : noise(PINK_LIGHT, 8);
            return lobeOut.paint(f, x, y, w, h);
        });
        upper.box(-3.5f, 0, -8, 7, 1, 1, teeth);
        Part lower = m.part("trap_lower", head, 0, 0, 0);
        lower.box(-3.5f, 0, -8, 7, 2, 8, (f, x, y, w, h) -> {
            if (f == Face.TOP) return edge(x, y, w, h) ? noise(PINK, 6) : noise(PINK_LIGHT, 8);
            return lobeOut.paint(f, x, y, w, h);
        });
        lower.box(-3.5f, -1, -8, 7, 1, 1, teeth);
        // Folhas-cabelo atrás da cabeça.
        head.box(-3, -4, -1, 6, 4, 2, leaf);

        // Braços de cipó com botões-armadilha.
        Painter bulb = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(PINK_LIGHT, 6);
            if (y == h - 1) return x % 2 == 0 ? noise(0xF0F0D8, 4) : noise(PINK, 6);
            return noise(PINK, 8);
        };
        for (int side = 0; side < 2; side++)
        {
            String s = side == 0 ? "right" : "left";
            Part arm = m.part(s + "_arm", body, side == 0 ? -3.5f : 3.5f, -8, 0);
            arm.box(-1, 0, -1, 2, 10, 2, thorns);
            arm.box(side == 0 ? -2 : 1, 3, -0.5f, 1, 1, 1, (f, x, y, w, h) -> 0x2A1A14); // espinho
            Part b = m.part(s + "_bulb", arm, 0, 10, 0);
            b.box(-2, 0, -2, 4, 4, 4, bulb);
        }

        // Disfarce: o arbusto em que ela se fecha.
        Part bush = m.part("bush", null, 0, 24, 0);
        bush.box(-6, -11, -6, 12, 11, 12, (f, x, y, w, h) -> {
            int c = leaf.paint(f, x, y, w, h);
            if (f != Face.BOTTOM && R.nextInt(26) == 0) c = noise(PINK, 8); // florzinhas
            return c;
        });
        return m;
    }

    // =====================================================================
    // Cavaleiro do Bosque (Natureza): fera-guardiã enorme e atarracada (no espírito do Devastador):
    // corpo de casca coberto de musgo e samambaias, manto de folhas no lombo, cabeçorra baixa
    // com elmo de casca, olhos verdes, barba de musgo e uma galhada imensa; patas de tronco com raízes.
    // =====================================================================

    static final int BARK = 0x4A3A2A, BARK_DARK = 0x2E2418, MOSS = 0x4E7A2A, MOSS_LIGHT = 0x7AA83A;

    static Painter barkMoss(double moss)
    {
        return (f, x, y, w, h) -> {
            int c = noise(BARK, 6);
            if (x % 3 == 0) c = noise(BARK_DARK, 4); // veios da casca
            double top = f == Face.TOP ? 1 : 1 - (double) y / h;
            if (R.nextDouble() < moss * top) c = noise(R.nextBoolean() ? MOSS : MOSS_LIGHT, 8);
            return c;
        };
    }

    static Painter leafCape()
    {
        return (f, x, y, w, h) -> {
            if ((f == Face.SIDE_A || f == Face.SIDE_B || f == Face.FRONT || f == Face.BACK) && y >= h - 1 && (x * 5 + y) % 3 != 0)
                return CLEAR;
            int c = noise(0x3A6A22, 7);
            if (R.nextInt(6) == 0) c = noise(0x2A4A18, 5);
            if (R.nextInt(18) == 0) c = noise(0x9A7A2A, 6); // folha seca
            if (R.nextInt(30) == 0) c = noise(0xE0D070, 6);  // florzinha
            return c;
        };
    }

    static Model groveKnight()
    {
        Model m = new Model("grove_knight", "GroveKnight", 128, 128);
        Part body = m.part("body", null, 0, 9, 2);
        body.box(-7, -7, -11, 14, 13, 21, barkMoss(0.55));
        // Manto de folhas no lombo, caindo pelos lados.
        Part cape = m.part("cape", body, 0, -7, -2);
        cape.box(-8, -1, -6, 16, 6, 15, leafCape());
        // Samambaias brotando das costas.
        Painter fern = (f, x, y, w, h) -> noise(y < 2 ? MOSS_LIGHT : MOSS, 8);
        for (int i = 0; i < 4; i++)
        {
            float fx = (i % 2 == 0 ? -1 : 1) * (2 + i), fz = -4 + i * 3.5f;
            Part p = m.part("fern" + i, cape, fx, -1, fz, -0.3f, 0, (i % 2 == 0 ? -0.4f : 0.4f));
            p.box(-1, -5, -0.5f, 2, 5, 1, fern);
        }

        Part neck = m.part("neck", body, 0, -1, -11);
        neck.box(-4.5f, -4.5f, -5, 9, 9, 6, barkMoss(0.4));
        // Cabeçorra baixa: elmo de casca, olhos verdes na fresta.
        Part head = m.part("head", neck, 0, 1, -4);
        head.box(-6, -7, -11, 12, 12, 11, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 4 && x >= 1 && x <= 10)
                return x == 2 || x == 3 || x == 8 || x == 9 ? glow(0x9AFF6A) : 0x0E0E0A; // fresta e olhos
            if (f == Face.FRONT && y == 5 && (x == 2 || x == 9)) return glow(0x4AB82A); // brilho escorrendo
            return barkMoss(0.5).paint(f, x, y, w, h);
        });
        Part jaw = m.part("jaw", head, 0, 5, -2);
        jaw.box(-5, 0, -9, 10, 3, 9, barkMoss(0.2));
        jaw.box(-4.5f, 3, -8.5f, 9, 4, 5, (f, x, y, w, h) -> {
            if (y >= h - 1 && (x + y) % 2 == 0) return CLEAR; // barba de musgo
            return noise(R.nextBoolean() ? MOSS : 0x3A6A22, 8);
        });
        // Galhada imensa.
        Painter antler = (f, x, y, w, h) -> {
            int c = noise(0xC8B89A, 6);
            if (y == 0) c = noise(0xE4DAC4, 4);
            if (R.nextInt(10) == 0) c = noise(MOSS, 6);
            return c;
        };
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            Part a = m.part(side == 0 ? "antler_right" : "antler_left", head, 5 * sx, -6, -4, -0.2f, 0, 0.55f * sx);
            a.box(-1, -12, -1, 2, 12, 2, antler);
            a.box(sx > 0 ? 1 : -5, -6, -1, 4, 2, 2, antler);
            a.box(sx > 0 ? 3 : -5, -10, -1, 2, 4, 2, antler);
            a.box(sx > 0 ? -4 : 1, -10, -1, 3, 2, 2, antler);
            a.box(-0.5f, -15, -0.5f, 1, 3, 1, antler);
        }

        // Patas de tronco com raízes.
        Painter roots = (f, x, y, w, h) -> {
            if (y >= h - 1 && (x + f.ordinal()) % 3 == 0) return noise(0x5A4430, 5);
            return noise(BARK_DARK, 5);
        };
        float[][] legs = {{-5, -7}, {5, -7}, {-5, 8}, {5, 8}};
        String[] names = {"front_right_leg", "front_left_leg", "back_right_leg", "back_left_leg"};
        for (int i = 0; i < 4; i++)
        {
            Part p = m.part(names[i], null, legs[i][0], 12, legs[i][1]);
            p.box(-3, 0, -3, 6, 10, 6, barkMoss(0.35));
            p.box(-3.5f, 9, -3.5f, 7, 3, 7, roots);
        }
        Part tail = m.part("tail", body, 0, -4, 10, 0.4f, 0, 0);
        tail.box(-2, -2, 0, 4, 4, 5, leafCape());
        return m;
    }

    // =====================================================================
    // Golem de Tomos (Gravidade): gigante desengonçado de livros empilhados em todos os ângulos,
    // com livros espetados para fora, páginas soltas, um livro aberto de cabeça (olhos roxos e uma fita
    // de marcador), livros abertos de mãos, um pergaminho pendurado e livros abertos voando em volta.
    // =====================================================================

    static final int[] COVERS = {0x8A2A22, 0x5A3A8A, 0x2A5A3A, 0x7A4A22, 0x2A3A6A, 0x6A2A4A};
    static final int PAGE = 0xEDE3C8, PAGE_SHADE = 0xC9BC98, GOLD = 0xD8B048;

    /** Um livro: capa colorida com cantos dourados; a lombada e as páginas aparecem nas laterais. */
    static Painter book(int cover)
    {
        return (f, x, y, w, h) -> {
            boolean corner = (x == 0 || x == w - 1) && (y == 0 || y == h - 1);
            if (f == Face.TOP || f == Face.BOTTOM)
                return corner ? GOLD : noise(cover, 6);
            if (f == Face.FRONT || f == Face.SIDE_B)
            {
                // Bordas das páginas: listras creme.
                if (y == 0 || y == h - 1) return noise(shade(cover, -10), 4);
                return x % 2 == 0 || y % 2 == 0 ? noise(PAGE, 4) : noise(PAGE_SHADE, 4);
            }
            // Lombada, com faixas douradas.
            if (y == 1 && h > 2 || x == w / 2 && h > 3 && y == h - 2) return GOLD;
            return noise(shade(cover, -15), 5);
        };
    }


    // =====================================================================
    // Penitente das Lâminas (Gravidade): vulto alto e magro de manto preto esfarrapado, máscara de
    // osso com uma venda vermelha nos olhos, costelas à mostra, mãos amarradas, e oito espadas
    // flutuando em volta, de ponta para baixo.
    // =====================================================================

    static final int ROBE = 0x16121A, ROBE_LIGHT = 0x2A2230, BONE = 0xD8CDB4, BONE_DARK = 0x9A8C70, BLIND = 0xA8241E;

    static Model bladePenitent()
    {
        Model m = new Model("blade_penitent", "BladePenitent", 128, 128);
        Painter robe = (f, x, y, w, h) -> {
            int c = noise(ROBE, 3);
            if ((x * 3 + y) % 7 == 0) c = noise(ROBE_LIGHT, 4); // dobras
            return c;
        };
        Painter ragged = (f, x, y, w, h) -> {
            if (f != Face.TOP && f != Face.BOTTOM && y >= h - 3 && (x * 7 + y * 3) % 4 != 0) return CLEAR;
            if (f == Face.BOTTOM) return CLEAR;
            return robe.paint(f, x, y, w, h);
        };
        // Manto longo até o chão (flutua um palmo acima).
        Part robeSkirt = m.part("robe", null, 0, 9, 0);
        robeSkirt.box(-4.5f, 0, -3.5f, 9, 14, 7, ragged);
        Part body = m.part("body", null, 0, 9, 0);
        body.box(-3.5f, -11, -2, 7, 11, 4, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y >= 1 && y <= 7 && x >= 1 && x <= 5)
            {
                if (x == 3) return noise(BONE_DARK, 4);          // esterno
                return y % 2 == 1 ? noise(BONE, 4) : noise(0x3A1A1A, 3); // costelas
            }
            return robe.paint(f, x, y, w, h);
        });
        // Capuz/ombros caídos.
        body.box(-5, -12, -3, 10, 3, 6, robe);
        // Cabeça: máscara de osso alongada e a venda vermelha.
        Part head = m.part("head", body, 0, -12, 0);
        head.box(-2.5f, -8, -3, 5, 8, 5, (f, x, y, w, h) -> {
            if (y == 3 && f != Face.TOP && f != Face.BOTTOM) return noise(BLIND, 6); // venda
            if (f == Face.FRONT && y == 6 && x >= 1 && x <= 3) return 0x2A1A14;      // boca costurada
            if (f == Face.FRONT && y == 5 && x == 2) return 0x2A1A14;
            int c = noise(BONE, 4);
            if (y < 2 && (x + y) % 3 == 0) c = noise(BONE_DARK, 4);
            return c;
        });
        head.box(-2, -11, -2.5f, 4, 3, 4, (f, x, y, w, h) -> noise(y == 0 ? BONE : BONE_DARK, 4)); // crista
        // Pontas da venda soltas atrás.
        Part ribbon = m.part("ribbon", head, 0, -5, 2);
        ribbon.box(-1, 0, 0, 2, 6, 1, (f, x, y, w, h) -> y == h - 1 && x == 1 ? CLEAR : noise(BLIND, 6));

        // Braços finos, amarrados à frente com corda.
        for (int side = 0; side < 2; side++)
        {
            String s = side == 0 ? "right" : "left";
            Part arm = m.part(s + "_arm", body, side == 0 ? -4.5f : 4.5f, -10, 0);
            arm.box(-1, 0, -1, 2, 10, 2, (f, x, y, w, h) -> y >= h - 2 ? noise(BONE, 4) : robe.paint(f, x, y, w, h));
            arm.box(-1.5f, 7, -1.5f, 3, 1, 3, (f, x, y, w, h) -> noise(0x9A7A4A, 6)); // corda
        }

        // Oito espadas flutuando em volta (ponta para baixo).
        for (int i = 0; i < 8; i++)
            penitentSword(m.part("sword" + i, null, 0, 6, 0));
        return m;
    }

    /** A espada do Penitente (a mesma das que giram em volta dele e das que ele arremessa). */
    static void penitentSword(Part sword)
    {
        Painter blade = (f, x, y, w, h) -> {
            if (f == Face.TOP) return noise(0x6A4A2A, 4);
            return x == 0 && (f == Face.FRONT || f == Face.BACK) ? noise(0xF0D8C8, 3) : noise(0xC89A84, 5);
        };
        sword.box(-0.5f, -4, -0.5f, 1, 4, 1, (f, x, y, w, h) -> y == 0 ? noise(GOLD, 5) : noise(0x4A2A1A, 4)); // cabo
        sword.box(-2, 0, -1, 4, 1, 2, (f, x, y, w, h) -> noise(GOLD, 6));                                     // guarda
        sword.box(-0.5f, 1, -1, 1, 13, 2, blade);                                                               // lâmina
    }

    /** Espada arremessada pelo Penitente. */
    static Model flyingBlade()
    {
        Model m = new Model("flying_blade", "FlyingBlade", 32, 32);
        penitentSword(m.part("sword", null, 0, 0, 0));
        return m;
    }

    // =====================================================================
    // Irmã Canina (Luz): cachorrinha de pelo creme e ruivo, hábito branco com barra dourada e véu
    // azul-noite com um sol bordado, orelhas furando o véu, rabo fofo e um sininho de bronze na mão.
    // =====================================================================

    static final int CREAM = 0xF0E2C8, GINGER = 0xD8924A, HABIT = 0xF2F0EA, HABIT_SHADE = 0xCFCBC0, VEIL = 0x2A3A6A;

    static Model canineSister()
    {
        Model m = new Model("canine_sister", "CanineSister", 128, 64);
        Painter habit = (f, x, y, w, h) -> {
            int c = noise(HABIT, 3);
            if ((x * 5 + y) % 9 == 0) c = noise(HABIT_SHADE, 3); // dobras
            if (y == h - 1 && f != Face.TOP) c = noise(GOLD, 5); // barra dourada
            return c;
        };
        Part skirt = m.part("skirt", null, 0, 12, 0);
        skirt.box(-4.5f, 0, -3.5f, 9, 12, 7, habit);
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-3.5f, -9, -2, 7, 9, 4, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x == 3 && y >= 1 && y <= 5) return noise(GOLD, 4);   // cordão
            if (f == Face.FRONT && y == 3 && x >= 2 && x <= 4) return noise(GOLD, 4);   // cruz de sol
            if (y == 7) return noise(0x6A4A2A, 4);                                     // cinto de corda
            return habit.paint(f, x, y, w, h);
        });
        // Cabeça de cachorrinha: focinho, bochechas ruivas, olhos fechadinhos de contente.
        Part head = m.part("head", body, 0, -9, 0);
        head.box(-3.5f, -6, -3.5f, 7, 6, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 3 && (x == 1 || x == 2 || x == 4 || x == 5)) return 0x3A2A1E; // olhos ^^
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 5)) return 0x3A2A1E;
            if (f == Face.FRONT && y >= 4) return noise(CREAM, 4);
            if (f == Face.SIDE_A || f == Face.SIDE_B || f == Face.TOP || f == Face.BACK) return noise(GINGER, 6);
            return noise(x >= 2 && x <= 4 ? CREAM : GINGER, 5);
        });
        head.box(-1.5f, -3, -6, 3, 3, 3, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 0 && x == 1) return 0x1A1410; // narizinho
            return noise(y == 0 ? GINGER : CREAM, 4);
        });
        // Véu azul-noite com sol bordado, caindo nas costas.
        head.box(-4, -6.5f, -3, 8, 3, 7, 0.2f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && x >= 3 && x <= 4) return noise(GOLD, 4);
            if (f == Face.BOTTOM) return CLEAR;
            return noise(VEIL, 4);
        });
        Part veil = m.part("veil", head, 0, -4, 3.5f);
        veil.box(-4, 0, 0, 8, 9, 1, (f, x, y, w, h) -> {
            if ((f == Face.BACK || f == Face.FRONT) && y >= 3 && y <= 5 && x >= 2 && x <= 5)
                return (x == 2 || x == 5) && (y == 3 || y == 5) ? noise(VEIL, 4) : noise(GOLD, 5); // sol bordado
            return y == h - 1 ? noise(GOLD, 4) : noise(VEIL, 4);
        });
        // Orelhas furando o véu.
        for (int side = 0; side < 2; side++)
        {
            Part ear = m.part(side == 0 ? "right_ear" : "left_ear", head, side == 0 ? -2.5f : 2.5f, -6, 0, 0, 0, side == 0 ? -0.2f : 0.2f);
            ear.box(-1, -3, -0.5f, 2, 3, 1, (f, x, y, w, h) -> f == Face.FRONT && y > 0 ? noise(CREAM, 4) : noise(GINGER, 5));
        }
        // Braços com mangas largas; sininho na mão direita.
        for (int side = 0; side < 2; side++)
        {
            String s = side == 0 ? "right" : "left";
            Part arm = m.part(s + "_arm", body, side == 0 ? -4.5f : 4.5f, -8, 0);
            arm.box(-1.5f, -1, -1.5f, 3, 6, 3, habit);
            arm.box(-2, 4, -2, 4, 3, 4, (f, x, y, w, h) -> y == h - 1 ? noise(GOLD, 4) : noise(HABIT, 3)); // manga larga
            arm.box(-1, 7, -1, 2, 2, 2, (f, x, y, w, h) -> noise(CREAM, 4)); // patinha
        }
        Part bell = m.part("bell", m.parts.stream().filter(p -> p.name.equals("right_arm")).findFirst().orElseThrow(), 0, 9, -0.5f);
        bell.box(-0.5f, 0, -0.5f, 1, 1, 1, (f, x, y, w, h) -> noise(0x6A4A2A, 4));
        bell.box(-1.5f, 1, -1.5f, 3, 3, 3, (f, x, y, w, h) -> y == h - 1 ? noise(0xB8862A, 5) : noise(0xE0B040, 6));
        // Rabo fofo enrolado.
        Part tail = m.part("tail", body, 0, -1, 3, 0.9f, 0, 0);
        tail.box(-1.5f, -1.5f, 0, 3, 3, 6, (f, x, y, w, h) -> y == 0 || x == 0 && f == Face.BACK ? noise(CREAM, 4) : noise(GINGER, 6));
        return m;
    }

    // =====================================================================
    // Lanterna Andarilha (Luz): lanterna de latão com o vidro brilhando e uma chaminha com
    // olhinhos, alça no topo, andando em três pernas finas.
    // =====================================================================

    static final int BRASS = 0xB88A3A, BRASS_DARK = 0x7A5A22, BRASS_LIGHT = 0xE0B860;

    static Model wanderingLantern()
    {
        Model m = new Model("wandering_lantern", "WanderingLantern", 64, 64);
        Painter brass = (f, x, y, w, h) -> {
            int c = noise(BRASS, 6);
            if (f == Face.TOP) c = noise(BRASS_LIGHT, 5);
            if (f == Face.BOTTOM || y == h - 1) c = noise(BRASS_DARK, 4);
            return c;
        };
        Part body = m.part("body", null, 0, 13, 0);
        body.box(-3.5f, -1, -3.5f, 7, 2, 7, brass);                        // base
        body.box(-3, -9, -3, 6, 8, 6, (f, x, y, w, h) -> {                  // vidro
            if (f == Face.TOP || f == Face.BOTTOM) return noise(BRASS_DARK, 4);
            if (x == 0 || x == w - 1) return noise(BRASS_DARK, 4);          // armação
            return glow(y < 2 ? 0xFFF4C8 : R.nextInt(4) == 0 ? 0xFFD060 : 0xFFE08A);
        });
        body.box(-3.5f, -11, -3.5f, 7, 2, 7, brass);                       // tampa
        body.box(-2, -12, -2, 4, 1, 4, brass);
        // Alça no topo.
        Part handle = m.part("handle", body, 0, -12, 0);
        handle.box(-2, -3, -0.5f, 1, 3, 1, brass);
        handle.box(1, -3, -0.5f, 1, 3, 1, brass);
        handle.box(-2, -4, -0.5f, 4, 1, 1, brass);
        // A chaminha de dentro (com olhinhos), um pouco maior que o vidro para aparecer.
        Part flame = m.part("flame", body, 0, -2, 0);
        flame.box(-1.5f, -5, -3.2f, 3, 5, 0, (f, x, y, w, h) -> {
            if (y == 2 && (x == 0 || x == 2)) return glow(0x5A2A08);
            return glow(y < 2 ? 0xFFFFFF : 0xFFB030);
        });
        // Três pernas finas (frente-esquerda, frente-direita, trás), com joelho.
        float[][] legs = {{-2.5f, -2}, {2.5f, -2}, {0, 3}};
        float[][] tilt = {{-0.3f, 0.35f}, {-0.3f, -0.35f}, {0.4f, 0}};
        for (int i = 0; i < 3; i++)
        {
            Part leg = m.part("leg" + i, null, legs[i][0], 14, legs[i][1], tilt[i][0], 0, tilt[i][1]);
            leg.box(-0.5f, 0, -0.5f, 1, 6, 1, brass);
            Part shin = m.part("shin" + i, leg, 0, 6, 0, -tilt[i][0] * 1.6f, 0, -tilt[i][1] * 1.6f);
            shin.box(-0.5f, 0, -0.5f, 1, 5, 1, (f, x, y, w, h) -> y == h - 1 ? noise(BRASS_DARK, 3) : noise(BRASS, 5));
        }
        return m;
    }

    // =====================================================================
    // Ceifador de Pernas-de-Pau (Ar): espantalho altíssimo de manto cinza esfarrapado, chapéu de
    // palha sobre o capuz, máscara de estopa com nariz comprido e olhos de vento, andando em pernas
    // de pau, com uma foice de lâmina rúnica e dois lenços que esvoaçam.
    // =====================================================================

    static final int REAPER_ROBE = 0x3A3F4A, BURLAP = 0xC8B48A, WOOD = 0x7A5A3A, STRAW = 0xD8C070, WIND = 0x9FF0DC;

    static Model stiltReaper()
    {
        Model m = new Model("stilt_reaper", "StiltReaper", 128, 128);
        Painter robe = (f, x, y, w, h) -> (x * 3 + y) % 7 == 0 ? noise(0x4A5260, 4) : noise(REAPER_ROBE, 4);
        Painter ragged = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return CLEAR;
            if (f != Face.TOP && y >= h - 3 && (x * 5 + y * 3) % 4 != 0) return CLEAR;
            return robe.paint(f, x, y, w, h);
        };
        Painter wood = (f, x, y, w, h) -> noise(y % 6 == 0 ? shade(WOOD, -25) : WOOD, 6);
        Painter strap = (f, x, y, w, h) -> noise(0x5A3A22, 5);
        Painter burlap = (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? BURLAP : shade(BURLAP, -12), 4);
        for (int side = 0; side < 2; side++)
        {
            Part leg = m.part(side == 0 ? "right_leg" : "left_leg", null, side == 0 ? -2.5f : 2.5f, -6, 0);
            leg.box(-1.5f, 0, -1.5f, 3, 8, 3, robe);       // perna de pano
            leg.box(-1, 8, -1, 2, 21, 2, wood);            // perna de pau
            leg.box(-1, 9, -1, 2, 1, 2, 0.35f, strap);     // amarras
            leg.box(-1, 13, -1, 2, 1, 2, 0.35f, strap);
            leg.box(-1.5f, 29, -2, 3, 1, 4, wood);         // pé
        }
        Part body = m.part("body", null, 0, -6, 0);
        body.box(-3.5f, -14, -2, 7, 14, 4, (f, x, y, w, h) -> {
            if (y == 9) return noise(0x5A3A22, 4);                                       // cinto de corda
            if (f == Face.FRONT && x == 3 && y > 1 && y < 9 && y % 2 == 0) return noise(BURLAP, 4); // remendos
            return robe.paint(f, x, y, w, h);
        });
        Part skirt = m.part("robe", body, 0, 0, 0);
        skirt.box(-4.5f, -1, -3, 9, 11, 6, ragged);
        for (int i = 0; i < 2; i++)
        {
            Part scarf = m.part("scarf" + i, body, i == 0 ? -1.5f : 1.5f, -13, 2);
            scarf.box(-1, 0, 0, 2, 11, 1, (f, x, y, w, h) -> y == h - 1 && x == 1 ? CLEAR : noise(y % 3 == 0 ? shade(WIND, -40) : WIND, 5));
        }
        // Capuz com a máscara de estopa, nariz comprido e chapéu de palha.
        Part head = m.part("head", body, 0, -14, 0);
        head.box(-3.5f, -7, -3.5f, 7, 7, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x >= 1 && x <= 5 && y >= 1)
            {
                if (y == 3 && (x == 2 || x == 4)) return glow(0xE8FFFA);                      // olhos de vento
                if (y == 5 && x >= 2 && x <= 4) return x == 3 ? 0x3A2A1A : 0x5A4A32;         // boca costurada
                return burlap.paint(f, x, y, w, h);
            }
            return noise(0x2A2E36, 3);
        });
        head.box(-0.5f, -4, -6.5f, 1, 1, 3, burlap);                                           // nariz comprido
        head.box(-6.5f, -8, -6.5f, 13, 1, 13, (f, x, y, w, h) -> noise((x + y) % 3 == 0 ? shade(STRAW, -25) : STRAW, 6));
        head.box(-3.5f, -12, -3.5f, 7, 4, 7, (f, x, y, w, h) -> y == 3 && f != Face.TOP ? noise(0x7A2A2A, 4) : noise(STRAW, 6));
        // Braços compridos; a foice na mão direita.
        for (int side = 0; side < 2; side++)
        {
            Part arm = m.part(side == 0 ? "right_arm" : "left_arm", body, side == 0 ? -4.5f : 4.5f, -13, 0);
            arm.box(-1, 0, -1, 2, 15, 2, ragged);
            arm.box(-1, 15, -1, 2, 2, 2, burlap);
        }
        Part scythe = m.part("scythe", m.parts.stream().filter(p -> p.name.equals("right_arm")).findFirst().orElseThrow(), 0, 16, 0);
        scythe.box(-0.5f, -26, -0.5f, 1, 34, 1, wood);
        Painter blade = (f, x, y, w, h) -> {
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == h - 1 && x % 3 == 1) return glow(WIND); // runas no fio
            return noise(y == h - 1 ? 0xE8EEF2 : 0xA8B4BE, 4);
        };
        scythe.box(-0.5f, -27, -11, 1, 2, 10, blade);
        scythe.box(-0.5f, -25, -13, 1, 3, 2, blade);
        scythe.box(-0.5f, -27, -1, 1, 1, 1, 0.3f, strap);
        return m;
    }

    // =====================================================================
    // Bobo Maçã (Ar): bobo da corte baixinho com uma maçã vermelha de cabeça (rosto entalhado
    // brilhando), gola de babados, roupa de losangos, chapéu de duas pontas com guizos e sapatos
    // de bico enrolado; malabares com três maçãs.
    // =====================================================================

    static final int APPLE = 0xC8262A, JESTER_GREEN = 0x3A8A3A, JESTER_RED = 0xB82A2A;

    static Model appleJester()
    {
        Model m = new Model("apple_jester", "AppleJester", 64, 64);
        Painter apple = (f, x, y, w, h) -> {
            int c = noise(APPLE, 8);
            if (f != Face.FRONT && (x * 7 + y * 3) % 17 == 0) c = noise(0xE8A030, 6);   // pintinhas
            if (f == Face.TOP && x > 2 && x < w - 3 && y > 2 && y < h - 3) c = noise(0x8A1418, 4);
            return c;
        };
        Painter checker = (f, x, y, w, h) -> noise(((x + y) & 2) == 0 ? JESTER_RED : JESTER_GREEN, 5);
        for (int side = 0; side < 2; side++)
        {
            int ca = side == 0 ? JESTER_RED : JESTER_GREEN, cb = side == 0 ? JESTER_GREEN : JESTER_RED;
            Part leg = m.part(side == 0 ? "right_leg" : "left_leg", null, side == 0 ? -1.5f : 1.5f, 19, 0);
            leg.box(-1, 0, -1, 2, 4, 2, (f, x, y, w, h) -> noise(ca, 5));
            leg.box(-1.5f, 4, -2.5f, 3, 1, 4, (f, x, y, w, h) -> noise(cb, 5));
            leg.box(-0.5f, 3, -3.5f, 1, 1, 1, (f, x, y, w, h) -> noise(GOLD, 5)); // bico enrolado
        }
        Part body = m.part("body", null, 0, 19, 0);
        body.box(-3, -6, -2, 6, 6, 4, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x == 3 && (y == 1 || y == 3)) return noise(GOLD, 4); // botões
            return checker.paint(f, x, y, w, h);
        });
        body.box(-4, -7, -3, 8, 1, 6, (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0xF2E8C8 : 0xE0C040, 3)); // gola de babados
        Part head = m.part("head", body, 0, -7, 0);
        head.box(-4, -8, -4, 8, 8, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && (x == 2 || x == 5)) return glow(0xFFE060);                   // olhos entalhados
                if (y == 2 && (x == 1 || x == 6)) return glow(0xFFB020);
                if (y == 5 && x >= 2 && x <= 5 || y == 6 && (x == 3 || x == 4) || y == 4 && (x == 1 || x == 6))
                    return glow(0xFFB020);                                                  // sorrisão
            }
            return apple.paint(f, x, y, w, h);
        });
        head.box(-0.5f, -10, -0.5f, 1, 2, 1, (f, x, y, w, h) -> noise(0x5A3A1A, 4));       // cabinho
        head.box(0.5f, -10, -1, 3, 1, 2, (f, x, y, w, h) -> noise(0x4AA83A, 6));           // folha
        for (int side = 0; side < 2; side++)
        {
            int hc = side == 0 ? JESTER_GREEN : JESTER_RED;
            float sx = side == 0 ? -1 : 1;
            Part hat = m.part(side == 0 ? "hat_right" : "hat_left", head, 2.5f * sx, -8, 0, 0, 0, -0.6f * sx);
            hat.box(sx > 0 ? 0 : -5, -2, -1, 5, 2, 2, (f, x, y, w, h) -> noise(hc, 5));
            Part bell = m.part(side == 0 ? "bell_right" : "bell_left", hat, 5 * sx, -1, 0);
            bell.box(-1, 0, -1, 2, 2, 2, (f, x, y, w, h) -> y == 1 ? noise(0xB8862A, 4) : noise(0xF0C040, 5));
        }
        for (int side = 0; side < 2; side++)
        {
            int ac = side == 0 ? JESTER_GREEN : JESTER_RED;
            Part arm = m.part(side == 0 ? "right_arm" : "left_arm", body, side == 0 ? -4 : 4, -5.5f, 0);
            arm.box(-1, 0, -1, 2, 5, 2, (f, x, y, w, h) -> noise(ac, 5));
            arm.box(-1, 5, -1, 2, 1, 2, (f, x, y, w, h) -> noise(0xF2F0EA, 3));             // luvinha
        }
        for (int i = 0; i < 3; i++)
            m.part("juggle" + i, null, 0, 10, -4).box(-1, -1, -1, 2, 2, 2, apple);
        return m;
    }

    // =====================================================================
    // Gato Geada (Gelo): gato esguio de pernas longas no jeito siamês: corpo creme, "pontas" geladas
    // (máscara, orelhas, patas e rabo azul-ardósia), peito fofo, olhos azuis brilhando e cristais de
    // gelo nas pontas das orelhas e do rabo.
    // =====================================================================

    static final int FROST_FUR = 0xDDEBF5, FROST_SHADE = 0xA8C4DC, ICE_GLOW = 0x9FE8FF;


    // =====================================================================
    // Bardo Trovejante (Raio, mini-chefe): bardo dracônico enorme de escamas escuras, chifres
    // curvados com pontas de raio, olhos e veias de faísca, ombreiras de couro cravejadas, braços
    // enfaixados, pernas de fera e rabo; toca um alaúde-machado de cordas elétricas.
    // =====================================================================

    static final int STORM = 0x2A3048, BOLT = 0xFFE040, DOUBLET = 0x6A2A8A, SKIN = 0xE8C0A0;


    // ---------- Golem de Tomos (livros em todos os ângulos) ----------

    /** Metade de um livro aberto: as páginas (com linhas de texto) em cima, a capa embaixo. */
    static Painter openHalf(int cover)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.TOP)
            {
                if (x == 0 || x == w - 1 || y == 0 || y == h - 1) return noise(PAGE_SHADE, 3);
                return y % 2 == 0 && x > 1 && x < w - 2 && (x * 3 + y) % 7 != 0 ? noise(0x5A4A6A, 4) : noise(PAGE, 3);
            }
            if (f == Face.BOTTOM) return noise(cover, 6);
            return noise(PAGE_SHADE, 3);
        };
    }

    /** Folha solta: papel com linhas de texto. */
    static Painter sheet()
    {
        return (f, x, y, w, h) -> y % 2 == 1 && x > 0 && x < w - 1 ? noise(0x6A5A7A, 4) : noise(PAGE, 3);
    }

    static Model tomeGolem()
    {
        Model m = new Model("tome_golem", "TomeGolem", 256, 256);
        // Pernas: pilhas de livros tortas.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String p = side == 0 ? "rl" : "ll";
            Part leg = m.part(side == 0 ? "right_leg" : "left_leg", null, 3.4f * sx, 12, 0);
            leg.box(-2.5f, 0, -2.5f, 5, 3, 5, book(COVERS[side * 3]));
            m.part(p + "_b1", leg, 0, 3, 0, 0, -0.18f * sx, 0.04f * sx).box(-3, 0, -3, 6, 3, 6, book(COVERS[1 + side]));
            m.part(p + "_b2", leg, 0.3f * sx, 6, 0, 0, 0.28f * sx, 0).box(-2.5f, 0, -2.5f, 5, 2, 5, book(COVERS[3 + side]));
            m.part(p + "_b3", leg, 0, 8, 0, 0, -0.12f * sx, 0).box(-3, 0, -3, 6, 2, 6, book(COVERS[5 - side]));
            m.part(p + "_foot", leg, 0, 10, -0.5f, 0, 0.08f * sx, 0).box(-3.5f, 0, -4.5f, 7, 2, 9, book(COVERS[4 - side]));
            m.part(p + "_flap", leg, 2.6f * sx, 4, 0, 0, 0, 0.45f * sx).box(sx > 0 ? 0 : -4, 0, -2.5f, 4, 1, 5, openHalf(COVERS[2 + side]));
        }
        Part body = m.part("body", null, 0, 12, 0);
        m.part("hips", body, 0, 0, 0, 0, 0.1f, 0).box(-5, -3, -3.5f, 10, 3, 7, book(COVERS[3]));
        m.part("waist", body, 0, -3, 0, 0, -0.12f, -0.04f).box(-5.5f, -3, -4, 11, 3, 8, book(COVERS[2]));
        m.part("chest", body, 0, -6, 0.3f, 0, 0.06f, 0.03f).box(-6.5f, -5, -4.5f, 13, 5, 9, book(COVERS[0]));
        m.part("shoulders", body, 0, -11, 0, 0, -0.08f, 0).box(-7, -4, -4, 14, 4, 8, book(COVERS[4]));
        // Livros espetados para fora e em pé nos ombros.
        m.part("jut0", body, -5, -7, -4, 0.4f, 0.6f, 0.2f).box(-1.5f, -1, -4, 3, 2, 5, book(COVERS[5]));
        m.part("jut1", body, 5.5f, -9, 2, -0.3f, -0.5f, -0.4f).box(-1.5f, -1, -1, 4, 2, 5, book(COVERS[1]));
        m.part("jut2", body, -3, -13, 3.5f, -0.6f, 0.3f, 0.2f).box(-2, -1, 0, 4, 2, 5, book(COVERS[3]));
        m.part("jut3", body, 4, -2, -3.5f, 0.2f, -0.4f, 0.3f).box(-1.5f, -1, -4, 3, 2, 4, book(COVERS[0]));
        m.part("stand_l", body, 5, -15, 1, 0, 0.3f, 0.25f).box(-1, -6, -2, 2, 6, 4, book(COVERS[2]));
        m.part("stand_r", body, -4.5f, -15, -1, 0.15f, -0.2f, -0.3f).box(-1, -5, -2, 2, 5, 4, book(COVERS[5]));
        // Páginas soltas presas no peito e nas costas.
        m.part("sheet0", body, 2, -5, -4.8f, 0.3f, 0.2f, 0.5f).box(0, 0, 0, 3, 4, 0, sheet());
        m.part("sheet1", body, -4, -9, 4.6f, -0.4f, 0, -0.4f).box(0, 0, 0, 3, 4, 0, sheet());
        m.part("sheet2", body, 6, -12, -2, 0.2f, 1.2f, 0.6f).box(0, 0, 0, 3, 3, 0, sheet());
        // Pergaminho pendurado na frente.
        Part scroll = m.part("scroll", body, 1.5f, -3, -4.5f);
        scroll.box(-1.5f, 0, -1, 3, 1, 1, (f, x, y, w, h) -> noise(0x9A7A4A, 5));
        scroll.box(-1.5f, 1, -0.5f, 3, 11, 0, (f, x, y, w, h) -> y % 2 == 1 && x != 1 ? noise(0x8A7A5A, 4) : noise(PAGE, 4));
        scroll.box(-2, 12, -1, 4, 1, 1, (f, x, y, w, h) -> noise(0x9A7A4A, 5));

        // Cabeça: base escura com olhos roxos e um livro aberto em cima, com fita de marcador.
        Part head = m.part("head", body, 0, -15, 0);
        head.box(-3.5f, -3, -3, 7, 3, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 1 && (x == 1 || x == 2 || x == 4 || x == 5)) return glow(x == 1 || x == 5 ? 0xC060FF : 0xFFD8FF);
            return noise(0x1A1420, 3);
        });
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            Part half = m.part(side == 0 ? "page_right" : "page_left", head, 0, -3, 0, 0, 0, -0.45f * sx);
            half.box(sx > 0 ? 0 : -6, -1, -4, 6, 1, 8, book(COVERS[5]));
            half.box(sx > 0 ? 0 : -5.5f, -2, -3.5f, 6, 1, 7, openHalf(COVERS[5]));
            if (side == 1)
                m.part("ribbon", half, 3, -1, -4, 0.3f, 0, 0).box(0, 0, 0, 1, 7, 0, (f, x, y, w, h) -> y == h - 1 ? CLEAR : noise(0xA82A2A, 4));
        }

        // Braços: livros tortos empilhados, com um livro grosso de mão soltando páginas.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String p = side == 0 ? "ra" : "la";
            Part arm = m.part(side == 0 ? "right_arm" : "left_arm", body, 8.5f * sx, -13, 0);
            arm.box(-3.5f, -2.5f, -3.5f, 7, 4, 7, book(COVERS[side == 0 ? 1 : 3]));            // ombreira
            m.part(p + "_b1", arm, 0, 1.5f, 0, 0, 0.22f * sx, 0.05f * sx).box(-2.5f, 0, -2.5f, 5, 4, 5, book(COVERS[side == 0 ? 5 : 2]));
            m.part(p + "_b2", arm, 0, 5.5f, 0, 0, -0.3f * sx, 0).box(-2.5f, 0, -3, 5, 3, 6, book(COVERS[side == 0 ? 0 : 4]));
            Part hand = m.part(p + "_hand", arm, 0, 8.5f, 0, 0, 0.15f * sx, 0);
            hand.box(-3, 0, -3.5f, 6, 3, 7, book(COVERS[side == 0 ? 2 : 1]));
            m.part(p + "_sheet0", hand, -1, 3, -2, 0.3f, 0, 0.3f).box(0, 0, 0, 3, 4, 0, sheet());
            m.part(p + "_sheet1", hand, 0.5f, 3, 0, -0.2f, 0.4f, -0.2f).box(0, 0, 0, 3, 4, 0, sheet());
            m.part(p + "_sheet2", hand, -0.5f, 3, 2, -0.4f, -0.3f, 0.1f).box(0, 0, 0, 3, 3, 0, sheet());
        }

        // Livros abertos voando em volta (batem as capas como asas).
        for (int i = 0; i < 4; i++)
        {
            Part orbit = m.part("orbit" + i, body, 0, -8, 0);
            int cover = COVERS[(i * 2 + 1) % COVERS.length];
            m.part("orbit" + i + "_a", orbit, 0, 0, 0, 0, 0, -0.5f).box(0, -0.5f, -2, 4, 1, 4, openHalf(cover));
            m.part("orbit" + i + "_b", orbit, 0, 0, 0, 0, 0, 0.5f).box(-4, -0.5f, -2, 4, 1, 4, openHalf(cover));
        }
        return m;
    }

    // ---------- Gato Geada (siamês gelado) ----------

    static final int CAT_CREAM = 0xF2EAD8, CAT_POINT = 0x4A5A72, CAT_POINT_DARK = 0x34405A;

    static Model frostCat()
    {
        Model m = new Model("frost_cat", "FrostCat", 128, 64);
        Painter cream = (f, x, y, w, h) -> noise(f == Face.TOP ? shade(CAT_CREAM, -10) : CAT_CREAM, 3);
        Painter point = (f, x, y, w, h) -> noise((x + y) % 3 == 0 ? CAT_POINT_DARK : CAT_POINT, 4);
        Painter ice = (f, x, y, w, h) -> glow(y == 0 || x == 0 ? 0xEAFBFF : ICE_GLOW);
        // Corpo esguio, com uma sombra gelada no lombo e o peito fofo.
        Part body = m.part("body", null, 0, 13, 0);
        body.box(-2.5f, -2.5f, -6, 5, 5, 12, (f, x, y, w, h) -> {
            if (f == Face.TOP && (y > h / 2)) return noise(0xD4D8DC, 4);                     // lombo acinzentado
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == 0) return noise(0xDCDDE0, 3);
            return cream.paint(f, x, y, w, h);
        });
        body.box(-3, -2, -7.5f, 6, 5, 3, (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0xFAF6EE : CAT_CREAM, 3)); // peito fofo
        Part neck = m.part("neck", body, 0, -2, -6, -0.5f, 0, 0);
        neck.box(-1.5f, -3, -2, 3, 4, 3, cream);
        // Cabeça pequena com a máscara, olhos azuis e orelhas grandes.
        Part head = m.part("head", neck, 0, -3, -1, 0.5f, 0, 0);
        head.box(-2.5f, -4, -3.5f, 5, 4, 4, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 1 && (x == 1 || x == 3)) return glow(0x48C8FF);                      // olhos
                if (y >= 1 || x == 2) return point.paint(f, x, y, w, h);                      // máscara
            }
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y >= 2 && x < 2) return point.paint(f, x, y, w, h);
            return cream.paint(f, x, y, w, h);
        });
        head.box(-1.5f, -1.5f, -5, 3, 2, 2, (f, x, y, w, h) -> f == Face.FRONT && y == 0 && x == 1 ? 0x2A2A34 : point.paint(f, x, y, w, h)); // focinho
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            Part ear = m.part(side == 0 ? "right_ear" : "left_ear", head, 1.6f * sx, -4, -1.5f, 0, 0, 0.25f * sx);
            ear.box(-1, -3, -0.5f, 2, 3, 1, (f, x, y, w, h) -> f == Face.FRONT && y > 0 && x == (sx > 0 ? 0 : 1) ? noise(0xC8A8B4, 4) : point.paint(f, x, y, w, h));
            ear.box(-0.5f, -4, -0.5f, 1, 1, 1, ice);                                          // pontinha de gelo
        }
        // Pernas longas com "meias" escuras e patinhas geladas.
        String[] legs = {"front_right_leg", "front_left_leg", "back_right_leg", "back_left_leg"};
        for (int i = 0; i < 4; i++)
        {
            boolean back = i >= 2;
            Part leg = m.part(legs[i], null, i % 2 == 0 ? -1.6f : 1.6f, 15, back ? 4.5f : -4.5f);
            leg.box(-1, 0, -1, 2, 8, back ? 3 : 2, (f, x, y, w, h) -> y >= 3 ? point.paint(f, x, y, w, h) : cream.paint(f, x, y, w, h));
            leg.box(-1, 8, -1.5f, 2, 1, 3, (f, x, y, w, h) -> noise(f == Face.TOP ? CAT_POINT : 0x9FC8E8, 4)); // patinha gelada
        }
        // Rabo comprido e fino, escuro, com um cristal de gelo na ponta.
        Part tail = m.part("tail", body, 0, -1.5f, 6, 0.6f, 0, 0);
        tail.box(-1, -1, 0, 2, 2, 7, (f, x, y, w, h) -> (f == Face.FRONT || f == Face.BACK) ? point.paint(f, x, y, w, h)
                : (x > w / 2 ? point.paint(f, x, y, w, h) : cream.paint(f, x, y, w, h)));
        Part tip = m.part("tail_tip", tail, 0, 0, 7, -0.7f, 0, 0);
        tip.box(-1, -1, 0, 2, 2, 6, point);
        tip.box(-1, -1, 6, 2, 2, 2, ice);
        return m;
    }

    // ---------- Bardo Trovejante (dracônico) ----------

    static final int DRAKE = 0x2A2C34, DRAKE_LIGHT = 0x3C404C, DRAKE_BELLY = 0x55504E, HORN = 0xD8CCB0,
            LEATHER = 0x3A2418, STUD = 0xB8BCC4, RED_CLOTH = 0x8A1E22, BANDAGE = 0xD8D0C0;

    static Painter scales(int base)
    {
        return (f, x, y, w, h) -> {
            if ((x * 7 + y * 13) % 53 == 0) return glow(0xFFE040);                            // veias de faísca
            return noise(((x + (y % 2)) % 2 == 0) ? base : shade(base, 12), 4);
        };
    }

    static Model thunderBard()
    {
        Model m = new Model("thunder_bard", "ThunderBard", 256, 256);
        Painter leather = (f, x, y, w, h) -> (x + y) % 4 == 0 && f != Face.BOTTOM ? noise(STUD, 4) : noise(LEATHER, 5);
        Painter bandage = (f, x, y, w, h) -> noise(y % 2 == 0 ? BANDAGE : shade(BANDAGE, -25), 3);
        Painter bone = (f, x, y, w, h) -> noise(y % 2 == 0 ? HORN : shade(HORN, -18), 4);
        Painter sparkTip = (f, x, y, w, h) -> glow(x == 0 ? 0xFFF6B0 : 0xFFE040);
        Painter cloth = (f, x, y, w, h) -> {
            if (f == Face.TOP || f == Face.BOTTOM) return CLEAR;
            if (y >= h - 2 && (x * 3 + y) % 3 != 0) return CLEAR;
            return noise(y % 4 == 0 ? shade(RED_CLOTH, -25) : RED_CLOTH, 5);
        };
        // Pernas de fera (dobradas para trás).
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "right" : "left";
            Part leg = m.part(s + "_leg", null, 2.8f * sx, 11, 0.5f);
            leg.box(-2, -1, -2.5f, 4, 7, 5, scales(DRAKE));
            leg.box(-2, 0, -2.5f, 4, 2, 5, 0.3f, leather);                                     // faixa de couro
            Part shin = m.part(s + "_shin", leg, 0, 6, 1.5f, 0.5f, 0, 0);
            shin.box(-1.5f, 0, -1.5f, 3, 6, 3, scales(DRAKE_LIGHT));
            Part foot = m.part(s + "_foot", shin, 0, 6, 0, -0.5f, 0, 0);
            foot.box(-2, 0, -4, 4, 2, 5, scales(DRAKE));
            foot.box(-2, 1, -5, 4, 1, 1, bone);                                                // garras
        }
        Part body = m.part("body", null, 0, 11, 0);
        body.box(-4, -4, -2.5f, 8, 4, 5, (f, x, y, w, h) -> {
            if (y == 1 && f != Face.TOP && f != Face.BOTTOM) return f == Face.FRONT && x >= 3 && x <= 4 ? noise(0xC8A040, 4) : noise(LEATHER, 4); // cinto e fivela
            return scales(DRAKE).paint(f, x, y, w, h);
        });
        body.box(-5, -13, -3, 10, 9, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x >= 2 && x <= 7) return noise(y % 2 == 0 ? DRAKE_BELLY : shade(DRAKE_BELLY, -12), 3); // placas da barriga
            return scales(DRAKE).paint(f, x, y, w, h);
        });
        m.part("strap", body, 0, -8, 0, 0, 0, 0.6f).box(-1, -7, -3.3f, 2, 14, 1, leather);     // alça do alaúde
        m.part("chain", body, -3, -2.5f, -2.8f, 0, 0, 0.25f).box(0, 0, -0.5f, 6, 1, 1, (f, x, y, w, h) -> noise(x % 2 == 0 ? 0x9A9EA8 : 0x5A5E68, 3));
        m.part("cloth_front", body, 0, 0, -2.6f).box(-3, 0, 0, 6, 8, 0, cloth);
        m.part("cloth_back", body, 0, 0, 2.6f).box(-3.5f, 0, 0, 7, 9, 0, cloth);
        for (int i = 0; i < 3; i++)                                                            // espinhos das costas
            m.part("spine" + i, body, 0, -12 + i * 3.5f, 3, -0.6f, 0, 0).box(-0.5f, -2.5f, 0, 1, 3, 1, bone);
        // Rabo grosso com espinhos.
        Part tail = m.part("tail", body, 0, -1, 2.5f, 0.9f, 0, 0);
        tail.box(-2, -2, 0, 4, 4, 8, scales(DRAKE));
        tail.box(-0.5f, -3, 2, 1, 1, 4, bone);
        Part tailTip = m.part("tail_tip", tail, 0, 0, 8, -0.4f, 0, 0);
        tailTip.box(-1.5f, -1.5f, 0, 3, 3, 7, scales(DRAKE_LIGHT));
        tailTip.box(-0.5f, -0.5f, 7, 1, 1, 3, sparkTip);
        // Cabeça de dragão: focinho, mandíbula com dentes, olhos de faísca e chifres curvados.
        Part head = m.part("head", body, 0, -13, -0.5f);
        head.box(-3.5f, -6, -4, 7, 6, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 5)) return glow(0xFFE040);        // olhos
            if (f == Face.FRONT && y == 1 && x >= 1 && x <= 5) return noise(0x1A1A20, 3);       // sobrancelha
            return scales(DRAKE).paint(f, x, y, w, h);
        });
        head.box(-2.5f, -4, -8, 5, 3, 4, (f, x, y, w, h) -> f == Face.FRONT && y == 0 && (x == 1 || x == 3) ? 0x101014 : scales(DRAKE_LIGHT).paint(f, x, y, w, h)); // focinho
        Part jaw = m.part("jaw", head, 0, -1, -1);
        jaw.box(-2.5f, 0, -7, 5, 2, 6, (f, x, y, w, h) -> f == Face.TOP ? (x % 2 == 0 && y < 2 ? noise(0xF0E8D8, 2) : 0x5A1E22) : scales(DRAKE).paint(f, x, y, w, h));
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "r" : "l";
            Part horn = m.part("horn_" + s, head, 3 * sx, -6, -1, -0.3f, 0, 0.55f * sx);
            horn.box(-1, -4, -1, 2, 4, 2, bone);
            Part mid = m.part("horn_" + s + "1", horn, 0, -4, 0, -0.7f, 0, -0.15f * sx);
            mid.box(-1, -4, -1, 2, 4, 2, bone);
            m.part("horn_" + s + "2", mid, 0, -4, 0, -0.7f, 0, 0).box(-0.5f, -3, -0.5f, 1, 3, 1, sparkTip);
            m.part("frill_" + s, head, 3.6f * sx, -3, 1, 0, 0.5f * sx, 0).box(-0.5f, -2, 0, 1, 4, 3, bone);
        }
        // Braços enormes: ombreira cravejada com espinho, braço de escamas, antebraço enfaixado.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "right" : "left";
            Part arm = m.part(s + "_arm", body, 6.5f * sx, -12, 0);
            arm.box(-3, -2.5f, -3.5f, 6, 4, 7, leather);                                        // ombreira
            m.part(s + "_pauldron_spike", arm, 1.5f * sx, -2.5f, 0, 0, 0, 0.5f * sx).box(-0.5f, -3, -0.5f, 1, 3, 1, (f, x, y, w, h) -> noise(STUD, 4));
            arm.box(-2, 1.5f, -2, 4, 6, 4, scales(DRAKE));
            Part fore = m.part(s + "_forearm", arm, 0, 7.5f, 0);
            fore.box(-2, 0, -2, 4, 6, 4, bandage);
            fore.box(-2, 1, -2, 4, 2, 4, 0.3f, leather);                                       // bracelete cravejado
            fore.box(-2, 6, -2, 4, 3, 4, (f, x, y, w, h) -> f == Face.BOTTOM ? noise(HORN, 4) : scales(DRAKE).paint(f, x, y, w, h)); // mão
        }
        // Alaúde-machado: lâminas de machado no corpo, braço comprido com cordas elétricas e ponta de lança.
        Part lute = m.part("lute", body, 0, -7, -4.5f, 0, 0, 0.75f);
        Painter metal = (f, x, y, w, h) -> noise((x + y) % 5 == 0 ? 0x6A6E78 : 0x3A3E48, 4);
        Painter blade = (f, x, y, w, h) -> {
            boolean edge = x == 0 || x == w - 1;
            if ((f == Face.FRONT || f == Face.BACK) && ((y < 2 && (x < 2 || x > w - 3)) || (y > h - 3 && (x < 2 || x > w - 3)))) return CLEAR; // cantos chanfrados
            return noise(edge ? 0xD8DCE4 : 0x8A90A0, 4);
        };
        lute.box(-3, -3, -1, 6, 6, 2, (f, x, y, w, h) -> f == Face.FRONT && x >= 2 && x <= 3 ? glow(0xFFE040) : metal.paint(f, x, y, w, h));
        lute.box(-8, -5, -0.5f, 5, 10, 1, blade);
        lute.box(3, -5, -0.5f, 5, 10, 1, blade);
        lute.box(-1, -17, -0.5f, 2, 14, 1, (f, x, y, w, h) -> f == Face.FRONT ? glow(x == 0 ? 0xFFF6B0 : 0xFFE040) : noise(0x2A1A10, 4));
        lute.box(-1.5f, -21, -1, 3, 4, 2, (f, x, y, w, h) -> y == 0 ? glow(0xFFE040) : noise(0xD8DCE4, 4));
        lute.box(-0.5f, 3, -1.5f, 1, 3, 1, (f, x, y, w, h) -> noise(0xD8DCE4, 4));             // espeto de baixo
        return m;
    }

    // =====================================================================
    // Colosso Musgoso (Terra, mini-chefe): colosso corcunda que anda apoiado nos punhos. Metade
    // rocha escura coberta de musgo, folhas, pedras e cipós; metade pedra clara de músculos
    // talhados. Um olho gigante brilhando cravado no ombro e pelagem de musgo escuro nas pernas.
    // =====================================================================

    static final int DARK_ROCK = 0x4A4E58, CMOSS = 0x5A8A3A, CMOSS_DARK = 0x3A5E2A, MARBLE = 0xD8D4C8, CFUR = 0x2E3A5A;

    static Painter mossyRock()
    {
        return (f, x, y, w, h) -> {
            int n = R.nextInt(100);
            if (f == Face.TOP && n < 75 || n < 18) return noise(n % 3 == 0 ? CMOSS_DARK : CMOSS, 7);   // manchas de musgo
            if (n > 92) return noise(shade(DARK_ROCK, -18), 4);                                     // rachaduras
            return noise(DARK_ROCK, 6);
        };
    }

    static Painter marble()
    {
        return (f, x, y, w, h) -> {
            if (R.nextInt(40) == 0) return noise(0xA8A498, 4);                                      // veios
            if (y % 5 == 0 && f != Face.TOP) return noise(shade(MARBLE, -22), 3);              // sulcos dos músculos
            return noise(MARBLE, 5);
        };
    }

    static Painter colossusLeaves()
    {
        return (f, x, y, w, h) -> {
            if ((x == 0 || x == w - 1) && (y == 0 || y == h - 1)) return CLEAR;
            if ((x * 5 + y * 3) % 7 == 0) return CLEAR;
            return noise((x + y) % 3 == 0 ? 0x7AB84A : CMOSS, 6);
        };
    }

    static Model mossColossus()
    {
        Model m = new Model("moss_colossus", "MossColossus", 256, 256);
        Painter fur = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0x22283A, 3);
            if (y >= h - 2 && (x * 3 + y) % 3 == 0) return noise(0x1E2434, 3);
            return noise((x + y * 2) % 4 == 0 ? 0x3A4A6E : CFUR, 5);
        };
        // Pernas curtas e grossas, com pelagem de musgo escuro.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            Part leg = m.part(side == 0 ? "right_leg" : "left_leg", null, 5 * sx, 13, 5);
            leg.box(-3.5f, 0, -3.5f, 7, 6, 7, side == 0 ? mossyRock() : marble());
            leg.box(-4, 6, -4, 8, 5, 8, fur);
            leg.box(-4, 10, -5, 8, 1, 2, (f, x, y, w, h) -> noise(MARBLE, 4));                 // dedões
        }
        // Tronco corcunda: metade rocha com musgo, metade mármore.
        Part body = m.part("body", null, 0, 10, 3, 0.35f, 0, 0);
        body.box(-9, -16, -7, 9, 16, 14, mossyRock());
        body.box(0, -16, -7, 9, 16, 14, marble());
        body.box(-7, 0, -4, 14, 4, 9, (f, x, y, w, h) -> x < w / 2 ? mossyRock().paint(f, x, y, w, h) : marble().paint(f, x, y, w, h));
        body.box(-9.5f, -17.5f, -6, 10, 3, 12, (f, x, y, w, h) -> noise((x + y) % 3 == 0 ? CMOSS_DARK : CMOSS, 7)); // manto de musgo
        // O olho gigante no ombro, numa moldura de pedra.
        Part eye = m.part("eye", body, -4.5f, -10, -7);
        eye.box(-3.5f, -3.5f, -1.5f, 7, 7, 2, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return noise(0xE8E0D0, 3);
            float dx = x - 3, dy = y - 3;
            double r = Math.sqrt(dx * dx + dy * dy);
            if (r < 0.8) return 0x0A1418;                                                       // pupila
            if (r < 2.3) return glow(r < 1.6 ? 0x40E0C0 : 0x1E8A7A);                           // íris
            if ((x + y) % 4 == 0) return noise(0xC86A6A, 4);                                    // veias
            return noise(0xF2ECE0, 3);
        });
        Painter lid = (f, x, y, w, h) -> noise(DARK_ROCK, 6);
        eye.box(-4.5f, -4.5f, -1, 9, 1, 2, lid);
        eye.box(-4.5f, 3.5f, -1, 9, 1, 2, lid);
        eye.box(-4.5f, -3.5f, -1, 1, 7, 2, lid);
        eye.box(3.5f, -3.5f, -1, 1, 7, 2, lid);
        // Pedras, folhas e cipós no lado de rocha.
        m.part("rock0", body, -7, -17, 2, 0.3f, 0.4f, -0.2f).box(-2.5f, -3, -2.5f, 5, 4, 5, mossyRock());
        m.part("rock1", body, -3, -16, 5, -0.2f, 0.8f, 0.1f).box(-2, -2, -2, 4, 3, 4, mossyRock());
        m.part("rock2", body, -9, -8, 4, 0.1f, 0.3f, 0.4f).box(-2, -2, -2, 3, 4, 4, mossyRock());
        for (int i = 0; i < 5; i++)
        {
            float lx = -8 + i * 2.6f, lz = -3 + (i % 3) * 3;
            m.part("leaf" + i + "a", body, lx, -17.5f, lz, 0, 0.78f, 0).box(-2.5f, -4, 0, 5, 4, 0, colossusLeaves());
            m.part("leaf" + i + "b", body, lx, -17.5f, lz, 0, -0.78f, 0).box(-2.5f, -4, 0, 5, 4, 0, colossusLeaves());
        }
        Painter vine = (f, x, y, w, h) -> (y % 3 == 2 && x == 0) ? noise(0x7AB84A, 5) : (y == h - 1 && (x == 1) ? CLEAR : noise(CMOSS_DARK, 6));
        for (int i = 0; i < 3; i++)
            m.part("vine" + i, body, -8 + i * 3, -2 + i, -7.2f).box(-1, 0, 0, 2, 7 + i * 2, 0, vine);
        // Braços de apoiar no chão: o direito de rocha e musgo, o esquerdo de mármore musculoso.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "right" : "left";
            Painter mat = side == 0 ? mossyRock() : marble();
            Part arm = m.part(s + "_arm", null, 11.5f * sx, 0, -3);
            arm.box(-4, -2, -4, 8, 12, 8, mat);
            Part fore = m.part(s + "_forearm", arm, 0, 10, 0);
            fore.box(-4.5f, 0, -4.5f, 9, 10, 9, mat);
            fore.box(-5, 10, -5.5f, 10, 4, 10, side == 0 ? mossyRock() : (f, x, y, w, h) -> f == Face.FRONT && x % 3 == 2 ? noise(0xA8A498, 3) : marble().paint(f, x, y, w, h));
            if (side == 0)
                m.part(s + "_moss", fore, -4.6f, 2, 0, 0, 1.57f, 0).box(-3, 0, 0, 6, 7, 0, colossusLeaves());
        }
        // Pedra segurada para arremessar (só aparece na hora).
        m.part("held_rock", m.parts.stream().filter(p -> p.name.equals("left_forearm")).findFirst().orElseThrow(), 0, 7, -9)
                .box(-4, -1, -4, 8, 7, 8, mossyRock());
        return m;
    }

    // =====================================================================
    // Patrono do Fogo: criatura símia agachada, de chifres de carneiro em espiral dos dois lados
    // da cabeça, topete e barba fofos, um grande peitoral de pelo em "V", braços longos com mãos de
    // dedos compridos e garras apoiadas no chão, pés grandes e um rabo longo e fino que sobe em "S"
    // e termina num tufo. Pelagem vermelho-alaranjada, pelo da juba cor de brasa, rosto e mãos cor
    // de pele, chifres dourados escurecendo até a ponta e o tufo do rabo em chama viva.
    // =====================================================================

    static final int PF_FUR = 0xC2481E, PF_FUR_D = 0x8A2C12, PF_FUR_L = 0xE0682A;
    static final int PF_MANE = 0xF2A03A, PF_MANE_L = 0xFFD070, PF_MANE_D = 0xC8641E;
    static final int PF_SKIN = 0xF0C29A, PF_SKIN_D = 0xCC8E66, PF_CLAW = 0x2A1A14;

    /** Pelagem (recolorível, canal 1): fios verticais aleatórios, mais escura embaixo. */
    static Painter pfFur()
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return tint1(noise(PF_FUR_D, 4));
            int base = f == Face.TOP ? PF_FUR_L : mix(PF_FUR, shade(PF_FUR, -20), (double) y / Math.max(1, h));
            int n = R.nextInt(100);
            if (n < 9) return tint1(noise(PF_FUR_D, 5));
            if (n > 95) return tint1(noise(PF_FUR_L, 5));
            return tint1(noise(base, 4));
        };
    }

    /** Pelo da juba (recolorível, canal 2): claro em cima e cor de brasa embaixo, com franja recortada. */
    static Painter pfMane(boolean fringe)
    {
        return (f, x, y, w, h) -> {
            if (fringe && f != Face.TOP && f != Face.BOTTOM && y == h - 1 && x % 2 == 1) return CLEAR;
            int base = f == Face.TOP ? PF_MANE_L : mix(PF_MANE_L, PF_MANE_D, (double) y / Math.max(1, h - 1));
            int n = R.nextInt(100);
            if (n < 8) return tint2(noise(PF_MANE_D, 5));
            if (n > 94) return tint2(noise(0xFFF0B0, 4));
            return tint2(noise(base, 4));
        };
    }

    static Painter pfSkin()
    {
        return (f, x, y, w, h) -> noise(f == Face.BOTTOM ? PF_SKIN_D : PF_SKIN, 4);
    }

    static Model firePatron()
    {
        Model m = new Model("fire_patron", "FirePatron", 128, 128);

        // Pernas curtas e grossas, dobradas, com pés grandes de dedos longos.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "right" : "left";
            Part leg = m.part(s + "_leg", null, 4f * sx, 13.8f, 5, -0.35f, 0, 0);
            leg.box(-2.5f, -1, -2.5f, 5, 7, 5, pfFur());
            Part shin = m.part(s + "_shin", leg, 0, 5.5f, 0, 0.35f, 0, 0);
            shin.box(-2, 0, -2, 4, 4, 4, pfFur());
            shin.box(-2.5f, 1, -2.5f, 5, 2, 5, pfMane(true));                                  // pelo do tornozelo
            shin.box(-2.5f, 4, -4.5f, 5, 1, 6, pfSkin());                                      // sola
            for (int t = 0; t < 3; t++)
                shin.box(-2.2f + t * 1.7f, 4, -7, 1, 1, 3, (f, x, y, w, h) -> f == Face.FRONT ? PF_CLAW : noise(PF_SKIN, 4));
        }

        // Tronco de gorila, inclinado para a frente: costas largas e corcunda, peito de pelo em "V".
        Part body = m.part("body", null, 0, 13, 5, 1.05f, 0, 0);
        body.box(-5, -12, -4, 10, 12, 8, pfFur());
        body.box(-6.5f, -15, -4.5f, 13, 6, 10, pfFur());                                       // ombros e corcunda
        body.box(-4.5f, -1, -3.5f, 9, 3, 7, pfFur());                                          // quadril
        body.box(-7, -15.5f, -5, 14, 3, 6, pfMane(true));                                      // gola de pelo
        body.box(-4.5f, -14, -5.5f, 9, 5, 1, pfMane(true));                                    // peitoral em "V"
        body.box(-3.5f, -9, -5.5f, 7, 3, 1, pfMane(true));
        body.box(-2.5f, -6, -5.3f, 5, 2, 1, pfMane(true));
        body.box(-1, -4, -5.1f, 2, 2, 1, pfMane(true));

        // Rabo longo e fino que sobe em "S" e termina num tufo em chamas.
        float[] bend = {-0.3f, 0.5f, 0.5f, 0.45f, 0.4f, 0.35f};
        int[] len = {4, 5, 5, 5, 4, 4};
        Part parent = null;
        for (int i = 0; i < bend.length; i++)
        {
            Part t = m.part("tail" + i, parent, 0, parent == null ? 12 : 0, parent == null ? 8 : len[i - 1], bend[i], i == 0 ? 0.3f : 0, 0);
            t.box(-1, -1, 0, 2, 2, len[i], pfFur());
            parent = t;
        }
        Part tuft = m.part("tail_tip", parent, 0, 0, 4, 0.5f, 0, 0);
        tuft.box(-1.5f, -1.5f, 0, 3, 3, 3, pfMane(false));
        tuft.box(-1, -1, 2.5f, 2, 2, 3, (f, x, y, w, h) -> glow((x + y) % 2 == 0 ? 0xFFB030 : 0xFF6A10));
        tuft.box(-0.5f, -2.5f, 3.5f, 1, 1, 2, (f, x, y, w, h) -> glow(0xFFE070));

        // Braços enormes de gorila, apoiados nos nós dos dedos.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "right" : "left";
            Part arm = m.part(s + "_arm", null, 7.5f * sx, 7, -6, 0, 0, -0.1f * sx);
            arm.box(-2.5f, -2, -2.5f, 5, 10, 5, pfFur());
            arm.box(-3.5f, -3, -3, 7, 5, 6, pfMane(true));                                      // ombro
            Part fore = m.part(s + "_forearm", arm, 0, 8, 0);
            fore.box(-2.5f, 0, -2.5f, 5, 8, 5, pfFur());
            fore.box(-2, 0.5f, 2, 4, 3, 1, pfMane(true));                                       // tufo do cotovelo
            fore.box(-3, 4, -3, 6, 3, 6, pfMane(true));                                         // punho fofo
            Part hand = m.part(s + "_hand", fore, 0, 7f, 0);
            hand.box(-2.5f, 0, -3, 5, 2, 5, pfSkin());                                          // punho fechado
            for (int t = 0; t < 4; t++)
                hand.box(-2.4f + t * 1.35f, 0.5f, -4, 1, 1, 1, (f, x, y, w, h) -> PF_CLAW);     // nós dos dedos e garras
            hand.box(sx > 0 ? 1.5f : -2.5f, 0, -3.8f, 1, 1, 1, (f, x, y, w, h) -> noise(PF_SKIN_D, 4)); // polegar
        }

        // Cabeça de macaco, baixa à frente dos ombros: topete, rosto claro, olhos grandes, barba.
        Part head = m.part("head", null, 0, 8, -9);
        head.box(-4.5f, -8, -4, 9, 8, 8, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return pfFur().paint(f, x, y, w, h);
            if (y <= 1) return pfMane(false).paint(f, x, y, w, h);                              // franja
            boolean eyeCol = x == 1 || x == 2 || x == 6 || x == 7;
            if (y == 2 && eyeCol) return noise(PF_FUR_D, 3);                                    // sobrancelha
            if ((y == 3 || y == 4) && eyeCol)
            {
                boolean inner = x == 2 || x == 6;
                if (y == 3) return inner ? 0x2A1208 : glow(0xFFB020);                          // pupila e íris
                return glow(inner ? 0xFFC830 : 0xFFF0C0);
            }
            if (x == 0 || x == 8) return pfFur().paint(f, x, y, w, h);
            return noise(PF_SKIN, 3);
        });
        head.box(-2.5f, -3.5f, -5.5f, 5, 3, 2, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 0 && x == 2) return 0x5A2A1A;                           // nariz
            if (f == Face.FRONT && y == 2 && x >= 1 && x <= 3) return 0x8A4A36;               // boca
            return noise(PF_SKIN, 3);
        });
        head.box(-2.5f, -11, -2.5f, 5, 3, 5, pfMane(false));                                    // topete
        head.box(-1.5f, -12, -1.5f, 3, 1, 3, pfMane(false));
        head.box(-0.5f, -13, -0.5f, 1, 1, 2, pfMane(false));
        head.box(-3.5f, -0.5f, -4.5f, 7, 2, 3, pfMane(true));                                   // barba
        head.box(-2, 1, -4, 4, 2, 2, pfMane(true));
        head.box(-5.5f, -4.5f, -2.5f, 1, 4, 4, pfMane(true));                                   // costeletas
        head.box(4.5f, -4.5f, -2.5f, 1, 4, 4, pfMane(true));
        head.box(-7, -5.5f, 1, 2, 2, 1, (f, x, y, w, h) -> noise(f == Face.FRONT ? PF_SKIN_D : PF_FUR, 4)); // orelhas
        head.box(5, -5.5f, 1, 2, 2, 1, (f, x, y, w, h) -> noise(f == Face.FRONT ? PF_SKIN_D : PF_FUR, 4));

        // Chifres de carneiro: espiral longa dos dois lados da cabeça, vista de frente, com anéis.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "horn_r" : "horn_l";
            for (int k = 0; k < 11; k++)
            {
                double th = Math.toRadians(-60 + k * 38);
                double r = 4.6 - k * 0.3;
                float x = (float) (sx * (7.5 + r * Math.sin(th)));
                float y = (float) (-5.5 - r * Math.cos(th));
                float z = -0.5f + k * 0.3f;
                int size = k < 4 ? 3 : k < 9 ? 2 : 1;
                int base = mix(0xEAC878, 0x3A2A1E, Math.min(1.0, k / 10.0));
                m.part(s + k, head, x, y, z, 0, 0, (float) (sx * th)).box(-size / 2f, -size / 2f, -size / 2f, size, size, size + 1, 0.12f,
                        (f, px, py2, w, h) -> noise(px == 0 && f != Face.FRONT && f != Face.BACK ? shade(base, -40) : base, 4));
            }
        }
        return m;
    }

    // =====================================================================
    // Patrono da Água: criaturinha de corpo branco e fofo com manchas bege, que carrega uma grande
    // concha em espiral (azul-galáxia, com brilhos), cuja volta final se curva por cima da cabeça.
    // Olhos enormes com aro, orelhas longas em lâmina com listras onduladas caídas para os lados,
    // e tentáculos com ventosas espalhados embaixo, de pontas enroladas.
    // =====================================================================

    static final int WP_BODY = 0xF0ECE4, WP_SPOT = 0xD8C8A8, WP_SHELL = 0x1E5AB4, WP_SHELL_D = 0x123A7A, WP_SHELL_L = 0x3C8AE0;

    /** Corpo branco (recolorível, canal 1) com manchas bege redondas. */
    static Painter wpBody()
    {
        return (f, x, y, w, h) -> {
            int n = R.nextInt(100);
            boolean spot = ((x / 3) * 7 + (y / 3) * 5 + f.ordinal()) % 5 == 0 && (x % 3 != 2) && (y % 3 != 2);
            if (spot) return tint1(noise(WP_SPOT, 4));
            return tint1(noise(n < 6 ? shade(WP_BODY, -14) : WP_BODY, 3));
        };
    }

    /** Franja fofa: igual ao corpo, com a borda de baixo recortada. */
    static Painter wpFringe()
    {
        return (f, x, y, w, h) -> {
            if (f != Face.TOP && f != Face.BOTTOM && y == h - 1 && x % 2 == 0) return CLEAR;
            return tint1(noise(R.nextInt(5) == 0 ? shade(WP_BODY, -10) : WP_BODY, 3));
        };
    }

    /** Concha azul-galáxia (recolorível, canal 2): manchas claras e escuras, brilhos e uma espiral nas laterais. */
    static Painter wpShell(boolean spiral)
    {
        return (f, x, y, w, h) -> {
            if (spiral && (f == Face.SIDE_A || f == Face.SIDE_B))
            {
                double cx = w * 0.55, cy = h * 0.55, dx = x + 0.5 - cx, dy = y + 0.5 - cy;
                double r = Math.hypot(dx, dy), a = Math.atan2(dy, dx) + Math.PI;
                double turn = (r - a * 1.1) % 3.4;
                if (turn < 0) turn += 3.4;
                if (turn < 0.9 && r < Math.min(w, h) * 0.5) return tint2(noise(0x0E2A5A, 3));
            }
            int n = R.nextInt(1000);
            if (n < 14) return glow(n < 7 ? 0xC0F4FF : 0x5AF0D8);                               // estrelinhas
            int band = ((x + y * 2 + f.ordinal() * 3) / 4) % 3;
            int base = band == 0 ? WP_SHELL_D : band == 1 ? WP_SHELL : WP_SHELL_L;
            return tint2(noise(mix(base, WP_SHELL, 0.4), 6));
        };
    }

    static Model waterPatron()
    {
        Model m = new Model("water_patron", "WaterPatron", 128, 128);

        // Base do corpo, fofa, com franja.
        Part body = m.part("body", null, 0, 24, 0);
        body.box(-5, -6, -8, 10, 6, 15, wpBody());
        body.box(-6, -2.5f, -9, 12, 2, 17, wpFringe());

        // A concha em espiral, por cima e para trás, com a volta final sobre a cabeça.
        Part shell = m.part("shell", body, 0, -6, 1);
        shell.box(-5, -12, -6.5f, 10, 12, 14, wpShell(true));
        shell.box(-4.5f, -14, -5, 9, 2, 11, wpShell(false));
        shell.box(-4.5f, -10.5f, 7.5f, 9, 9, 2, wpShell(false));
        shell.box(-4, -12.5f, -11, 8, 3, 5, wpShell(false));                                   // volta sobre a cabeça
        shell.box(-3.5f, -10.5f, -12, 7, 2, 2, wpShell(false));

        // Cabeça na frente, saindo de baixo da concha: olhos enormes com aro, focinho miúdo.
        Part head = m.part("head", null, 0, 19.5f, -8.5f);
        head.box(-5, -6, -5, 10, 7, 7, wpBody());
        head.box(-1, -1.5f, -5.6f, 2, 1, 1, (f, x, y, w, h) -> noise(0xC89A88, 3));           // focinho
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            Part eye = m.part(side == 0 ? "eye_r" : "eye_l", head, 3.2f * sx, -3, -4.6f, 0, 0.35f * -sx, 0);
            eye.box(-3, -3, -0.8f, 6, 6, 1, (f, x, y, w, h) -> {
                boolean corner = (x == 0 || x == w - 1) && (y == 0 || y == h - 1);
                return corner ? tint1(noise(WP_BODY, 3)) : noise(0x9AAAB8, 4);                // aro redondo
            });
            eye.box(-2.5f, -2.5f, -1.3f, 5, 5, 1, (f, x, y, w, h) -> {
                if (f != Face.FRONT) return 0x22323E;
                boolean corner = (x == 0 || x == w - 1) && (y == 0 || y == h - 1);
                if (corner) return noise(0x9AAAB8, 4);
                if ((x == 1 || x == 2) && y == 1 || x == 1 && y == 2) return glow(0xFFFFFF);   // brilho grande
                if (y == 3 && x >= 2) return glow(0x3AB8D0);                                    // reflexo azul
                return y <= 1 ? 0x1E3442 : 0x122028;
            });
        }
        // Orelhas longas em lâmina, com listras onduladas, caídas para a frente e para os lados.
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            Part ear = m.part(side == 0 ? "ear_r" : "ear_l", head, 4 * sx, -5.5f, -2, 0.25f, 0.35f * -sx, 2.05f * -sx);
            ear.box(-2.5f, 0, -0.5f, 5, 12, 1, (f, x, y, w, h) -> {
                if (y >= h - 2 && (x == 0 || x == w - 1)) return CLEAR;
                if (y == h - 1 && (x == 1 || x == w - 2)) return CLEAR;
                int wave = (int) Math.round(Math.sin(x * 1.3) * 1.0);
                if (((y + wave) % 4 == 1) && y > 1) return tint1(noise(0xC8B088, 4));            // listras onduladas
                return tint1(noise(WP_BODY, 3));
            });
        }

        // Na frente, nadadeiras de tartaruga: braço curto e uma pá larga e chata, varrida para trás,
        // com escamas em placas. Atrás, tentáculos de lula: de cada lado um longo, que termina numa
        // clava larga cheia de ventosas, e um braço mais curto.
        Painter flipper = (f, x, y, w, h) -> {
            boolean seam = (x + (y / 2) % 2) % 3 == 0 || y % 2 == 0 && f != Face.TOP && f != Face.BOTTOM;
            if (f == Face.BOTTOM) return noise(seam ? 0xC8B490 : 0xE6DCC8, 3);
            return tint1(noise(seam ? WP_SPOT : WP_BODY, 3));                                     // placas
        };
        Painter squid = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return (y % 2 == 0) ? noise(0xE0B8A8, 4) : noise(0xEAD6C4, 3);  // ventosas
            return tint1(noise((x + y) % 4 == 0 ? WP_SPOT : WP_BODY, 3));
        };
        Painter club = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return (x + y) % 2 == 0 ? noise(0xC88878, 4) : noise(0xF0D8C8, 3); // clava de ventosas
            return tint1(noise(y % 2 == 0 ? WP_SPOT : WP_BODY, 3));
        };
        for (int side = 0; side < 2; side++)
        {
            float sx = side == 0 ? -1 : 1;
            String s = side == 0 ? "r" : "l";
            float lo = side == 0 ? -1 : 0;                                                        // caixa crescendo para o lado de fora
            Part f0 = m.part("fl" + s + "0", null, 5 * sx, 21.5f, -5, 0, 0.55f * -sx, 0.1f * sx);
            f0.box(3 * lo, -1, -1.5f, 3, 2, 3, flipper);
            Part f1 = m.part("fl" + s + "1", f0, 3 * sx, 0, 0, 0, 0.15f * -sx, 0);
            f1.box(7 * lo, -0.5f, -1.5f, 7, 1, 5, flipper);
            Part f2 = m.part("fl" + s + "2", f1, 7 * sx, 0, 0.5f, 0, 0.3f * -sx, 0);
            f2.box(4 * lo, -0.5f, -0.5f, 4, 1, 3, flipper);

            // Tentáculo longo com clava.
            Part prev = m.part("tl" + s + "0", null, 2.5f * sx, 22.5f, 6.5f, 0.1f, 0.25f * sx, 0);
            prev.box(-1, -1, 0, 2, 2, 3, squid);
            for (int i = 1; i < 6; i++)
            {
                Part next = m.part("tl" + s + i, prev, 0, 0, i == 1 ? 3 : 3, 0.12f, 0, 0);
                if (i < 4)
                    next.box(-0.5f, -0.5f, 0, 1, 1, 3, 0.25f, squid);
                else if (i == 4)
                    next.box(-1.5f, -0.5f, 0, 3, 1, 3, club);
                else
                    next.box(-1, -0.5f, 0, 2, 1, 2, club);
                prev = next;
            }
            // Braço curto.
            prev = m.part("ta" + s + "0", null, 4 * sx, 22.5f, 4.5f, 0.15f, 0.9f * sx, 0);
            prev.box(-1, -1, 0, 2, 2, 3, squid);
            for (int i = 1; i < 4; i++)
            {
                Part next = m.part("ta" + s + i, prev, 0, 0, i == 1 ? 3 : 2.5f, 0.25f, 0, 0);
                if (i < 3)
                    next.box(-0.5f, -0.5f, 0, 1, 1, 3, 0.25f, squid);
                else
                    next.box(-0.5f, -0.5f, 0, 1, 1, 2, squid);
                prev = next;
            }
        }
        return m;
    }
}

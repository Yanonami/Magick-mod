import java.io.File;

/**
 * Os patronos da Natureza (Tsutamaru), da Luz (Lumiku) e do Ar (Fuuga): modelo 3D e pintura. Peças com os nomes que
 * PatronBeastModel espera (body, head, arm_r/l, forearm_r/l, leg_r/l, shin_r/l). tint1/tint2 marcam as partes
 * recoloríveis. Usa as ajudas de Mobs.java. Chão em y = 24, frente em -Z.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Mobs.java tools/NewPatrons.java
 *   java -cp build/tools NewPatrons src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias]
 */
public class NewPatrons extends Mobs
{
    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]);
        File preview = args.length > 2 ? new File(args[2]) : null;
        build(naturePatron(), textures, java, preview);
        build(lightPatron(), textures, java, preview);
        build(airPatron(), textures, java, preview);
    }

    // ---------------- Natureza: Tsutamaru, guardião da floresta ----------------

    static final int NP_FUR = 0x8A5A30, NP_CREAM = 0xE8D8B0, NP_MASK = 0x3A2A1E, NP_LEAF = 0x4AA83A, NP_WOOD = 0x6A4424;

    static Painter npFur()
    {
        return (f, x, y, w, h) -> tint1(noise((x * 3 + y) % 5 == 0 ? shade(NP_FUR, -18) : NP_FUR, 4));
    }

    static Painter npLeaf()
    {
        return (f, x, y, w, h) -> {
            if (f == Face.TOP && (x == w / 2 || Math.abs(x - w / 2) == Math.abs(y - h / 2) && y < h / 2)) return tint2(noise(shade(NP_LEAF, 30), 3));  // nervuras
            return tint2(noise((x + y) % 4 == 0 ? shade(NP_LEAF, -20) : NP_LEAF, 4));
        };
    }

    static Model naturePatron()
    {
        Model m = new Model("nature_patron", "NaturePatron", 128, 128);
        Painter fur = npFur(), leaf = npLeaf();
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-4, -6, -3, 8, 8, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && x > 1 && x < w - 2 && y > 1) return noise(NP_CREAM, 3);     // barriga
            return fur.paint(f, x, y, w, h);
        });
        body.box(-3.5f, 2, -2.5f, 7, 4, 5, fur);                                                // quadril
        body.box(-4.5f, -6.5f, -3.5f, 9, 3, 7, fringe(leaf));                                  // capa de folhas
        body.box(-4.5f, -0.5f, -3.5f, 9, 1, 7, solid(0x5A3A1A, 3));                            // cinto de cipó
        body.box(2.5f, 0, -4.5f, 2, 3, 2, (f, x, y, w, h) -> noise(y == 0 ? 0xC86A20 : 0xE08A34, 4));   // cabaça
        Part tail = m.part("tail", body, 0, 1, 3, 0.6f, 0, 0);
        tail.box(-2.5f, -2, 0, 5, 5, 8, (f, x, y, w, h) -> (y + x) % 3 == 0 ? tint1(noise(NP_MASK, 3)) : leaf.paint(f, x, y, w, h));

        Part head = m.part("head", null, 0, 6, 0);
        head.box(-4, -6, -3.5f, 8, 6, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if (y == 3 && (x == 1 || x == 6)) return glow(0xC8F060);                        // olhos
                if (y >= 2 && y <= 4 && (x <= 2 || x >= 5)) return noise(NP_MASK, 3);           // máscara
                if (y >= 4) return noise(NP_CREAM, 3);
            }
            return fur.paint(f, x, y, w, h);
        });
        head.box(-1.5f, -2.5f, -5, 3, 2, 2, (f, x, y, w, h) -> f == Face.FRONT && y == 0 && x == 1 ? 0x1A1410 : noise(NP_CREAM, 3));
        head.box(-4.5f, -8, -1, 2, 2, 1, fur);                                                  // orelhas
        head.box(2.5f, -8, -1, 2, 2, 1, fur);
        Part leafHat = m.part("leaf", head, 0, -6, 0, -0.15f, 0, 0.1f);
        leafHat.box(-6, -1, -6, 12, 1, 12, leaf);
        leafHat.box(-0.5f, -3, -0.5f, 1, 2, 1, solid(NP_WOOD, 3));                             // talo
        leafHat.box(3, -2, -3, 2, 1, 2, (f, x, y, w, h) -> glow(f == Face.TOP ? 0xFFF0F0 : 0xF0A0C8)); // florzinha

        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            String n = s == 0 ? "_r" : "_l";
            Part arm = m.part("arm" + n, null, 4.5f * sx, 7.5f, 0, 0, 0, -0.1f * sx);
            arm.box(-1.5f, -0.5f, -1.5f, 3, 5, 3, fur);
            Part fore = m.part("forearm" + n, arm, 0, 4.5f, 0, -0.4f, 0, 0);
            fore.box(-1.5f, 0, -1.5f, 3, 4, 3, (f, x, y, w, h) -> noise(y > 1 ? NP_MASK : NP_FUR, 3));
            if (s == 0)
            {
                Part staff = m.part("staff", fore, 0, 3, -0.5f, 0.4f, 0, 0);
                staff.box(-0.5f, -11, -0.5f, 1, 19, 1, (f, x, y, w, h) -> noise(y % 5 == 0 ? shade(NP_WOOD, -20) : NP_WOOD, 3));
                staff.box(-2, -14, -2, 4, 3, 4, (f, x, y, w, h) -> (x + y) % 3 == 0 ? glow(0xA8F060) : leaf.paint(f, x, y, w, h));
                staff.box(-1, -15, -1, 2, 1, 2, glowing(0xF0A0C8));
            }
        }
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            String n = s == 0 ? "_r" : "_l";
            Part leg = m.part("leg" + n, null, 2 * sx, 18, 0);
            leg.box(-1.5f, 0, -1.5f, 3, 3, 3, fur);
            m.part("shin" + n, leg, 0, 3, 0).box(-1.5f, 0, -2, 3, 3, 4, (f, x, y, w, h) -> noise(NP_MASK, 3));
        }
        return m;
    }

    // ---------------- Luz: Lumiku, a coruja do sol ----------------

    static final int LP_WHITE = 0xF4EEDC, LP_GOLD = 0xE0B050;

    static Painter lpFeather()
    {
        return (f, x, y, w, h) -> {
            int n = Math.floorMod(x * 2 + y * 3, 7);
            return tint1(noise(n == 0 ? shade(LP_WHITE, -22) : LP_WHITE, 3));
        };
    }

    static Painter lpGold()
    {
        return (f, x, y, w, h) -> tint2(noise((x + y) % 3 == 0 ? shade(LP_GOLD, 25) : LP_GOLD, 4));
    }

    static Model lightPatron()
    {
        Model m = new Model("light_patron", "LightPatron", 128, 128);
        Painter fe = lpFeather(), gold = lpGold();
        Part body = m.part("body", null, 0, 10, 0);
        body.box(-4, -5, -3.5f, 8, 9, 7, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y > 1 && (x + y * 2) % 5 == 0) return gold.paint(f, x, y, w, h);    // escamas douradas do peito
            return fe.paint(f, x, y, w, h);
        });
        body.box(-3.5f, 4, -3, 7, 4, 6, fringe(fe));
        Part tail = m.part("tail", body, 0, 4, 3, 0.4f, 0, 0);
        tail.box(-2.5f, 0, 0, 5, 1, 6, (f, x, y, w, h) -> y >= 4 || x == 0 && f == Face.TOP && y > 2 ? gold.paint(f, x, y, w, h) : fe.paint(f, x, y, w, h));

        Part head = m.part("head", null, 0, 5, 0);
        head.box(-4, -7, -4, 8, 7, 8, (f, x, y, w, h) -> {
            if (f == Face.FRONT)
            {
                if ((y == 3 || y == 4) && (x == 1 || x == 2 || x == 5 || x == 6)) return glow(x == 2 || x == 5 ? 0xFFF8C0 : 0xF0B830);
                if (y >= 1 && y <= 5) return noise(0xFFFBF0, 2);                                   // disco do rosto
            }
            return fe.paint(f, x, y, w, h);
        });
        head.box(-0.5f, -3, -4.5f, 1, 2, 1, gold);                                                 // bico
        head.box(-4, -9, -1, 2, 2, 2, gold);                                                        // tufos
        head.box(2, -9, -1, 2, 2, 2, gold);
        Part halo = m.part("halo", head, 0, -10, 1);
        for (int k = 0; k < 12; k++)
        {
            double a = k * Math.PI / 6;
            halo.box((float) (Math.cos(a) * 4.5) - 0.5f, -0.5f, (float) (Math.sin(a) * 4.5) - 0.5f, 1, 1, 1, glowing(k % 2 == 0 ? 0xFFF4B0 : 0xF0C040));
        }

        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            String n = s == 0 ? "_r" : "_l";
            Part wing = m.part("arm" + n, null, 4.5f * sx, 6, 0.5f, 0, 0, -0.08f * sx);
            wing.box(-0.75f, 0, -2.5f, 1, 8, 6, (f, x, y, w, h) -> y >= 6 ? gold.paint(f, x, y, w, h) : fe.paint(f, x, y, w, h));
            m.part("forearm" + n, wing, 0, 8, 0).box(-0.75f, 0, -2, 1, 5, 5, fringe((f, x, y, w, h) -> y >= 3 ? gold.paint(f, x, y, w, h) : fe.paint(f, x, y, w, h)));
        }
        // O espelho-sol nas garras, à frente.
        Part mirror = m.part("mirror", null, 0, 11, -5.5f);
        mirror.box(-3, -3, -0.5f, 6, 6, 1, (f, x, y, w, h) -> {
            if (f != Face.FRONT && f != Face.BACK) return noise(LP_GOLD, 3);
            double r = Math.hypot(x - 2.5, y - 2.5);
            return r > 2.3 ? noise(LP_GOLD, 4) : glow(r < 1.2 ? 0xFFFFF0 : 0xFFE070);
        });
        for (int k = 0; k < 8; k++)
        {
            double a = k * Math.PI / 4;
            mirror.box((float) (Math.cos(a) * 4) - 0.5f, (float) (Math.sin(a) * 4) - 0.5f, -0.5f, 1, 1, 1, glowing(0xFFE070));
        }
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            Part leg = m.part(s == 0 ? "leg_r" : "leg_l", null, 1.5f * sx, 18, 0);
            leg.box(-1, 0, -1, 2, 2, 2, fe);
            leg.box(-1.5f, 2, -2, 3, 1, 3, solid(LP_GOLD, 3));                                      // garras
        }
        return m;
    }

    // ---------------- Ar: Fuuga, a doninha do vendaval ----------------

    static final int AP_FUR = 0xF0E6D2, AP_SCARF = 0x3AA8C8;

    static Painter apFur()
    {
        return (f, x, y, w, h) -> tint1(noise((x + y * 2) % 7 == 0 ? shade(AP_FUR, -20) : AP_FUR, 3));
    }

    static Painter apScarf()
    {
        return (f, x, y, w, h) -> tint2(noise(y % 3 == 0 && f == Face.TOP ? shade(AP_SCARF, 25) : AP_SCARF, 4));
    }

    static Model airPatron()
    {
        Model m = new Model("air_patron", "AirPatron", 128, 128);
        Painter fur = apFur(), scarf = apScarf();
        Painter blade = (f, x, y, w, h) -> glow((x + y) % 3 == 0 ? 0xEFFFFF : 0x9AE8F8);
        Part body = m.part("body", null, 0, 13, 0);
        body.box(-2.5f, -6, -2, 5, 7, 4, (f, x, y, w, h) -> f == Face.FRONT && x > 0 && x < w - 1 ? noise(0xFFF8EC, 2) : fur.paint(f, x, y, w, h));
        body.box(-2.5f, 1, -2, 5, 3, 4, fur);
        body.box(-3, -6.5f, -2.5f, 6, 2, 5, scarf);                                               // gola do cachecol
        Part sc = m.part("scarf", body, 1, -6, 2, 0.3f, 0.2f, 0);
        sc.box(-1.5f, 0, 0, 3, 1, 7, fringe(scarf));
        m.part("scarf_tip", sc, 0, 0, 7).box(-1.5f, 0, 0, 3, 1, 6, fringe(scarf));
        Part tail = m.part("tail", body, 0, 1, 2, 0.9f, 0, 0);
        tail.box(-1.5f, -1.5f, 0, 3, 3, 9, (f, x, y, w, h) -> y >= 7 ? noise(0xFFFFFF, 2) : fur.paint(f, x, y, w, h));

        Part head = m.part("head", null, 0, 7, 0);
        head.box(-3, -5, -3, 6, 5, 6, (f, x, y, w, h) -> {
            if (f == Face.FRONT && y == 2 && (x == 1 || x == 4)) return glow(0x6AE8FF);
            if (f == Face.FRONT && y == 1 && (x == 0 || x == 5)) return noise(0x5A6A7A, 3);          // marquinhas de vento
            return fur.paint(f, x, y, w, h);
        });
        head.box(-1, -2, -4.5f, 2, 2, 2, (f, x, y, w, h) -> f == Face.FRONT && y == 0 ? 0x3A2A30 : noise(0xFFF8EC, 2));
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            m.part(s == 0 ? "ear_r" : "ear_l", head, 2 * sx, -5, 0, -0.2f, 0, 0.25f * sx)
                    .box(-1, -6, -0.5f, 2, 6, 1, (f, x, y, w, h) -> f == Face.FRONT && y > 0 && y < h - 1 ? noise(0xE8A8B8, 3) : fur.paint(f, x, y, w, h));
        }
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            String n = s == 0 ? "_r" : "_l";
            Part arm = m.part("arm" + n, null, 3.2f * sx, 7.5f, 0, 0, 0, -0.1f * sx);
            arm.box(-1, 0, -1, 2, 4, 2, fur);
            Part fore = m.part("forearm" + n, arm, 0, 4, 0, -0.5f, 0, 0);
            fore.box(-1, 0, -1, 2, 3, 2, fur);
            Part b = m.part("blade" + n, fore, 0, 2.5f, 0);
            b.box(-0.5f, -0.5f, -5, 1, 1, 6, blade);                                                // foice de vento
            b.box(-0.5f, -2, -5.5f, 1, 2, 1, blade);
            b.box(-0.5f, -3, -4.5f, 1, 1, 1, blade);
        }
        for (int s = 0; s < 2; s++)
        {
            float sx = s == 0 ? -1 : 1;
            String n = s == 0 ? "_r" : "_l";
            Part leg = m.part("leg" + n, null, 1.5f * sx, 17, 0.5f);
            leg.box(-1.5f, 0, -1.5f, 3, 4, 3, fur);
            m.part("shin" + n, leg, 0, 4, 0).box(-1, 0, -1.5f, 2, 3, 3, (f, x, y, w, h) -> y == 2 ? noise(0xC8C0B0, 3) : fur.paint(f, x, y, w, h));
        }
        return m;
    }
}

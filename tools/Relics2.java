import java.io.File;

/**
 * As relíquias da segunda leva: duas asas, duas manoplas e duas capas (partes do HumanoidModel; o jogo anima
 * wing_left/wing_right, cape/cape2/cape3 e flame0..flame9). Usa as ajudas de Conjurations, Weapons e Armors.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Weapons.java tools/Armors.java tools/Conjurations.java tools/Relics2.java
 *   java -cp build/tools Relics2 src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias] [rascunho]
 */
public class Relics2 extends Conjurations
{
    public static void main(String[] args) throws Exception
    {
        assets = new File(args[0]);
        java = new File(args[1]);
        preview = args.length > 2 ? new File(args[2]) : null;
        scratch = args.length > 3 ? new File(args[3]) : null;
        relic("ember_wings", "ArmorEmberWings", Relics2::emberWings);
        relic("storm_wings", "ArmorStormWings", Relics2::stormWings);
        relic("titan_gauntlets", "ArmorTitanGauntlets", Relics2::titanGauntlets);
        relic("frost_gauntlets", "ArmorFrostGauntlets", Relics2::frostGauntlets);
        relic("shadow_cape", "ArmorShadowCape", Relics2::shadowCape);
        relic("gale_cape", "ArmorGaleCape", Relics2::galeCape);
    }

    /** Caixa com tamanhos inteiros ou fracionados (os fracionados não aceitam inflate). */
    static void b(Part p, float x, float y, float z, float w, float h, float d, float inflate, Painter paint)
    {
        if (w == (int) w && h == (int) h && d == (int) d)
            p.box(x, y, z, (int) w, (int) h, (int) d, inflate, paint);
        else
            p.box(x, y, z, w, h, d, paint);
    }

    /** O arreio nas costas e no peito, com uma gema no meio. */
    static void harness(Part body, int strap, int gem)
    {
        b(body, -4, 0, -2, 8, 12, 4, 0.8f, (f, x, y, w, h) -> {
            if (f == Face.FRONT && Math.abs(2 * x - (w - 1)) + 2 * Math.abs(y - 4) <= 3) return glow(gem);
            boolean s = f == Face.FRONT || f == Face.BACK ? Math.abs(Math.abs(2 * x - (w - 1)) / 2.0 - Math.abs(y - 4) * 0.9) < 1 && y < 9 : y < 2;
            return s ? noise(strap, 6) : CLEAR;
        });
    }

    // ---------- Fogo: Asas de Brasa (de morcego, membrana de lava e chamas nas pontas) ----------
    static void emberWings(Model model)
    {
        Part body = model.get("body");
        harness(body, 0x3A2018, 0xFFB040);
        Painter bone = (f, x, y, w, h) -> noise(y == 0 ? 0x5A3A2A : 0x2A1A14, 4);
        Painter membrane = (f, x, y, w, h) -> {
            double t = y / (double) Math.max(1, h - 1);
            if (Math.floorMod(x * 3 + y * 5, 7) == 0) return glow(0xFFC040);                       // veias de lava
            return noise(mix(0xE04A10, 0x3A0A08, t), 4);
        };
        int flame = 0;
        for (int s : new int[] {-1, 1})
        {
            Part wing = named(s > 0 ? "wing_left" : "wing_right", body, s * 1.5, 3, 3, 0, s * -20, 0);
            at(wing, 0, 0, 0.5, 0, 0, 0).box(-1.5f, -1.5f, -1, 3, 3, 2, 0f, glowing(0xFFE070, 0xFF7A18));   // a junta
            double[] angles = {20, 45, 72, 100};
            int[] lengths = {14, 18, 16, 12};
            for (int i = 0; i < angles.length; i++)
            {
                Part finger = at(wing, s * 1.2, 0, i * 0.2, 0, 0, s * angles[i]);
                up(finger, 1, lengths[i], 1, 0f, bone);                                            // os dedos da asa
                up(at(finger, 0, -lengths[i] + 0.5, 0, 0, 0, s * -15), 1, 3, 1, 0f, glowing(0xFFE070, 0xFF6A10));   // garra acesa
                if (i < angles.length - 1)
                {
                    // A membrana entre um dedo e o próximo.
                    Part web = at(wing, s * 1.2, 0, i * 0.2 + 0.1, 0, 0, s * (angles[i] + angles[i + 1]) / 2);
                    up(web, 5, lengths[i] - 3, 1, -0.2f, membrane);
                }
                if (flame < 8)
                {
                    Part fl = named("flame" + flame++, finger, 0, -lengths[i] - 2, 0, 0, 0, 0);
                    up(fl, 2, 3, 1, 0f, glowing(0xFFF0A0, 0xFFA030, 0xE04A10));
                }
            }
        }
    }

    // ---------- Raio: Asas da Tempestade (penas azul-escuras com bordas de raio) ----------
    static void stormWings(Model model)
    {
        Part body = model.get("body");
        harness(body, 0x1A2238, 0x7AD8FF);
        Painter feather = (f, x, y, w, h) -> {
            if (x == 0 || x == w - 1) return glow(0x7AD8FF);                                        // bordas de raio
            if (Math.floorMod(y * 3 + x, 9) == 0) return glow(0xC8F4FF);
            return noise(mix(0x2A3A60, 0x10162A, y / (double) Math.max(1, h - 1)), 4);
        };
        int flame = 0;
        for (int s : new int[] {-1, 1})
        {
            Part wing = named(s > 0 ? "wing_left" : "wing_right", body, s * 1.5, 3, 3, 0, s * -22, 0);
            at(wing, 0, 0, 0.5, 0, 0, 0).box(-1.5f, -1.5f, -1, 3, 3, 2, 0f, glowing(0xE8FFFF, 0x6AC8FF));
            for (int i = 0; i < 7; i++)
            {
                double a = 15 + i * 16;
                int len = 18 - Math.abs(i - 2) * 2;
                Part p = at(wing, s * 1.5, i * 0.3, i * 0.25, 0, 0, s * a);
                up(p, 3, len, 1, i * -0.02f, feather);
                if (i % 2 == 0 && flame < 8)
                {
                    // Faíscas soltas na ponta das penas (o jogo as faz tremular).
                    Part spark = named("flame" + flame++, p, 0, -len - 1, 0, 0, 0, s * 20);
                    up(spark, 1, 3, 1, 0f, glowing(0xFFFFFF, 0x7AD8FF));
                }
            }
            // O raio em zigue-zague estampado sobre a asa.
            Part bolt = at(wing, s * 6, -6, 1.2, 0, 0, s * 30);
            up(bolt, 1, 4, 1, 0f, glowing(0xFFFFFF));
            up(at(bolt, 0, -4, 0, 0, 0, s * -60), 1, 3, 1, 0f, glowing(0xFFFFFF));
            up(at(bolt, s * 2.4, -5.5, 0, 0, 0, s * 10), 1, 4, 1, 0f, glowing(0xFFFFFF));
        }
    }

    // ---------- Terra: Manoplas do Titã (punhos de pedra com runas de âmbar) ----------
    static void titanGauntlets(Model model)
    {
        Painter stone = (f, x, y, w, h) -> {
            if (Math.floorMod(x * 3 + y * 5, 11) == 0) return glow(0xE0A04A);                       // runas
            if (x % 3 == 0) return noise(0x4A4038, 3);
            return noise(f == Face.TOP ? 0x9A8A76 : 0x7A6C5A, 5);
        };
        Painter amber = glowing(0xFFD080, 0xE09030);
        for (String side : new String[] {"right_arm", "left_arm"})
        {
            Part arm = model.get(side);
            float cx = side.startsWith("right") ? -1 : 1;
            b(arm, cx - 2, 3, -2, 4, 7, 4, 0.7f, stone);                                           // o antebraço de pedra
            b(arm, cx - 2.5f, 8, -2.5f, 5, 3.5f, 5, 0.4f, stone);                                  // o punho, maior que a mão
            for (int k = 0; k < 4; k++)                                                              // nós dos dedos
                b(arm, cx - 2 + k * 1.1f, 10.5f, -3.25f, 0.9f, 1, 1, 0f, stone);
            b(arm, cx - 2.75f, 4, -0.5f, 0.5f, 3, 1, 0f, amber);                                   // fenda de âmbar no lado
            b(arm, cx - 1, 6, -2.9f, 2, 2, 0.5f, 0f, amber);                                       // runa no dorso
            b(arm, cx - 2.25f, -2.5f, -2.25f, 4.5f, 2, 4.5f, 0f, stone);                           // ombreira
            b(arm, cx - 0.5f, -4, -0.5f, 1, 1.5f, 1, 0f, amber);                                   // cristal da ombreira
        }
    }

    // ---------- Gelo: Manoplas Glaciais (gelo com espinhos de cristal e garras) ----------
    static void frostGauntlets(Model model)
    {
        Painter ice = (f, x, y, w, h) -> {
            if (Math.floorMod(x + y, 4) == 0) return glow(0xB8F0FF);
            return noise(f == Face.TOP ? 0x9AD0F0 : 0x5A9AC8, 5);
        };
        Painter crystal = glowing(0xFFFFFF, 0xC8F4FF, 0x7ACAF0);
        for (String side : new String[] {"right_arm", "left_arm"})
        {
            Part arm = model.get(side);
            float cx = side.startsWith("right") ? -1 : 1, out = side.startsWith("right") ? -1 : 1;
            b(arm, cx - 2, 3.5f, -2, 4, 6.5f, 4, 0.6f, ice);
            b(arm, cx - 2, 9.5f, -2, 4, 2, 4, 0.5f, ice);
            for (int k = 0; k < 4; k++)                                                              // garras de gelo
                b(arm, cx - 1.75f + k * 1.1f, 11.5f, -2.75f, 0.7f, 1.5f, 0.7f, 0f, crystal);
            for (int k = 0; k < 3; k++)                                                              // espinhos no antebraço
            {
                Part spike = at(arm, cx + out * 2.4, 4.5 + k * 2, 0, 0, 0, out * 70);
                up(spike, 1, 2 + k % 2, 1, 0f, crystal);
            }
            Part big = at(arm, cx, 4, 2.4, -60, 0, 0);
            up(big, 1, 3, 1, 0f, crystal);
            b(arm, cx - 1, 6, -2.8f, 2, 2, 0.5f, 0f, glowing(0xE8FFFF));                           // floco no dorso
        }
    }

    // ---------- Morte: Capa das Sombras (gola alta, runas violeta e fiapos de sombra na barra) ----------
    static void shadowCape(Model model)
    {
        Part body = model.get("body");
        Painter cloth = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return CLEAR;
            if (f == Face.BACK && Math.floorMod(x * 5 + y * 3, 13) == 0) return glow(0x9A5AF0);    // runas
            if (x % 3 == 1) return noise(0x0E0A14, 2);                                              // dobras
            return noise(f == Face.TOP ? 0x2A2238 : 0x1A1424, 3);
        };
        Painter torn = (f, x, y, w, h) -> f == Face.BOTTOM || (f != Face.TOP && y >= h - 1 - Math.floorMod(x * 7, 3)) ? CLEAR : cloth.paint(f, x, y, w, h);
        b(body, -4.5f, -1.5f, -2.5f, 9, 2.5f, 5, 0.3f, (f, x, y, w, h) -> f == Face.BOTTOM || f == Face.TOP ? CLEAR : noise(0x14101C, 3));   // gola alta
        b(body, -1, 0.5f, -2.9f, 2, 2, 0.5f, 0f, glowing(0xC890FF, 0x6A34C0));                    // broche
        Part cape = named("cape", body, 0, 0.5, 3.2, 0, 0, 0);
        b(cape, -5, 0, 0, 10, 13, 1, 0f, cloth);
        Part cape2 = named("cape2", cape, 0, 13, 0, 0, 0, 0);
        b(cape2, -5.5f, 0, 0, 11, 6, 1, 0f, torn);
        for (int i = 0; i < 5; i++)                                                                 // fiapos de sombra
        {
            Part wisp = named("flame" + i, cape2, -4 + i * 2, 5.5, 0.5, 180, 0, (i - 2) * 8);
            up(wisp, 1, 3 + i % 2, 1, 0f, glowing(0x6A34C0, 0x2A1048));
        }
    }

    // ---------- Ar: Capa do Vendaval (seda clara com penas na barra e um cachecol que voa) ----------
    static void galeCape(Model model)
    {
        Part body = model.get("body");
        Painter silk = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return CLEAR;
            if (Math.floorMod(x * 3 + y * 7, 11) == 0) return glow(0xE8FFFF);                      // brilhos de vento
            if (x % 4 == 0) return noise(0x9ACAE8, 3);
            return noise(f == Face.TOP ? 0xF0F8FF : 0xD0E8F8, 3);
        };
        Painter feather = (f, x, y, w, h) -> noise(y == h - 1 ? 0x6A9AC8 : 0xF4F8FF, 3);
        Painter scarf = (f, x, y, w, h) -> noise(x % 2 == 0 ? 0x4A8AC8 : 0x3A7AB8, 3);
        b(body, -4.5f, -0.5f, -2.5f, 9, 2, 5, 0.25f, scarf);                                       // cachecol no pescoço
        Part cape = named("cape", body, 0, 0.5, 3.2, 0, 0, 0);
        b(cape, -5, 0, 0, 10, 10, 1, 0f, silk);
        Part cape2 = named("cape2", cape, 0, 10, 0, 0, 0, 0);
        b(cape2, -5, 0, 0, 10, 6, 1, 0f, silk);
        Part cape3 = named("cape3", cape2, 0, 6, 0, 0, 0, 0);
        for (int k = 0; k < 6; k++)                                                                 // penas na barra
            b(cape3, -5 + k * 1.7f, 0, 0, 1.5f, 3 + k % 2, 1, 0f, feather);
        // As pontas do cachecol voando para trás.
        Part tail = named("plume", body, 2, 1, 2.6, 30, 20, 0);
        b(tail, -1, 0, 0, 2, 7, 0.5f, 0f, scarf);
        Part tail2 = named("plume2", body, 0.5, 1, 2.7, 40, 5, 0);
        b(tail2, -1, 0, 0, 2, 5, 0.5f, 0f, scarf);
        b(body, -1, 0, -3, 2, 1.5f, 0.5f, 0f, glowing(0xE8FFFF, 0x8AD8FF));                       // fivela de pena
    }
}

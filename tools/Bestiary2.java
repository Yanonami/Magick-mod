import java.io.File;

/**
 * Os mobs da terceira leva (um por elemento): modelo 3D e pintura, no mesmo estilo de Bestiary.java.
 * Chão em y = 24, frente em -Z. As peças com nome são as que client/beast/*Model anima; o resto é detalhe preso a elas.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Mobs.java tools/Bestiary.java tools/Bestiary2.java
 *   java -cp build/tools Bestiary2 src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias]
 */
public class Bestiary2 extends Bestiary
{
    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]);
        File preview = args.length > 2 ? new File(args[2]) : null;
        build(emberSalamander(), textures, java, preview);
        build(abyssAngler(), textures, java, preview);
        build(boulderArmadillo(), textures, java, preview);
        build(thunderCrow(), textures, java, preview);
        build(frostBeetle(), textures, java, preview);
        build(voidSnail(), textures, java, preview);
        build(graveVulture(), textures, java, preview);
        build(mossBoar(), textures, java, preview);
        build(glassSentinel(), textures, java, preview);
        build(skyRay(), textures, java, preview);
    }

    /** Olho: branco com pupila no meio da face da frente (ou brilhando, se "glowing"). */
    static Painter eye(int white, int pupil, boolean glows)
    {
        return (f, x, y, w, h) -> {
            int c = f == Face.FRONT || f == Face.SIDE_A || f == Face.SIDE_B ? (x == w / 2 && y == h / 2 ? pupil : white) : shade(white, -30);
            return glows ? glow(c) : noise(c, 2);
        };
    }

    /** Garras: três dedinhos na frente de uma pata, em (x, y, z) relativos à peça. */
    static void claws(Part p, float x, float y, float z, Painter c)
    {
        for (int k = -1; k <= 1; k++)
            p.box(x + k * 0.8f - 0.25f, y, z - 1, 0.5f, 0.5f, 1, c);
    }

    /** Asa de penas: braço, cobertas e 5 penas primárias que crescem para fora, com as pontas pintadas. */
    static void featherWing(Part w, float side, int len, Painter cover, Painter feather, Painter tip)
    {
        w.box(side < 0 ? -len : 0, -0.75f, -1.5f, len, 1.5f, 3, cover);
        w.box(side < 0 ? -len + 1 : 0, -0.5f, 1.5f, len - 1, 1, 2, cover);
        for (int k = 0; k < 5; k++)
        {
            float x = side < 0 ? -len + k * (len / 5f) : len - (k + 1) * (len / 5f);
            float d = 6 - k * 0.6f;
            w.box(x, -0.25f, 3, len / 5f - 0.25f, 0.5f, d, feather);
            w.box(x, -0.3f, 3 + d - 1, len / 5f - 0.25f, 0.6f, 1, tip);
        }
    }

    // =====================================================================
    // Fogo: Salamandra de Brasa — lagarto de escamas negras com crista e rachaduras de magma.
    // =====================================================================
    static Model emberSalamander()
    {
        Model m = new Model("ember_salamander", "EmberSalamander", 128, 128);
        Painter hide = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0xD8A040, 4);
            if (f == Face.TOP && Math.floorMod(x * 5 + y * 3, 7) == 0) return glow(0xFF8A20);    // rachaduras de magma
            if (f == Face.TOP && Math.floorMod(x * 5 + y * 3, 7) == 1) return glow(0xFFC040);
            if (f != Face.TOP && y == h - 1) return noise(0xA86A2A, 3);                          // linha da barriga
            if ((x + y) % 2 == 0) return lit(f, y, h, 0x2E1C1A, 4);                              // escamas em xadrez
            return lit(f, y, h, 0x44282A, 4);
        };
        Painter belly = (f, x, y, w, h) -> y % 2 == 0 ? noise(0xE0A048, 3) : noise(0xC8823A, 3);
        Painter ember = (f, x, y, w, h) -> glow(y == 0 ? 0xFFE070 : y == 1 ? 0xFFA030 : 0xE04A10);
        Painter claw = solid(0x1A1010, 2);
        Painter teeth = solid(0xF0E8D0, 2);
        Part body = m.part("body", null, 0, 20.5f, 0);
        body.box(-3, -2, -6, 6, 4, 12, hide);
        body.box(-3.25f, -1.75f, -5, 6.5f, 3, 4, hide);                                           // ombros
        body.box(-3.25f, -1.75f, 2, 6.5f, 3, 3, hide);                                            // ancas
        body.box(-2, 1.5f, -5, 4, 1, 10, belly);
        // Crista em brasa: placas de base escura com a ponta acesa, mais altas no meio.
        int[] crest = {2, 3, 4, 4, 3, 2};
        for (int k = 0; k < crest.length; k++)
        {
            body.box(-0.75f, -2.75f, -5 + k * 1.9f, 1.5f, 1, 1.5f, solid(0x2A1612, 3));
            body.box(-0.5f, -2.5f - crest[k], -4.75f + k * 1.9f, 1, crest[k], 1, ember);
        }
        // Brasas escorrendo pelos flancos.
        for (int s : new int[]{-1, 1})
            for (int k = 0; k < 3; k++)
                body.box(s < 0 ? -3.4f : 2.9f, -1 + k % 2, -3 + k * 3, 0.5f, 1.5f, 0.5f, glowing(0xFF7A18));
        Part head = m.part("head", body, 0, -0.5f, -6);
        head.box(-2.5f, -1.5f, -4, 5, 3, 4, hide);
        head.box(-2, -1.25f, -6.5f, 4, 2.25f, 2.5f, hide);                                       // focinho
        head.box(-2, 1, -4.5f, 4, 0.5f, 4, belly);
        head.box(-1.25f, -1.5f, -6.75f, 0.5f, 0.5f, 0.5f, solid(0x0A0606, 1));                   // narinas
        head.box(0.75f, -1.5f, -6.75f, 0.5f, 0.5f, 0.5f, solid(0x0A0606, 1));
        head.box(-2.75f, -1.25f, -3, 1, 1, 1.5f, eye(0xFFD040, 0x601000, true));
        head.box(1.75f, -1.25f, -3, 1, 1, 1.5f, eye(0xFFD040, 0x601000, true));
        head.box(-2.75f, -2, -3.25f, 1.25f, 0.5f, 2, hide);                                       // sobrancelhas de escama
        head.box(1.5f, -2, -3.25f, 1.25f, 0.5f, 2, hide);
        for (int s : new int[]{-1, 1})                                                            // chifrinhos e babado
        {
            head.box(s < 0 ? -2 : 1.5f, -2.5f, -1.5f, 0.5f, 1, 0.5f, solid(0x1A1010, 2));
            head.box(s < 0 ? -3.5f : 2.5f, -2, -1, 1, 3, 0.5f, (f, x, y, w, h) -> y == 0 ? glow(0xFFA030) : lit(f, y, h, 0x6A2A1A, 3));
        }
        for (int k = 0; k < 4; k++)
            head.box(-1.6f + k * 1.05f, 0.75f, -6.25f, 0.5f, 0.75f, 0.5f, teeth);
        Part jaw = m.part("jaw", head, 0, 1.5f, -0.5f);
        jaw.box(-2, 0, -5.5f, 4, 1, 5.5f, hide);
        jaw.box(-1.5f, -0.25f, -5, 3, 0.5f, 4.5f, solid(0x8A1A10, 3));                            // boca em brasa
        jaw.box(-0.5f, -0.5f, -4, 1, 0.5f, 3, glowing(0xFF6A10));                                 // língua
        for (int k = 0; k < 3; k++)
            jaw.box(-1.4f + k * 1.2f, -0.75f, -5.25f, 0.5f, 0.75f, 0.5f, teeth);
        Part tail = m.part("tail", body, 0, -0.5f, 6);
        tail.box(-2, -1.5f, 0, 4, 3, 6, hide);
        tail.box(-0.5f, -3, 1, 1, 1.5f, 1, ember);
        tail.box(-0.5f, -2.75f, 3.5f, 1, 1.25f, 1, ember);
        Part tip = m.part("tail_tip", tail, 0, 0, 6);
        tip.box(-1.25f, -1, 0, 2.5f, 2, 5, hide);
        tip.box(-0.5f, -0.5f, 5, 1, 1, 2, hide);
        // A chama na ponta do rabo.
        tip.box(-1, -2.5f, 5.5f, 2, 2, 2, glowing(0xFF6A10));
        tip.box(-0.75f, -4, 5.75f, 1.5f, 1.5f, 1.5f, glowing(0xFFA030));
        tip.box(-0.5f, -5, 6, 1, 1, 1, glowing(0xFFE070));
        String[] names = {"leg_fr", "leg_fl", "leg_br", "leg_bl"};
        for (int i = 0; i < 4; i++)
        {
            float sx = i % 2 == 0 ? -1 : 1, sz = i < 2 ? -4 : 4;
            Part leg = m.part(names[i], body, sx * 3, 0.5f, sz);
            leg.box(sx < 0 ? -2.5f : 0, -1, -1, 2.5f, 2, 2, hide);                               // braço aberto para o lado
            leg.box(sx < 0 ? -3 : 1.5f, 0, -1.25f, 1.5f, 3, 1.5f, hide);
            leg.box(sx < 0 ? -3.5f : 1, 2.5f, -1.75f, 2.5f, 0.5f, 2.5f, hide);                    // pé espalmado
            claws(leg, sx < 0 ? -2.25f : 2.25f, 2.5f, -1.75f, claw);
        }
        return m;
    }

    // =====================================================================
    // Água: Pescador Abissal — peixe-pescador que anda nas nadadeiras, com isca que brilha.
    // =====================================================================
    static Model abyssAngler()
    {
        Model m = new Model("abyss_angler", "AbyssAngler", 128, 128);
        Painter skin = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0x3A4A5A, 4);
            if ((f == Face.SIDE_A || f == Face.SIDE_B) && y == h / 2 && x % 2 == 0) return glow(0x4AE0FF);   // linha de fotóforos
            if (Math.floorMod(x * 7 + y * 5, 23) == 0) return glow(0x8AF0FF);
            if (Math.floorMod(x * 3 + y * 11, 13) == 0) return noise(0x34485A, 4);               // manchas
            return lit(f, y, h, 0x1A2636, 5);
        };
        Painter belly = (f, x, y, w, h) -> noise(y % 2 == 0 ? 0x4A5A6A : 0x3E4E5E, 3);
        Painter fin = (f, x, y, w, h) -> x % 2 == 0 ? glow(0x3A9AC0) : noise(0x2A6A8A, 3);       // raios das nadadeiras
        Painter teeth = (f, x, y, w, h) -> noise(y == h - 1 ? 0xC8C8B8 : 0xF4F4E8, 2);
        Painter barnacle = (f, x, y, w, h) -> f == Face.TOP ? noise(0x5A5A4A, 3) : noise(0x9A9A8A, 4);
        Part body = m.part("body", null, 0, 16, 0);
        body.box(-5, -5, -5, 10, 9, 10, skin);
        body.box(-4, -6.5f, -4, 8, 1.5f, 8, skin);                                                // cúpula
        body.box(-5.5f, -3, -3.5f, 11, 5, 7, skin);                                               // bochechas
        body.box(-4, 3.5f, -4, 8, 1, 8, belly);
        for (int s : new int[]{-1, 1})                                                            // guelras
            for (int k = 0; k < 3; k++)
                body.box(s < 0 ? -5.75f : 5.25f, -2 + k * 1.2f, 0.5f, 0.5f, 0.5f, 2.5f, solid(0x0A1018, 1));
        // Olhos grandes e saltados.
        body.box(-4.75f, -4, -5.5f, 2.5f, 2.5f, 1.5f, eye(0xE8F8FF, 0x0A1A2A, true));
        body.box(2.25f, -4, -5.5f, 2.5f, 2.5f, 1.5f, eye(0xE8F8FF, 0x0A1A2A, true));
        // Dentes de cima, de tamanhos diferentes.
        for (int k = 0; k < 7; k++)
            body.box(-4.25f + k * 1.4f, 1, -5.5f, 0.75f, k % 2 == 0 ? 2.5f : 1.5f, 0.75f, teeth);
        // Espinhos da nadadeira das costas.
        for (int k = 0; k < 4; k++)
            body.box(-0.25f, -8.5f + k * 0.5f, -0.5f + k * 1.6f, 0.5f, 2.5f - k * 0.5f, 0.5f, fin);
        // Cracas.
        body.box(3, -5.5f, 2, 1.5f, 1, 1.5f, barnacle);
        body.box(-4.5f, -2, 3.5f, 1.5f, 1, 1.5f, barnacle);
        body.box(-2, -6.75f, 2.5f, 1, 0.5f, 1, barnacle);
        Part jaw = m.part("jaw", body, 0, 2, -4);
        jaw.box(-5.5f, 0, -3, 11, 2.5f, 6, skin);
        jaw.box(-5, 2.25f, -2.5f, 10, 0.5f, 5, belly);
        jaw.box(-4.5f, -0.25f, -2.5f, 9, 0.5f, 4, solid(0x3A0A1A, 3));                            // dentro da boca
        for (int k = 0; k < 6; k++)
            jaw.box(-4.75f + k * 1.8f, k % 2 == 0 ? -2.5f : -1.75f, -3, 0.75f, k % 2 == 0 ? 2.75f : 2, 0.75f, teeth);
        Part lure = m.part("lure", body, 0, -6.5f, -2);
        for (int k = 0; k < 3; k++)
            lure.box(-0.5f, -2 - k * 2, -0.5f, 1, 2, 1, solid(k % 2 == 0 ? 0x2A3A4A : 0x34485A, 3));
        Part bulb = m.part("lure_tip", lure, 0, -6, 0);
        bulb.box(-0.5f, -0.5f, -4, 1, 1, 4, solid(0x2A3A4A, 3));
        bulb.box(-0.4f, -0.4f, -4.5f, 0.8f, 1.6f, 0.8f, solid(0x2A3A4A, 3));
        bulb.box(-1.5f, 0.5f, -6.5f, 3, 3, 3, glowing(0x7AFFF0));
        bulb.box(-1, 1, -6, 2, 2, 2, 0.6f, glowing(0xE8FFFF));
        bulb.box(-0.25f, 3.25f, -5.25f, 0.5f, 1, 0.5f, glowing(0x7AFFF0));                       // gota pingando
        for (int s : new int[]{-1, 1})
        {
            Part f = m.part(s < 0 ? "fin_r" : "fin_l", body, s * 5, 3, 0);
            f.box(s < 0 ? -2 : 0, 0, -2, 2, 5, 4, skin);
            f.box(s < 0 ? -3.5f : 1, 4, -3, 2.5f, 1, 6, fin);                                     // a nadadeira que serve de pé
            for (int k = 0; k < 3; k++)
                f.box(s < 0 ? -3.75f : 3, 4.25f, -2.5f + k * 2, 0.75f, 0.75f, 1, fin);
        }
        Part tail = m.part("tail", body, 0, -1, 5);
        tail.box(-1.5f, -2, 0, 3, 4, 3, skin);
        tail.box(-0.5f, -5, 2.5f, 1, 10, 4, fin);
        tail.box(-0.5f, -5.5f, 5.5f, 1, 2, 1.5f, glowing(0x7AF0FF));
        tail.box(-0.5f, 3.5f, 5.5f, 1, 2, 1.5f, glowing(0x7AF0FF));
        return m;
    }

    // =====================================================================
    // Terra: Tatu Rochedo — casca de faixas de pedra com veios de âmbar, musgo e um cristal.
    // =====================================================================
    static Model boulderArmadillo()
    {
        Model m = new Model("boulder_armadillo", "BoulderArmadillo", 128, 128);
        Painter band = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0x3A3028, 2);
            if (x == 0 || x == w - 1) return noise(0x4A4038, 3);                                  // borda da faixa
            if (Math.floorMod(x * 3 + y * 7, 17) == 0) return glow(0xE0A04A);                    // veios de âmbar
            if (Math.floorMod(x * 5 + y * 3, 11) == 0) return noise(0x6A5E50, 4);
            return lit(f, y, h, 0x8A7A66, 5);
        };
        Painter band2 = (f, x, y, w, h) -> {
            if (Math.floorMod(x * 3 + y * 5, 13) == 0) return glow(0xE0A04A);
            return lit(f, y, h, 0x7A6C5A, 5);
        };
        Painter skin = (f, x, y, w, h) -> (x + y) % 3 == 0 ? noise(0xB08A6A, 3) : lit(f, y, h, 0xC89A7A, 4);
        Painter claw = litP(0x2A241E, 2);
        Painter moss = (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0x4A7A30 : 0x5A8A3A, 5);
        Part body = m.part("body", null, 0, 18, 0);
        body.box(-3.5f, 2, -5, 7, 1, 10, skin);                                                  // barriga
        // Casca em faixas: cada uma um pouco mais alta no meio do corpo.
        float[] tops = {-3, -4, -4.5f, -4.5f, -4, -3};
        for (int k = 0; k < tops.length; k++)
            body.box(-4.5f, tops[k], -6 + k * 2, 9, 2 + 3 - tops[k] - 0.5f, 2, k % 2 == 0 ? band : band2);
        body.box(-5, 1, -6, 10, 1.5f, 12, band2);                                                 // aba da casca
        body.box(-2, -5.5f, -2, 4, 1, 3, moss);                                                   // musgo no topo
        body.box(1, -5, 1, 2, 0.75f, 2, moss);
        body.box(-0.75f, -7.5f, -1, 1.5f, 2.5f, 1.5f, glowing(0xF0B050));                         // cristal de âmbar
        body.box(0.75f, -6.5f, -0.5f, 1, 1.5f, 1, glowing(0xFFD080));
        body.box(-1.75f, -6.25f, 0, 1, 1.25f, 1, glowing(0xE09030));
        Part head = m.part("head", body, 0, 0, -6);
        head.box(-2, -2, -4, 4, 4, 4, skin);
        head.box(-2.25f, -2.5f, -4, 4.5f, 1.5f, 3.5f, band);                                       // capacete de placas
        head.box(-1.25f, -0.5f, -6.5f, 2.5f, 2, 2.5f, skin);                                       // focinho comprido
        head.box(-0.75f, 0, -7, 1.5f, 1, 0.5f, solid(0x3A2A24, 2));                               // nariz
        head.box(-2.25f, -0.75f, -3.5f, 0.5f, 1, 1, eye(0x101010, 0xF0E0C0, false));
        head.box(1.75f, -0.75f, -3.5f, 0.5f, 1, 1, eye(0x101010, 0xF0E0C0, false));
        head.box(-2.5f, -4, -1.5f, 1, 2, 1, (f, x, y, w, h) -> f == Face.FRONT ? noise(0xE0B090, 2) : noise(0xC89A7A, 3));   // orelhas
        head.box(1.5f, -4, -1.5f, 1, 2, 1, (f, x, y, w, h) -> f == Face.FRONT ? noise(0xE0B090, 2) : noise(0xC89A7A, 3));
        Part tail = m.part("tail", body, 0, 0, 6);
        tail.box(-1.5f, -1.5f, 0, 3, 3, 2, band);
        tail.box(-1.25f, -1.25f, 2, 2.5f, 2.5f, 2, band2);
        tail.box(-1, -1, 4, 2, 2, 2, band);
        tail.box(-0.5f, -0.5f, 6, 1, 1, 1.5f, claw);
        String[] names = {"leg_fr", "leg_fl", "leg_br", "leg_bl"};
        for (int i = 0; i < 4; i++)
        {
            float sx = i % 2 == 0 ? -1 : 1, sz = i < 2 ? -1 : 1;
            Part leg = m.part(names[i], body, 3 * sx, 3, 4 * sz);
            leg.box(-1.5f, -1, -1.5f, 3, 2, 3, skin);
            leg.box(-1, 1, -1, 2, 1.25f, 2, skin);
            leg.box(-1.25f, 2, -1.5f, 2.5f, 1, 2.5f, solid(0x3A3028, 2));
            claws(leg, 0, 2.5f, -1.5f, claw);
            if (i < 2)                                                                            // garras grandes de cavar na frente
                leg.box(-1, 2.25f, -2.75f, 2, 0.75f, 1.25f, claw);
        }
        return m;
    }

    // =====================================================================
    // Raio: Corvo Trovão — corvo grande de penas negro-azuladas, crista em raio e pontas que faíscam.
    // =====================================================================
    static Model thunderCrow()
    {
        Model m = new Model("thunder_crow", "ThunderCrow", 128, 128);
        Painter feather = (f, x, y, w, h) -> {
            if (Math.floorMod(x * 3 + y, 11) == 0) return glow(0x5AC8FF);                         // fios de raio nas penas
            if (y % 2 == 0) return lit(f, y, h, 0x1A1E30, 4);
            return lit(f, y, h, 0x242A40, 4);
        };
        Painter chest = (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0x2A3048 : 0x323A56, 3);
        Painter tip = (f, x, y, w, h) -> glow(x % 2 == 0 ? 0xC8F4FF : 0x7AD8FF);
        Painter beak = (f, x, y, w, h) -> lit(f, y, h, 0xE0B030, 3);
        Painter talon = solid(0x1A1410, 2);
        Part body = m.part("body", null, 0, 14, 0);
        body.box(-3, -3, -4, 6, 6, 9, feather);
        body.box(-2.5f, -1, -4.75f, 5, 4, 2, fringe(chest));                                      // peito fofo
        body.box(-3.25f, -3.25f, -1, 6.5f, 2, 5, feather);                                         // penas das costas
        body.box(-2, -3.5f, 1, 4, 1, 3, tip);
        Part head = m.part("head", body, 0, -2, -4);
        head.box(-2.5f, -3, -4, 5, 5, 5, feather);
        head.box(-2, -0.5f, -4.5f, 4, 2.5f, 1.5f, fringe(chest));                                  // papo
        head.box(-1, -1.5f, -7, 2, 1.25f, 3, beak);                                               // bico de cima
        head.box(-0.5f, -1, -8, 1, 1.25f, 1, beak);                                               // gancho
        head.box(-0.75f, -0.25f, -6.5f, 1.5f, 0.75f, 2.5f, litP(0xB08820, 3));                   // bico de baixo
        head.box(-2.75f, -1.75f, -3, 1, 1, 1, eye(0x6AE0FF, 0xFFFFFF, true));
        head.box(1.75f, -1.75f, -3, 1, 1, 1, eye(0x6AE0FF, 0xFFFFFF, true));
        // Crista em zigue-zague, como um raio.
        head.box(-0.5f, -4.5f, -2.5f, 1, 1.5f, 1, tip);
        head.box(-0.5f, -5.5f, -2, 1, 1, 1, tip);
        head.box(-0.5f, -6.25f, -1, 1, 1, 1, tip);
        head.box(-0.5f, -5.25f, 0, 1, 1.25f, 1, tip);
        head.box(-0.5f, -6.75f, 0.75f, 1, 1.5f, 1, tip);
        featherWing(m.part("wing_r", body, -3, -2, -2), -1, 11, feather, feather, tip);
        featherWing(m.part("wing_l", body, 3, -2, -2), 1, 11, feather, feather, tip);
        Part tail = m.part("tail", body, 0, -1, 5);
        for (int k = -2; k <= 2; k++)                                                             // leque de penas
        {
            tail.box(k * 1.1f - 0.5f, -0.5f + Math.abs(k) * 0.1f, 0, 1, 0.75f, 6 - Math.abs(k), feather);
            tail.box(k * 1.1f - 0.5f, -0.55f + Math.abs(k) * 0.1f, 5 - Math.abs(k), 1, 0.85f, 1, tip);
        }
        for (int s : new int[]{-1, 1})
        {
            Part leg = m.part(s < 0 ? "leg_r" : "leg_l", body, s * 1.5f, 3, 1);
            leg.box(-0.75f, -0.5f, -0.75f, 1.5f, 2, 1.5f, fringe(chest));                         // "calça" de penas
            leg.box(-0.5f, 1.5f, -0.5f, 1, 4.5f, 1, beak);
            leg.box(-0.5f, 5.5f, -2.5f, 1, 0.5f, 3, beak);
            leg.box(-1.5f, 5.5f, -2, 1, 0.5f, 2, beak);
            leg.box(0.5f, 5.5f, -2, 1, 0.5f, 2, beak);
            leg.box(-0.5f, 5.5f, 0.5f, 1, 0.5f, 1.5f, beak);
            leg.box(-0.5f, 5.5f, -3, 1, 0.5f, 0.5f, talon);
        }
        return m;
    }

    // =====================================================================
    // Gelo: Escaravelho de Geada — besouro de élitros de gelo com cristais e pingentes.
    // =====================================================================
    static Model frostBeetle()
    {
        Model m = new Model("frost_beetle", "FrostBeetle", 128, 128);
        Painter ice = (f, x, y, w, h) -> {
            if (f == Face.TOP && x == w / 2) return noise(0x3A6A98, 3);                            // a costura dos élitros
            if (Math.floorMod(x + y, 4) == 0) return glow(0xB8F0FF);
            if (Math.floorMod(x * 3 + y, 7) == 0) return glow(0xE8FFFF);
            return lit(f, y, h, 0x5A9AC8, 5);
        };
        Painter chitin = (f, x, y, w, h) -> y % 2 == 0 ? lit(f, y, h, 0x1E2A40, 4) : lit(f, y, h, 0x283654, 4);
        Painter crystal = (f, x, y, w, h) -> glow(y == 0 ? 0xFFFFFF : x == 0 ? 0xD0F8FF : 0x9AE0FF);
        Painter frost = (f, x, y, w, h) -> noise(0xE8F8FF, 3);
        Part body = m.part("body", null, 0, 19, 0);
        body.box(-3, -2, -5, 6, 3.5f, 4, chitin);                                                 // tórax
        body.box(-3.5f, -2, -1, 7, 4, 6, chitin);                                                 // abdome
        body.box(-3, 1.5f, -4, 6, 0.75f, 8, frost);                                               // geada na barriga
        Part head = m.part("head", body, 0, 0, -5);
        head.box(-2.5f, -1.5f, -3, 5, 3, 3, chitin);
        head.box(-2.75f, -1, -2.5f, 1.25f, 1.5f, 1.5f, eye(0x6AC8FF, 0xE0FFFF, true));          // olhos compostos
        head.box(1.5f, -1, -2.5f, 1.25f, 1.5f, 1.5f, eye(0x6AC8FF, 0xE0FFFF, true));
        for (int s : new int[]{-1, 1})
        {
            head.box(s < 0 ? -2.5f : 1.5f, 0.5f, -5, 1, 1, 2.5f, ice);                             // pinças curvas
            head.box(s < 0 ? -1.75f : 0.75f, 0.5f, -6, 1, 1, 1.25f, crystal);
            head.box(s < 0 ? -1.75f : 1, -2, -3, 0.75f, 0.5f, 0.75f, chitin);                       // antenas
            head.box(s < 0 ? -2.5f : 1.75f, -3.5f, -4, 0.5f, 2, 0.5f, chitin);
            head.box(s < 0 ? -2.75f : 1.5f, -4.25f, -4.75f, 1, 1, 1, crystal);
        }
        for (int s : new int[]{-1, 1})
        {
            Part shell = m.part(s < 0 ? "shell_r" : "shell_l", body, s * 0.25f, -2, -4.5f);
            shell.box(s < 0 ? -4.5f : 0, -2, 0, 4.5f, 2, 10, ice);
            shell.box(s < 0 ? -4.75f : 0, -1, 1, 4.75f, 1.25f, 8, ice);
            // Cristais em cachos, de tamanhos diferentes.
            float[][] cr = {{1.5f, 3, 1.5f}, {1, 2, 4}, {1.5f, 3.5f, 6.5f}, {1, 2, 8.5f}};
            for (float[] c : cr)
                shell.box(s < 0 ? -3.25f : 1.75f, -2 - c[1], c[2], c[0], c[1], c[0], crystal);
            shell.box(s < 0 ? -1.5f : 0.75f, -3, 2.5f, 0.75f, 1, 0.75f, crystal);
            // Pingentes de gelo na borda.
            for (int k = 0; k < 4; k++)
                shell.box(s < 0 ? -4.5f : 3.75f, 0, 1.5f + k * 2.2f, 0.75f, 1 + k % 2, 0.75f, crystal);
        }
        String[] names = {"leg_fr", "leg_fl", "leg_mr", "leg_ml", "leg_br", "leg_bl"};
        for (int i = 0; i < 6; i++)
        {
            float sx = i % 2 == 0 ? -1 : 1, z = -3 + (i / 2) * 3;
            Part leg = m.part(names[i], body, sx * 3.5f, 1, z);
            leg.box(sx < 0 ? -3 : 0, -0.5f, -0.5f, 3, 1, 1, chitin);
            leg.box(sx < 0 ? -3.5f : 2.5f, -0.25f, -0.5f, 1, 3.5f, 1, chitin);
            leg.box(sx < 0 ? -3.75f : 2.75f, 3.25f, -0.75f, 1, 0.75f, 1, crystal);                // ponta de gelo
            leg.box(sx < 0 ? -3.25f : 2.25f, 0.5f, -0.75f, 1, 0.5f, 0.5f, crystal);               // espora
        }
        return m;
    }

    // =====================================================================
    // Gravidade: Caracol do Vazio — concha em espiral de céu estrelado, com um anel e pedras em órbita.
    // =====================================================================
    static Model voidSnail()
    {
        Model m = new Model("void_snail", "VoidSnail", 128, 128);
        Painter slime = (f, x, y, w, h) -> {
            if (Math.floorMod(x * 5 + y * 3, 9) == 0) return glow(0xB070FF);                      // pintas que brilham
            if (f == Face.TOP && (x + y) % 2 == 0) return noise(0x7A6A9A, 4);
            return lit(f, y, h, 0x6A5A8A, 5);
        };
        Painter foot = (f, x, y, w, h) -> noise(y % 2 == 0 ? 0x4A3A6A : 0x3E305A, 3);
        Painter sky = (f, x, y, w, h) -> {
            int r = Math.floorMod(x * 3 + y * 5 + f.ordinal() * 7, 17);
            if (r == 0) return glow(0xFFFFFF);
            if (r == 5) return glow(0xE070FF);
            if (r == 11) return glow(0x7A8AFF);
            return lit(f, y, h, 0x14101E, 3);
        };
        Painter rim = (f, x, y, w, h) -> glow(x % 2 == 0 ? 0xC060FF : 0x8A40D8);
        Painter rock = (f, x, y, w, h) -> lit(f, y, h, 0x3A3448, 4);
        Part body = m.part("body", null, 0, 21.5f, 0);
        body.box(-3, -2, -8, 6, 4, 16, slime);
        body.box(-3.5f, 1.5f, -8.5f, 7, 1, 17, foot);
        body.box(-2.5f, -2.5f, 4, 5, 1, 4, slime);
        body.box(-1.5f, -2, 8, 3, 2, 2, slime);                                                   // ponta da cauda
        Part head = m.part("head", body, 0, -1, -7);
        head.box(-2.5f, -3, -3, 5, 4, 3, slime);
        head.box(-2, -0.5f, -3.5f, 4, 1.5f, 1, solid(0x3A2A5A, 3));                               // boca
        head.box(-2.25f, 0.5f, -4.5f, 1, 0.75f, 1.5f, slime);                                     // tentáculos de baixo
        head.box(1.25f, 0.5f, -4.5f, 1, 0.75f, 1.5f, slime);
        for (int s : new int[]{-1, 1})
        {
            Part eye = m.part(s < 0 ? "eye_r" : "eye_l", head, s * 1.5f, -3, -1.5f);
            eye.box(-0.5f, -5, -0.5f, 1, 5, 1, slime);
            eye.box(-1, -7, -1, 2, 2, 2, eye(0xF0A0FF, 0x200030, true));
            eye.box(-0.75f, -7.25f, -0.75f, 1.5f, 0.5f, 1.5f, slime);                              // pálpebra
        }
        Part sh = m.part("shell", body, 0, -2, 2);
        // A espiral: voltas cada vez menores, girando para um lado.
        sh.box(-5, -9, -5, 10, 9, 10, sky);
        sh.box(-5.5f, -8, -4, 11, 7, 8, sky);
        sh.box(-4, -8, -5.5f, 8, 7, 11, sky);
        sh.box(-4, -11, -4, 7, 2, 7, sky);
        sh.box(-3, -12.5f, -3, 5, 1.5f, 5, sky);
        sh.box(-2, -13.5f, -2, 3, 1, 3, sky);
        sh.box(-1.5f, -14.25f, -1.5f, 1.5f, 0.75f, 1.5f, glowing(0xE070FF));
        // A abertura da concha, com o núcleo roxo aparecendo.
        sh.box(-2.5f, -5.5f, -5.75f, 5, 4, 0.5f, glowing(0x6A20B0));
        sh.box(-1.5f, -4.5f, -6, 3, 2, 0.5f, glowing(0xF0A0FF));
        // Linhas da espiral em brilho.
        sh.box(-5.25f, -9.25f, -5.25f, 10.5f, 0.5f, 0.5f, rim);
        sh.box(-4.25f, -11.25f, 2.75f, 7.5f, 0.5f, 0.5f, rim);
        Part ring = m.part("ring", sh, 0, -6, 0);
        for (int k = 0; k < 16; k++)
        {
            double a = k * Math.PI / 8;
            ring.box((float) (Math.cos(a) * 8.5) - 0.75f, -0.4f, (float) (Math.sin(a) * 8.5) - 0.75f, 1.5f, 0.8f, 1.5f, rim);
        }
        ring.box(8.5f, -1, -0.75f, 1.75f, 1.75f, 1.75f, rock);                                     // pedras em órbita
        ring.box(-10, -0.75f, 1, 1.5f, 1.5f, 1.5f, rock);
        ring.box(-1, -1, -10, 1.25f, 1.25f, 1.25f, rock);
        ring.box(2, -0.5f, 8.5f, 1, 1, 1, glowing(0xE070FF));
        return m;
    }

    // =====================================================================
    // Morte: Abutre Sepulcral — abutre de penas de cinza, cabeça de caveira, colar de ossos e lanterna de almas.
    // =====================================================================
    static Model graveVulture()
    {
        Model m = new Model("grave_vulture", "GraveVulture", 128, 128);
        Painter feather = (f, x, y, w, h) -> {
            if (Math.floorMod(x * 5 + y * 2, 10) == 0) return noise(0x6A5A50, 4);
            if (y % 2 == 1) return lit(f, y, h, 0x2A221E, 4);
            return lit(f, y, h, 0x342A26, 4);
        };
        Painter ragged = (f, x, y, w, h) -> Math.floorMod(x * 7 + y * 3, 5) == 0 && y == h - 1 ? CLEAR : feather.paint(f, x, y, w, h);   // penas rasgadas
        Painter bone = (f, x, y, w, h) -> (x + y) % 5 == 0 ? noise(0xC8C0A8, 3) : lit(f, y, h, 0xE8E0C8, 3);
        Painter flesh = (f, x, y, w, h) -> y % 2 == 0 ? noise(0xA07A70, 4) : noise(0x8A6460, 4);  // pescoço pelado e enrugado
        Painter tip = (f, x, y, w, h) -> noise(x % 2 == 0 ? 0x4A7A5A : 0x3A6A4A, 4);
        Painter soul = (f, x, y, w, h) -> glow(0x6AFFC8);
        Part body = m.part("body", null, 0, 13, 0);
        body.box(-3.5f, -3, -4, 7, 7, 9, feather);
        body.box(-3, -3.5f, 0, 6, 1, 5, ragged);
        // Costelas aparecendo nos flancos.
        for (int s : new int[]{-1, 1})
            for (int k = 0; k < 3; k++)
                body.box(s < 0 ? -3.75f : 3.25f, -1 + k * 1.5f, -1.5f, 0.5f, 0.75f, 3.5f, bone);
        // Colar de ossos e penas eriçadas em volta do pescoço.
        body.box(-4, -4, -4.5f, 8, 2, 3, fringe(feather));
        for (int k = 0; k < 7; k++)
        {
            double a = Math.PI + k * Math.PI / 6;
            body.box((float) (Math.cos(a) * 3.5) - 0.4f, -4.5f, -3 + (float) (Math.sin(a) * 1.5) - 0.4f, 0.8f, 2, 0.8f, bone);
        }
        // A lanterna de almas pendurada no colar.
        body.box(-0.25f, -2.5f, -5, 0.5f, 2, 0.5f, solid(0x3A3A3A, 2));
        body.box(-1, -0.5f, -5.75f, 2, 2.5f, 2, (f, x, y, w, h) -> y == 0 || y == h - 1 ? noise(0x2A2A2A, 2) : glow(0x6AFFC8));
        Part neck = m.part("neck", body, 0, -2, -4);
        neck.box(-1, -4, -1.5f, 2, 4, 2, flesh);
        neck.box(-1.25f, -2, -1.75f, 2.5f, 0.75f, 2.5f, flesh);
        Part head = m.part("head", neck, 0, -4, -0.5f);
        head.box(-2, -3, -3, 4, 3, 4, bone);                                                     // crânio
        head.box(-1.75f, -3.25f, -2, 3.5f, 0.5f, 2.5f, bone);
        head.box(-2.1f, -2.25f, -2.25f, 1, 1, 1.25f, eye(0x0A0A0A, 0x6AFFB0, true));             // órbitas vazias com brilho
        head.box(1.1f, -2.25f, -2.25f, 1, 1, 1.25f, eye(0x0A0A0A, 0x6AFFB0, true));
        head.box(-1, -2, -6, 2, 1.5f, 3, litP(0x4A4038, 3));                                       // bico em gancho
        head.box(-0.5f, -1.25f, -6.75f, 1, 1.75f, 1, litP(0x4A4038, 3));
        head.box(-0.75f, -0.5f, -5.5f, 1.5f, 0.75f, 2.5f, litP(0x3A3028, 3));
        head.box(-0.5f, -0.75f, -1, 1, 1.25f, 0.5f, soul);                                        // fogo-fátuo atrás do crânio
        featherWing(m.part("wing_r", body, -3.5f, -2, -2), -1, 13, feather, ragged, tip);
        featherWing(m.part("wing_l", body, 3.5f, -2, -2), 1, 13, feather, ragged, tip);
        Part tail = m.part("tail", body, 0, -1, 5);
        for (int k = -2; k <= 2; k++)
            tail.box(k * 1.2f - 0.6f, -0.5f, 0, 1.2f, 0.75f, 5 - Math.abs(k) * 0.5f, ragged);
        for (int s : new int[]{-1, 1})
        {
            Part leg = m.part(s < 0 ? "leg_r" : "leg_l", body, s * 2, 4, 1);
            leg.box(-0.5f, 0, -0.5f, 1, 6, 1, (f, x, y, w, h) -> y % 2 == 0 ? noise(0xC8C0A8, 3) : noise(0xA8A088, 3));
            leg.box(-0.5f, 5.5f, -2.5f, 1, 0.5f, 3, bone);
            leg.box(-1.5f, 5.5f, -2, 1, 0.5f, 2, bone);
            leg.box(0.5f, 5.5f, -2, 1, 0.5f, 2, bone);
            leg.box(-0.5f, 5.5f, -3, 1, 0.5f, 0.5f, solid(0x1A1410, 2));
        }
        return m;
    }

    // =====================================================================
    // Natureza: Javali de Musgo — javali peludo coberto de musgo, cogumelos e flores, presas de raiz.
    // =====================================================================
    static Model mossBoar()
    {
        Model m = new Model("moss_boar", "MossBoar", 128, 128);
        Painter hair = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(0x3A2A1E, 3);
            if (f == Face.TOP || y < 2) return (x + y) % 2 == 0 ? lit(f, y, h, 0x4A8A30, 6) : lit(f, y, h, 0x3A7A28, 6);
            return (x * 3 + y) % 5 == 0 ? noise(0x4A3222, 3) : lit(f, y, h, 0x5A3E2A, 4);
        };
        Painter moss = (f, x, y, w, h) -> noise((x + y) % 2 == 0 ? 0x5A9A38 : 0x4A8A30, 6);
        Painter hide = litP(0x5A3E2A, 4);
        Painter tusk = (f, x, y, w, h) -> y == 0 ? noise(0xF0E8D0, 2) : lit(f, y, h, 0xD8C8A0, 3);
        Painter root = litP(0x6A4A30, 4);
        Painter cap = (f, x, y, w, h) -> f == Face.TOP && (x + y) % 3 == 0 ? noise(0xF0E8E0, 2) : lit(f, y, h, 0xC83A2A, 4);
        Part body = m.part("body", null, 0, 15, 0);
        body.box(-4.5f, -4, -7, 9, 8, 14, hair);
        body.box(-5, -4.5f, -6, 10, 5, 6, fringe(hair));                                          // corcova peluda
        body.box(-4, -4.75f, -2, 8, 1, 7, moss);
        // Cardos, cogumelos e flores pelo lombo.
        for (int k = 0; k < 5; k++)
            body.box(-0.5f, -6.5f + (k % 2) * 0.5f, -5.5f + k * 2.5f, 1, 2, 1, solid(0x2A5A1A, 4));
        body.box(-3.5f, -5.25f, 1, 0.75f, 1, 0.75f, solid(0xE8E0D0, 2));                          // cogumelo
        body.box(-4.25f, -6, 0.25f, 2.25f, 0.75f, 2.25f, cap);
        body.box(2.25f, -5.25f, 3, 0.75f, 0.75f, 0.75f, solid(0xE8E0D0, 2));
        body.box(1.5f, -5.75f, 2.25f, 2, 0.6f, 2, cap);
        int[] petals = {0xE06AA0, 0xF0E06A, 0xA06AE0};
        for (int k = 0; k < 3; k++)
        {
            body.box(-2.5f + k * 2.5f, -5.5f, -4 + k * 3, 1, 0.75f, 1, solid(petals[k], 3));
            body.box(-2.25f + k * 2.5f, -5.75f, -3.75f + k * 3, 0.5f, 0.5f, 0.5f, solid(0xF0D040, 2));
        }
        // Cipós caindo pelos lados.
        for (int s : new int[]{-1, 1})
            for (int k = 0; k < 3; k++)
                body.box(s < 0 ? -4.75f : 4.25f, -3.5f, -4 + k * 4, 0.5f, 4 + k % 2 * 2, 0.5f, solid(0x3A7A28, 4));
        Part head = m.part("head", body, 0, 0, -7);
        head.box(-3.5f, -3, -6, 7, 6, 6, hair);
        head.box(-3.75f, -3.5f, -5, 7.5f, 2, 4, fringe(moss));                                    // franja de musgo
        head.box(-2, -0.5f, -9, 4, 3.5f, 3, (f, x, y, w, h) -> f == Face.FRONT && y == 1 && (x == 1 || x == 2) ? 0x1A100A : lit(f, y, h, 0x8A6A5A, 4));   // focinho com narinas
        for (int s : new int[]{-1, 1})
        {
            head.box(s < 0 ? -3.75f : 2.75f, 1, -8.5f, 1, 2.5f, 1, tusk);                          // presas curvas
            head.box(s < 0 ? -4 : 3, -0.75f, -9.25f, 1, 2, 1, tusk);
            head.box(s < 0 ? -4.25f : 3.25f, -1.75f, -9, 1, 1.25f, 1, tusk);
            head.box(s < 0 ? -3.75f : 2.75f, -1.5f, -5, 1, 1, 1, eye(0xD8FF6A, 0x203010, true));
            head.box(s < 0 ? -4.5f : 3, -4, -2, 1.5f, 2, 1, (f, x, y, w, h) -> f == Face.FRONT ? noise(0xB08070, 3) : hide.paint(f, x, y, w, h));   // orelhas
        }
        // Barba de raízes debaixo do queixo.
        for (int k = 0; k < 4; k++)
            head.box(-1.75f + k * 1.1f, 3, -6 + k % 2, 0.5f, 2 + k % 2, 0.5f, root);
        Part tail = m.part("tail", body, 0, -3, 7);
        tail.box(-0.5f, 0, 0, 1, 4, 1, hide);
        tail.box(-1, 3.5f, -0.25f, 2, 1.5f, 1.5f, moss);
        legs(m, body, 3, 4, 5, 3, 5, hide, solid(0x2A1E16, 2));
        return m;
    }

    // =====================================================================
    // Luz: Sentinela de Vitral — golem de vitrais com moldura de ouro, rosácea no peito e uma lente.
    // =====================================================================
    static Model glassSentinel()
    {
        Model m = new Model("glass_sentinel", "GlassSentinel", 128, 128);
        int[] tint = {0xE0B040, 0xC0503A, 0x4A90C8, 0xE8E0B0, 0x6AB04A};
        Painter glass = (f, x, y, w, h) -> {
            if (x % 3 == 0 || y % 3 == 0) return noise(0x3A3020, 2);                              // chumbo do vitral
            return glow(tint[Math.floorMod(x / 3 + (y / 3) * 2 + f.ordinal(), tint.length)]);
        };
        Painter gold = (f, x, y, w, h) -> (x + y) % 4 == 0 ? noise(0xF0D070, 2) : lit(f, y, h, 0xC8A040, 4);
        Painter dark = litP(0x5A4A2A, 3);
        Painter light = (f, x, y, w, h) -> glow(0xFFF8C0);
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-5, -8, -3, 10, 9, 6, glass);
        // Moldura de ouro do vitral.
        body.box(-5.5f, -9, -3.5f, 11, 1.5f, 7, gold);
        body.box(-4, 1, -2.5f, 8, 2, 5, gold);
        body.box(-5.5f, -8, -3.25f, 1, 9, 1, gold);
        body.box(4.5f, -8, -3.25f, 1, 9, 1, gold);
        body.box(-0.5f, -8, -3.25f, 1, 9, 0.5f, gold);
        // A rosácea no peito.
        for (int k = 0; k < 10; k++)
        {
            double a = k * Math.PI / 5;
            body.box((float) (Math.cos(a) * 2.5) - 0.5f, -4.5f + (float) (Math.sin(a) * 2.5) - 0.5f, -3.5f, 1, 1, 0.5f, k % 2 == 0 ? gold : light);
        }
        body.box(-1, -5.5f, -3.75f, 2, 2, 0.75f, glowing(0xFFE070));
        // Ombreiras com pontas.
        for (int s : new int[]{-1, 1})
        {
            body.box(s < 0 ? -8 : 5, -10, -2.5f, 3, 2.5f, 5, gold);
            body.box(s < 0 ? -7.25f : 5.75f, -12, -0.5f, 1.5f, 2, 1, gold);
            body.box(s < 0 ? -7 : 6, -12.75f, -0.25f, 1, 0.75f, 0.5f, light);
        }
        // Cacos de vitral flutuando nas costas.
        body.box(-3.5f, -11, 4, 2, 3, 0.5f, glass);
        body.box(1.5f, -12, 4.25f, 2, 2.5f, 0.5f, glass);
        body.box(-0.75f, -13, 4.5f, 1.5f, 2, 0.5f, glass);
        Part head = m.part("head", body, 0, -9, 0);
        head.box(-3, -6, -3, 6, 6, 6, gold);
        head.box(-2.5f, -8, -2.5f, 5, 2, 5, gold);                                                // arco gótico
        head.box(-1.5f, -9.5f, -1.5f, 3, 1.5f, 3, gold);
        head.box(-2, -5, -3.5f, 4, 4, 1, (f, x, y, w, h) -> {                                     // a lente
            if (f != Face.FRONT) return noise(0x5A4A2A, 2);
            boolean rim = x == 0 || y == 0 || x == w - 1 || y == h - 1;
            return glow(rim ? 0xFFE070 : (x == 1 || x == 2) && (y == 1 || y == 2) ? 0xFFFFFF : 0xFFF8C0);
        });
        head.box(-3.25f, -5, -2, 0.5f, 3, 4, dark);
        head.box(2.75f, -5, -2, 0.5f, 3, 4, dark);
        // Coroa de três torres.
        head.box(-0.75f, -12, -0.75f, 1.5f, 2.5f, 1.5f, light);
        head.box(-2.5f, -10.5f, -0.5f, 1, 1.5f, 1, light);
        head.box(1.5f, -10.5f, -0.5f, 1, 1.5f, 1, light);
        for (int s : new int[]{-1, 1})
        {
            Part arm = m.part(s < 0 ? "arm_r" : "arm_l", body, s * 6.5f, -7, 0);
            arm.box(-1.5f, -1, -1.5f, 3, 6, 3, glass);
            arm.box(-1.75f, 4, -1.75f, 3.5f, 1, 3.5f, gold);                                       // cotovelo
            arm.box(-1.5f, 5, -1.5f, 3, 4, 3, glass);
            arm.box(-2, 8.5f, -2, 4, 2, 4, gold);                                                  // mão
            for (int k = 0; k < 3; k++)
                arm.box(-1.5f + k * 1.1f, 10.5f, -1.75f, 0.75f, 1.5f, 0.75f, gold);               // dedos
            Part leg = m.part(s < 0 ? "leg_r" : "leg_l", body, s * 2.5f, 3, 0);
            leg.box(-1.5f, 0, -1.5f, 3, 4.5f, 3, glass);
            leg.box(-1.75f, 4.5f, -1.75f, 3.5f, 1, 3.5f, gold);                                    // joelho
            leg.box(-1.5f, 5.5f, -1.5f, 3, 2.5f, 3, gold);
            leg.box(-2, 8, -2.75f, 4, 1, 4.5f, gold);                                               // pé
        }
        return m;
    }

    // =====================================================================
    // Ar: Raia Celeste — arraia que plana no vento, com marcas de nuvem, lobos na cabeça e fitas no rabo.
    // =====================================================================
    static Model skyRay()
    {
        Model m = new Model("sky_ray", "SkyRay", 128, 128);
        Painter top = (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise((x + y) % 2 == 0 ? 0xF0F4FF : 0xE0E8F8, 2);
            int r = Math.floorMod(x * 3 + y * 7, 13);
            if (r == 0) return glow(0xE8FFFF);                                                     // estrelinhas
            if (r < 3 && f == Face.TOP) return noise(0xD8ECFF, 3);                                 // marcas de nuvem
            return lit(f, y, h, (x / 2 + y / 2) % 2 == 0 ? 0x6A9AC8 : 0x5A8ABA, 4);
        };
        Painter edge = (f, x, y, w, h) -> glow(x % 2 == 0 ? 0xC8F8FF : 0x8AD8FF);
        Painter cloud = (f, x, y, w, h) -> glow(f == Face.TOP ? 0xFFFFFF : 0xE0F0FF);
        Part body = m.part("body", null, 0, 12, 0);
        body.box(-4, -1.5f, -6, 8, 3, 12, top);
        body.box(-3, -2, -4, 6, 0.75f, 8, top);                                                  // dorso elevado
        body.box(-0.5f, -2.5f, -3, 1, 0.75f, 7, edge);                                            // crista
        body.box(-3, -1, -7.5f, 6, 2, 2, top);
        // Lobos da cabeça, como chifres macios.
        for (int s : new int[]{-1, 1})
        {
            body.box(s < 0 ? -3.5f : 2, -0.75f, -10, 1.5f, 1.5f, 3, top);
            body.box(s < 0 ? -3.25f : 2.25f, -0.25f, -10.5f, 1, 1, 0.75f, edge);
            body.box(s < 0 ? -4.25f : 3.25f, -1.25f, -6.5f, 1, 1, 1, eye(0x101828, 0xFFFFFF, true));
        }
        for (int k = 0; k < 4; k++)                                                                // guelras embaixo
            body.box(-2.5f + k * 1.5f, 1.25f, -3, 0.5f, 0.5f, 1.5f, solid(0x4A6A90, 2));
        for (int s : new int[]{-1, 1})
        {
            Part w = m.part(s < 0 ? "wing_r" : "wing_l", body, s * 4, 0, 0);
            w.box(s < 0 ? -8 : 0, -1, -5, 8, 2, 10, top);
            w.box(s < 0 ? -8 : 0, -0.5f, 5, 8, 1, 1, edge);                                        // borda de trás
            w.box(s < 0 ? -6 : 2, 1, -3, 4, 1.5f, 3, cloud);                                       // nuvenzinha debaixo da asa
            Part tip = m.part(s < 0 ? "wing_tip_r" : "wing_tip_l", w, s * 8, 0, 0);
            tip.box(s < 0 ? -6 : 0, -0.5f, -3, 6, 1, 6, top);
            tip.box(s < 0 ? -7 : 6, -0.25f, -1.5f, 1, 0.5f, 3, edge);
            tip.box(s < 0 ? -6 : 0, -0.25f, 3, 6, 0.5f, 1, edge);
        }
        Part tail = m.part("tail", body, 0, 0, 6);
        tail.box(-0.75f, -0.75f, 0, 1.5f, 1.5f, 8, top);
        tail.box(-2.5f, -0.25f, 1, 1.5f, 0.5f, 5, edge);                                           // fitas
        tail.box(1, -0.25f, 1, 1.5f, 0.5f, 5, edge);
        Part tail2 = m.part("tail_tip", tail, 0, 0, 8);
        tail2.box(-0.5f, -0.5f, 0, 1, 1, 8, top);
        tail2.box(-1.5f, -0.25f, 6, 3, 0.5f, 3, glowing(0xE8FFFF));
        tail2.box(-0.75f, -0.75f, 8.5f, 1.5f, 1.5f, 1.5f, glowing(0xFFFFFF));
        return m;
    }
}

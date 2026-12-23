import java.io.File;

/**
 * Quorvath, o Devorador: o patrono do pacto dos sete fragmentos. Uma fera magra de corpo listrado de osso e tinta,
 * cauda comprida com franja vermelha, asas rasgadas de mariposa, garras carmesim e, no lugar da cabeça, quatro cabeças cinzentas de cão
 * apertadas em volta do buraco da goela, com os dentes na borda de dentro; um jabô branco com contas vermelhas no peito. Também o grimório escuro
 * em que ele se transforma no chão.
 *
 * Uso (na pasta do projeto):
 *   javac -encoding UTF-8 -d build/tools tools/MobKit.java tools/Weapons.java tools/Quorvath.java
 *   java -cp build/tools Quorvath src/main/resources/assets/magick/textures src/main/java/com/yanonami/magick/client/mesh [prévias]
 */
public class Quorvath extends Weapons
{
    static final int INK = 0x0C0A10, INK_L = 0x241C2C, BONE = 0xECE6DA, BONE_D = 0xB8AE9C, CRIMSON = 0xB0122A, CRIMSON_L = 0xE8304A,
            WING = 0x16241A, WING_L = 0x24382A, GRAY = 0x8C94A0, GRAY_D = 0x5E6672, GUM = 0x5A0A18, TOOTH = 0xF0E6C8;

    public static void main(String[] args) throws Exception
    {
        File textures = new File(args[0]), java = new File(args[1]), prev = args.length > 2 ? new File(args[2]) : null;
        m = new Model("quorvath", "Quorvath", 256, 256);
        serial = 0;
        beast(m.part("all", null, 0, 0, 0));
        build(m, textures, java, prev);
        m = new Model("quorvath_book", "QuorvathBook", 128, 64);
        serial = 0;
        book(m.part("all", null, 0, 0, 0));
        build(m, textures, java, prev);
    }

    // ---------- pinturas ----------

    /** Listras pretas atravessando o osso branco; a barriga escorre em tinta preta. */
    static Painter stripes(int seed)
    {
        return (f, x, y, w, h) -> {
            if (f == Face.BOTTOM) return noise(INK, 3);
            boolean side = f == Face.SIDE_A || f == Face.SIDE_B;
            if (side && y > h * 0.62 + Math.floorMod(x * 5 + seed, 3)) return noise(INK, 3);
            int along = f == Face.TOP ? y : x, across = f == Face.TOP ? x : y;
            int k = Math.floorMod(along + seed + (across * 3 + seed) % 2 + across / 3, 6);
            if (k < 2) return noise(INK_L, 3);
            if (Math.floorMod(x * 11 + y * 7 + seed, 47) == 0) return glow(CRIMSON_L);
            return noise(k == 5 ? BONE_D : BONE, 3);
        };
    }

    static final Painter INKY = (f, x, y, w, h) -> Math.floorMod(x * 7 + y * 3, 29) == 0 ? glow(0x6A1030) : noise(f == Face.TOP ? INK_L : INK, 3);
    static final Painter FANG = (f, x, y, w, h) -> noise(mix(TOOTH, 0xB89A6A, y / (double) Math.max(1, h - 1)), 4);
    static final Painter RFANG = (f, x, y, w, h) -> noise(mix(0xB89A6A, TOOTH, y / (double) Math.max(1, h - 1)), 4);
    static final Painter CLAW = glowing(0x8A0E22, CRIMSON_L, 0xF0508A, 0xC878F8);
    static final Painter FRINGE = glowing(0x7A0A1C, CRIMSON, CRIMSON_L);

    static final Painter MAW = (f, x, y, w, h) -> f == Face.TOP ? noise(Math.floorMod(x + y * 2, 5) == 0 ? CRIMSON : GUM, 6)
            : f == Face.FRONT && y == 0 ? noise(0xF0D070, 6) : INKY.paint(f, x, y, w, h);

    static Painter fur(int seed)
    {
        return (f, x, y, w, h) -> noise(Math.floorMod(x * 5 + y * 3 + seed, 7) == 0 ? GRAY_D : f == Face.TOP ? 0xA2AAB6 : GRAY, 4);
    }

    /**
     * Asa rasgada de mariposa, na face larga: verde quase preto, faixa vermelha, nervuras e pintas de osso na ponta.
     * "out" diz para que lado de x fica a ponta (+1 ou -1); "lower" é a asa de baixo, que cai em fitas.
     */
    static Painter wing(int out, boolean lower)
    {
        return (f, x, y, w, h) -> {
            double u = out > 0 ? x / (double) (w - 1) : 1 - x / (double) (w - 1), v = y / (double) (h - 1);
            boolean keep = lower ? (u < 0.85 - 0.55 * v || (Math.floorMod((int) (u * 10), 4) == 1 && u < 0.7))
                    : v < 1 - 0.78 * u && !(v > 0.82 - 0.75 * u && Math.floorMod(x * 7 + 3, 5) < 2);
            if (!keep) return CLEAR;
            if (f != Face.FRONT && f != Face.BACK) return noise(WING, 3);
            if (lower ? u < 0.22 && Math.floorMod(y, 4) == 1 : Math.abs(u - 0.5 - 0.25 * v) < 0.07) return noise(f == Face.FRONT ? CRIMSON : 0x7A0A1C, 6);
            if (Math.floorMod(x + y * 2, 7) == 0 || Math.floorMod(x * 2 - y, 9) == 0) return 0x070A08;
            if (!lower && u > 0.82 && Math.floorMod(x + y, 3) == 0) return noise(BONE, 4);
            return noise(v < 0.15 ? WING_L : WING, 4);
        };
    }

    // ---------- Quorvath ----------

    static void beast(Part all)
    {
        Part body = named("body", all, 0, 7, 0, 0, 0, 0);
        body.box(-6, -5, -12, 12, 10, 24, 0f, stripes(0));
        body.box(-5, -6, -10, 10, 1, 19, 0f, stripes(3));
        // Ombros mais altos (fera de caça) e as costelas aparecendo pelo lado.
        body.box(-6.5f, -6, -12, 13, 6, 8, 0.1f, stripes(5));
        for (int s : new int[] {-1, 1})
            for (int i = 0; i < 4; i++)
                at(body, s * 6.2, -1, -6 + i * 3.2, 0, 0, s * -6).box(-0.5f, -2, -0.5f, 1, 5, 1, 0f, (f, x, y, w, h) -> noise(y == 0 ? BONE : BONE_D, 4));
        // A crina vermelha ao longo da espinha, mais comprida no ombro.
        for (int i = 0; i < 9; i++)
        {
            int len = i < 3 ? 6 - i : 3 + (i % 2);
            at(body, (i % 2) * 0.8 - 0.4, -6.5, -10 + i * 2.4, -40 + i * 2, 0, (i % 2 == 0 ? 1 : -1) * 8).box(-0.5f, -len, -1, 1, len, 2, 0f, FRINGE);
        }
        // Tinta pingando da barriga.
        for (int i = 0; i < 6; i++)
            at(body, -4 + (i * 5) % 9, 5, -8 + i * 3.4, 0, 0, 0).box(-0.5f, 0, -0.5f, 1, 1 + i % 3, 1, 0f, INKY);
        // O jabô branco de babados no peito, com o colar de contas vermelhas.
        Part jabot = at(body, 0, -2, -12.2, 0, 0, 0);
        for (int i = 0; i < 3; i++)
            jabot.box(-3.5f + i * 0.5f, -1 + i * 2.2f, -1 - i * 0.2f, 7 - i, 3, 2, i * 0.01f, (f, x, y, w, h) -> noise(y == 0 ? 0xFFFFFF : x % 2 == 0 ? 0xE4E0DA : 0xF4F2EE, 3));
        for (int i = 0; i < 6; i++)
            { int b = i; at(jabot, Math.sin(i * 0.9) * 2, -0.5 + i * 1.2, -2.6, 0, 0, 0).box(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.15f, (f, x, y, w, h) -> glow(b % 2 == 0 ? 0xD01428 : 0xF04050)); }

        Part neck = named("neck", body, 0, -3, -11, 32, 0, 0);
        up(neck, 9, 9, 8, 0f, stripes(7));
        // Sem cabeça própria: quatro cabeças de cão apertadas umas nas outras, e no meio delas o buraco da goela,
        // com os dentes saindo da borda de dentro de cada cabeça.
        Part head = named("head", neck, 0, -9, -1, -32, 0, 0);
        head.box(-3, -3, 0, 6, 6, 2, 0f, (f, x, y, w, h) -> Math.hypot(x - 2.5, y - 2.5) < 1.5 ? glow(0x6A0A1A) : noise(0x0C0206, 2));
        // O ponto da goela (para onde os patronos são puxados na cerimônia).
        named("jaw", head, 0, 0, 0, 0, 0, 0);
        double[][] heads = {{-4.5, -4.5, -8, -18, 6}, {4.5, -4.5, -8, 18, -6}, {-4.5, 4.5, 8, -18, -6}, {4.5, 4.5, 8, 18, 6}};
        for (int i = 0; i < 4; i++)
        {
            int hi = i;
            double[] h = heads[i];
            int sx = h[0] < 0 ? -1 : 1, sy = h[1] < 0 ? -1 : 1;
            Part sh = named("sidehead" + i, head, h[0], h[1], -1, h[2], h[3], h[4]);
            sh.box(-3.5f, -3, -7, 7, 6, 8, 0f, (f, x, y, w, hh) -> {
                if (f == Face.FRONT && y == 1 && (x == 1 || x == 5)) return glow(0xFFFFFF);
                if (f == Face.FRONT && (y == 2 || y == 1) && (x == 1 || x == 5 || x == 2 && y == 2 || x == 4 && y == 2)) return 0x08080C;
                return fur(hi).paint(f, x, y, w, hh);
            });
            // Focinho curto e o queixinho que morde o ar.
            sh.box(-2, -0.5f, -9.5f, 4, 2, 3, 0f, (f, x, y, w, hh) -> f == Face.FRONT && y == 0 && (x == 1 || x == 2) ? 0x121218 : fur(hi + 3).paint(f, x, y, w, hh));
            Part sj = named("sidejaw" + i, sh, 0, 1.5, -2, 0, 0, 0);
            sj.box(-2, 0, -7.5f, 4, 1, 6, 0f, (f, x, y, w, hh) -> f == Face.TOP ? noise(GUM, 6) : fur(hi + 5).paint(f, x, y, w, hh));
            // Orelhas pontudas para fora.
            for (int k : new int[] {-1, 1})
                at(sh, k * 2.2, -3, -2, -12, 0, (k + sx) * 14).box(-1, -5, -0.5f, 2, 5, 1, 0f,
                        (f, x, y, w, hh) -> f == Face.FRONT && y > 0 && x == (k < 0 ? 1 : 0) ? noise(0x3A3E48, 4) : fur(9).paint(f, x, y, w, hh));
            // A fileira de dentes na borda de dentro (virada para o buraco), em três fundos.
            for (int d = 0; d < 3; d++)
            {
                double z = -6.5 + d * 2.2;
                int len = d == 0 ? 3 : 2;
                for (int k = 0; k < 3; k++)
                {
                    // Na lateral de dentro (x) e na borda de dentro (y).
                    at(sh, -sx * 3.5, -2 + k * 2, z, 0, 0, 0).box(sx < 0 ? 0 : -len, -0.5f, -0.5f, len, 1, 1, 0f, d == 0 ? FANG : RFANG);
                    at(sh, -2 + k * 2, -sy * 3, z, 0, 0, 0).box(-0.5f, sy < 0 ? 0 : -len, -0.5f, 1, len, 1, 0f, d == 0 ? FANG : RFANG);
                }
            }
        }
        // Asas de mariposa rasgadas, duas de cada lado.
        for (int s : new int[] {-1, 1})
        {
            String n = s < 0 ? "r" : "l";
            Part w1 = named("wing_" + n, body, s * 5.5, -6, -5, 0, s * 25, s * -28);
            w1.box(s > 0 ? 0 : -28, -16, -0.5f, 28, 17, 1, 0f, wing(s, false));
            Part w2 = named("wing2_" + n, body, s * 5.5, -5, -1, 0, s * 35, s * 20);
            w2.box(s > 0 ? 0 : -20, -1, -0.5f, 20, 16, 1, 0f, wing(s, true));
        }
        // Pernas de tinta; as da frente acabam em garras compridas carmesim.
        double[][] legs = {{-4.5, 3, -8}, {4.5, 3, -8}, {-4.5, 3, 8}, {4.5, 3, 8}};
        String[] ln = {"fr", "fl", "br", "bl"};
        for (int i = 0; i < 4; i++)
        {
            boolean front = i < 2;
            Part leg = named("leg_" + ln[i], body, legs[i][0], legs[i][1], legs[i][2], front ? -10 : 18, 0, 0);
            leg.box(-2, -1, front ? -2 : -3, 4, 7, front ? 4 : 6, 0f, front ? INKY : stripes(11 + i));
            Part shin = named("shin_" + ln[i], leg, 0, 5.6, 0, front ? 10 : -18, 0, 0);
            shin.box(-1.5f, 0, -1.5f, 3, 7, 3, 0f, INKY);
            shin.box(-2, 6, -3, 4, 1, 4, 0f, INKY);
            for (int k = 0; k < (front ? 4 : 3); k++)
                at(shin, -1.5 + k * (front ? 1 : 1.5), 6.5, -2.5, front ? -70 : -80, 0, 0).box(-0.5f, -0.5f, -0.5f, 1, front ? 5 : 3, 1, 0f, CLAW);
        }
        // A cauda: oito gomos, curvando para cima, com faixas pretas e a franja vermelha crescendo para a ponta.
        Part tail = named("tail0", body, 0, -2, 11.5, 12, 0, 0);
        int[] widths = {6, 6, 5, 5, 4, 4, 3, 2};
        for (int i = 0; i < widths.length; i++)
        {
            if (i > 0)
                tail = named("tail" + i, tail, 0, 0, 5.6, 14, 0, 0);
            int w = widths[i], seg = i;
            tail.box(-w / 2f, -w / 2f, 0, w, w, 6, -i * 0.005f, (f, x, y, ww, hh) -> {
                if (f == Face.BOTTOM) return noise(INK, 3);
                return Math.floorMod((f == Face.TOP ? y : x) + seg * 2, 4) < 1 ? noise(INK_L, 3) : noise(seg > 5 ? 0xD8D0C4 : BONE, 3);
            });
            if (i >= 2)
                for (int k = 0; k < 2; k++)
                    at(tail, (k == 0 ? -1 : 1) * 0.5, -w / 2.0, 1.5 + k * 2.5, -35, 0, (k == 0 ? -1 : 1) * 12).box(-0.5f, -(2 + i / 2), -0.5f, 1, 2 + i / 2, 1, 0f, FRINGE);
        }
        at(tail, 0, 0, 5.5, 0, 0, 0).box(-1.5f, -1.5f, 0, 3, 3, 3, 0f, FRINGE);
    }

    // ---------- o grimório ----------

    static final Painter LEATHER = (f, x, y, w, h) -> {
        if (Math.floorMod(x * 3 + y * 5, 13) == 0) return glow(0x8A1028);
        return noise(f == Face.TOP ? 0x1A1220 : 0x0C080E, 3);
    };

    /** Folhas amareladas e escuras na borda, com linhas de escrita vermelha (direita) ou o sigilo da máscara (esquerda). */
    static Painter pages(boolean sigil)
    {
        return (f, x, y, w, h) -> {
            if (f != Face.TOP)
                return noise(Math.floorMod(y, 2) == 0 ? 0x3A3036 : 0x4A3E44, 3);
            if (x == 0 || y == 0 || x == w - 1 || y == h - 1) return noise(0x1A141C, 3);
            if (sigil)
            {
                double d = Math.hypot(x - (w - 1) / 2.0, y - (h - 1) / 2.0);
                if (Math.abs(d - 3.6) < 0.5) return glow(CRIMSON);
                if (d < 1.2) return glow(0xF8E8FF);
                if (Math.abs(x - (w - 1) / 2.0) < 0.6 && d < 5.5 || Math.abs(y - (h - 1) / 2.0) < 0.6 && d < 5.5) return glow(0x8A0E22);
            }
            else if (y % 2 == 0 && x > 1 && x < w - 2 && Math.floorMod(x * 7 + y * 3, 5) != 0) return glow(0x9A1028);
            return noise(0x2E2630, 3);
        };
    }

    static void book(Part all)
    {
        Part base = named("base", all, 0, 22, 0, 0, 0, 0);
        // Duas capas abertas, um pouco inclinadas para cima, e os blocos de páginas por cima delas.
        for (int s : new int[] {-1, 1})
        {
            Part cover = named(s > 0 ? "cover_l" : "cover_r", base, 0, 0, 0, 0, 0, s * -8);
            cover.box(s > 0 ? 0 : -11, -1, -8, 11, 1, 16, 0f, LEATHER);
            cover.box(s > 0 ? 0.5f : -10.5f, -3, -7.5f, 10, 2, 15, 0f, pages(s > 0));
            // Garras de osso nos cantos e os dentes na borda da capa.
            for (int z : new int[] {-1, 1})
                at(cover, s * 10.5, -1, z * 7.5, 0, 0, 0).box(-1, -1.5f, -1, 2, 2, 2, 0f, (f, x, y, w, h) -> noise(y == 0 ? BONE : BONE_D, 4));
            for (int k = 0; k < 5; k++)
                at(cover, s * 11.2, -0.5, -5 + k * 2.5, 0, 0, s * -80).box(-0.5f, -1.5f, -0.5f, 1, 2, 1, 0f, FANG);
        }
        // A lombada de vértebras e a fita vermelha caindo.
        for (int i = 0; i < 6; i++)
            at(base, 0, -0.5, -7 + i * 2.8, 0, 0, 0).box(-1, -1.5f, -1, 2, 2, 2, 0f, (f, x, y, w, h) -> noise(f == Face.TOP ? BONE : BONE_D, 4));
        named("ribbon", base, 0.5, -2.5, 7, 70, 0, 0).box(-0.5f, 0, -0.5f, 1, 9, 1, 0f, (f, x, y, w, h) -> noise(y > h - 2 ? 0xE8304A : CRIMSON, 5));
        // A folha que vira sozinha.
        Part page = named("page", base, 0, -3.1, 0, 0, 0, 0);
        page.box(0, -0.5f, -7, 10, 1, 14, 0f, pages(false));
        // A pequena máscara de Quorvath flutuando sobre o livro, vigiando.
        Part mask = named("mask", base, 0, -10, 0, 0, 0, 0);
        mask.box(-3, -3, -1, 6, 5, 2, 0f, (f, x, y, w, h) -> {
            if (f != Face.FRONT) return noise(BONE_D, 3);
            if (y == 0 && (x == 2 || x == 3)) return glow(CRIMSON_L);
            if (y == 1 && (x == 1 || x == 4)) return glow(0xF8F0FF);
            if (y == 3) return x % 2 == 0 ? noise(0xF0D070, 5) : 0x0A0408;
            return noise(BONE, 3);
        });
    }
}

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Gera a textura do Golem de Sopa (64x64, layout de caixas do Minecraft), a camada dos olhos
 * brilhantes e o ícone do efeito Queimadura. As caixas aqui espelham as de SoupGolemModel.
 * Uso: java tools/SoupGolemTextures.java src/main/resources/assets/magick/textures
 */
public class SoupGolemTextures
{
    enum Face { TOP, BOTTOM, SIDE_A, FRONT, SIDE_B, BACK }

    interface Painter { int paint(Face f, int x, int y, int w, int h); }

    static final Random R = new Random(1234);
    static BufferedImage img = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
    static BufferedImage eyes = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);

    // Paleta
    static final int IRON = 0x34343B, IRON_LIGHT = 0x4C4C56, IRON_DARK = 0x222227;
    static final int SOUP = 0xC24A22, SOUP_LIGHT = 0xE0743A, SOUP_DARK = 0x86301A;
    static final int CLOTH = 0xE6DCC4, CLOTH_SHADE = 0xC9BC9E, STRIPE = 0xA8322A;
    static final int MITT = 0xE4CF9A, MITT_LINE = 0xB89A62;

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        // Panela (corpo): ferro com manchas e escorridos de sopa descendo da borda.
        box(0, 0, 10, 6, 9, (f, x, y, w, h) -> {
            if (f == Face.TOP) return IRON_DARK;
            if (f == Face.BOTTOM) return shade(IRON_DARK, -8);
            int c = noise(IRON, 7);
            if (y == h - 1) c = shade(c, -10);
            if (y == 0) c = shade(c, 10);
            if (y == 1 && x % 4 != 3) c = shade(c, 6); // brilho do ferro
            if (drip(x * 7 + f.ordinal() * 13, y, 3)) c = noise(y < 2 ? SOUP : SOUP_DARK, 10);
            if (R.nextInt(30) == 0) c = noise(SOUP_DARK, 8); // respingos
            if ((x == 1 || x == w - 2) && y == 2 && f != Face.TOP) c = IRON_LIGHT; // rebites
            return c;
        });
        // Borda da panela: ferro claro, com sopa transbordando.
        box(0, 16, 11, 1, 10, (f, x, y, w, h) -> {
            if (f == Face.TOP) {
                boolean edge = x == 0 || y == 0 || x == w - 1 || y == h - 1;
                return edge ? noise(IRON_LIGHT, 6) : noise(SOUP, 10);
            }
            int c = noise(IRON_LIGHT, 6);
            if (drip(x * 5 + f.ordinal() * 3, 0, 2)) c = noise(SOUP_LIGHT, 8);
            return c;
        });
        // Interior: a superfície da sopa (com pedaços) e a fresta escura com os olhos.
        box(0, 27, 9, 2, 8, (f, x, y, w, h) -> {
            if (f == Face.TOP) {
                int c = noise(SOUP, 12);
                int r = R.nextInt(14);
                if (r == 0) c = 0xE89030;      // cenoura
                else if (r == 1) c = 0xD8C27A; // batata
                else if (r == 2) c = 0x5E8A3A; // ervas
                else if (r < 5) c = SOUP_LIGHT; // bolhas
                return c;
            }
            if (f == Face.FRONT && y == 0 && (x == 1 || x == 2 || x == 6 || x == 7)) {
                eye(27, x, y);
                return 0xFFE45A;
            }
            return noise(0x131315, 3);
        });
        // Bandana: pano claro amarrado na panela, listra vermelha embaixo, manchas de sopa.
        box(0, 37, 10, 3, 9, (f, x, y, w, h) -> {
            if (f == Face.TOP || f == Face.BOTTOM) return CLOTH_SHADE;
            if (y == h - 1) return noise(STRIPE, 6);
            int c = noise(y == 0 ? CLOTH_SHADE : CLOTH, 5);
            if ((x + y * 3) % 7 == 0) c = shade(c, -12); // dobras
            if (R.nextInt(14) == 0) c = noise(SOUP, 10);
            return c;
        });
        // Tampa: disco de ferro com um anel em relevo e sopa respingada.
        box(0, 49, 11, 1, 10, (f, x, y, w, h) -> {
            if (f == Face.TOP) {
                double dx = x - (w - 1) / 2.0, dy = y - (h - 1) / 2.0;
                double d = Math.sqrt(dx * dx + dy * dy);
                int c = noise(IRON, 6);
                if (d > 3.2 && d < 4.2) c = noise(IRON_LIGHT, 5);
                if (x == 0 || y == 0 || x == w - 1 || y == h - 1) c = IRON_DARK;
                if (R.nextInt(18) == 0) c = noise(SOUP, 10);
                return c;
            }
            if (f == Face.BOTTOM) return IRON_DARK;
            return R.nextInt(6) == 0 ? noise(SOUP, 8) : noise(IRON_LIGHT, 5);
        });
        // Puxador da tampa.
        box(42, 49, 4, 1, 2, (f, x, y, w, h) -> f == Face.TOP ? noise(IRON_LIGHT, 6) : noise(IRON_DARK, 4));
        // Ponta da bandana (triângulo em dois pedaços) e o nó atrás.
        box(42, 52, 4, 2, 1, (f, x, y, w, h) -> y == h - 1 ? noise(STRIPE, 6) : noise(CLOTH, 5));
        box(52, 52, 2, 1, 1, (f, x, y, w, h) -> noise(STRIPE, 6));
        box(42, 55, 2, 2, 1, (f, x, y, w, h) -> noise(CLOTH_SHADE, 6));
        // Pernas: panelinhas com borda e sopa no fundo.
        box(38, 0, 4, 3, 4, (f, x, y, w, h) -> {
            if (f == Face.TOP) return noise(SOUP_DARK, 8);
            if (f == Face.BOTTOM) return IRON_DARK;
            int c = noise(IRON, 6);
            if (y == h - 1) c = shade(c, -10);
            if (drip(x * 11 + f.ordinal(), y, 2) && y < 2) c = noise(SOUP, 8);
            return c;
        });
        box(42, 16, 5, 1, 5, (f, x, y, w, h) -> {
            if (f == Face.TOP) return (x == 0 || y == 0 || x == w - 1 || y == h - 1) ? noise(IRON_LIGHT, 5) : noise(SOUP_DARK, 6);
            return noise(IRON_LIGHT, 5);
        });
        // Luvas acolchoadas (losangos costurados) e o punho de metal com frisos.
        box(38, 27, 3, 5, 3, (f, x, y, w, h) -> {
            if (f == Face.TOP) return MITT_LINE;
            int c = noise(MITT, 5);
            if ((x + y) % 3 == 0 || (x - y + 30) % 3 == 0) c = noise(MITT_LINE, 4);
            if (R.nextInt(12) == 0) c = noise(SOUP, 10);
            if (y == h - 1) c = shade(c, -14);
            return c;
        });
        box(38, 37, 4, 2, 4, (f, x, y, w, h) -> {
            if (f == Face.TOP || f == Face.BOTTOM) return IRON_DARK;
            return y == 0 ? noise(IRON_LIGHT, 4) : noise(0x5C5C66, 4);
        });
        box(58, 37, 1, 2, 1, (f, x, y, w, h) -> noise(MITT, 5));
        // Concha: cabo escuro e a cuia com sopa dentro.
        box(50, 27, 1, 5, 1, (f, x, y, w, h) -> noise(y > 3 ? IRON : IRON_DARK, 4));
        box(38, 9, 3, 2, 3, (f, x, y, w, h) -> {
            if (f == Face.TOP) return noise(SOUP, 10);
            return y == 0 ? noise(IRON_LIGHT, 5) : noise(IRON, 5);
        });
        // Pingos de sopa (caixinhas 1x2x1 na panela).
        box(54, 37, 1, 2, 1, (f, x, y, w, h) -> noise(y == 0 ? SOUP : SOUP_LIGHT, 8));

        ImageIO.write(img, "png", new File(root, "entity/soup_golem.png"));
        ImageIO.write(eyes, "png", new File(root, "entity/soup_golem_eyes.png"));
        ImageIO.write(burnIcon(), "png", new File(root, "mob_effect/burn.png"));
        System.out.println("ok");
    }

    /** Pinta as 6 faces de uma caixa no layout padrão do Minecraft. */
    static void box(int u, int v, int w, int h, int d, Painter p)
    {
        fill(u + d, v, w, d, Face.TOP, p);
        fill(u + d + w, v, w, d, Face.BOTTOM, p);
        fill(u, v + d, d, h, Face.SIDE_A, p);
        fill(u + d, v + d, w, h, Face.FRONT, p);
        fill(u + d + w, v + d, d, h, Face.SIDE_B, p);
        fill(u + d + w + d, v + d, w, h, Face.BACK, p);
    }

    static int curU, curV;

    static void fill(int u, int v, int w, int h, Face f, Painter p)
    {
        curU = u;
        curV = v;
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
                img.setRGB(u + x, v + y, 0xFF000000 | p.paint(f, x, y, w, h));
    }

    static void eye(int unused, int x, int y)
    {
        eyes.setRGB(curU + x, curV + y, 0xFFFFE45A);
    }

    /** Escorrido de sopa: colunas "aleatórias" que descem até um comprimento. */
    static boolean drip(int column, int y, int maxLen)
    {
        int hash = Math.floorMod(column * 73 + 19, 7);
        if (hash > 2) return false;
        return y < Math.min(maxLen, hash + 1) + (hash == 0 ? 1 : 0);
    }

    static int noise(int rgb, int amount)
    {
        return shade(rgb, R.nextInt(amount * 2 + 1) - amount);
    }

    static int shade(int rgb, int delta)
    {
        int r = clamp((rgb >> 16 & 255) + delta), g = clamp((rgb >> 8 & 255) + delta), b = clamp((rgb & 255) + delta);
        return r << 16 | g << 8 | b;
    }

    static int clamp(int c) { return Math.max(0, Math.min(255, c)); }

    /** Ícone 18x18 do efeito: chama de sopa fervente com borda escura. */
    static BufferedImage burnIcon()
    {
        String[] art = {
                "..................",
                "........o.........",
                ".......oyo........",
                "......oyyo...o....",
                "......oyyyo.oyo...",
                ".....oyywyo.oyo...",
                "....oyywwyyooyyo..",
                "....oyywwwyyyyyo..",
                "...oryywwwyyyyro..",
                "...orryywwyyyrro..",
                "...orrryyyyyrrro..",
                "...orrrrryyrrrro..",
                "...odrrrrrrrrrdo..",
                "....oddrrrrrddo...",
                ".....oodddddoo....",
                ".......ooooo......",
                "..................",
                ".................."};
        BufferedImage icon = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 18; y++)
            for (int x = 0; x < 18; x++)
            {
                int c = switch (art[y].charAt(x)) {
                    case 'o' -> 0xFF3A160C;
                    case 'y' -> 0xFFFFB238;
                    case 'w' -> 0xFFFFF0B0;
                    case 'r' -> 0xFFE0561E;
                    case 'd' -> 0xFFA2301A;
                    default -> 0;
                };
                icon.setRGB(x, y, c);
            }
        return icon;
    }
}

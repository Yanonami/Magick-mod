import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Gera textures/gui/skill_web.png (512x512) para a teia de habilidades do livro:
 * <ul>
 *   <li>(0,0) 384x384: o círculo arcano do fundo (dourado, quase transparente), desenhado com 600 unidades de mundo;</li>
 *   <li>(384,0) anel 14 e (400,0) disco 12 dos nós pequenos; (384,16) anel 24 e (410,16) disco 20 dos grandes;
 *   (384,42) anel 30 e (416,42) disco 26 do centro; (384,74) halo 34;</li>
 *   <li>(384,112) os símbolos, 16x16 cada, 8 por linha (ordem em {@link #GLYPHS}, a mesma de SkillTreeScreen.GLYPHS).</li>
 * </ul>
 * Uso: java tools/SkillWebTexture.java src/main/resources/assets/magick/textures
 */
public class SkillWebTexture
{
    static final int GOLD = 0xE2C26A, GOLD_DARK = 0x8A6A30, GOLD_LIGHT = 0xFFE9A8, INK = 0x120C18;
    static BufferedImage img = new BufferedImage(512, 512, BufferedImage.TYPE_INT_ARGB);

    public static void main(String[] args) throws Exception
    {
        web();
        ring(384, 0, 14);
        disc(400, 0, 12);
        ring(384, 16, 24);
        disc(410, 16, 20);
        ring(384, 42, 30);
        disc(416, 42, 26);
        halo(384, 74, 34);
        for (int i = 0; i < GLYPHS.length; i++)
            glyph(384 + (i % 8) * 16, 112 + (i / 8) * 16, GLYPHS[i]);
        File dir = new File(args[0], "gui");
        dir.mkdirs();
        ImageIO.write(img, "png", new File(dir, "skill_web.png"));
    }

    static void px(int x, int y, int rgb, double a)
    {
        if (x < 0 || y < 0 || x >= img.getWidth() || y >= img.getHeight() || a <= 0)
            return;
        a = Math.min(1, a);
        int old = img.getRGB(x, y);
        double oa = ((old >>> 24) & 255) / 255.0, na = a + oa * (1 - a);
        int r = mixc((old >> 16) & 255, (rgb >> 16) & 255, oa, a, na);
        int g = mixc((old >> 8) & 255, (rgb >> 8) & 255, oa, a, na);
        int b = mixc(old & 255, rgb & 255, oa, a, na);
        img.setRGB(x, y, (int) Math.round(na * 255) << 24 | r << 16 | g << 8 | b);
    }

    static int mixc(int o, int n, double oa, double a, double na)
    {
        return na == 0 ? 0 : (int) Math.round((n * a + o * oa * (1 - a)) / na);
    }

    static void circle(double cx, double cy, double r, double w, int rgb, double alpha)
    {
        for (int y = (int) (cy - r - w - 1); y <= cy + r + w + 1; y++)
            for (int x = (int) (cx - r - w - 1); x <= cx + r + w + 1; x++)
            {
                double d = Math.abs(Math.hypot(x + 0.5 - cx, y + 0.5 - cy) - r);
                px(x, y, rgb, Math.max(0, Math.min(1, w / 2 + 0.5 - d)) * alpha);
            }
    }

    static void line(double x0, double y0, double x1, double y1, int rgb, double alpha)
    {
        int n = (int) (Math.hypot(x1 - x0, y1 - y0) * 2);
        for (int i = 0; i <= n; i++)
        {
            double t = i / (double) n;
            px((int) Math.round(x0 + (x1 - x0) * t), (int) Math.round(y0 + (y1 - y0) * t), rgb, alpha);
        }
    }

    /** Fundo: círculos concêntricos, dez raios entre os ramos, runas na borda e um polígono estrelado. */
    static void web()
    {
        double c = 192, k = 384 / 600.0;                       // 1 unidade de mundo = k pixels
        circle(c, c, 290 * k, 2, GOLD, 0.35);
        circle(c, c, 282 * k, 1, GOLD, 0.25);
        circle(c, c, 150 * k, 1, GOLD, 0.16);
        circle(c, c, 60 * k, 1.2, GOLD, 0.22);
        circle(c, c, 28 * k, 1, GOLD, 0.2);
        for (int i = 0; i < 10; i++)
        {
            double a = Math.toRadians(-90 + 36 * i + 18);
            line(c + Math.cos(a) * 60 * k, c + Math.sin(a) * 60 * k, c + Math.cos(a) * 282 * k, c + Math.sin(a) * 282 * k, GOLD, 0.1);
            // Runa (losango vazado) na borda, entre os ramos.
            double rx = c + Math.cos(a) * 286 * k, ry = c + Math.sin(a) * 286 * k;
            circle(rx, ry, 4, 1, GOLD, 0.35);
            px((int) rx, (int) ry, GOLD_LIGHT, 0.5);
        }
        // Estrela de dez pontas ligando os ramos, bem apagada.
        for (int i = 0; i < 10; i++)
        {
            double a0 = Math.toRadians(-90 + 36 * i), a1 = Math.toRadians(-90 + 36 * (i + 3));
            line(c + Math.cos(a0) * 150 * k, c + Math.sin(a0) * 150 * k, c + Math.cos(a1) * 150 * k, c + Math.sin(a1) * 150 * k, GOLD, 0.07);
        }
        // Marcas finas na borda, como um relógio.
        for (int i = 0; i < 120; i++)
        {
            double a = Math.toRadians(i * 3);
            double r0 = 282 * k, r1 = (i % 5 == 0 ? 276 : 279) * k;
            line(c + Math.cos(a) * r0, c + Math.sin(a) * r0, c + Math.cos(a) * r1, c + Math.sin(a) * r1, GOLD, 0.25);
        }
    }

    static void ring(int ox, int oy, int size)
    {
        double c = size / 2.0, outer = c - 0.4, band = Math.max(1.6, size / 9.0);
        for (int y = 0; y < size; y++)
            for (int x = 0; x < size; x++)
            {
                double dx = x + 0.5 - c, dy = y + 0.5 - c, d = Math.hypot(dx, dy);
                if (d > outer)
                    continue;
                int col;
                if (d > outer - 1)
                    col = INK;
                else if (d > outer - 1 - band)
                {
                    double light = d == 0 ? 0.5 : (-dy - dx) / d * 0.5 + 0.5;
                    col = light > 0.72 ? GOLD_LIGHT : light > 0.3 ? GOLD : GOLD_DARK;
                }
                else if (d > outer - 2 - band)
                    col = INK;
                else
                    continue;
                px(ox + x, oy + y, col, Math.min(1, outer - d + 0.5));
            }
    }

    static void disc(int ox, int oy, int size)
    {
        double c = size / 2.0, r = c - 0.3;
        for (int y = 0; y < size; y++)
            for (int x = 0; x < size; x++)
            {
                double dx = x + 0.5 - c, dy = y + 0.5 - c, d = Math.hypot(dx, dy);
                if (d > r)
                    continue;
                double shade = 0.72 + 0.28 * Math.max(0, -dy / r) - 0.12 * Math.max(0, dy / r);
                int v = (int) (255 * Math.min(1, shade));
                px(ox + x, oy + y, v << 16 | v << 8 | v, Math.min(1, r - d + 0.5));
            }
    }

    static void halo(int ox, int oy, int size)
    {
        double c = size / 2.0;
        for (int y = 0; y < size; y++)
            for (int x = 0; x < size; x++)
            {
                double d = Math.hypot(x + 0.5 - c, y + 0.5 - c);
                if (d < c)
                    px(ox + x, oy + y, 0xFFFFFF, Math.pow(1 - d / c, 1.6));
            }
    }

    /** Símbolo 11x11 ('#' cheio, '+' meio-tom) centrado na casa 16x16, branco para ser tingido. */
    static void glyph(int ox, int oy, String[] rows)
    {
        for (int y = 0; y < rows.length; y++)
            for (int x = 0; x < rows[y].length(); x++)
            {
                char ch = rows[y].charAt(x);
                if (ch == '#')
                    px(ox + 2 + x, oy + 2 + y, 0xFFFFFF, 1);
                else if (ch == '+')
                    px(ox + 2 + x, oy + 2 + y, 0xFFFFFF, 0.55);
            }
    }

    static final String[][] GLYPHS = {
            { // 0 dmg: espada
                    "         ##", "        ###", "       ### ", "      ###  ", "  +  ###   ", "  ++###    ",
                    "   ###     ", "   ##+     ", "  #  ++    ", " #         ", "#          "},
            { // 1 mana: gota
                    "     #     ", "     #     ", "    ###    ", "    ###    ", "   #####   ", "  ###+###  ",
                    "  ##+####  ", "  ##+####  ", "  #######  ", "   #####   ", "    ###    "},
            { // 2 cd: ampulheta
                    " ######### ", " ######### ", "  #+++++#  ", "   #+++#   ", "    #+#    ", "     #     ",
                    "    # #    ", "   #   #   ", "  #  +  #  ", " ######### ", " ######### "},
            { // 3 focus: olho
                    "           ", "           ", "   #####   ", "  #     #  ", " #  ###  # ", "#  #####  #",
                    " #  ###  # ", "  #     #  ", "   #####   ", "           ", "           "},
            { // 4 thrift: gota com menos
                    "   #       ", "   #       ", "  ###      ", "  ###      ", " #####     ", " ##+##     ",
                    " #####     ", "  ###  ####", "        ###", "           ", "           "},
            { // 5 haste: setas duplas
                    "           ", " #    #    ", "  #    #   ", "   #    #  ", "    #    # ", "     #    #",
                    "    #    # ", "   #    #  ", "  #    #   ", " #    #    ", "           "},
            { // 6 grau II
                    "           ", " ######### ", "   #   #   ", "   #   #   ", "   #   #   ", "   #   #   ",
                    "   #   #   ", "   #   #   ", "   #   #   ", " ######### ", "           "},
            { // 7 grau III
                    "           ", "###########", " #   #   # ", " #   #   # ", " #   #   # ", " #   #   # ",
                    " #   #   # ", " #   #   # ", " #   #   # ", "###########", "           "},
            { // 8 mastery: estrela
                    "     #     ", "     #     ", "    ###    ", "    ###    ", "###########", " ######### ",
                    "  #######  ", "  #######  ", " ###   ### ", " ##     ## ", " #       # "},
            { // 9 core: livro com sol
                    "    + +    ", "  +  #  +  ", "    ###    ", "  + ### +  ", "           ", "###### ####",
                    "#    # #  #", "# ## # ## #", "#    # #  #", "###########", "     #     "},
            { // 10 regen: espiral
                    "   #####   ", "  #     #  ", " #  ###  # ", " # #   # # ", " # # # # # ", " # #  ## # ",
                    " #  #    # ", "  #  ###   ", "   #       ", "    ###### ", "           "},
            { // 11 manamax: frasco
                    "    ###    ", "    # #    ", "    # #    ", "   #   #   ", "  #     #  ", " #+++++++# ",
                    " #+++++++# ", " #+++++++# ", " #+++++++# ", "  #######  ", "           "},
            { // 12 awaken: livro aberto
                    "           ", " ###   ### ", "#   # #   #", "# + # # + #", "#   # #   #", "# + # # + #",
                    "#   # #   #", "#   # #   #", " ###   ### ", "    ###    ", "           "},
            { // 13 bond: elo de corrente
                    "           ", "  ####     ", " #    #    ", " #   ####  ", " #  # #  # ", "  ####  #  ",
                    "    #  #   ", "    #    # ", "     ####  ", "           ", "           "},
            { // 14 ab: garras
                    "  #  #  #  ", "  #  #  #  ", "  #  #  #  ", " #  #  #   ", " #  #  #   ", " #  #  #   ",
                    "#  #  #    ", "#  #  #    ", "#  #  #    ", "           ", "           "},
            { // 15 aura: sol
                    "     #     ", "  #  #  #  ", "   #   #   ", "    ###    ", "## ##### ##", "   #####   ",
                    "## ##### ##", "    ###    ", "   #   #   ", "  #  #  #  ", "     #     "},
            { // 16 vigor: coração
                    "           ", "  ##   ##  ", " #### #### ", "###########", "###########", " ######### ",
                    "  #######  ", "   #####   ", "    ###    ", "     #     ", "           "},
            { // 17 fury: espadas cruzadas
                    "#         #", " #       # ", "  #     #  ", "   #   #   ", "    # #    ", "     #     ",
                    "    # #    ", "  ##   ##  ", "  #     #  ", " # #   # # ", "#         #"},
            { // 18 mount: ferradura
                    "  #######  ", " #       # ", "#  #####  #", "# #     # #", "# #     # #", "# #     # #",
                    "# #     # #", "# #     # #", "###     ###", "+#+     +#+", "           "},
            { // 19 attune: losango no círculo
                    "   #####   ", "  #     #  ", " #   #   # ", "#   ###   #", "#  #####  #", "# ####### #",
                    "#  #####  #", "#   ###   #", " #   #   # ", "  #     #  ", "   #####   "},
    };
}

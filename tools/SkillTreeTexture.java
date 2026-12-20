import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Gera textures/gui/skill_tree.png (512x256): o painel da árvore de habilidades no estilo da tela do livro
 * (roxo-escuro, molduras douradas, círculo arcano apagado ao fundo) e as peças: anel e disco dos nós, halo,
 * casas dos ramos, abas e a barra de pontos.
 * Uso: java tools/SkillTreeTexture.java src/main/resources/assets/magick/textures
 */
public class SkillTreeTexture
{
    static final int GOLD = 0xE2C26A, GOLD_DARK = 0x8A6A30, GOLD_LIGHT = 0xFFE9A8, INK = 0x120C18;
    static final int PANEL_W = 320, PANEL_H = 232;
    static BufferedImage img = new BufferedImage(512, 256, BufferedImage.TYPE_INT_ARGB);
    static Random rnd = new Random(7);

    public static void main(String[] args) throws Exception
    {
        panel();
        ring(320, 0);
        disc(346, 0);
        halo(368, 0);
        slot(320, 40, false);
        slot(342, 40, true);
        tab(320, 70, true);
        tab(320, 88, false);
        bar(0, 240);
        File dir = new File(args[0], "gui");
        dir.mkdirs();
        ImageIO.write(img, "png", new File(dir, "skill_tree.png"));
    }

    // ---------- pixels ----------

    static void px(int x, int y, int rgb)
    {
        px(x, y, rgb, 1);
    }

    static void px(int x, int y, int rgb, double a)
    {
        if (x < 0 || y < 0 || x >= img.getWidth() || y >= img.getHeight() || a <= 0)
            return;
        a = Math.min(1, a);
        int old = img.getRGB(x, y);
        double oa = ((old >>> 24) & 255) / 255.0;
        double na = a + oa * (1 - a);
        int r = mixc((old >> 16) & 255, (rgb >> 16) & 255, oa, a, na);
        int g = mixc((old >> 8) & 255, (rgb >> 8) & 255, oa, a, na);
        int b = mixc(old & 255, rgb & 255, oa, a, na);
        img.setRGB(x, y, (int) Math.round(na * 255) << 24 | r << 16 | g << 8 | b);
    }

    static int mixc(int o, int n, double oa, double a, double na)
    {
        return na == 0 ? 0 : (int) Math.round((n * a + o * oa * (1 - a)) / na);
    }

    static int mix(int a, int b, double t)
    {
        int r = (int) (((a >> 16) & 255) * (1 - t) + ((b >> 16) & 255) * t);
        int g = (int) (((a >> 8) & 255) * (1 - t) + ((b >> 8) & 255) * t);
        int bl = (int) ((a & 255) * (1 - t) + (b & 255) * t);
        return r << 16 | g << 8 | bl;
    }

    /** Anel antisserrilhado de raio r e espessura w. */
    static void circle(double cx, double cy, double r, double w, int rgb, double alpha, int x0, int y0, int x1, int y1)
    {
        for (int y = y0; y < y1; y++)
            for (int x = x0; x < x1; x++)
            {
                double d = Math.abs(Math.hypot(x + 0.5 - cx, y + 0.5 - cy) - r);
                double a = Math.max(0, Math.min(1, w / 2 + 0.5 - d));
                px(x, y, rgb, a * alpha);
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

    static void rect(int x, int y, int w, int h, int rgb)
    {
        for (int i = 0; i < w; i++)
        {
            px(x + i, y, rgb);
            px(x + i, y + h - 1, rgb);
        }
        for (int j = 0; j < h; j++)
        {
            px(x, y + j, rgb);
            px(x + w - 1, y + j, rgb);
        }
    }

    // ---------- painel ----------

    static void panel()
    {
        int w = PANEL_W, h = PANEL_H;
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
            {
                double v = Math.hypot((x - w / 2.0) / w, (y - h / 2.0) / h);
                int base = mix(0x2A1F36, 0x150F1D, Math.min(1, v * 1.6));
                int n = rnd.nextInt(7) - 3;
                px(x, y, clamp(base, n));
            }
        // Círculo arcano apagado atrás da árvore.
        double cx = w / 2.0, cy = 132, R = 68;
        int faint = GOLD;
        circle(cx, cy, R, 1.4, faint, 0.16, 0, 60, w, h);
        circle(cx, cy, R - 6, 1, faint, 0.12, 0, 60, w, h);
        circle(cx, cy, 28, 1, faint, 0.12, 0, 60, w, h);
        for (int k = 0; k < 3; k++)
        {
            double a0 = -Math.PI / 2 + k * 2 * Math.PI / 3, a1 = a0 + 2 * Math.PI / 3;
            line(cx + Math.cos(a0) * (R - 6), cy + Math.sin(a0) * (R - 6), cx + Math.cos(a1) * (R - 6), cy + Math.sin(a1) * (R - 6), faint, 0.11);
        }
        for (int k = 0; k < 12; k++)
        {
            double a = k * Math.PI / 6;
            circle(cx + Math.cos(a) * (R + 0.5), cy + Math.sin(a) * (R + 0.5), 4, 1, faint, 0.14, 0, 60, w, h);
        }
        // Molduras douradas (dupla), como a do livro.
        rect(0, 0, w, h, INK);
        rect(1, 1, w - 2, h - 2, GOLD_DARK);
        rect(2, 2, w - 4, h - 4, GOLD);
        rect(3, 3, w - 6, h - 6, GOLD_DARK);
        rect(5, 5, w - 10, h - 10, mix(GOLD_DARK, 0x2A1F36, 0.4));
        for (int i = 3; i < w - 3; i++)
            px(i, 2, GOLD_LIGHT, 0.6);
        // Cantos: losangos.
        int[][] corners = {{6, 6}, {w - 7, 6}, {6, h - 7}, {w - 7, h - 7}};
        for (int[] c : corners)
            diamond(c[0], c[1], 4);
        // Filetes: sob os ramos e sobre a barra de pontos.
        rule(58, w);
        rule(h - 30, w);
    }

    static void diamond(int cx, int cy, int r)
    {
        for (int y = -r; y <= r; y++)
            for (int x = -r; x <= r; x++)
            {
                int d = Math.abs(x) + Math.abs(y);
                if (d == r)
                    px(cx + x, cy + y, GOLD_DARK);
                else if (d < r)
                    px(cx + x, cy + y, d <= 1 ? GOLD_LIGHT : GOLD);
            }
    }

    static void rule(int y, int w)
    {
        for (int x = 14; x < w - 14; x++)
        {
            double edge = Math.min(x - 14, w - 14 - x) / 40.0;
            px(x, y, GOLD, Math.min(1, edge) * 0.8);
            px(x, y + 1, GOLD_DARK, Math.min(1, edge) * 0.5);
        }
        diamond(w / 2, y, 3);
    }

    static int clamp(int rgb, int n)
    {
        int r = Math.max(0, Math.min(255, ((rgb >> 16) & 255) + n));
        int g = Math.max(0, Math.min(255, ((rgb >> 8) & 255) + n));
        int b = Math.max(0, Math.min(255, (rgb & 255) + n));
        return r << 16 | g << 8 | b;
    }

    // ---------- peças ----------

    /** Anel dourado do nó (26x26), com brilho em cima e sombra embaixo. */
    static void ring(int ox, int oy)
    {
        double c = 13;
        for (int y = 0; y < 26; y++)
            for (int x = 0; x < 26; x++)
            {
                double dx = x + 0.5 - c, dy = y + 0.5 - c, d = Math.hypot(dx, dy);
                if (d > 12.6)
                    continue;
                int col;
                if (d > 11.6)
                    col = INK;
                else if (d > 9.6)
                {
                    double light = (-dy - dx) / d * 0.5 + 0.5;
                    col = light > 0.75 ? GOLD_LIGHT : light > 0.35 ? GOLD : GOLD_DARK;
                }
                else if (d > 8.8)
                    col = INK;
                else
                    continue;
                px(ox + x, oy + y, col, Math.min(1, 12.6 - d + 0.5));
            }
    }

    /** Disco branco (22x22), tingido na tela com a cor do nó. */
    static void disc(int ox, int oy)
    {
        for (int y = 0; y < 22; y++)
            for (int x = 0; x < 22; x++)
            {
                double dx = x + 0.5 - 11, dy = y + 0.5 - 11, d = Math.hypot(dx, dy);
                if (d > 10)
                    continue;
                double shade = 0.78 + 0.22 * Math.max(0, (-dy) / 10);
                int v = (int) (255 * shade);
                px(ox + x, oy + y, v << 16 | v << 8 | v, Math.min(1, 10 - d + 0.5));
            }
    }

    /** Halo suave (34x34), branco, para os nós que podem ser liberados. */
    static void halo(int ox, int oy)
    {
        for (int y = 0; y < 34; y++)
            for (int x = 0; x < 34; x++)
            {
                double d = Math.hypot(x + 0.5 - 17, y + 0.5 - 17);
                if (d < 17)
                    px(ox + x, oy + y, 0xFFFFFF, Math.pow(1 - d / 17, 1.6));
            }
    }

    /** Casa de ramo (22x22) como as casas do livro; a escolhida tem moldura dourada clara. */
    static void slot(int ox, int oy, boolean selected)
    {
        for (int y = 0; y < 22; y++)
            for (int x = 0; x < 22; x++)
                px(ox + x, oy + y, selected ? 0x3A2C48 : 0x1C1424);
        rect(ox, oy, 22, 22, INK);
        rect(ox + 1, oy + 1, 20, 20, selected ? GOLD : GOLD_DARK);
        if (selected)
        {
            for (int i = 2; i < 20; i++)
                px(ox + i, oy + 1, GOLD_LIGHT);
            rect(ox + 2, oy + 2, 18, 18, mix(GOLD_DARK, 0x3A2C48, 0.3));
        }
    }

    static void tab(int ox, int oy, boolean active)
    {
        int bg = active ? 0x3A2C48 : 0x1C1424;
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 80; x++)
                px(ox + x, oy + y, bg);
        rect(ox, oy, 80, 16, INK);
        rect(ox + 1, oy + 1, 78, 14, active ? GOLD : GOLD_DARK);
        if (active)
            for (int i = 2; i < 78; i++)
                px(ox + i, oy + 1, GOLD_LIGHT);
        diamond(ox + 7, oy + 8, 2);
        diamond(ox + 72, oy + 8, 2);
    }

    /** Barra de pontos: moldura (300x7) e, embaixo, o miolo branco em degradê (296x3) para tingir. */
    static void bar(int ox, int oy)
    {
        for (int x = 0; x < 300; x++)
            for (int y = 0; y < 7; y++)
                px(ox + x, oy + y, 0x140E1A);
        rect(ox, oy, 300, 7, GOLD_DARK);
        for (int x = 1; x < 299; x++)
            px(ox + x, oy, GOLD);
        for (int x = 0; x < 296; x++)
            for (int y = 0; y < 3; y++)
            {
                int v = y == 0 ? 255 : y == 1 ? 225 : 190;
                px(ox + x, oy + 9 + y, v << 16 | v << 8 | v);
            }
    }
}

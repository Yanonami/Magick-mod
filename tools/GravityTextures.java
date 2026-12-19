import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Gera as texturas da magia Gravidade e das partículas mágicas.
 * Uso: java tools/GravityTextures.java src/main/resources/assets/magick/textures
 */
public class GravityTextures
{
    static final int INK = 0x1C1410;
    static final Random RNG = new Random(7);

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        write(pageArt(), new File(root, "page/gravity_page.png"));
        write(itemIcon(), new File(root, "item/gravity_page.png"));
        write(effectIcon(), new File(root, "mob_effect/suspended.png"));
        write(spark(), new File(root, "particle/spark.png"));
        write(ring(16, 6.2, 7.6, 0.0, false), new File(root, "particle/shockwave.png"));
    }

    // ---------- Arte da página (64x64, desenhada 8x maior e reduzida, traço de tinta) ----------

    static final int SS = 8;

    static BufferedImage pageArt()
    {
        int n = 64 * SS;
        BufferedImage big = new BufferedImage(n, n, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = big.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setColor(new Color(INK));
        g.scale(SS, SS);
        double cx = 32, cy = 32.5;
        double tl = 9, tr = 55, ty = 19, by = 60;

        // Arcos de cima, como na Decadência: saem das rodinhas dos cantos.
        double[] ends = {14.8, 12.3, 9.8};
        double[] ctrls = {-6, 1.5, 9};
        double[] widths = {23, 19, 15};
        for (int i = 0; i < 3; i++)
            inkCurve(g, new QuadCurve2D.Double(cx - widths[i], ends[i], cx, ctrls[i], cx + widths[i], ends[i]), 1.3 - i * 0.25);

        // Triângulo invertido (o oposto do triângulo da Decadência).
        inkLine(g, tl, ty, tr, ty, 2.0);
        inkLine(g, tl, ty, cx, by, 2.0);
        inkLine(g, tr, ty, cx, by, 2.0);
        // Rodinhas nos cantos de cima.
        for (double x : new double[]{tl, tr})
        {
            inkCircle(g, x, ty, 4.2, 1.3);
            g.fill(new Ellipse2D.Double(x - 1.3, ty - 1.3, 2.6, 2.6));
        }

        // Anel de runas em volta da massa.
        inkCircle(g, cx, cy, 10.5, 1.1);
        for (int i = 0; i < 8; i++)
        {
            double a = i * Math.PI * 2 / 8 + Math.PI / 8;
            inkLine(g, cx + Math.cos(a) * 10.5, cy + Math.sin(a) * 10.5, cx + Math.cos(a) * 8.2, cy + Math.sin(a) * 8.2, 1.0);
        }

        // Massa central (planeta).
        g.fill(new Ellipse2D.Double(cx - 4.6, cy - 4.6, 9.2, 9.2));

        // Órbita inclinada atravessando o triângulo, com uma pequena lua.
        AffineTransform keep = g.getTransform();
        g.rotate(Math.toRadians(-20), cx, cy);
        inkShape(g, new Ellipse2D.Double(cx - 25, cy - 5.5, 50, 11), 1.1);
        g.fill(new Ellipse2D.Double(cx + 22.3, cy - 2.4, 4.8, 4.8));
        g.setTransform(keep);

        // Setas apontando para o centro (atração).
        chevron(g, cx, 49, -Math.PI / 2, 3.4);
        chevron(g, 17, 24.5, Math.atan2(cy - 24.5, cx - 17), 2.8);
        chevron(g, 47, 24.5, Math.atan2(cy - 24.5, cx - 47), 2.8);
        g.dispose();
        return downsample(big, SS);
    }

    static void chevron(Graphics2D g, double x, double y, double angle, double size)
    {
        double back = angle + Math.PI;
        double ax = x + Math.cos(back + 0.6) * size, ay = y + Math.sin(back + 0.6) * size;
        double bx = x + Math.cos(back - 0.6) * size, by = y + Math.sin(back - 0.6) * size;
        inkLine(g, ax, ay, x, y, 1.1);
        inkLine(g, bx, by, x, y, 1.1);
    }

    /** Linha de tinta com o traço levemente tremido, como desenhada à mão. */
    static void inkLine(Graphics2D g, double x0, double y0, double x1, double y1, double width)
    {
        Path2D p = new Path2D.Double();
        int steps = 12;
        for (int i = 0; i <= steps; i++)
        {
            double t = i / (double) steps;
            double j = (i == 0 || i == steps) ? 0 : (RNG.nextDouble() - 0.5) * 0.35;
            double x = x0 + (x1 - x0) * t, y = y0 + (y1 - y0) * t;
            double len = Math.hypot(x1 - x0, y1 - y0);
            double nx = -(y1 - y0) / len, ny = (x1 - x0) / len;
            if (i == 0) p.moveTo(x + nx * j, y + ny * j); else p.lineTo(x + nx * j, y + ny * j);
        }
        inkShape(g, p, width);
    }

    static void inkCircle(Graphics2D g, double x, double y, double r, double width)
    {
        inkShape(g, new Ellipse2D.Double(x - r, y - r, r * 2, r * 2), width);
    }

    static void inkCurve(Graphics2D g, Shape curve, double width)
    {
        inkShape(g, curve, width);
    }

    /** Traço com espessura variando um pouco: duas passadas deslocadas, como pena de tinta. */
    static void inkShape(Graphics2D g, Shape s, double width)
    {
        g.setStroke(new BasicStroke((float) width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(s);
        AffineTransform keep = g.getTransform();
        g.translate(0.18, 0.12);
        g.setStroke(new BasicStroke((float) (width * 0.55), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(s);
        g.setTransform(keep);
    }

    static BufferedImage downsample(BufferedImage big, int s)
    {
        int w = big.getWidth() / s, h = big.getHeight() / s;
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
            {
                int sum = 0;
                for (int j = 0; j < s; j++)
                    for (int i = 0; i < s; i++)
                        sum += big.getRGB(x * s + i, y * s + j) >>> 24;
                int a = sum / (s * s);
                // Contraste de tinta: realça o traço e apaga o quase transparente.
                a = a < 28 ? 0 : Math.min(255, (int) (a * 1.35));
                out.setRGB(x, y, (a << 24) | INK);
            }
        return out;
    }

    // ---------- Ícone do item (16x16, pixel a pixel, desenhado sobre o papel) ----------

    static BufferedImage itemIcon()
    {
        String[] rows = {
                "................",
                "................",
                "................",
                "..XXXXXXXXXXXX..",
                "...X........X...",
                "...X..XXXX..X...",
                "....XX....XX....",
                "....XX.XX.XX....",
                ".....X.XX.X.....",
                ".....XX..XX.....",
                "......XXXX......",
                ".......XX.......",
                "................",
                "................",
                "................",
                "................",
        };
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
                if (rows[y].charAt(x) == 'X')
                    img.setRGB(x, y, 0xFF000000 | 0x281C16);
        return img;
    }

    // ---------- Ícone do efeito Suspenso (18x18) ----------

    static BufferedImage effectIcon()
    {
        String[] rows = {
                "..................",
                "......OOOOOO......",
                ".....OPPPPPPO.....",
                "....OPPLLPPPPO....",
                "...OPPLLPPPPPPO...",
                "OOOOOOOOOOOOOOOOOO",
                "O..OPPPPPPPPPPO..O",
                ".OOOOOOOOOOOOOOOO.",
                "...OPPPPPPPPPDO...",
                "....OPPPPPPPDO....",
                ".....OPPPPPDO.....",
                "......OOOOOO......",
                "..................",
                ".......O..O.......",
                "........OO........",
                ".......O..O.......",
                "........OO........",
                "..................",
        };
        BufferedImage img = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 18; y++)
            for (int x = 0; x < 18; x++)
            {
                int c = switch (rows[y].charAt(x))
                {
                    case 'O' -> 0xFF160C1C;
                    case 'P' -> 0xFFB06CE6;
                    case 'L' -> 0xFFF0D2FF;
                    case 'D' -> 0xFF6E2EA8;
                    default -> 0;
                };
                img.setRGB(x, y, c);
            }
        return img;
    }

    // ---------- Partículas (brancas: a cor vem do código) ----------

    static BufferedImage spark()
    {
        BufferedImage img = new BufferedImage(8, 8, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 8; y++)
            for (int x = 0; x < 8; x++)
            {
                double d = Math.hypot(x + 0.5 - 4, y + 0.5 - 4) / 4.0;
                double a = Math.max(0, 1 - d);
                a = Math.pow(a, 1.4);
                img.setRGB(x, y, ((int) (a * 255) << 24) | 0xFFFFFF);
            }
        return img;
    }

    /** Anel macio; fill = opacidade do miolo; highlight = brilho de bolha no canto. */
    static BufferedImage ring(int size, double inner, double outer, double fill, boolean highlight)
    {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        double c = size / 2.0, mid = (inner + outer) / 2, half = (outer - inner) / 2;
        for (int y = 0; y < size; y++)
            for (int x = 0; x < size; x++)
            {
                double d = Math.hypot(x + 0.5 - c, y + 0.5 - c);
                double a = Math.max(0, 1 - Math.abs(d - mid) / half);
                if (d < mid) a = Math.max(a, fill * (d / mid));
                if (highlight)
                {
                    double hd = Math.hypot(x + 0.5 - (c - 2.6), y + 0.5 - (c - 2.6));
                    a = Math.max(a, Math.max(0, 1 - hd / 1.6));
                }
                img.setRGB(x, y, ((int) (Math.min(1, a) * 255) << 24) | 0xFFFFFF);
            }
        return img;
    }

    static void write(BufferedImage img, File file) throws Exception
    {
        file.getParentFile().mkdirs();
        ImageIO.write(img, "png", file);
        System.out.println("wrote " + file);
    }
}

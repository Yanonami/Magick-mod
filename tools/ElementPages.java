import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Gera a arte das páginas de Fogo e Gelo (64x64, tinta sobre transparente) e os ícones (16x16).
 * Mesmo traço de tinta das outras páginas (ver GravityTextures).
 * Uso: java tools/ElementPages.java src/main/resources/assets/magick/textures
 */
public class ElementPages
{
    static final int INK = 0x1C1410;
    static final int SS = 8;
    static final Random RNG = new Random(11);

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        write(firePage(), new File(root, "page/fire_page.png"));
        write(icePage(), new File(root, "page/ice_page.png"));
        write(icon(new String[]{
                "................",
                "................",
                ".......X........",
                "......XX........",
                "......X.X.......",
                ".....X..X..X....",
                "....X...X.XX....",
                "....X..X..X.X...",
                "...X..X.X....X..",
                "...X.X...X...X..",
                "...X.X...X...X..",
                "....X.X.X...X...",
                ".....X.....X....",
                "......XXXXX.....",
                "................",
                "................"}), new File(root, "item/fire_page.png"));
        write(icon(new String[]{
                "................",
                "................",
                ".......X........",
                ".....X.X.X......",
                "...X..XXX..X....",
                "....X..X..X.....",
                ".....X.X.X......",
                "..XXXXXXXXXXX...",
                ".....X.X.X......",
                "....X..X..X.....",
                "...X..XXX..X....",
                ".....X.X.X......",
                ".......X........",
                "................",
                "................",
                "................"}), new File(root, "item/ice_page.png"));
    }

    // ---------- Fogo: chama dentro de um círculo de runas, três velas embaixo, arcos de calor ----------

    static BufferedImage firePage()
    {
        BufferedImage big = canvas();
        Graphics2D g = pen(big);
        double cx = 32, cy = 33;
        // Círculo de runas.
        inkCircle(g, cx, cy, 22, 1.6);
        inkCircle(g, cx, cy, 19.2, 0.8);
        for (int i = 0; i < 12; i++)
        {
            double a = i * Math.PI * 2 / 12;
            inkLine(g, cx + Math.cos(a) * 19.2, cy + Math.sin(a) * 19.2, cx + Math.cos(a) * 22, cy + Math.sin(a) * 22, 0.9);
        }
        // Chama grande.
        Path2D flame = new Path2D.Double();
        flame.moveTo(cx, cy - 16);
        flame.curveTo(cx + 3, cy - 9, cx + 11, cy - 4, cx + 8.5, cy + 5);
        flame.curveTo(cx + 7, cy + 10, cx + 2, cy + 11, cx, cy + 11);
        flame.curveTo(cx - 2, cy + 11, cx - 7, cy + 10, cx - 8.5, cy + 5);
        flame.curveTo(cx - 10, cy - 1, cx - 4, cy - 4, cx - 3, cy - 9);
        flame.curveTo(cx - 1, cy - 6, cx - 1, cy - 4, cx - 1.5, cy - 2);
        flame.curveTo(cx + 1, cy - 6, cx + 1, cy - 11, cx, cy - 16);
        inkShape(g, flame, 1.5);
        // Chama de dentro.
        Path2D inner = new Path2D.Double();
        inner.moveTo(cx + 0.5, cy - 4);
        inner.curveTo(cx + 5, cy + 1, cx + 4.5, cy + 8, cx, cy + 8.5);
        inner.curveTo(cx - 4.5, cy + 8, cx - 4.5, cy + 2, cx - 1.5, cy + 1);
        inner.curveTo(cx - 0.5, cy + 3, cx + 1, cy + 2, cx + 0.5, cy - 4);
        g.fill(inner);
        // Três velas na base do círculo.
        for (int i = -1; i <= 1; i++)
        {
            double x = cx + i * 9, top = cy + 15 - Math.abs(i) * 3, base = cy + 21 - Math.abs(i) * 2;
            inkLine(g, x - 1.8, top, x - 1.8, base, 1.0);
            inkLine(g, x + 1.8, top, x + 1.8, base, 1.0);
            inkLine(g, x - 1.8, top, x + 1.8, top, 1.0);
            inkLine(g, x, top, x, top - 1.5, 0.8);
            g.fill(new Ellipse2D.Double(x - 1, top - 4.2, 2, 2.8));
        }
        // Arcos de calor nos lados, como na Flora.
        for (int s = -1; s <= 1; s += 2)
            for (int i = 0; i < 2; i++)
            {
                double x0 = cx + s * (25 + i * 3);
                inkShape(g, new QuadCurve2D.Double(x0, cy - 14 + i * 2, x0 + s * 5, cy, x0, cy + 14 - i * 2), 1.2 - i * 0.3);
            }
        g.dispose();
        return downsample(big);
    }

    // ---------- Gelo: floco de seis pontas num hexágono, leque de estacas em cima ----------

    static BufferedImage icePage()
    {
        BufferedImage big = canvas();
        Graphics2D g = pen(big);
        double cx = 32, cy = 36;
        // Hexágono.
        Path2D hex = new Path2D.Double();
        for (int i = 0; i <= 6; i++)
        {
            double a = Math.PI / 6 + i * Math.PI / 3;
            double x = cx + Math.cos(a) * 19, y = cy + Math.sin(a) * 19;
            if (i == 0) hex.moveTo(x, y); else hex.lineTo(x, y);
        }
        inkShape(g, hex, 1.6);
        // Floco: seis braços com galhinhos.
        for (int i = 0; i < 6; i++)
        {
            double a = i * Math.PI / 3 - Math.PI / 2;
            double ex = cx + Math.cos(a) * 15, ey = cy + Math.sin(a) * 15;
            inkLine(g, cx, cy, ex, ey, 1.4);
            for (double d : new double[]{6, 10.5})
            {
                double px = cx + Math.cos(a) * d, py = cy + Math.sin(a) * d;
                for (int s = -1; s <= 1; s += 2)
                {
                    double b = a + s * 0.75;
                    inkLine(g, px, py, px + Math.cos(b) * 3.6, py + Math.sin(b) * 3.6, 1.0);
                }
            }
        }
        g.fill(new Ellipse2D.Double(cx - 2.6, cy - 2.6, 5.2, 5.2));
        // Leque de cinco estacas em arco, apontando para cima (a forma da magia).
        for (int i = 0; i < 5; i++)
        {
            double a = Math.toRadians(-90 + (i - 2) * 26);
            double bx = cx + Math.cos(a) * 21, by = cy + Math.sin(a) * 21;
            double tx = cx + Math.cos(a) * 31, ty = cy + Math.sin(a) * 31;
            double nx = -Math.sin(a) * 1.8, ny = Math.cos(a) * 1.8;
            Path2D spike = new Path2D.Double();
            spike.moveTo(bx + nx, by + ny);
            spike.lineTo(tx, ty);
            spike.lineTo(bx - nx, by - ny);
            spike.closePath();
            inkShape(g, spike, 1.0);
            inkLine(g, bx, by, cx + Math.cos(a) * 27, cy + Math.sin(a) * 27, 0.7);
        }
        g.dispose();
        return downsample(big);
    }

    // ---------- ferramentas de tinta ----------

    static BufferedImage canvas()
    {
        return new BufferedImage(64 * SS, 64 * SS, BufferedImage.TYPE_INT_ARGB);
    }

    static Graphics2D pen(BufferedImage big)
    {
        Graphics2D g = big.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setColor(new Color(INK));
        g.scale(SS, SS);
        return g;
    }

    static void inkLine(Graphics2D g, double x0, double y0, double x1, double y1, double width)
    {
        Path2D p = new Path2D.Double();
        int steps = 10;
        double len = Math.max(1e-6, Math.hypot(x1 - x0, y1 - y0));
        double nx = -(y1 - y0) / len, ny = (x1 - x0) / len;
        for (int i = 0; i <= steps; i++)
        {
            double t = i / (double) steps;
            double j = (i == 0 || i == steps) ? 0 : (RNG.nextDouble() - 0.5) * 0.3;
            double x = x0 + (x1 - x0) * t + nx * j, y = y0 + (y1 - y0) * t + ny * j;
            if (i == 0) p.moveTo(x, y); else p.lineTo(x, y);
        }
        inkShape(g, p, width);
    }

    static void inkCircle(Graphics2D g, double x, double y, double r, double width)
    {
        inkShape(g, new Ellipse2D.Double(x - r, y - r, r * 2, r * 2), width);
    }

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

    static BufferedImage downsample(BufferedImage big)
    {
        int w = big.getWidth() / SS, h = big.getHeight() / SS;
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
            {
                int sum = 0;
                for (int j = 0; j < SS; j++)
                    for (int i = 0; i < SS; i++)
                        sum += big.getRGB(x * SS + i, y * SS + j) >>> 24;
                int a = sum / (SS * SS);
                a = a < 28 ? 0 : Math.min(255, (int) (a * 1.35));
                out.setRGB(x, y, (a << 24) | INK);
            }
        return out;
    }

    static BufferedImage icon(String[] rows)
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
                if (rows[y].charAt(x) == 'X')
                    img.setRGB(x, y, 0xFF281C16);
        return img;
    }

    static void write(BufferedImage img, File file) throws Exception
    {
        file.getParentFile().mkdirs();
        ImageIO.write(img, "png", file);
        System.out.println("wrote " + file);
    }
}

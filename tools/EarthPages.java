import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Arte das 5 páginas de Terra (64x64, tinta sobre transparente), os ícones (16x16) [os ícones agora vêm de PageIcons] e o ícone do
 * efeito Punhos de Pedra (18x18). Moldura quadrada de cantos chanfrados: o símbolo da Terra.
 * Mesmo traço de tinta das outras páginas (ver ElementPages).
 * Uso: java tools/EarthPages.java src/main/resources/assets/magick/textures
 */
public class EarthPages
{
    static final int INK = 0x1C1410;
    static final int SS = 8;
    static final Random RNG = new Random(23);

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        write(boulder(), new File(root, "page/boulder_page.png"));
        write(spikes(), new File(root, "page/spikes_page.png"));
        write(avalanche(), new File(root, "page/avalanche_page.png"));
        write(wall(), new File(root, "page/wall_page.png"));
        write(fists(), new File(root, "page/fists_page.png"));

        write(fistsEffectIcon(), new File(root, "mob_effect/stone_fists.png"));
    }

    // ---------- páginas ----------

    /** Moldura quadrada com cantos chanfrados e marcas nos lados. */
    static Graphics2D framed(BufferedImage big)
    {
        Graphics2D g = pen(big);
        double c = 32, r = 23, cut = 6;
        Path2D frame = new Path2D.Double();
        frame.moveTo(c - r + cut, c - r);
        frame.lineTo(c + r - cut, c - r);
        frame.lineTo(c + r, c - r + cut);
        frame.lineTo(c + r, c + r - cut);
        frame.lineTo(c + r - cut, c + r);
        frame.lineTo(c - r + cut, c + r);
        frame.lineTo(c - r, c + r - cut);
        frame.lineTo(c - r, c - r + cut);
        frame.closePath();
        inkShape(g, frame, 1.6);
        double ri = r - 2.6;
        inkShape(g, new Rectangle2D.Double(c - ri, c - ri, ri * 2, ri * 2), 0.7);
        for (int i = -1; i <= 1; i++)
        {
            inkLine(g, c + i * 8, c - r - 2.5, c + i * 8, c - r, 0.9);
            inkLine(g, c + i * 8, c + r, c + i * 8, c + r + 2.5, 0.9);
            inkLine(g, c - r - 2.5, c + i * 8, c - r, c + i * 8, 0.9);
            inkLine(g, c + r, c + i * 8, c + r + 2.5, c + i * 8, 0.9);
        }
        return g;
    }

    /** Linha de chão rachado. */
    static void ground(Graphics2D g, double y, double x0, double x1)
    {
        inkLine(g, x0, y, x1, y, 1.4);
        for (double x = x0 + 3; x < x1 - 2; x += 5 + RNG.nextDouble() * 3)
            inkLine(g, x, y + 0.5, x + (RNG.nextDouble() - 0.5) * 2, y + 2 + RNG.nextDouble() * 1.5, 0.6);
    }

    /** Pedra irregular. */
    static Shape rock(double cx, double cy, double r, int points)
    {
        Path2D p = new Path2D.Double();
        for (int i = 0; i < points; i++)
        {
            double a = i * Math.PI * 2 / points + RNG.nextDouble() * 0.3;
            double rr = r * (0.78 + RNG.nextDouble() * 0.3);
            double x = cx + Math.cos(a) * rr, y = cy + Math.sin(a) * rr;
            if (i == 0) p.moveTo(x, y); else p.lineTo(x, y);
        }
        p.closePath();
        return p;
    }

    static BufferedImage boulder()
    {
        BufferedImage big = canvas();
        Graphics2D g = framed(big);
        ground(g, 46, 14, 50);
        // Buraco de onde a rocha saiu.
        inkLine(g, 26, 46, 29, 43.5, 0.9);
        inkLine(g, 29, 43.5, 35, 43.5, 0.9);
        inkLine(g, 35, 43.5, 38, 46, 0.9);
        // A rocha, com rachaduras.
        inkShape(g, rock(34, 26, 9.5, 9), 1.6);
        inkLine(g, 30, 22, 33, 26, 0.7);
        inkLine(g, 33, 26, 31, 30, 0.7);
        inkLine(g, 37, 21, 38, 25, 0.6);
        // Linhas de velocidade.
        inkLine(g, 14, 21, 22, 21, 1.0);
        inkLine(g, 12, 26, 22, 26, 1.0);
        inkLine(g, 15, 31, 22, 31, 1.0);
        // Pedrinhas caindo.
        g.fill(new Ellipse2D.Double(30, 37.5, 1.6, 1.6));
        g.fill(new Ellipse2D.Double(36, 39.5, 1.3, 1.3));
        g.fill(new Ellipse2D.Double(33, 41, 1.1, 1.1));
        g.dispose();
        return downsample(big);
    }

    static BufferedImage spikes()
    {
        BufferedImage big = canvas();
        Graphics2D g = framed(big);
        ground(g, 47, 13, 51);
        double[][] s = {{17, 6, 3}, {26, 11, 4}, {36, 17, 5}, {46, 25, 5.5}};
        for (double[] spike : s)
        {
            double x = spike[0], h = spike[1], w = spike[2];
            Path2D p = new Path2D.Double();
            p.moveTo(x - w, 47);
            p.lineTo(x - w * 0.3, 47 - h * 0.55);
            p.lineTo(x + w * 0.1, 47 - h);
            p.lineTo(x + w * 0.4, 47 - h * 0.5);
            p.lineTo(x + w, 47);
            inkShape(g, p, 1.3);
            inkLine(g, x - w * 0.3, 47 - h * 0.55, x + w * 0.2, 47 - h * 0.3, 0.6);
            // Lascas voando da base.
            inkLine(g, x - w - 1.5, 45, x - w - 2.5, 43.5, 0.7);
            inkLine(g, x + w + 1.2, 44.8, x + w + 2.2, 43.2, 0.7);
        }
        g.dispose();
        return downsample(big);
    }

    static BufferedImage avalanche()
    {
        BufferedImage big = canvas();
        Graphics2D g = framed(big);
        ground(g, 47, 13, 51);
        // Onda de rochas: pedras em curva, crescendo, quebrando para a frente.
        double[][] rocks = {{17, 43, 3.2}, {22, 40, 4}, {28, 36, 5}, {35, 31, 6}, {43, 30, 5.2}, {46, 37.5, 4.2}, {40, 41, 4.4}, {31, 42.5, 4.2}};
        for (double[] r : rocks)
            inkShape(g, rock(r[0], r[1], r[2], 7), 1.2);
        // Espirais de poeira atrás e em cima.
        inkShape(g, new Arc2D.Double(12, 26, 12, 10, 30, 220, Arc2D.OPEN), 0.9);
        inkShape(g, new Arc2D.Double(24, 17, 12, 10, 20, 230, Arc2D.OPEN), 0.9);
        inkShape(g, new Arc2D.Double(37, 17, 10, 8, 0, 200, Arc2D.OPEN), 0.8);
        // Seta de avanço.
        inkLine(g, 18, 20, 30, 15, 1.0);
        inkLine(g, 30, 15, 27, 13.5, 1.0);
        inkLine(g, 30, 15, 28, 17.6, 1.0);
        g.dispose();
        return downsample(big);
    }

    static BufferedImage wall()
    {
        BufferedImage big = canvas();
        Graphics2D g = framed(big);
        ground(g, 47, 13, 51);
        double x0 = 20, x1 = 44, y0 = 27, y1 = 47;
        inkShape(g, new Rectangle2D.Double(x0, y0, x1 - x0, y1 - y0), 1.5);
        // Fiadas de pedra.
        for (int row = 1; row < 4; row++)
            inkLine(g, x0, y0 + row * 5, x1, y0 + row * 5, 0.8);
        for (int row = 0; row < 4; row++)
            for (double x = x0 + (row % 2 == 0 ? 6 : 3); x < x1 - 1; x += 6)
                inkLine(g, x, y0 + row * 5, x, y0 + row * 5 + 5, 0.8);
        // Setas subindo dos lados e lascas no topo.
        for (double x : new double[]{15, 49})
        {
            inkLine(g, x, 42, x, 26, 1.1);
            inkLine(g, x, 26, x - 2.5, 29, 1.1);
            inkLine(g, x, 26, x + 2.5, 29, 1.1);
        }
        inkLine(g, 25, 24.5, 24, 22, 0.7);
        inkLine(g, 32, 24, 32, 21, 0.7);
        inkLine(g, 39, 24.5, 40, 22, 0.7);
        g.dispose();
        return downsample(big);
    }

    static BufferedImage fists()
    {
        BufferedImage big = canvas();
        Graphics2D g = framed(big);
        // Punho fechado (de frente): quatro nós dos dedos, polegar dobrado e o punho.
        for (int i = 0; i < 4; i++)
            inkShape(g, new RoundRectangle2D.Double(20 + i * 6.2, 19, 6.2, 9, 4, 4), 1.3);
        inkShape(g, new RoundRectangle2D.Double(20, 26, 24.8, 12, 5, 5), 1.4);
        Path2D thumb = new Path2D.Double();
        thumb.moveTo(21, 33);
        thumb.curveTo(25, 30, 31, 30, 35, 32.5);
        inkShape(g, thumb, 1.2);
        inkShape(g, new Rectangle2D.Double(24, 38, 17, 8), 1.3);
        // Rachaduras de pedra no punho.
        inkLine(g, 38, 28, 40, 31, 0.6);
        inkLine(g, 40, 31, 38.5, 34, 0.6);
        inkLine(g, 27, 40, 29, 43, 0.6);
        // Linhas de impacto.
        double[][] rays = {{16, 17, 12, 13}, {32, 14.5, 32, 10}, {48, 17, 52, 13}, {14, 27, 10, 27}, {50, 27, 54, 27}};
        for (double[] r : rays)
            inkLine(g, r[0], r[1], r[2], r[3], 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Ícone 18x18 do efeito: punho de pedra cinza. */
    static BufferedImage fistsEffectIcon()
    {
        String[] art = {
                "..................",
                "..................",
                "....oo.oo.oo.oo...",
                "...oggoggoggoggo..",
                "...oglogglogglgo..",
                "...ogggggggggggo..",
                "...oooooooooooggo.",
                "...ogggggggggoggo.",
                "...oglggdgggggggo.",
                "...ogggggdggggggo.",
                "...oggggggggggdgo.",
                "....ogggggggggggo.",
                ".....oooooooooooo.",
                ".....oddddddddo...",
                ".....oddgdddddo...",
                ".....oooooooooo...",
                "..................",
                ".................."};
        BufferedImage icon = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 18; y++)
            for (int x = 0; x < 18; x++)
            {
                int c = switch (art[y].charAt(x)) {
                    case 'o' -> 0xFF2A2622;
                    case 'g' -> 0xFF8E8A84;
                    case 'l' -> 0xFFB9B4AC;
                    case 'd' -> 0xFF6A645C;
                    default -> 0;
                };
                icon.setRGB(x, y, c);
            }
        return icon;
    }

    // ---------- ferramentas de tinta (iguais às de ElementPages) ----------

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
    }
}

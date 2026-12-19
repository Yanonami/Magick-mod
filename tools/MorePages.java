import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Arte das páginas Passos de Fogo, Projétil de Água, Bolha d'Água e Meia-Lua de Raio (64x64, tinta),
 * os ícones (16x16), os ícones dos efeitos (18x18) e a marca queimada no chão (16x16).
 * Molduras: Fogo = círculo de runas, Água = círculo com ondas, Raio = losango.
 * Uso: java tools/MorePages.java src/main/resources/assets/magick/textures
 */
public class MorePages
{
    static final int INK = 0x1C1410;
    static final int SS = 8;
    static final Random RNG = new Random(41);

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        write(flameSteps(), new File(root, "page/flame_steps_page.png"));
        write(waterBolt(), new File(root, "page/water_bolt_page.png"));
        write(waterBubble(), new File(root, "page/water_bubble_page.png"));
        write(lightning(), new File(root, "page/lightning_page.png"));
        write(hurricane(), new File(root, "page/hurricane_page.png"));
        write(lightArsenal(), new File(root, "page/light_arsenal_page.png"));
        write(windTexture(), new File(root, "entity/hurricane.png"));
        write(effectIcon(new String[]{
                "..................",
                "....r.......r.....",
                "...ryr.....ryr....",
                "...ryr.....ryr....",
                "..ryyyr...ryyyr...",
                "..ryWyr...ryWyr...",
                "..oooooo..oooooo..",
                "..obbbbo..obbbbo..",
                "..obbbbo..obbbbo..",
                "..obbbbo..obbbbo..",
                "..obbbbo..obbbbo..",
                "..obbbbbo.obbbbbo.",
                "..obbbbbbooobbbbbo",
                "..oooooooooooooooo",
                "..................",
                ".r..r..r..r..r..r.",
                "..................",
                ".................."}), new File(root, "mob_effect/flame_steps.png"));
        write(effectIcon(new String[]{
                "..................",
                "..........oooo....",
                ".........oyyyo....",
                "........oyyyo.....",
                ".......oyyyo......",
                "......oyyyo.......",
                ".....oyyyyoooo....",
                "....oyyWWyyyyo....",
                "....ooooyyyyo.....",
                ".......oyyyo......",
                "......oyyyo.......",
                ".....oyyyo........",
                "....oyyyo.........",
                "....oyyo..........",
                "....oyo...........",
                "....oo............",
                "..................",
                ".................."}), new File(root, "mob_effect/electrocuted.png"));
        write(scorch(), new File(root, "misc/scorch.png"));
        write(lightChains(), new File(root, "page/light_chains_page.png"));
        write(effectIcon(new String[]{
                "..................",
                ".oooo........oooo.",
                ".oyyo........oyyo.",
                ".oyyoo......ooyyo.",
                ".ooyyoo....ooyyoo.",
                "..ooyyoo..ooyyoo..",
                "...ooyyooooyyoo...",
                "....ooyWyyWyoo....",
                ".....oyoooyo......",
                "....ooyWyyWyoo....",
                "...ooyyooooyyoo...",
                "..ooyyoo..ooyyoo..",
                ".ooyyoo....ooyyoo.",
                ".oyyoo......ooyyo.",
                ".oyyo........oyyo.",
                ".oooo........oooo.",
                "..................",
                ".................."}), new File(root, "mob_effect/chained.png"));
    }

    // ---------- molduras ----------

    static Graphics2D runeCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.6);
        inkCircle(g, 32, 33, 20.2, 0.8);
        for (int i = 0; i < 12; i++)
        {
            double a = i * Math.PI * 2 / 12;
            inkLine(g, 32 + Math.cos(a) * 20.2, 33 + Math.sin(a) * 20.2, 32 + Math.cos(a) * 23, 33 + Math.sin(a) * 23, 0.9);
        }
        return g;
    }

    static Graphics2D waveCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.6);
        Path2D wave = new Path2D.Double();
        int n = 96;
        for (int i = 0; i <= n; i++)
        {
            double a = i * Math.PI * 2 / n;
            double r = 20 + Math.sin(a * 10) * 1.1;
            double x = 32 + Math.cos(a) * r, y = 33 + Math.sin(a) * r;
            if (i == 0) wave.moveTo(x, y); else wave.lineTo(x, y);
        }
        inkShape(g, wave, 0.8);
        return g;
    }

    static Graphics2D diamond(BufferedImage big)
    {
        Graphics2D g = pen(big);
        Path2D d = new Path2D.Double();
        d.moveTo(32, 7);
        d.lineTo(58, 33);
        d.lineTo(32, 59);
        d.lineTo(6, 33);
        d.closePath();
        inkShape(g, d, 1.6);
        Path2D in = new Path2D.Double();
        in.moveTo(32, 10.5);
        in.lineTo(54.5, 33);
        in.lineTo(32, 55.5);
        in.lineTo(9.5, 33);
        in.closePath();
        inkShape(g, in, 0.7);
        for (double[] p : new double[][]{{32, 7, 32, 3.5}, {58, 33, 61.5, 33}, {32, 59, 32, 62}, {6, 33, 2.5, 33}})
            inkLine(g, p[0], p[1], p[2], p[3], 1.0);
        return g;
    }

    // ---------- páginas ----------

    /** Duas pegadas em chamas e marcas queimadas atrás. */
    static BufferedImage flameSteps()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        // Bota de lado, pegando fogo.
        Path2D boot = new Path2D.Double();
        boot.moveTo(26, 22);
        boot.lineTo(34, 22);
        boot.lineTo(34, 37);
        boot.curveTo(40, 37, 45, 38, 45, 42);
        boot.lineTo(45, 44);
        boot.lineTo(25, 44);
        boot.closePath();
        inkShape(g, boot, 1.4);
        inkLine(g, 25.5, 41, 45, 41, 0.7);
        for (double[] f : new double[][]{{27, 22, 26, 16}, {30, 22, 31, 13}, {33, 22, 35, 16.5}})
        {
            Path2D flame = new Path2D.Double();
            flame.moveTo(f[0] - 1.6, f[1]);
            flame.curveTo(f[0] - 2.5, f[1] - 4, f[2] - 1, f[3] + 3, f[2], f[3]);
            flame.curveTo(f[2] + 1.2, f[3] + 3, f[0] + 2.5, f[1] - 4, f[0] + 1.6, f[1]);
            inkShape(g, flame, 1.0);
        }
        // Marcas queimadas e linhas de velocidade atrás.
        for (double[] m : new double[][]{{21, 49}, {30, 51}, {39, 48}})
            inkShape(g, new Ellipse2D.Double(m[0] - 2.2, m[1] - 1.2, 4.4, 2.4), 0.8);
        inkLine(g, 14, 40, 19, 40, 0.9);
        inkLine(g, 13, 44, 19, 44, 0.9);
        inkLine(g, 45, 42, 51, 42, 0.9);
        inkLine(g, 46, 46, 51, 46, 0.9);
        g.dispose();
        return downsample(big);
    }

    /** Pegada (sola e dedos) com chamas saindo de cima. */
    static void foot(Graphics2D g, double x, double y, double tilt)
    {
        AffineTransform keep = g.getTransform();
        g.rotate(Math.toRadians(tilt), x, y);
        inkShape(g, new RoundRectangle2D.Double(x - 3.5, y - 3, 7, 11, 6, 6), 1.3);
        for (int i = 0; i < 4; i++)
            inkShape(g, new Ellipse2D.Double(x - 3.6 + i * 1.9, y - 6, 1.6, 2), 0.7);
        Path2D flame = new Path2D.Double();
        flame.moveTo(x - 3, y - 7);
        flame.curveTo(x - 4.5, y - 11, x - 1, y - 12, x - 1.5, y - 16);
        flame.curveTo(x + 1, y - 13, x + 1.5, y - 14, x + 1.2, y - 18);
        flame.curveTo(x + 4.5, y - 13, x + 4.2, y - 10, x + 3, y - 7);
        inkShape(g, flame, 1.1);
        g.setTransform(keep);
    }

    /** Esfera d'água com ondas, voando, deixando gotas. */
    static BufferedImage waterBolt()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        inkCircle(g, 36, 31, 8.5, 1.6);
        inkShape(g, new Arc2D.Double(31, 26, 7, 7, 100, 80, Arc2D.OPEN), 1.0);   // reflexo
        Path2D wave = new Path2D.Double();
        wave.moveTo(29, 33);
        wave.curveTo(32, 30.5, 34, 35.5, 37, 33);
        wave.curveTo(39.5, 31, 41.5, 34.5, 43.5, 33);
        inkShape(g, wave, 0.8);
        // Rastro de água.
        inkLine(g, 14, 28, 25, 28, 1.0);
        inkLine(g, 12, 33, 26, 33, 1.2);
        inkLine(g, 15, 38, 25, 38, 1.0);
        for (double[] d : new double[][]{{19, 44}, {25, 46}, {30, 44}})
            drop(g, d[0], d[1], 1.6);
        g.dispose();
        return downsample(big);
    }

    /** Bolha sobre uma cabeça, disparando gotas para os lados. */
    static BufferedImage waterBubble()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        inkCircle(g, 32, 24, 8, 1.5);
        inkShape(g, new Arc2D.Double(27, 19, 6, 6, 100, 80, Arc2D.OPEN), 1.0);
        inkCircle(g, 34, 27, 1, 0.6);
        inkCircle(g, 30.5, 25, 0.7, 0.5);
        // Cabeça e ombros embaixo.
        inkShape(g, new RoundRectangle2D.Double(27.5, 36, 9, 8, 3, 3), 1.3);
        inkShape(g, new Arc2D.Double(20, 44, 24, 14, 0, 180, Arc2D.OPEN), 1.3);
        // Gotas disparadas.
        drop(g, 17, 24, 1.8);
        drop(g, 47, 24, 1.8);
        inkLine(g, 19.5, 23, 23, 23.5, 0.8);
        inkLine(g, 44.5, 23, 41, 23.5, 0.8);
        g.dispose();
        return downsample(big);
    }

    static void drop(Graphics2D g, double x, double y, double r)
    {
        Path2D d = new Path2D.Double();
        d.moveTo(x, y - r * 2);
        d.curveTo(x + r * 1.2, y - r * 0.5, x + r, y + r, x, y + r);
        d.curveTo(x - r, y + r, x - r * 1.2, y - r * 0.5, x, y - r * 2);
        inkShape(g, d, 0.9);
    }

    /** Meia-lua de raio inclinada, com raios em zigue-zague e faíscas. */
    static BufferedImage lightning()
    {
        BufferedImage big = canvas();
        Graphics2D g = diamond(big);
        AffineTransform keep = g.getTransform();
        g.rotate(Math.toRadians(-25), 32, 33);
        g.translate(32, 33);
        g.scale(0.72, 0.72);
        g.translate(-36, -33);
        Path2D moon = new Path2D.Double();
        moon.moveTo(24, 13);
        moon.curveTo(52, 17, 52, 49, 24, 53);
        moon.curveTo(40, 44, 40, 22, 24, 13);
        inkShape(g, moon, 1.4);
        // Zigue-zague dentro da lâmina.
        double[][] z = {{27, 16}, {37, 21}, {35, 25}, {43, 29}, {39, 33}, {44, 37}, {37, 41}, {38, 45}, {28, 50}};
        for (int i = 0; i + 1 < z.length; i++)
            inkLine(g, z[i][0], z[i][1], z[i + 1][0], z[i + 1][1], 0.7);
        g.setTransform(keep);
        // Faíscas e linhas de movimento.
        for (double[] s : new double[][]{{47, 20, 50, 17}, {49, 27, 53, 26}, {46, 45, 49, 48}})
            inkLine(g, s[0], s[1], s[2], s[3], 0.9);
        inkLine(g, 12, 30, 19, 30, 1.0);
        inkLine(g, 13, 36, 19, 36, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Moldura do Ar: círculo com redemoinhos (espirais) nos quatro cantos. */
    static Graphics2D swirlCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.6);
        for (int i = 0; i < 4; i++)
        {
            double a = i * Math.PI / 2 + Math.PI / 4;
            double cx = 32 + Math.cos(a) * 23, cy = 33 + Math.sin(a) * 23;
            Path2D s = new Path2D.Double();
            for (int k = 0; k <= 30; k++)
            {
                double t = k / 30.0, r = 0.5 + t * 3.2, b = a + t * Math.PI * 2.4;
                double x = cx + Math.cos(b) * r, y = cy + Math.sin(b) * r;
                if (k == 0) s.moveTo(x, y); else s.lineTo(x, y);
            }
            inkShape(g, s, 0.9);
        }
        return g;
    }

    /** Moldura da Luz: círculo com raios de sol saindo, curtos e longos alternados. */
    static Graphics2D sunCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 21, 1.6);
        inkCircle(g, 32, 33, 18.5, 0.7);
        for (int i = 0; i < 16; i++)
        {
            double a = i * Math.PI * 2 / 16;
            double len = i % 2 == 0 ? 8 : 4;
            inkLine(g, 32 + Math.cos(a) * 22.5, 33 + Math.sin(a) * 22.5, 32 + Math.cos(a) * (22.5 + len), 33 + Math.sin(a) * (22.5 + len), i % 2 == 0 ? 1.3 : 0.9);
        }
        return g;
    }

    /** Funil de furacão: elipses empilhadas, largas em cima, com linhas de vento e pedrinhas girando. */
    static BufferedImage hurricane()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        double[][] rings = {{32, 19, 15, 3.2}, {31, 24.5, 12, 2.7}, {32.5, 29.5, 9.5, 2.3}, {31.5, 34, 7, 1.9}, {32.5, 38, 5, 1.5}, {32, 41.5, 3.4, 1.2}, {32.5, 44.5, 2, 0.9}};
        for (double[] r : rings)
            inkShape(g, new Arc2D.Double(r[0] - r[2], r[1] - r[3], r[2] * 2, r[3] * 2, 200, 320, Arc2D.OPEN), 1.1);
        Path2D tail = new Path2D.Double();
        tail.moveTo(32, 45.5);
        tail.curveTo(31, 48, 33, 49, 31.5, 51);
        inkShape(g, tail, 1.0);
        inkLine(g, 22, 52, 42, 52, 0.9);
        for (double[] d : new double[][]{{17, 26}, {46, 22}, {44, 36}})
            inkShape(g, new Rectangle2D.Double(d[0] - 1, d[1] - 1, 2, 2), 0.8);
        g.dispose();
        return downsample(big);
    }

    /** Espada e lanças em pé saindo de um círculo de luz no chão. */
    static BufferedImage lightArsenal()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        inkShape(g, new Ellipse2D.Double(18, 45, 28, 6), 1.1);
        // Espada no meio.
        Path2D blade = new Path2D.Double();
        blade.moveTo(32, 15);
        blade.lineTo(34.2, 19);
        blade.lineTo(34.2, 37);
        blade.lineTo(29.8, 37);
        blade.lineTo(29.8, 19);
        blade.closePath();
        inkShape(g, blade, 1.2);
        inkLine(g, 32, 19, 32, 36, 0.6);
        inkShape(g, new Rectangle2D.Double(26, 37, 12, 2), 1.1);
        inkLine(g, 32, 39, 32, 44, 1.6);
        inkCircle(g, 32, 45.5, 1.3, 0.8);
        // Duas lanças dos lados.
        for (double x : new double[]{22, 42})
        {
            Path2D head = new Path2D.Double();
            head.moveTo(x, 20);
            head.lineTo(x + 2, 25);
            head.lineTo(x, 27);
            head.lineTo(x - 2, 25);
            head.closePath();
            inkShape(g, head, 1.0);
            inkLine(g, x, 27, x, 47, 1.0);
        }
        g.dispose();
        return downsample(big);
    }

    /** Correntes de Luz: quatro correntes em X, de elos alternados, presas num aro no meio. */
    static BufferedImage lightChains()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        for (int c = 0; c < 4; c++)
        {
            double ang = Math.PI / 4 + c * Math.PI / 2;
            for (int k = 0; k < 3; k++)
            {
                double d = 8.5 + k * 5.6;
                double cx = 32 + Math.cos(ang) * d, cy = 33 + Math.sin(ang) * d;
                Shape link = k % 2 == 0
                        ? new RoundRectangle2D.Double(-3.6, -2.1, 7.2, 4.2, 4, 4)
                        : new RoundRectangle2D.Double(-3.6, -0.7, 7.2, 1.4, 1.4, 1.4);
                inkShape(g, AffineTransform.getTranslateInstance(cx, cy).createTransformedShape(
                        AffineTransform.getRotateInstance(ang).createTransformedShape(link)), 1.1);
            }
        }
        inkCircle(g, 32, 33, 4.6, 1.2);
        g.dispose();
        return downsample(big);
    }

    /** Textura do vento do furacão (64x64, repete nos dois sentidos): faixas brancas inclinadas, translúcidas. */
    static BufferedImage windTexture()
    {
        int size = 64;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Random r = new Random(9);
        double[] field = new double[size * size];
        for (int s = 0; s < 26; s++)
        {
            double cx = r.nextDouble() * size, cy = r.nextDouble() * size;
            double len = 14 + r.nextDouble() * 30, thick = 0.8 + r.nextDouble() * 1.8, power = 0.4 + r.nextDouble() * 0.6;
            for (int y = 0; y < size; y++)
                for (int x = 0; x < size; x++)
                {
                    // Distância com a textura "dando a volta" (para repetir sem emenda).
                    double dx = x - cx, dy = y - cy;
                    dx -= Math.round(dx / size) * size;
                    dy -= Math.round(dy / size) * size;
                    double along = dx * 0.97 + dy * 0.25, across = -dx * 0.25 + dy * 0.97;
                    double f = Math.max(0, 1 - Math.abs(along) / (len / 2)) * Math.exp(-across * across / (thick * thick));
                    field[y * size + x] += f * power;
                }
        }
        for (int y = 0; y < size; y++)
            for (int x = 0; x < size; x++)
            {
                double v = Math.min(1, field[y * size + x]);
                int a = (int) (40 + v * 200);
                int c = (int) (215 + v * 40);
                img.setRGB(x, y, (a << 24) | (c << 16) | (c << 8) | c);
            }
        return img;
    }

    // ---------- outros ----------

    static BufferedImage effectIcon(String[] art)
    {
        BufferedImage icon = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 18; y++)
            for (int x = 0; x < 18; x++)
            {
                int c = switch (art[y].charAt(x)) {
                    case 'o' -> 0xFF2A1A12;
                    case 'y' -> 0xFFFFD83A;
                    case 'W' -> 0xFFFFFBE0;
                    case 'r' -> 0xFFE0561E;
                    case 'b' -> 0xFF6B4A36;
                    default -> 0;
                };
                icon.setRGB(x, y, c);
            }
        return icon;
    }

    /** Marca de queimado quadrada: chão tostado com bordas de cinza, um pouco irregulares, e pontos de carvão. */
    static BufferedImage scorch()
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        Random r = new Random(5);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int edge = Math.min(Math.min(x, y), Math.min(15 - x, 15 - y));
                if (edge == 0 && r.nextInt(3) == 0)
                    continue; // borda lascada
                int alpha = edge == 0 ? 120 : edge == 1 ? 190 : 225;
                int shade = edge <= 1 ? 0x3A2A20 : (r.nextInt(5) == 0 ? 0x0A0604 : 0x1C120C);
                img.setRGB(x, y, (alpha << 24) | shade);
            }
        return img;
    }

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
    }
}

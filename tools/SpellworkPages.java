import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Arte das páginas da quarta leva (SpellworkEntity), 64x64, e a tinta dos ícones (16x16; o ItemSprites estiliza depois).
 * Usa as molduras e a tinta de MorePages.
 * Uso: javac -encoding UTF-8 -d build/tools tools/MorePages.java tools/SpellworkPages.java
 *      java -cp build/tools SpellworkPages src/main/resources/assets/magick/textures
 */
public class SpellworkPages extends MorePages
{
    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        Map<String, BufferedImage> art = new LinkedHashMap<>();
        art.put("ember_anvil_page", anvil());
        art.put("geyser_trail_page", geysers());
        art.put("granite_pendulum_page", pendulum());
        art.put("coil_cage_page", coils());
        art.put("rolling_avalanche_page", avalanche());
        art.put("heavy_moon_page", moon());
        art.put("funeral_bell_page", bell());
        art.put("hungry_garden_page", garden());
        art.put("sun_prism_page", prism());
        art.put("gale_disc_page", disc());
        for (var e : art.entrySet())
            write(e.getValue(), new File(root, "page/" + e.getKey() + ".png"));

        Map<String, String[]> icons = new LinkedHashMap<>();
        icons.put("ember_anvil_page", new String[]{
                "....X.....", "...X.X....", "....X.....", ".XXXXXXXX.", "XXXXXXXXXX", "...XXXX...",
                "....XX....", "...XXXX...", "..XXXXXX..", "..........", ".X.X..X.X.", ".........."});
        icons.put("geyser_trail_page", new String[]{
                "........X.", ".......X.X", "....X...X.", "...X.X..X.", "....X...X.", ".X..X...X.",
                "X.X.X...X.", ".X..X..XXX", ".X..X..XXX", "XXXXXXXXXX", "..........", ".........."});
        icons.put("granite_pendulum_page", new String[]{
                "XXXXXXXXXX", "....X.....", "....X.....", ".....X....", ".....X....", "......X...",
                "......X...", ".....XXX..", "....XXXXX.", "....XXXXX.", ".....XXX..", ".........."});
        icons.put("coil_cage_page", new String[]{
                "X........X", "X.X..X...X", "XX.XX.X.XX", "X........X", "X..X..X..X", "X.X.XX.X.X",
                "X........X", "X.X..X.X.X", "XX.XX.X.XX", "X........X", "XXXXXXXXXX", ".........."});
        icons.put("rolling_avalanche_page", new String[]{
                "..........", "......XXX.", ".....X..XX", ".....X.X.X", "..X...XXX.", ".X.X..X...",
                "..X..X....", "....X..X..", "..XX..X...", "XXXXXXXXXX", "..........", ".........."});
        icons.put("heavy_moon_page", new String[]{
                "...XXXX...", ".XX....XX.", ".X......X.", "X..XXXX..X", "X.XXX.XX.X", "X.XXXXXX.X",
                "X.XX.XXX.X", "X..XXXX..X", ".X......X.", ".XX....XX.", "...XXXX...", ".........."});
        icons.put("funeral_bell_page", new String[]{
                "....XX....", "...XXXX...", "..XX..XX..", "..X....X..", "..X....X..", ".XX....XX.",
                ".X......X.", "XXXXXXXXXX", "....XX....", "...X..X...", "X........X", ".X......X."});
        icons.put("hungry_garden_page", new String[]{
                ".X.X..X.X.", "XXXX..XXXX", "X..X..X..X", "XXXX..XXXX", ".X.X..X.X.", "..X....X..",
                "..X....X..", "...X..X...", "...X..X...", "XXXXXXXXXX", "..........", ".........."});
        icons.put("sun_prism_page", new String[]{
                "....XX....", "...X..X...", "...X..X...", "..X....X..", "..XXXXXX..", "...X..X...",
                "..X.X.X.X.", ".X..X..X..", "X...X...X.", "....X.....", "..........", ".........."});
        icons.put("gale_disc_page", new String[]{
                "...XXXX...", ".XX....XX.", "X..XXXX..X", "X.X....X.X", "X.X.XX.X.X", "X.X.XX.X.X",
                "X.X....X.X", "X..XXXX..X", ".XX....XX.", "...XXXX...", "X.X.X.X.X.", ".........."});
        for (var e : icons.entrySet())
        {
            BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            String[] rows = e.getValue();
            if (rows.length != 12)
                throw new IllegalStateException(e.getKey() + ": precisa de 12 linhas");
            for (int y = 0; y < 12; y++)
            {
                if (rows[y].length() != 10)
                    throw new IllegalStateException(e.getKey() + " linha " + y);
                for (int x = 0; x < 10; x++)
                    if (rows[y].charAt(x) == 'X')
                        img.setRGB(x + 3, y + 2, 0xFF281C16);
            }
            ImageIO.write(img, "png", new File(root, "item/" + e.getKey() + ".png"));
        }
    }

    static BufferedImage done(Graphics2D g, BufferedImage big)
    {
        g.dispose();
        return downsample(big);
    }

    /** Bigorna caindo, rastro de brasa e a poça embaixo. */
    static BufferedImage anvil()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new Rectangle2D.Double(20, 22, 24, 5), 1.2);
        inkShape(g, new Rectangle2D.Double(27, 27, 10, 5), 1.0);
        inkShape(g, new Rectangle2D.Double(23, 32, 18, 4), 1.2);
        for (int i = 0; i < 3; i++)
            inkLine(g, 26 + i * 6, 12, 26 + i * 6, 19, 0.9);
        inkShape(g, new Ellipse2D.Double(20, 41, 24, 5), 1.0);
        return done(g, big);
    }

    /** Fila de gêiseres, cada um mais alto. */
    static BufferedImage geysers()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        for (int i = 0; i < 4; i++)
        {
            double x = 19 + i * 8.5, top = 38 - i * 5;
            inkLine(g, x, 45, x, top, 1.6);
            inkCircle(g, x - 2, top - 1, 1.5, 0.9);
            inkCircle(g, x + 2, top - 2, 1.5, 0.9);
        }
        inkLine(g, 14, 45, 50, 45, 1.2);
        return done(g, big);
    }

    /** Pêndulo de pedra no meio do balanço, com o arco tracejado. */
    static BufferedImage pendulum()
    {
        BufferedImage big = canvas();
        Graphics2D g = stoneFrame(big);
        inkLine(g, 18, 15, 46, 15, 1.4);
        inkLine(g, 32, 15, 40, 36, 1.0);
        inkRock(g, 41, 40, 5, 1.2, 7);
        for (int i = 0; i < 6; i++)
        {
            double a = Math.toRadians(-60 + i * 22);
            inkCircle(g, 32 + Math.sin(a) * 26, 15 + Math.cos(a) * 26, 0.6, 0.8);
        }
        return done(g, big);
    }

    /** Quatro bobinas com raios entre elas. */
    static BufferedImage coils()
    {
        BufferedImage big = canvas();
        Graphics2D g = diamond(big);
        double[][] at = {{21, 22}, {43, 22}, {21, 42}, {43, 42}};
        for (double[] p : at)
        {
            inkLine(g, p[0], p[1] - 4, p[0], p[1] + 4, 1.6);
            for (int k = -1; k <= 1; k++)
                inkLine(g, p[0] - 2, p[1] + k * 2.5, p[0] + 2, p[1] + k * 2.5, 0.8);
        }
        inkBolt(g, 0.9, 21, 22, 28, 20, 33, 24, 43, 22);
        inkBolt(g, 0.9, 21, 42, 29, 44, 35, 40, 43, 42);
        inkBolt(g, 0.9, 21, 22, 19, 30, 23, 34, 21, 42);
        inkBolt(g, 0.9, 43, 22, 45, 31, 41, 35, 43, 42);
        return done(g, big);
    }

    /** Bola de neve rolando morro abaixo, rastro atrás. */
    static BufferedImage avalanche()
    {
        BufferedImage big = canvas();
        Graphics2D g = hexFrame(big);
        inkLine(g, 14, 24, 50, 46, 1.2);
        inkCircle(g, 38, 31, 7, 1.4);
        inkCrystal(g, 35, 28, 41, 34, 2, 0.8);
        for (int i = 0; i < 3; i++)
            inkLine(g, 18 + i * 5, 22 + i * 3, 24 + i * 5, 22 + i * 3, 0.8);
        return done(g, big);
    }

    /** Lua com crateras e a órbita em volta de um ponto. */
    static BufferedImage moon()
    {
        BufferedImage big = canvas();
        Graphics2D g = voidFrame(big);
        inkShape(g, new Ellipse2D.Double(14, 26, 36, 14), 0.8);
        inkCircle(g, 32, 33, 2, 1.2);
        inkCircle(g, 44, 27, 6, 1.4);
        inkCircle(g, 42, 25, 1.4, 0.7);
        inkCircle(g, 46, 29, 1.1, 0.7);
        return done(g, big);
    }

    /** Sino grande com ondas do toque. */
    static BufferedImage bell()
    {
        BufferedImage big = canvas();
        Graphics2D g = bloodFrame(big);
        Path2D p = new Path2D.Double();
        p.moveTo(24, 40);
        p.curveTo(25, 22, 28, 18, 32, 18);
        p.curveTo(36, 18, 39, 22, 40, 40);
        p.closePath();
        inkShape(g, p, 1.3);
        inkLine(g, 21, 40, 43, 40, 1.3);
        inkCircle(g, 32, 43, 1.8, 1.0);
        for (int i = 0; i < 2; i++)
        {
            inkShape(g, new Arc2D.Double(12 - i * 3, 24 - i * 3, 12, 20 + i * 6, 110, 140, Arc2D.OPEN), 0.8);
            inkShape(g, new Arc2D.Double(40 + i * 3, 24 - i * 3, 12, 20 + i * 6, -70, 140, Arc2D.OPEN), 0.8);
        }
        return done(g, big);
    }

    /** Duas flores com bocas dentadas. */
    static BufferedImage garden()
    {
        BufferedImage big = canvas();
        Graphics2D g = leafCircle(big);
        for (int s : new int[]{-1, 1})
        {
            double x = 32 + s * 8;
            inkTendril(g, 32, 46, x - s * 3, 38, x, 30, 1.0);
            inkShape(g, new Arc2D.Double(x - 6, 20, 12, 10, 0, 180, Arc2D.OPEN), 1.1);
            inkShape(g, new Arc2D.Double(x - 6, 26, 12, 8, 180, 180, Arc2D.OPEN), 1.1);
            for (int k = 0; k < 4; k++)
                inkLine(g, x - 4.5 + k * 3, 25, x - 3.5 + k * 3, 27.5, 0.7);
        }
        inkLeaf(g, 26, 44, -2.3, 6, 0.8);
        inkLeaf(g, 38, 44, -0.8, 6, 0.8);
        return done(g, big);
    }

    /** Prisma partindo um raio em três. */
    static BufferedImage prism()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        Path2D p = new Path2D.Double();
        p.moveTo(32, 18);
        p.lineTo(40, 32);
        p.lineTo(24, 32);
        p.closePath();
        inkShape(g, p, 1.3);
        for (int j = -1; j <= 1; j++)
            inkLine(g, 32, 32, 32 + j * 10, 46, 1.0);
        return done(g, big);
    }

    /** Disco de vento com lâminas curvas e a seta de volta. */
    static BufferedImage disc()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        inkCircle(g, 32, 33, 4, 1.2);
        for (int i = 0; i < 3; i++)
            inkCrescent(g, 32, 33, 9, i * Math.PI * 2 / 3, 1.0);
        return done(g, big);
    }
}

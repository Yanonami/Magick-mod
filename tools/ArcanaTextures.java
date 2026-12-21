import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Texturas da Arcana: o Espelho Arcano (metades de baixo e de cima, moldura escura com filete de prata
 * e vidro violeta-prateado com reflexos) e o selo do portão (talismã 48x48 cortado em 9 pedaços).
 * Uso: java tools/ArcanaTextures.java src/main/resources/assets/magick/textures
 */
public class ArcanaTextures
{
    static final Random R = new Random(77);
    static final int FRAME = 0x241A20, FRAME_D = 0x140E12, SILVER = 0xB8B4C8, SILVER_D = 0x7A7690,
            GLASS_D = 0x2A2440, GLASS = 0x4A4470, GLASS_L = 0x8A86B8, SHEEN = 0xD8D8F0, GEM = 0xC0182A,
            PAPER = 0xC8B890, PAPER_D = 0xA89870, INK = 0x8A1010, INK_D = 0x500808, CORD = 0x3A2A1A;

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        write(mirror(false), new File(root, "block/arcane_mirror_bottom.png"));
        write(mirror(true), new File(root, "block/arcane_mirror_top.png"));
        write(frame(), new File(root, "block/arcane_mirror_frame.png"));
        BufferedImage seal = seal();
        for (int i = 0; i < 9; i++)
            write(seal.getSubimage(i % 3 * 16, i / 3 * 16, 16, 16), new File(root, "block/pact_seal_" + i + ".png"));
        write(seal, new File(root, "gui/pact_seal_full.png"));
        write(mirrorItem(), new File(root, "item/arcane_mirror.png"));
    }

    static int noise(int rgb, int n)
    {
        int d = R.nextInt(n * 2 + 1) - n;
        int r = Math.max(0, Math.min(255, (rgb >> 16 & 255) + d)), g = Math.max(0, Math.min(255, (rgb >> 8 & 255) + d)),
                b = Math.max(0, Math.min(255, (rgb & 255) + d));
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    static int mix(int a, int b, double t)
    {
        int r = (int) ((a >> 16 & 255) * (1 - t) + (b >> 16 & 255) * t), g = (int) ((a >> 8 & 255) * (1 - t) + (b >> 8 & 255) * t),
                bl = (int) ((a & 255) * (1 - t) + (b & 255) * t);
        return r << 16 | g << 8 | bl;
    }

    /** Glass color at a point of the full 14x32 mirror (x 0..13, y 0..31 from the top). */
    static int glass(int x, int y)
    {
        double t = y / 31.0;
        int base = mix(GLASS_L, GLASS_D, t * 0.9);
        int d = x + (31 - y);
        if (d % 11 == 0 || d % 11 == 1 && y % 3 != 0) return noise(mix(base, SHEEN, 0.6), 4);
        return noise(base, 5);
    }

    /** Uma metade do espelho: colunas 1..14 são o espelho (moldura de 2 px com filete de prata). */
    static BufferedImage mirror(boolean top)
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 1; x < 15; x++)
            {
                int gy = top ? y : y + 16, gx = x - 1;
                boolean side = gx == 0 || gx == 13, trim = gx == 1 || gx == 12;
                boolean archOut = top && (y < 3 && (gx < 3 - y || gx > 10 + y)), archTop = top && y <= 3 && !archOut && (y == 0 || gx <= 3 - y + 1 || gx >= 10 + y - 1);
                boolean bottom = !top && (y >= 14), bottomTrim = !top && y == 13;
                int c;
                if (archOut) c = 0;
                else if (side || archTop && y <= 1 || bottom) c = noise((x + y) % 5 == 0 ? FRAME_D : FRAME, 4);
                else if (trim || archTop || bottomTrim) c = noise((x + y) % 2 == 0 ? SILVER : SILVER_D, 6);
                else c = glass(gx, gy);
                if (top && y == 0 && (gx == 6 || gx == 7)) c = noise(GEM, 10);
                if (top && y == 1 && (gx == 6 || gx == 7)) c = noise(0xFF4050, 10);
                img.setRGB(x, y, c);
            }
        return img;
    }

    static BufferedImage frame()
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
                img.setRGB(x, y, noise((x * 3 + y) % 7 == 0 ? FRAME_D : FRAME, 4));
        return img;
    }

    /** O talismã do selo: papel velho com borda, um círculo de tinta vermelha, cruz e runas, e cordões. */
    static BufferedImage seal()
    {
        BufferedImage img = new BufferedImage(48, 48, BufferedImage.TYPE_INT_ARGB);
        double c = 23.5;
        for (int y = 0; y < 48; y++)
            for (int x = 0; x < 48; x++)
            {
                double dx = x - c, dy = y - c, r = Math.hypot(dx, dy), a = Math.atan2(dy, dx);
                int col;
                boolean paper = x >= 8 && x <= 39;
                if (!paper)
                    col = (y % 6 == 0 || y % 6 == 1) && (x == 6 || x == 7 || x == 40 || x == 41) ? noise(CORD, 6) : 0;
                else
                {
                    col = noise((x + y * 3) % 13 == 0 ? PAPER_D : PAPER, 6);
                    if (x == 8 || x == 39 || y == 0 || y == 47) col = noise(PAPER_D, 6);
                    if (x == 10 || x == 37) col = noise(INK_D, 8);
                    boolean ring = Math.abs(r - 13) < 1.0 || Math.abs(r - 10.5) < 0.6;
                    boolean cross = r < 10 && (Math.abs(dx) < 0.8 || Math.abs(dy) < 0.8 || Math.abs(Math.abs(dx) - Math.abs(dy)) < 0.8);
                    boolean eye = r < 3.2 && Math.abs(dy) < 1.8 && Math.abs(dx) < 3.2;
                    boolean rune = r > 13.5 && r < 15.5 && Math.floorMod((int) Math.round(a * 10), 3) == 0 && y > 4 && y < 43;
                    boolean script = (y < 8 || y > 39) && x > 13 && x < 34 && ((x + y / 2) % 3 == 0) && y % 5 != 0;
                    if (eye) col = noise(r < 1.3 ? 0x101010 : INK, 6);
                    else if (ring || cross) col = noise(INK, 10);
                    else if (rune || script) col = noise(INK_D, 8);
                }
                img.setRGB(x, y, col);
            }
        return img;
    }

    static BufferedImage mirrorItem()
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 3; x < 13; x++)
            {
                int gx = x - 3;
                boolean archOut = y < 2 && (gx < 2 - y || gx > 7 + y);
                if (archOut) continue;
                boolean frame = gx == 0 || gx == 9 || y == 15 || y == 0;
                boolean trim = gx == 1 || gx == 8 || y == 14 || y == 1;
                int c = frame ? noise(FRAME, 4) : trim ? noise(SILVER, 6) : glass(gx * 14 / 10, y * 2);
                if (y == 0 && (gx == 4 || gx == 5)) c = noise(GEM, 10);
                img.setRGB(x, y, c | 0xFF000000);
            }
        return img;
    }

    static void write(BufferedImage img, File f) throws Exception
    {
        f.getParentFile().mkdirs();
        ImageIO.write(img, "png", f);
    }
}

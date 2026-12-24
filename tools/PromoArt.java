import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Arte de divulgação: a capa (foto do jogo com o título) e o ícone quadrado do mod.
 * javac -encoding UTF-8 -d build/tools tools/PromoArt.java
 * java -cp build/tools PromoArt <foto da capa> <ícone 16x16 do livro> <pasta de saída>
 */
public class PromoArt
{
    public static void main(String[] args) throws Exception
    {
        BufferedImage shot = ImageIO.read(new File(args[0]));
        BufferedImage book = ImageIO.read(new File(args[1]));
        File out = new File(args[2]);
        out.mkdirs();
        ImageIO.write(cover(shot, 1920, 1080, 210, 54), "png", new File(out, "capa.png"));
        ImageIO.write(cover(shot, 1200, 400, 150, 34), "png", new File(out, "banner.png"));
        ImageIO.write(icon(book, 512), "png", new File(out, "icone.png"));
    }

    /** A foto cortada no tamanho pedido, escurecida embaixo, com "DECIMANCY" e o subtítulo. */
    static BufferedImage cover(BufferedImage shot, int w, int h, int title, int sub)
    {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        smooth(g);
        double s = Math.max(w / (double) shot.getWidth(), h / (double) shot.getHeight());
        int sw = (int) (shot.getWidth() * s), sh = (int) (shot.getHeight() * s);
        g.drawImage(shot, (w - sw) / 2, (h - sh) / 2, sw, sh, null);
        g.setPaint(new GradientPaint(0, h * 0.35f, new Color(10, 6, 30, 0), 0, h, new Color(10, 6, 30, 215)));
        g.fillRect(0, 0, w, h);
        int base = (int) (h - sub * 2.6);
        text(g, "DECIMANCY", new Font(Font.SERIF, Font.BOLD, title), w / 2, base - sub, new Color(0xFFE7A8), new Color(0xC9852E), title / 14f);
        text(g, "Magias, patronos, rituais e criaturas em dez elementos", new Font(Font.SANS_SERIF, Font.BOLD, sub), w / 2, base + (int) (sub * 0.9),
                new Color(0xF2EEFF), new Color(0xF2EEFF), sub / 9f);
        g.dispose();
        return img;
    }

    /** O livro de magias ampliado, sem borrar os pixels, num disco escuro com brilho. */
    static BufferedImage icon(BufferedImage book, int size)
    {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        smooth(g);
        g.setPaint(new RadialGradientPaint(size / 2f, size / 2f, size / 2f, new float[] {0f, 0.7f, 1f},
                new Color[] {new Color(0x6A3FC8), new Color(0x2A1650), new Color(0x120A26)}));
        g.fillRoundRect(0, 0, size, size, size / 5, size / 5);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        int b = size * 3 / 4;
        g.drawImage(book, (size - b) / 2, (size - b) / 2, b, b, null);
        g.dispose();
        return img;
    }

    static void text(Graphics2D g, String s, Font f, int cx, int baseline, Color top, Color bottom, float outline)
    {
        GlyphVector gv = f.createGlyphVector(g.getFontRenderContext(), s);
        Rectangle bounds = gv.getPixelBounds(null, 0, 0);
        Shape shape = AffineTransform.getTranslateInstance(cx - bounds.width / 2.0 - bounds.x, baseline).createTransformedShape(gv.getOutline());
        Rectangle r = shape.getBounds();
        for (int i = 4; i >= 1; i--)                                                  // sombra/brilho escuro
        {
            g.setColor(new Color(0, 0, 0, 40));
            g.setStroke(new BasicStroke(outline * 2 * i, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(shape);
        }
        g.setColor(new Color(0x1A0E2E));
        g.setStroke(new BasicStroke(outline * 2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(shape);
        g.setPaint(new GradientPaint(0, r.y, top, 0, r.y + r.height, bottom));
        g.fill(shape);
    }

    static void smooth(Graphics2D g)
    {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    }
}

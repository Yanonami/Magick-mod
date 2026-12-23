import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.CRC32;

/**
 * Passa as texturas de bloco (textures/block) para o estilo dos ícones (ver ItemSprites): mais contraste, sombras mais
 * frias e luzes mais quentes, tons em degraus e uma borda chanfrada (clara no alto à esquerda, escura embaixo à
 * direita). Peças que formam um desenho maior com as vizinhas (o selo do pacto, o espelho, as brasas) não ganham a borda.
 * Ele pinta por cima do que as ferramentas antigas (MetalTextures, RitualTextures, ArcanaTextures) escreveram e anota
 * em tools/BlockStyle.done o que já pintou, para não pintar duas vezes: rode depois delas.
 * Uso: javac -encoding UTF-8 -d build/tools tools/ItemSprites.java tools/BlockStyle.java
 *      java -cp build/tools BlockStyle src/main/resources/assets/magick/textures/block tools/BlockStyle.done
 */
public class BlockStyle
{
    public static void main(String[] args) throws Exception
    {
        File dir = new File(args[0]), doneFile = new File(args[1]);
        Set<String> done = new HashSet<>(doneFile.exists() ? Files.readAllLines(doneFile.toPath()) : java.util.List.of());
        Set<String> now = new HashSet<>();
        for (File f : dir.listFiles((d, n) -> n.endsWith(".png")))
        {
            // Os minérios ficam como MetalTextures os desenhou (o usuário preferiu assim).
            if (f.getName().endsWith("_ore_overlay.png"))
                continue;
            if (done.contains(crc(f)))
            {
                now.add(crc(f));
                continue;
            }
            String n = f.getName().replace(".png", "");
            BufferedImage img = ImageIO.read(f);
            BufferedImage out = style(img, bevel(n));
            ImageIO.write(out, "png", f);
            now.add(crc(f));
            System.out.println("estilo: " + n);
        }
        Files.write(doneFile.toPath(), now.stream().sorted().toList());
    }

    static boolean bevel(String n)
    {
        return !n.startsWith("pact_seal") && !n.startsWith("arcane_mirror") && !n.startsWith("soul_brazier_coals");
    }

    static String crc(File f) throws Exception
    {
        CRC32 c = new CRC32();
        c.update(Files.readAllBytes(f.toPath()));
        return Long.toHexString(c.getValue());
    }

    /** Textura comum: contraste, matiz deslocada pela luz, degraus e (quase sempre) a borda chanfrada. */
    static BufferedImage style(BufferedImage src, boolean bevel)
    {
        int w = src.getWidth(), h = src.getHeight();
        double mean = 0;
        int count = 0;
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
                if ((src.getRGB(x, y) >>> 24) > 0)
                {
                    mean += bright(src.getRGB(x, y));
                    count++;
                }
        mean = count == 0 ? 0.5 : mean / count;
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
            {
                int argb = src.getRGB(x, y), a = argb >>> 24;
                if (a == 0)
                    continue;
                float[] hsb = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
                float b = (float) (mean + (hsb[2] - mean) * 1.3);
                // Borda chanfrada do bloco (o pixel de cada lado da textura, que é um bloco).
                int edge = x % 16 == 0 || y % 16 == 0 ? 1 : x % 16 == 15 || y % 16 == 15 ? -1 : 0;
                if (bevel && edge > 0)
                    b = b * 1.18f + 0.05f;
                else if (bevel && edge < 0)
                    b *= 0.62f;
                b = Math.max(0.02f, Math.min(1, Math.round(b * 14) / 14f));
                float d = (float) (b - mean), hue = hsb[0], sat = hsb[1];
                if (sat > 0.06f)
                {
                    hue = ItemSprites.toward(hue, d < 0 ? 0.70f : 0.13f, Math.min(0.05f, Math.abs(d) * 0.12f));
                    sat = Math.min(1, sat * (d < 0 ? 1.15f : 0.92f) + 0.04f);
                }
                out.setRGB(x, y, a << 24 | ItemSprites.hsb(hue, sat, b));
            }
        return out;
    }

    static float bright(int argb)
    {
        return Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null)[2];
    }

}

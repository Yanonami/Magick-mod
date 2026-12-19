import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

/** Gera o ícone do Compêndio Arcano. Uso: java tools/CompendiumTexture.java src/main/resources/assets/magick/textures */
public class CompendiumTexture
{
    public static void main(String[] args) throws Exception
    {
        String[] rows = {
                "................",
                "..oooooooooooo..",
                ".oSCCCCCCCCCCPo.",
                ".oSCCCCCCCCCCPo.",
                ".oSCCCCGGCCCCPo.",
                ".oSCCCGCCGCCCPo.",
                ".oSCCGCYYCGCCPo.",
                ".oSCGCCYYCCGCPo.",
                ".oSCGGGGGGGGCPo.",
                ".oSCCCCCCCCCCPo.",
                ".oSCCCCCCCCCCPo.",
                ".oSCCCCCCCCCCPo.",
                ".oSCCCCCCCCCCPo.",
                ".oSppppppppppPo.",
                "..oooooooooooo..",
                "................",
        };
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int c = switch (rows[y].charAt(x))
                {
                    case 'o' -> 0xFF1A0F26;   // contorno
                    case 'S' -> 0xFF2C1840;   // lombada
                    case 'C' -> 0xFF4B2A6E;   // capa roxa
                    case 'G' -> 0xFFE0B040;   // símbolo dourado
                    case 'Y' -> 0xFFFFF0A0;   // brilho do símbolo
                    case 'P' -> 0xFFEFE4C8;   // borda das folhas
                    case 'p' -> 0xFFD8CBA8;   // folhas embaixo
                    default -> 0;
                };
                img.setRGB(x, y, c);
            }
        // Leve variação na capa, para não ficar chapada.
        for (int y = 2; y < 13; y++)
            for (int x = 3; x < 13; x++)
                if (img.getRGB(x, y) == 0xFF4B2A6E && ((x * 7 + y * 13) % 5 == 0))
                    img.setRGB(x, y, 0xFF573280);
        File out = new File(args[0], "item/arcane_compendium.png");
        ImageIO.write(img, "png", out);
        System.out.println("wrote " + out);
    }
}

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * A pele do mago (formato de pele de jogador 64x64): rosto velho de barba grisalha, manto roxo-escuro. A armadura do
 * elemento vai por cima, então quase só o rosto e as mãos aparecem.
 * Uso: javac -d build/tools tools/WizardSkin.java && java -cp build/tools WizardSkin src/main/resources/assets/magick/textures/entity
 */
public class WizardSkin
{
    static BufferedImage img = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);

    static void rect(int x, int y, int w, int h, int rgb)
    {
        for (int i = x; i < x + w; i++)
            for (int j = y; j < y + h; j++)
            {
                int n = ((i * 7 + j * 13) % 5 == 0) ? -10 : 0;                     // um pouco de textura
                int r = Math.max(0, ((rgb >> 16) & 255) + n), g = Math.max(0, ((rgb >> 8) & 255) + n), b = Math.max(0, (rgb & 255) + n);
                img.setRGB(i, j, 0xFF000000 | r << 16 | g << 8 | b);
            }
    }

    public static void main(String[] args) throws Exception
    {
        int skin = 0xC89A78, hair = 0xB8B4B0, robe = 0x3A2A5A, trim = 0xC8A048, dark = 0x22183A;
        rect(0, 0, 32, 16, skin);                                                      // cabeça
        rect(8, 0, 8, 8, hair);                                                        // topo
        rect(24, 8, 8, 8, hair);                                                       // nuca
        rect(0, 8, 8, 3, hair);
        rect(16, 8, 8, 3, hair);
        rect(8, 8, 8, 2, hair);                                                        // franja
        img.setRGB(9, 12, 0xFFF4F4F4); img.setRGB(10, 12, 0xFF2A4A8A);                 // olhos
        img.setRGB(13, 12, 0xFF2A4A8A); img.setRGB(14, 12, 0xFFF4F4F4);
        rect(9, 11, 2, 1, 0x8A8480); rect(13, 11, 2, 1, 0x8A8480);                     // sobrancelhas
        rect(8, 14, 8, 2, hair); rect(10, 13, 4, 1, hair);                             // barba e bigode
        rect(0, 14, 8, 2, hair); rect(16, 14, 8, 2, hair);
        rect(16, 16, 24, 16, robe);                                                    // tronco
        rect(20, 30, 8, 2, trim);                                                      // cinto
        rect(23, 20, 2, 10, trim);                                                     // faixa da frente
        rect(40, 16, 16, 16, robe);                                                    // braço direito
        rect(40, 29, 16, 3, skin);                                                     // mão
        rect(32, 48, 16, 16, robe);                                                    // braço esquerdo
        rect(32, 61, 16, 3, skin);
        rect(0, 16, 16, 16, dark);                                                     // pernas
        rect(16, 48, 16, 16, dark);
        File out = new File(args[0], "wizard.png");
        ImageIO.write(img, "png", out);
        System.out.println(out);
    }
}

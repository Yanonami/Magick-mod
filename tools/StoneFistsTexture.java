import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Textura própria da manopla dos Punhos de Pedra (32x32): quatro "ladrilhos" de 16x16 de pedra
 * dourada (âmbar, como arenito), cada face de cada bloco da manopla usa um deles inteiro. Cada
 * ladrilho tem contorno escuro (o traço de desenho), luz em cima à esquerda, sombra embaixo à
 * direita, rachaduras e grãos.
 * Uso: java tools/StoneFistsTexture.java src/main/resources/assets/magick/textures
 */
public class StoneFistsTexture
{
    static final int OUTLINE = 0x3E2408, SHADOW = 0x9A5E16, BASE = 0xD69A30, LIGHT = 0xEDBE52, SHINE = 0xFADC86, CRACK = 0x6A3E0C;

    public static void main(String[] args) throws Exception
    {
        BufferedImage img = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        for (int t = 0; t < 4; t++)
            tile(img, (t % 2) * 16, (t / 2) * 16, new Random(17 + t * 31));
        ImageIO.write(img, "png", new File(args[0], "entity/stone_fists.png"));
    }

    static void tile(BufferedImage img, int ox, int oy, Random r)
    {
        int[][] c = new int[16][16];
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                // Luz de cima à esquerda: mais claro perto do canto, mais escuro no oposto.
                double light = 1 - (x + y) / 30.0 + (r.nextDouble() - 0.5) * 0.35;
                c[y][x] = light > 0.72 ? LIGHT : light > 0.3 ? BASE : SHADOW;
                if (r.nextInt(14) == 0)
                    c[y][x] = r.nextBoolean() ? SHINE : SHADOW; // grãos
            }
        // Rachaduras: duas linhas tortas saindo da borda.
        for (int k = 0; k < 2; k++)
        {
            int x = 2 + r.nextInt(12), y = r.nextBoolean() ? 1 : 2 + r.nextInt(12);
            int dx = r.nextBoolean() ? 1 : -1;
            for (int s = 0; s < 6 + r.nextInt(4); s++)
            {
                if (x < 1 || y < 1 || x > 14 || y > 14)
                    break;
                c[y][x] = CRACK;
                if (y + 1 < 15 && c[y + 1][x] != CRACK)
                    c[y + 1][x] = c[y + 1][x] == SHADOW ? SHADOW : LIGHT; // brilho logo abaixo da fenda
                if (r.nextInt(3) == 0) x += dx; else y++;
            }
        }
        // Destaque claro na borda de cima/esquerda e sombra na de baixo/direita.
        for (int i = 1; i < 15; i++)
        {
            c[1][i] = SHINE;
            c[i][1] = c[i][1] == CRACK ? CRACK : SHINE;
            c[14][i] = SHADOW;
            c[i][14] = SHADOW;
        }
        // Contorno escuro (traço de desenho), com cantos arredondados.
        for (int i = 0; i < 16; i++)
        {
            c[0][i] = OUTLINE;
            c[15][i] = OUTLINE;
            c[i][0] = OUTLINE;
            c[i][15] = OUTLINE;
        }
        c[1][1] = OUTLINE;
        c[1][14] = OUTLINE;
        c[14][1] = OUTLINE;
        c[14][14] = OUTLINE;
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
                img.setRGB(ox + x, oy + y, 0xFF000000 | c[y][x]);
    }
}

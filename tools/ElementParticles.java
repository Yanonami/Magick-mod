import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Gera as partículas de cada elemento (folhas, cinzas, lascas de pedra, brasas, flocos de neve), em tons de cinza:
 * a cor vem do código, que tinge cada partícula com a paleta do elemento.
 * Uso: java tools/ElementParticles.java src/main/resources/assets/magick/textures
 */
public class ElementParticles
{
    public static void main(String[] args) throws Exception
    {
        File dir = new File(args[0], "particle");
        // X = corpo, H = nervura/brilho, D = sombra/borda
        write(dir, "leaf_0", new String[]{
                "......DX",
                "....DXXX",
                "...DXXHX",
                "..DXXHXD",
                ".DXXHXD.",
                ".DXHXD..",
                ".XHDD...",
                "H.......",
        });
        write(dir, "leaf_1", new String[]{
                "...DD...",
                "..DXXD..",
                ".DXHXXD.",
                ".DXHXXD.",
                ".DXHXXD.",
                "..DHXD..",
                "...HD...",
                "...H....",
        });
        write(dir, "leaf_2", new String[]{
                "........",
                ".DXXD...",
                "DXXXXDD.",
                "DXHHHHXD",
                ".DXXXXXD",
                "..DDXXD.",
                "......H.",
                ".......H",
        });
        write(dir, "ash_0", new String[]{
                "........",
                "........",
                "...DX...",
                "..DXXD..",
                "...XXH..",
                "....D...",
                "........",
                "........",
        });
        write(dir, "ash_1", new String[]{
                "........",
                "........",
                "..D.....",
                "..XXD...",
                "...XXXD.",
                "....DH..",
                "........",
                "........",
        });
        write(dir, "ash_2", new String[]{
                "........",
                "...D....",
                "..DXD...",
                "...XX...",
                "...DX...",
                "....H...",
                "........",
                "........",
        });
        write(dir, "ember_0", new String[]{
                "........",
                "........",
                "...DD...",
                "..DHXD..",
                "..DXXD..",
                "...DD...",
                "........",
                "........",
        });
        write(dir, "ember_1", new String[]{
                "........",
                "........",
                "........",
                "...HX...",
                "...XD...",
                "........",
                "........",
                "........",
        });
        write(dir, "frost_0", new String[]{
                "...H....",
                ".X.H.X..",
                "..XHX...",
                "HHHHHHH.",
                "..XHX...",
                ".X.H.X..",
                "...H....",
                "........",
        });
        write(dir, "frost_1", new String[]{
                "........",
                ".H...H..",
                "..H.H...",
                "...H....",
                "..H.H...",
                ".H...H..",
                "........",
                "........",
        });
        write(dir, "frost_2", new String[]{
                "........",
                "...X....",
                "..XHX...",
                ".XHHHX..",
                "..XHX...",
                "...X....",
                "........",
                "........",
        });
        write(dir, "droplet_0", new String[]{
                "........",
                "...H....",
                "...X....",
                "..HXX...",
                "..XXD...",
                "...D....",
                "........",
                "........",
        });
        write(dir, "droplet_1", new String[]{
                "........",
                "........",
                "...H....",
                "..HXX...",
                "..XXD...",
                "..XDD...",
                "...D....",
                "........",
        });
        write(dir, "droplet_2", new String[]{
                "........",
                "........",
                "........",
                "..HX....",
                ".XXXD...",
                "..DD....",
                "........",
                "........",
        });
        write(dir, "bubble_0", new String[]{
                "........",
                "..XXX...",
                ".H...X..",
                ".H...X..",
                ".X...X..",
                "..XXX...",
                "........",
                "........",
        });
        write(dir, "bubble_1", new String[]{
                "........",
                "........",
                "...XX...",
                "..H..X..",
                "..X..X..",
                "...XX...",
                "........",
                "........",
        });
        write(dir, "debris_0", new String[]{
                "........",
                "..HHX...",
                ".HXXXD..",
                ".XXXXDD.",
                ".XXXDDD.",
                "..DDDD..",
                "........",
                "........",
        });
        write(dir, "debris_1", new String[]{
                "........",
                "........",
                "...HX...",
                "..HXXD..",
                "..XXDD..",
                "...DD...",
                "........",
                "........",
        });
        write(dir, "debris_2", new String[]{
                "........",
                ".HHX....",
                ".HXXXX..",
                "..XXXXD.",
                "...XDDD.",
                "....DD..",
                "........",
                "........",
        });
    }

    static void write(File dir, String name, String[] rows) throws Exception
    {
        BufferedImage img = new BufferedImage(8, 8, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 8; y++)
            for (int x = 0; x < 8; x++)
            {
                int c = switch (rows[y].charAt(x))
                {
                    case 'X' -> 0xFFD0D0D0;
                    case 'H' -> 0xFFFFFFFF;
                    case 'D' -> 0xFF8A8A8A;
                    default -> 0;
                };
                img.setRGB(x, y, c);
            }
        dir.mkdirs();
        ImageIO.write(img, "png", new File(dir, name + ".png"));
    }
}

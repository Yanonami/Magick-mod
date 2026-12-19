import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Ícones (tinta) das páginas de Terra, Água, Raio e Passos de Fogo. O papel da página ocupa as
 * colunas 2..13 e linhas 1..14 do ícone de 16x16, então cada desenho cabe em 10x12 (colunas 3..12,
 * linhas 2..13) para não vazar para fora do papel.
 * Uso: java tools/PageIcons.java src/main/resources/assets/magick/textures
 */
public class PageIcons
{
    public static void main(String[] args) throws Exception
    {
        Map<String, String[]> icons = new LinkedHashMap<>();
        icons.put("boulder_page", new String[]{
                "..X.......",
                ".....XXXX.",
                "....X....X",
                "XX..X.X..X",
                "....X..X.X",
                "XX..X....X",
                ".....XXXX.",
                ".......X..",
                "..........",
                "XXXX..XXXX",
                "....XX....",
                ".........."});
        icons.put("spikes_page", new String[]{
                ".......X..",
                ".......X..",
                "......XX..",
                "......XXX.",
                "....X.XXX.",
                "....X.XXX.",
                "...XX.XXXX",
                ".X.XXXXXXX",
                ".X.XXXXXXX",
                "XXXXXXXXXX",
                "XXXXXXXXXX",
                ".........."});
        icons.put("avalanche_page", new String[]{
                "..X.......",
                "......XXX.",
                ".....X...X",
                "X....X...X",
                "..XX.X...X",
                ".X..X.XXX.",
                ".X..X.....",
                ".XXX......",
                "X.X.......",
                ".X........",
                "XXXXXXXXXX",
                ".X..X..X.."});
        icons.put("wall_page", new String[]{
                "X........X",
                "X........X",
                "X.XXXXXX.X",
                "X.X..X.X.X",
                "..XXXXXX..",
                "..X.X..X..",
                "..XXXXXX..",
                "..X..X.X..",
                "..XXXXXX..",
                "XXXXXXXXXX",
                "..........",
                ".........."});
        icons.put("fists_page", new String[]{
                ".XX.XX.XX.",
                "X..X..X..X",
                "X..X..X..X",
                "XXXXXXXXXX",
                "X........X",
                "X.XXXX...X",
                "X.....X..X",
                ".X.......X",
                "..XXXXXXX.",
                "..X.....X.",
                "..XXXXXXX.",
                ".........."});
        icons.put("flame_steps_page", new String[]{
                "..X..X....",
                ".X.XX.X...",
                ".X..X.X...",
                "..XXXX....",
                ".X....X...",
                ".X....X...",
                ".X....X...",
                ".X.....XX.",
                ".X.......X",
                ".XXXXXXXXX",
                "..........",
                "X.X.X.X.X."});
        icons.put("water_bolt_page", new String[]{
                "..........",
                "......XX..",
                "XX...X..X.",
                "....X.X..X",
                "XXX.X....X",
                ".....X..X.",
                "XX....XX..",
                "..........",
                ".X....X...",
                "XXX..XXX..",
                ".X....X...",
                ".........."});
        icons.put("water_bubble_page", new String[]{
                "...XXXX...",
                "..X....X..",
                ".X.X....X.",
                ".X......X.",
                "..X....X..",
                "...XXXX...",
                "X........X",
                "...XXXX...",
                "...X..X...",
                "...XXXX...",
                ".XXX..XXX.",
                "X........X"});
        icons.put("lightning_page", new String[]{
                "XXX.......",
                "..XXX.....",
                "....XX....",
                ".....XX...",
                "X....X.X..",
                ".....X.X..",
                "X....X.X..",
                ".....XX...",
                "....XX....",
                "..XXX.....",
                "XXX.......",
                ".........."});

        icons.put("hurricane_page", new String[]{
                "XXXXXXXXXX",
                "..........",
                ".XXXXXXXX.",
                "..........",
                "..XXXXXX..",
                "..........",
                "...XXXX...",
                "..........",
                "....XX....",
                ".....X....",
                "....X.....",
                "..XXXXXX.."});
        icons.put("light_chains_page", new String[]{
                "XX......XX",
                "X.X....X.X",
                ".XX....XX.",
                "...X..X...",
                "....XX....",
                "...X..X...",
                "...X..X...",
                "....XX....",
                "...X..X...",
                ".XX....XX.",
                "X.X....X.X",
                "XX......XX"});
        icons.put("light_arsenal_page", new String[]{
                "....XX....",
                "....XX....",
                ".X..XX..X.",
                "XXX.XX.XXX",
                ".X..XX..X.",
                ".X..XX..X.",
                ".X.XXXX.X.",
                ".X..XX..X.",
                ".X..XX..X.",
                ".X......X.",
                "..........",
                "XXXXXXXXXX"});

        File dir = new File(args[0], "item");
        for (Map.Entry<String, String[]> e : icons.entrySet())
        {
            String[] rows = e.getValue();
            if (rows.length != 12)
                throw new IllegalStateException(e.getKey() + ": precisa de 12 linhas");
            BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < 12; y++)
            {
                if (rows[y].length() != 10)
                    throw new IllegalStateException(e.getKey() + " linha " + y + ": precisa de 10 colunas");
                for (int x = 0; x < 10; x++)
                    if (rows[y].charAt(x) == 'X')
                        img.setRGB(x + 3, y + 2, 0xFF281C16);
            }
            ImageIO.write(img, "png", new File(dir, e.getKey() + ".png"));
        }
    }
}

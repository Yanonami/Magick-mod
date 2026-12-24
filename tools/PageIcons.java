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
                "..........",
                "....XX....",
                "X...XX...X",
                "XX..XX..XX",
                ".XXXXXXXX.",
                ".X.XXXX.X.",
                "..X.XX.X..",
                ".X..XX..X.",
                "...X..X...",
                "...X..X...",
                "..........",
                ".XX....XX."});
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

        icons.put("searing_slash_page", new String[]{
                "........XX",
                "......XX..",
                ".....X....",
                "....X..X..",
                "...X..X...",
                "..X..X....",
                "..X.X..X..",
                ".X..X.X...",
                ".X.X..X...",
                "X..X.X....",
                "X.X..X....",
                "XX.X......"});
        icons.put("ember_tiger_page", new String[]{
                ".X......X.",
                "XX.XXXX.XX",
                ".XX....XX.",
                ".X.X..X.X.",
                ".X......X.",
                "..X.XX.X..",
                "..X....X..",
                "...XXXX...",
                "X.X....X.X",
                ".XX.XX.XX.",
                "..X.XX.X..",
                "...X..X..."});
        icons.put("phoenix_page", new String[]{
                "....XX....",
                "X..X..X..X",
                "XX..XX..XX",
                ".XX.XX.XX.",
                "..XXXXXX..",
                "...XXXX...",
                "....XX....",
                "...X..X...",
                "..X.XX.X..",
                ".X..XX..X.",
                "X..X..X..X",
                "..X....X.."});

        icons.put("tide_spear_page", new String[]{
                "........XX",
                ".......XXX",
                "......XXX.",
                "....X.XX..",
                ".....X.X..",
                "....X.X...",
                "...X.X.X..",
                "..X.X.....",
                ".X.X.X....",
                "X.X.......",
                "XX........",
                "X........."});
        icons.put("tide_serpent_page", new String[]{
                "......XXX.",
                ".....X..XX",
                ".....XX...",
                "......XXX.",
                ".........X",
                "...XX....X",
                "..X..X..X.",
                ".X....XX..",
                ".X........",
                "..X.......",
                "...XXX....",
                "......XX.."});
        icons.put("spear_deluge_page", new String[]{
                "..XXXXXX..",
                ".X..XX..X.",
                "..XXXXXX..",
                "..........",
                ".X..X...X.",
                ".X..X...X.",
                ".X..X...X.",
                "XXX.X..XXX",
                ".X.XXX..X.",
                "....X.....",
                ".XXXXXXXX.",
                "X........X"});

        icons.put("glacial_claw_page", new String[]{
                "X...X...X.",
                ".X...X...X",
                ".X...X...X",
                "..X...X...",
                "..XX..XX..",
                "...X...X..",
                "...XX..XX.",
                "....X...X.",
                "....XX..XX",
                ".....X...X",
                "......X...",
                ".........."});
        icons.put("frost_tree_page", new String[]{
                "....XX....",
                ".X..XX..X.",
                "..X.XX.X..",
                "...XXXX...",
                ".X..XX..X.",
                "..X.XX.X..",
                "...XXXX...",
                "....XX....",
                "....XX....",
                "X...XX...X",
                "XX.XXXX.XX",
                "XXXXXXXXXX"});
        icons.put("winter_dragon_page", new String[]{
                "......X..X",
                ".....X..X.",
                "...XXXXXX.",
                ".XX..X..XX",
                "X.......XX",
                ".XXXXX..XX",
                "X........X",
                ".XXXXXXX.X",
                "........XX",
                "X.X.....XX",
                ".X......X.",
                "X.X......."});

        icons.put("thorn_whip_page", new String[]{
                ".........X",
                "......XXX.",
                ".....X.X..",
                "....X.....",
                "...XX.....",
                "..X..X....",
                "..X.......",
                "...X......",
                "..X.X.....",
                ".X........",
                "X.X.......",
                "X........."});
        icons.put("verdant_stones_page", new String[]{
                "...XXXX...",
                "..X.XX.X..",
                "..X....X..",
                "...XXXX...",
                "...X..X...",
                "XXX....XXX",
                "X.XX..XX.X",
                "X..X..X..X",
                ".XX....XX.",
                ".X......X.",
                "..........",
                ".........."});
        icons.put("verdant_wyrm_page", new String[]{
                "..X.X.....",
                "...XXXX...",
                "..X....XX.",
                ".X...X..X.",
                ".X....XXX.",
                "X.X....X..",
                "X..X......",
                "X...X.....",
                "X...X.....",
                "X...X.....",
                "XXXXXXXXXX",
                "X.X....X.X"});

        icons.put("feather_volley_page", new String[]{
                ".X..X..X..",
                ".X..X..X..",
                "..X.X.X...",
                "..........",
                "X........X",
                "XX......XX",
                ".XX....XX.",
                "X.XX..XX.X",
                ".X.XXXX.X.",
                "..X.XX.X..",
                "....XX....",
                ".........."});
        icons.put("judgment_blade_page", new String[]{
                "....XX....",
                "....XX....",
                ".X.XXXX.X.",
                "XXXXXXXXXX",
                "...X..X...",
                "...X..X...",
                "...X..X...",
                "...X..X...",
                "...X..X...",
                "....XX....",
                "X...XX...X",
                ".XXXXXXXX."});
        icons.put("rising_sun_page", new String[]{
                "....X.....",
                ".X..X..X..",
                "..X...X...",
                "...XXX....",
                "XX.X.X.XX.",
                "...XXX....",
                "..X...X...",
                ".X..X..X..",
                "....X.....",
                "..........",
                "XXXXXXXXXX",
                ".........."});

        icons.put("seismic_rift_page", new String[]{
                "..........",
                ".......X.X",
                "......XXX.",
                ".....X..X.",
                "..X.XX....",
                "..XXX.X...",
                ".X..X.....",
                "X.X.......",
                ".XX.......",
                "X.........",
                "XXXXXXXXXX",
                ".........."});
        icons.put("vulkhar_hand_page", new String[]{
                "XXXXXXXXXX",
                "...X..X...",
                "...XXXX...",
                "...X..X.X.",
                "..XXXXXX..",
                ".XXXXXXXX.",
                ".X.X..X.X.",
                "X..X..X..X",
                "X.X....X.X",
                "..........",
                ".X.X.X.X.X",
                "XXXXXXXXXX"});
        icons.put("nhalgor_maw_page", new String[]{
                ".......XX.",
                "......X..X",
                ".....X.XX.",
                ".X..X...X.",
                ".X.X..X.X.",
                "XX.......X",
                "X..XXXX..X",
                "X.X...XX.X",
                "X.X.X..X.X",
                "X..XX.X..X",
                ".X.....XX.",
                "..XXXXX..."});
        icons.put("gorrumak_eye_page", new String[]{
                "..........",
                ".X.X.X.X..",
                "..XXXXXX..",
                ".X......X.",
                "X...XX...X",
                "X..XXXX..X",
                "X...XX...X",
                ".X......X.",
                "..XXXXXX..",
                "..........",
                ".XX....XX.",
                "XXXXXXXXXX"});
        icons.put("hrimvald_antlers_page", new String[]{
                "X........X",
                "X.X....X.X",
                ".XX....XX.",
                "..X....X..",
                "...XXXX...",
                "...X..X...",
                "...XXXX...",
                "....XX....",
                "....XX....",
                "..........",
                ".X..X.X..X",
                "XXXXXXXXXX"});
        icons.put("oubliath_eye_page", new String[]{
                "...XXXX...",
                "XXX....XXX",
                "..X.XX.X..",
                "..X.XX.X..",
                "XXX....XXX",
                "...XXXX...",
                "...X..X...",
                "..X....X..",
                "..X.X..X..",
                ".X..X.X.X.",
                ".X......X.",
                "XXXXXXXXXX"});
        icons.put("morvessa_chains_page", new String[]{
                "X........X",
                ".X......X.",
                "X.X....X.X",
                "..X....X..",
                "...X..X...",
                "..XX..XX..",
                ".X..XX..X.",
                ".X......X.",
                "..X....X..",
                "...X..X...",
                ".XXXXXXXX.",
                "X........X"});
        icons.put("sylmorrow_maiden_page", new String[]{
                "....XX....",
                "...X..X...",
                "...X..X...",
                "..XXXXXX..",
                "XX.X..X.XX",
                "X.XX..XX.X",
                "XX.X..X.XX",
                "X.XX..XX.X",
                "XX.X..X.XX",
                "X.XX..XX.X",
                "XX.XXXX.XX",
                "...XXXX..."});
        icons.put("velmorath_pillars_page", new String[]{
                "X...XX...X",
                "X...XX...X",
                "X...XX...X",
                "X...XX...X",
                "X...XX...X",
                "X...XX...X",
                "X...XX...X",
                "X...XX...X",
                ".X.XXXX.X.",
                "X.XX..XX.X",
                ".X.XXXX.X.",
                ".........."});
        icons.put("patron_echo_page", new String[]{
                "..X....X..",
                ".X......X.",
                "X..XXXX..X",
                "X.X.XX.X.X",
                "X..XXXX..X",
                ".X......X.",
                "..X....X..",
                "....XX....",
                "....XX....",
                "...XXXX...",
                "....XX....",
                ".........."});
        icons.put("aurael_tears_page", new String[]{
                "..XXXXXX..",
                "..........",
                "X..XXXX..X",
                "XX.X..X.XX",
                ".XXX..XXX.",
                "...XXXX...",
                "...X..X...",
                "...X..X...",
                "...X..X...",
                "..........",
                "...X..X...",
                "..XXX.XXX."});
        icons.put("kawthruun_flock_page", new String[]{
                "X.X....X.X",
                ".X......X.",
                "....X.X...",
                ".....X....",
                "..XXXXXX..",
                ".X..XX..X.",
                ".X..XX..X.",
                "..XXXXXX..",
                "....X.X...",
                "X.X..X....",
                ".X.....X.X",
                "........X."});
        icons.put("zhaerak_hunt_page", new String[]{
                "......X.X.",
                "...X..XXX.",
                "..X..XXXXX",
                ".X.XXXXX..",
                "X.XXXXXX..",
                "..XXXXXX..",
                ".X.X..X.X.",
                "X...X...X.",
                "..........",
                "..X....X..",
                ".X.X..X.X.",
                "X...XX...X"});
        icons.put("titan_fist_page", new String[]{
                "..XXXXXX..",
                ".XX.X.X.X.",
                ".XX.X.X.X.",
                ".XXXXXXXX.",
                ".XXXXXXX..",
                "...XXXX...",
                "...X..X...",
                "...XXXX...",
                "...X..X...",
                ".X.XXXX.X.",
                "XXXXXXXXXX",
                ".........."});
        icons.put("earth_colossus_page", new String[]{
                "XX......XX",
                "XX......XX",
                ".X..XX..X.",
                ".X.X..X.X.",
                ".XXXXXXXX.",
                "..XX..XX..",
                "..X.XX.X..",
                "..X....X..",
                "..XX..XX..",
                "..X....X..",
                "XXXXXXXXXX",
                ".X......X."});

        icons.put("volt_chain_page", new String[]{
                "..........",
                "........XX",
                "....XX..XX",
                "....XX.X..",
                "...X..X...",
                "X.X.......",
                "XX..XX....",
                "...XXX....",
                "..X..XX...",
                ".X........",
                "X.........",
                ".........."});
        icons.put("thunder_javelin_page", new String[]{
                "..X.......",
                ".X........",
                "..X.......",
                ".X.XX.....",
                "...XX.....",
                "....XX....",
                ".....XX...",
                "......XX..",
                ".......XX.",
                "........X.",
                "XXXXXXXXXX",
                ".........."});
        icons.put("storm_eye_page", new String[]{
                "...XXXX...",
                ".XXX..XXX.",
                "XX.XXX..XX",
                "X..X.X...X",
                "XX..XX..XX",
                ".XXXXXXXX.",
                "..X..X..X.",
                ".X..X..X..",
                "..X..X..X.",
                ".X....X...",
                ".....X....",
                ".........."});

        icons.put("gale_blade_page", new String[]{
                "......XXX.",
                "........XX",
                "...XXX...X",
                ".....XX..X",
                "......X..X",
                ".XX...X.X.",
                "...X..XX..",
                "...X.X....",
                "...XX.....",
                "..........",
                "X.X.......",
                ".X........"});
        icons.put("wind_hawk_page", new String[]{
                "....XX....",
                "....XX....",
                "XX..XX..XX",
                ".XXXXXXXX.",
                "..XXXXXX..",
                "...XXXX...",
                "....XX....",
                "....XX....",
                "...X..X...",
                "...X..X...",
                "..X....X..",
                ".........."});
        icons.put("sky_vortex_page", new String[]{
                "XXXXXXXXXX",
                ".X......X.",
                "..XXXXXX..",
                "..X....X..",
                "...XXXX...",
                "...X..X...",
                "....XX....",
                "....X.....",
                ".....X....",
                "....X.....",
                "....X.....",
                ".........."});

        icons.put("void_skull_page", new String[]{
                "..XXXXXX..",
                ".XXXXXXXX.",
                "XXXXXXXXXX",
                "XX..XX..XX",
                "XX..XX..XX",
                "XXXXXXXXXX",
                ".XXX..XXX.",
                "..XXXXXX..",
                "..X.X.X...",
                "..........",
                ".XXXXXXXX.",
                "...XXXX..."});
        icons.put("gravity_wraith_page", new String[]{
                "...XXXX...",
                "..XXXXXX..",
                ".XX.XX.XX.",
                ".XX.XX.XX.",
                ".XXXXXXXX.",
                "X.XXXXXX.X",
                "...XXXX...",
                "...XXXX...",
                "....XXX...",
                ".....XX...",
                "......X...",
                "......X..."});
        icons.put("soul_singularity_page", new String[]{
                "X........X",
                "..........",
                "...XXXX...",
                "..XXXXXX..",
                "XXXXXXXXXX",
                "XXXXXXXXXX",
                "..XXXXXX..",
                "...XXXX...",
                "..........",
                "....X.....",
                "...XXX....",
                "....X....."});

        icons.put("crimson_lash_page", new String[]{
                "...XXX....",
                "..X...X...",
                ".X.....X..",
                ".X..X..X..",
                ".XX.X.XX..",
                "..X.X.X...",
                "..X.X.X...",
                "..XX.XX...",
                "..XX.XX...",
                ".XXXXXXX..",
                "XXXXXXXXXX",
                ".........."});
        icons.put("blood_bind_page", new String[]{
                "....XX....",
                "....XX....",
                "..XXXXXX..",
                ".X..XX..X.",
                "..XXXXXX..",
                ".X..XX..X.",
                "..XXXXXX..",
                ".X.X..X.X.",
                "..XXXXXX..",
                "...X..X...",
                "XXXXXXXXXX",
                ".........."});
        icons.put("scarlet_garden_page", new String[]{
                ".X......X.",
                "X........X",
                "X...XX...X",
                "X..XXXX..X",
                ".XXX..XXX.",
                ".X.XXXX.X.",
                ".X..XX..X.",
                "XX..XX..XX",
                "X...XX...X",
                "X...XX...X",
                "XXXXXXXXXX",
                ".........."});

        icons.put("throne_page", new String[]{
                "...XXXX...", ".XX.XX.XX.", ".X.XXXX.X.", "X.X....X.X", "XX..XX..XX", "X..XXXX..X",
                "X..XXXX..X", "XX..XX..XX", "X.X....X.X", ".X.XXXX.X.", ".XX.XX.XX.", "...XXXX..."});
        icons.put("deck_page", new String[]{
                "...XXXXX..", ".XXX...X..", ".X.X.X.XXX", ".X.XXXXX.X", ".X.X.X.X.X", ".X.X...X.X",
                ".X.XXXXX.X", ".X..X.X..X", ".XXXX.XXXX", "....X.X...", ".....X....", ".........."});
        icons.put("soul_beast_page", new String[]{
                "........X.", ".......XX.", "...XXXXX.X", ".XXX.XX.X.", "XXXXXXXX.X", "X.X.X.XXX.",
                "......XX.X", "X.X.XXXXX.", "XXXXXXX..X", ".XXXX..X..", "........X.", ".........."});
        icons.put("geode_page", new String[]{
                "....XX....", "....XX....", "X..X.XX..X", "XX.X.XX.XX", ".X.X.XX.X.", ".XXX.XXXX.",
                "..XX.XXX..", "X.XX.XXX.X", "XXXX.XXXXX", ".XXXXXXXX.", "XXXXXXXXXX", ".........."});

        icons.put("dragon_roar_page", new String[]{
                "......X.X.", ".......XXX", "...XXXXXX.", ".XXXX.XXXX", "XXXXXXXXXX", ".X.X.XXXXX",
                ".....XXXXX", "X..X.XXX.X", ".XXXXXX..X", "X.......XX", ".X.X...XX.", "X.X......."});
        icons.put("ink_embrace_page", new String[]{
                "....XXX...", "...XX.X...", "...XX.....", ".XX.XX.XX.", "X.X.XX.X.X", "X...XX...X",
                "XX.XXX..XX", ".X.XXXX.X.", ".XXXXXXXX.", "..XXXXXX..", "XXXXXXXXXX", ".XXXXXXXX."});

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

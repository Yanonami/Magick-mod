import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Texturas (16x16) dos itens de elemento, no estilo dos itens do Minecraft: volume com luz vinda de
 * cima à esquerda, borda num tom escuro da própria cor (sem contorno preto) e textura granulada.
 *
 * Cada desenho marca regiões com letras minúsculas; cada letra tem uma rampa de 5 cores (escura →
 * clara). O sombreamento é calculado: a "altura" de cada pixel é a distância até a borda do desenho,
 * e o lado virado para cima/esquerda fica mais claro. Letras maiúsculas são cores fixas, sem sombra
 * (brilhos, faíscas). '.' é transparente.
 *
 * Uso: java tools/EssenceItems.java src/main/resources/assets/magick/textures
 */
public class EssenceItems
{
    static final Map<Character, int[]> RAMPS = new HashMap<>();
    static final Map<Character, Integer> FLAT = new HashMap<>();

    public static void main(String[] args) throws Exception
    {
        File dir = new File(args[0], "item");

        // Osso Amaldiçoado: osso grosso com fendas e brilho verde de maldição.
        ramps('b', 0x4E463C, 0x847A68, 0xB5AA94, 0xDAD1BC, 0xF4EFE2,
              'c', 0x2E4A10, 0x4E7A18, 0x78B024, 0xA8E83A, 0xD8FF8A);
        flat('G', 0xC8FF6A, 'P', 0x9A6AC8);
        write(dir, "cursed_bone", new String[]{
                "............G...",
                "..........bb.bb.",
                ".........bbbbbbb",
                "..P.......bbbbbb",
                "..........bbbbb.",
                ".........bbbb...",
                "........bbbb....",
                ".......bbbb...G.",
                "......bbbb......",
                ".....bbbb.......",
                "....bbbb....P...",
                ".bbbbbb.........",
                "bbbbbbb...G.....",
                "bbbbbbb.........",
                ".bb.bb..........",
                "................"});

        // Semente Viva: semente rajada com broto de duas folhas.
        ramps('s', 0x3A2410, 0x6A4422, 0x92623A, 0xB88452, 0xD8A874,
              'l', 0x1E4A14, 0x2E6E1E, 0x48962C, 0x6CC03E, 0x9CE064,
              't', 0x24401A, 0x3A6024, 0x5A8A34, 0x7AAA48, 0x9AC864);
        flat('Y', 0xFFE58A);
        write(dir, "living_seed", new String[]{
                "................",
                "..ll........ll..",
                ".llll......llll.",
                "lllll.....lllll.",
                ".lllll.tt.lllll.",
                "...lllltt.lll...",
                "......tt........",
                "......sss.......",
                ".....sssss......",
                "....ssssss.....Y",
                "....sssssss.....",
                "....sssssss.....",
                "Y...sssssss.....",
                ".....sssss......",
                "......sss.......",
                "................"});

        // Núcleo do Vazio: esfera roxa com redemoinho claro e faíscas douradas.
        ramps('v', 0x1E0E34, 0x3E1A66, 0x6A2EA0, 0x9A4AD0, 0xC88AF0,
              'w', 0x6A2EA0, 0x9A50D8, 0xC07AF0, 0xE0B0FF, 0xFFE8FF);
        flat('Y', 0xFFD86A, 'W', 0xFFF4FF);
        write(dir, "void_core", new String[]{
                "...........Y....",
                ".....vvvvvv.....",
                "....vvvvwwvv....",
                "...vvvwwvvwvv...",
                "..vvvwvvvvvwvv..",
                "..vvwvvwwvvvwv..",
                ".vvvwvwvvwvvwvv.",
                ".vvvwvwvWwvvwvv.",
                ".vvvwvvwwvvwvvv.",
                ".vvvvwvvvvwvvvv.",
                "..vvvvwwwwvvvv..",
                "..vvvvvvvvvvvv..",
                "...vvvvvvvvvv...",
                "Y...vvvvvvvv....",
                ".....vvvvvv...Y.",
                "................"});

        // Brasa Eterna: montinho de carvão em brasa, com rachaduras acesas e faíscas.
        ramps('k', 0x1A1210, 0x2E2220, 0x45342E, 0x5E4A42, 0x7A6458,
              'r', 0x7A1E08, 0xB83A10, 0xE8641E, 0xFF9A3A, 0xFFD27A);
        flat('Y', 0xFFE27A, 'O', 0xFF8A2A);
        write(dir, "eternal_ember", new String[]{
                "................",
                ".......Y........",
                "....O......Y....",
                "..........O.....",
                "......Y.........",
                "................",
                "......kkkk......",
                ".....kkrrkk.....",
                "....kkkkkrkk....",
                "...kkrrkkkkkk...",
                "..kkkkkkrrkkkk..",
                ".kkkrkkkkkkrkkk.",
                ".kkkkkkrrkkkkkk.",
                "kkkrrkkkkkkrrkkk",
                ".kkkkkkkkkkkkkk.",
                "................"});

        // Cristal Glacial: aglomerado de cristais de gelo sobre uma pedra.
        ramps('c', 0x2A5A8A, 0x4A8AC0, 0x7ABCE8, 0xB0E0FA, 0xEAFAFF,
              'd', 0x1E3E6A, 0x2E5E96, 0x4E86C0, 0x78B0E0, 0xA8D4F4,
              'p', 0x2E2E36, 0x46464E, 0x62626A, 0x7E7E86, 0x9A9AA2);
        flat('W', 0xFFFFFF);
        write(dir, "glacial_crystal", new String[]{
                "...........c....",
                "..........ccc...",
                ".........cccc...",
                "....d...ccccc...",
                "...ddd..cccWc...",
                "...dddd.cccc....",
                "..ddddd.cccc..d.",
                "..dddddcccc..dd.",
                "..ddddccccc.ddd.",
                "...dddcccc.dddd.",
                "...ddcccccdddd..",
                "....ccccccddd...",
                "...pppppppppp...",
                "..pppppppppppp..",
                "...pppppppppp...",
                "................"});

        // Coração de Pedra: pedra bruta em forma de coração com um veio de âmbar aceso.
        ramps('s', 0x2E2A28, 0x4A4542, 0x6A6460, 0x8C8682, 0xAEA8A2,
              'a', 0x7A3A08, 0xB86010, 0xE08A20, 0xFFB84A, 0xFFE8A0);
        write(dir, "stone_heart", new String[]{
                "................",
                "..ssss....ssss..",
                ".ssssss..ssssss.",
                "ssssssssssssssss",
                "ssssssssssssssss",
                "sssssssaasssssss",
                "ssssssaasassssss",
                ".sssssssaassss..",
                ".ssssssaasssss..",
                "..sssssassssss..",
                "...ssssaasssss..",
                "....ssssassss...",
                ".....sssasss....",
                "......sssss.....",
                ".......sss......",
                "........s......."});

        // Carapaça Aquática: casco abaulado azul-esverdeado com placas.
        ramps('t', 0x0E3A4A, 0x1A5E74, 0x2A86A0, 0x4AB0C8, 0x8ADCEA,
              'e', 0x0A2430, 0x123A4A, 0x1E5466, 0x2E6E82, 0x4A8EA0);
        flat('W', 0xD6F6FF);
        write(dir, "aquatic_carapace", new String[]{
                "................",
                ".....tttttt.....",
                "...tttteetttt...",
                "..ttttteettttt..",
                ".tttteeeeeettte.",
                ".teeettttttettt.",
                "ttttetttWtttettt",
                "tttettttttttettt",
                "tttettttttttettt",
                "ttttettttttteeee",
                "teeeeettttteettt",
                ".ttttteeeeeettt.",
                ".ttttteeeettttt.",
                "..tttttetttttt..",
                "....ttteettttt..",
                "................"});

        // Cristal de Tempestade: cristal amarelo lapidado com um raio branco dentro.
        ramps('y', 0x6A4A08, 0xA87C12, 0xE0B020, 0xFFD840, 0xFFF4A0);
        flat('W', 0xFFFFFF, 'B', 0xBFD8FF);
        write(dir, "storm_crystal", new String[]{
                ".......yy.......",
                "......yyyy......",
                ".....yyyyyy....B",
                "....yyyyWyyy....",
                "...yyyyWWyyyy...",
                "...yyyWWyyyyy...",
                "..yyyyyWWWyyyy..",
                "..yyyyyyWWyyyy..",
                "..yyyyyWWyyyyy..",
                "...yyyWWyyyyy...",
                "...yyyWyyyyyy...",
                "B...yyWyyyyy....",
                ".....yyyyyy.....",
                "......yyyy......",
                ".......yy.......",
                "................"});

        // Pena dos Ventos: pena branca e verde-água, com a haste mais escura.
        ramps('f', 0x5A8A84, 0x8ABCB4, 0xB8E4DC, 0xDCF6F0, 0xF8FFFD,
              'q', 0x2A5A54, 0x3A7A72, 0x52988E, 0x6AB4A8, 0x8AD0C4);
        flat('W', 0xE8FFFA);
        write(dir, "wind_feather", new String[]{
                "...........fff..",
                "..........fffff.",
                ".........ffffff.",
                "........fffffqf.",
                ".......ffffqfff.",
                "......ffffqffff.",
                ".....ffffqffff..",
                "....ffffqffff...",
                "...fffqqffff....",
                "...ffqqffff.....",
                "..ffqfffff......",
                "..fqffff........",
                ".qqfff..........",
                ".qq.............",
                "qq..W...........",
                "q.....W........."});

        // Fragmento Solar: lasca dourada com raios de luz em volta.
        ramps('g', 0x7A4A08, 0xB87A14, 0xE8A82A, 0xFFD050, 0xFFF0B0);
        flat('R', 0xFFE89A);
        write(dir, "sun_shard", new String[]{
                ".......R........",
                "..R....R....R...",
                "...R...gg..R....",
                "......gggg......",
                ".....gggggg.....",
                ".....gggggg.....",
                "RR..gggggggg..RR",
                "....gggggggg....",
                "....gggggggg....",
                "....gggggggg....",
                ".....gggggg.....",
                "...R.gggggg.R...",
                "..R...gggg...R..",
                "......gggg......",
                ".......gg.......",
                "........R......."});
    }

    static void ramps(Object... spec)
    {
        for (int i = 0; i < spec.length; i += 6)
            RAMPS.put((Character) spec[i], new int[]{(Integer) spec[i + 1], (Integer) spec[i + 2], (Integer) spec[i + 3],
                    (Integer) spec[i + 4], (Integer) spec[i + 5]});
    }

    static void flat(Object... spec)
    {
        for (int i = 0; i < spec.length; i += 2)
            FLAT.put((Character) spec[i], (Integer) spec[i + 1]);
    }

    static void write(File dir, String name, String[] rows) throws Exception
    {
        if (rows.length != 16)
            throw new IllegalStateException(name + ": precisa de 16 linhas");
        for (int y = 0; y < 16; y++)
            if (rows[y].length() != 16)
                throw new IllegalStateException(name + " linha " + y + ": " + rows[y].length() + " colunas");

        // Corpo = letras minúsculas. Altura de cada pixel = distância até fora do corpo.
        boolean[][] body = new boolean[16][16];
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                char c = rows[y].charAt(x);
                body[y][x] = Character.isLowerCase(c) || (Character.isUpperCase(c) && touchesBody(rows, x, y));
            }
        double[][] h = new double[16][16];
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
                h[y][x] = body[y][x] ? Math.min(3.5, distanceOut(body, x, y)) : 0;

        Random random = new Random(name.hashCode());
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                char c = rows[y].charAt(x);
                if (c == '.')
                    continue;
                if (Character.isUpperCase(c))
                {
                    Integer rgb = FLAT.get(c);
                    if (rgb == null)
                        throw new IllegalStateException(name + ": cor '" + c + "' sem definição");
                    // Raios soltos ficam meio transparentes; brilhos dentro do corpo, opacos.
                    int alpha = body[y][x] ? 0xFF : (c == 'R' ? 0x99 : 0xDD);
                    img.setRGB(x, y, alpha << 24 | rgb);
                    continue;
                }
                int[] ramp = RAMPS.get(c);
                if (ramp == null)
                    throw new IllegalStateException(name + ": região '" + c + "' sem rampa");
                // Inclinação: quanto a altura sobe para a direita/baixo (= face virada para cima/esquerda).
                double gx = height(h, x + 1, y) - height(h, x - 1, y);
                double gy = height(h, x, y + 1) - height(h, x, y - 1);
                double light = (gx + gy) * 0.55;
                double d = h[y][x];
                double shade = 2 + light + (d > 1.5 ? 0.45 : 0) + (random.nextDouble() - 0.5) * 0.8;
                if (d <= 1.01)
                    shade = light < -0.05 ? 0 : Math.min(shade, 1.4); // borda: escura, mais ainda embaixo/direita
                int index = (int) Math.round(Math.max(0, Math.min(4, shade)));
                img.setRGB(x, y, 0xFF000000 | ramp[index]);
            }
        ImageIO.write(img, "png", new File(dir, name + ".png"));
    }

    static boolean touchesBody(String[] rows, int x, int y)
    {
        for (int dy = -1; dy <= 1; dy++)
            for (int dx = -1; dx <= 1; dx++)
            {
                int nx = x + dx, ny = y + dy;
                if ((dx != 0 || dy != 0) && nx >= 0 && ny >= 0 && nx < 16 && ny < 16 && Character.isLowerCase(rows[ny].charAt(nx)))
                    return true;
            }
        return false;
    }

    static double height(double[][] h, int x, int y)
    {
        return x < 0 || y < 0 || x > 15 || y > 15 ? 0 : h[y][x];
    }

    static double distanceOut(boolean[][] body, int x, int y)
    {
        double best = 99;
        for (int yy = -1; yy <= 16; yy++)
            for (int xx = -1; xx <= 16; xx++)
            {
                boolean inside = xx >= 0 && yy >= 0 && xx < 16 && yy < 16 && body[yy][xx];
                if (!inside)
                    best = Math.min(best, Math.hypot(xx - x, yy - y));
            }
        return best;
    }
}

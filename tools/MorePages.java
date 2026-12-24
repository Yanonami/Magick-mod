import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;

/**
 * Arte das páginas Passos de Fogo, Projétil de Água, Bolha d'Água e Meia-Lua de Raio (64x64, tinta),
 * os ícones (16x16), os ícones dos efeitos (18x18) e a marca queimada no chão (16x16).
 * Molduras: Fogo = círculo de runas, Água = círculo com ondas, Raio = losango.
 * Uso: java tools/MorePages.java src/main/resources/assets/magick/textures
 */
public class MorePages
{
    static final int INK = 0x1C1410;
    static final int SS = 8;
    static final Random RNG = new Random(41);

    public static void main(String[] args) throws Exception
    {
        File root = new File(args[0]);
        write(flameSteps(), new File(root, "page/flame_steps_page.png"));
        write(waterBolt(), new File(root, "page/water_bolt_page.png"));
        write(waterBubble(), new File(root, "page/water_bubble_page.png"));
        write(lightning(), new File(root, "page/lightning_page.png"));
        write(hurricane(), new File(root, "page/hurricane_page.png"));
        write(lightArsenal(), new File(root, "page/light_arsenal_page.png"));
        write(effectIcon(new String[]{
                "..................",
                "....r.......r.....",
                "...ryr.....ryr....",
                "...ryr.....ryr....",
                "..ryyyr...ryyyr...",
                "..ryWyr...ryWyr...",
                "..oooooo..oooooo..",
                "..obbbbo..obbbbo..",
                "..obbbbo..obbbbo..",
                "..obbbbo..obbbbo..",
                "..obbbbo..obbbbo..",
                "..obbbbbo.obbbbbo.",
                "..obbbbbbooobbbbbo",
                "..oooooooooooooooo",
                "..................",
                ".r..r..r..r..r..r.",
                "..................",
                ".................."}), new File(root, "mob_effect/flame_steps.png"));
        write(effectIcon(new String[]{
                "..................",
                "..........oooo....",
                ".........oyyyo....",
                "........oyyyo.....",
                ".......oyyyo......",
                "......oyyyo.......",
                ".....oyyyyoooo....",
                "....oyyWWyyyyo....",
                "....ooooyyyyo.....",
                ".......oyyyo......",
                "......oyyyo.......",
                ".....oyyyo........",
                "....oyyyo.........",
                "....oyyo..........",
                "....oyo...........",
                "....oo............",
                "..................",
                ".................."}), new File(root, "mob_effect/electrocuted.png"));
        write(scorch(), new File(root, "misc/scorch.png"));
        write(lightChains(), new File(root, "page/light_chains_page.png"));
        write(effectIcon(new String[]{
                "..................",
                ".oooo........oooo.",
                ".oyyo........oyyo.",
                ".oyyoo......ooyyo.",
                ".ooyyoo....ooyyoo.",
                "..ooyyoo..ooyyoo..",
                "...ooyyooooyyoo...",
                "....ooyWyyWyoo....",
                ".....oyoooyo......",
                "....ooyWyyWyoo....",
                "...ooyyooooyyoo...",
                "..ooyyoo..ooyyoo..",
                ".ooyyoo....ooyyoo.",
                ".oyyoo......ooyyo.",
                ".oyyo........oyyo.",
                ".oooo........oooo.",
                "..................",
                ".................."}), new File(root, "mob_effect/chained.png"));
        write(searingSlash(), new File(root, "page/searing_slash_page.png"));
        write(emberTiger(), new File(root, "page/ember_tiger_page.png"));
        write(phoenix(), new File(root, "page/phoenix_page.png"));
        write(tideSpear(), new File(root, "page/tide_spear_page.png"));
        write(tideSerpent(), new File(root, "page/tide_serpent_page.png"));
        write(spearDeluge(), new File(root, "page/spear_deluge_page.png"));
        write(glacialClaw(), new File(root, "page/glacial_claw_page.png"));
        write(frostTree(), new File(root, "page/frost_tree_page.png"));
        write(winterDragon(), new File(root, "page/winter_dragon_page.png"));
        write(thornWhip(), new File(root, "page/thorn_whip_page.png"));
        write(verdantStones(), new File(root, "page/verdant_stones_page.png"));
        write(verdantWyrm(), new File(root, "page/verdant_wyrm_page.png"));
        write(featherVolley(), new File(root, "page/feather_volley_page.png"));
        write(judgmentBlade(), new File(root, "page/judgment_blade_page.png"));
        write(risingSun(), new File(root, "page/rising_sun_page.png"));
        write(seismicRift(), new File(root, "page/seismic_rift_page.png"));
        write(titanFist(), new File(root, "page/titan_fist_page.png"));
        write(earthColossus(), new File(root, "page/earth_colossus_page.png"));
        write(voltChain(), new File(root, "page/volt_chain_page.png"));
        write(thunderJavelin(), new File(root, "page/thunder_javelin_page.png"));
        write(stormEye(), new File(root, "page/storm_eye_page.png"));
        write(galeBlade(), new File(root, "page/gale_blade_page.png"));
        write(windHawk(), new File(root, "page/wind_hawk_page.png"));
        write(skyVortex(), new File(root, "page/sky_vortex_page.png"));
        write(voidSkull(), new File(root, "page/void_skull_page.png"));
        write(gravityWraith(), new File(root, "page/gravity_wraith_page.png"));
        write(soulSingularity(), new File(root, "page/soul_singularity_page.png"));
        write(crimsonLash(), new File(root, "page/crimson_lash_page.png"));
        write(bloodBind(), new File(root, "page/blood_bind_page.png"));
        write(scarletGarden(), new File(root, "page/scarlet_garden_page.png"));
        write(vulkharHand(), new File(root, "page/vulkhar_hand_page.png"));
        write(nhalgorMaw(), new File(root, "page/nhalgor_maw_page.png"));
        write(gorrumakEye(), new File(root, "page/gorrumak_eye_page.png"));
        write(zhaerakHunt(), new File(root, "page/zhaerak_hunt_page.png"));
        write(hrimvaldAntlers(), new File(root, "page/hrimvald_antlers_page.png"));
        write(oubliathEye(), new File(root, "page/oubliath_eye_page.png"));
        write(morvessaChains(), new File(root, "page/morvessa_chains_page.png"));
        write(sylmorrowMaiden(), new File(root, "page/sylmorrow_maiden_page.png"));
        write(auraelTears(), new File(root, "page/aurael_tears_page.png"));
        write(kawthruunFlock(), new File(root, "page/kawthruun_flock_page.png"));
        write(velmorathPillars(), new File(root, "page/velmorath_pillars_page.png"));
        write(patronEcho(), new File(root, "page/patron_echo_page.png"));
        write(throne(), new File(root, "page/throne_page.png"));
        write(deck(), new File(root, "page/deck_page.png"));
        write(soulBeast(), new File(root, "page/soul_beast_page.png"));
        write(geode(), new File(root, "page/geode_page.png"));
        write(dragonRoar(), new File(root, "page/dragon_roar_page.png"));
        write(inkEmbrace(), new File(root, "page/ink_embrace_page.png"));
    }

    // ---------- Fogo, terceira leva ----------

    /** Língua de fogo em tinta: base (x, y), ponta (tx, ty), largura w. */
    static void flameTongue(Graphics2D g, double x, double y, double tx, double ty, double w, double stroke)
    {
        Path2D f = new Path2D.Double();
        f.moveTo(x - w, y);
        f.curveTo(x - w * 1.4, y - (y - ty) * 0.5, tx - w * 0.6, ty + (y - ty) * 0.3, tx, ty);
        f.curveTo(tx + w * 0.3, ty + (y - ty) * 0.45, x + w * 1.3, y - (y - ty) * 0.4, x + w, y);
        inkShape(g, f, stroke);
    }

    /** Corte Escaldante: uma meia-lua de fogo em diagonal, com chamas saindo do fio e brasas. */
    static BufferedImage searingSlash()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        Path2D outer = new Path2D.Double(), inner = new Path2D.Double();
        outer.moveTo(19, 45);
        outer.curveTo(22, 31, 32, 22, 46, 20);
        inner.moveTo(19, 45);
        inner.curveTo(26, 35, 34, 28, 46, 20);
        inkShape(g, outer, 1.7);
        inkShape(g, inner, 1.0);
        for (int i = 0; i < 6; i++)
        {
            double t = 0.15 + i * 0.14;
            double x = 19 + (46 - 19) * t, y = 45 + (20 - 45) * t - Math.sin(t * Math.PI) * 6;
            flameTongue(g, x, y, x - 3 - i * 0.3, y - 4 - Math.sin(t * Math.PI) * 2, 1.0, 0.8);
        }
        for (double[] e : new double[][]{{38, 40}, {44, 34}, {33, 46}, {46, 43}})
            inkCircle(g, e[0], e[1], 0.9, 0.7);
        inkLine(g, 40, 47, 47, 40, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Tigre de Brasas: cabeça de tigre de frente, rugindo, com juba de chamas. */
    static BufferedImage emberTiger()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        // Juba de chamas em volta.
        for (int i = 0; i < 9; i++)
        {
            double a = Math.PI + i * Math.PI / 8;
            double bx = 32 + Math.cos(a) * 11, by = 32 + Math.sin(a) * 10;
            flameTongue(g, bx, by, 32 + Math.cos(a) * 18, 32 + Math.sin(a) * 17, 1.6, 0.9);
        }
        // Cabeça.
        Path2D head = new Path2D.Double();
        head.moveTo(22, 27);
        head.curveTo(22, 19, 42, 19, 42, 27);
        head.curveTo(43, 35, 40, 42, 32, 45);
        head.curveTo(24, 42, 21, 35, 22, 27);
        inkShape(g, head, 1.4);
        // Orelhas.
        inkLine(g, 23, 24, 22, 18, 1.1);
        inkLine(g, 22, 18, 27, 21, 1.1);
        inkLine(g, 41, 24, 42, 18, 1.1);
        inkLine(g, 42, 18, 37, 21, 1.1);
        // Olhos bravos.
        inkLine(g, 25.5, 28, 30, 30, 1.2);
        inkLine(g, 38.5, 28, 34, 30, 1.2);
        // Listras.
        inkLine(g, 32, 21.5, 32, 26, 1.0);
        inkLine(g, 28.5, 22, 29.5, 25, 0.8);
        inkLine(g, 35.5, 22, 34.5, 25, 0.8);
        inkLine(g, 22.5, 31, 26, 32, 0.8);
        inkLine(g, 41.5, 31, 38, 32, 0.8);
        // Focinho e boca aberta com presas.
        inkLine(g, 30, 33, 34, 33, 1.2);
        Path2D mouth = new Path2D.Double();
        mouth.moveTo(27, 37);
        mouth.curveTo(29, 36, 35, 36, 37, 37);
        mouth.curveTo(36, 42, 28, 42, 27, 37);
        inkShape(g, mouth, 1.1);
        inkLine(g, 29, 37, 29.5, 39.5, 0.8);
        inkLine(g, 35, 37, 34.5, 39.5, 0.8);
        g.dispose();
        return downsample(big);
    }

    /** Fênix Descendente: a ave de asas abertas mergulhando, cauda de penas longas, labareda embaixo. */
    static BufferedImage phoenix()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        // Corpo e cabeça (mergulhando: cabeça para baixo).
        inkShape(g, new Ellipse2D.Double(29, 24, 6, 13), 1.3);
        inkCircle(g, 32, 40, 2.6, 1.2);
        inkLine(g, 32, 42.6, 32, 45.5, 1.0);                                      // bico
        // Asas abertas, em penas.
        for (int side = -1; side <= 1; side += 2)
        {
            Path2D wing = new Path2D.Double();
            wing.moveTo(32 + side * 3, 28);
            wing.curveTo(32 + side * 8, 22, 32 + side * 13, 19, 32 + side * 17, 19);
            wing.curveTo(32 + side * 15, 24, 32 + side * 12, 29, 32 + side * 3, 33);
            inkShape(g, wing, 1.2);
            for (int k = 0; k < 4; k++)
            {
                double t = 0.25 + k * 0.18;
                double x = 32 + side * (3 + 13 * t), y = 28 - 8 * t;
                inkLine(g, x, y + 1, x + side * 2, y + 6 - k, 0.7);
            }
        }
        // Cauda de penas compridas, para cima (ela desce).
        for (int k = -2; k <= 2; k++)
        {
            Path2D plume = new Path2D.Double();
            plume.moveTo(32, 24);
            plume.curveTo(32 + k * 1.5, 20, 32 + k * 2.5, 17, 32 + k * 3, 14);
            inkShape(g, plume, 0.8);
            inkCircle(g, 32 + k * 3, 14, 0.9, 0.6);
        }
        // Labareda no chão onde ela cai.
        flameTongue(g, 27, 50, 26, 45, 1.3, 0.9);
        flameTongue(g, 37, 50, 38, 45, 1.3, 0.9);
        inkLine(g, 23, 50, 41, 50, 1.0);
        g.dispose();
        return downsample(big);
    }

    // ---------- Água, terceira leva ----------

    /** Lança de Maré: lança em diagonal com uma corrente em espiral em volta e respingos. */
    static BufferedImage tideSpear()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        double x0 = 19, y0 = 46, x1 = 43, y1 = 22;
        inkLine(g, x0, y0, x1, y1, 1.5);
        // Ponta e farpas.
        Path2D tip = new Path2D.Double();
        tip.moveTo(x1 - 2.6, y1 - 0.6);
        tip.lineTo(47, 18);
        tip.lineTo(x1 + 0.6, y1 + 2.6);
        tip.closePath();
        inkShape(g, tip, 1.1);
        inkLine(g, x1 - 2.6, y1 - 0.6, x1 - 4.5, y1 - 3.5, 0.9);
        inkLine(g, x1 + 0.6, y1 + 2.6, x1 + 3.5, y1 + 4.5, 0.9);
        // Corrente em espiral em volta da haste.
        Path2D swirl = new Path2D.Double();
        double len = Math.hypot(x1 - x0, y1 - y0), ux = (x1 - x0) / len, uy = (y1 - y0) / len, nx = -uy, ny = ux;
        for (int i = 0; i <= 60; i++)
        {
            double t = i / 60.0, along = t * (len - 3), off = Math.sin(t * Math.PI * 6) * 3.2 * (0.4 + 0.6 * t);
            double x = x0 + ux * along + nx * off, y = y0 + uy * along + ny * off;
            if (i == 0) swirl.moveTo(x, y); else swirl.lineTo(x, y);
        }
        inkShape(g, swirl, 0.8);
        for (double[] d : new double[][]{{17, 40}, {23, 50}, {14, 46}})
            drop(g, d[0], d[1], 1.3);
        g.dispose();
        return downsample(big);
    }

    /** Serpente das Marés: serpente d'água ondulando, cabeça de boca aberta e barbatanas. */
    static BufferedImage tideSerpent()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        Path2D top = new Path2D.Double(), bottom = new Path2D.Double();
        int n = 40;
        for (int i = 0; i <= n; i++)
        {
            double t = i / (double) n;
            double x = 15 + t * 26, y = 40 + Math.sin(t * Math.PI * 2.2) * 6 - t * 10;
            double w = 0.6 + t * 2.6;
            if (i == 0) { top.moveTo(x, y - w); bottom.moveTo(x, y + w); }
            else { top.lineTo(x, y - w); bottom.lineTo(x, y + w); }
        }
        inkShape(g, top, 1.1);
        inkShape(g, bottom, 1.1);
        // Cabeça (para a direita e para cima) e mandíbulas abertas.
        double hx = 41, hy = 30 + Math.sin(Math.PI * 2.2) * 6 + 0.0;
        hy = 40 + Math.sin(Math.PI * 2.2) * 6 - 10;
        Path2D upper = new Path2D.Double();
        upper.moveTo(hx, hy - 3.2);
        upper.curveTo(hx + 4, hy - 5, hx + 7, hy - 4, hx + 9, hy - 2.5);
        upper.lineTo(hx + 3, hy - 0.5);
        inkShape(g, upper, 1.1);
        Path2D lower = new Path2D.Double();
        lower.moveTo(hx, hy + 3.2);
        lower.curveTo(hx + 3, hy + 4, hx + 6, hy + 4, hx + 8, hy + 2.5);
        lower.lineTo(hx + 3, hy + 1);
        inkShape(g, lower, 1.1);
        inkCircle(g, hx + 3, hy - 2.4, 0.6, 0.8);
        // Barbatanas-chifre para trás.
        inkLine(g, hx + 1, hy - 3.5, hx - 4, hy - 8.5, 0.9);
        inkLine(g, hx - 1, hy - 3, hx - 6, hy - 6.5, 0.8);
        // Anéis de espuma no corpo.
        for (double t : new double[]{0.35, 0.55, 0.75})
        {
            double x = 15 + t * 26, y = 40 + Math.sin(t * Math.PI * 2.2) * 6 - t * 10, w = 0.6 + t * 2.6;
            inkLine(g, x, y - w, x - 0.8, y + w, 0.7);
        }
        for (double[] d : new double[][]{{22, 48}, {30, 47}})
            drop(g, d[0], d[1], 1.1);
        g.dispose();
        return downsample(big);
    }

    /** Dilúvio de Lanças: redemoinho em cima, três lanças caindo, círculo de runas no chão. */
    static BufferedImage spearDeluge()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        // Redemoinho (espiral achatada).
        Path2D spiral = new Path2D.Double();
        for (int i = 0; i <= 80; i++)
        {
            double t = i / 80.0, a = t * Math.PI * 5, r = 11 * (1 - t * 0.85);
            double x = 32 + Math.cos(a) * r, y = 19 + Math.sin(a) * r * 0.32;
            if (i == 0) spiral.moveTo(x, y); else spiral.lineTo(x, y);
        }
        inkShape(g, spiral, 0.9);
        // Lanças caindo.
        for (double[] s : new double[][]{{25, 25, 1.0}, {32, 24, 1.3}, {39, 25, 1.0}})
        {
            double x = s[0], y = s[1], k = s[2];
            inkLine(g, x, y, x, y + 14 * k, 1.1 * k);
            Path2D tip = new Path2D.Double();
            tip.moveTo(x - 1.6 * k, y + 14 * k);
            tip.lineTo(x, y + 18 * k);
            tip.lineTo(x + 1.6 * k, y + 14 * k);
            tip.closePath();
            inkShape(g, tip, 0.9);
        }
        // Marca no chão (elipse achatada) e respingos.
        inkShape(g, new Ellipse2D.Double(19, 47.5, 26, 5), 1.0);
        inkShape(g, new Ellipse2D.Double(24, 48.8, 16, 2.6), 0.7);
        drop(g, 22, 45, 1.0);
        drop(g, 42, 45, 1.0);
        g.dispose();
        return downsample(big);
    }

    // ---------- Gelo, terceira leva ----------

    /** Moldura de gelo: hexágono duplo com pontas de cristal nos cantos. */
    static Graphics2D hexFrame(BufferedImage big)
    {
        Graphics2D g = pen(big);
        for (double[] h : new double[][]{{23.5, 1.5}, {21, 0.8}})
        {
            Path2D hex = new Path2D.Double();
            for (int i = 0; i <= 6; i++)
            {
                double a = Math.PI / 6 + i * Math.PI / 3, x = 32 + Math.cos(a) * h[0], y = 33 + Math.sin(a) * h[0];
                if (i == 0) hex.moveTo(x, y); else hex.lineTo(x, y);
            }
            inkShape(g, hex, h[1]);
        }
        return g;
    }

    /** Cristal desenhado: losango comprido de (x0,y0) a (x1,y1), largura w, com aresta no meio. */
    static void inkCrystal(Graphics2D g, double x0, double y0, double x1, double y1, double w, double stroke)
    {
        double len = Math.hypot(x1 - x0, y1 - y0), nx = -(y1 - y0) / len * w, ny = (x1 - x0) / len * w;
        double mx = x0 + (x1 - x0) * 0.35, my = y0 + (y1 - y0) * 0.35;
        Path2D c = new Path2D.Double();
        c.moveTo(x0, y0);
        c.lineTo(mx + nx, my + ny);
        c.lineTo(x1, y1);
        c.lineTo(mx - nx, my - ny);
        c.closePath();
        inkShape(g, c, stroke);
        inkLine(g, x0, y0, x1, y1, stroke * 0.5);
    }

    /** Garra Glacial: três rasgos curvos em diagonal, com lascas de cristal. */
    static BufferedImage glacialClaw()
    {
        BufferedImage big = canvas();
        Graphics2D g = hexFrame(big);
        for (int k = -1; k <= 1; k++)
        {
            double o = k * 6.5;
            Path2D slash = new Path2D.Double();
            slash.moveTo(23 + o, 21);
            slash.curveTo(29 + o, 26, 34 + o, 35, 40 + o, 46);
            slash.curveTo(32 + o, 38, 28 + o, 30, 23 + o, 21);
            inkShape(g, slash, 1.1);
            for (double t : new double[]{0.35, 0.6})
            {
                double x = 23 + o + 17 * t, y = 21 + 25 * t;
                inkLine(g, x + 1, y - 1, x + 3.5, y - 3, 0.8);
            }
        }
        g.dispose();
        return downsample(big);
    }

    /** Árvore de Gelo: tronco de cristal, galhos em pontas e espinhos no chão. */
    static BufferedImage frostTree()
    {
        BufferedImage big = canvas();
        Graphics2D g = hexFrame(big);
        inkCrystal(g, 32, 49, 32, 20, 2.6, 1.2);
        inkCrystal(g, 32, 38, 22, 28, 1.4, 0.9);
        inkCrystal(g, 32, 34, 42, 25, 1.4, 0.9);
        inkCrystal(g, 32, 30, 24, 19, 1.2, 0.8);
        inkCrystal(g, 32, 28, 40, 18, 1.2, 0.8);
        inkCrystal(g, 32, 22, 32, 14, 1.0, 0.8);
        for (double[] s : new double[][]{{18, 49, 16, 43}, {23, 50, 22, 45}, {41, 50, 42, 45}, {46, 49, 48, 43}})
            inkCrystal(g, s[0], s[1], s[2], s[3], 1.0, 0.8);
        inkLine(g, 14, 50, 50, 50, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Dragão do Inverno: cabeça de dragão de perfil, boca aberta soprando flocos, chifres para trás. */
    static BufferedImage winterDragon()
    {
        BufferedImage big = canvas();
        Graphics2D g = hexFrame(big);
        Path2D head = new Path2D.Double();
        head.moveTo(44, 24);
        head.lineTo(36, 21);
        head.lineTo(27, 24);
        head.lineTo(20, 26);
        head.lineTo(17, 29);
        head.lineTo(24, 30);
        head.lineTo(31, 31);
        inkShape(g, head, 1.3);
        Path2D jaw = new Path2D.Double();
        jaw.moveTo(31, 33);
        jaw.lineTo(24, 36);
        jaw.lineTo(19, 38);
        jaw.lineTo(27, 38.5);
        jaw.lineTo(36, 37);
        jaw.lineTo(44, 34);
        inkShape(g, jaw, 1.3);
        inkLine(g, 44, 24, 47, 40, 1.2);                                         // pescoço
        inkLine(g, 44, 34, 42, 45, 1.2);
        inkCrystal(g, 37, 22, 44, 15, 1.2, 0.9);                                 // chifres
        inkCrystal(g, 33, 22, 38, 14.5, 1.0, 0.8);
        inkCircle(g, 33, 25, 1.0, 0.9);                                          // olho
        for (int k = 0; k < 3; k++)                                              // dentes
        {
            inkLine(g, 22 + k * 3, 29.5, 22.5 + k * 3, 31.5, 0.6);
            inkLine(g, 23 + k * 3, 37.5, 23.5 + k * 3, 35.5, 0.6);
        }
        // Sopro: flocos de neve saindo da boca.
        for (double[] f : new double[][]{{14, 33, 1.6}, {16, 40, 1.3}, {13, 26, 1.1}})
            for (int i = 0; i < 3; i++)
            {
                double a = i * Math.PI / 3;
                inkLine(g, f[0] - Math.cos(a) * f[2], f[1] - Math.sin(a) * f[2], f[0] + Math.cos(a) * f[2], f[1] + Math.sin(a) * f[2], 0.6);
            }
        g.dispose();
        return downsample(big);
    }

    // ---------- Natureza, terceira leva ----------

    /** Folha em tinta: de (x, y) na direção do ângulo a, comprimento len. */
    static void inkLeaf(Graphics2D g, double x, double y, double a, double len, double stroke)
    {
        double tx = x + Math.cos(a) * len, ty = y + Math.sin(a) * len, nx = -Math.sin(a) * len * 0.35, ny = Math.cos(a) * len * 0.35;
        Path2D leaf = new Path2D.Double();
        leaf.moveTo(x, y);
        leaf.quadTo((x + tx) / 2 + nx, (y + ty) / 2 + ny, tx, ty);
        leaf.quadTo((x + tx) / 2 - nx, (y + ty) / 2 - ny, x, y);
        inkShape(g, leaf, stroke);
        inkLine(g, x, y, (x + tx * 2) / 3, (y + ty * 2) / 3, stroke * 0.5);
    }

    /** Moldura da natureza: círculo duplo com pares de folhas brotando em volta. */
    static Graphics2D leafCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.5);
        inkCircle(g, 32, 33, 20.5, 0.7);
        for (int i = 0; i < 8; i++)
        {
            double a = i * Math.PI / 4 + Math.PI / 8, x = 32 + Math.cos(a) * 21.7, y = 33 + Math.sin(a) * 21.7;
            inkLeaf(g, x, y, a + Math.PI / 2 + 0.5, 3, 0.6);
        }
        return g;
    }

    /** Chicote de Espinhos: vinha em S estalando, com espinhos e folhas. */
    static BufferedImage thornWhip()
    {
        BufferedImage big = canvas();
        Graphics2D g = leafCircle(big);
        g.translate(32, 33);
        g.scale(0.8, 0.8);
        g.translate(-32, -33);
        Path2D vine = new Path2D.Double();
        vine.moveTo(17, 46);
        vine.curveTo(27, 44, 22, 32, 32, 30);
        vine.curveTo(42, 28, 38, 20, 47, 17);
        inkShape(g, vine, 1.6);
        double[][] thorns = {{21, 44.5, -1}, {25, 38, 1}, {29, 31.5, -1}, {36, 28.5, 1}, {40, 23, -1}, {44, 18.5, 1}};
        for (double[] t : thorns)
            inkLine(g, t[0], t[1], t[0] + 1.6 * t[2], t[1] - 2.2, 0.8);
        inkLeaf(g, 27, 35, 2.6, 4.5, 0.8);
        inkLeaf(g, 38, 26, -0.6, 4.5, 0.8);
        // Estalo na ponta.
        for (int i = 0; i < 4; i++)
        {
            double a = -1.2 + i * 0.6;
            inkLine(g, 47 + Math.cos(a) * 2, 17 + Math.sin(a) * 2, 47 + Math.cos(a) * 4, 17 + Math.sin(a) * 4, 0.7);
        }
        g.dispose();
        return downsample(big);
    }

    /** Pedras Brotadas: três rochas flutuando em arco com musgo e vinhas penduradas. */
    static BufferedImage verdantStones()
    {
        BufferedImage big = canvas();
        Graphics2D g = leafCircle(big);
        double[][] rocks = {{21, 34, 5}, {32, 24, 6.5}, {43, 34, 5}};
        for (double[] r : rocks)
        {
            double x = r[0], y = r[1], s = r[2];
            Path2D rock = new Path2D.Double();
            rock.moveTo(x - s, y);
            rock.lineTo(x - s * 0.6, y - s * 0.7);
            rock.lineTo(x + s * 0.4, y - s * 0.8);
            rock.lineTo(x + s, y - s * 0.1);
            rock.lineTo(x + s * 0.5, y + s * 0.7);
            rock.lineTo(x - s * 0.5, y + s * 0.6);
            rock.closePath();
            inkShape(g, rock, 1.2);
            inkLine(g, x - s * 0.6, y - s * 0.7, x + s * 0.4, y - s * 0.8, 1.6);           // musgo em cima
            inkLeaf(g, x, y - s * 0.8, -1.9, s * 0.6, 0.7);
            inkLine(g, x - s * 0.3, y + s * 0.6, x - s * 0.4, y + s * 1.3, 0.7);           // vinha pendurada
            inkLine(g, x + s * 0.2, y + s * 0.65, x + s * 0.3, y + s * 1.1, 0.7);
        }
        Path2D arc = new Path2D.Double();
        arc.moveTo(17, 44);
        arc.quadTo(32, 52, 47, 44);
        inkShape(g, arc, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Serpe Verdejante: dragão de madeira saindo do chão em arco, chifres e folhas, raízes embaixo. */
    static BufferedImage verdantWyrm()
    {
        BufferedImage big = canvas();
        Graphics2D g = leafCircle(big);
        Path2D outer = new Path2D.Double(), inner = new Path2D.Double();
        outer.moveTo(17, 47);
        outer.curveTo(15, 30, 26, 18, 37, 20);
        inner.moveTo(24, 47);
        inner.curveTo(22, 33, 29, 25, 36, 26);
        inkShape(g, outer, 1.3);
        inkShape(g, inner, 1.3);
        // Cabeça olhando para baixo-direita.
        Path2D head = new Path2D.Double();
        head.moveTo(37, 20);
        head.lineTo(44, 22);
        head.lineTo(48, 29);
        head.lineTo(44, 30);
        head.lineTo(40, 27);
        head.lineTo(36, 26);
        inkShape(g, head, 1.2);
        inkLine(g, 41, 27.5, 45, 33, 1.0);                                       // mandíbula
        inkLine(g, 45, 33, 47.5, 30, 0.9);
        inkCircle(g, 41.5, 23.5, 0.8, 0.8);
        inkLine(g, 38, 20, 35, 14, 1.0);                                          // chifres
        inkLine(g, 41, 20.5, 40, 14.5, 0.9);
        for (double t : new double[]{0.3, 0.55, 0.8})                             // folhas no corpo
            inkLeaf(g, 17 + (37 - 17) * t - 3, 47 - 27 * t, -2.4, 3.5, 0.7);
        // Chão e raízes.
        inkLine(g, 13, 48, 51, 48, 1.0);
        inkLine(g, 20, 48, 15, 51, 0.7);
        inkLine(g, 22, 48, 26, 51.5, 0.7);
        inkLine(g, 38, 48, 44, 51, 0.7);
        g.dispose();
        return downsample(big);
    }

    // ---------- Luz, terceira leva ----------

    /** Pena em tinta: haste de (x0,y0) a (x1,y1) com plumas dos dois lados. */
    static void inkFeather(Graphics2D g, double x0, double y0, double x1, double y1, double w, double stroke)
    {
        double len = Math.hypot(x1 - x0, y1 - y0), nx = -(y1 - y0) / len * w, ny = (x1 - x0) / len * w;
        Path2D vane = new Path2D.Double();
        vane.moveTo(x0, y0);
        vane.quadTo((x0 + x1) / 2 + nx * 2, (y0 + y1) / 2 + ny * 2, x1, y1);
        vane.quadTo((x0 + x1) / 2 - nx * 2, (y0 + y1) / 2 - ny * 2, x0, y0);
        inkShape(g, vane, stroke);
        inkLine(g, x0 - (x1 - x0) * 0.2, y0 - (y1 - y0) * 0.2, x1, y1, stroke * 0.7);
    }

    /** Revoada de Penas: par de asas abertas e três penas voando para a frente. */
    static BufferedImage featherVolley()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        for (int s = -1; s <= 1; s += 2)
            for (int j = 0; j < 3; j++)
            {
                double a = Math.toRadians(-40 + j * 28);
                double bx = 32 + s * (2 + j * 1.5), by = 41 - j * 0.5;
                inkFeather(g, bx, by, bx + s * Math.cos(a) * (10 - j * 1.5), by + Math.sin(a) * (10 - j * 1.5), 0.55, 0.7);
            }
        inkFeather(g, 28, 30, 25, 22, 0.6, 0.7);
        inkFeather(g, 32, 30, 32, 21, 0.6, 0.7);
        inkFeather(g, 36, 30, 39, 22, 0.6, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Lâmina do Julgamento: espada grande de ponta para baixo, guarda com penas, cravada no chão com raios. */
    static BufferedImage judgmentBlade()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        Path2D blade = new Path2D.Double();
        blade.moveTo(32, 47);
        blade.lineTo(29, 41);
        blade.lineTo(29.5, 22);
        blade.lineTo(34.5, 22);
        blade.lineTo(35, 41);
        blade.closePath();
        inkShape(g, blade, 1.2);
        inkLine(g, 32, 24, 32, 42, 0.6);
        inkLine(g, 23, 21, 41, 21, 1.6);                                          // guarda
        inkFeather(g, 23, 21, 19, 15, 0.8, 0.7);
        inkFeather(g, 41, 21, 45, 15, 0.8, 0.7);
        inkLine(g, 32, 20, 32, 15, 1.4);                                          // cabo
        inkCircle(g, 32, 13.5, 1.4, 0.9);
        inkLine(g, 20, 47, 44, 47, 1.0);                                          // chão e raios
        for (double[] r : new double[][]{{26, 46, 22, 42}, {38, 46, 42, 42}, {24, 47, 18, 46}, {40, 47, 46, 46}})
            inkLine(g, r[0], r[1], r[2], r[3], 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Sol Nascente: sol com raios alternados sobre a linha do horizonte, coluna de luz descendo. */
    static BufferedImage risingSun()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        inkCircle(g, 32, 28, 6, 1.4);
        inkCircle(g, 32, 28, 3.2, 0.8);
        for (int i = 0; i < 12; i++)
        {
            double a = i * Math.PI / 6, r0 = 7.5, r1 = i % 2 == 0 ? 13 : 10.5;
            inkLine(g, 32 + Math.cos(a) * r0, 28 + Math.sin(a) * r0, 32 + Math.cos(a) * r1, 28 + Math.sin(a) * r1, i % 2 == 0 ? 1.0 : 0.7);
        }
        inkLine(g, 29, 35, 28, 46, 0.8);
        inkLine(g, 35, 35, 36, 46, 0.8);
        inkLine(g, 17, 46, 47, 46, 1.1);
        g.dispose();
        return downsample(big);
    }

    // ---------- Terra, terceira leva ----------

    /** Moldura de terra: octógono com quadrado interno e marcas nos lados (igual à das outras páginas de Terra). */
    static Graphics2D stoneFrame(BufferedImage big)
    {
        Graphics2D g = pen(big);
        double c = 32, r = 23, cut = 6;
        Path2D frame = new Path2D.Double();
        frame.moveTo(c - r + cut, c - r);
        frame.lineTo(c + r - cut, c - r);
        frame.lineTo(c + r, c - r + cut);
        frame.lineTo(c + r, c + r - cut);
        frame.lineTo(c + r - cut, c + r);
        frame.lineTo(c - r + cut, c + r);
        frame.lineTo(c - r, c + r - cut);
        frame.lineTo(c - r, c - r + cut);
        frame.closePath();
        inkShape(g, frame, 1.6);
        double ri = r - 2.6;
        inkShape(g, new java.awt.geom.Rectangle2D.Double(c - ri, c - ri, ri * 2, ri * 2), 0.7);
        return g;
    }

    /** Rocha em tinta: polígono irregular em volta de (x, y) com raio s. */
    static void inkRock(Graphics2D g, double x, double y, double s, double stroke, long seed)
    {
        java.util.Random r = new java.util.Random(seed);
        Path2D rock = new Path2D.Double();
        for (int i = 0; i < 6; i++)
        {
            double a = i * Math.PI / 3 + r.nextDouble() * 0.4, rr = s * (0.75 + r.nextDouble() * 0.35);
            double px = x + Math.cos(a) * rr, py = y + Math.sin(a) * rr * 0.85;
            if (i == 0) rock.moveTo(px, py); else rock.lineTo(px, py);
        }
        rock.closePath();
        inkShape(g, rock, stroke);
    }

    /** Fenda Sísmica: rachadura em zigue-zague no chão, lascas de pedra rompendo dos lados. */
    static BufferedImage seismicRift()
    {
        BufferedImage big = canvas();
        Graphics2D g = stoneFrame(big);
        Path2D crack = new Path2D.Double();
        crack.moveTo(15, 45);
        double[][] zz = {{20, 42}, {23, 44}, {28, 39}, {31, 41}, {36, 35}, {39, 37}, {44, 31}, {48, 29}};
        for (double[] p : zz)
            crack.lineTo(p[0], p[1]);
        inkShape(g, crack, 1.3);
        double[][] shards = {{21, 40, -1}, {29, 37, 1}, {37, 33, -1}, {44, 28, 1}};
        for (double[] s : shards)
        {
            Path2D shard = new Path2D.Double();
            shard.moveTo(s[0] - 2, s[1] + 1);
            shard.lineTo(s[0] + s[2] * 1.5, s[1] - 7);
            shard.lineTo(s[0] + 2, s[1] + 1);
            inkShape(g, shard, 1.0);
        }
        inkLine(g, 14, 48, 50, 48, 0.8);
        g.dispose();
        return downsample(big);
    }

    /** Punho do Titã: braço de pedra saindo do chão, punho fechado no alto, entulho em volta. */
    static BufferedImage titanFist()
    {
        BufferedImage big = canvas();
        Graphics2D g = stoneFrame(big);
        inkShape(g, new java.awt.geom.Rectangle2D.Double(28, 30, 8, 16), 1.2);
        inkLine(g, 28, 36, 36, 35, 0.7);
        inkLine(g, 28, 41, 36, 42, 0.7);
        inkShape(g, new java.awt.geom.RoundRectangle2D.Double(24.5, 17, 15, 13, 3, 3), 1.3);   // punho
        for (int f = 0; f < 3; f++)
            inkLine(g, 28.5 + f * 3.5, 17.5, 28.5 + f * 3.5, 23, 0.7);
        inkLine(g, 24.5, 25, 31, 25, 0.9);                                                      // polegar
        inkRock(g, 20, 45, 3, 0.9, 1);
        inkRock(g, 44, 45, 3, 0.9, 2);
        inkRock(g, 16, 41, 2, 0.8, 3);
        inkRock(g, 48, 40, 2, 0.8, 4);
        inkLine(g, 14, 47.5, 50, 47.5, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Despertar do Colosso: torso de pedra saindo do chão, braços erguidos, fendas e olhos. */
    static BufferedImage earthColossus()
    {
        BufferedImage big = canvas();
        Graphics2D g = stoneFrame(big);
        inkShape(g, new java.awt.geom.Rectangle2D.Double(24, 28, 16, 17), 1.3);                 // tronco
        inkShape(g, new java.awt.geom.Rectangle2D.Double(28.5, 21, 7, 7), 1.2);                 // cabeça
        inkLine(g, 30, 24.5, 31.5, 24.5, 1.0);
        inkLine(g, 32.5, 24.5, 34, 24.5, 1.0);
        for (int s = -1; s <= 1; s += 2)
        {
            double sx = 32 + s * 10;
            inkRock(g, sx, 29, 3.2, 1.0, s + 10);                                                // ombro
            inkLine(g, sx + s * 1, 26, sx + s * 3, 18, 2.2);                                     // braço erguido
            inkRock(g, sx + s * 3.5, 15.5, 3, 1.0, s + 20);                                       // punho
        }
        inkLine(g, 27, 33, 30, 38, 0.7);                                                         // fendas
        inkLine(g, 30, 38, 29, 43, 0.7);
        inkLine(g, 36, 31, 34, 36, 0.7);
        inkLine(g, 14, 45, 50, 45, 1.1);
        inkLine(g, 20, 45, 17, 48, 0.7);
        inkLine(g, 44, 45, 47, 48, 0.7);
        g.dispose();
        return downsample(big);
    }

    // ---------- Raio, terceira leva ----------

    /** Zigue-zague de raio entre pontos (x, y aos pares). */
    static void inkBolt(Graphics2D g, double width, double... xy)
    {
        Path2D p = new Path2D.Double();
        p.moveTo(xy[0], xy[1]);
        for (int i = 2; i < xy.length; i += 2)
            p.lineTo(xy[i], xy[i + 1]);
        inkShape(g, p, width);
    }

    /** Corrente Voltaica: mão à esquerda, raio saltando por três alvos. */
    static BufferedImage voltChain()
    {
        BufferedImage big = canvas();
        Graphics2D g = diamond(big);
        inkCircle(g, 16, 33, 2.2, 1.1);
        inkBolt(g, 1.2, 18, 33, 21, 29, 23, 33, 27, 28);
        inkCircle(g, 29, 27, 2.4, 1.1);
        inkBolt(g, 1.1, 31, 28, 34, 33, 36, 30, 39, 36);
        inkCircle(g, 40, 38, 2.4, 1.1);
        inkBolt(g, 1.0, 42, 37, 44, 33, 46, 35, 48, 31);
        inkCircle(g, 48.5, 29.5, 1.6, 1.0);
        inkLine(g, 29, 23, 29, 21, 0.7);
        inkLine(g, 40, 42, 40, 44, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Lança do Trovão: lança cravada inclinada, raio caindo do alto sobre ela, chão. */
    static BufferedImage thunderJavelin()
    {
        BufferedImage big = canvas();
        Graphics2D g = diamond(big);
        inkLine(g, 26, 27, 34, 39.5, 1.6);                                                // haste
        Path2D tip = new Path2D.Double();
        tip.moveTo(32.8, 38);
        tip.lineTo(36.5, 43.5);
        tip.lineTo(35.6, 37);
        tip.closePath();
        inkShape(g, tip, 1.1);
        inkLine(g, 24.8, 24.5, 27.2, 28.5, 1.0);                                          // aletas
        inkLine(g, 23.5, 27.5, 27.8, 26.2, 1.0);
        inkBolt(g, 1.3, 31, 15.5, 28.5, 19.5, 31, 20.5, 27.5, 24.5);
        inkLine(g, 24, 44, 41, 44, 1.0);
        inkLine(g, 29.5, 32, 26.5, 34.5, 0.7);
        inkLine(g, 33, 36, 37, 34.5, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Olho da Tempestade: nuvem com espiral no meio e três raios caindo. */
    static BufferedImage stormEye()
    {
        BufferedImage big = canvas();
        Graphics2D g = diamond(big);
        Path2D cloud = new Path2D.Double();
        cloud.moveTo(17, 32);
        cloud.curveTo(15, 27, 20, 24, 23, 26);
        cloud.curveTo(24, 20, 31, 18, 34, 22);
        cloud.curveTo(38, 19, 45, 22, 44, 27);
        cloud.curveTo(49, 28, 49, 32, 46, 32);
        cloud.closePath();
        inkShape(g, cloud, 1.3);
        Path2D spiral = new Path2D.Double();
        for (int i = 0; i <= 30; i++)
        {
            double t = i / 30.0 * Math.PI * 3, r = 0.5 + i / 30.0 * 4.5;
            double x = 32 + Math.cos(t) * r, y = 27.5 + Math.sin(t) * r * 0.6;
            if (i == 0) spiral.moveTo(x, y); else spiral.lineTo(x, y);
        }
        inkShape(g, spiral, 0.8);
        inkBolt(g, 1.1, 22, 33, 20, 37, 23, 38, 21, 43);
        inkBolt(g, 1.4, 32, 33, 29, 39, 33, 40, 30, 49);
        inkBolt(g, 1.1, 42, 33, 44, 37, 41, 38, 43, 43);
        g.dispose();
        return downsample(big);
    }

    // ---------- Ar, terceira leva ----------

    /** Meia-lua em tinta, centrada em (x, y), virada para o ângulo dir (radianos), raio r. */
    static void inkCrescent(Graphics2D g, double x, double y, double r, double dir, double width)
    {
        Path2D outer = new Path2D.Double();
        for (int i = 0; i <= 20; i++)
        {
            double t = dir - 1.2 + 2.4 * i / 20.0;
            double px = x + Math.cos(t) * r, py = y + Math.sin(t) * r;
            if (i == 0) outer.moveTo(px, py); else outer.lineTo(px, py);
        }
        for (int i = 20; i >= 0; i--)
        {
            double t = dir - 1.2 + 2.4 * i / 20.0, th = r * 0.35 * Math.cos((i / 20.0 - 0.5) * Math.PI);
            outer.lineTo(x + Math.cos(t) * (r - th) - Math.cos(dir) * r * 0.05, y + Math.sin(t) * (r - th) - Math.sin(dir) * r * 0.05);
        }
        outer.closePath();
        inkShape(g, outer, width);
    }

    /** Ventania Cortante: três meias-luas em leque voando para cima à direita, riscos de vento atrás. */
    static BufferedImage galeBlade()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        double dir = -Math.PI / 4;
        inkCrescent(g, 30, 37, 12, dir, 1.2);
        inkCrescent(g, 26, 41, 10, dir, 0.9);
        inkCrescent(g, 22, 45, 8, dir, 0.8);
        inkLine(g, 24, 31, 20, 35, 0.6);
        inkLine(g, 36, 43, 32, 47, 0.6);
        g.dispose();
        return downsample(big);
    }

    /** Garra do Gavião: gavião de asas abertas mergulhando, garras à frente. */
    static BufferedImage windHawk()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        Path2D body = new Path2D.Double();
        body.moveTo(32, 20);
        body.curveTo(35, 24, 35, 34, 32, 40);
        body.curveTo(29, 34, 29, 24, 32, 20);
        inkShape(g, body, 1.2);
        for (int s = -1; s <= 1; s += 2)
        {
            Path2D wing = new Path2D.Double();
            wing.moveTo(32 + s * 2.5, 26);
            wing.curveTo(32 + s * 8, 20, 32 + s * 14, 19, 32 + s * 18, 22);
            wing.lineTo(32 + s * 14, 25);
            wing.lineTo(32 + s * 15, 28);
            wing.lineTo(32 + s * 10, 29);
            wing.curveTo(32 + s * 6, 30, 32 + s * 4, 31, 32 + s * 2.5, 31);
            inkShape(g, wing, 1.1);
            inkLine(g, 32 + s * 1.2, 39, 32 + s * 2.8, 44, 0.9);                                  // garras
            inkLine(g, 32 + s * 2.8, 44, 32 + s * 1.5, 46, 0.8);
        }
        Path2D tail = new Path2D.Double();
        tail.moveTo(30.5, 21);
        tail.lineTo(29, 15);
        tail.lineTo(35, 15);
        tail.lineTo(33.5, 21);
        inkShape(g, tail, 0.9);
        inkLine(g, 24, 46, 27, 42, 0.6);
        inkLine(g, 40, 46, 37, 42, 0.6);
        g.dispose();
        return downsample(big);
    }

    /** Vórtice Celeste: funil em espiral com meias-luas girando em volta. */
    static BufferedImage skyVortex()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        for (int j = 0; j < 6; j++)
        {
            double y = 46 - j * 4.6, rx = 2.5 + j * 2.4;
            inkShape(g, new java.awt.geom.Arc2D.Double(32 - rx, y - rx * 0.28, rx * 2, rx * 0.56, 200, 300, java.awt.geom.Arc2D.OPEN), 0.9 + j * 0.05);
        }
        inkCrescent(g, 18, 26, 4, Math.PI * 0.8, 0.9);
        inkCrescent(g, 46, 38, 4, -Math.PI * 0.2, 0.9);
        inkCircle(g, 32, 34, 1.4, 1.0);
        g.dispose();
        return downsample(big);
    }

    // ---------- Gravidade, terceira leva ----------

    /** Moldura de gravidade: triângulo invertido com arco em cima (como a página de Gravidade). */
    static Graphics2D voidFrame(BufferedImage big)
    {
        Graphics2D g = pen(big);
        Path2D t = new Path2D.Double();
        t.moveTo(8, 15);
        t.lineTo(56, 15);
        t.lineTo(32, 58);
        t.closePath();
        inkShape(g, t, 1.6);
        inkShape(g, new java.awt.geom.Arc2D.Double(10, 6, 44, 18, 0, 180, java.awt.geom.Arc2D.OPEN), 1.1);
        inkLine(g, 13, 18.5, 51, 18.5, 0.7);
        inkCircle(g, 32, 53, 1.2, 0.8);
        return g;
    }

    /** Caveira de frente em tinta, centrada em (x, y), tamanho s. */
    static void inkSkull(Graphics2D g, double x, double y, double s, double w)
    {
        Path2D head = new Path2D.Double();
        head.moveTo(x - s, y + s * 0.2);
        head.curveTo(x - s * 1.1, y - s * 1.3, x + s * 1.1, y - s * 1.3, x + s, y + s * 0.2);
        head.lineTo(x + s * 0.6, y + s * 0.45);
        head.lineTo(x + s * 0.6, y + s * 0.9);
        head.lineTo(x - s * 0.6, y + s * 0.9);
        head.lineTo(x - s * 0.6, y + s * 0.45);
        head.closePath();
        inkShape(g, head, w);
        g.fill(new java.awt.geom.Ellipse2D.Double(x - s * 0.62, y - s * 0.35, s * 0.48, s * 0.42));
        g.fill(new java.awt.geom.Ellipse2D.Double(x + s * 0.14, y - s * 0.35, s * 0.48, s * 0.42));
        for (int i = -1; i <= 1; i++)
            inkLine(g, x + i * s * 0.25, y + s * 0.5, x + i * s * 0.25, y + s * 0.9, w * 0.6);
    }

    /** Caveira do Abismo: caveira voando com a esteira, anéis do poço embaixo. */
    static BufferedImage voidSkull()
    {
        BufferedImage big = canvas();
        Graphics2D g = voidFrame(big);
        inkSkull(g, 32, 29, 6.5, 1.2);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(24, 39, 16, 4), 0.9);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(27.5, 44, 9, 2.4), 0.8);
        inkLine(g, 18, 26, 23, 27, 0.7);
        inkLine(g, 17, 31, 23, 30.5, 0.7);
        inkLine(g, 46, 26, 41, 27, 0.7);
        inkLine(g, 47, 31, 41, 30.5, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Espírito encapuzado: capuz com rosto de caveira, braços, cauda ondulando. */
    static void inkWraith(Graphics2D g, double x, double y, double s, double w)
    {
        Path2D hood = new Path2D.Double();
        hood.moveTo(x - s, y + s * 0.6);
        hood.curveTo(x - s * 1.1, y - s * 1.4, x + s * 1.1, y - s * 1.4, x + s, y + s * 0.6);
        hood.curveTo(x + s * 0.8, y + s * 1.6, x + s * 0.3, y + s * 2.2, x + s * 0.6, y + s * 3);
        hood.curveTo(x, y + s * 2.6, x - s * 0.2, y + s * 1.8, x - s, y + s * 0.6);
        inkShape(g, hood, w);
        g.fill(new java.awt.geom.Ellipse2D.Double(x - s * 0.55, y + s * 0.05, s * 0.42, s * 0.48));
        g.fill(new java.awt.geom.Ellipse2D.Double(x + s * 0.13, y + s * 0.05, s * 0.42, s * 0.48));
    }

    /** Procissão dos Espíritos: três espíritos em arco, o do meio maior. */
    static BufferedImage gravityWraith()
    {
        BufferedImage big = canvas();
        Graphics2D g = voidFrame(big);
        inkWraith(g, 32, 27, 4.8, 1.2);
        inkWraith(g, 21, 26, 3, 0.9);
        inkWraith(g, 43, 26, 3, 0.9);
        inkShape(g, new java.awt.geom.Arc2D.Double(21, 34, 22, 9, 180, 180, java.awt.geom.Arc2D.OPEN), 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Singularidade das Almas: esfera negra, disco inclinado e caveiras pequenas caindo nela. */
    static BufferedImage soulSingularity()
    {
        BufferedImage big = canvas();
        Graphics2D g = voidFrame(big);
        g.fill(new java.awt.geom.Ellipse2D.Double(27, 26, 10, 10));
        java.awt.geom.AffineTransform old = g.getTransform();
        g.rotate(Math.toRadians(-15), 32, 31);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(18, 28.5, 28, 5), 1.0);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(22, 29.5, 20, 3), 0.6);
        g.setTransform(old);
        inkSkull(g, 19.5, 23.5, 3.2, 0.8);
        inkSkull(g, 44.5, 23.5, 3.0, 0.8);
        inkSkull(g, 32, 44, 2.6, 0.7);
        g.dispose();
        return downsample(big);
    }

    // ---------- Morte, terceira leva ----------

    /** Moldura de sangue: círculo com espinhos para fora e três gotas pingando embaixo. */
    static Graphics2D bloodFrame(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 31, 22, 1.5);
        inkCircle(g, 32, 31, 19.5, 0.6);
        for (int i = 0; i < 12; i++)
        {
            double a = i * Math.PI / 6 + Math.PI / 12;
            if (Math.sin(a) > 0.8)
                continue;
            double c = Math.cos(a), s = Math.sin(a);
            inkLine(g, 32 + c * 22, 31 + s * 22, 32 + c * 25, 31 + s * 25, 1.0);
        }
        for (int i = -1; i <= 1; i++)
        {
            double x = 32 + i * 6, top = 53 - Math.abs(i) * 0.8, len = i == 0 ? 6 : 4;
            Path2D drop = new Path2D.Double();
            drop.moveTo(x, top);
            drop.curveTo(x + 1.6, top + len * 0.6, x + 1.4, top + len, x, top + len);
            drop.curveTo(x - 1.4, top + len, x - 1.6, top + len * 0.6, x, top);
            inkShape(g, drop, 0.9);
        }
        return g;
    }

    /** Tentáculo em tinta: curva grossa que afina, de (x0, y0) até (x1, y1) passando por (cx, cy). */
    static void inkTendril(Graphics2D g, double x0, double y0, double cx, double cy, double x1, double y1, double w)
    {
        int n = 12;
        double px = x0, py = y0;
        for (int i = 1; i <= n; i++)
        {
            double t = i / (double) n;
            double x = (1 - t) * (1 - t) * x0 + 2 * t * (1 - t) * cx + t * t * x1;
            double y = (1 - t) * (1 - t) * y0 + 2 * t * (1 - t) * cy + t * t * y1;
            inkLine(g, px, py, x, y, w * (1 - t * 0.75));
            px = x;
            py = y;
        }
    }

    /** Açoite Carmesim: três tentáculos saindo do chão e curvando sobre um alvo no meio. */
    static BufferedImage crimsonLash()
    {
        BufferedImage big = canvas();
        Graphics2D g = bloodFrame(big);
        inkLine(g, 16, 42, 48, 42, 1.0);
        inkTendril(g, 22, 42, 19, 27, 29.5, 23, 2.3);
        inkTendril(g, 42, 42, 45, 27, 34.5, 23, 2.3);
        inkTendril(g, 32, 42, 30, 32, 34, 16, 2.0);
        inkLine(g, 26, 34, 29, 31, 0.7);
        inkLine(g, 38, 34, 35, 31, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Abraço Sanguíneo: figura envolta por um tentáculo em espiral, gotas subindo. */
    static BufferedImage bloodBind()
    {
        BufferedImage big = canvas();
        Graphics2D g = bloodFrame(big);
        inkCircle(g, 32, 19.5, 2.5, 1.1);
        inkLine(g, 32, 22, 32, 34, 1.3);
        inkLine(g, 32, 34, 29, 41, 1.0);
        inkLine(g, 32, 34, 35, 41, 1.0);
        Path2D coil = new Path2D.Double();
        for (int i = 0; i <= 60; i++)
        {
            double t = i / 60.0, a = t * Math.PI * 5;
            double x = 32 + Math.cos(a) * (7.5 - t * 3), y = 43 - t * 21 + Math.sin(a) * 1.4;
            if (i == 0) coil.moveTo(x, y); else coil.lineTo(x, y);
        }
        inkShape(g, coil, 1.2);
        inkLine(g, 16, 43.5, 48, 43.5, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Jardim Escarlate: flor de pétalas abertas no centro e tentáculos grandes em volta. */
    static BufferedImage scarletGarden()
    {
        BufferedImage big = canvas();
        Graphics2D g = bloodFrame(big);
        inkLine(g, 16, 41, 48, 41, 1.0);
        for (int i = -2; i <= 2; i++)
        {
            Path2D petal = new Path2D.Double();
            double a = Math.toRadians(-90 + i * 32), tx = 32 + Math.cos(a) * 9, ty = 38 + Math.sin(a) * 9;
            petal.moveTo(32, 38);
            petal.quadTo(32 + Math.cos(a - 0.5) * 6, 38 + Math.sin(a - 0.5) * 6, tx, ty);
            petal.quadTo(32 + Math.cos(a + 0.5) * 6, 38 + Math.sin(a + 0.5) * 6, 32, 38);
            inkShape(g, petal, 0.9);
        }
        inkCircle(g, 32, 37, 2.2, 1.2);
        inkTendril(g, 20, 41, 17, 28, 24, 18.5, 2.0);
        inkTendril(g, 44, 41, 47, 28, 40, 18.5, 2.0);
        inkTendril(g, 23, 41, 22, 32, 18, 29, 1.4);
        inkTendril(g, 41, 41, 42, 32, 46, 29, 1.4);
        g.dispose();
        return downsample(big);
    }

    // ---------- molduras ----------

    /** Mão de Vulkhar (proibida): um braço com grilhão desce de uma fenda e crava as garras no chão em chamas. */
    static BufferedImage vulkharHand()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkLine(g, 22, 12, 42, 12, 1.4);                                                        // a fenda
        inkLine(g, 24, 10, 40, 14, 0.7);
        inkLine(g, 28.5, 12, 28.5, 28, 1.3);                                                    // braço
        inkLine(g, 35.5, 12, 35.5, 28, 1.3);
        inkShape(g, new java.awt.geom.Rectangle2D.Double(27, 18, 10, 3), 1.0);                  // grilhão
        inkLine(g, 37, 19.5, 41, 24, 0.7);                                                      // corrente partida
        inkLine(g, 41, 24, 40, 27, 0.7);
        inkShape(g, new java.awt.geom.RoundRectangle2D.Double(25.5, 28, 13, 8, 3, 3), 1.2);     // palma
        double[] xs = {24.5, 29, 35, 39.5};
        for (int i = 0; i < 4; i++)
        {
            double dx = (i - 1.5) * 1.6;
            inkLine(g, xs[i], 35, xs[i] + dx, 41, 1.1);                                         // dedos
            inkLine(g, xs[i] + dx, 41, xs[i] + dx * 1.6, 44.5, 0.6);                            // garras
        }
        for (int i = 0; i < 6; i++)                                                              // labaredas no chão
        {
            double x = 15 + i * 6.8;
            inkLine(g, x, 47, x + 1.5, 43 - (i % 2) * 2, 0.7);
            inkLine(g, x + 1.5, 43 - (i % 2) * 2, x + 3, 47, 0.7);
        }
        inkLine(g, 13, 47.5, 51, 47.5, 1.1);
        g.dispose();
        return downsample(big);
    }

    /** Bocarra de Nhalgor (proibida): um redemoinho em espiral e a bocarra saindo dele, aberta para o alto. */
    static BufferedImage nhalgorMaw()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        java.awt.geom.Path2D spiral = new java.awt.geom.Path2D.Double();
        for (int i = 0; i <= 80; i++)                                                              // redemoinho
        {
            double t = i / 80.0, a = t * Math.PI * 5, r = 13 * (1 - t) + 1;
            double x = 32 + Math.cos(a) * r, y = 36 + Math.sin(a) * r * 0.45;
            if (i == 0) spiral.moveTo(x, y); else spiral.lineTo(x, y);
        }
        inkShape(g, spiral, 0.9);
        for (int side = 0; side < 2; side++)                                                      // as duas mandíbulas, abertas em V
        {
            double s = side == 0 ? -1 : 1;
            java.awt.geom.Path2D jaw = new java.awt.geom.Path2D.Double();
            jaw.moveTo(32 + s * 3, 33);
            jaw.curveTo(32 + s * 10, 30, 32 + s * 17, 22, 32 + s * 19, 12);
            jaw.curveTo(32 + s * 15, 15, 32 + s * 11, 22, 32 + s * 6, 29);
            inkShape(g, jaw, 1.2);
            for (int i = 0; i < 4; i++)                                                            // dentes para dentro
            {
                double t = 0.2 + i * 0.2, x = 32 + s * (6 + 12 * t), y = 29 - 15 * t;
                inkLine(g, x, y, x - s * 3.5, y + 0.5, 0.8);
            }
        }
        inkLine(g, 32 - 19, 12, 32 - 22, 7, 0.9);                                                 // isca
        inkCircle(g, 32 - 23, 5.5, 1.6, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Olhar de Gorrumak (proibida): um olho de pedra enorme saindo do chão, pálpebras abertas, pupila de fenda. */
    static BufferedImage gorrumakEye()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(18, 20, 28, 18), 1.4);                      // olho
        inkCircle(g, 32, 29, 5.5, 1.2);                                                            // íris
        inkLine(g, 32, 25, 32, 33, 1.6);                                                           // pupila
        inkLine(g, 18, 29, 14, 27, 0.8);                                                           // cantos
        inkLine(g, 46, 29, 50, 27, 0.8);
        for (int i = 0; i < 5; i++)                                                                 // cílios de pedra
            inkLine(g, 22 + i * 5, 21 - (i == 2 ? 1 : 0), 21 + i * 5.2, 17, 0.8);
        inkRock(g, 18, 44, 3, 0.9, 7);
        inkRock(g, 46, 44, 3, 0.9, 8);
        inkLine(g, 14, 46.5, 50, 46.5, 1.1);
        inkLine(g, 24, 41, 40, 41, 0.9);
        g.dispose();
        return downsample(big);
    }

    /** Caçada de Zhaerak (proibida): o cão da tempestade em pleno salto, com raios saindo das patas. */
    static BufferedImage zhaerakHunt()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new java.awt.geom.RoundRectangle2D.Double(20, 26, 20, 8, 4, 4), 1.3);         // corpo
        inkShape(g, new java.awt.geom.RoundRectangle2D.Double(39, 21, 8, 7, 2, 2), 1.2);          // cabeça
        inkLine(g, 47, 25, 51, 26, 1.0);                                                           // focinho
        inkLine(g, 41, 21, 41, 17, 0.9);                                                           // orelhas
        inkLine(g, 44, 21, 45, 17, 0.9);
        inkLine(g, 37, 33, 44, 38, 1.0);                                                           // patas da frente esticadas
        inkLine(g, 35, 33, 41, 40, 1.0);
        inkLine(g, 23, 33, 16, 38, 1.0);                                                           // patas de trás
        inkLine(g, 25, 33, 19, 40, 1.0);
        inkLine(g, 20, 28, 14, 23, 1.0);                                                           // cauda
        inkBolt(g, 0.8, 29, 26, 27, 21, 31, 20, 29, 15);                                           // raio nas costas
        inkBolt(g, 0.7, 16, 42, 20, 45, 17, 47);
        inkBolt(g, 0.7, 45, 41, 48, 44, 45, 46);
        g.dispose();
        return downsample(big);
    }

    /** Chifres de Hrimvald (proibida): o crânio de alce de frente, com os chifres, e chifres de gelo rompendo do chão. */
    static BufferedImage hrimvaldAntlers()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new java.awt.geom.RoundRectangle2D.Double(27, 22, 10, 9, 3, 3), 1.2);         // crânio de frente
        inkShape(g, new java.awt.geom.Rectangle2D.Double(29.5, 30, 5, 7), 1.1);                     // focinho
        inkCircle(g, 29.5, 26, 1.1, 0.9);                                                          // órbitas
        inkCircle(g, 34.5, 26, 1.1, 0.9);
        for (int side = 0; side < 2; side++)                                                       // chifres
        {
            double s = side == 0 ? -1 : 1;
            inkLine(g, 32 + s * 4, 23, 32 + s * 10, 15, 1.1);
            inkLine(g, 32 + s * 10, 15, 32 + s * 12, 9, 1.0);
            inkLine(g, 32 + s * 7, 19, 32 + s * 6, 13, 0.9);
            inkLine(g, 32 + s * 10, 15, 32 + s * 15, 14, 0.9);
            inkLine(g, 32 + s * 11.5, 11, 32 + s * 9, 8, 0.8);
        }
        inkLine(g, 14, 45, 50, 45, 1.0);                                                           // chão
        for (int i = 0; i < 4; i++)                                                                // chifres de gelo rompendo
        {
            double x = 17 + i * 10 + (i > 1 ? 2 : 0), top = 37 - (i % 2) * 3;
            inkLine(g, x - 1.5, 45, x, top, 1.0);
            inkLine(g, x + 1.5, 45, x, top, 1.0);
            inkLine(g, x, top + 4, x + (i % 2 == 0 ? 3 : -3), top + 1, 0.8);
        }
        g.dispose();
        return downsample(big);
    }

    /** Olho de Oubliath (proibida): um olho com anéis, e o olhar caindo em cone sobre o chão. */
    static BufferedImage oubliathEye()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkCircle(g, 32, 22, 5, 1.3);                                                              // olho
        inkCircle(g, 32, 22, 1.8, 1.2);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(21, 19, 22, 6), 0.8);                       // anéis
        inkShape(g, new java.awt.geom.Ellipse2D.Double(26, 12, 12, 20), 0.7);
        inkLine(g, 29, 27, 20, 46, 0.9);                                                           // cone
        inkLine(g, 35, 27, 44, 46, 0.9);
        inkLine(g, 20, 46, 44, 46, 1.1);                                                           // chão
        for (int i = 0; i < 3; i++)                                                                // corpos subindo
            inkLine(g, 26 + i * 6, 42 - (i % 2) * 4, 26 + i * 6, 38 - (i % 2) * 4, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Cem Correntes de Morvessa (proibida): um poço com correntes saindo e um coração no centro. */
    static BufferedImage morvessaChains()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(20, 38, 24, 7), 1.1);                       // poço
        for (int c = 0; c < 4; c++)                                                                // correntes em arco
        {
            double sx = 24 + c * 5.5, ex = 14 + c * 12, ey = 18 + (c % 2) * 4;
            for (int k = 0; k < 5; k++)
            {
                double t = k / 5.0, x = sx + (ex - sx) * t, y = 40 + (ey - 40) * t - Math.sin(t * Math.PI) * 3;
                inkShape(g, new java.awt.geom.Ellipse2D.Double(x - 1.3, y - 1.8, 2.6, 3.6), 0.7);
            }
        }
        java.awt.geom.Path2D heart = new java.awt.geom.Path2D.Double();                             // coração
        heart.moveTo(32, 35);
        heart.curveTo(26, 30, 28, 25, 32, 28);
        heart.curveTo(36, 25, 38, 30, 32, 35);
        inkShape(g, heart, 1.1);
        g.dispose();
        return downsample(big);
    }

    /** Dama de Sylmorrow (proibida): a dama de madeira com rosto entalhado e as portas de espinhos abertas. */
    static BufferedImage sylmorrowMaiden()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        java.awt.geom.Path2D body = new java.awt.geom.Path2D.Double();                              // corpo com a cabeça arredondada
        body.moveTo(27, 47);
        body.lineTo(27, 24);
        body.curveTo(27, 13, 37, 13, 37, 24);
        body.lineTo(37, 47);
        body.closePath();
        inkShape(g, body, 1.2);
        inkCircle(g, 30, 20, 0.8, 0.8);                                                            // rosto
        inkCircle(g, 34, 20, 0.8, 0.8);
        inkLine(g, 31, 23, 33, 23, 0.7);
        inkLine(g, 26, 26, 38, 26, 1.0);                                                           // gola
        for (int side = 0; side < 2; side++)                                                       // portas abertas com espinhos
        {
            double s = side == 0 ? -1 : 1, hx = 32 + s * 5, ox = 32 + s * 14;
            inkLine(g, hx, 28, ox, 25, 1.0);
            inkLine(g, hx, 47, ox, 46, 1.0);
            inkLine(g, ox, 25, ox, 46, 1.0);
            for (int k = 0; k < 4; k++)
            {
                double y = 30 + k * 4.5, x = hx + (ox - hx) * 0.6;
                inkLine(g, x, y, x - s * 3, y + 0.5, 0.7);
            }
        }
        for (int k = 0; k < 3; k++)                                                                // espinhos do fundo
            inkLine(g, 32, 30 + k * 5, 32, 32 + k * 5, 0.7);
        g.dispose();
        return downsample(big);
    }

    /** Lágrimas de Aurael (proibida): a máscara chorosa com asas, lágrimas caindo e a auréola rachada. */
    /** Colunas de Velmorath: três olhos abertos no chão, cada um soltando uma coluna de luz para o céu. */
    static BufferedImage velmorathPillars()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        double[][] eyes = {{22, 44, 4.5}, {42, 44, 4.5}, {32, 49, 5.5}};
        for (double[] e : eyes)
        {
            double x = e[0], y = e[1], r = e[2];
            inkShape(g, new java.awt.geom.Ellipse2D.Double(x - r, y - r * 0.45, r * 2, r * 0.9), 1.0);
            inkCircle(g, x, y, r * 0.22, 0.9);
            inkLine(g, x - r * 0.6, y - r * 0.3, x - r * 0.6, 14 + (y - 44), 0.9);
            inkLine(g, x + r * 0.6, y - r * 0.3, x + r * 0.6, 14 + (y - 44), 0.9);
            for (int k = 0; k < 3; k++)
                inkLine(g, x, y - r * 0.7 - k * 7, x, y - r * 0.7 - k * 7 - 3, 0.7);
        }
        g.dispose();
        return downsample(big);
    }

    /** Eco dos Patronos: um olho no centro e ondas de luz que se abrem, com uma seta apontando para fora. */
    static BufferedImage patronEcho()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(26, 28, 12, 7), 1.1);
        inkCircle(g, 32, 31.5, 1.8, 1.1);
        for (int k = 0; k < 3; k++)
        {
            double r = 9 + k * 5;
            inkShape(g, new java.awt.geom.Arc2D.Double(32 - r, 31.5 - r, r * 2, r * 2, 20, 140, java.awt.geom.Arc2D.OPEN), 0.9);
            inkShape(g, new java.awt.geom.Arc2D.Double(32 - r, 31.5 - r, r * 2, r * 2, 200, 140, java.awt.geom.Arc2D.OPEN), 0.9);
        }
        inkLine(g, 32, 42, 32, 52, 1.0);
        inkLine(g, 29, 49, 32, 53, 1.0);
        inkLine(g, 35, 49, 32, 53, 1.0);
        g.dispose();
        return downsample(big);
    }

    static BufferedImage auraelTears()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(22, 9, 20, 5), 0.9);                       // auréola
        inkShape(g, new java.awt.geom.RoundRectangle2D.Double(26, 15, 12, 14, 5, 5), 1.2);        // máscara
        inkLine(g, 28, 21, 31, 21, 0.9);                                                           // olhos
        inkLine(g, 33, 21, 36, 21, 0.9);
        inkLine(g, 26, 18, 14, 14, 1.0);                                                           // asas
        inkLine(g, 14, 14, 18, 26, 0.9);
        inkLine(g, 38, 18, 50, 14, 1.0);
        inkLine(g, 50, 14, 46, 26, 0.9);
        inkLine(g, 29.5, 23, 27, 45, 0.9);                                                         // lágrimas
        inkLine(g, 34.5, 23, 37, 45, 0.9);
        inkCircle(g, 27, 46, 1.4, 0.8);
        inkCircle(g, 37, 46, 1.4, 0.8);
        g.dispose();
        return downsample(big);
    }

    /** Revoada de Kaw'thruun (proibida): corvos girando em espiral em volta de um olho. */
    static BufferedImage kawthruunFlock()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        inkShape(g, new java.awt.geom.Ellipse2D.Double(27, 29, 10, 6), 1.0);                       // olho
        inkCircle(g, 32, 32, 1.6, 1.1);
        for (int i = 0; i < 7; i++)                                                                // corvos (V) em espiral
        {
            double a = i * 0.9, r = 8 + i * 1.6, x = 32 + Math.cos(a) * r, y = 32 + Math.sin(a) * r * 0.8;
            inkLine(g, x - 2.5, y - 1.5, x, y, 0.9);
            inkLine(g, x, y, x + 2.5, y - 1.5, 0.9);
        }
        g.dispose();
        return downsample(big);
    }

    /** Trono: olho no centro de três anéis cruzados, com quatro asas. */
    static BufferedImage throne()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        for (int i = 0; i < 3; i++)
            inkShape(g, AffineTransform.getRotateInstance(i * Math.PI / 3, 32, 32).createTransformedShape(new Ellipse2D.Double(17, 26, 30, 12)), 0.9);
        inkShape(g, new Ellipse2D.Double(26, 28.5, 12, 7), 1.2);
        inkCircle(g, 32, 32, 2, 1.4);
        g.dispose();
        return downsample(big);
    }

    /** Baralho: leque de cinco cartas, a do meio com uma chama. */
    static BufferedImage deck()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        for (int i = -2; i <= 2; i++)
            inkShape(g, AffineTransform.getRotateInstance(i * 0.38, 32, 48).createTransformedShape(new RoundRectangle2D.Double(27.5, 19, 9, 14, 2, 2)), 1.0);
        inkLine(g, 32, 22, 30, 27, 0.9);
        inkLine(g, 32, 22, 34, 27, 0.9);
        inkLine(g, 30, 27, 34, 27, 0.9);
        g.dispose();
        return downsample(big);
    }

    /** Fera de Almas: cabeça de perfil com a boca aberta, chifre e juba de fogo-fátuo. */
    static BufferedImage soulBeast()
    {
        BufferedImage big = canvas();
        Graphics2D g = bloodFrame(big);
        double[][] lines = {{16, 29, 28, 22}, {28, 22, 40, 23}, {16, 29, 18, 32}, {18, 32, 31, 33}, {31, 33, 19, 41}, {19, 41, 22, 44}, {22, 44, 36, 40}, {33, 22, 42, 14}, {42, 14, 38, 23}};
        for (double[] l : lines)
            inkLine(g, l[0], l[1], l[2], l[3], 1.2);
        for (int i = 0; i < 4; i++)
            inkTendril(g, 39, 25 + i * 4, 45, 22 + i * 5, 49, 27 + i * 5, 1.2);
        inkCircle(g, 30, 27, 1.2, 1.1);
        for (int i = 0; i < 3; i++)
            inkLine(g, 20 + i * 4, 32.5, 21 + i * 4, 35, 0.9);
        g.dispose();
        return downsample(big);
    }

    /** Geodo: cristais abrindo em leque sobre a pedra. */
    static BufferedImage geode()
    {
        BufferedImage big = canvas();
        Graphics2D g = stoneFrame(big);
        for (int i = -3; i <= 3; i++)
        {
            double a = i * 0.36, len = 25 - Math.abs(i) * 3.5;
            inkCrystal(g, 32 + i * 1.5, 45, 32 + Math.sin(a) * len, 45 - Math.cos(a) * len, 3, 1.0);
        }
        inkLine(g, 14, 46.5, 50, 46.5, 1.1);
        g.dispose();
        return downsample(big);
    }

    /** Rugido do Dragão: cabeça de perfil com chifres, e o rugido em ondas. */
    static BufferedImage dragonRoar()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        double[][] lines = {{26, 30, 29, 27}, {29, 27, 40, 22}, {40, 22, 46, 26}, {26, 30, 38, 32}, {38, 32, 28, 40}, {28, 40, 31, 42}, {31, 42, 42, 39}, {42, 39, 46, 47},
                {39, 22, 47, 15}, {47, 15, 43, 23}, {36, 23, 41, 14}, {46, 26, 50, 36}};
        for (double[] l : lines)
            inkLine(g, l[0], l[1], l[2], l[3], 1.2);
        inkCircle(g, 38, 27, 1, 1.0);
        for (int i = 0; i < 3; i++)
            inkLine(g, 29 + i * 3, 31, 30 + i * 3, 33.5, 0.8);
        for (int i = 0; i < 3; i++)
        {
            double r = 4 + i * 4;
            for (int k = -3; k < 3; k++)
                inkLine(g, 25 - Math.cos(k * 0.22) * r, 36 + Math.sin(k * 0.22) * r, 25 - Math.cos((k + 1) * 0.22) * r, 36 + Math.sin((k + 1) * 0.22) * r, 1.0);
        }
        g.dispose();
        return downsample(big);
    }

    /** Abraço de Tinta: tentáculos em volta de uma poça. */
    static BufferedImage inkEmbrace()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        inkShape(g, new Ellipse2D.Double(17, 42, 30, 7), 1.0);
        for (int s : new int[] {-1, 1})
        {
            inkTendril(g, 32 + s * 11, 45, 32 + s * 17, 28, 32 + s * 6, 22, 2.4);
            inkTendril(g, 32 + s * 5, 44, 32 + s * 9, 32, 32 + s * 2, 30, 1.9);
        }
        inkTendril(g, 32, 43, 28, 26, 34, 14, 2.6);
        g.dispose();
        return downsample(big);
    }

    static Graphics2D runeCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.6);
        inkCircle(g, 32, 33, 20.2, 0.8);
        for (int i = 0; i < 12; i++)
        {
            double a = i * Math.PI * 2 / 12;
            inkLine(g, 32 + Math.cos(a) * 20.2, 33 + Math.sin(a) * 20.2, 32 + Math.cos(a) * 23, 33 + Math.sin(a) * 23, 0.9);
        }
        return g;
    }

    static Graphics2D waveCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.6);
        Path2D wave = new Path2D.Double();
        int n = 96;
        for (int i = 0; i <= n; i++)
        {
            double a = i * Math.PI * 2 / n;
            double r = 20 + Math.sin(a * 10) * 1.1;
            double x = 32 + Math.cos(a) * r, y = 33 + Math.sin(a) * r;
            if (i == 0) wave.moveTo(x, y); else wave.lineTo(x, y);
        }
        inkShape(g, wave, 0.8);
        return g;
    }

    static Graphics2D diamond(BufferedImage big)
    {
        Graphics2D g = pen(big);
        Path2D d = new Path2D.Double();
        d.moveTo(32, 7);
        d.lineTo(58, 33);
        d.lineTo(32, 59);
        d.lineTo(6, 33);
        d.closePath();
        inkShape(g, d, 1.6);
        Path2D in = new Path2D.Double();
        in.moveTo(32, 10.5);
        in.lineTo(54.5, 33);
        in.lineTo(32, 55.5);
        in.lineTo(9.5, 33);
        in.closePath();
        inkShape(g, in, 0.7);
        for (double[] p : new double[][]{{32, 7, 32, 3.5}, {58, 33, 61.5, 33}, {32, 59, 32, 62}, {6, 33, 2.5, 33}})
            inkLine(g, p[0], p[1], p[2], p[3], 1.0);
        return g;
    }

    // ---------- páginas ----------

    /** Duas pegadas em chamas e marcas queimadas atrás. */
    static BufferedImage flameSteps()
    {
        BufferedImage big = canvas();
        Graphics2D g = runeCircle(big);
        // Bota de lado, pegando fogo.
        Path2D boot = new Path2D.Double();
        boot.moveTo(26, 22);
        boot.lineTo(34, 22);
        boot.lineTo(34, 37);
        boot.curveTo(40, 37, 45, 38, 45, 42);
        boot.lineTo(45, 44);
        boot.lineTo(25, 44);
        boot.closePath();
        inkShape(g, boot, 1.4);
        inkLine(g, 25.5, 41, 45, 41, 0.7);
        for (double[] f : new double[][]{{27, 22, 26, 16}, {30, 22, 31, 13}, {33, 22, 35, 16.5}})
        {
            Path2D flame = new Path2D.Double();
            flame.moveTo(f[0] - 1.6, f[1]);
            flame.curveTo(f[0] - 2.5, f[1] - 4, f[2] - 1, f[3] + 3, f[2], f[3]);
            flame.curveTo(f[2] + 1.2, f[3] + 3, f[0] + 2.5, f[1] - 4, f[0] + 1.6, f[1]);
            inkShape(g, flame, 1.0);
        }
        // Marcas queimadas e linhas de velocidade atrás.
        for (double[] m : new double[][]{{21, 49}, {30, 51}, {39, 48}})
            inkShape(g, new Ellipse2D.Double(m[0] - 2.2, m[1] - 1.2, 4.4, 2.4), 0.8);
        inkLine(g, 14, 40, 19, 40, 0.9);
        inkLine(g, 13, 44, 19, 44, 0.9);
        inkLine(g, 45, 42, 51, 42, 0.9);
        inkLine(g, 46, 46, 51, 46, 0.9);
        g.dispose();
        return downsample(big);
    }

    /** Pegada (sola e dedos) com chamas saindo de cima. */
    static void foot(Graphics2D g, double x, double y, double tilt)
    {
        AffineTransform keep = g.getTransform();
        g.rotate(Math.toRadians(tilt), x, y);
        inkShape(g, new RoundRectangle2D.Double(x - 3.5, y - 3, 7, 11, 6, 6), 1.3);
        for (int i = 0; i < 4; i++)
            inkShape(g, new Ellipse2D.Double(x - 3.6 + i * 1.9, y - 6, 1.6, 2), 0.7);
        Path2D flame = new Path2D.Double();
        flame.moveTo(x - 3, y - 7);
        flame.curveTo(x - 4.5, y - 11, x - 1, y - 12, x - 1.5, y - 16);
        flame.curveTo(x + 1, y - 13, x + 1.5, y - 14, x + 1.2, y - 18);
        flame.curveTo(x + 4.5, y - 13, x + 4.2, y - 10, x + 3, y - 7);
        inkShape(g, flame, 1.1);
        g.setTransform(keep);
    }

    /** Esfera d'água com ondas, voando, deixando gotas. */
    static BufferedImage waterBolt()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        inkCircle(g, 36, 31, 8.5, 1.6);
        inkShape(g, new Arc2D.Double(31, 26, 7, 7, 100, 80, Arc2D.OPEN), 1.0);   // reflexo
        Path2D wave = new Path2D.Double();
        wave.moveTo(29, 33);
        wave.curveTo(32, 30.5, 34, 35.5, 37, 33);
        wave.curveTo(39.5, 31, 41.5, 34.5, 43.5, 33);
        inkShape(g, wave, 0.8);
        // Rastro de água.
        inkLine(g, 14, 28, 25, 28, 1.0);
        inkLine(g, 12, 33, 26, 33, 1.2);
        inkLine(g, 15, 38, 25, 38, 1.0);
        for (double[] d : new double[][]{{19, 44}, {25, 46}, {30, 44}})
            drop(g, d[0], d[1], 1.6);
        g.dispose();
        return downsample(big);
    }

    /** Bolha sobre uma cabeça, disparando gotas para os lados. */
    static BufferedImage waterBubble()
    {
        BufferedImage big = canvas();
        Graphics2D g = waveCircle(big);
        inkCircle(g, 32, 24, 8, 1.5);
        inkShape(g, new Arc2D.Double(27, 19, 6, 6, 100, 80, Arc2D.OPEN), 1.0);
        inkCircle(g, 34, 27, 1, 0.6);
        inkCircle(g, 30.5, 25, 0.7, 0.5);
        // Cabeça e ombros embaixo.
        inkShape(g, new RoundRectangle2D.Double(27.5, 36, 9, 8, 3, 3), 1.3);
        inkShape(g, new Arc2D.Double(20, 44, 24, 14, 0, 180, Arc2D.OPEN), 1.3);
        // Gotas disparadas.
        drop(g, 17, 24, 1.8);
        drop(g, 47, 24, 1.8);
        inkLine(g, 19.5, 23, 23, 23.5, 0.8);
        inkLine(g, 44.5, 23, 41, 23.5, 0.8);
        g.dispose();
        return downsample(big);
    }

    static void drop(Graphics2D g, double x, double y, double r)
    {
        Path2D d = new Path2D.Double();
        d.moveTo(x, y - r * 2);
        d.curveTo(x + r * 1.2, y - r * 0.5, x + r, y + r, x, y + r);
        d.curveTo(x - r, y + r, x - r * 1.2, y - r * 0.5, x, y - r * 2);
        inkShape(g, d, 0.9);
    }

    /** Meia-lua de raio inclinada, com raios em zigue-zague e faíscas. */
    static BufferedImage lightning()
    {
        BufferedImage big = canvas();
        Graphics2D g = diamond(big);
        AffineTransform keep = g.getTransform();
        g.rotate(Math.toRadians(-25), 32, 33);
        g.translate(32, 33);
        g.scale(0.72, 0.72);
        g.translate(-36, -33);
        Path2D moon = new Path2D.Double();
        moon.moveTo(24, 13);
        moon.curveTo(52, 17, 52, 49, 24, 53);
        moon.curveTo(40, 44, 40, 22, 24, 13);
        inkShape(g, moon, 1.4);
        // Zigue-zague dentro da lâmina.
        double[][] z = {{27, 16}, {37, 21}, {35, 25}, {43, 29}, {39, 33}, {44, 37}, {37, 41}, {38, 45}, {28, 50}};
        for (int i = 0; i + 1 < z.length; i++)
            inkLine(g, z[i][0], z[i][1], z[i + 1][0], z[i + 1][1], 0.7);
        g.setTransform(keep);
        // Faíscas e linhas de movimento.
        for (double[] s : new double[][]{{47, 20, 50, 17}, {49, 27, 53, 26}, {46, 45, 49, 48}})
            inkLine(g, s[0], s[1], s[2], s[3], 0.9);
        inkLine(g, 12, 30, 19, 30, 1.0);
        inkLine(g, 13, 36, 19, 36, 1.0);
        g.dispose();
        return downsample(big);
    }

    /** Moldura do Ar: círculo com redemoinhos (espirais) nos quatro cantos. */
    static Graphics2D swirlCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 23, 1.6);
        for (int i = 0; i < 4; i++)
        {
            double a = i * Math.PI / 2 + Math.PI / 4;
            double cx = 32 + Math.cos(a) * 23, cy = 33 + Math.sin(a) * 23;
            Path2D s = new Path2D.Double();
            for (int k = 0; k <= 30; k++)
            {
                double t = k / 30.0, r = 0.5 + t * 3.2, b = a + t * Math.PI * 2.4;
                double x = cx + Math.cos(b) * r, y = cy + Math.sin(b) * r;
                if (k == 0) s.moveTo(x, y); else s.lineTo(x, y);
            }
            inkShape(g, s, 0.9);
        }
        return g;
    }

    /** Moldura da Luz: círculo com raios de sol saindo, curtos e longos alternados. */
    static Graphics2D sunCircle(BufferedImage big)
    {
        Graphics2D g = pen(big);
        inkCircle(g, 32, 33, 21, 1.6);
        inkCircle(g, 32, 33, 18.5, 0.7);
        for (int i = 0; i < 16; i++)
        {
            double a = i * Math.PI * 2 / 16;
            double len = i % 2 == 0 ? 8 : 4;
            inkLine(g, 32 + Math.cos(a) * 22.5, 33 + Math.sin(a) * 22.5, 32 + Math.cos(a) * (22.5 + len), 33 + Math.sin(a) * (22.5 + len), i % 2 == 0 ? 1.3 : 0.9);
        }
        return g;
    }

    /** Funil de furacão: elipses empilhadas, largas em cima, com linhas de vento e pedrinhas girando. */
    /** Asas do Vendaval: duas asas de penas abertas saindo de uma figura, riscos de vento embaixo. */
    static BufferedImage hurricane()
    {
        BufferedImage big = canvas();
        Graphics2D g = swirlCircle(big);
        inkCircle(g, 32, 25, 2.4, 1.1);                                                       // cabeça
        inkLine(g, 32, 27.5, 32, 37, 1.3);                                                    // corpo
        inkLine(g, 32, 37, 29.5, 43, 1.0);
        inkLine(g, 32, 37, 34.5, 43, 1.0);
        for (int s = -1; s <= 1; s += 2)
        {
            Path2D arm = new Path2D.Double();
            arm.moveTo(32 + s * 1.5, 29);
            arm.curveTo(32 + s * 6, 24, 32 + s * 10, 22, 32 + s * 15, 23);
            inkShape(g, arm, 1.2);
            for (int i = 0; i < 6; i++)
            {
                double t = i / 5.0;
                double bx = 32 + s * (3 + t * 11.5), by = 28.5 - t * 5;
                double ang = Math.toRadians(100 - t * 70), len = 7 + t * 3;
                inkLine(g, bx, by, bx + s * Math.cos(ang) * len, by + Math.sin(ang) * len, 0.9);
            }
        }
        inkLine(g, 22, 47, 27, 46, 0.6);
        inkLine(g, 37, 46, 42, 47, 0.6);
        g.dispose();
        return downsample(big);
    }

    /** Espada e lanças em pé saindo de um círculo de luz no chão. */
    static BufferedImage lightArsenal()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        inkShape(g, new Ellipse2D.Double(18, 45, 28, 6), 1.1);
        // Espada no meio.
        Path2D blade = new Path2D.Double();
        blade.moveTo(32, 15);
        blade.lineTo(34.2, 19);
        blade.lineTo(34.2, 37);
        blade.lineTo(29.8, 37);
        blade.lineTo(29.8, 19);
        blade.closePath();
        inkShape(g, blade, 1.2);
        inkLine(g, 32, 19, 32, 36, 0.6);
        inkShape(g, new Rectangle2D.Double(26, 37, 12, 2), 1.1);
        inkLine(g, 32, 39, 32, 44, 1.6);
        inkCircle(g, 32, 45.5, 1.3, 0.8);
        // Duas lanças dos lados.
        for (double x : new double[]{22, 42})
        {
            Path2D head = new Path2D.Double();
            head.moveTo(x, 20);
            head.lineTo(x + 2, 25);
            head.lineTo(x, 27);
            head.lineTo(x - 2, 25);
            head.closePath();
            inkShape(g, head, 1.0);
            inkLine(g, x, 27, x, 47, 1.0);
        }
        g.dispose();
        return downsample(big);
    }

    /** Correntes de Luz: quatro correntes em X, de elos alternados, presas num aro no meio. */
    static BufferedImage lightChains()
    {
        BufferedImage big = canvas();
        Graphics2D g = sunCircle(big);
        for (int c = 0; c < 4; c++)
        {
            double ang = Math.PI / 4 + c * Math.PI / 2;
            for (int k = 0; k < 3; k++)
            {
                double d = 8.5 + k * 5.6;
                double cx = 32 + Math.cos(ang) * d, cy = 33 + Math.sin(ang) * d;
                Shape link = k % 2 == 0
                        ? new RoundRectangle2D.Double(-3.6, -2.1, 7.2, 4.2, 4, 4)
                        : new RoundRectangle2D.Double(-3.6, -0.7, 7.2, 1.4, 1.4, 1.4);
                inkShape(g, AffineTransform.getTranslateInstance(cx, cy).createTransformedShape(
                        AffineTransform.getRotateInstance(ang).createTransformedShape(link)), 1.1);
            }
        }
        inkCircle(g, 32, 33, 4.6, 1.2);
        g.dispose();
        return downsample(big);
    }

    /** Textura do vento do furacão (64x64, repete nos dois sentidos): faixas brancas inclinadas, translúcidas. */
    // ---------- outros ----------

    static BufferedImage effectIcon(String[] art)
    {
        BufferedImage icon = new BufferedImage(18, 18, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 18; y++)
            for (int x = 0; x < 18; x++)
            {
                int c = switch (art[y].charAt(x)) {
                    case 'o' -> 0xFF2A1A12;
                    case 'y' -> 0xFFFFD83A;
                    case 'W' -> 0xFFFFFBE0;
                    case 'r' -> 0xFFE0561E;
                    case 'b' -> 0xFF6B4A36;
                    default -> 0;
                };
                icon.setRGB(x, y, c);
            }
        return icon;
    }

    /** Marca de queimado quadrada: chão tostado com bordas de cinza, um pouco irregulares, e pontos de carvão. */
    static BufferedImage scorch()
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        Random r = new Random(5);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
            {
                int edge = Math.min(Math.min(x, y), Math.min(15 - x, 15 - y));
                if (edge == 0 && r.nextInt(3) == 0)
                    continue; // borda lascada
                int alpha = edge == 0 ? 120 : edge == 1 ? 190 : 225;
                int shade = edge <= 1 ? 0x3A2A20 : (r.nextInt(5) == 0 ? 0x0A0604 : 0x1C120C);
                img.setRGB(x, y, (alpha << 24) | shade);
            }
        return img;
    }

    static BufferedImage canvas()
    {
        return new BufferedImage(64 * SS, 64 * SS, BufferedImage.TYPE_INT_ARGB);
    }

    static Graphics2D pen(BufferedImage big)
    {
        Graphics2D g = big.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setColor(new Color(INK));
        g.scale(SS, SS);
        return g;
    }

    static void inkLine(Graphics2D g, double x0, double y0, double x1, double y1, double width)
    {
        Path2D p = new Path2D.Double();
        int steps = 10;
        double len = Math.max(1e-6, Math.hypot(x1 - x0, y1 - y0));
        double nx = -(y1 - y0) / len, ny = (x1 - x0) / len;
        for (int i = 0; i <= steps; i++)
        {
            double t = i / (double) steps;
            double j = (i == 0 || i == steps) ? 0 : (RNG.nextDouble() - 0.5) * 0.3;
            double x = x0 + (x1 - x0) * t + nx * j, y = y0 + (y1 - y0) * t + ny * j;
            if (i == 0) p.moveTo(x, y); else p.lineTo(x, y);
        }
        inkShape(g, p, width);
    }

    static void inkCircle(Graphics2D g, double x, double y, double r, double width)
    {
        inkShape(g, new Ellipse2D.Double(x - r, y - r, r * 2, r * 2), width);
    }

    static void inkShape(Graphics2D g, Shape s, double width)
    {
        g.setStroke(new BasicStroke((float) width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(s);
        AffineTransform keep = g.getTransform();
        g.translate(0.18, 0.12);
        g.setStroke(new BasicStroke((float) (width * 0.55), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(s);
        g.setTransform(keep);
    }

    static BufferedImage downsample(BufferedImage big)
    {
        int w = big.getWidth() / SS, h = big.getHeight() / SS;
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++)
            {
                int sum = 0;
                for (int j = 0; j < SS; j++)
                    for (int i = 0; i < SS; i++)
                        sum += big.getRGB(x * SS + i, y * SS + j) >>> 24;
                int a = sum / (SS * SS);
                a = a < 28 ? 0 : Math.min(255, (int) (a * 1.35));
                out.setRGB(x, y, (a << 24) | INK);
            }
        return out;
    }

    static BufferedImage icon(String[] rows)
    {
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 16; y++)
            for (int x = 0; x < 16; x++)
                if (rows[y].charAt(x) == 'X')
                    img.setRGB(x, y, 0xFF281C16);
        return img;
    }

    static void write(BufferedImage img, File file) throws Exception
    {
        file.getParentFile().mkdirs();
        ImageIO.write(img, "png", file);
    }
}

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.List;

/**
 * Kit para criar as criaturas do mod a partir de UMA descrição (partes, caixas e pintura):
 * <ul>
 *   <li>pinta a textura (layout de caixas do Minecraft) e a camada que brilha no escuro;</li>
 *   <li>gera a classe Java com o LayerDefinition do modelo (client/mesh/&lt;Nome&gt;Mesh.java);</li>
 *   <li>desenha uma prévia 3D (frente, lado, costas) para conferir o modelo sem abrir o jogo;</li>
 *   <li>confere se as caixas não se sobrepõem na textura.</li>
 * </ul>
 * As criaturas ficam em tools/Mobs.java (que inclui este arquivo na compilação).
 * Coordenadas em pixels do modelo, como no Minecraft: y para BAIXO, a frente da criatura é -Z e
 * o chão fica em y = 24.
 */
public class MobKit
{
    // ---------- descrição ----------

    public enum Face { TOP, BOTTOM, SIDE_A, FRONT, SIDE_B, BACK }

    /** Pinta um pixel de uma face: x, y dentro da face (w x h). Devolve RGB, CLEAR ou glow(rgb). */
    public interface Painter { int paint(Face f, int x, int y, int w, int h); }

    public static final int CLEAR = -1;
    private static final int GLOW_FLAG = 0x01000000;

    /** Pixel que também brilha no escuro (vai para a camada de olhos). */
    public static int glow(int rgb)
    {
        return rgb | GLOW_FLAG;
    }

    private static final int TINT1_FLAG = 0x02000000, TINT2_FLAG = 0x04000000;

    /** Pixel que pode ser recolorido (canal 1, ex.: pelagem): também vai para &lt;id&gt;_tint1.png em tons de cinza. */
    public static int tint1(int rgb)
    {
        return rgb | TINT1_FLAG;
    }

    /** Pixel que pode ser recolorido (canal 2, ex.: juba): também vai para &lt;id&gt;_tint2.png. */
    public static int tint2(int rgb)
    {
        return rgb | TINT2_FLAG;
    }

    static BufferedImage tintMask1, tintMask2;

    public static final class Box
    {
        int u, v;
        final int w, h, d;
        final float x, y, z, inflate;
        final Painter painter;

        Box(int u, int v, float x, float y, float z, int w, int h, int d, float inflate, Painter painter)
        {
            this.u = u; this.v = v; this.x = x; this.y = y; this.z = z; this.w = w; this.h = h; this.d = d;
            this.inflate = inflate; this.painter = painter;
        }
    }

    public static final class Part
    {
        final String name;
        final Part parent;
        final float px, py, pz, rx, ry, rz;
        final List<Box> boxes = new ArrayList<>();

        Part(String name, Part parent, float px, float py, float pz, float rx, float ry, float rz)
        {
            this.name = name; this.parent = parent; this.px = px; this.py = py; this.pz = pz;
            this.rx = rx; this.ry = ry; this.rz = rz;
        }

        /** Caixa com lugar na textura escolhido sozinho (caixas iguais com a mesma pintura dividem o lugar). */
        public Part box(float x, float y, float z, int w, int h, int d, Painter p)
        {
            return box(-1, -1, x, y, z, w, h, d, 0f, p);
        }

        /**
         * Tamanhos fracionados: arredonda cada lado para pixels inteiros (no mínimo 1) mantendo o centro; se todos os
         * lados forem menores que 1, encolhe a caixa de 1 pixel com inflate negativo.
         */
        public Part box(float x, float y, float z, float w, float h, float d, Painter p)
        {
            int iw = Math.max(1, Math.round(w)), ih = Math.max(1, Math.round(h)), id = Math.max(1, Math.round(d));
            float shrink = w < 1 && h < 1 && d < 1 ? (Math.max(w, Math.max(h, d)) - 1) / 2f : 0f;
            return box(-1, -1, x + (w - iw) / 2f, y + (h - ih) / 2f, z + (d - id) / 2f, iw, ih, id, shrink, p);
        }

        public Part box(float x, float y, float z, int w, int h, int d, float inflate, Painter p)
        {
            return box(-1, -1, x, y, z, w, h, d, inflate, p);
        }

        public Part box(int u, int v, float x, float y, float z, int w, int h, int d, Painter p)
        {
            return box(u, v, x, y, z, w, h, d, 0f, p);
        }

        public Part box(int u, int v, float x, float y, float z, int w, int h, int d, float inflate, Painter p)
        {
            boxes.add(new Box(u, v, x, y, z, w, h, d, inflate, p));
            return this;
        }
    }

    public static final class Model
    {
        final String id, className;
        final int texW, texH;
        final List<Part> parts = new ArrayList<>();

        public Model(String id, String className, int texW, int texH)
        {
            this.id = id; this.className = className; this.texW = texW; this.texH = texH;
        }

        public Part part(String name, Part parent, float px, float py, float pz)
        {
            return part(name, parent, px, py, pz, 0, 0, 0);
        }

        public Part part(String name, Part parent, float px, float py, float pz, float rx, float ry, float rz)
        {
            Part p = new Part(name, parent, px, py, pz, rx, ry, rz);
            parts.add(p);
            return p;
        }

        /** Uma peça já criada, pelo nome. */
        public Part get(String name)
        {
            for (Part p : parts)
                if (p.name.equals(name))
                    return p;
            throw new IllegalArgumentException(name);
        }
    }

    // ---------- ajudas de pintura ----------

    public static final Random R = new Random(4321);

    public static int noise(int rgb, int amount)
    {
        return shade(rgb, R.nextInt(amount * 2 + 1) - amount);
    }

    public static int shade(int rgb, int delta)
    {
        int r = clamp((rgb >> 16 & 255) + delta), g = clamp((rgb >> 8 & 255) + delta), b = clamp((rgb & 255) + delta);
        return (rgb & GLOW_FLAG) | r << 16 | g << 8 | b;
    }

    public static int mix(int a, int b, double t)
    {
        int r = (int) Math.round((a >> 16 & 255) * (1 - t) + (b >> 16 & 255) * t);
        int g = (int) Math.round((a >> 8 & 255) * (1 - t) + (b >> 8 & 255) * t);
        int bl = (int) Math.round((a & 255) * (1 - t) + (b & 255) * t);
        return r << 16 | g << 8 | bl;
    }

    static int clamp(int c)
    {
        return Math.max(0, Math.min(255, c));
    }

    /** Borda da face (para contornos e chanfros). */
    public static boolean edge(int x, int y, int w, int h)
    {
        return x == 0 || y == 0 || x == w - 1 || y == h - 1;
    }

    // ---------- saída ----------

    /** Gera textura, camada de brilho, classe do modelo e prévia. */
    public static void build(Model m, File textures, File javaDir, File previewDir) throws Exception
    {
        allocate(m);
        BufferedImage tex = new BufferedImage(m.texW, m.texH, BufferedImage.TYPE_INT_ARGB);
        BufferedImage glow = new BufferedImage(m.texW, m.texH, BufferedImage.TYPE_INT_ARGB);
        tintMask1 = new BufferedImage(m.texW, m.texH, BufferedImage.TYPE_INT_ARGB);
        tintMask2 = new BufferedImage(m.texW, m.texH, BufferedImage.TYPE_INT_ARGB);
        Map<String, Box> painted = new HashMap<>();
        boolean anyGlow = false;
        for (Part p : m.parts)
            for (Box b : p.boxes)
            {
                String key = b.u + "," + b.v;
                Box first = painted.get(key);
                if (first != null)
                {
                    if (first.w != b.w || first.h != b.h || first.d != b.d)
                        throw new IllegalStateException(m.id + ": caixas diferentes no mesmo lugar da textura " + key);
                    continue; // mesma pintura compartilhada
                }
                checkOverlap(m, b, painted.values());
                painted.put(key, b);
                anyGlow |= paintBox(tex, glow, b);
            }
        ImageIO.write(tex, "png", new File(textures, "entity/" + m.id + ".png"));
        // Sempre escreve o brilho (vazio se não houver): o renderizador dos patronos sempre o desenha.
        ImageIO.write(glow, "png", new File(textures, "entity/" + m.id + "_glow.png"));
        writeTint(tintMask1, new File(textures, "entity/" + m.id + "_tint1.png"));
        writeTint(tintMask2, new File(textures, "entity/" + m.id + "_tint2.png"));
        writeMesh(m, javaDir);
        if (previewDir != null)
            preview(m, tex, new File(previewDir, m.id + ".png"));
    }

    /**
     * Grava a máscara de recolorir em tons de cinza: a luminosidade de cada pixel, ajustada para a
     * média ficar clara (o jogo multiplica pela cor escolhida). Sem pixels marcados, não grava nada.
     */
    static void writeTint(BufferedImage mask, File out) throws Exception
    {
        double sum = 0;
        int n = 0;
        for (int y = 0; y < mask.getHeight(); y++)
            for (int x = 0; x < mask.getWidth(); x++)
                if ((mask.getRGB(x, y) >>> 24) != 0)
                {
                    sum += lum(mask.getRGB(x, y));
                    n++;
                }
        if (n == 0)
        {
            out.delete();
            return;
        }
        double k = 215.0 / (sum / n);
        for (int y = 0; y < mask.getHeight(); y++)
            for (int x = 0; x < mask.getWidth(); x++)
                if ((mask.getRGB(x, y) >>> 24) != 0)
                {
                    int g = clamp((int) Math.round(lum(mask.getRGB(x, y)) * k));
                    mask.setRGB(x, y, 0xFF000000 | g << 16 | g << 8 | g);
                }
        ImageIO.write(mask, "png", out);
    }

    static double lum(int c)
    {
        return 0.299 * ((c >> 16) & 255) + 0.587 * ((c >> 8) & 255) + 0.114 * (c & 255);
    }

    /** Distribui na textura as caixas sem lugar: maiores primeiro, na primeira posição livre. */
    static void allocate(Model m)
    {
        boolean[][] used = new boolean[m.texW][m.texH];
        List<Box> auto = new ArrayList<>();
        for (Part p : m.parts)
            for (Box b : p.boxes)
                if (b.u < 0) auto.add(b);
                else mark(used, b);
        Map<String, Box> shared = new HashMap<>();
        auto.sort((a, b) -> Integer.compare((b.d + b.h) * 1000 + 2 * (b.d + b.w), (a.d + a.h) * 1000 + 2 * (a.d + a.w)));
        for (Box b : auto)
        {
            String key = System.identityHashCode(b.painter) + ":" + b.w + "x" + b.h + "x" + b.d;
            Box twin = shared.get(key);
            if (twin != null) { b.u = twin.u; b.v = twin.v; continue; }
            int bw = 2 * (b.d + b.w), bh = b.d + b.h;
            search:
            for (int v = 0; v + bh <= m.texH; v++)
                for (int u = 0; u + bw <= m.texW; u++)
                    if (free(used, u, v, bw, bh)) { b.u = u; b.v = v; break search; }
            if (b.u < 0)
                throw new IllegalStateException(m.id + ": textura pequena demais para as caixas");
            mark(used, b);
            shared.put(key, b);
        }
    }

    static boolean free(boolean[][] used, int u, int v, int w, int h)
    {
        for (int x = u; x < u + w; x++)
            for (int y = v; y < v + h; y++)
                if (used[x][y]) return false;
        return true;
    }

    static void mark(boolean[][] used, Box b)
    {
        for (int x = b.u; x < b.u + 2 * (b.d + b.w) && x < used.length; x++)
            for (int y = b.v; y < b.v + b.d + b.h && y < used[0].length; y++)
                used[x][y] = true;
    }

    static void checkOverlap(Model m, Box b, Collection<Box> others)
    {
        int bw = 2 * (b.d + b.w), bh = b.d + b.h;
        if (b.u + bw > m.texW || b.v + bh > m.texH)
            throw new IllegalStateException(m.id + ": caixa em " + b.u + "," + b.v + " sai da textura");
        for (Box o : others)
        {
            int ow = 2 * (o.d + o.w), oh = o.d + o.h;
            if (b.u < o.u + ow && o.u < b.u + bw && b.v < o.v + oh && o.v < b.v + bh)
                throw new IllegalStateException(m.id + ": caixas " + b.u + "," + b.v + " e " + o.u + "," + o.v + " se sobrepõem na textura");
        }
    }

    /** Retângulo (u, v, largura, altura) de cada face no layout do Minecraft. */
    static int[] rect(Box b, Face f)
    {
        return switch (f)
        {
            case TOP -> new int[]{b.u + b.d, b.v, b.w, b.d};
            case BOTTOM -> new int[]{b.u + b.d + b.w, b.v, b.w, b.d};
            case SIDE_A -> new int[]{b.u, b.v + b.d, b.d, b.h};
            case FRONT -> new int[]{b.u + b.d, b.v + b.d, b.w, b.h};
            case SIDE_B -> new int[]{b.u + b.d + b.w, b.v + b.d, b.d, b.h};
            case BACK -> new int[]{b.u + 2 * b.d + b.w, b.v + b.d, b.w, b.h};
        };
    }

    static boolean paintBox(BufferedImage tex, BufferedImage glow, Box b)
    {
        boolean any = false;
        for (Face f : Face.values())
        {
            int[] r = rect(b, f);
            for (int y = 0; y < r[3]; y++)
                for (int x = 0; x < r[2]; x++)
                {
                    int c = b.painter.paint(f, x, y, r[2], r[3]);
                    if (c == CLEAR)
                        continue;
                    tex.setRGB(r[0] + x, r[1] + y, 0xFF000000 | (c & 0xFFFFFF));
                    if ((c & TINT1_FLAG) != 0)
                        tintMask1.setRGB(r[0] + x, r[1] + y, 0xFF000000 | (c & 0xFFFFFF));
                    if ((c & TINT2_FLAG) != 0)
                        tintMask2.setRGB(r[0] + x, r[1] + y, 0xFF000000 | (c & 0xFFFFFF));
                    if ((c & GLOW_FLAG) != 0)
                    {
                        glow.setRGB(r[0] + x, r[1] + y, 0xFF000000 | (c & 0xFFFFFF));
                        any = true;
                    }
                }
        }
        return any;
    }

    // ---------- classe Java do modelo ----------

    static String f(float v)
    {
        String s = Float.toString(v);
        return (s.endsWith(".0") ? s.substring(0, s.length() - 2) : s) + "f";
    }

    static void writeMesh(Model m, File javaDir) throws Exception
    {
        StringBuilder s = new StringBuilder();
        s.append("package com.yanonami.magick.client.mesh;\n\n");
        s.append("import net.minecraft.client.model.geom.PartPose;\n");
        s.append("import net.minecraft.client.model.geom.builders.*;\n\n");
        s.append("/** GERADO por tools/Mobs.java (").append(m.id).append("): não edite à mão, mude a descrição lá e rode a ferramenta. */\n");
        s.append("public final class ").append(m.className).append("Mesh\n{\n");
        s.append("    private ").append(m.className).append("Mesh() {}\n\n");
        s.append("    public static LayerDefinition create()\n    {\n");
        s.append("        MeshDefinition mesh = new MeshDefinition();\n");
        s.append("        PartDefinition root = mesh.getRoot();\n");
        for (Part p : m.parts)
        {
            s.append("        PartDefinition ").append(var(p)).append(" = ").append(p.parent == null ? "root" : var(p.parent))
                    .append(".addOrReplaceChild(\"").append(p.name).append("\", CubeListBuilder.create()");
            for (Box b : p.boxes)
            {
                s.append("\n                .texOffs(").append(b.u).append(", ").append(b.v).append(").addBox(")
                        .append(f(b.x)).append(", ").append(f(b.y)).append(", ").append(f(b.z)).append(", ")
                        .append(b.w).append(", ").append(b.h).append(", ").append(b.d);
                if (b.inflate != 0f)
                    s.append(", new CubeDeformation(").append(f(b.inflate)).append(")");
                s.append(")");
            }
            s.append(",\n                PartPose.offsetAndRotation(").append(f(p.px)).append(", ").append(f(p.py)).append(", ").append(f(p.pz))
                    .append(", ").append(f(p.rx)).append(", ").append(f(p.ry)).append(", ").append(f(p.rz)).append("));\n");
        }
        s.append("        return LayerDefinition.create(mesh, ").append(m.texW).append(", ").append(m.texH).append(");\n    }\n");
        // Acesso às partes pelo nome, em qualquer profundidade.
        s.append("\n    /** A parte com esse nome, descendo pela hierarquia do modelo. */\n");
        s.append("    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)\n    {\n");
        s.append("        return switch (name)\n        {\n");
        for (Part p : m.parts)
        {
            StringBuilder path = new StringBuilder();
            for (Part c = p; c != null; c = c.parent)
                path.insert(0, ".getChild(\"" + c.name + "\")");
            s.append("            case \"").append(p.name).append("\" -> root").append(path).append(";\n");
        }
        s.append("            default -> throw new IllegalArgumentException(name);\n        };\n    }\n}\n");
        File out = new File(javaDir, m.className + "Mesh.java");
        out.getParentFile().mkdirs();
        Files.writeString(out.toPath(), s.toString(), StandardCharsets.UTF_8);
    }

    static String var(Part p)
    {
        StringBuilder s = new StringBuilder();
        boolean up = false;
        for (char c : p.name.toCharArray())
        {
            if (c == '_') { up = true; continue; }
            s.append(up ? Character.toUpperCase(c) : c);
            up = false;
        }
        return s.toString();
    }

    // ---------- prévia 3D ----------

    /** Ponto do espaço da parte para o espaço do modelo, como o Minecraft: offset + Rz*Ry*Rx*p, subindo pelos pais. */
    static double[] toModel(Part p, double[] q)
    {
        double[] v = q.clone();
        for (Part cur = p; cur != null; cur = cur.parent)
        {
            v = rotX(v, cur.rx);
            v = rotY(v, cur.ry);
            v = rotZ(v, cur.rz);
            v[0] += cur.px; v[1] += cur.py; v[2] += cur.pz;
        }
        return v;
    }

    static double[] rotX(double[] p, double a)
    {
        double c = Math.cos(a), s = Math.sin(a);
        return new double[]{p[0], p[1] * c - p[2] * s, p[1] * s + p[2] * c};
    }

    static double[] rotY(double[] p, double a)
    {
        double c = Math.cos(a), s = Math.sin(a);
        return new double[]{p[0] * c + p[2] * s, p[1], -p[0] * s + p[2] * c};
    }

    static double[] rotZ(double[] p, double a)
    {
        double c = Math.cos(a), s = Math.sin(a);
        return new double[]{p[0] * c - p[1] * s, p[0] * s + p[1] * c, p[2]};
    }

    record Quad(double[][] pts, int color, double depth) {}

    static void preview(Model m, BufferedImage tex, File out) throws Exception
    {
        double[] yaws = {Math.toRadians(-35), Math.toRadians(-90), Math.toRadians(145)};
        int cell = 300;
        BufferedImage img = new BufferedImage(cell * yaws.length, cell, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(new Color(0xB8C4CC));
        g.fillRect(0, 0, img.getWidth(), img.getHeight());
        // Escala: cabe a criatura inteira.
        double minY = 1e9, maxY = -1e9, maxR = 0;
        for (Part p : m.parts)
            for (Box b : p.boxes)
                for (double[] c : corners(b))
                {
                    double[] w = toModel(p, c);
                    minY = Math.min(minY, w[1]);
                    maxY = Math.max(maxY, w[1]);
                    maxR = Math.max(maxR, Math.hypot(w[0], w[2]));
                }
        System.out.printf("%s: do topo y=%.1f até o pé y=%.1f (chão = 24)%n", m.id, minY, maxY);
        double scale = Math.min(cell * 0.8 / (maxY - minY + 2), cell * 0.8 / (2 * maxR + 2));
        for (int k = 0; k < yaws.length; k++)
        {
            List<Quad> quads = new ArrayList<>();
            for (Part p : m.parts)
                for (Box b : p.boxes)
                    collect(p, b, tex, yaws[k], 0.35, quads);
            quads.sort((a, b) -> Double.compare(b.depth(), a.depth()));
            double cx = cell * k + cell / 2.0, cy = cell / 2.0 - (minY + maxY) / 2 * scale;
            for (Quad q : quads)
            {
                Path2D path = new Path2D.Double();
                for (int i = 0; i < 4; i++)
                {
                    double x = cx + q.pts()[i][0] * scale, y = cy + q.pts()[i][1] * scale;
                    if (i == 0) path.moveTo(x, y); else path.lineTo(x, y);
                }
                path.closePath();
                g.setColor(new Color(q.color()));
                g.fill(path);
                g.draw(path);
            }
            // Linha do chão (y = 24).
            g.setColor(new Color(0x7A8A70));
            g.drawLine(cell * k + 10, (int) (cy + 24 * scale * Math.cos(0.35)), cell * k + cell - 10, (int) (cy + 24 * scale * Math.cos(0.35)));
        }
        ImageIO.write(img, "png", out);
    }

    static double[][] corners(Box b)
    {
        double x0 = b.x - b.inflate, y0 = b.y - b.inflate, z0 = b.z - b.inflate;
        double x1 = b.x + b.w + b.inflate, y1 = b.y + b.h + b.inflate, z1 = b.z + b.d + b.inflate;
        return new double[][]{{x0, y0, z0}, {x1, y0, z0}, {x0, y1, z0}, {x1, y1, z0}, {x0, y0, z1}, {x1, y0, z1}, {x0, y1, z1}, {x1, y1, z1}};
    }

    /** Divide cada face em texels e projeta (câmera olhando a frente, -Z, de um pouco acima). */
    static void collect(Part p, Box b, BufferedImage tex, double yaw, double pitch, List<Quad> out)
    {
        double x0 = b.x - b.inflate, y0 = b.y - b.inflate, z0 = b.z - b.inflate;
        double x1 = b.x + b.w + b.inflate, y1 = b.y + b.h + b.inflate, z1 = b.z + b.d + b.inflate;
        for (Face f : Face.values())
        {
            int[] r = rect(b, f);
            for (int ty = 0; ty < r[3]; ty++)
                for (int tx = 0; tx < r[2]; tx++)
                {
                    int argb = tex.getRGB(r[0] + tx, r[1] + ty);
                    if ((argb >>> 24) == 0)
                        continue;
                    double[][] c = new double[4][];
                    double a0 = (double) tx / r[2], a1 = (double) (tx + 1) / r[2];
                    double b0 = (double) ty / r[3], b1 = (double) (ty + 1) / r[3];
                    double[][] uv = {{a0, b0}, {a1, b0}, {a1, b1}, {a0, b1}};
                    for (int i = 0; i < 4; i++)
                    {
                        double u = uv[i][0], v = uv[i][1];
                        double[] q = switch (f)
                        {
                            case FRONT -> new double[]{lerp(x0, x1, u), lerp(y0, y1, v), z0};
                            case BACK -> new double[]{lerp(x1, x0, u), lerp(y0, y1, v), z1};
                            case SIDE_A -> new double[]{x0, lerp(y0, y1, v), lerp(z1, z0, u)};
                            case SIDE_B -> new double[]{x1, lerp(y0, y1, v), lerp(z0, z1, u)};
                            case TOP -> new double[]{lerp(x0, x1, u), y0, lerp(z1, z0, v)};
                            case BOTTOM -> new double[]{lerp(x0, x1, u), y1, lerp(z0, z1, v)};
                        };
                        double[] w = rotX(rotY(toModel(p, q), yaw), pitch);
                        c[i] = w;
                    }
                    double depth = (c[0][2] + c[1][2] + c[2][2] + c[3][2]) / 4;
                    int shade = switch (f) { case TOP -> 0; case FRONT, BACK -> -18; case SIDE_A, SIDE_B -> -34; case BOTTOM -> -50; };
                    out.add(new Quad(c, shade(argb & 0xFFFFFF, shade), depth));
                }
        }
    }

    static double lerp(double a, double b, double t)
    {
        return a + (b - a) * t;
    }
}

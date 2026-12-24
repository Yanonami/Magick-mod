package com.yanonami.magick.skill;

import com.yanonami.magick.spell.SpellElement;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * As árvores de habilidade.
 * <p>
 * <b>A teia do livro</b> é uma página só: o livro ("book.core", sempre liberado) no centro, um anel de dez
 * portais em volta (pequenos bônus de mana), as habilidades grandes do livro entre eles, e um ramo saindo de
 * cada portal para fora, um por elemento, cada um com um desenho próprio (chama, onda, raio, floco de neve,
 * espiral...). Um nó da teia pode ser liberado quando está ligado a outro já liberado (e, se tiver, quando os
 * requisitos estiverem cumpridos: o Grau III pede o Grau II). Tudo isso se paga com Afinidade.
 * <p>
 * <b>A árvore de cada patrono</b> fica numa página própria e se paga com Proximidade com aquele patrono.
 * <p>
 * Coordenadas: unidades de mundo, centro em (0,0), y para baixo. Tamanhos: 0 pequeno, 1 grande, 2 o centro.
 */
public final class SkillTree
{
    public record Node(String id, String branch, String type, String kind, double value, @Nullable SpellElement element,
                       boolean patron, double x, double y, int size, int cost, List<String> requires, List<String> links)
    {
        public String nameKey()
        {
            return type.startsWith("ab") ? "skill.magick.ability." + key(element) + "." + type.substring(2) : "skill.magick." + type;
        }
    }

    /** A ordem dos ramos em volta do livro, começando no alto e indo no sentido horário. */
    public static final SpellElement[] RING = {SpellElement.FIRE, SpellElement.NATURE, SpellElement.LIGHTNING, SpellElement.ICE,
            SpellElement.EARTH, SpellElement.GRAVITY, SpellElement.LIGHT, SpellElement.WATER, SpellElement.AIR, SpellElement.DEATH};

    public static final double GATE_R = 44, BOOK_R = 70, DOMAIN_R = 300;

    // Efeito de cada tipo de nó.
    static final Map<String, Double> VALUES = Map.ofEntries(
            Map.entry("dmg", 0.03), Map.entry("mana", 0.03), Map.entry("cd", 0.03),
            Map.entry("focus", 0.10), Map.entry("mastery", 0.20), Map.entry("thrift", 0.12), Map.entry("haste", 0.12),
            Map.entry("grade2", 0.0), Map.entry("grade3", 0.0), Map.entry("domain", 0.0));
    static final Map<String, Integer> COSTS = Map.of("dmg", 1, "mana", 1, "cd", 1, "focus", 2, "grade2", 2,
            "thrift", 2, "haste", 2, "grade3", 3, "mastery", 4, "domain", 6);

    /**
     * O desenho de cada ramo: "nome tipo u v ligações...", com u a distância ao centro e v o desvio para o lado
     * (positivo = sentido horário). "G" é o portal do elemento. Os nomes dos nós grandes são os próprios tipos.
     */
    private static final Map<SpellElement, String[]> SHAPES = Map.of(
            // Chama: abre e fecha como um losango, com duas línguas de fogo dos lados.
            SpellElement.FIRE, new String[] {
                    "a dmg 72 0 G", "focus focus 98 0 a", "c dmg 120 -20 focus", "d dmg 120 20 focus",
                    "grade2 grade2 142 0 c d", "f mana 165 -34 c", "g cd 165 34 d", "thrift thrift 192 -42 f",
                    "haste haste 192 42 g", "grade3 grade3 178 0 grade2", "k dmg 210 -18 grade3 thrift",
                    "l dmg 210 18 grade3 haste", "mastery mastery 240 0 k l"},
            // Onda: ziguezague suave de um lado para o outro.
            SpellElement.WATER, new String[] {
                    "a mana 72 0 G", "b dmg 96 8 a", "focus focus 118 -10 b", "d cd 140 14 focus",
                    "grade2 grade2 162 -12 d", "f dmg 184 18 grade2", "thrift thrift 204 -20 f", "haste haste 214 40 f",
                    "grade3 grade3 228 -2 thrift", "j mana 246 -30 grade3", "mastery mastery 262 12 grade3"},
            // Pedra: dois trilhos paralelos com degraus, como blocos empilhados.
            SpellElement.EARTH, new String[] {
                    "a dmg 72 0 G", "focus focus 96 0 a", "c dmg 120 -24 focus", "d mana 120 24 focus",
                    "thrift thrift 152 -30 c", "haste haste 152 30 d", "grade2 grade2 152 0 thrift haste",
                    "h dmg 184 -30 thrift", "i cd 184 30 haste", "grade3 grade3 184 0 h i grade2",
                    "k mana 216 -30 h", "l cd 216 30 i", "mastery mastery 216 0 k l grade3"},
            // Raio: ziguezague agudo com faíscas soltas.
            SpellElement.LIGHTNING, new String[] {
                    "a dmg 72 0 G", "b cd 94 -10 a", "focus focus 116 8 b", "d dmg 136 -14 focus",
                    "grade2 grade2 156 10 d", "haste haste 176 -18 grade2", "thrift thrift 172 34 grade2",
                    "grade3 grade3 198 12 haste", "i dmg 220 -16 grade3", "j mana 214 40 grade3",
                    "k cd 236 -42 i", "mastery mastery 244 4 i"},
            // Floco de neve: eixo reto com bracinhos simétricos.
            SpellElement.ICE, new String[] {
                    "a cd 72 0 G", "focus focus 98 0 a", "c dmg 112 -18 focus", "d dmg 112 18 focus",
                    "grade2 grade2 130 0 focus", "thrift thrift 154 -28 grade2", "haste haste 154 28 grade2",
                    "grade3 grade3 168 0 grade2", "i dmg 192 -22 grade3", "j dmg 192 22 grade3", "k mana 202 0 grade3",
                    "l cd 212 -40 i", "m mana 212 40 j", "mastery mastery 236 0 k"},
            // Espiral: vai girando e termina no meio da volta.
            SpellElement.GRAVITY, new String[] {
                    "a dmg 72 0 G", "b mana 94 10 a", "focus focus 114 22 b", "d cd 136 28 focus",
                    "grade2 grade2 158 24 d", "f dmg 176 10 grade2", "thrift thrift 190 -10 f",
                    "haste haste 198 -34 thrift", "grade3 grade3 222 -34 haste", "j dmg 242 -14 grade3",
                    "k mana 234 12 j", "mastery mastery 210 2 k"},
            // Morte: um tridente de espinhos.
            SpellElement.DEATH, new String[] {
                    "a dmg 72 0 G", "focus focus 96 0 a", "grade2 grade2 122 0 focus", "d mana 142 -26 grade2",
                    "e cd 142 26 grade2", "f dmg 150 0 grade2", "thrift thrift 172 -40 d", "haste haste 172 40 e",
                    "grade3 grade3 178 0 f", "j dmg 200 -26 grade3", "k dmg 200 26 grade3", "l dmg 202 -54 thrift",
                    "m cd 202 54 haste", "mastery mastery 228 0 j k"},
            // Natureza: um tronco com galhos e uma copa.
            SpellElement.NATURE, new String[] {
                    "a mana 72 0 G", "b dmg 94 0 a", "focus focus 116 0 b", "d dmg 134 -20 focus", "e cd 130 22 focus",
                    "grade2 grade2 150 0 focus", "thrift thrift 156 -34 d", "haste haste 150 36 e",
                    "i dmg 172 -14 grade2", "j mana 172 16 grade2", "grade3 grade3 190 0 i j",
                    "l dmg 212 -28 grade3", "m dmg 212 28 grade3", "mastery mastery 226 0 grade3"},
            // Ar: três correntes de vento que se curvam e se encontram na ponta.
            SpellElement.AIR, new String[] {
                    "a cd 72 0 G", "focus focus 96 0 a", "c dmg 118 -14 focus", "thrift thrift 142 -30 c",
                    "e dmg 168 -38 thrift", "f mana 196 -30 e", "grade2 grade2 124 4 focus", "h dmg 150 6 grade2",
                    "grade3 grade3 178 0 h", "j cd 204 -4 grade3", "k mana 116 18 focus", "haste haste 140 34 k",
                    "m dmg 168 40 haste", "n cd 196 34 m", "mastery mastery 228 0 j f n"},
            // Luz: um leque de raios de sol.
            SpellElement.LIGHT, new String[] {
                    "a dmg 72 0 G", "focus focus 98 0 a", "grade2 grade2 124 0 focus", "d mana 160 -34 grade2",
                    "e dmg 166 -12 grade2", "f dmg 166 12 grade2", "g cd 160 34 grade2", "thrift thrift 190 -44 d",
                    "grade3 grade3 196 0 e f", "haste haste 190 44 g", "k dmg 222 -20 grade3", "l dmg 222 20 grade3",
                    "mastery mastery 246 0 k l"});

    private static final Map<String, Node> ALL = new LinkedHashMap<>();
    private static final Map<String, List<Node>> BRANCHES = new LinkedHashMap<>();

    /** Quantas habilidades travadas cada patrono tem (a primeira, de graça, não conta). */
    public static int abilities(SpellElement e)
    {
        return e == SpellElement.FIRE ? 2 : 3;
    }

    static
    {
        Builder b = new Builder();

        // ---- o livro: centro, portais e habilidades grandes ----
        b.node("book.core", "book", "core", "core", 0, null, false, 0, 0, 2, 0);
        for (int i = 0; i < 10; i++)
        {
            double a = angle(i);
            boolean mana = i % 2 == 0;
            b.node(gate(i), "book", mana ? "spark_mana" : "spark_regen", mana ? "manamax" : "regen", mana ? 15 : 0.25, null, false,
                    Math.cos(a) * GATE_R, Math.sin(a) * GATE_R, 0, 1);
            b.link(gate(i), "book.core");
            if (i > 0)
                b.link(gate(i), gate(i - 1));
        }
        b.link(gate(9), gate(0));
        String[][] bookNotables = {{"mana1", "manamax", "40", "1"}, {"regen1", "regen", "1", "2"}, {"mana2", "manamax", "40", "2"},
                {"regen2", "regen", "1", "3"}, {"mana3", "manamax", "60", "3"}};
        for (int k = 0; k < bookNotables.length; k++)
        {
            int gap = k * 2;
            String[] n = bookNotables[k];
            bookNotable(b, n[0], n[1], Double.parseDouble(n[2]), Integer.parseInt(n[3]), gap);
        }
        bookNotable(b, "awaken", "awaken", 0.10, 5, 9, "book.mana1", "book.mana2", "book.mana3", "book.regen1", "book.regen2");

        // ---- um ramo por elemento ----
        for (int i = 0; i < RING.length; i++)
        {
            SpellElement e = RING[i];
            String br = elementBranch(e);
            double a = angle(i), cos = Math.cos(a), sin = Math.sin(a);
            for (String line : SHAPES.get(e))
            {
                String[] p = line.split(" ");
                String id = br + "." + p[0], kind = p[1];
                double u = Double.parseDouble(p[2]), v = Double.parseDouble(p[3]);
                boolean big = !(kind.equals("dmg") || kind.equals("mana") || kind.equals("cd"));
                List<String> req = new ArrayList<>();
                if (kind.equals("grade3"))
                    req.add(br + ".grade2");
                if (kind.equals("mastery"))
                    req.add(br + ".grade3");
                b.node(id, br, big ? kind : kind, kind, VALUES.get(kind), e, false,
                        u * cos - v * sin, u * sin + v * cos, big ? 1 : 0, COSTS.get(kind), req.toArray(String[]::new));
                for (int k = 4; k < p.length; k++)
                    b.link(id, p[k].equals("G") ? gate(i) : br + "." + p[k]);
            }
            // A Expansão de Domínio fica na ponta do ramo, no lugar do ícone do elemento; só a da linhagem (Arcana) aparece e pode ser liberada.
            b.node(br + ".domain", br, "domain", "domain", 0.0, e, false, DOMAIN_R * cos, DOMAIN_R * sin, 2, COSTS.get("domain"), br + ".mastery");
            b.link(br + ".domain", br + ".mastery");
        }

        // ---- os patronos (página própria, em grade) ----
        for (SpellElement e : SpellElement.values())
        {
            String br = patronBranch(e);
            b.patron(br, "bond", e, 2, 0, 1);
            b.patron(br, "ab1", e, 0, 1, 2, "bond");
            b.patron(br, "aura", e, 2, 1, 2, "bond");
            b.patron(br, "vigor", e, 4, 1, 2, "bond");
            b.patron(br, "ab2", e, 0, 2, 3, "ab1");
            b.patron(br, "mount", e, 2, 2, 3, "aura");
            b.patron(br, "fury", e, 4, 2, 3, "vigor");
            if (abilities(e) >= 3)
                b.patron(br, "ab3", e, 0, 3, 4, "ab2");
            b.patron(br, "attune", e, 2, 3, 5, "mount", "fury");
        }
        b.build();
    }

    private SkillTree() {}

    static double angle(int ringIndex)
    {
        return Math.toRadians(-90 + 36 * ringIndex);
    }

    public static String gate(int ringIndex)
    {
        return "book.gate" + ringIndex;
    }

    private static void bookNotable(Builder b, String type, String kind, double value, int cost, int gap, String... requires)
    {
        double a = angle(gap) + Math.toRadians(18);
        String id = "book." + type;
        b.node(id, "book", type, kind, value, null, false, Math.cos(a) * BOOK_R, Math.sin(a) * BOOK_R, 1, cost, requires);
        b.link(id, gate(gap));
        b.link(id, gate((gap + 1) % 10));
    }

    /** Monta os nós com as ligações nos dois sentidos. */
    private static final class Builder
    {
        private final Map<String, Object[]> specs = new LinkedHashMap<>();
        private final Map<String, List<String>> links = new LinkedHashMap<>();

        void node(String id, String branch, String type, String kind, double value, @Nullable SpellElement e, boolean patron,
                  double x, double y, int size, int cost, String... requires)
        {
            specs.put(id, new Object[] {branch, type, kind, value, e, patron, x, y, size, cost, List.of(requires)});
            links.putIfAbsent(id, new ArrayList<>());
        }

        void patron(String branch, String type, SpellElement e, int col, int row, int cost, String... requires)
        {
            String[] req = new String[requires.length];
            for (int i = 0; i < requires.length; i++)
                req[i] = branch + "." + requires[i];
            node(branch + "." + type, branch, type, type, 0, e, true, (col - 2) * 48, row * 30, 1, cost, req);
        }

        void link(String a, String b)
        {
            links.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
            links.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
        }

        @SuppressWarnings("unchecked")
        void build()
        {
            for (Map.Entry<String, Object[]> en : specs.entrySet())
            {
                Object[] s = en.getValue();
                Node n = new Node(en.getKey(), (String) s[0], (String) s[1], (String) s[2], (Double) s[3], (SpellElement) s[4],
                        (Boolean) s[5], (Double) s[6], (Double) s[7], (Integer) s[8], (Integer) s[9], (List<String>) s[10],
                        Collections.unmodifiableList(links.getOrDefault(en.getKey(), List.of())));
                ALL.put(n.id(), n);
                BRANCHES.computeIfAbsent(n.branch(), k -> new ArrayList<>()).add(n);
            }
        }
    }

    public static String key(@Nullable SpellElement e)
    {
        return e == null ? "" : e.name().toLowerCase(Locale.ROOT);
    }

    public static @Nullable Node get(String id)
    {
        return ALL.get(id);
    }

    public static List<Node> branch(String branch)
    {
        return BRANCHES.getOrDefault(branch, List.of());
    }

    /** Todos os nós da teia do livro (centro, portais, habilidades do livro e os ramos dos elementos). */
    public static List<Node> web()
    {
        List<Node> list = new ArrayList<>();
        for (Node n : ALL.values())
            if (!n.patron())
                list.add(n);
        return list;
    }

    public static String elementBranch(SpellElement e)
    {
        return "el." + key(e);
    }

    public static String patronBranch(SpellElement e)
    {
        return "pat." + key(e);
    }

    public static Collection<Node> all()
    {
        return ALL.values();
    }

    /** O centro da teia é sempre liberado. */
    public static final String CORE = "book.core";

    /** Se o nó pode ser liberado (sem contar os pontos): requisitos cumpridos e ligado a um nó já liberado. */
    public static boolean reachable(Node n, java.util.function.Predicate<String> has)
    {
        for (String r : n.requires())
            if (!has.test(r))
                return false;
        if (n.links().isEmpty())
            return true;
        for (String l : n.links())
            if (l.equals(CORE) || has.test(l))
                return true;
        return false;
    }
}

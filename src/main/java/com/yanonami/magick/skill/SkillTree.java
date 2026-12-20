package com.yanonami.magick.skill;

import com.yanonami.magick.spell.SpellElement;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * As árvores de habilidade. Há três tipos de ramo:
 * <ul>
 *   <li>o do <b>livro</b> ("book"), que dá mana máxima e regeneração;</li>
 *   <li>um por <b>elemento</b> ("el.&lt;elemento&gt;"), que libera os graus mais altos das magias dele e dá dano, mana e recarga;</li>
 *   <li>um por <b>patrono</b> ("pat.&lt;elemento&gt;"), que libera as habilidades do patrono, a montaria e reforça as magias do elemento dele.</li>
 * </ul>
 * Os ramos do livro e dos elementos gastam pontos de Afinidade; os dos patronos, pontos de Proximidade com aquele patrono.
 */
public final class SkillTree
{
    /**
     * Um nó. {@code type} dá o nome e a descrição ("skill.magick.&lt;type&gt;" e ".desc"; nas habilidades do
     * patrono, "skill.magick.ability.&lt;elemento&gt;.&lt;n&gt;"). {@code col}/{@code row} são a posição no desenho.
     */
    public record Node(String id, String branch, String type, @Nullable SpellElement element, boolean patron,
                       int col, int row, int cost, List<String> requires)
    {
        public String nameKey()
        {
            return type.startsWith("ab") ? "skill.magick.ability." + key(element) + "." + type.substring(2) : "skill.magick." + type;
        }
    }

    private static final Map<String, Node> ALL = new LinkedHashMap<>();
    private static final Map<String, List<Node>> BRANCHES = new LinkedHashMap<>();

    /** Quantas habilidades travadas cada patrono tem (a primeira, de graça, não conta). */
    public static int abilities(SpellElement e)
    {
        return e == SpellElement.FIRE ? 2 : 3;
    }

    static
    {
        String b = "book";
        add(b, "mana1", null, false, 2, 0, 1);
        add(b, "mana2", null, false, 1, 1, 2, "mana1");
        add(b, "regen1", null, false, 3, 1, 2, "mana1");
        add(b, "mana3", null, false, 1, 2, 3, "mana2");
        add(b, "regen2", null, false, 3, 2, 3, "regen1");
        add(b, "awaken", null, false, 2, 3, 5, "mana3", "regen2");

        for (SpellElement e : SpellElement.values())
        {
            String br = "el." + key(e);
            add(br, "focus", e, false, 2, 0, 1);
            add(br, "grade2", e, false, 2, 1, 2, "focus");
            add(br, "thrift", e, false, 1, 2, 2, "grade2");
            add(br, "haste", e, false, 3, 2, 2, "grade2");
            add(br, "grade3", e, false, 2, 3, 3, "grade2");
            add(br, "mastery", e, false, 2, 4, 4, "grade3");
        }

        for (SpellElement e : SpellElement.values())
        {
            String br = "pat." + key(e);
            add(br, "bond", e, true, 2, 0, 1);
            add(br, "ab1", e, true, 0, 1, 2, "bond");
            add(br, "aura", e, true, 2, 1, 2, "bond");
            add(br, "vigor", e, true, 4, 1, 2, "bond");
            add(br, "ab2", e, true, 0, 2, 3, "ab1");
            add(br, "mount", e, true, 2, 2, 3, "aura");
            add(br, "fury", e, true, 4, 2, 3, "vigor");
            if (abilities(e) >= 3)
                add(br, "ab3", e, true, 0, 3, 4, "ab2");
            add(br, "attune", e, true, 2, 3, 5, "mount", "fury");
        }
    }

    private SkillTree() {}

    private static void add(String branch, String type, @Nullable SpellElement e, boolean patron, int col, int row, int cost, String... requires)
    {
        List<String> req = new ArrayList<>();
        for (String r : requires)
            req.add(branch + "." + r);
        Node n = new Node(branch + "." + type, branch, type, e, patron, col, row, cost, Collections.unmodifiableList(req));
        ALL.put(n.id(), n);
        BRANCHES.computeIfAbsent(branch, k -> new ArrayList<>()).add(n);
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

    public static String elementBranch(SpellElement e)
    {
        return "el." + key(e);
    }

    public static String patronBranch(SpellElement e)
    {
        return "pat." + key(e);
    }

    public static java.util.Collection<Node> all()
    {
        return ALL.values();
    }
}

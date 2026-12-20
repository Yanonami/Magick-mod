package com.yanonami.magick.client;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Cópia no cliente do que o servidor mandou em SkillSyncPacket (para a tela e para conferir o grau das magias). */
public final class ClientSkills
{
    private static Set<String> nodes = new HashSet<>();
    private static float affXp, proxXp;
    private static int affPts, proxPts;

    private ClientSkills() {}

    public static void set(List<String> list, float affinityXp, int affinityPts, float proximityXp, int proximityPts)
    {
        nodes = new HashSet<>(list);
        affXp = affinityXp;
        affPts = affinityPts;
        proxXp = proximityXp;
        proxPts = proximityPts;
    }

    public static boolean has(String id)
    {
        return nodes.contains(id);
    }

    public static Set<String> nodes()
    {
        return nodes;
    }

    public static float affinityXp()
    {
        return affXp;
    }

    public static int affinityEarned()
    {
        return affPts;
    }

    public static float proximityXp()
    {
        return proxXp;
    }

    public static int proximityEarned()
    {
        return proxPts;
    }
}

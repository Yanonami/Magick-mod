package com.yanonami.magick.armor;

import com.yanonami.magick.spell.SpellElement;

/**
 * Os metais mágicos, um por elemento: o minério (gerado no mundo, ver data/magick/worldgen), o
 * minério bruto e o lingote, que fazem a armadura do elemento. A pedra em volta vem do jogo base
 * (o modelo do bloco desenha a pedra e o cristal por cima).
 */
public enum Metal
{
    IGNIUM("ignium", SpellElement.FIRE, Base.NETHERRACK, 6),
    ABYSSIUM("abyssium", SpellElement.WATER, Base.STONE, 3),
    TERRANITE("terranite", SpellElement.EARTH, Base.STONE, 0),
    FULGURITE("fulgurite", SpellElement.LIGHTNING, Base.STONE, 5),
    GLACIUM("glacium", SpellElement.ICE, Base.STONE, 2),
    GRAVIUM("gravium", SpellElement.GRAVITY, Base.DEEPSLATE, 3),
    SANGUINITE("sanguinite", SpellElement.DEATH, Base.NETHERRACK, 4),
    VERDIUM("verdium", SpellElement.NATURE, Base.STONE, 2),
    SOLARIUM("solarium", SpellElement.LIGHT, Base.STONE, 7),
    ZEPHYRITE("zephyrite", SpellElement.AIR, Base.STONE, 3);

    /** A pedra onde o minério nasce. */
    public enum Base { STONE, DEEPSLATE, NETHERRACK }

    public final String id;
    public final SpellElement element;
    public final Base base;
    /** Luz que o minério emite (o cristal brilha). */
    public final int light;

    Metal(String id, SpellElement element, Base base, int light)
    {
        this.id = id;
        this.element = element;
        this.base = base;
        this.light = light;
    }

    public String ore()
    {
        return id + "_ore";
    }

    public String raw()
    {
        return "raw_" + id;
    }

    public String ingot()
    {
        return id + "_ingot";
    }

    public static Metal of(SpellElement element)
    {
        for (Metal m : values())
            if (m.element == element)
                return m;
        throw new IllegalArgumentException(element.name());
    }
}

package com.yanonami.magick.arcana;

import com.yanonami.magick.spell.SpellElement;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

/**
 * A Arcana: a linhagem do jogador, sorteada na primeira vez que ele entra no mundo e fixa para sempre.
 * Cada uma vem de um elemento e guarda, do outro lado do espelho, um demônio preso atrás de um portão
 * selado, que pode fazer um acordo e dar uma magia proibida.
 */
public enum Arcana
{
    EMBERBLOOD("emberblood", SpellElement.FIRE),
    ABYSSAL("abyssal", SpellElement.WATER),
    STONEBORN("stoneborn", SpellElement.EARTH),
    THUNDERBLOOD("thunderblood", SpellElement.LIGHTNING),
    WINTERSOUL("wintersoul", SpellElement.ICE),
    VOIDHEIR("voidheir", SpellElement.GRAVITY),
    CRIMSON("crimson", SpellElement.DEATH),
    ROOTKIN("rootkin", SpellElement.NATURE),
    SUNBLOOD("sunblood", SpellElement.LIGHT),
    WINDBORN("windborn", SpellElement.AIR);

    public final String id;
    public final SpellElement element;

    Arcana(String id, SpellElement element)
    {
        this.id = id;
        this.element = element;
    }

    public Component displayName()
    {
        return Component.translatable("arcana.magick." + id).withStyle(element.textColor());
    }

    public Component description()
    {
        return Component.translatable("arcana.magick." + id + ".desc");
    }

    public Component demonName()
    {
        return Component.translatable("arcana.magick." + id + ".demon").withStyle(element.textColor());
    }

    /** Se o demônio desta Arcana já existe (os outros ainda dormem: o salão fica vazio). */
    public boolean awake()
    {
        return ArcanaPacts.page(this) != null;
    }

    public static @Nullable Arcana byOrdinal(int i)
    {
        return i < 0 || i >= values().length ? null : values()[i];
    }

    public static @Nullable Arcana byId(String id)
    {
        for (Arcana a : values())
            if (a.id.equals(id))
                return a;
        return null;
    }
}

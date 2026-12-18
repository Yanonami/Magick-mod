package com.yanonami.magick.block;

import net.minecraft.util.StringRepresentable;

/** As duas metades da mesa de feitiçaria. MAIN é o bloco colocado pelo jogador e guarda o livro. */
public enum TablePart implements StringRepresentable
{
    MAIN("main"),
    SIDE("side");

    private final String name;

    TablePart(String name)
    {
        this.name = name;
    }

    @Override
    public String getSerializedName()
    {
        return name;
    }
}

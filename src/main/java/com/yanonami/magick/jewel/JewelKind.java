package com.yanonami.magick.jewel;

/** Os três tipos de joia e quantos espaços cada um tem na tela de joias. */
public enum JewelKind
{
    RING("ring", 2), NECKLACE("necklace", 1), BRACELET("bracelet", 2);

    public final String id;
    public final int slots;

    JewelKind(String id, int slots)
    {
        this.id = id;
        this.slots = slots;
    }

    /** O tipo aceito no espaço "slot" da tela (0-1 anéis, 2 colar, 3-4 braceletes). */
    public static JewelKind ofSlot(int slot)
    {
        return slot < 2 ? RING : slot == 2 ? NECKLACE : BRACELET;
    }
}

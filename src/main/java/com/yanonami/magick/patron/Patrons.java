package com.yanonami.magick.patron;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

/** Os patronos de cada elemento (por enquanto o do Fogo e o da Água) e seus fragmentos. */
public final class Patrons
{
    private Patrons() {}

    public static @Nullable EntityType<? extends PatronEntity> type(SpellElement element)
    {
        return switch (element)
        {
            case FIRE -> ModEntities.FIRE_PATRON.get();
            case WATER -> ModEntities.WATER_PATRON.get();
            default -> null;
        };
    }

    /** As cores originais das duas partes recoloríveis (pelagem/juba, corpo/concha...). */
    public static int[] originalColors(SpellElement element)
    {
        return switch (element)
        {
            case WATER -> new int[] {0xF0ECE4, 0x1E5AB4};
            default -> new int[] {0xC2481E, 0xF2A03A};
        };
    }

    public static @Nullable Item fragment(SpellElement element)
    {
        return switch (element)
        {
            case FIRE -> ModItems.FIRE_PATRON_FRAGMENT.get();
            case WATER -> ModItems.WATER_PATRON_FRAGMENT.get();
            default -> null;
        };
    }
}

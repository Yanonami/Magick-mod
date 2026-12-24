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
            case EARTH -> ModEntities.EARTH_PATRON.get();
            case LIGHTNING -> ModEntities.LIGHTNING_PATRON.get();
            case ICE -> ModEntities.ICE_PATRON.get();
            case GRAVITY -> ModEntities.GRAVITY_PATRON.get();
            case DEATH -> ModEntities.DEATH_PATRON.get();
            case NATURE -> ModEntities.NATURE_PATRON.get();
            case LIGHT -> ModEntities.LIGHT_PATRON.get();
            case AIR -> ModEntities.AIR_PATRON.get();
            default -> null;
        };
    }

    /** As cores originais das duas partes recoloríveis (pelagem/juba, corpo/concha...). */
    public static int[] originalColors(SpellElement element)
    {
        return switch (element)
        {
            case WATER -> new int[] {0xF0ECE4, 0x1E5AB4};
            case EARTH -> new int[] {0xC02C2C, 0xD2443A};
            case LIGHTNING -> new int[] {0xF39A2A, 0x5E7CBE};
            case ICE -> new int[] {0xF4F6FA, 0xC8D0EC};
            case GRAVITY -> new int[] {0x4A3A66, 0x9A6AD8};
            case DEATH -> new int[] {0x1E1A24, 0xC02A2E};
            case NATURE -> new int[] {0x8A5A30, 0x4AA83A};
            case LIGHT -> new int[] {0xF4EEDC, 0xE0B050};
            case AIR -> new int[] {0xF0E6D2, 0x3AA8C8};
            default -> new int[] {0xC2481E, 0xF2A03A};
        };
    }

    public static @Nullable Item fragment(SpellElement element)
    {
        return switch (element)
        {
            case FIRE -> ModItems.FIRE_PATRON_FRAGMENT.get();
            case WATER -> ModItems.WATER_PATRON_FRAGMENT.get();
            case EARTH -> ModItems.EARTH_PATRON_FRAGMENT.get();
            case LIGHTNING -> ModItems.LIGHTNING_PATRON_FRAGMENT.get();
            case ICE -> ModItems.ICE_PATRON_FRAGMENT.get();
            case GRAVITY -> ModItems.GRAVITY_PATRON_FRAGMENT.get();
            case DEATH -> ModItems.DEATH_PATRON_FRAGMENT.get();
            case NATURE -> ModItems.NATURE_PATRON_FRAGMENT.get();
            case LIGHT -> ModItems.LIGHT_PATRON_FRAGMENT.get();
            case AIR -> ModItems.AIR_PATRON_FRAGMENT.get();
            default -> null;
        };
    }
}

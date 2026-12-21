package com.yanonami.magick.registry;

import com.yanonami.magick.weapon.ArcaneWeapon;
import com.yanonami.magick.weapon.WeaponItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

import java.util.EnumMap;
import java.util.Map;

/** As armas arcanas (uma por elemento). */
public final class ModWeapons
{
    public static final Map<ArcaneWeapon, RegistryObject<Item>> WEAPONS = new EnumMap<>(ArcaneWeapon.class);

    static
    {
        for (ArcaneWeapon w : ArcaneWeapon.values())
            WEAPONS.put(w, ModItems.ITEMS.register(w.id, () -> new WeaponItem(w)));
    }

    private ModWeapons() {}

    /** Carrega a classe (e com ela registra tudo); chamado no construtor do mod. */
    public static void init() {}
}

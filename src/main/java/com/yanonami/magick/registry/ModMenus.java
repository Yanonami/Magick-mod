package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.menu.SpellbookMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModMenus
{
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, Magick.MODID);

    public static final RegistryObject<MenuType<SpellbookMenu>> SPELLBOOK =
            MENUS.register("spellbook", () -> IForgeMenuType.create(SpellbookMenu::new));
    public static final RegistryObject<MenuType<com.yanonami.magick.menu.JewelMenu>> JEWELS =
            MENUS.register("jewels", () -> IForgeMenuType.create(com.yanonami.magick.menu.JewelMenu::new));

    private ModMenus() {}

    public static void register(IEventBus modBus)
    {
        MENUS.register(modBus);
    }
}

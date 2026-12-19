package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.GuideBookItem;
import com.yanonami.magick.item.ManaPotionItem;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.spell.DecaySpell;
import com.yanonami.magick.spell.FloraSpell;
import com.yanonami.magick.spell.GravitySpell;
import com.yanonami.magick.spell.FireSpell;
import com.yanonami.magick.spell.IceSpell;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Magick.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Magick.MODID);

    public static final RegistryObject<Item> SPELLBOOK = ITEMS.register("spellbook",
            () -> new SpellbookItem(new Item.Properties().stacksTo(1)));

    /** Página "Decadência" (o id continua sigil_page para não perder as páginas já existentes). */
    public static final RegistryObject<Item> SIGIL_PAGE = ITEMS.register("sigil_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/sigil_page.png"),
                    new DecaySpell(), SpellElement.DEATH));

    /** Página "Flora" (o id continua wings_page para não perder as páginas já existentes). */
    public static final RegistryObject<Item> WINGS_PAGE = ITEMS.register("wings_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/wings_page.png"),
                    new FloraSpell(), SpellElement.NATURE));

    /** Página "Gravidade": raio contínuo que agarra, move e arremessa criaturas. */
    public static final RegistryObject<Item> GRAVITY_PAGE = ITEMS.register("gravity_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/gravity_page.png"),
                    new GravitySpell(), SpellElement.GRAVITY));

    /** Página "Fogo": projétil que estoura em velas que derretem e explodem. */
    public static final RegistryObject<Item> FIRE_PAGE = ITEMS.register("fire_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/fire_page.png"),
                    new FireSpell(), SpellElement.FIRE));

    /** Página "Gelo": estacas em arco sobre o jogador, lançadas teleguiadas. */
    public static final RegistryObject<Item> ICE_PAGE = ITEMS.register("ice_page",
            () -> new SpellPageItem(new Item.Properties().stacksTo(16),
                    ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/page/ice_page.png"),
                    new IceSpell(), SpellElement.ICE));

    /** Compêndio Arcano: livro de consulta com as receitas de todas as magias. */
    public static final RegistryObject<Item> ARCANE_COMPENDIUM = ITEMS.register("arcane_compendium",
            () -> new GuideBookItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> MANA_POTION = ITEMS.register("mana_potion",
            () -> new ManaPotionItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SORCERY_TABLE = ITEMS.register("sorcery_table",
            () -> new BlockItem(ModBlocks.SORCERY_TABLE.get(), new Item.Properties()));

    public static final RegistryObject<Item> ARCANE_TABLE = ITEMS.register("arcane_table",
            () -> new BlockItem(ModBlocks.ARCANE_TABLE.get(), new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> MAGICK_TAB = TABS.register("magick", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.magick"))
            .icon(() -> SPELLBOOK.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(SPELLBOOK.get());
                output.accept(ARCANE_COMPENDIUM.get());
                output.accept(SIGIL_PAGE.get());
                output.accept(WINGS_PAGE.get());
                output.accept(GRAVITY_PAGE.get());
                output.accept(FIRE_PAGE.get());
                output.accept(ICE_PAGE.get());
                output.accept(MANA_POTION.get());
                output.accept(SORCERY_TABLE.get());
                output.accept(ARCANE_TABLE.get());
            })
            .build());

    private ModItems() {}

    public static void register(IEventBus modBus)
    {
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}

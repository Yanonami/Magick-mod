package com.yanonami.magick.registry;

import com.yanonami.magick.armor.ArmorSet;
import com.yanonami.magick.armor.MagickArmorItem;
import com.yanonami.magick.armor.Metal;
import com.yanonami.magick.armor.Relic;
import com.yanonami.magick.armor.RelicItem;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.EnumMap;
import java.util.Map;

/** Minérios, minérios brutos, lingotes e as peças de armadura de cada elemento. */
public final class ModMetals
{
    public static final Map<Metal, RegistryObject<Block>> ORES = new EnumMap<>(Metal.class);
    public static final Map<Metal, RegistryObject<Item>> ORE_ITEMS = new EnumMap<>(Metal.class);
    public static final Map<Metal, RegistryObject<Item>> RAWS = new EnumMap<>(Metal.class);
    public static final Map<Metal, RegistryObject<Item>> INGOTS = new EnumMap<>(Metal.class);
    public static final Map<ArmorSet, Map<ArmorItem.Type, RegistryObject<Item>>> ARMOR = new EnumMap<>(ArmorSet.class);
    public static final Map<Relic, RegistryObject<Item>> RELICS = new EnumMap<>(Relic.class);

    static
    {
        for (Metal m : Metal.values())
        {
            RegistryObject<Block> ore = ModBlocks.BLOCKS.register(m.ore(), () -> new DropExperienceBlock(oreProperties(m), UniformInt.of(1, 4)));
            ORES.put(m, ore);
            ORE_ITEMS.put(m, ModItems.ITEMS.register(m.ore(), () -> new BlockItem(ore.get(), new Item.Properties())));
            RAWS.put(m, ModItems.ITEMS.register(m.raw(), () -> new Item(new Item.Properties())));
            INGOTS.put(m, ModItems.ITEMS.register(m.ingot(), () -> new Item(new Item.Properties())));
        }
        for (ArmorSet set : ArmorSet.values())
        {
            Map<ArmorItem.Type, RegistryObject<Item>> pieces = new EnumMap<>(ArmorItem.Type.class);
            for (ArmorItem.Type type : ArmorItem.Type.values())
                pieces.put(type, ModItems.ITEMS.register(set.id + "_" + type.getName(), () -> new MagickArmorItem(set, type)));
            ARMOR.put(set, pieces);
        }
        for (Relic relic : Relic.values())
            RELICS.put(relic, ModItems.ITEMS.register(relic.id, () -> new RelicItem(relic)));
    }

    private static BlockBehaviour.Properties oreProperties(Metal m)
    {
        BlockBehaviour.Properties p = BlockBehaviour.Properties.of().requiresCorrectToolForDrops().lightLevel(state -> m.light);
        return switch (m.base)
        {
            case STONE -> p.mapColor(MapColor.STONE).strength(3f, 3f);
            case DEEPSLATE -> p.mapColor(MapColor.DEEPSLATE).strength(4.5f, 3f).sound(SoundType.DEEPSLATE);
            case NETHERRACK -> p.mapColor(MapColor.NETHER).strength(3f, 3f).sound(SoundType.NETHER_ORE);
        };
    }

    private ModMetals() {}

    /** Carrega a classe (e com ela registra tudo); chamado no construtor do mod. */
    public static void init() {}
}

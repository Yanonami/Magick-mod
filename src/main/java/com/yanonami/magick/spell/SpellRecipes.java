package com.yanonami.magick.spell;

import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.registry.ModItems;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Optional;

/**
 * Receitas da Mesa Arcana: cada uma é um conjunto de itens (sem ordem) que vira uma página de magia.
 * A mesa só cria a página quando tem exatamente esses itens, um de cada. Toda receita leva
 * também o item do elemento da magia (Carapaça Aquática, Brasa Eterna...), somado em withEssence.
 */
public final class SpellRecipes
{
    public record Recipe(List<Ingredient> ingredients, ItemStack result)
    {
        public SpellElement element()
        {
            return ((SpellPageItem) result.getItem()).getElement();
        }
    }

    private static List<Recipe> recipes;

    private SpellRecipes() {}

    /** Receita de página: papel, bolsa de tinta e três itens próprios. */
    private static Recipe page(net.minecraft.world.item.Item page, net.minecraft.world.item.Item a, net.minecraft.world.item.Item b, net.minecraft.world.item.Item c)
    {
        return new Recipe(List.of(Ingredient.of(Items.PAPER), Ingredient.of(Items.INK_SAC), Ingredient.of(a), Ingredient.of(b), Ingredient.of(c)),
                new ItemStack(page));
    }

    public static List<Recipe> all()
    {
        if (recipes == null)
        {
            recipes = List.of(
                    // Decadência (Morte)
                    new Recipe(List.of(
                            Ingredient.of(Items.PAPER),
                            Ingredient.of(Items.INK_SAC),
                            Ingredient.of(Items.BONE),
                            Ingredient.of(Items.ROTTEN_FLESH),
                            Ingredient.of(Items.SPIDER_EYE)),
                            new ItemStack(ModItems.SIGIL_PAGE.get())),
                    // Flora (Natureza)
                    new Recipe(List.of(
                            Ingredient.of(Items.PAPER),
                            Ingredient.of(Items.INK_SAC),
                            Ingredient.of(ItemTags.SAPLINGS),
                            Ingredient.of(Items.BONE_MEAL),
                            Ingredient.of(ItemTags.SMALL_FLOWERS)),
                            new ItemStack(ModItems.WINGS_PAGE.get())),
                    // Gravidade
                    new Recipe(List.of(
                            Ingredient.of(Items.PAPER),
                            Ingredient.of(Items.INK_SAC),
                            Ingredient.of(Items.ENDER_PEARL),
                            Ingredient.of(Items.PHANTOM_MEMBRANE),
                            Ingredient.of(Items.AMETHYST_SHARD)),
                            new ItemStack(ModItems.GRAVITY_PAGE.get())),
                    // Fogo
                    new Recipe(List.of(
                            Ingredient.of(Items.PAPER),
                            Ingredient.of(Items.INK_SAC),
                            Ingredient.of(Items.BLAZE_POWDER),
                            Ingredient.of(ItemTags.CANDLES),
                            Ingredient.of(Items.MAGMA_CREAM)),
                            new ItemStack(ModItems.FIRE_PAGE.get())),
                    // Gelo
                    new Recipe(List.of(
                            Ingredient.of(Items.PAPER),
                            Ingredient.of(Items.INK_SAC),
                            Ingredient.of(Items.PACKED_ICE),
                            Ingredient.of(Items.SNOWBALL),
                            Ingredient.of(Items.PRISMARINE_CRYSTALS)),
                            new ItemStack(ModItems.ICE_PAGE.get())),
                    // Terra
                    page(ModItems.BOULDER_PAGE.get(), Items.COBBLESTONE, Items.FLINT, Items.CLAY_BALL),
                    page(ModItems.SPIKES_PAGE.get(), Items.POINTED_DRIPSTONE, Items.CACTUS, Items.IRON_NUGGET),
                    page(ModItems.AVALANCHE_PAGE.get(), Items.GRAVEL, Items.COARSE_DIRT, Items.GUNPOWDER),
                    page(ModItems.WALL_PAGE.get(), Items.STONE_BRICKS, Items.BRICK, Items.IRON_INGOT),
                    page(ModItems.FISTS_PAGE.get(), Items.COBBLED_DEEPSLATE, Items.LEATHER, Items.IRON_NUGGET),
                    // Fogo, Água e Raio (segunda leva)
                    page(ModItems.FLAME_STEPS_PAGE.get(), Items.RABBIT_FOOT, Items.BLAZE_ROD, Items.SUGAR),
                    page(ModItems.WATER_BOLT_PAGE.get(), Items.PRISMARINE_SHARD, Items.GLASS_BOTTLE, Items.KELP),
                    page(ModItems.WATER_BUBBLE_PAGE.get(), Items.GLASS, Items.SLIME_BALL, Items.PUFFERFISH),
                    page(ModItems.LIGHTNING_PAGE.get(), Items.COPPER_INGOT, Items.LIGHTNING_ROD, Items.GLOWSTONE_DUST),
                    // Ar e Luz
                    page(ModItems.HURRICANE_PAGE.get(), Items.FEATHER, Items.PHANTOM_MEMBRANE, Items.STRING),
                    page(ModItems.LIGHT_ARSENAL_PAGE.get(), Items.GOLD_INGOT, Items.IRON_SWORD, Items.GLOWSTONE_DUST),
                    page(ModItems.LIGHT_CHAINS_PAGE.get(), Items.CHAIN, Items.GOLD_INGOT, Items.GLOWSTONE_DUST),
                    // Fogo (terceira leva)
                    page(ModItems.SEARING_SLASH_PAGE.get(), Items.FLINT_AND_STEEL, Items.IRON_SWORD, Items.BLAZE_POWDER),
                    page(ModItems.EMBER_TIGER_PAGE.get(), Items.MAGMA_CREAM, Items.BONE, Items.BLAZE_ROD),
                    page(ModItems.PHOENIX_PAGE.get(), Items.FEATHER, Items.GOLD_BLOCK, Items.FIRE_CHARGE),
                    // Água (terceira leva)
                    page(ModItems.TIDE_SPEAR_PAGE.get(), Items.PRISMARINE_SHARD, Items.ARROW, Items.WATER_BUCKET),
                    page(ModItems.TIDE_SERPENT_PAGE.get(), Items.TROPICAL_FISH, Items.PRISMARINE_CRYSTALS, Items.DRIED_KELP_BLOCK),
                    page(ModItems.SPEAR_DELUGE_PAGE.get(), Items.NAUTILUS_SHELL, Items.PRISMARINE, Items.LAPIS_BLOCK),
                    // Gelo (terceira leva)
                    page(ModItems.GLACIAL_CLAW_PAGE.get(), Items.PACKED_ICE, Items.FLINT, Items.IRON_NUGGET),
                    page(ModItems.FROST_TREE_PAGE.get(), Items.SNOW_BLOCK, Items.SPRUCE_SAPLING, Items.AMETHYST_SHARD),
                    page(ModItems.WINTER_DRAGON_PAGE.get(), Items.BLUE_ICE, Items.DIAMOND, Items.PHANTOM_MEMBRANE),
                    // Natureza (terceira leva)
                    page(ModItems.THORN_WHIP_PAGE.get(), Items.VINE, Items.SWEET_BERRIES, Items.STRING),
                    page(ModItems.VERDANT_STONES_PAGE.get(), Items.MOSSY_COBBLESTONE, Items.MOSS_BLOCK, Items.FEATHER),
                    page(ModItems.VERDANT_WYRM_PAGE.get(), Items.DARK_OAK_LOG, Items.FLOWERING_AZALEA, Items.EMERALD),
                    // Luz (terceira leva)
                    page(ModItems.FEATHER_VOLLEY_PAGE.get(), Items.FEATHER, Items.GOLD_NUGGET, Items.GLOW_INK_SAC),
                    page(ModItems.PATRON_ECHO_PAGE.get(), Items.COMPASS, Items.ECHO_SHARD, Items.GLOWSTONE_DUST),
                    page(ModItems.JUDGMENT_BLADE_PAGE.get(), Items.GOLDEN_SWORD, Items.BELL, Items.GLOWSTONE),
                    page(ModItems.RISING_SUN_PAGE.get(), Items.SUNFLOWER, Items.GOLD_BLOCK, Items.GLOWSTONE_DUST),
                    // Terra (terceira leva)
                    page(ModItems.SEISMIC_RIFT_PAGE.get(), Items.COBBLESTONE, Items.IRON_PICKAXE, Items.GRAVEL),
                    page(ModItems.TITAN_FIST_PAGE.get(), Items.COBBLED_DEEPSLATE, Items.IRON_BLOCK, Items.PISTON),
                    page(ModItems.EARTH_COLOSSUS_PAGE.get(), Items.OBSIDIAN, Items.MAGMA_BLOCK, Items.CARVED_PUMPKIN),
                    // Raio (terceira leva)
                    page(ModItems.VOLT_CHAIN_PAGE.get(), Items.COPPER_INGOT, Items.REDSTONE, Items.CHAIN),
                    page(ModItems.THUNDER_JAVELIN_PAGE.get(), Items.TRIDENT, Items.LIGHTNING_ROD, Items.GOLD_INGOT),
                    page(ModItems.STORM_EYE_PAGE.get(), Items.COPPER_BLOCK, Items.ENDER_EYE, Items.WHITE_WOOL),
                    // Ar (terceira leva)
                    page(ModItems.GALE_BLADE_PAGE.get(), Items.FEATHER, Items.IRON_SWORD, Items.STRING),
                    page(ModItems.WIND_HAWK_PAGE.get(), Items.PHANTOM_MEMBRANE, Items.FEATHER, Items.TRIPWIRE_HOOK),
                    page(ModItems.SKY_VORTEX_PAGE.get(), Items.FIREWORK_ROCKET, Items.GHAST_TEAR, Items.DIAMOND_BLOCK),
                    // Gravidade (terceira leva)
                    page(ModItems.VOID_SKULL_PAGE.get(), Items.SKELETON_SKULL, Items.AMETHYST_SHARD, Items.ENDER_PEARL),
                    page(ModItems.GRAVITY_WRAITH_PAGE.get(), Items.SOUL_LANTERN, Items.PHANTOM_MEMBRANE, Items.AMETHYST_BLOCK),
                    page(ModItems.SOUL_SINGULARITY_PAGE.get(), Items.NETHER_STAR, Items.CRYING_OBSIDIAN, Items.ECHO_SHARD),
                    // Morte (terceira leva)
                    page(ModItems.CRIMSON_LASH_PAGE.get(), Items.NETHER_WART, Items.REDSTONE, Items.LEAD),
                    page(ModItems.BLOOD_BIND_PAGE.get(), Items.NETHER_WART_BLOCK, Items.GLISTERING_MELON_SLICE, Items.CHAIN),
                    page(ModItems.SCARLET_GARDEN_PAGE.get(), Items.CRIMSON_FUNGUS, Items.WITHER_ROSE, Items.REDSTONE_BLOCK),
                    // Conjurações
                    page(ModItems.THRONE_PAGE.get(), Items.ENDER_EYE, Items.GOLD_INGOT, Items.SPYGLASS),
                    page(ModItems.DECK_PAGE.get(), Items.MAP, Items.FEATHER, Items.RED_DYE),
                    page(ModItems.SOUL_BEAST_PAGE.get(), Items.SOUL_SAND, Items.BONE, Items.SOUL_LANTERN),
                    page(ModItems.GEODE_PAGE.get(), Items.AMETHYST_SHARD, Items.CALCITE, Items.IRON_PICKAXE),
                    page(ModItems.DRAGON_ROAR_PAGE.get(), Items.DRAGON_BREATH, Items.BLAZE_ROD, Items.GOAT_HORN),
                    page(ModItems.INK_EMBRACE_PAGE.get(), Items.BLACK_DYE, Items.SLIME_BALL, Items.NAUTILUS_SHELL),
                    // Quarta leva
                    page(ModItems.EMBER_ANVIL_PAGE.get(), Items.ANVIL, Items.MAGMA_BLOCK, Items.BLAZE_POWDER),
                    page(ModItems.GEYSER_TRAIL_PAGE.get(), Items.MAGMA_CREAM, Items.SOUL_SAND, Items.WATER_BUCKET),
                    page(ModItems.GRANITE_PENDULUM_PAGE.get(), Items.GRANITE, Items.CHAIN, Items.CLOCK),
                    page(ModItems.COIL_CAGE_PAGE.get(), Items.COPPER_BLOCK, Items.LIGHTNING_ROD, Items.IRON_BARS),
                    page(ModItems.ROLLING_AVALANCHE_PAGE.get(), Items.SNOW_BLOCK, Items.POWDER_SNOW_BUCKET, Items.PACKED_ICE),
                    page(ModItems.HEAVY_MOON_PAGE.get(), Items.OBSIDIAN, Items.ENDER_PEARL, Items.CRYING_OBSIDIAN),
                    page(ModItems.FUNERAL_BELL_PAGE.get(), Items.BELL, Items.BONE_BLOCK, Items.WITHER_ROSE),
                    page(ModItems.HUNGRY_GARDEN_PAGE.get(), Items.PITCHER_POD, Items.SPIDER_EYE, Items.BONE_MEAL),
                    page(ModItems.SUN_PRISM_PAGE.get(), Items.AMETHYST_CLUSTER, Items.GLASS, Items.SUNFLOWER),
                    page(ModItems.GALE_DISC_PAGE.get(), Items.PHANTOM_MEMBRANE, Items.FEATHER, Items.STRING))
                    // Toda magia pede também o item do seu elemento (Carapaça Aquática, Brasa Eterna...).
                    .stream().map(SpellRecipes::withEssence).toList();
        }
        return recipes;
    }

    /** A receita com o item do elemento da magia somado aos ingredientes. */
    private static Recipe withEssence(Recipe recipe)
    {
        List<Ingredient> ingredients = new java.util.ArrayList<>(recipe.ingredients());
        ingredients.add(Ingredient.of(ModItems.essence(recipe.element())));
        return new Recipe(List.copyOf(ingredients), recipe.result());
    }

    /** A receita que usa exatamente estes itens (em qualquer ordem), se houver. */
    public static Optional<Recipe> find(List<ItemStack> items)
    {
        for (Recipe recipe : all())
            if (recipe.ingredients().size() == items.size() && matches(recipe.ingredients(), items, 0, new boolean[items.size()]))
                return Optional.of(recipe);
        return Optional.empty();
    }

    /** Tenta casar cada ingrediente com um item ainda não usado (busca simples, são poucos itens). */
    private static boolean matches(List<Ingredient> ingredients, List<ItemStack> items, int index, boolean[] used)
    {
        if (index == ingredients.size())
            return true;
        for (int i = 0; i < items.size(); i++)
        {
            if (!used[i] && ingredients.get(index).test(items.get(i)))
            {
                used[i] = true;
                if (matches(ingredients, items, index + 1, used))
                    return true;
                used[i] = false;
            }
        }
        return false;
    }
}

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
                    page(ModItems.LIGHT_CHAINS_PAGE.get(), Items.CHAIN, Items.GOLD_INGOT, Items.GLOWSTONE_DUST))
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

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
 * A mesa só cria a página quando tem exatamente esses itens, um de cada.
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
                            new ItemStack(ModItems.ICE_PAGE.get())));
        }
        return recipes;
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

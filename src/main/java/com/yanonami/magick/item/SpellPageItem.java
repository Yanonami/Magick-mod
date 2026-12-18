package com.yanonami.magick.item;

import com.yanonami.magick.spell.Spell;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Página que vai dentro do livro de magias. Cada página tem uma arte (textura com fundo
 * transparente) que aparece desenhada na folha do livro aberto quando ela está selecionada,
 * e pode ter um feitiço, lançado com o botão direito segurando o livro.
 */
public class SpellPageItem extends Item
{
    private final ResourceLocation art;
    private final @Nullable Spell spell;

    public SpellPageItem(Properties properties, ResourceLocation art, @Nullable Spell spell)
    {
        super(properties);
        this.art = art;
        this.spell = spell;
    }

    public ResourceLocation getArt()
    {
        return art;
    }

    public @Nullable Spell getSpell()
    {
        return spell;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        if (spell != null)
            tooltip.add(Component.translatable("tooltip.magick.mana_cost", spell.manaCost())
                    .withStyle(ChatFormatting.BLUE));
    }
}

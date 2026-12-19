package com.yanonami.magick.item;

import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Item de elemento (Carapaça Aquática, Brasa Eterna...): feito na mesa de trabalho e exigido no
 * ritual da Mesa Arcana de toda magia do seu elemento.
 */
public class EssenceItem extends Item
{
    private final SpellElement element;

    public EssenceItem(Properties properties, SpellElement element)
    {
        super(properties);
        this.element = element;
    }

    public SpellElement getElement()
    {
        return element;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.magick.element", element.displayName()));
        tooltip.add(Component.translatable("tooltip.magick.essence").withStyle(ChatFormatting.DARK_GRAY));
    }
}

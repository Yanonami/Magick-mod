package com.yanonami.magick.jewel;

import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Um anel, colar ou bracelete de um elemento. Vai num espaço da tela de joias (botão no inventário). */
public class JewelItem extends Item
{
    public final JewelKind kind;
    public final SpellElement element;

    public JewelItem(JewelKind kind, SpellElement element)
    {
        super(new Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
        this.kind = kind;
        this.element = element;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("jewel.magick.kind." + kind.id).withStyle(ChatFormatting.GRAY));
        for (Component line : JewelBonuses.describe(this))
            tooltip.add(line.copy().withStyle(element.textColor()));
        tooltip.add(Component.translatable("tooltip.magick.jewel.wear").withStyle(ChatFormatting.DARK_GRAY));
    }
}

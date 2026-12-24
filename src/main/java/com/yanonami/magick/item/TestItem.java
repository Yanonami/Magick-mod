package com.yanonami.magick.item;

import com.yanonami.magick.domain.Domains;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.spell.SpellCooldowns;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Itens de teste, só no criativo (sem receita): basta estar no inventário.
 * A Ampulheta zera as recargas (magias, armas, Domínio); o Cálice mantém a mana cheia.
 */
public class TestItem extends Item
{
    private final boolean cooldowns;

    public TestItem(boolean cooldowns, Properties properties)
    {
        super(properties);
        this.cooldowns = cooldowns;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected)
    {
        if (!(entity instanceof ServerPlayer p))
            return;
        if (cooldowns)
        {
            SpellCooldowns.clear(p);
            Domains.resetCooldown(p);
            for (var item : ModItems.ITEMS.getEntries())
                p.getCooldowns().removeCooldown(item.get());
        }
        else
            ManaCapability.get(p).ifPresent(m -> m.setMana(m.getMaxMana()));
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.magick." + (cooldowns ? "test_hourglass" : "test_chalice")).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.magick.test_only").withStyle(ChatFormatting.DARK_PURPLE));
    }

    @Override
    public boolean isFoil(ItemStack stack)
    {
        return true;
    }
}

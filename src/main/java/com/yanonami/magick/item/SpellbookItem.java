package com.yanonami.magick.item;

import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.spell.Spell;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Livro de magias. Implementa DyeableLeatherItem para que a receita vanilla de
 * tingir (item + corantes na mesa de trabalho) funcione com ele, como na armadura de couro.
 * As páginas ficam no NBT do próprio item (ver {@link SpellbookData}).
 */
public class SpellbookItem extends Item implements DyeableLeatherItem
{
    /** Cor da capa antes de ser tingida. */
    public static final int DEFAULT_COLOR = 0x8A8A8A;

    public SpellbookItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public int getColor(ItemStack stack)
    {
        CompoundTag display = stack.getTagElement(TAG_DISPLAY);
        return display != null && display.contains(TAG_COLOR, 99) ? display.getInt(TAG_COLOR) : DEFAULT_COLOR;
    }

    /** Trocar de página muda o NBT do livro; isso não deve fazer o braço "guardar e pegar" o livro de novo. */
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged)
    {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    /** Botão direito no ar: lança o feitiço da página selecionada, se ela tiver um e houver mana. */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack book = player.getItemInHand(hand);
        if (!(SpellbookData.getSelectedPage(book).getItem() instanceof SpellPageItem page) || page.getSpell() == null)
            return InteractionResultHolder.pass(book);
        Spell spell = page.getSpell();

        if (player instanceof ServerPlayer caster && level instanceof ServerLevel server)
        {
            // Gasta mana também no criativo, para o HUD de mana refletir os lançamentos.
            boolean paid = ManaCapability.get(caster).map(mana -> mana.consume(spell.manaCost())).orElse(false);
            if (!paid)
            {
                caster.displayClientMessage(Component.translatable("message.magick.not_enough_mana", spell.manaCost())
                        .withStyle(ChatFormatting.BLUE), true);
                return InteractionResultHolder.fail(book);
            }
            spell.cast(server, caster);
            caster.getCooldowns().addCooldown(this, spell.cooldownTicks());
        }
        return InteractionResultHolder.sidedSuccess(book, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.magick.pages", SpellbookData.countPages(stack), SpellbookData.SLOTS)
                .withStyle(ChatFormatting.GRAY));
        ItemStack page = SpellbookData.getSelectedPage(stack);
        if (!page.isEmpty())
        {
            tooltip.add(Component.translatable("tooltip.magick.selected", page.getHoverName())
                    .withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.magick.select_hint").withStyle(ChatFormatting.DARK_GRAY));
        }
    }
}

package com.yanonami.magick.theater;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** O Convite do Teatro: usado, leva quem o segura ao palco de Tessaloth (e é gasto). Não funciona lá dentro. */
public class TheaterTicketItem extends Item
{
    public TheaterTicketItem()
    {
        super(new Properties().stacksTo(16).rarity(Rarity.EPIC));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        if (level.dimension() == PuppetTheater.LEVEL)
        {
            player.displayClientMessage(Component.translatable("message.magick.theater_inside"), true);
            return InteractionResultHolder.fail(stack);
        }
        if (player instanceof ServerPlayer sp)
        {
            // Já há uma mão puxando: não gasta outro convite.
            if (!level.getEntitiesOfClass(TheaterPropEntity.class, sp.getBoundingBox().inflate(3), p -> p.kind() == TheaterPropEntity.Kind.HAND).isEmpty())
                return InteractionResultHolder.fail(stack);
            if (!sp.isCreative())
                stack.shrink(1);
            TheaterPropEntity.hand(sp.serverLevel(), sp);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("item.magick.theater_ticket.desc").withStyle(ChatFormatting.GRAY));
    }
}

package com.yanonami.magick.item;

import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Fragmento de um patrono que morreu sem ser conquistado. Com 4 na mão, clique com o direito para
 * absorver o patrono e tê-lo como seu.
 */
public class PatronFragmentItem extends Item
{
    public static final int NEEDED = 4;
    private final SpellElement element;

    public PatronFragmentItem(Properties properties, SpellElement element)
    {
        super(properties);
        this.element = element;
    }

    public SpellElement getElement()
    {
        return element;
    }

    @Override
    public boolean isFoil(ItemStack stack)
    {
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        if (!(player instanceof ServerPlayer sp))
            return InteractionResultHolder.success(stack);
        if (com.yanonami.magick.devourer.QuorvathData.has(sp))
        {
            sp.displayClientMessage(Component.translatable("message.magick.quorvath.no_patron"), true);
            return InteractionResultHolder.fail(stack);
        }
        if (PatronData.state(sp) != PatronData.State.NONE)
        {
            sp.displayClientMessage(Component.translatable("message.magick.patron.already_has"), true);
            return InteractionResultHolder.fail(stack);
        }
        // Cada sacrifício de um patrono deste elemento dobra os fragmentos necessários.
        int needed = NEEDED << Math.min(4, PatronData.sacrifices(sp, element));
        if (stack.getCount() < needed)
        {
            sp.displayClientMessage(Component.translatable("message.magick.patron.need_fragments", stack.getCount(), needed), true);
            return InteractionResultHolder.fail(stack);
        }
        stack.shrink(needed);
        PatronData.grant(sp, element);
        ((ServerLevel) level).sendParticles(SpellFx.mote(element, 1.6f), sp.getX(), sp.getY() + 1, sp.getZ(), 60, 0.6, 1, 0.6, 0.1);
        level.playSound(null, sp.getX(), sp.getY(), sp.getZ(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 0.8f, 1.2f);
        sp.sendSystemMessage(Component.translatable("message.magick.patron.absorbed"));
        com.yanonami.magick.skill.Skills.addAffinity(sp, 40f);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.magick.element", element.displayName()));
        tooltip.add(Component.translatable("tooltip.magick.patron_fragment", NEEDED).withStyle(ChatFormatting.GRAY));
    }
}

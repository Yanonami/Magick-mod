package com.yanonami.magick.item;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.patron.PatronLocator;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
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

import java.util.ArrayList;
import java.util.List;

/**
 * Bússola de Patronos: aponta para o patrono selvagem do elemento escolhido (agachado, troca o elemento). Se não houver
 * nenhum carregado, mostra a região mais perto onde ele nasce; dentro da região, sem nenhum patrono por perto, desperta
 * um a uns 30 blocos.
 */
public class PatronCompassItem extends Item
{
    public static final int COOLDOWN = 60, AWAKEN_COOLDOWN = 20 * 60 * 5;

    public PatronCompassItem(Properties properties)
    {
        super(properties);
    }

    /** Os elementos que têm patrono. */
    public static List<SpellElement> elements()
    {
        List<SpellElement> out = new ArrayList<>();
        for (SpellElement e : SpellElement.values())
            if (Patrons.type(e) != null)
                out.add(e);
        return out;
    }

    public static SpellElement element(ItemStack stack)
    {
        List<SpellElement> all = elements();
        String id = stack.getOrCreateTag().getString("Element");
        for (SpellElement e : all)
            if (e.id().equals(id))
                return e;
        return all.get(0);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        if (!(player instanceof ServerPlayer sp))
            return InteractionResultHolder.success(stack);
        SpellElement element = element(stack);
        if (sp.isShiftKeyDown())
        {
            List<SpellElement> all = elements();
            element = all.get((all.indexOf(element) + 1) % all.size());
            stack.getOrCreateTag().putString("Element", element.id());
            sp.displayClientMessage(Component.translatable("message.magick.compass.element",
                    Component.translatable("entity.magick." + element.id() + "_patron"), element.displayName()), true);
            level.playSound(null, sp.blockPosition(), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.PLAYERS, 0.5f, 1.6f);
            return InteractionResultHolder.consume(stack);
        }
        sp.getCooldowns().addCooldown(this, COOLDOWN);
        long now = level.getGameTime();
        if (now >= stack.getOrCreateTag().getLong("AwakenAt"))
        {
            PatronEntity woke = PatronLocator.awaken(sp, element);
            if (woke != null)
            {
                stack.getOrCreateTag().putLong("AwakenAt", now + AWAKEN_COOLDOWN);
                sp.sendSystemMessage(Component.translatable("message.magick.compass.awaken", woke.getDisplayName()).withStyle(ChatFormatting.GOLD));
                level.playSound(null, sp.blockPosition(), SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 0.6f, 1.4f);
            }
        }
        PatronLocator.Target t = PatronLocator.find(sp, element);
        if (t == null)
            sp.displayClientMessage(Component.translatable("message.magick.locate.none",
                    Component.translatable("entity.magick." + element.id() + "_patron")).withStyle(ChatFormatting.GRAY), true);
        else
            PatronLocator.show(sp, t);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        SpellElement e = element(stack);
        tooltip.add(Component.translatable("tooltip.magick.patron_compass.target",
                Component.translatable("entity.magick." + e.id() + "_patron")).withStyle(e.textColor()));
        tooltip.add(Component.translatable("tooltip.magick.patron_compass").withStyle(ChatFormatting.GRAY));
    }
}

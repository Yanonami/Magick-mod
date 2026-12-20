package com.yanonami.magick.item;

import com.yanonami.magick.client.ClientManaData;
import com.yanonami.magick.mana.ManaCapability;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import com.yanonami.magick.spell.Spell;
import com.yanonami.magick.spell.SpellCooldowns;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.skill.Skills;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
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
    /** Duração máxima de um feitiço contínuo (na prática, até soltar o botão). */
    private static final int CHANNEL_DURATION = 72000;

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

    /** O feitiço da página selecionada, se houver. */
    public static @Nullable Spell selectedSpell(ItemStack book)
    {
        return SpellbookData.getSelectedPage(book).getItem() instanceof SpellPageItem page ? page.getSpell() : null;
    }

    /** Botão direito no ar: lança o feitiço da página selecionada, se ela tiver um e houver mana. */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack book = player.getItemInHand(hand);
        Spell spell = selectedSpell(book);
        if (spell == null)
            return InteractionResultHolder.pass(book);

        if (player instanceof ServerPlayer caster && level instanceof ServerLevel server)
        {
            // Cada magia tem a sua recarga (a das outras páginas não atrapalha).
            if (SpellCooldowns.remaining(caster, spell) > 0)
                return InteractionResultHolder.fail(book);
            if (!Skills.canCastGrade(caster, spell))
            {
                SpellElement element = Skills.elementOf(spell);
                caster.displayClientMessage(Component.translatable("message.magick.grade_locked",
                        Component.translatable("skill.magick.grade." + spell.grade()), element == null ? "" : element.displayName())
                        .withStyle(ChatFormatting.RED), true);
                return InteractionResultHolder.fail(book);
            }
            if (!spell.canCast(server, caster))
                return InteractionResultHolder.fail(book);
            int cost = Skills.manaCost(caster, spell);
            // Gasta mana também no criativo, para o HUD de mana refletir os lançamentos.
            boolean paid = ManaCapability.get(caster).map(mana -> mana.consume(cost)).orElse(false);
            if (!paid)
            {
                caster.displayClientMessage(Component.translatable("message.magick.not_enough_mana", cost)
                        .withStyle(ChatFormatting.BLUE), true);
                return InteractionResultHolder.fail(book);
            }
            spell.cast(server, caster);
            com.yanonami.magick.advancement.ModTriggers.CAST_SPELL.trigger(caster, Skills.elementOf(spell), null, spell.grade());
            Skills.addAffinity(caster, cost * 0.04f);
            if (!spell.isChanneled())
                SpellCooldowns.start(caster, spell);
        }
        if (spell.isChanneled())
        {
            // No cliente, sem mana não começa (senão o raio apareceria sem efeito até soltar o botão).
            if (level.isClientSide && !Skills.canCastGrade(player, spell))
                return InteractionResultHolder.fail(book);
            if (level.isClientSide && DistExecutor.unsafeCallWhenOn(Dist.CLIENT,
                    () -> () -> ClientManaData.getMana() < Skills.manaCost(player, spell)) == Boolean.TRUE)
                return InteractionResultHolder.fail(book);
            player.startUsingItem(hand);
            return InteractionResultHolder.consume(book);
        }
        return InteractionResultHolder.sidedSuccess(book, level.isClientSide);
    }

    @Override
    public int getUseDuration(ItemStack stack)
    {
        Spell spell = selectedSpell(stack);
        return spell != null && spell.isChanneled() ? CHANNEL_DURATION : 0;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack)
    {
        return UseAnim.NONE;
    }

    /** A cada tick com o botão pressionado: mantém o feitiço contínuo. */
    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingTicks)
    {
        if (!(entity instanceof ServerPlayer caster) || !(level instanceof ServerLevel server))
            return;
        Spell spell = selectedSpell(stack);
        if (spell == null || !spell.isChanneled() || !spell.channelTick(server, caster, CHANNEL_DURATION - remainingTicks))
            caster.stopUsingItem();
    }

    /** Chamado sempre que o uso acaba: soltou o botão, trocou de item, morreu, ou o servidor cortou. */
    @Override
    public void onStopUsing(ItemStack stack, LivingEntity entity, int count)
    {
        if (!(entity instanceof ServerPlayer caster) || !(entity.level() instanceof ServerLevel server))
            return;
        Spell spell = selectedSpell(stack);
        if (spell != null && spell.isChanneled())
        {
            spell.channelStop(server, caster);
            SpellCooldowns.start(caster, spell);
        }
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

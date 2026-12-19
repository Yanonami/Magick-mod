package com.yanonami.magick.item;

import com.yanonami.magick.entity.PatronEntity;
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
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Adaga Sacrificial: a única forma de trocar de patrono. Clique com o direito no seu patrono (duas
 * vezes, para confirmar) e ele é sacrificado; o jogador fica livre para ter outro. Se o patrono
 * estiver caído, use a adaga no ar para libertar o espírito dele. Cada sacrifício dobra a
 * dificuldade de reaver um patrono daquele elemento (e acumula).
 */
public class SacrificialDaggerItem extends SwordItem
{
    private static final long CONFIRM_TICKS = 100;
    private static final Map<UUID, Long> CONFIRM = new HashMap<>();

    public SacrificialDaggerItem(Properties properties)
    {
        super(Tiers.IRON, 2, -1.6f, properties);
    }

    /** Primeiro clique só avisa; o segundo, em até 5 segundos, confirma. */
    private static boolean confirmed(ServerPlayer player, SpellElement element)
    {
        long now = player.level().getGameTime();
        Long until = CONFIRM.get(player.getUUID());
        if (until != null && now <= until)
        {
            CONFIRM.remove(player.getUUID());
            return true;
        }
        CONFIRM.put(player.getUUID(), now + CONFIRM_TICKS);
        int next = 1 << Math.min(20, PatronData.sacrifices(player, element) + 1);
        player.displayClientMessage(Component.translatable("message.magick.dagger.confirm", next).withStyle(ChatFormatting.RED), true);
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1f, 0.5f);
        return false;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand)
    {
        if (!(target instanceof PatronEntity patron) || !patron.isBonded() || !player.getUUID().equals(patron.ownerId()))
            return InteractionResult.PASS;
        if (!(player instanceof ServerPlayer sp))
            return InteractionResult.SUCCESS;
        if (patron.isSacrificing() || !confirmed(sp, patron.element()))
            return InteractionResult.CONSUME;
        if (patron.startSacrifice(sp))
        {
            sp.swing(hand, true);
            sp.displayClientMessage(Component.translatable("message.magick.dagger.started", patron.getDisplayName()), true);
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        if (!(player instanceof ServerPlayer sp))
            return InteractionResultHolder.pass(stack);
        SpellElement element = PatronData.element(sp);
        switch (PatronData.state(sp))
        {
            case NONE -> sp.displayClientMessage(Component.translatable("message.magick.dagger.no_patron"), true);
            case STORED -> sp.displayClientMessage(Component.translatable("message.magick.dagger.summon_first"), true);
            case ACTIVE -> sp.displayClientMessage(Component.translatable("message.magick.dagger.hint"), true);
            case DEAD ->
            {
                // O patrono caído: liberta o espírito dele.
                if (element == null || !confirmed(sp, element))
                    return InteractionResultHolder.consume(stack);
                ((ServerLevel) level).sendParticles(SpellFx.mote(element, 1.6f), sp.getX(), sp.getY() + 1.2, sp.getZ(), 50, 0.5, 0.8, 0.5, 0.1);
                level.playSound(null, sp.getX(), sp.getY(), sp.getZ(), SoundEvents.SOUL_ESCAPE, SoundSource.PLAYERS, 2f, 0.7f);
                sp.swing(hand, true);
                PatronData.sacrifice(sp, element);
                sp.sendSystemMessage(Component.translatable("message.magick.dagger.released", element.displayName(),
                        1 << Math.min(20, PatronData.sacrifices(sp, element))));
            }
        }
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.magick.sacrificial_dagger").withStyle(ChatFormatting.GRAY));
    }
}

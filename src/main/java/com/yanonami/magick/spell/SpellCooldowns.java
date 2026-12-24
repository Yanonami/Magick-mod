package com.yanonami.magick.spell;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.registry.ModItems;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Recarga separada para cada magia: enquanto uma recarrega, as outras páginas do livro podem ser
 * usadas. O tempo de cada magia fica aqui, no servidor.
 *
 * Para o jogador ver a recarga, usamos a recarga normal de item do Minecraft no livro (o "relógio"
 * cinza sobre o ícone), mas sempre com o tempo da página selecionada: ao trocar de página ou de
 * livro, o relógio do livro é trocado pelo da nova magia.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class SpellCooldowns
{
    /** Marca "livro sem magia na página selecionada". */
    private static final Object NONE = new Object();

    /** Jogador → magia → tick do servidor em que a recarga acaba. */
    private static final Map<UUID, Map<Spell, Integer>> ENDS = new HashMap<>();
    /** Jogador → magia cuja recarga o relógio do livro está mostrando agora. */
    private static final Map<UUID, Object> SHOWN = new HashMap<>();

    private SpellCooldowns() {}

    /** Ticks que faltam para a magia poder ser lançada de novo (0 = pronta). */
    public static int remaining(ServerPlayer player, Spell spell)
    {
        Map<Spell, Integer> ends = ENDS.get(player.getUUID());
        Integer end = ends == null ? null : ends.get(spell);
        return end == null ? 0 : Math.max(0, end - player.server.getTickCount());
    }

    /** Zera a recarga de todas as magias do jogador (item de teste). */
    public static void clear(ServerPlayer player)
    {
        ENDS.remove(player.getUUID());
        player.getCooldowns().removeCooldown(book());
    }

    /** Começa a recarga da magia (depois de lançar, ou de soltar o botão nas contínuas). */
    public static void start(ServerPlayer player, Spell spell)
    {
        int ticks = com.yanonami.magick.skill.Skills.cooldown(player, spell);
        if (ticks <= 0)
            return;
        ENDS.computeIfAbsent(player.getUUID(), k -> new HashMap<>()).put(spell, player.server.getTickCount() + ticks);
        if (SHOWN.get(player.getUUID()) == spell)
            player.getCooldowns().addCooldown(book(), ticks);
    }

    private static Item book()
    {
        return ModItems.SPELLBOOK.get();
    }

    /** A página selecionada do livro na mão (a principal primeiro); null se não houver livro. */
    private static Object heldSelection(ServerPlayer player)
    {
        for (InteractionHand hand : InteractionHand.values())
        {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.getItem() instanceof SpellbookItem)
            {
                Spell spell = SpellbookItem.selectedSpell(stack);
                return spell == null ? NONE : spell;
            }
        }
        return null;
    }

    /** A cada tick: se o jogador passou a segurar outra magia, o relógio do livro passa a mostrar a dela. */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player))
            return;
        Object selected = heldSelection(player);
        if (selected == null || SHOWN.get(player.getUUID()) == selected)
            return;
        SHOWN.put(player.getUUID(), selected);
        player.getCooldowns().removeCooldown(book());
        if (selected instanceof Spell spell)
        {
            int left = remaining(player, spell);
            if (left > 0)
                player.getCooldowns().addCooldown(book(), left);
        }
    }

    /** Ao renascer o jogador é um objeto novo, sem o relógio do livro: mostra de novo. */
    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event)
    {
        SHOWN.remove(event.getEntity().getUUID());
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event)
    {
        SHOWN.remove(event.getEntity().getUUID());
        ENDS.remove(event.getEntity().getUUID());
    }
}

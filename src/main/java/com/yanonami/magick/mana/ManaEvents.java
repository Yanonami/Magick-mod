package com.yanonami.magick.mana;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.yanonami.magick.Magick;
import com.yanonami.magick.network.ManaSyncPacket;
import com.yanonami.magick.network.ModNetwork;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ManaEvents
{
    private ManaEvents() {}

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event)
    {
        if (event.getObject() instanceof Player)
        {
            ManaCapability.Provider provider = new ManaCapability.Provider();
            event.addCapability(ManaCapability.ID, provider);
            event.addListener(provider::invalidate);
        }
    }

    /** Ao trocar de dimensão a mana é mantida; ao morrer o jogador volta com a mana cheia. */
    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event)
    {
        if (event.isWasDeath())
            return;
        Player original = event.getOriginal();
        original.reviveCaps();
        ManaCapability.get(original).ifPresent(old ->
                ManaCapability.get(event.getEntity()).ifPresent(fresh -> fresh.copyFrom(old)));
        original.invalidateCaps();
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player))
            return;
        ManaCapability.get(player).ifPresent(mana -> {
            mana.tickRegen();
            if (mana.isDirty())
            {
                sync(player, mana);
                mana.clearDirty();
            }
        });
    }

    // Nesses momentos o cliente precisa receber o valor de novo; o próximo tick envia.
    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event)
    {
        markDirty(event.getEntity());
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event)
    {
        markDirty(event.getEntity());
    }

    @SubscribeEvent
    public static void onChangeDimension(PlayerEvent.PlayerChangedDimensionEvent event)
    {
        markDirty(event.getEntity());
    }

    private static void markDirty(Player player)
    {
        ManaCapability.get(player).ifPresent(PlayerMana::markDirty);
    }

    private static void sync(ServerPlayer player, PlayerMana mana)
    {
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player),
                new ManaSyncPacket(mana.getMana(), mana.getMaxMana()));
    }

    /** /mana, /mana set <valor>, /mana add <valor> — para testar (requer permissão de operador). */
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event)
    {
        event.getDispatcher().register(Commands.literal("mana")
                .requires(source -> source.hasPermission(2))
                .executes(ManaEvents::showMana)
                .then(Commands.literal("set")
                        .then(Commands.argument("valor", IntegerArgumentType.integer(0, PlayerMana.MAX_MANA))
                                .executes(ctx -> changeMana(ctx, true))))
                .then(Commands.literal("add")
                        .then(Commands.argument("valor", IntegerArgumentType.integer(-PlayerMana.MAX_MANA, PlayerMana.MAX_MANA))
                                .executes(ctx -> changeMana(ctx, false)))));
    }

    private static int showMana(CommandContext<CommandSourceStack> ctx) throws com.mojang.brigadier.exceptions.CommandSyntaxException
    {
        ServerPlayer player = ctx.getSource().getPlayerOrException();
        ManaCapability.get(player).ifPresent(mana -> ctx.getSource().sendSuccess(
                () -> Component.literal("Mana: " + mana.getMana() + "/" + mana.getMaxMana()), false));
        return 1;
    }

    private static int changeMana(CommandContext<CommandSourceStack> ctx, boolean set) throws com.mojang.brigadier.exceptions.CommandSyntaxException
    {
        int value = IntegerArgumentType.getInteger(ctx, "valor");
        ServerPlayer player = ctx.getSource().getPlayerOrException();
        ManaCapability.get(player).ifPresent(mana -> {
            if (set)
                mana.setMana(value);
            else
                mana.addMana(value);
        });
        return showMana(ctx);
    }
}

package com.yanonami.magick.arcana;

import com.yanonami.magick.Magick;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Sorteio da Arcana na primeira entrada, o preço do acordo na vida, a viagem pelo espelho e o mundo interior intocável. */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class ArcanaEvents
{
    private ArcanaEvents() {}

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event)
    {
        if (event.getEntity() instanceof ServerPlayer player)
        {
            ArcanaData.rollIfNeeded(player);
            ArcanaPacts.applyHealth(player);
        }
    }

    /** /arcana set <id> | reset: troca a Arcana (refaz o corredor e mostra a roleta de novo), para testar (operador). */
    @SubscribeEvent
    public static void onCommands(net.minecraftforge.event.RegisterCommandsEvent event)
    {
        var set = net.minecraft.commands.Commands.literal("set");
        for (Arcana a : Arcana.values())
            set.then(net.minecraft.commands.Commands.literal(a.id).executes(ctx -> change(ctx.getSource().getPlayerOrException(), a)));
        event.getDispatcher().register(net.minecraft.commands.Commands.literal("arcana")
                .requires(src -> src.hasPermission(2))
                .then(set)
                .then(net.minecraft.commands.Commands.literal("reset").executes(ctx -> change(ctx.getSource().getPlayerOrException(), null))));
    }

    private static int change(ServerPlayer player, @org.jetbrains.annotations.Nullable Arcana arcana)
    {
        ArcanaData.setPact(player, false);
        ArcanaPacts.applyHealth(player);
        ArcanaData.setBuilt(player, 0);
        if (arcana == null)
        {
            player.getPersistentData().getCompound(net.minecraft.world.entity.player.Player.PERSISTED_NBT_TAG).getCompound("magick_arcana").remove("arcana");
            ArcanaData.rollIfNeeded(player);
        }
        else
        {
            ArcanaData.set(player, arcana);
            ArcanaData.sync(player, true);
        }
        return 1;
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event)
    {
        if (event.getEntity() instanceof ServerPlayer player)
        {
            ArcanaPacts.applyHealth(player);
            ArcanaData.sync(player, false);
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase == TickEvent.Phase.END)
            MirrorTravel.tick(event.getServer());
    }

    /** Ninguém se machuca atravessando o espelho. */
    @SubscribeEvent
    public static void onAttack(LivingAttackEvent event)
    {
        if (event.getEntity() instanceof ServerPlayer player && MirrorTravel.traveling(player))
            event.setCanceled(true);
    }

    /** O mundo interior não pode ser quebrado (só no criativo). */
    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event)
    {
        if (event.getPlayer() != null && !event.getPlayer().isCreative() && event.getLevel() instanceof net.minecraft.world.level.Level level
                && level.dimension() == InnerSeal.LEVEL)
            event.setCanceled(true);
    }
}

package com.yanonami.magick.arcana;

import com.yanonami.magick.advancement.ModTriggers;
import com.yanonami.magick.armor.Metal;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * O acordo com o demônio: a oferenda (essências e lingotes do elemento e um Totem da Imortalidade), o
 * preço para sempre (dois corações de vida máxima) e a magia proibida que ele entrega.
 */
public final class ArcanaPacts
{
    public static final int ESSENCES = 4, INGOTS = 8;
    /** Vida máxima perdida para sempre (em pontos: 4 = dois corações). */
    public static final double HEALTH_COST = 4;
    private static final UUID PACT_HEALTH = UUID.fromString("6f1b7c1e-3a52-4d6e-9a1f-2c0b7d5e8a41");

    private ArcanaPacts() {}

    /** A página proibida desta Arcana (nula enquanto o demônio dela ainda não existe). */
    public static @Nullable Item page(Arcana arcana)
    {
        return switch (arcana)
        {
            case EMBERBLOOD -> ModItems.VULKHAR_HAND_PAGE.get();
            case ABYSSAL -> ModItems.NHALGOR_MAW_PAGE.get();
            case STONEBORN -> ModItems.GORRUMAK_EYE_PAGE.get();
            case THUNDERBLOOD -> ModItems.ZHAERAK_HUNT_PAGE.get();
            case WINTERSOUL -> ModItems.HRIMVALD_ANTLERS_PAGE.get();
            case VOIDHEIR -> ModItems.OUBLIATH_EYE_PAGE.get();
            case CRIMSON -> ModItems.MORVESSA_CHAINS_PAGE.get();
            case ROOTKIN -> ModItems.SYLMORROW_MAIDEN_PAGE.get();
            case SUNBLOOD -> ModItems.AURAEL_TEARS_PAGE.get();
            case WINDBORN -> ModItems.KAWTHRUUN_FLOCK_PAGE.get();
            default -> null;
        };
    }

    public static List<ItemStack> offering(Arcana arcana)
    {
        return List.of(new ItemStack(ModItems.essence(arcana.element), ESSENCES),
                new ItemStack(ModMetals.INGOTS.get(Metal.of(arcana.element)).get(), INGOTS),
                new ItemStack(Items.TOTEM_OF_UNDYING));
    }

    public static int count(Player player, Item item)
    {
        int n = 0;
        for (ItemStack s : player.getInventory().items)
            if (s.is(item))
                n += s.getCount();
        for (ItemStack s : player.getInventory().offhand)
            if (s.is(item))
                n += s.getCount();
        return n;
    }

    public static boolean canPay(Player player, Arcana arcana)
    {
        if (player.isCreative())
            return true;
        for (ItemStack need : offering(arcana))
            if (count(player, need.getItem()) < need.getCount())
                return false;
        return true;
    }

    private static void take(Player player, Item item, int amount)
    {
        for (List<ItemStack> list : List.of(player.getInventory().items, player.getInventory().offhand))
            for (ItemStack s : list)
                if (amount > 0 && s.is(item))
                {
                    int t = Math.min(amount, s.getCount());
                    s.shrink(t);
                    amount -= t;
                }
    }

    /** Fecha o acordo (o jogador já foi conferido perto do selo). */
    public static void makePact(ServerPlayer player)
    {
        Arcana arcana = ArcanaData.get(player);
        if (arcana == null || ArcanaData.hasPact(player) || page(arcana) == null)
            return;
        if (!canPay(player, arcana))
        {
            player.displayClientMessage(Component.translatable("message.magick.pact_missing").withStyle(ChatFormatting.RED), true);
            return;
        }
        if (!player.isCreative())
            for (ItemStack need : offering(arcana))
                take(player, need.getItem(), need.getCount());
        ArcanaData.setPact(player, true);
        applyHealth(player);
        givePage(player, arcana);
        ArcanaData.sync(player, false);
        ModTriggers.PACT.trigger(player, arcana.element, null, 0);
        ServerLevel level = player.serverLevel();
        level.playSound(null, player.blockPosition(), SoundEvents.WITHER_SPAWN, SoundSource.PLAYERS, 0.8f, 0.6f);
        level.sendParticles(SpellFx.shockwave(arcana.element, true, 5f), player.getX(), player.getY() + 0.1, player.getZ(), 1, 0, 0, 0, 0);
        level.sendParticles(SpellFx.mote(arcana.element, 1.4f), player.getX(), player.getY() + 1, player.getZ(), 60, 0.6, 1, 0.6, 0.08);
        for (com.yanonami.magick.entity.ArcanaDemonEntity demon : level.getEntitiesOfClass(com.yanonami.magick.entity.ArcanaDemonEntity.class,
                player.getBoundingBox().inflate(48)))
            demon.roar();
        player.displayClientMessage(Component.translatable("message.magick.pact_sealed", arcana.demonName()).withStyle(ChatFormatting.DARK_RED), false);
    }

    /** Devolve a página proibida a quem já fez o acordo e a perdeu. */
    public static void givePage(ServerPlayer player, Arcana arcana)
    {
        Item page = page(arcana);
        if (page == null || count(player, page) > 0)
            return;
        ItemStack stack = new ItemStack(page);
        if (!player.getInventory().add(stack))
            player.drop(stack, false);
    }

    /** O preço do acordo na vida máxima (o jogo perde modificadores ao renascer: reaplicado ao entrar e ao renascer). */
    public static void applyHealth(ServerPlayer player)
    {
        AttributeInstance health = player.getAttribute(Attributes.MAX_HEALTH);
        if (health == null)
            return;
        boolean has = health.getModifier(PACT_HEALTH) != null;
        if (ArcanaData.hasPact(player) && !has)
            health.addPermanentModifier(new AttributeModifier(PACT_HEALTH, "Magick pact", -HEALTH_COST, AttributeModifier.Operation.ADDITION));
        else if (!ArcanaData.hasPact(player) && has)
            health.removeModifier(PACT_HEALTH);
        if (player.getHealth() > player.getMaxHealth())
            player.setHealth(player.getMaxHealth());
    }
}

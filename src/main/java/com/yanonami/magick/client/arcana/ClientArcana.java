package com.yanonami.magick.client.arcana;

import com.yanonami.magick.Magick;
import com.yanonami.magick.arcana.Arcana;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Lado do cliente da Arcana: qual é, se o acordo foi feito, a roleta do sorteio (aberta assim que o
 * jogo termina de carregar o mundo) e o selo da Arcana em cima do inventário.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class ClientArcana
{
    private static @Nullable Arcana arcana;
    private static boolean pact, pendingReveal;

    private ClientArcana() {}

    public static void set(int index, boolean hasPact, boolean reveal)
    {
        arcana = Arcana.byOrdinal(index);
        pact = hasPact;
        if (reveal && arcana != null)
            pendingReveal = true;
    }

    public static @Nullable Arcana arcana()
    {
        return arcana;
    }

    public static boolean pact()
    {
        return pact;
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null)
        {
            arcana = null;
            pendingReveal = false;
            return;
        }
        if (pendingReveal && mc.screen == null && mc.level != null && arcana != null)
        {
            pendingReveal = false;
            mc.setScreen(new ArcanaRevealScreen(arcana));
        }
        MirrorFx.tick();
    }

    /** Selo da Arcana em cima da janela do inventário (passar o mouse mostra a linhagem). */
    @SubscribeEvent
    public static void onInventoryRender(ScreenEvent.Render.Post event)
    {
        if (!(event.getScreen() instanceof InventoryScreen inv) || arcana == null)
            return;
        GuiGraphics g = event.getGuiGraphics();
        Minecraft mc = Minecraft.getInstance();
        Component name = Component.translatable("gui.magick.arcana.badge", arcana.displayName());
        int w = mc.font.width(name) + 22, x = inv.getGuiLeft() + (inv.getXSize() - w) / 2, y = inv.getGuiTop() - 17;
        int color = arcana.element.glowColor();
        g.fill(x, y, x + w, y + 14, 0xD0100A0C);
        g.fill(x, y, x + w, y + 1, 0xFF000000 | color);
        g.fill(x, y + 13, x + w, y + 14, 0xFF000000 | color);
        g.renderItem(new net.minecraft.world.item.ItemStack(com.yanonami.magick.registry.ModItems.essence(arcana.element)), x + 1, y - 1);
        g.pose().pushPose();
        g.drawString(mc.font, name, x + 19, y + 3, 0xFFFFFF, true);
        g.pose().popPose();
        if (pact)
            g.fill(x + w - 4, y + 5, x + w - 2, y + 9, 0xFFB01010);
        int mx = event.getMouseX(), my = event.getMouseY();
        if (mx >= x && mx < x + w && my >= y && my < y + 14)
        {
            List<Component> lines = new java.util.ArrayList<>();
            lines.add(arcana.displayName());
            lines.add(Component.translatable("gui.magick.arcana.element", arcana.element.displayName()).withStyle(net.minecraft.ChatFormatting.GRAY));
            lines.add(Component.translatable("gui.magick.arcana.bonus", Math.round((com.yanonami.magick.arcana.ArcanaData.BLOOD_BONUS
                    + (pact ? com.yanonami.magick.arcana.ArcanaData.PACT_BONUS : 0)) * 100)).withStyle(net.minecraft.ChatFormatting.GRAY));
            lines.add(pact ? Component.translatable("gui.magick.arcana.pact_yes", arcana.demonName()).withStyle(net.minecraft.ChatFormatting.DARK_RED)
                    : Component.translatable("gui.magick.arcana.pact_no").withStyle(net.minecraft.ChatFormatting.DARK_GRAY));
            g.renderComponentTooltip(mc.font, lines, mx, my);
        }
    }
}

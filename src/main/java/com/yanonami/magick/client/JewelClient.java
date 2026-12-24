package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.OpenJewelsPacket;
import com.yanonami.magick.registry.ModItems;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** O botão das joias no inventário, logo abaixo do botão do patrono: abre a tela das joias (pelo servidor). */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class JewelClient
{
    private JewelClient() {}

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event)
    {
        if (event.getScreen() instanceof InventoryScreen inventory)
            event.addListener(new JewelButton(inventory));
    }

    private static class JewelButton extends AbstractButton
    {
        private final InventoryScreen screen;

        JewelButton(InventoryScreen screen)
        {
            super(screen.getGuiLeft() + 77, screen.getGuiTop() + 8, 18, 18, Component.empty());
            this.screen = screen;
        }

        @Override
        public void onPress()
        {
            ModNetwork.CHANNEL.sendToServer(new OpenJewelsPacket());
        }

        @Override
        protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick)
        {
            setX(screen.getGuiLeft() + 77);
            setY(screen.getGuiTop() + 8);
            int x = getX(), y = getY();
            g.fill(x, y, x + 18, y + 18, isHoveredOrFocused() ? 0xFFFFFFFF : 0xFFC8A860);
            g.fill(x + 1, y + 1, x + 17, y + 17, 0xFF3C2E46);
            g.renderItem(ModItems.jewel(com.yanonami.magick.jewel.JewelKind.RING, com.yanonami.magick.spell.SpellElement.LIGHT).getDefaultInstance(), x + 1, y + 1);
            setTooltip(Tooltip.create(Component.translatable("gui.magick.jewels")));
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output)
        {
            defaultButtonNarrationText(output);
        }
    }
}

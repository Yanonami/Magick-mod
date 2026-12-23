package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

/** Lado do cliente dos patronos: o estado do patrono do jogador, o botão do inventário e o minijogo. */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class PatronClient
{
    private static PatronData.State state = PatronData.State.NONE;
    private static @Nullable SpellElement element;
    private static int fur = -1, mane = -1;
    private static int[] sacrifices = new int[0];

    private PatronClient() {}

    public static void set(int stateIndex, int elementIndex, int furColor, int maneColor, int[] sacrificeCounts)
    {
        sacrifices = sacrificeCounts;
        fur = furColor;
        mane = maneColor;
        PatronData.State[] states = PatronData.State.values();
        state = stateIndex >= 0 && stateIndex < states.length ? states[stateIndex] : PatronData.State.NONE;
        SpellElement[] elements = SpellElement.values();
        element = elementIndex >= 0 && elementIndex < elements.length ? elements[elementIndex] : null;
    }

    public static PatronData.State state()
    {
        return state;
    }

    public static @Nullable SpellElement element()
    {
        return element;
    }

    /** Quantos patronos deste elemento o jogador já sacrificou. */
    public static int sacrifices(SpellElement e)
    {
        return e.ordinal() < sacrifices.length ? sacrifices[e.ordinal()] : 0;
    }

    public static int furColor()
    {
        return fur;
    }

    public static int maneColor()
    {
        return mane;
    }

    /** Clique com o direito num patrono caído: abre o minijogo dos selos (se ainda não tiver patrono). */
    public static void tryOpenConquest(PatronEntity patron)
    {
        if (state != PatronData.State.NONE || patron.attemptsLeft() <= 0)
            return;
        // Quem tem Quorvath não pode ter patrono: o dono é visto pelo bichinho dele, que anda sempre junto.
        var me = Minecraft.getInstance().player;
        if (me == null || !me.level().getEntitiesOfClass(com.yanonami.magick.devourer.QuorvathEntity.class, me.getBoundingBox().inflate(64), q -> q.owner() == me).isEmpty())
            return;
        Minecraft.getInstance().setScreen(new ConquestScreen(patron));
    }

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event)
    {
        if (event.getScreen() instanceof InventoryScreen inventory && state != PatronData.State.NONE && element != null)
            event.addListener(new PatronButton(inventory));
    }

    /** Botão do patrono no inventário, entre o boneco do jogador e a grade de criação: abre a tela do patrono. */
    private static class PatronButton extends AbstractButton
    {
        private final InventoryScreen screen;

        PatronButton(InventoryScreen screen)
        {
            super(screen.getGuiLeft() + 77, screen.getGuiTop() + 26, 18, 18, Component.empty());
            this.screen = screen;
        }

        @Override
        public void onPress()
        {
            Minecraft.getInstance().setScreen(new PatronScreen(screen));
        }

        @Override
        protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick)
        {
            // Acompanha o inventário quando o livro de receitas abre ou fecha.
            setX(screen.getGuiLeft() + 77);
            setY(screen.getGuiTop() + 26);
            int x = getX(), y = getY();
            int border = state == PatronData.State.ACTIVE ? 0xFFFF9A2A : state == PatronData.State.DEAD ? 0xFF8A1A1A : 0xFF555555;
            if (isHoveredOrFocused())
                border = 0xFFFFFFFF;
            g.fill(x, y, x + 18, y + 18, border);
            g.fill(x + 1, y + 1, x + 17, y + 17, 0xFF8B8B8B);
            g.fill(x + 1, y + 1, x + 16, y + 16, 0xFF373737);
            g.fill(x + 2, y + 2, x + 16, y + 16, 0xFF6F5A48);
            Item icon = element == null ? null : Patrons.fragment(element);
            if (icon != null)
                g.renderItem(new ItemStack(icon), x + 1, y + 1);
            if (state == PatronData.State.STORED)
                g.fill(x + 1, y + 1, x + 17, y + 17, 0x99000000);
            else if (state == PatronData.State.DEAD)
                g.fill(x + 1, y + 1, x + 17, y + 17, 0x88AA0000);
            setTooltip(Tooltip.create(Component.translatable("gui.magick.patron.button")));
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output)
        {
            defaultButtonNarrationText(output);
        }
    }
}

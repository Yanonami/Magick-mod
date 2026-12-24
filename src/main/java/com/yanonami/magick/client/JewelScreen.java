package com.yanonami.magick.client;

import com.yanonami.magick.jewel.JewelData;
import com.yanonami.magick.jewel.JewelKind;
import com.yanonami.magick.menu.JewelMenu;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * A tela das joias: um estojo de veludo com o jogador no meio, sobre um círculo de runas, e as cinco joias em volta
 * (anéis em cima, colar no alto, braceletes embaixo). Espaço vazio mostra a joia do tipo apagada; o nome vem no mouse.
 */
public class JewelScreen extends AbstractContainerScreen<JewelMenu>
{
    private static final int EDGE = 0xFFC8A860, EDGE_DARK = 0xFF6A5028, TOP = 0xFF3E2C52, BOTTOM = 0xFF1C1426,
            SLOT = 0xFF120C18, INK = 0xFFB8A0C8;
    /** A joia apagada de cada espaço (só desenho). */
    private static final SpellElement[] GHOST = {SpellElement.LIGHT, SpellElement.LIGHT, SpellElement.DEATH, SpellElement.WATER, SpellElement.WATER};

    public JewelScreen(JewelMenu menu, Inventory inventory, Component title)
    {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = JewelMenu.INVENTORY_Y + 82;
        inventoryLabelY = JewelMenu.INVENTORY_Y - 11;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY)
    {
        int x = leftPos, y = topPos, w = imageWidth, h = imageHeight, panelB = y + JewelMenu.INVENTORY_Y - 14;
        // Moldura dupla de ouro e fundo.
        g.fill(x, y, x + w, y + h, EDGE_DARK);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, EDGE);
        g.fill(x + 3, y + 3, x + w - 3, y + h - 3, EDGE_DARK);
        g.fillGradient(x + 4, y + 4, x + w - 4, y + h - 4, TOP, BOTTOM);
        // O estojo de cima, mais claro, com estrelinhas.
        g.fillGradient(x + 8, y + 5, x + w - 8, panelB, 0xFF4E3868, 0xFF2A1E3A);
        for (int i = 0; i < 26; i++)
        {
            int sx = x + 10 + Math.floorMod(i * 47, w - 20), sy = y + 7 + Math.floorMod(i * 29, panelB - y - 10);
            g.fill(sx, sy, sx + 1, sy + 1, i % 3 == 0 ? 0xFFE8D8FF : 0xFF7A6496);
        }
        g.fill(x + 8, panelB, x + w - 8, panelB + 1, EDGE);
        // Cantos enfeitados.
        for (int[] c : new int[][] {{x + 4, y + 4}, {x + w - 9, y + 4}, {x + 4, y + h - 9}, {x + w - 9, y + h - 9}})
        {
            g.fill(c[0] + 2, c[1], c[0] + 3, c[1] + 5, EDGE);
            g.fill(c[0], c[1] + 2, c[0] + 5, c[1] + 3, EDGE);
        }
        // Círculo de runas atrás do jogador, girando devagar.
        int cx = x + w / 2, cy = y + 56;
        float spin = (minecraft.player.tickCount + partialTick) * 0.02f;
        for (int i = 0; i < 48; i++)
        {
            float a = spin + i * Mth.TWO_PI / 48;
            int px = cx + Math.round(Mth.cos(a) * 34), py = cy + Math.round(Mth.sin(a) * 34);
            g.fill(px, py, px + (i % 4 == 0 ? 2 : 1), py + (i % 4 == 0 ? 2 : 1), i % 4 == 0 ? 0xFFE8C870 : 0xFF8A6AB0);
            float b = -spin * 1.6f + i * Mth.TWO_PI / 48;
            if (i % 2 == 0)
                g.fill(cx + Math.round(Mth.cos(b) * 24), cy + Math.round(Mth.sin(b) * 24), cx + Math.round(Mth.cos(b) * 24) + 1, cy + Math.round(Mth.sin(b) * 24) + 1, 0xFF6A4E8E);
        }
        // Os cordões das joias até o jogador.
        int[][] p = JewelMenu.POS;
        for (int i = 0; i < JewelData.SLOTS; i++)
            line(g, x + p[i][0] + 8, y + p[i][1] + 8, cx, cy - (i == 2 ? 26 : i < 2 ? 18 : -4));
        InventoryScreen.renderEntityInInventoryFollowsMouse(g, cx, cy + 34, 30, cx - mouseX, cy - 10 - mouseY, minecraft.player);
        // Os espaços: moldura de ouro com cantos, e a joia apagada se estiver vazio.
        for (int i = 0; i < JewelData.SLOTS; i++)
        {
            Slot s = menu.slots.get(i);
            int sx = x + s.x - 1, sy = y + s.y - 1;
            g.fill(sx - 2, sy - 2, sx + 20, sy + 20, EDGE_DARK);
            g.fill(sx - 1, sy - 1, sx + 19, sy + 19, EDGE);
            g.fill(sx, sy, sx + 18, sy + 18, SLOT);
            g.fill(sx - 3, sy - 3, sx, sy, EDGE);
            g.fill(sx + 18, sy + 18, sx + 21, sy + 21, EDGE);
            if (!s.hasItem())
            {
                g.renderItem(ModItems.jewel(JewelKind.ofSlot(i), GHOST[i]).getDefaultInstance(), sx + 1, sy + 1);
                g.fill(sx, sy, sx + 18, sy + 18, 0xB8120C18);
            }
        }
        for (int i = JewelData.SLOTS; i < menu.slots.size(); i++)
        {
            Slot s = menu.slots.get(i);
            g.fill(x + s.x - 1, y + s.y - 1, x + s.x + 17, y + s.y + 17, 0xFF140E1A);
        }
    }

    private static void line(GuiGraphics g, int x0, int y0, int x1, int y1)
    {
        int steps = Math.max(Math.abs(x1 - x0), Math.abs(y1 - y0));
        for (int i = 0; i <= steps; i += 2)
        {
            int px = x0 + (x1 - x0) * i / Math.max(1, steps), py = y0 + (y1 - y0) * i / Math.max(1, steps);
            g.fill(px, py, px + 1, py + 1, 0xFF8A7040);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY)
    {
        g.drawString(font, title, imageWidth / 2 - font.width(title) / 2, -10, 0xFFFFFFFF, true);
        g.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, INK, false);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick)
    {
        renderBackground(g);
        super.render(g, mouseX, mouseY, partialTick);
        renderTooltip(g, mouseX, mouseY);
        // Espaço vazio: o nome do tipo de joia no mouse.
        if (hoveredSlot != null && !hoveredSlot.hasItem() && hoveredSlot.index < JewelData.SLOTS && menu.getCarried().isEmpty())
            g.renderTooltip(font, Component.translatable("jewel.magick.kind." + JewelKind.ofSlot(hoveredSlot.index).id), mouseX, mouseY);
    }
}

package com.yanonami.magick.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.menu.SpellbookMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Tela do livro: círculo mágico dourado com os 20 espaços de página em anel.
 * Espaços bloqueados mostram um cadeado; passar o mouse mostra o nível exigido,
 * e clicar no próximo da fila desbloqueia se o jogador tiver o nível.
 */
public class SpellbookScreen extends AbstractContainerScreen<SpellbookMenu>
{
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/gui/spellbook.png");
    /** Capas 18x18 na textura: espaço bloqueado e espaço que já dá para desbloquear. */
    private static final int LOCKED_U = 176;
    private static final int UNLOCKABLE_U = 194;
    private static final int COVER_V = 0;

    /** Botão "Confirmar", na linha do título do inventário, à direita. */
    private static final int CONFIRM_X = 112;
    private static final int CONFIRM_Y = 157;
    private static final int CONFIRM_WIDTH = 58;
    private static final int CONFIRM_HEIGHT = 12;
    /** Véu escuro avermelhado sobre páginas do inventário que o livro já tem. */
    private static final int ALREADY_IN_BOOK_TINT = 0xA0300808;

    private static final int GOLD = 0xE2C26A;
    private static final int DIM_GOLD = 0xB89A50;

    public SpellbookScreen(SpellbookMenu menu, Inventory inventory, Component title)
    {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 253;
        inventoryLabelY = SpellbookMenu.INVENTORY_Y - 11;
    }

    @Override
    protected void init()
    {
        super.init();
        // Confirmar e sair: as páginas já são gravadas no livro na hora; o botão só fecha a tela.
        addRenderableWidget(Button.builder(Component.translatable("gui.magick.confirm"), button -> onClose())
                .bounds(leftPos + CONFIRM_X, topPos + CONFIRM_Y, CONFIRM_WIDTH, CONFIRM_HEIGHT)
                .build());
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY)
    {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);

        RenderSystem.enableBlend();
        for (int i = 0; i < SpellbookData.SLOTS; i++)
        {
            if (!menu.isLocked(i))
                continue;
            Slot slot = menu.slots.get(i);
            int u = canUnlock(i) ? UNLOCKABLE_U : LOCKED_U;
            graphics.blit(TEXTURE, leftPos + slot.x - 1, topPos + slot.y - 1, u, COVER_V, 18, 18);
        }
        RenderSystem.disableBlend();
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY)
    {
        graphics.drawString(font, title, (imageWidth - font.width(title)) / 2, -11, GOLD, true);
        graphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, DIM_GOLD, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
    {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        markPagesAlreadyInBook(graphics);
        renderTooltip(graphics, mouseX, mouseY);

        if (hoveredSlot instanceof SpellbookMenu.PageSlot page && page.isLocked())
            graphics.renderComponentTooltip(font, lockedTooltip(page.getContainerSlot()), mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button)
    {
        if (hoveredSlot instanceof SpellbookMenu.PageSlot page && page.isLocked())
        {
            int slot = page.getContainerSlot();
            if (button == 0 && canUnlock(slot) && minecraft != null && minecraft.gameMode != null)
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, slot);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    /** Escurece, no inventário, as páginas que o livro já tem (não dá para colocar repetida). */
    private void markPagesAlreadyInBook(GuiGraphics graphics)
    {
        graphics.pose().pushPose();
        graphics.pose().translate(0, 0, 300);
        for (int i = SpellbookData.SLOTS; i < menu.slots.size(); i++)
        {
            Slot slot = menu.slots.get(i);
            if (isAlreadyInBook(slot))
            {
                int x = leftPos + slot.x;
                int y = topPos + slot.y;
                graphics.fill(x, y, x + 16, y + 16, ALREADY_IN_BOOK_TINT);
            }
        }
        graphics.pose().popPose();
    }

    private boolean isAlreadyInBook(Slot slot)
    {
        ItemStack stack = slot.getItem();
        return !(slot instanceof SpellbookMenu.PageSlot) && stack.getItem() instanceof SpellPageItem
                && menu.hasPage(stack.getItem(), -1);
    }

    @Override
    protected List<Component> getTooltipFromContainerItem(ItemStack stack)
    {
        List<Component> lines = super.getTooltipFromContainerItem(stack);
        if (hoveredSlot != null && isAlreadyInBook(hoveredSlot))
            lines.add(Component.translatable("gui.magick.already_in_book").withStyle(ChatFormatting.RED));
        return lines;
    }

    /** É o próximo espaço da fila e o jogador tem o nível (ou está no criativo). */
    private boolean canUnlock(int slot)
    {
        Player player = minecraft == null ? null : minecraft.player;
        return player != null && slot == menu.getUnlocked()
                && (player.getAbilities().instabuild || player.experienceLevel >= SpellbookData.requiredLevel(slot));
    }

    private List<Component> lockedTooltip(int slot)
    {
        List<Component> lines = new ArrayList<>();
        Player player = minecraft.player;
        int required = SpellbookData.requiredLevel(slot);
        boolean hasLevel = player != null && (player.getAbilities().instabuild || player.experienceLevel >= required);

        lines.add(Component.translatable("gui.magick.locked").withStyle(ChatFormatting.RED));
        lines.add(Component.translatable("gui.magick.requires_level", required)
                .withStyle(hasLevel ? ChatFormatting.GREEN : ChatFormatting.GRAY));
        if (slot != menu.getUnlocked())
            lines.add(Component.translatable("gui.magick.unlock_previous").withStyle(ChatFormatting.DARK_GRAY));
        else if (hasLevel)
            lines.add(Component.translatable("gui.magick.click_to_unlock").withStyle(ChatFormatting.GOLD));
        return lines;
    }
}

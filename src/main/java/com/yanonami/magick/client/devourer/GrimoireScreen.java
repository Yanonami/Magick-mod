package com.yanonami.magick.client.devourer;

import com.yanonami.magick.client.ClientManaData;
import com.yanonami.magick.devourer.Servants;
import com.yanonami.magick.network.GrimoireSummonPacket;
import com.yanonami.magick.network.ModNetwork;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * O grimório de Quorvath aberto: os mortos escritos nele, oito por página, cada um com o modelo, o nome, o custo em
 * mana e a recarga (chefes). Clicar num deles pede ao servidor para chamá-lo.
 */
public class GrimoireScreen extends Screen
{
    private static final int W = 284, H = 200, COLS = 4, ROWS = 2, CELL_W = 64, CELL_H = 72, PER_PAGE = COLS * ROWS;
    private static final int BG = 0xF0100A12, FRAME = 0xFF7A0E22, CELL = 0xFF1C141E, CELL_HOVER = 0xFF3A1626, MANA = 0xFF7FB2FF;

    record Entry(ResourceLocation id, EntityType<?> type, @Nullable LivingEntity preview, int cost, long readyAt) {}

    private final int book;
    private final List<Entry> entries = new ArrayList<>();
    private int page, left, top;

    private GrimoireScreen(int book, List<ResourceLocation> kills, int[] wait)
    {
        super(Component.translatable("gui.magick.grimoire.title"));
        this.book = book;
        Minecraft mc = Minecraft.getInstance();
        long now = mc.level == null ? 0 : mc.level.getGameTime();
        for (int i = 0; i < kills.size(); i++)
        {
            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(kills.get(i));
            if (type == null)
                continue;
            LivingEntity preview = null;
            try
            {
                if (mc.level != null && type.create(mc.level) instanceof LivingEntity l)
                    preview = l;
            }
            catch (RuntimeException ignored)
            {
                // Algumas criaturas de outros mods não gostam de nascer fora do mundo: fica só o nome.
            }
            float health = preview == null ? 20 : preview.getMaxHealth();
            entries.add(new Entry(kills.get(i), type, preview, Servants.cost(type, health), now + (i < wait.length ? wait[i] : 0)));
        }
    }

    public static void open(int book, List<ResourceLocation> kills, int[] wait)
    {
        Minecraft.getInstance().setScreen(new GrimoireScreen(book, kills, wait));
    }

    private int pages()
    {
        return Math.max(1, (entries.size() + PER_PAGE - 1) / PER_PAGE);
    }

    @Override
    protected void init()
    {
        left = (width - W) / 2;
        top = (height - H) / 2;
        addRenderableWidget(Button.builder(Component.literal("<"), b -> page = Math.max(0, page - 1)).bounds(left + 8, top + H - 24, 20, 16).build());
        addRenderableWidget(Button.builder(Component.literal(">"), b -> page = Math.min(pages() - 1, page + 1)).bounds(left + W - 28, top + H - 24, 20, 16).build());
    }

    private int cellAt(double mx, double my)
    {
        for (int k = 0; k < PER_PAGE; k++)
        {
            int x = left + 10 + (k % COLS) * (CELL_W + 4), y = top + 26 + (k / COLS) * (CELL_H + 4);
            if (mx >= x && mx < x + CELL_W && my >= y && my < y + CELL_H && page * PER_PAGE + k < entries.size())
                return page * PER_PAGE + k;
        }
        return -1;
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float partial)
    {
        renderBackground(g);
        g.fill(left - 2, top - 2, left + W + 2, top + H + 2, FRAME);
        g.fill(left, top, left + W, top + H, BG);
        g.drawCenteredString(font, title.copy().withStyle(ChatFormatting.BOLD), left + W / 2, top + 8, 0xE8304A);
        long now = minecraft == null || minecraft.level == null ? 0 : minecraft.level.getGameTime();
        int hover = cellAt(mx, my);
        if (entries.isEmpty())
            g.drawWordWrap(font, Component.translatable("gui.magick.grimoire.empty"), left + 24, top + 80, W - 48, 0xB8A8C0);
        for (int k = 0; k < PER_PAGE; k++)
        {
            int i = page * PER_PAGE + k;
            if (i >= entries.size())
                break;
            Entry en = entries.get(i);
            int x = left + 10 + (k % COLS) * (CELL_W + 4), y = top + 26 + (k / COLS) * (CELL_H + 4);
            g.fill(x, y, x + CELL_W, y + CELL_H, i == hover ? CELL_HOVER : CELL);
            if (en.preview != null)
            {
                float size = Math.max(en.preview.getBbHeight(), en.preview.getBbWidth());
                int scale = (int) Math.max(5, Math.min(26, 40 / size));
                g.enableScissor(x + 1, y + 1, x + CELL_W - 1, y + CELL_H - 20);
                InventoryScreen.renderEntityInInventoryFollowsMouse(g, x + CELL_W / 2, y + CELL_H - 24, scale, x + CELL_W / 2f - mx, y + 20 - my, en.preview);
                g.disableScissor();
            }
            String name = font.plainSubstrByWidth(en.type.getDescription().getString(), CELL_W - 4);
            g.drawCenteredString(font, name, x + CELL_W / 2, y + CELL_H - 19, 0xE8E0EC);
            long wait = en.readyAt - now;
            if (wait > 0)
                g.drawCenteredString(font, Component.translatable("gui.magick.grimoire.wait", wait / 20 + 1), x + CELL_W / 2, y + CELL_H - 9, 0x8A7A90);
            else
                g.drawCenteredString(font, "\u2726 " + en.cost, x + CELL_W / 2, y + CELL_H - 9, ClientManaData.getMana() >= en.cost ? MANA : 0xFFB04050);
        }
        g.drawCenteredString(font, Component.translatable("gui.magick.grimoire.page", page + 1, pages()), left + W - 26, top + 8, 0x8A7A90);
        g.drawCenteredString(font, Component.translatable("gui.magick.grimoire.hint", Servants.MAX), left + W / 2, top + H - 20, 0x8A7A90);
        super.render(g, mx, my, partial);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button)
    {
        int i = cellAt(mx, my);
        if (button == 0 && i >= 0)
        {
            ModNetwork.CHANNEL.sendToServer(new GrimoireSummonPacket(book, entries.get(i).id()));
            if (minecraft != null && minecraft.player != null)
                minecraft.player.playSound(SoundEvents.BOOK_PAGE_TURN, 1f, 0.6f);
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }
}

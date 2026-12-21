package com.yanonami.magick.client.arcana;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.arcana.ArcanaPacts;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.PactPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * A conversa com o demônio pelo selo do portão: a fala dele aparece letra por letra, depois a oferenda
 * (o que o jogador tem e o que falta), o preço para sempre e a magia proibida. Aceitar pede confirmação.
 */
public class PactScreen extends Screen
{
    private final Arcana arcana;
    private final boolean bound;
    private int age;
    private boolean confirm;
    private Button accept;

    public PactScreen(Arcana arcana, boolean bound)
    {
        super(arcana.demonName());
        this.arcana = arcana;
        this.bound = bound;
    }

    public static void open(int arcanaIndex, boolean pact)
    {
        Arcana a = Arcana.byOrdinal(arcanaIndex);
        if (a != null)
            Minecraft.getInstance().setScreen(new PactScreen(a, pact));
    }

    private Component speech()
    {
        return Component.translatable("arcana.magick." + arcana.id + (bound ? ".bound" : ".greet"));
    }

    @Override
    protected void init()
    {
        int y = height - 32;
        if (bound)
        {
            addRenderableWidget(Button.builder(Component.translatable("gui.magick.pact.page"), b -> {
                ModNetwork.CHANNEL.sendToServer(new PactPacket(PactPacket.PAGE));
                onClose();
            }).bounds(width / 2 - 124, y, 120, 20).build());
        }
        else
        {
            accept = addRenderableWidget(Button.builder(Component.translatable("gui.magick.pact.accept"), b -> {
                if (!confirm)
                {
                    confirm = true;
                    b.setMessage(Component.translatable("gui.magick.pact.confirm").withStyle(ChatFormatting.RED));
                    minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.WARDEN_HEARTBEAT, 1f, 1f));
                    return;
                }
                ModNetwork.CHANNEL.sendToServer(new PactPacket(PactPacket.ACCEPT));
                onClose();
            }).bounds(width / 2 - 124, y, 120, 20).build());
            accept.active = minecraft.player != null && ArcanaPacts.canPay(minecraft.player, arcana);
        }
        addRenderableWidget(Button.builder(Component.translatable(bound ? "gui.magick.pact.leave" : "gui.magick.pact.refuse"), b -> onClose())
                .bounds(width / 2 + 4, y, 120, 20).build());
    }

    @Override
    public void tick()
    {
        age++;
        if (age == 1)
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMBIENT_CAVE.get(), 0.6f, 0.8f));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partial)
    {
        int color = arcana.element.glowColor() & 0xFFFFFF;
        g.fillGradient(0, 0, width, height, 0xE8060204, 0xF0100406);
        g.fillGradient(0, 0, width, 40, 0x60000000 | color, 0);
        int cx = width / 2, top = Math.max(16, height / 2 - 110);
        g.pose().pushPose();
        g.pose().translate(cx, top, 0);
        g.pose().scale(1.8f, 1.8f, 1f);
        g.drawCenteredString(font, title, 0, 0, 0xFFFFFF);
        g.pose().popPose();

        // A fala, letra por letra.
        String text = speech().getString();
        int shown = Math.min(text.length(), (int) ((age + partial) * 1.6f));
        int y = top + 26, wrap = Math.min(340, width - 40);
        for (FormattedCharSequence line : font.split(Component.literal(text.substring(0, shown)).withStyle(ChatFormatting.ITALIC), wrap))
        {
            g.drawCenteredString(font, line, cx, y, 0xE0D0C0);
            y += 11;
        }
        if (shown < text.length())
        {
            super.render(g, mouseX, mouseY, partial);
            return;
        }
        y += 10;
        if (!bound)
        {
            g.drawCenteredString(font, Component.translatable("gui.magick.pact.offering"), cx, y, 0xC0A080);
            y += 14;
            List<ItemStack> offering = ArcanaPacts.offering(arcana);
            int slot = 60, x0 = cx - offering.size() * slot / 2;
            for (int i = 0; i < offering.size(); i++)
            {
                ItemStack need = offering.get(i);
                int x = x0 + i * slot + slot / 2;
                g.renderItem(need, x - 8, y);
                Item item = need.getItem();
                int have = minecraft.player == null ? 0 : ArcanaPacts.count(minecraft.player, item);
                boolean ok = have >= need.getCount() || minecraft.player != null && minecraft.player.isCreative();
                g.drawCenteredString(font, Math.min(have, 999) + "/" + need.getCount(), x, y + 19, ok ? 0x70E070 : 0xE05050);
                if (mouseX >= x - 8 && mouseX < x + 8 && mouseY >= y && mouseY < y + 16)
                    g.renderTooltip(font, need, mouseX, mouseY);
            }
            y += 36;
            g.drawCenteredString(font, Component.translatable("gui.magick.pact.price", (int) (ArcanaPacts.HEALTH_COST / 2)).withStyle(ChatFormatting.DARK_RED), cx, y, 0xFFFFFF);
            y += 13;
        }
        Item page = ArcanaPacts.page(arcana);
        if (page != null)
        {
            g.drawCenteredString(font, Component.translatable("gui.magick.pact.gift", page.getDescription()), cx, y, 0xFFC070);
            y += 12;
            for (FormattedCharSequence line : font.split(Component.translatable("guide.magick." + net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(page).getPath()), wrap))
            {
                g.drawCenteredString(font, line, cx, y, 0x9A8A80);
                y += 10;
            }
        }
        super.render(g, mouseX, mouseY, partial);
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }
}

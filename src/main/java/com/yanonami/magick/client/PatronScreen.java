package com.yanonami.magick.client;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.PatronColorsPacket;
import com.yanonami.magick.network.TogglePatronPacket;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

/**
 * Tela do patrono (aberta pelo botão do inventário): o patrono girando com as cores atuais, o
 * botão de chamar/recolher e as paletas para trocar a cor da pelagem e da juba.
 */
public class PatronScreen extends Screen
{
    private static final int W = 240, H = 178, SWATCH = 16, GAP = 2, COLS = 6;
    private static final int[] FUR = {-1, 0x2E2E2E, 0xF2F2F2, 0x8A8A8A, 0x6A3A1E, 0x2A4A9A, 0x3A7A3A, 0x6A2A8A, 0xD8B048, 0xB82840, 0x2AA0A0, 0xE070A0};
    private static final int[] MANE = {-1, 0xFFE070, 0xF2F2F2, 0x60C0FF, 0x80FF80, 0xC080FF, 0xFF5050, 0x303030, 0xFF9AD0, 0xFFB030, 0x40E0D0, 0xA0A0A0};

    private final Screen parent;
    private int left, top, fur, mane;
    private @Nullable PatronEntity preview;
    private Button toggle;
    /** Cor original de cada parte, para pintar o quadradinho "Original". */
    private int furOriginal = 0xC2481E, maneOriginal = 0xF2A03A;
    private String partKey = "fire";

    public PatronScreen(Screen parent)
    {
        super(Component.translatable("gui.magick.patron.title"));
        this.parent = parent;
    }

    @Override
    protected void init()
    {
        left = (width - W) / 2;
        top = (height - H) / 2;
        fur = PatronClient.furColor();
        mane = PatronClient.maneColor();
        SpellElement element = PatronClient.element();
        if (element != null)
        {
            int[] originals = Patrons.originalColors(element);
            furOriginal = originals[0];
            maneOriginal = originals[1];
            partKey = element.name().toLowerCase(Locale.ROOT);
        }
        EntityType<? extends PatronEntity> type = element == null ? null : Patrons.type(element);
        if (preview == null && type != null && minecraft != null && minecraft.level != null)
            preview = type.create(minecraft.level);
        if (preview != null)
            preview.setColors(fur, mane);
        toggle = addRenderableWidget(Button.builder(Component.empty(), b -> ModNetwork.CHANNEL.sendToServer(new TogglePatronPacket()))
                .bounds(left + 124, top + H - 30, 104, 20).build());
        updateToggle();
    }

    private void updateToggle()
    {
        PatronData.State state = PatronClient.state();
        toggle.setMessage(Component.translatable(switch (state)
        {
            case ACTIVE -> "gui.magick.patron.recall";
            case STORED -> "gui.magick.patron.summon";
            default -> "gui.magick.patron.fallen_button";
        }));
        toggle.active = state == PatronData.State.ACTIVE || state == PatronData.State.STORED;
        toggle.setTooltip(state == PatronData.State.DEAD ? Tooltip.create(Component.translatable("message.magick.patron.needs_ritual")) : null);
    }

    @Override
    public void tick()
    {
        if (PatronClient.state() == PatronData.State.NONE)
        {
            onClose();
            return;
        }
        updateToggle();
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }

    @Override
    public void onClose()
    {
        if (minecraft != null)
            minecraft.setScreen(parent);
    }

    private int swatchX(int i)
    {
        return left + 124 + (i % COLS) * (SWATCH + GAP);
    }

    private int swatchY(int row0, int i)
    {
        return row0 + (i / COLS) * (SWATCH + GAP);
    }

    private int furRow()
    {
        return top + 38;
    }

    private int maneRow()
    {
        return top + 92;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick)
    {
        renderBackground(g);
        // Moldura em pergaminho escuro.
        g.fill(left - 2, top - 2, left + W + 2, top + H + 2, 0xFF2A1E16);
        g.fill(left, top, left + W, top + H, 0xFF4A3A2C);
        g.fill(left + 2, top + 2, left + W - 2, top + H - 2, 0xFF5E4A38);
        g.drawCenteredString(font, title.copy().withStyle(ChatFormatting.BOLD), left + W / 2, top + 8, 0xFFFFD27A);

        // O patrono, seguindo o mouse.
        int bx0 = left + 10, by0 = top + 24, bx1 = left + 114, by1 = top + 146;
        g.fill(bx0, by0, bx1, by1, 0xFF2E241C);
        g.fill(bx0 + 1, by0 + 1, bx1 - 1, by1 - 1, 0xFF3A2E24);
        if (preview != null)
        {
            int cx = (bx0 + bx1) / 2, cy = by1 - 22;
            g.enableScissor(bx0 + 1, by0 + 1, bx1 - 1, by1 - 1);
            InventoryScreen.renderEntityInInventoryFollowsMouse(g, cx, cy, 34, cx - mouseX, cy - 40 - mouseY, preview);
            g.disableScissor();
        }
        PatronData.State state = PatronClient.state();
        Component status = Component.translatable("gui.magick.patron.status." + state.name().toLowerCase(Locale.ROOT));
        g.drawCenteredString(font, status, (bx0 + bx1) / 2, by1 + 6, state == PatronData.State.DEAD ? 0xFFFF7A6A : 0xFFE8DCC8);

        // Paletas.
        g.drawString(font, Component.translatable("gui.magick.patron.tint1." + partKey), left + 124, furRow() - 12, 0xFFE8DCC8, false);
        g.drawString(font, Component.translatable("gui.magick.patron.tint2." + partKey), left + 124, maneRow() - 12, 0xFFE8DCC8, false);
        Component hover = null;
        for (int i = 0; i < FUR.length; i++)
            if (swatch(g, swatchX(i), swatchY(furRow(), i), FUR[i], furOriginal, FUR[i] == fur, mouseX, mouseY))
                hover = colorName(FUR[i]);
        for (int i = 0; i < MANE.length; i++)
            if (swatch(g, swatchX(i), swatchY(maneRow(), i), MANE[i], maneOriginal, MANE[i] == mane, mouseX, mouseY))
                hover = colorName(MANE[i]);
        super.render(g, mouseX, mouseY, partialTick);
        if (hover != null)
            g.renderTooltip(font, hover, mouseX, mouseY);
    }

    private Component colorName(int color)
    {
        return color < 0 ? Component.translatable("gui.magick.patron.original") : Component.literal(String.format("#%06X", color));
    }

    /** Desenha um quadradinho de cor; devolve true se o mouse está em cima. */
    private boolean swatch(GuiGraphics g, int x, int y, int color, int original, boolean selected, int mx, int my)
    {
        boolean hover = mx >= x && my >= y && mx < x + SWATCH && my < y + SWATCH;
        g.fill(x - 1, y - 1, x + SWATCH + 1, y + SWATCH + 1, selected ? 0xFFFFFFFF : hover ? 0xFFFFD27A : 0xFF1E1610);
        g.fill(x, y, x + SWATCH, y + SWATCH, 0xFF000000 | (color < 0 ? original : color));
        if (color < 0)
        {
            // "Original": uma estrelinha no canto.
            g.fill(x + SWATCH - 5, y + 1, x + SWATCH - 1, y + 5, 0xFFFFF2C0);
            g.fill(x + SWATCH - 4, y + 2, x + SWATCH - 2, y + 4, 0xFFB07A2A);
        }
        return hover;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button)
    {
        for (int i = 0; i < FUR.length; i++)
            if (inside(mouseX, mouseY, swatchX(i), swatchY(furRow(), i)))
            {
                choose(FUR[i], mane);
                return true;
            }
        for (int i = 0; i < MANE.length; i++)
            if (inside(mouseX, mouseY, swatchX(i), swatchY(maneRow(), i)))
            {
                choose(fur, MANE[i]);
                return true;
            }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private static boolean inside(double mx, double my, int x, int y)
    {
        return mx >= x && my >= y && mx < x + SWATCH && my < y + SWATCH;
    }

    private void choose(int furColor, int maneColor)
    {
        fur = furColor;
        mane = maneColor;
        if (preview != null)
            preview.setColors(fur, mane);
        ModNetwork.CHANNEL.sendToServer(new PatronColorsPacket(fur, mane));
        if (minecraft != null)
            minecraft.getSoundManager().play(net.minecraft.client.resources.sounds.SimpleSoundInstance.forUI(net.minecraft.sounds.SoundEvents.UI_BUTTON_CLICK, 1.2f));
    }
}

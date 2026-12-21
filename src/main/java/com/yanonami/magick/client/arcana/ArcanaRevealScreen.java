package com.yanonami.magick.client.arcana;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.registry.ModItems;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

/**
 * A roleta da Arcana, na primeira entrada no mundo: uma faixa de selos das dez linhagens corre pela
 * tela, desacelera e para na do jogador; ela acende, o nome e a história aparecem, e um botão fecha.
 */
public class ArcanaRevealScreen extends Screen
{
    private static final int CARD = 54, SPIN = 120, LAPS = 4;
    private final Arcana arcana;
    private int age, lastIndex = -1;
    private Button done;

    public ArcanaRevealScreen(Arcana arcana)
    {
        super(Component.translatable("gui.magick.arcana.title"));
        this.arcana = arcana;
    }

    @Override
    protected void init()
    {
        done = addRenderableWidget(Button.builder(Component.translatable("gui.magick.arcana.accept"), b -> onClose())
                .bounds(width / 2 - 60, height - 34, 120, 20).build());
        done.visible = age > SPIN + 30;
    }

    @Override
    public void tick()
    {
        age++;
        if (age == SPIN)
        {
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.END_PORTAL_SPAWN, 1.4f, 0.35f));
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.TOTEM_USE, 0.9f, 0.4f));
        }
        if (done != null)
            done.visible = age > SPIN + 30;
    }

    /** Posição da faixa (em cartas) no tempo dado: rápida no começo, desacelera até parar na Arcana. */
    private float offset(float time)
    {
        float t = Mth.clamp(time / SPIN, 0f, 1f);
        float ease = 1f - (1f - t) * (1f - t) * (1f - t) * (1f - t);
        int n = Arcana.values().length;
        return ease * (LAPS * n + arcana.ordinal());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partial)
    {
        float time = age + partial;
        g.fillGradient(0, 0, width, height, 0xF0080408, 0xF0140810);
        int n = Arcana.values().length, cy = height / 2 - 20;
        float pos = offset(time);
        int index = Math.floorMod(Math.round(pos), n);
        if (index != lastIndex && age < SPIN)
        {
            lastIndex = index;
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK.get(), 1.6f - 0.8f * age / SPIN, 0.25f));
        }
        boolean landed = age >= SPIN;
        float glow = landed ? Mth.clamp((time - SPIN) / 12f, 0f, 1f) : 0f;

        g.drawCenteredString(font, title, width / 2, 24, 0xD8C8B0);
        // Faixa de cartas.
        int visible = width / CARD + 3;
        for (int k = -visible / 2; k <= visible / 2; k++)
        {
            int i = Math.floorMod((int) Math.floor(pos) + k, n);
            float x = width / 2f + (k - (pos - (float) Math.floor(pos))) * CARD;
            float dist = Math.abs(x - width / 2f) / (width / 2f);
            boolean center = landed && i == arcana.ordinal() && Math.abs(x - width / 2f) < CARD / 2f;
            drawCard(g, Arcana.values()[i], (int) x, cy, center ? glow : 0f, landed && !center ? 0.25f : 1f - 0.6f * dist);
        }
        // Marcador em cima e embaixo do centro.
        g.fill(width / 2 - 1, cy - CARD / 2 - 10, width / 2 + 1, cy - CARD / 2 - 3, 0xFFD8C8B0);
        g.fill(width / 2 - 1, cy + CARD / 2 + 3, width / 2 + 1, cy + CARD / 2 + 10, 0xFFD8C8B0);

        if (landed)
        {
            int alpha = (int) (glow * 255);
            if (alpha > 8)
            {
                int color = alpha << 24 | 0xFFFFFF;
                g.pose().pushPose();
                g.pose().translate(width / 2f, cy + CARD / 2f + 22, 0);
                g.pose().scale(1.6f, 1.6f, 1f);
                g.drawCenteredString(font, arcana.displayName(), 0, 0, color);
                g.pose().popPose();
                int y = cy + CARD / 2 + 42;
                for (var line : font.split(arcana.description(), Math.min(320, width - 40)))
                {
                    g.drawCenteredString(font, line, width / 2, y, alpha << 24 | 0xC8BCA8);
                    y += 11;
                }
                g.drawCenteredString(font, Component.translatable("gui.magick.arcana.hint"), width / 2, y + 6, alpha << 24 | 0x8A7A90);
            }
            // Clarão ao parar.
            float flash = 1f - Mth.clamp((time - SPIN) / 10f, 0f, 1f);
            if (flash > 0)
            {
                g.pose().pushPose();
                g.pose().translate(0, 0, 300);
                g.fill(0, 0, width, height, (int) (flash * 180) << 24 | (arcana.element.glowColor() & 0xFFFFFF));
                g.pose().popPose();
            }
        }
        super.render(g, mouseX, mouseY, partial);
    }

    private void drawCard(GuiGraphics g, Arcana a, int x, int y, float lit, float bright)
    {
        int half = CARD / 2 - 3;
        int color = a.element.glowColor() & 0xFFFFFF;
        int alpha = (int) (Mth.clamp(bright, 0f, 1f) * 255);
        g.fill(x - half, y - half, x + half, y + half, (alpha * 3 / 4) << 24 | 0x140C10);
        int border = alpha << 24 | (lit > 0 ? 0xFFFFFF : color);
        g.fill(x - half, y - half, x + half, y - half + 1, border);
        g.fill(x - half, y + half - 1, x + half, y + half, border);
        g.fill(x - half, y - half, x - half + 1, y + half, border);
        g.fill(x + half - 1, y - half, x + half, y + half, border);
        if (lit > 0)
        {
            int halo = (int) (lit * 120) << 24 | color;
            g.fill(x - half - 4, y - half - 4, x + half + 4, y + half + 4, halo);
        }
        g.pose().pushPose();
        g.pose().translate(x - 16, y - 16, 0);
        g.pose().scale(2f, 2f, 1f);
        g.renderItem(new ItemStack(ModItems.essence(a.element)), 0, 0);
        g.pose().popPose();
        if (bright < 0.9f)
        {
            g.pose().pushPose();
            g.pose().translate(0, 0, 250);
            g.fill(x - half, y - half, x + half, y + half, (int) ((1f - bright) * 200) << 24 | 0x080408);
            g.pose().popPose();
        }
    }

    @Override
    public boolean shouldCloseOnEsc()
    {
        return age > SPIN + 30;
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }
}

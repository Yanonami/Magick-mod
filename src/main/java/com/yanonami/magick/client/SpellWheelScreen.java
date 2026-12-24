package com.yanonami.magick.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.SelectPagePacket;
import com.yanonami.magick.spell.Spell;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

/**
 * Roda de magias: aperte a tecla (R) com o livro na mão e a roda abre; clique numa fatia (ou
 * aperte a tecla de novo apontando para ela) para escolher aquela página. Cada página do livro é uma fatia de um anel arcano; a
 * fatia apontada cresce e brilha na cor do elemento, e o centro mostra o nome, o elemento, a mana e
 * a recarga da magia. Esc fecha sem trocar.
 */
public class SpellWheelScreen extends Screen
{
    private static final float INNER = 36f;
    private final ItemStack book;
    private final List<Integer> slots = new ArrayList<>();
    private final List<ItemStack> pages = new ArrayList<>();
    private final int current;
    private int hovered = -1, lastHovered = -1;
    private final long openedAt = System.currentTimeMillis();

    public SpellWheelScreen(ItemStack book)
    {
        super(Component.translatable("gui.magick.wheel.title"));
        this.book = book;
        NonNullList<ItemStack> all = SpellbookData.getPages(book);
        for (int i = 0; i < all.size(); i++)
            if (!all.get(i).isEmpty())
            {
                slots.add(i);
                pages.add(all.get(i));
            }
        current = SpellbookData.getSelected(book);
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }

    private float outer()
    {
        // Em telas baixas a roda encolhe para os textos de cima e de baixo caberem sem se sobrepor.
        return Math.min(pages.size() > 12 ? 112f : pages.size() > 8 ? 100f : 90f, height / 2f - 44);
    }

    /** A tecla da roda de novo (teclado): escolhe a magia apontada (ou só fecha). */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers)
    {
        if (SpellWheelInput.KEY.matches(keyCode, scanCode))
        {
            choose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    /** Clique esquerdo (ou o botão do mouse da roda) escolhe a magia apontada. */
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button)
    {
        if (button == 0 || SpellWheelInput.KEY.matchesMouse(button))
        {
            choose();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void choose()
    {
        if (hovered >= 0 && slots.get(hovered) != current)
        {
            ModNetwork.CHANNEL.sendToServer(SelectPagePacket.slot(slots.get(hovered)));
            minecraft.player.playSound(SoundEvents.BOOK_PAGE_TURN, 1f, 1.2f);
        }
        onClose();
    }

    /** Ângulo (radianos) onde começa a fatia i: a primeira fica no alto, seguindo no sentido horário. */
    private float start(int i)
    {
        return -Mth.HALF_PI + (i - 0.5f) * Mth.TWO_PI / pages.size();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick)
    {
        float open = Math.min(1f, (System.currentTimeMillis() - openedAt) / 160f);
        float ease = 1f - (1f - open) * (1f - open);
        int cx = width / 2, cy = height / 2;
        int n = pages.size();
        float outer = outer() * (0.7f + 0.3f * ease);

        // Qual fatia o mouse aponta.
        double dx = mouseX - cx, dy = mouseY - cy;
        hovered = -1;
        if (n > 0 && dx * dx + dy * dy > INNER * INNER * 0.6)
        {
            double a = Math.atan2(dy, dx) + Mth.HALF_PI + Math.PI / n;
            hovered = (int) Math.floor(Mth.positiveModulo(a, Math.PI * 2) / (Math.PI * 2 / n)) % n;
        }
        if (hovered != lastHovered && hovered >= 0)
            minecraft.player.playSound(SoundEvents.AMETHYST_BLOCK_HIT, 0.4f, 1.6f + hovered * 0.03f);
        lastHovered = hovered;

        g.fill(0, 0, width, height, (int) (ease * 0x50) << 24);
        g.flush();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        Matrix4f m = g.pose().last().pose();
        BufferBuilder buf = Tesselator.getInstance().getBuilder();
        buf.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        float gap = n > 1 ? 0.035f : 0f;
        float time = (minecraft.player.tickCount + partialTick);
        for (int i = 0; i < n; i++)
        {
            float a0 = start(i) + gap, a1 = start(i + 1) - gap;
            int glow = pages.get(i).getItem() instanceof SpellPageItem page ? page.getElement().glowColor() : 0xFFFFFF;
            boolean hot = i == hovered;
            float out = hot ? outer + 8f : outer;
            // Fundo da fatia: escuro; a apontada fica na cor do elemento.
            arc(buf, m, cx, cy, INNER, out, a0, a1, hot ? glow : 0x140E1E, hot ? 0.55f : 0.62f * ease);
            // Borda de fora em ouro (mais grossa na apontada e na selecionada agora).
            boolean sel = slots.get(i) == current;
            arc(buf, m, cx, cy, out - (hot || sel ? 3f : 1.5f), out, a0, a1, sel ? 0xFFE27A : 0xC8A04A, 0.9f * ease);
            arc(buf, m, cx, cy, INNER, INNER + 1.2f, a0, a1, 0xC8A04A, 0.7f * ease);
            if (sel)
                arc(buf, m, cx, cy, INNER + 2f, INNER + 4f, a0, a1, glow, 0.8f * ease);
        }
        // Anel de runas girando no meio.
        for (int k = 0; k < 24; k++)
        {
            float a = k * Mth.TWO_PI / 24 + time * 0.01f;
            arc(buf, m, cx, cy, INNER - 7f, INNER - (k % 3 == 0 ? 2f : 4f), a, a + 0.08f, 0xFFE27A, 0.8f * ease);
        }
        arc(buf, m, cx, cy, INNER - 9f, INNER - 8f, 0, Mth.TWO_PI, 0xC8A04A, 0.6f * ease);
        arc(buf, m, cx, cy, 0, INNER - 9f, 0, Mth.TWO_PI, 0x0A0612, 0.75f * ease);
        BufferUploader.drawWithShader(buf.end());
        RenderSystem.disableBlend();

        // Ícones das páginas.
        for (int i = 0; i < n; i++)
        {
            float mid = (start(i) + start(i + 1)) / 2;
            boolean hot = i == hovered;
            float r = (INNER + outer) / 2 + (hot ? 4f : 0f);
            float x = cx + Mth.cos(mid) * r, y = cy + Mth.sin(mid) * r;
            float s = hot ? 1.5f : 1.15f;
            g.pose().pushPose();
            g.pose().translate(x, y, 100);
            g.pose().scale(s, s, 1f);
            g.renderItem(pages.get(i), -8, -8);
            g.pose().popPose();
        }

        // Texto: a apontada (ou a selecionada agora).
        int show = hovered >= 0 ? hovered : slots.indexOf(current);
        g.drawCenteredString(font, title, cx, (int) Math.max(4, cy - outer - 16), 0xFFE8C872);
        if (n == 0)
            g.drawCenteredString(font, Component.translatable("message.magick.no_pages"), cx, cy - 4, 0xFFE0D0B0);
        else if (show >= 0)
        {
            ItemStack page = pages.get(show);
            g.drawCenteredString(font, page.getHoverName(), cx, (int) (cy + outer + 8), 0xFFFFE6A0);
            if (page.getItem() instanceof SpellPageItem item)
            {
                g.drawCenteredString(font, item.getElement().displayName(), cx, (int) (cy + outer + 19), 0xFF000000 | item.getElement().glowColor());
                Spell spell = item.getSpell();
                if (spell != null)
                {
                    // Menores, para caber dentro do círculo do meio.
                    g.pose().pushPose();
                    g.pose().translate(cx, cy, 0);
                    g.pose().scale(0.7f, 0.7f, 1f);
                    g.drawCenteredString(font, Component.translatable("gui.magick.wheel.mana", spell.manaCost()).withStyle(ChatFormatting.AQUA), 0, -11, 0xFF66CCFF);
                    g.drawCenteredString(font, Component.translatable("gui.magick.wheel.cooldown", String.format("%.1f", spell.cooldownTicks() / 20f)), 0, 2, 0xFFD8C8A8);
                    g.pose().popPose();
                }
            }
        }
        g.drawCenteredString(font, Component.translatable("gui.magick.wheel.hint", SpellWheelInput.KEY.getTranslatedKeyMessage()), cx, height - 12, 0xFFB8A88A);
    }

    /** Setor de anel (de r0 a r1, entre os ângulos a0 e a1), em pedaços de ~4°. */
    private static void arc(BufferBuilder buf, Matrix4f m, float cx, float cy, float r0, float r1, float a0, float a1, int rgb, float alpha)
    {
        float r = (rgb >> 16 & 255) / 255f, gr = (rgb >> 8 & 255) / 255f, b = (rgb & 255) / 255f;
        int steps = Math.max(1, (int) Math.ceil((a1 - a0) / 0.07f));
        for (int k = 0; k < steps; k++)
        {
            float t0 = a0 + (a1 - a0) * k / steps, t1 = a0 + (a1 - a0) * (k + 1) / steps;
            buf.vertex(m, cx + Mth.cos(t0) * r0, cy + Mth.sin(t0) * r0, 0).color(r, gr, b, alpha).endVertex();
            buf.vertex(m, cx + Mth.cos(t1) * r0, cy + Mth.sin(t1) * r0, 0).color(r, gr, b, alpha).endVertex();
            buf.vertex(m, cx + Mth.cos(t1) * r1, cy + Mth.sin(t1) * r1, 0).color(r, gr, b, alpha).endVertex();
            buf.vertex(m, cx + Mth.cos(t0) * r1, cy + Mth.sin(t0) * r1, 0).color(r, gr, b, alpha).endVertex();
        }
    }
}

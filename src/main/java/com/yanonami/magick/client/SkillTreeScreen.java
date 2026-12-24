package com.yanonami.magick.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.UnlockSkillPacket;
import com.yanonami.magick.patron.PatronData;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.skill.SkillTree;
import com.yanonami.magick.skill.Skills;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * A árvore de habilidades (tecla K), no estilo da tela do livro (roxo-escuro e dourado).
 * <ul>
 *   <li><b>Livro</b>: a teia inteira numa página só (ver {@link SkillTree}), com o livro no centro e um ramo por
 *   elemento. Arrastar move, a roda do mouse aproxima. Paga-se com Afinidade.</li>
 *   <li><b>Patrono</b>: a árvore do patrono atual no painel de {@code skill_tree.png}. Paga-se com Proximidade.</li>
 * </ul>
 * Cada nó é uma bolinha com anel dourado e um símbolo do que faz ({@code skill_web.png}, gerada por
 * {@code tools/SkillWebTexture.java}).
 */
public class SkillTreeScreen extends Screen
{
    private static final ResourceLocation PANEL = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/gui/skill_tree.png");
    private static final ResourceLocation WEB = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/gui/skill_web.png");
    private static final int W = 320, H = 232;
    private static final int GOLD = 0xE2C26A, DIM_GOLD = 0xB89A50, LIGHT_GOLD = 0xFFE9A8, INK = 0x1A1020;
    /** Raio da teia, contando os ícones dos elementos na borda. */
    private static final double WEB_RADIUS = 312, ICON_R = 300;

    /** Símbolo de cada tipo de nó: a casa na fileira de símbolos de skill_web.png. */
    private static final Map<String, Integer> GLYPHS = Map.ofEntries(
            Map.entry("dmg", 0), Map.entry("mana", 1), Map.entry("cd", 2), Map.entry("focus", 3), Map.entry("thrift", 4),
            Map.entry("haste", 5), Map.entry("grade2", 6), Map.entry("grade3", 7), Map.entry("mastery", 8), Map.entry("core", 9),
            Map.entry("regen", 10), Map.entry("manamax", 11), Map.entry("awaken", 12), Map.entry("bond", 13), Map.entry("ab1", 14),
            Map.entry("ab2", 14), Map.entry("ab3", 14), Map.entry("aura", 15), Map.entry("vigor", 16), Map.entry("fury", 17),
            Map.entry("mount", 18), Map.entry("attune", 19));

    // Lembrados entre aberturas.
    private static boolean patronTab;
    private static double panX, panY, zoom = -1;

    private int left, top;
    private boolean pressed, dragging;
    private double pressX, pressY;

    public SkillTreeScreen()
    {
        super(Component.translatable("gui.magick.skills.title"));
    }

    @Override
    protected void init()
    {
        left = (width - W) / 2;
        top = (height - H) / 2 + 6;
        double fit = fitZoom();
        if (zoom < 0)
            zoom = fit;
        zoom = Math.max(fit * 0.9, Math.min(2.5, zoom));
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }

    // ---------- área da teia ----------

    private int ax0()
    {
        return 14;
    }

    private int ay0()
    {
        return 32;
    }

    private int ax1()
    {
        return width - 14;
    }

    private int ay1()
    {
        return height - 38;
    }

    private double cx()
    {
        return (ax0() + ax1()) / 2.0;
    }

    private double cy()
    {
        return (ay0() + ay1()) / 2.0;
    }

    private double fitZoom()
    {
        return Math.min(ax1() - ax0(), ay1() - ay0()) / 2.0 / WEB_RADIUS;
    }

    private double worldX(double mx)
    {
        return (mx - cx()) / zoom + panX;
    }

    private double worldY(double my)
    {
        return (my - cy()) / zoom + panY;
    }

    private boolean inWeb(double mx, double my)
    {
        return mx >= ax0() && mx < ax1() && my >= ay0() && my < ay1();
    }

    // ---------- estado ----------

    private @Nullable SpellElement patron()
    {
        return PatronClient.state() == PatronData.State.NONE ? null : PatronClient.element();
    }

    private int freePoints(boolean forPatron)
    {
        Set<String> nodes = ClientSkills.nodes();
        if (forPatron)
        {
            SpellElement p = patron();
            return p == null ? 0 : ClientSkills.proximityEarned() - Skills.spent(nodes, p);
        }
        return ClientSkills.affinityEarned() - Skills.spent(nodes, null);
    }

    private enum State { OWNED, AVAILABLE, POOR, LOCKED }

    private static boolean owned(String id)
    {
        return id.equals(SkillTree.CORE) || ClientSkills.has(id);
    }

    private State state(SkillTree.Node n)
    {
        if (owned(n.id()))
            return State.OWNED;
        if (!SkillTree.reachable(n, SkillTreeScreen::owned))
            return State.LOCKED;
        return freePoints(n.patron()) >= n.cost() ? State.AVAILABLE : State.POOR;
    }

    private static int colorOf(SkillTree.Node n)
    {
        return n.element() == null ? GOLD : n.element().glowColor();
    }

    // ---------- desenho ----------

    private static void tint(GuiGraphics g, int rgb, float alpha)
    {
        g.setColor(((rgb >> 16) & 255) / 255f, ((rgb >> 8) & 255) / 255f, (rgb & 255) / 255f, alpha);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float partialTick)
    {
        renderBackground(g);
        RenderSystem.enableBlend();
        List<Component> tooltip = patronTab ? renderPatron(g, mx, my) : renderWeb(g, mx, my);

        // Título e abas por cima de tudo.
        int tabsY = patronTab ? top + 9 : 11;
        if (patronTab)
            g.drawString(font, title, left + (W - font.width(title)) / 2, top - 11, GOLD, true);
        tab(g, width / 2 - 84, tabsY, Component.translatable("gui.magick.skills.book"), !patronTab, true);
        tab(g, width / 2 + 4, tabsY, Component.translatable("gui.magick.skills.patron"), patronTab, patron() != null);

        super.render(g, mx, my, partialTick);
        if (tooltip != null)
            g.renderTooltip(font, tooltip.stream().flatMap(line -> font.split(line, 220).stream()).toList(), mx, my);
    }

    private @Nullable List<Component> renderWeb(GuiGraphics g, int mx, int my)
    {
        // Moldura da página.
        int x0 = 8, y0 = 6, x1 = width - 8, y1 = height - 6;
        g.fill(x0, y0, x1, y1, 0xF2140E1C);
        frame(g, x0, y0, x1, y1);

        List<Component> tooltip = null;
        g.enableScissor(ax0(), ay0(), ax1(), ay1());
        g.pose().pushPose();
        g.pose().translate(cx(), cy(), 0);
        g.pose().scale((float) zoom, (float) zoom, 1f);
        g.pose().translate(-panX, -panY, 0);

        g.blit(WEB, -300, -300, 600, 600, 0, 0, 384, 384, 512, 512);

        List<SkillTree.Node> web = SkillTree.web();
        float thick = (float) Math.max(1.6, 1.1 / zoom);
        for (SkillTree.Node n : web)
            for (String l : n.links())
            {
                if (l.compareTo(n.id()) < 0)
                    continue;
                SkillTree.Node o = SkillTree.get(l);
                if (o == null || hidden(n) || hidden(o))
                    continue;
                boolean a = owned(n.id()), b = owned(o.id());
                int c = a && b ? (n.element() != null ? colorOf(n) : o.element() != null ? colorOf(o) : GOLD)
                        : a || b ? 0x8A6A30 : 0x3A2F48;
                line(g, n.x(), n.y(), o.x(), o.y(), thick, c);
            }

        double wx = worldX(mx), wy = worldY(my);
        boolean mouseIn = inWeb(mx, my);
        float pulse = pulse();
        for (SkillTree.Node n : web)
        {
            if (hidden(n))
                continue;
            drawNode(g, n, n.x(), n.y(), pulse);
            double r = n.size() == 0 ? 7 : n.size() == 1 ? 11 : 14;
            if (mouseIn && Math.hypot(wx - n.x(), wy - n.y()) <= r + 1)
                tooltip = nodeTooltip(n, state(n));
        }

        // O elemento de cada ramo, do lado de fora da teia.
        for (int i = 0; i < SkillTree.RING.length; i++)
        {
            SpellElement e = SkillTree.RING[i];
            if (ownDomain(e))
                continue; // a Expansão de Domínio da linhagem ocupa o lugar do ícone
            double a = Math.toRadians(-90 + 36 * i), ix = Math.cos(a) * ICON_R, iy = Math.sin(a) * ICON_R;
            g.pose().pushPose();
            g.pose().translate(ix, iy, 0);
            g.pose().scale(1.4f, 1.4f, 1f);
            g.renderItem(new ItemStack(ModItems.essence(e)), -8, -8);
            g.pose().popPose();
            if (mouseIn && Math.hypot(wx - ix, wy - iy) <= 12)
                tooltip = List.of(Component.translatable("gui.magick.skills.branch.element", e.displayName()));
        }
        g.pose().popPose();
        g.disableScissor();
        g.setColor(1f, 1f, 1f, 1f);

        // Pontos, barra e dica embaixo.
        tooltip = pointsBar(g, mx, my, false, width / 2 - 150, height - 32, tooltip);
        return tooltip;
    }

    private @Nullable List<Component> renderPatron(GuiGraphics g, int mx, int my)
    {
        g.blit(PANEL, left, top, 0, 0, W, H, 512, 256);
        SpellElement p = patron();
        if (p == null)
        {
            g.drawCenteredString(font, Component.translatable("gui.magick.skills.no_patron"), left + W / 2, top + 128, DIM_GOLD);
            return null;
        }
        EntityType<?> type = Patrons.type(p);
        Component name = type == null ? p.displayName() : type.getDescription();
        Component t = Component.translatable("gui.magick.skills.branch.patron", name);
        g.drawString(font, t, left + (W - font.width(t)) / 2, top + 39, LIGHT_GOLD, true);

        List<Component> tooltip = null;
        List<SkillTree.Node> nodes = SkillTree.branch(SkillTree.patronBranch(p));
        double ox = left + W / 2.0, oy = top + 84;
        for (SkillTree.Node n : nodes)
            for (String req : n.requires())
            {
                SkillTree.Node from = SkillTree.get(req);
                if (from != null)
                    line(g, ox + from.x(), oy + from.y(), ox + n.x(), oy + n.y(), 2f,
                            owned(n.id()) ? p.glowColor() : owned(req) ? 0x8A6A30 : 0x3A2F48);
            }
        float pulse = pulse();
        for (SkillTree.Node n : nodes)
        {
            drawNode(g, n, ox + n.x(), oy + n.y(), pulse);
            if (Math.hypot(mx - ox - n.x(), my - oy - n.y()) <= 12)
                tooltip = nodeTooltip(n, state(n));
        }
        g.setColor(1f, 1f, 1f, 1f);
        return pointsBar(g, mx, my, true, left + 10, top + H - 24, tooltip);
    }

    private static float pulse()
    {
        return 0.5f + 0.5f * (float) Math.sin(System.currentTimeMillis() / 220.0);
    }

    /** Uma bolinha: halo (se dá para liberar), disco na cor do estado, símbolo e anel dourado. */
    /** O domínio é um só por linhagem: os dos outros elementos não aparecem. */
    private static boolean ownDomain(SpellElement e)
    {
        var arcana = com.yanonami.magick.client.arcana.ClientArcana.arcana();
        return arcana != null && arcana.element == e;
    }

    private static boolean hidden(SkillTree.Node n)
    {
        return n.kind().equals("domain") && !ownDomain(n.element());
    }

    private void drawNode(GuiGraphics g, SkillTree.Node n, double x, double y, float pulse)
    {
        State s = state(n);
        int c = colorOf(n);
        int ring = n.size() == 0 ? 14 : n.size() == 1 ? 24 : 30, disc = n.size() == 0 ? 12 : n.size() == 1 ? 20 : 26;
        int ringU = 384, ringV = n.size() == 0 ? 0 : n.size() == 1 ? 16 : 42;
        int discU = n.size() == 0 ? 400 : n.size() == 1 ? 410 : 416, discV = ringV;
        float glyphScale = n.size() == 0 ? 0.62f : n.size() == 1 ? 1f : 1.3f;

        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        if (s == State.AVAILABLE)
        {
            tint(g, c, 0.35f + 0.45f * pulse);
            float hs = ring / 24f * 1.15f;
            g.pose().pushPose();
            g.pose().scale(hs, hs, 1f);
            g.blit(WEB, -17, -17, 384, 74, 34, 34, 512, 512);
            g.pose().popPose();
        }
        int discColor = switch (s)
        {
            case OWNED -> c;
            case AVAILABLE -> mix(0x2A1F36, c, 0.35f);
            case POOR -> 0x2A1F36;
            case LOCKED -> 0x17111D;
        };
        tint(g, discColor, 1f);
        g.blit(WEB, -disc / 2, -disc / 2, discU, discV, disc, disc, 512, 512);

        Integer glyph = GLYPHS.get(n.kind());
        if (glyph != null)
        {
            int glyphColor = switch (s)
            {
                case OWNED -> INK;
                case AVAILABLE -> LIGHT_GOLD;
                case POOR -> DIM_GOLD;
                case LOCKED -> 0x5A4C66;
            };
            tint(g, glyphColor, 1f);
            g.pose().pushPose();
            g.pose().scale(glyphScale, glyphScale, 1f);
            g.blit(WEB, -8, -8, 384 + (glyph % 8) * 16, 112 + (glyph / 8) * 16, 16, 16, 512, 512);
            g.pose().popPose();
        }
        float bright = switch (s)
        {
            case OWNED, AVAILABLE -> 1f;
            case POOR -> 0.75f;
            case LOCKED -> 0.42f;
        };
        g.setColor(bright, bright, bright, 1f);
        g.blit(WEB, -ring / 2, -ring / 2, ringU, ringV, ring, ring, 512, 512);
        g.setColor(1f, 1f, 1f, 1f);
        if (n.kind().equals("domain") && n.element() != null)
        {
            // A Expansão de Domínio mostra a essência do elemento, no lugar do ícone do ramo.
            g.pose().pushPose();
            g.pose().scale(1.2f, 1.2f, 1f);
            g.renderItem(new ItemStack(ModItems.essence(n.element())), -8, -8);
            g.pose().popPose();
        }
        if (n.type().startsWith("ab"))
        {
            String numeral = "I".repeat(Integer.parseInt(n.type().substring(2)));
            g.drawString(font, numeral, 11 - font.width(numeral), 4, LIGHT_GOLD, true);
        }
        g.pose().popPose();
    }

    /** Linha reta de (x1,y1) a (x2,y2), com a espessura dada (em unidades de quem desenha). */
    private static void line(GuiGraphics g, double x1, double y1, double x2, double y2, float thick, int color)
    {
        double len = Math.hypot(x2 - x1, y2 - y1);
        g.pose().pushPose();
        g.pose().translate(x1, y1, 0);
        g.pose().mulPose(Axis.ZP.rotation((float) Math.atan2(y2 - y1, x2 - x1)));
        g.pose().scale(1f, thick / 2f, 1f);
        g.fill(0, -1, (int) Math.round(len), 1, 0xFF000000 | color);
        g.pose().popPose();
    }

    private @Nullable List<Component> pointsBar(GuiGraphics g, int mx, int my, boolean forPatron, int bx, int by, @Nullable List<Component> tooltip)
    {
        float xp = forPatron ? ClientSkills.proximityXp() : ClientSkills.affinityXp();
        int earned = forPatron ? ClientSkills.proximityEarned() : ClientSkills.affinityEarned();
        int need = forPatron ? Skills.proximityNeed(earned) : Skills.affinityNeed(earned);
        SpellElement p = patron();
        int c = forPatron && p != null ? p.glowColor() : GOLD;
        Component label = Component.translatable(forPatron ? "gui.magick.skills.proximity" : "gui.magick.skills.affinity", freePoints(forPatron));
        g.drawString(font, label, bx + 2, by, GOLD, false);
        String progress = (int) xp + " / " + need;
        g.drawString(font, progress, bx + 298 - font.width(progress), by, DIM_GOLD, false);
        int barY = by + 11;
        g.blit(PANEL, bx, barY, 0, 240, 300, 7, 512, 256);
        int fillW = (int) (296 * Math.min(1f, xp / need));
        if (fillW > 0)
        {
            tint(g, c, 1f);
            g.blit(PANEL, bx + 2, barY + 2, 0, 249, fillW, 3, 512, 256);
            g.setColor(1f, 1f, 1f, 1f);
        }
        if (mx >= bx && mx < bx + 300 && my >= by && my < barY + 7)
            return List.of(Component.translatable(forPatron ? "gui.magick.skills.proximity_how" : "gui.magick.skills.affinity_how"));
        return tooltip;
    }

    /** Moldura dourada dupla com losangos nos cantos, como a do painel. */
    private static void frame(GuiGraphics g, int x0, int y0, int x1, int y1)
    {
        g.renderOutline(x0, y0, x1 - x0, y1 - y0, 0xFF120C18);
        g.renderOutline(x0 + 1, y0 + 1, x1 - x0 - 2, y1 - y0 - 2, 0xFF8A6A30);
        g.renderOutline(x0 + 2, y0 + 2, x1 - x0 - 4, y1 - y0 - 4, 0xFFE2C26A);
        g.renderOutline(x0 + 3, y0 + 3, x1 - x0 - 6, y1 - y0 - 6, 0xFF8A6A30);
        int[][] corners = {{x0 + 6, y0 + 6}, {x1 - 7, y0 + 6}, {x0 + 6, y1 - 7}, {x1 - 7, y1 - 7}};
        for (int[] k : corners)
            for (int d = 0; d <= 3; d++)
                g.fill(k[0] - (3 - d), k[1] - d, k[0] + (3 - d) + 1, k[1] - d + 1, 0xFFE2C26A);
        for (int[] k : corners)
            for (int d = 1; d <= 3; d++)
                g.fill(k[0] - (3 - d), k[1] + d, k[0] + (3 - d) + 1, k[1] + d + 1, 0xFFE2C26A);
    }

    private void tab(GuiGraphics g, int x, int y, Component label, boolean selected, boolean enabled)
    {
        g.blit(PANEL, x, y, 320, selected ? 70 : 88, 80, 16, 512, 256);
        int tc = !enabled ? 0x6A5C70 : selected ? LIGHT_GOLD : DIM_GOLD;
        g.drawString(font, label, x + (80 - font.width(label)) / 2, y + 4, tc, selected);
    }

    private List<Component> nodeTooltip(SkillTree.Node n, State s)
    {
        List<Component> lines = new ArrayList<>();
        SpellElement e = n.element();
        Component elName = e == null ? Component.empty() : e.displayName();
        int c = colorOf(n);
        lines.add(Component.translatable(n.nameKey()).withStyle(st -> st.withColor(c).withBold(true)));
        for (String part : Component.translatable(n.nameKey() + ".desc", elName).getString().split("\n"))
            lines.add(Component.literal(part).withStyle(ChatFormatting.GRAY));
        if (n.id().equals(SkillTree.CORE))
            return lines;
        MutableComponent cost = Component.translatable(n.patron() ? "gui.magick.skills.cost_proximity" : "gui.magick.skills.cost_affinity", n.cost());
        lines.add(cost.withStyle(st -> st.withColor(GOLD)));
        switch (s)
        {
            case OWNED -> lines.add(Component.translatable("gui.magick.skills.owned").withStyle(ChatFormatting.GREEN));
            case AVAILABLE -> lines.add(Component.translatable("gui.magick.skills.click").withStyle(ChatFormatting.YELLOW));
            case POOR -> lines.add(Component.translatable("gui.magick.skills.poor").withStyle(ChatFormatting.RED));
            case LOCKED ->
            {
                boolean missing = false;
                for (String req : n.requires())
                    if (!owned(req))
                    {
                        SkillTree.Node r = SkillTree.get(req);
                        if (r != null)
                        {
                            lines.add(Component.translatable("gui.magick.skills.requires", Component.translatable(r.nameKey()))
                                    .withStyle(ChatFormatting.RED));
                            missing = true;
                        }
                    }
                if (!missing)
                    lines.add(Component.translatable("gui.magick.skills.not_connected").withStyle(ChatFormatting.RED));
            }
        }
        return lines;
    }

    // ---------- entrada ----------

    @Override
    public boolean mouseClicked(double mx, double my, int button)
    {
        if (button == 0)
        {
            int tabsY = patronTab ? top + 9 : 11;
            if (inside(mx, my, width / 2 - 84, tabsY, 80, 16))
                return select(false);
            if (inside(mx, my, width / 2 + 4, tabsY, 80, 16))
                return select(true);
            if (patronTab)
            {
                SpellElement p = patron();
                if (p != null)
                    for (SkillTree.Node n : SkillTree.branch(SkillTree.patronBranch(p)))
                        if (Math.hypot(mx - left - W / 2.0 - n.x(), my - top - 84 - n.y()) <= 12)
                        {
                            tryUnlock(n);
                            return true;
                        }
            }
            else if (inWeb(mx, my))
            {
                pressed = true;
                dragging = false;
                pressX = mx;
                pressY = my;
                return true;
            }
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean mouseDragged(double mx, double my, int button, double dx, double dy)
    {
        if (pressed && !patronTab)
        {
            if (Math.hypot(mx - pressX, my - pressY) > 3)
                dragging = true;
            if (dragging)
            {
                panX -= dx / zoom;
                panY -= dy / zoom;
                clampPan();
            }
            return true;
        }
        return super.mouseDragged(mx, my, button, dx, dy);
    }

    @Override
    public boolean mouseReleased(double mx, double my, int button)
    {
        if (pressed && button == 0)
        {
            pressed = false;
            if (!dragging && !patronTab && inWeb(mx, my))
            {
                double wx = worldX(mx), wy = worldY(my);
                for (SkillTree.Node n : SkillTree.web())
                {
                    if (hidden(n))
                        continue;
                    double r = n.size() == 0 ? 7 : n.size() == 1 ? 11 : 14;
                    if (Math.hypot(wx - n.x(), wy - n.y()) <= r + 1)
                    {
                        tryUnlock(n);
                        break;
                    }
                }
            }
            dragging = false;
            return true;
        }
        return super.mouseReleased(mx, my, button);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double delta)
    {
        if (patronTab || !inWeb(mx, my))
            return super.mouseScrolled(mx, my, delta);
        double wx = worldX(mx), wy = worldY(my);
        zoom = Math.max(fitZoom() * 0.9, Math.min(2.5, zoom * (delta > 0 ? 1.15 : 1 / 1.15)));
        // Mantém o ponto sob o mouse no lugar.
        panX = wx - (mx - cx()) / zoom;
        panY = wy - (my - cy()) / zoom;
        clampPan();
        return true;
    }

    private void clampPan()
    {
        panX = Math.max(-WEB_RADIUS, Math.min(WEB_RADIUS, panX));
        panY = Math.max(-WEB_RADIUS, Math.min(WEB_RADIUS, panY));
    }

    private void tryUnlock(SkillTree.Node n)
    {
        if (state(n) == State.AVAILABLE)
        {
            ModNetwork.CHANNEL.sendToServer(new UnlockSkillPacket(n.id()));
            click(1.3f);
        }
    }

    private boolean select(boolean patron)
    {
        patronTab = patron;
        click(1f);
        return true;
    }

    private void click(float pitch)
    {
        if (minecraft != null)
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, pitch));
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods)
    {
        if (SkillTreeInput.KEY.matches(key, scan))
        {
            onClose();
            return true;
        }
        return super.keyPressed(key, scan, mods);
    }

    private static boolean inside(double mx, double my, int x, int y, int w, int h)
    {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    private static int mix(int a, int b, float t)
    {
        t = Math.max(0, Math.min(1, t));
        int r = (int) (((a >> 16) & 255) * (1 - t) + ((b >> 16) & 255) * t);
        int gg = (int) (((a >> 8) & 255) * (1 - t) + ((b >> 8) & 255) * t);
        int bb = (int) ((a & 255) * (1 - t) + (b & 255) * t);
        return r << 16 | gg << 8 | bb;
    }
}

package com.yanonami.magick.client;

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
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * A árvore de habilidades (tecla K). Duas abas: o Livro (ramo da mana e um ramo por elemento, pagos com
 * Afinidade) e o Patrono (o ramo do patrono atual, pago com Proximidade). Clicar num nó disponível o libera.
 */
public class SkillTreeScreen extends Screen
{
    private static final int W = 320, H = 236, COL = 48, ROW = 27, NODE = 22;
    private static final int BOOK_COLOR = 0xB48CFF;

    /** Lembra a última aba e o último ramo abertos. */
    private static boolean patronTab;
    private static String bookBranch = "book";

    private int left, top;

    public SkillTreeScreen()
    {
        super(Component.translatable("gui.magick.skills.title"));
    }

    @Override
    protected void init()
    {
        left = (width - W) / 2;
        top = (height - H) / 2;
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }

    // ---------- o que está aberto ----------

    private @Nullable SpellElement patron()
    {
        return PatronClient.state() == PatronData.State.NONE ? null : PatronClient.element();
    }

    private String branch()
    {
        if (patronTab)
        {
            SpellElement p = patron();
            return p == null ? "" : SkillTree.patronBranch(p);
        }
        return bookBranch;
    }

    private int color()
    {
        if (patronTab)
        {
            SpellElement p = patron();
            return p == null ? BOOK_COLOR : p.glowColor();
        }
        SpellElement e = branchElement(bookBranch);
        return e == null ? BOOK_COLOR : e.glowColor();
    }

    private static @Nullable SpellElement branchElement(String branch)
    {
        for (SpellElement e : SpellElement.values())
            if (branch.equals(SkillTree.elementBranch(e)) || branch.equals(SkillTree.patronBranch(e)))
                return e;
        return null;
    }

    private int freePoints()
    {
        Set<String> nodes = ClientSkills.nodes();
        if (patronTab)
        {
            SpellElement p = patron();
            return p == null ? 0 : ClientSkills.proximityEarned() - Skills.spent(nodes, p);
        }
        return ClientSkills.affinityEarned() - Skills.spent(nodes, null);
    }

    private enum State { OWNED, AVAILABLE, POOR, LOCKED }

    private State state(SkillTree.Node n)
    {
        Set<String> nodes = ClientSkills.nodes();
        if (nodes.contains(n.id()))
            return State.OWNED;
        if (!nodes.containsAll(n.requires()))
            return State.LOCKED;
        return freePoints() >= n.cost() ? State.AVAILABLE : State.POOR;
    }

    // ---------- posições ----------

    private int nodeX(SkillTree.Node n)
    {
        return left + W / 2 + (n.col() - 2) * COL;
    }

    private int nodeY(SkillTree.Node n)
    {
        return top + (patronTab ? 74 : 84) + n.row() * ROW;
    }

    private int branchSlotX(int i)
    {
        return left + 10 + i * 27;
    }

    private List<String> bookBranches()
    {
        List<String> list = new ArrayList<>();
        list.add("book");
        for (SpellElement e : SpellElement.values())
            list.add(SkillTree.elementBranch(e));
        return list;
    }

    private ItemStack branchIcon(String branch)
    {
        SpellElement e = branchElement(branch);
        return e == null ? new ItemStack(ModItems.SPELLBOOK.get()) : new ItemStack(ModItems.essence(e));
    }

    // ---------- desenho ----------

    @Override
    public void render(GuiGraphics g, int mx, int my, float partialTick)
    {
        renderBackground(g);
        int c = color();
        g.fill(left - 1, top - 1, left + W + 1, top + H + 1, 0xFF000000 | dim(c, 0.55f));
        g.fill(left, top, left + W, top + H, 0xF0120E1A);
        g.fill(left, top, left + W, top + 1, 0xFF000000 | c);

        // Abas.
        tab(g, left + 8, top + 6, Component.translatable("gui.magick.skills.book"), !patronTab, BOOK_COLOR, mx, my);
        SpellElement p = patron();
        tab(g, left + 92, top + 6, Component.translatable("gui.magick.skills.patron"), patronTab,
                p == null ? 0x808080 : p.glowColor(), mx, my);

        List<Component> tooltip = null;
        if (!patronTab)
        {
            List<String> branches = bookBranches();
            for (int i = 0; i < branches.size(); i++)
            {
                String br = branches.get(i);
                int x = branchSlotX(i), y = top + 28;
                SpellElement e = branchElement(br);
                int bc = e == null ? BOOK_COLOR : e.glowColor();
                boolean sel = br.equals(bookBranch);
                g.fill(x, y, x + 22, y + 22, 0xFF000000 | (sel ? bc : dim(bc, 0.3f)));
                g.fill(x + 1, y + 1, x + 21, y + 21, sel ? 0xFF2A2236 : 0xFF1A1522);
                g.renderItem(branchIcon(br), x + 3, y + 3);
                if (mx >= x && mx < x + 22 && my >= y && my < y + 22)
                    tooltip = List.of(e == null ? Component.translatable("gui.magick.skills.branch.book")
                            : Component.translatable("gui.magick.skills.branch.element", e.displayName()));
            }
            SpellElement e = branchElement(bookBranch);
            Component title = e == null ? Component.translatable("gui.magick.skills.branch.book")
                    : Component.translatable("gui.magick.skills.branch.element", e.displayName());
            g.drawCenteredString(font, title.copy().withStyle(ChatFormatting.BOLD), left + W / 2, top + 58, 0xFF000000 | c);
            g.drawCenteredString(font, Component.translatable(e == null ? "gui.magick.skills.book_hint" : "gui.magick.skills.element_hint"),
                    left + W / 2, top + 69, 0xFF9A90AA);
        }
        else if (p == null)
        {
            g.drawCenteredString(font, Component.translatable("gui.magick.skills.no_patron"), left + W / 2, top + H / 2 - 4, 0xFFB0A8C0);
        }
        else
        {
            EntityType<?> type = Patrons.type(p);
            Component name = type == null ? p.displayName() : type.getDescription();
            g.drawCenteredString(font, Component.translatable("gui.magick.skills.branch.patron", name).withStyle(ChatFormatting.BOLD),
                    left + W / 2, top + 30, 0xFF000000 | c);
            g.drawCenteredString(font, Component.translatable("gui.magick.skills.patron_hint"), left + W / 2, top + 42, 0xFF9A90AA);
        }

        // A árvore: primeiro as linhas, depois os nós.
        List<SkillTree.Node> nodes = SkillTree.branch(branch());
        for (SkillTree.Node n : nodes)
            for (String req : n.requires())
            {
                SkillTree.Node from = SkillTree.get(req);
                if (from == null)
                    continue;
                boolean lit = ClientSkills.has(req);
                link(g, nodeX(from), nodeY(from), nodeX(n), nodeY(n), lit ? (ClientSkills.has(n.id()) ? c : dim(c, 0.6f)) : 0x3A3446);
            }
        long time = System.currentTimeMillis();
        for (SkillTree.Node n : nodes)
        {
            int x = nodeX(n) - NODE / 2, y = nodeY(n) - NODE / 2;
            State s = state(n);
            int border = switch (s)
            {
                case OWNED -> c;
                case AVAILABLE -> mix(c, 0xFFFFFF, 0.35f + 0.35f * (float) Math.sin(time / 180.0));
                case POOR -> dim(c, 0.55f);
                case LOCKED -> 0x3A3446;
            };
            int fill = s == State.OWNED ? dim(c, 0.45f) : s == State.LOCKED ? 0x16121C : 0x221C2C;
            g.fill(x - 1, y - 1, x + NODE + 1, y + NODE + 1, 0xFF000000 | border);
            g.fill(x + 1, y + 1, x + NODE - 1, y + NODE - 1, 0xFF000000 | fill);
            String numeral = numeral(n);
            if (numeral != null && !n.type().startsWith("ab"))
                g.drawCenteredString(font, numeral, x + NODE / 2, y + 7, s == State.LOCKED ? 0xFF6A6478 : 0xFFFFFFFF);
            else
            {
                g.renderItem(icon(n), x + 3, y + 3);
                if (numeral != null)
                {
                    g.pose().pushPose();
                    g.pose().translate(0, 0, 200);
                    g.drawString(font, numeral, x + NODE - 2 - font.width(numeral), y + NODE - 9, 0xFFFFFFFF);
                    g.pose().popPose();
                }
                if (s == State.LOCKED)
                {
                    g.pose().pushPose();
                    g.pose().translate(0, 0, 200);
                    g.fill(x + 1, y + 1, x + NODE - 1, y + NODE - 1, 0xA0100C16);
                    g.pose().popPose();
                }
            }
            if (mx >= x && mx < x + NODE && my >= y && my < y + NODE)
                tooltip = nodeTooltip(n, s);
        }

        // Pontos e barra até o próximo.
        boolean showBar = !patronTab || p != null;
        if (showBar)
        {
            float xp = patronTab ? ClientSkills.proximityXp() : ClientSkills.affinityXp();
            int earned = patronTab ? ClientSkills.proximityEarned() : ClientSkills.affinityEarned();
            int need = patronTab ? Skills.proximityNeed(earned) : Skills.affinityNeed(earned);
            int by = top + H - 22;
            Component label = Component.translatable(patronTab ? "gui.magick.skills.proximity" : "gui.magick.skills.affinity", freePoints());
            g.drawString(font, label, left + 10, by, 0xFFE8E0F0);
            int bx = left + 10, bw = W - 20, barY = by + 11;
            g.fill(bx, barY, bx + bw, barY + 5, 0xFF2A2236);
            g.fill(bx, barY, bx + (int) (bw * Math.min(1f, xp / need)), barY + 5, 0xFF000000 | c);
            String progress = (int) xp + " / " + need;
            g.drawString(font, progress, left + W - 10 - font.width(progress), by, 0xFF9A90AA);
            if (mx >= bx && mx < bx + bw && my >= by && my < barY + 5)
                tooltip = List.of(Component.translatable(patronTab ? "gui.magick.skills.proximity_how" : "gui.magick.skills.affinity_how"));
        }

        super.render(g, mx, my, partialTick);
        if (tooltip != null)
            g.renderTooltip(font, tooltip.stream().map(Component::getVisualOrderText).toList(), mx, my);
    }

    private void tab(GuiGraphics g, int x, int y, Component label, boolean selected, int c, int mx, int my)
    {
        int w = 80, h = 16;
        g.fill(x, y, x + w, y + h, 0xFF000000 | (selected ? c : dim(c, 0.35f)));
        g.fill(x + 1, y + 1, x + w - 1, y + h - (selected ? 0 : 1), selected ? 0xFF2A2236 : 0xFF181320);
        g.drawCenteredString(font, label, x + w / 2, y + 4, selected ? 0xFFFFFFFF : 0xFF9A90AA);
    }

    /** Ligação em "L": desce do pai até o meio, anda de lado e desce até o filho. */
    private static void link(GuiGraphics g, int x1, int y1, int x2, int y2, int color)
    {
        int c = 0xFF000000 | color, mid = (y1 + y2) / 2;
        g.fill(x1 - 1, Math.min(y1, mid), x1 + 1, Math.max(y1, mid) + 1, c);
        g.fill(Math.min(x1, x2) - 1, mid - 1, Math.max(x1, x2) + 1, mid + 1, c);
        g.fill(x2 - 1, Math.min(mid, y2), x2 + 1, Math.max(mid, y2), c);
    }

    private static @Nullable String numeral(SkillTree.Node n)
    {
        return switch (n.type())
        {
            case "grade2", "ab2" -> "II";
            case "grade3", "ab3" -> "III";
            case "ab1" -> "I";
            default -> null;
        };
    }

    private static ItemStack icon(SkillTree.Node n)
    {
        SpellElement e = n.element();
        Item item = switch (n.type())
        {
            case "mana1", "mana2", "mana3" -> ModItems.MANA_POTION.get();
            case "regen1", "regen2" -> Items.AMETHYST_SHARD;
            case "awaken" -> ModItems.SPELLBOOK.get();
            case "focus" -> e == null ? Items.BLAZE_POWDER : ModItems.essence(e);
            case "thrift" -> Items.LAPIS_LAZULI;
            case "haste" -> Items.CLOCK;
            case "mastery" -> Items.NETHER_STAR;
            case "aura" -> Items.GLOWSTONE_DUST;
            case "vigor" -> Items.GOLDEN_APPLE;
            case "fury" -> Items.IRON_SWORD;
            case "mount" -> Items.SADDLE;
            case "attune" -> Items.HEART_OF_THE_SEA;
            default ->
            {
                Item fragment = e == null ? null : Patrons.fragment(e);
                yield fragment != null ? fragment : Items.PAPER;
            }
        };
        return new ItemStack(item);
    }

    private List<Component> nodeTooltip(SkillTree.Node n, State s)
    {
        List<Component> lines = new ArrayList<>();
        SpellElement e = n.element();
        Component elName = e == null ? Component.empty() : e.displayName();
        int c = color();
        lines.add(Component.translatable(n.nameKey()).withStyle(st -> st.withColor(c).withBold(true)));
        String descKey = n.nameKey() + ".desc";
        for (String part : Component.translatable(descKey, elName).getString().split("\n"))
            lines.add(Component.literal(part).withStyle(ChatFormatting.GRAY));
        MutableComponent cost = Component.translatable(n.patron() ? "gui.magick.skills.cost_proximity" : "gui.magick.skills.cost_affinity", n.cost());
        lines.add(cost.withStyle(ChatFormatting.DARK_PURPLE));
        switch (s)
        {
            case OWNED -> lines.add(Component.translatable("gui.magick.skills.owned").withStyle(ChatFormatting.GREEN));
            case AVAILABLE -> lines.add(Component.translatable("gui.magick.skills.click").withStyle(ChatFormatting.YELLOW));
            case POOR -> lines.add(Component.translatable("gui.magick.skills.poor").withStyle(ChatFormatting.RED));
            case LOCKED ->
            {
                for (String req : n.requires())
                    if (!ClientSkills.has(req))
                    {
                        SkillTree.Node r = SkillTree.get(req);
                        if (r != null)
                            lines.add(Component.translatable("gui.magick.skills.requires", Component.translatable(r.nameKey()))
                                    .withStyle(ChatFormatting.RED));
                    }
            }
        }
        return lines;
    }

    // ---------- cliques ----------

    @Override
    public boolean mouseClicked(double mx, double my, int button)
    {
        if (button == 0)
        {
            if (inside(mx, my, left + 8, top + 6, 80, 16))
                return select(false);
            if (inside(mx, my, left + 92, top + 6, 80, 16))
                return select(true);
            if (!patronTab)
            {
                List<String> branches = bookBranches();
                for (int i = 0; i < branches.size(); i++)
                    if (inside(mx, my, branchSlotX(i), top + 28, 22, 22))
                    {
                        bookBranch = branches.get(i);
                        click(1f);
                        return true;
                    }
            }
            for (SkillTree.Node n : SkillTree.branch(branch()))
                if (inside(mx, my, nodeX(n) - NODE / 2, nodeY(n) - NODE / 2, NODE, NODE))
                {
                    if (state(n) == State.AVAILABLE)
                    {
                        ModNetwork.CHANNEL.sendToServer(new UnlockSkillPacket(n.id()));
                        click(1.3f);
                    }
                    return true;
                }
        }
        return super.mouseClicked(mx, my, button);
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

    private static int dim(int c, float f)
    {
        return mix(0, c, f);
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

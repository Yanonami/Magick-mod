package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.ManaPotionItem;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.spell.Spell;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellRecipes;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.PageButton;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Tela do Compêndio Arcano: um livro aberto com abas na lateral. A primeira aba (Fundamentos)
 * explica os blocos e itens básicos; depois há uma aba por elemento, com uma página dupla por magia:
 * à esquerda a arte, o custo e a descrição; à direita os ingredientes do ritual na Mesa Arcana.
 *
 * As abas de elemento são montadas a partir de {@link SpellRecipes}: toda magia nova com receita
 * aparece aqui sozinha. Só falta a descrição no arquivo de idioma ("guide.magick.<id do item>").
 */
public class GuideScreen extends Screen
{
    private static final int W = 292, H = 184;
    private static final int PAGE_W = 128;
    private static final int TAB_W = 26, TAB_H = 24;

    private static final int COVER = 0xFF4A2C1A, COVER_EDGE = 0xFF2A180C;
    private static final int PAPER = 0xFFF4EBD6, PAPER_SHADE = 0xFFE2D5B8;
    private static final int INK = 0xFF2B1D14, INK_SOFT = 0xFF6B5A48;
    private static final int SLOT = 0xFFC9B994, SLOT_EDGE = 0xFF8C7A5C;

    private final List<Tab> tabs = new ArrayList<>();
    private int tab;
    private int spread;
    private int left, top;
    private PageButton next, previous;
    private ItemStack hovered = ItemStack.EMPTY;

    private record Tab(Component name, ItemStack icon, int color, List<Spread> spreads) {}

    /** Uma página dupla: o que vai à esquerda e o que vai à direita. */
    private interface Spread
    {
        void left(GuiGraphics g, int x, int y, int mx, int my);

        void right(GuiGraphics g, int x, int y, int mx, int my);
    }

    public static void open()
    {
        Minecraft.getInstance().setScreen(new GuideScreen());
    }

    public GuideScreen()
    {
        super(Component.translatable("item.magick.arcane_compendium"));
    }

    @Override
    protected void init()
    {
        left = (width - W) / 2 + TAB_W / 2;
        top = (height - H) / 2;
        buildTabs();
        previous = addRenderableWidget(new PageButton(left + 14, top + H - 22, false, b -> turn(-1), true));
        next = addRenderableWidget(new PageButton(left + W - 37, top + H - 22, true, b -> turn(1), true));
        updateButtons();
    }

    // ---------- conteúdo ----------

    private void buildTabs()
    {
        tabs.clear();
        List<Spread> basics = new ArrayList<>();
        basics.add(textAndRecipe("welcome", "spellbook", ModItems.SPELLBOOK.get().getDefaultInstance()));
        basics.add(textAndRecipe("sorcery_table", "sorcery_table", ModItems.SORCERY_TABLE.get().getDefaultInstance()));
        basics.add(textAndRecipe("arcane_table", "arcane_table", ModItems.ARCANE_TABLE.get().getDefaultInstance()));
        basics.add(manaPotion());
        tabs.add(new Tab(Component.translatable("guide.magick.tab.basics"), ModItems.ARCANE_TABLE.get().getDefaultInstance(),
                0xD9A441, basics));

        for (SpellElement element : SpellElement.values())
        {
            List<Spread> spells = new ArrayList<>();
            for (SpellRecipes.Recipe recipe : SpellRecipes.all())
                if (recipe.element() == element)
                    spells.add(spell(recipe));
            if (!spells.isEmpty())
                tabs.add(new Tab(element.displayName(), SpellRecipes.all().stream()
                        .filter(r -> r.element() == element).findFirst().orElseThrow().result(), element.glowColor(), spells));
        }
        tab = Mth.clamp(tab, 0, tabs.size() - 1);
    }

    /** Página dos Fundamentos: título e texto à esquerda, receita de mesa de trabalho à direita. */
    private Spread textAndRecipe(String key, String recipeId, ItemStack icon)
    {
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, icon, x, y - 2, mx, my);
                g.drawString(font, Component.translatable("guide.magick." + key + ".title").withStyle(ChatFormatting.BOLD),
                        x + 20, y + 3, INK, false);
                g.drawWordWrap(font, Component.translatable("guide.magick." + key + ".text"), x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.crafting"), x, y);
                craftingGrid(g, ResourceLocation.fromNamespaceAndPath(Magick.MODID, recipeId), x + 10, y + 26, mx, my);
            }
        };
    }

    private Spread manaPotion()
    {
        ItemStack potion = ModItems.MANA_POTION.get().getDefaultInstance();
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, potion, x, y - 2, mx, my);
                g.drawString(font, Component.translatable("guide.magick.mana_potion.title").withStyle(ChatFormatting.BOLD),
                        x + 20, y + 3, INK, false);
                g.drawWordWrap(font, Component.translatable("guide.magick.mana_potion.text", ManaPotionItem.RESTORE),
                        x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.brewing"), x, y);
                int cy = y + 50;
                drawSlot(g, PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.AWKWARD), x + 14, cy, mx, my);
                g.drawString(font, "+", x + 38, cy + 5, INK, false);
                drawSlot(g, new ItemStack(Items.LAPIS_LAZULI), x + 48, cy, mx, my);
                arrow(g, x + 72, cy + 5);
                drawSlot(g, potion, x + 96, cy, mx, my);
            }
        };
    }

    /** Página de uma magia: arte e dados à esquerda, ritual da Mesa Arcana à direita. */
    private Spread spell(SpellRecipes.Recipe recipe)
    {
        ItemStack result = recipe.result();
        SpellPageItem page = (SpellPageItem) result.getItem();
        String id = ForgeRegistries.ITEMS.getKey(page).getPath();
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                g.drawString(font, result.getHoverName().copy().withStyle(ChatFormatting.BOLD), x, y, darken(page.getElement().glowColor()), false);
                g.drawString(font, Component.translatable("tooltip.magick.element", page.getElement().displayName()), x, y + 11, INK_SOFT, false);

                // A arte da página, sobre o papel da cor do elemento.
                int ax = x + 2, ay = y + 24;
                g.fill(ax - 2, ay - 2, ax + 50, ay + 50, 0xFF000000 | darken(page.getElement().paperColor()));
                g.fill(ax - 1, ay - 1, ax + 49, ay + 49, 0xFF000000 | page.getElement().paperColor());
                g.pose().pushPose();
                g.pose().translate(ax, ay, 0);
                g.pose().scale(0.75f, 0.75f, 1f);
                g.blit(page.getArt(), 0, 0, 0f, 0f, 64, 64, 64, 64);
                g.pose().popPose();

                Spell spell = page.getSpell();
                int ty = ay + 2;
                int tx = ax + 56;
                if (spell != null)
                {
                    g.drawWordWrap(font, Component.translatable("guide.magick.mana", spell.manaCost()), tx, ty, PAGE_W - 58, 0xFF2F55C8);
                    g.drawWordWrap(font, Component.translatable("guide.magick.cooldown",
                            String.format(Locale.ROOT, "%.1f", spell.cooldownTicks() / 20f)), tx, ty + 20, PAGE_W - 58, INK_SOFT);
                    if (spell.isChanneled())
                        g.drawWordWrap(font, Component.translatable("guide.magick.channeled"), tx, ty + 30, PAGE_W - 58,
                                darken(page.getElement().glowColor()));
                }
                String key = "guide.magick." + id;
                if (Language.getInstance().has(key))
                    g.drawWordWrap(font, Component.translatable(key), x, ay + 56, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.ritual"), x, y);
                // Ingredientes em círculo em volta da Mesa Arcana, e a página pronta embaixo.
                List<Ingredient> ingredients = recipe.ingredients();
                int cx = x + PAGE_W / 2 - 9, cy = y + 54;
                for (int i = 0; i < ingredients.size(); i++)
                {
                    double a = -Math.PI / 2 + i * Math.PI * 2 / ingredients.size();
                    drawSlot(g, cycle(ingredients.get(i)), cx + (int) Math.round(Math.cos(a) * 34),
                            cy + (int) Math.round(Math.sin(a) * 30), mx, my);
                }
                drawItem(g, ModItems.ARCANE_TABLE.get().getDefaultInstance(), cx + 1, cy + 1, mx, my);
                int ry = cy + 46;
                g.drawCenteredString(font, "\u2193", x + PAGE_W / 2, ry - 6, INK);
                drawSlot(g, result, cx, ry + 4, mx, my);
                g.drawWordWrap(font, Component.translatable("guide.magick.ritual_hint"), x, ry + 28, PAGE_W, INK_SOFT);
            }
        };
    }

    // ---------- desenho ----------

    @Override
    public void render(GuiGraphics g, int mx, int my, float partialTick)
    {
        renderBackground(g);
        hovered = ItemStack.EMPTY;
        drawTabs(g, mx, my);

        // Capa e as duas folhas.
        g.fill(left - 4, top - 4, left + W + 4, top + H + 4, COVER_EDGE);
        g.fill(left - 3, top - 3, left + W + 3, top + H + 3, COVER);
        g.fill(left + 4, top + 4, left + W / 2 - 1, top + H - 4, PAPER);
        g.fill(left + W / 2 + 1, top + 4, left + W - 4, top + H - 4, PAPER);
        g.fill(left + W / 2 - 4, top + 4, left + W / 2 - 1, top + H - 4, PAPER_SHADE);
        g.fill(left + W / 2 + 1, top + 4, left + W / 2 + 4, top + H - 4, PAPER_SHADE);
        // Fita da cor da aba atual.
        Tab current = tabs.get(tab);
        g.fill(left + W / 2 - 1, top - 3, left + W / 2 + 1, top + H + 3, 0xFF000000 | current.color());

        Spread s = current.spreads().get(spread);
        s.left(g, left + 12, top + 12, mx, my);
        s.right(g, left + W / 2 + 8, top + 12, mx, my);

        Component pageInfo = Component.literal((spread + 1) + " / " + current.spreads().size());
        g.drawCenteredString(font, pageInfo, left + W / 2, top + H + 8, 0xFFFFFFFF);

        super.render(g, mx, my, partialTick);

        if (!hovered.isEmpty())
            g.renderTooltip(font, hovered, mx, my);
        else
        {
            int hoveredTab = tabAt(mx, my);
            if (hoveredTab >= 0)
                g.renderTooltip(font, tabs.get(hoveredTab).name(), mx, my);
        }
    }

    private void drawTabs(GuiGraphics g, int mx, int my)
    {
        for (int i = 0; i < tabs.size(); i++)
        {
            Tab t = tabs.get(i);
            boolean selected = i == tab;
            int x = left - TAB_W - (selected ? 6 : 2), y = tabY(i);
            g.fill(x, y, left, y + TAB_H, COVER_EDGE);
            g.fill(x + 1, y + 1, left, y + TAB_H - 1, 0xFF000000 | (selected ? t.color() : darken(t.color())));
            g.renderItem(t.icon(), x + 5, y + 4);
        }
    }

    private int tabY(int i)
    {
        return top + 6 + i * (TAB_H + 3);
    }

    private int tabAt(double mx, double my)
    {
        for (int i = 0; i < tabs.size(); i++)
        {
            int y = tabY(i);
            if (mx >= left - TAB_W - 6 && mx < left && my >= y && my < y + TAB_H)
                return i;
        }
        return -1;
    }

    private void header(GuiGraphics g, Component text, int x, int y)
    {
        g.drawCenteredString(font, text.copy().withStyle(ChatFormatting.BOLD), x + PAGE_W / 2, y + 2, INK);
        g.fill(x + 8, y + 13, x + PAGE_W - 8, y + 14, SLOT_EDGE);
    }

    /** Grade 3x3 de uma receita da mesa de trabalho, lida do jogo (então sempre bate com a receita real). */
    private void craftingGrid(GuiGraphics g, ResourceLocation id, int x, int y, int mx, int my)
    {
        Recipe<?> recipe = minecraft.level == null ? null : minecraft.level.getRecipeManager().byKey(id).orElse(null);
        if (recipe == null)
            return;
        List<Ingredient> ingredients = recipe.getIngredients();
        int w = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 3;
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 3; col++)
            {
                int i = row * w + col;
                ItemStack stack = col < w && i < ingredients.size() ? cycle(ingredients.get(i)) : ItemStack.EMPTY;
                drawSlot(g, stack, x + col * 19, y + row * 19, mx, my);
            }
        arrow(g, x + 62, y + 24);
        drawSlot(g, recipe.getResultItem(minecraft.level.registryAccess()), x + 86, y + 19, mx, my);
    }

    private void arrow(GuiGraphics g, int x, int y)
    {
        g.drawString(font, "\u2192", x + 4, y, INK, false);
    }

    private void drawSlot(GuiGraphics g, ItemStack stack, int x, int y, int mx, int my)
    {
        g.fill(x, y, x + 18, y + 18, SLOT_EDGE);
        g.fill(x + 1, y + 1, x + 18, y + 18, SLOT);
        drawItem(g, stack, x + 1, y + 1, mx, my);
    }

    private void drawItem(GuiGraphics g, ItemStack stack, int x, int y, int mx, int my)
    {
        if (stack.isEmpty())
            return;
        g.renderItem(stack, x, y);
        if (mx >= x && mx < x + 16 && my >= y && my < y + 16)
            hovered = stack;
    }

    /** Ingredientes com várias opções (qualquer muda, qualquer flor...) alternam a cada segundo. */
    private static ItemStack cycle(Ingredient ingredient)
    {
        ItemStack[] items = ingredient.getItems();
        if (items.length == 0)
            return ItemStack.EMPTY;
        return items[(int) (Util.getMillis() / 1000 % items.length)];
    }

    private static int darken(int color)
    {
        int r = (color >> 16 & 0xFF) * 6 / 10, g = (color >> 8 & 0xFF) * 6 / 10, b = (color & 0xFF) * 6 / 10;
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    // ---------- navegação ----------

    @Override
    public boolean mouseClicked(double mx, double my, int button)
    {
        int clicked = tabAt(mx, my);
        if (clicked >= 0 && clicked != tab)
        {
            tab = clicked;
            spread = 0;
            updateButtons();
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1f));
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean keyPressed(int key, int scan, int modifiers)
    {
        if (key == 262) // seta direita
        {
            turn(1);
            return true;
        }
        if (key == 263) // seta esquerda
        {
            turn(-1);
            return true;
        }
        return super.keyPressed(key, scan, modifiers);
    }

    private void turn(int direction)
    {
        int count = tabs.get(tab).spreads().size();
        spread = Mth.clamp(spread + direction, 0, count - 1);
        updateButtons();
    }

    private void updateButtons()
    {
        if (next == null)
            return;
        int count = tabs.get(tab).spreads().size();
        previous.visible = spread > 0;
        next.visible = spread < count - 1;
    }
}

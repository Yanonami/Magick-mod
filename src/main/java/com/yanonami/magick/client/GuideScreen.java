package com.yanonami.magick.client;

import com.yanonami.magick.registry.ModEntities;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.registry.ModBlocks;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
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

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Tela do Compêndio Arcano: um livro aberto que começa num sumário. Os temas (Blocos, Magias, Mobs)
 * são post-its na borda direita e levam ao sumário de cada um; em Magias e Mobs, cada elemento é um
 * capítulo com uma página sobre o elemento e links para as magias (arte, custo, ritual na Mesa Arcana)
 * ou criaturas dele. A seta na borda esquerda (ou o botão direito, ou Backspace) volta para onde se estava.
 *
 * Os capítulos de magia são montados a partir de {@link SpellRecipes}: toda magia nova com receita
 * aparece aqui sozinha. Só falta a descrição no arquivo de idioma ("guide.magick.<id do item>").
 */
public class GuideScreen extends Screen
{
    private static final int W = 292, H = 184;
    private static final int PAGE_W = 128;
    private static final int COVER = 0xFF4A2C1A, COVER_EDGE = 0xFF2A180C;
    private static final int PAPER = 0xFFF4EBD6, PAPER_SHADE = 0xFFE2D5B8;
    private static final int INK = 0xFF2B1D14, INK_SOFT = 0xFF6B5A48;
    private static final int SLOT = 0xFFC9B994, SLOT_EDGE = 0xFF8C7A5C;

    private int spread;
    private int left, top;
    /** Onde o texto das folhas tem de acabar (acima das setas de virar a página). */
    private int bottom;
    private PageButton next, previous;
    private ItemStack hovered = ItemStack.EMPTY;

    /** Uma página dupla: o que vai à esquerda e o que vai à direita. */
    private interface Spread
    {
        void left(GuiGraphics g, int x, int y, int mx, int my);

        void right(GuiGraphics g, int x, int y, int mx, int my);
    }

    /** O que está aberto: as páginas duplas que as setas folheiam, a cor da fita e o tema (post-it) a que pertence. */
    private record View(List<Spread> spreads, int color, int topic) {}

    /** Tema (post-it na borda direita): leva ao sumário dele. */
    private record Topic(Component name, ItemStack icon, int color, View index) {}

    /** Linha de sumário: ícone, nome e para onde leva. */
    private record Link(ItemStack icon, Component name, int color, Runnable open) {}

    /** Área clicável de um link desenhado neste quadro. */
    private record Hit(int x0, int y0, int x1, int y1, Runnable open) {}

    /** Onde se estava antes de seguir um link (para a seta de voltar). */
    private record Place(View view, int spread) {}

    /** Uma criatura do Compêndio, para agrupar por elemento. */
    private record MobPage(SpellElement element, ItemStack egg, Component name, Spread spread) {}

    private final List<Topic> topics = new ArrayList<>();
    private final ArrayDeque<Place> history = new ArrayDeque<>();
    private final List<Hit> hits = new ArrayList<>();
    private View home, view;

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
        left = (width - W) / 2;
        top = (height - H) / 2;
        if (home == null)
            buildBook();
        previous = addRenderableWidget(new PageButton(left + 14, top + H - 22, false, b -> turn(-1), true));
        next = addRenderableWidget(new PageButton(left + W - 37, top + H - 22, true, b -> turn(1), true));
        updateButtons();
    }

    // ---------- conteúdo ----------

    private void buildBook()
    {
        topics.clear();

        // Blocos.
        ItemStack sorcery = ModItems.SORCERY_TABLE.get().getDefaultInstance(), arcane = ModItems.ARCANE_TABLE.get().getDefaultInstance();
        View blockPages = new View(List.of(textAndRecipe("sorcery_table", "sorcery_table", sorcery),
                textAndRecipe("arcane_table", "arcane_table", arcane)), 0xD9A441, 0);
        View blocks = new View(List.of(index("guide.magick.tab.blocks", "guide.magick.blocks.text", List.of(
                new Link(sorcery, sorcery.getHoverName(), 0x8C6A4A, to(blockPages, 0)),
                new Link(arcane, arcane.getHoverName(), 0xD9A441, to(blockPages, 1))))), 0xD9A441, 0);
        topics.add(new Topic(Component.translatable("guide.magick.tab.blocks"), arcane, 0xD9A441, blocks));

        // Magias: o livro e a poção, e um capítulo por elemento (página do elemento com links para as magias dele).
        ItemStack book = ModItems.SPELLBOOK.get().getDefaultInstance(), potion = ModItems.MANA_POTION.get().getDefaultInstance();
        View basics = new View(List.of(textAndRecipe("welcome", "spellbook", book), manaPotion()), 0x6A7FD0, 1);
        List<Link> spellLinks = new ArrayList<>();
        spellLinks.add(new Link(book, book.getHoverName(), 0x6A7FD0, to(basics, 0)));
        spellLinks.add(new Link(potion, potion.getHoverName(), 0x6A7FD0, to(basics, 1)));
        for (SpellElement element : SpellElement.values())
        {
            List<SpellRecipes.Recipe> recipes = SpellRecipes.all().stream().filter(r -> r.element() == element).toList();
            if (recipes.isEmpty())
                continue;
            ItemStack essence = ModItems.essence(element).getDefaultInstance();
            List<Spread> pages = new ArrayList<>();
            pages.add(essence(element));
            recipes.forEach(r -> pages.add(spell(r)));
            View spells = new View(pages, element.glowColor(), 1);
            List<Link> links = new ArrayList<>();
            links.add(new Link(essence, essence.getHoverName(), element.glowColor(), to(spells, 0)));
            for (int i = 0; i < recipes.size(); i++)
                links.add(new Link(recipes.get(i).result(), recipes.get(i).result().getHoverName(), element.glowColor(), to(spells, i + 1)));
            // A magia que Velmorath deixa cair não tem receita: entra no capítulo da Luz como página de texto.
            if (element == SpellElement.LIGHT)
            {
                ItemStack pillars = ModItems.VELMORATH_PILLARS_PAGE.get().getDefaultInstance();
                pages.add(textPage(pillars, "velmorath_pillars"));
                links.add(new Link(pillars, pillars.getHoverName(), element.glowColor(), to(spells, pages.size() - 1)));
            }
            View chapter = new View(List.of(elementPage(element, Component.translatable("guide.magick.tab.spells"), links)), element.glowColor(), 1);
            spellLinks.add(new Link(recipes.get(0).result(), element.displayName(), element.glowColor(), to(chapter, 0)));
        }
        View spellIndex = new View(List.of(index("guide.magick.tab.spells", "guide.magick.spells.text", spellLinks)), 0x6A7FD0, 1);
        topics.add(new Topic(Component.translatable("guide.magick.tab.spells"), book, 0x6A7FD0, spellIndex));

        // Mobs: um capítulo por elemento (página do elemento com links para as criaturas dele).
        List<MobPage> mobs = new ArrayList<>();
        mobs.add(mob(ModItems.SOUP_GOLEM_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SOUP_GOLEM.get(), "soup_golem", SpellElement.FIRE));
        mobs.add(mob(ModItems.PAN_SPIDER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.PAN_SPIDER.get(), "pan_spider", SpellElement.FIRE, 62));
        mobs.add(mob(ModItems.FURNACE_KNIGHT_SPAWN_EGG.get().getDefaultInstance(), ModEntities.FURNACE_KNIGHT.get(), "furnace_knight", SpellElement.FIRE, 38));
        mobs.add(mob(ModItems.PALE_KRAKEN_SPAWN_EGG.get().getDefaultInstance(), ModEntities.PALE_KRAKEN.get(), "pale_kraken", SpellElement.WATER, 11, 90f, 22));
        mobs.add(mob(ModItems.FROG_WANDERER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.FROG_WANDERER.get(), "frog_wanderer", SpellElement.WATER, 52));
        mobs.add(mob(ModItems.SHADOW_MAW_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SHADOW_MAW.get(), "shadow_maw", SpellElement.DEATH, 44, 30f, 0));
        mobs.add(mob(ModItems.SHADOW_ALPHA_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SHADOW_ALPHA.get(), "shadow_alpha", SpellElement.DEATH, 26, 40f, 0));
        mobs.add(mob(ModItems.INK_KNIGHT_SPAWN_EGG.get().getDefaultInstance(), ModEntities.INK_KNIGHT.get(), "ink_knight", SpellElement.DEATH, 34));
        mobs.add(mob(ModItems.CARNIVOROUS_DRYAD_SPAWN_EGG.get().getDefaultInstance(), ModEntities.CARNIVOROUS_DRYAD.get(), "carnivorous_dryad", SpellElement.NATURE, 38));
        mobs.add(mob(ModItems.GROVE_KNIGHT_SPAWN_EGG.get().getDefaultInstance(), ModEntities.GROVE_KNIGHT.get(), "grove_knight", SpellElement.NATURE, 24, 35f, 0));
        mobs.add(mob(ModItems.TOME_GOLEM_SPAWN_EGG.get().getDefaultInstance(), ModEntities.TOME_GOLEM.get(), "tome_golem", SpellElement.GRAVITY, 27, 20f, 0));
        mobs.add(mob(ModItems.BLADE_PENITENT_SPAWN_EGG.get().getDefaultInstance(), ModEntities.BLADE_PENITENT.get(), "blade_penitent", SpellElement.GRAVITY, 30));
        mobs.add(mob(ModItems.CANINE_SISTER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.CANINE_SISTER.get(), "canine_sister", SpellElement.LIGHT, 40));
        mobs.add(mob(ModItems.WANDERING_LANTERN_SPAWN_EGG.get().getDefaultInstance(), ModEntities.WANDERING_LANTERN.get(), "wandering_lantern", SpellElement.LIGHT, 62));
        mobs.add(mob(ModItems.STILT_REAPER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.STILT_REAPER.get(), "stilt_reaper", SpellElement.AIR, 22));
        mobs.add(mob(ModItems.APPLE_JESTER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.APPLE_JESTER.get(), "apple_jester", SpellElement.AIR, 50));
        mobs.add(mob(ModItems.FROST_CAT_SPAWN_EGG.get().getDefaultInstance(), ModEntities.FROST_CAT.get(), "frost_cat", SpellElement.ICE, 40, 40f, 0));
        mobs.add(mob(ModItems.THUNDER_BARD_SPAWN_EGG.get().getDefaultInstance(), ModEntities.THUNDER_BARD.get(), "thunder_bard", SpellElement.LIGHTNING, 28, 20f, 0));
        mobs.add(mob(ModItems.MOSS_COLOSSUS_SPAWN_EGG.get().getDefaultInstance(), ModEntities.MOSS_COLOSSUS.get(), "moss_colossus", SpellElement.EARTH, 21, 25f, 0));
        mobs.add(mob(ModItems.GEODE_TORTOISE_SPAWN_EGG.get().getDefaultInstance(), ModEntities.GEODE_TORTOISE.get(), "geode_tortoise", SpellElement.EARTH, 30));
        mobs.add(mob(ModItems.MOLE_SAPPER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.MOLE_SAPPER.get(), "mole_sapper", SpellElement.EARTH, 30));
        mobs.add(mob(ModItems.SPARK_FERRET_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SPARK_FERRET.get(), "spark_ferret", SpellElement.LIGHTNING, 44));
        mobs.add(mob(ModItems.STORM_JELLY_SPAWN_EGG.get().getDefaultInstance(), ModEntities.STORM_JELLY.get(), "storm_jelly", SpellElement.LIGHTNING, 28));
        mobs.add(mob(ModItems.RIME_WRAITH_SPAWN_EGG.get().getDefaultInstance(), ModEntities.RIME_WRAITH.get(), "rime_wraith", SpellElement.ICE, 28));
        mobs.add(mob(ModItems.GLACIER_RAM_SPAWN_EGG.get().getDefaultInstance(), ModEntities.GLACIER_RAM.get(), "glacier_ram", SpellElement.ICE, 28));
        mobs.add(mob(ModItems.REEF_CRAB_SPAWN_EGG.get().getDefaultInstance(), ModEntities.REEF_CRAB.get(), "reef_crab", SpellElement.WATER, 40));
        mobs.add(mob(ModItems.ORBIT_MOTH_SPAWN_EGG.get().getDefaultInstance(), ModEntities.ORBIT_MOTH.get(), "orbit_moth", SpellElement.GRAVITY, 40));
        mobs.add(mob(ModItems.SPORE_SHAMBLER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SPORE_SHAMBLER.get(), "spore_shambler", SpellElement.NATURE, 24));
        mobs.add(mob(ModItems.SUN_STAG_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SUN_STAG.get(), "sun_stag", SpellElement.LIGHT, 24));
        mobs.add(mob(ModItems.KITE_SERPENT_SPAWN_EGG.get().getDefaultInstance(), ModEntities.KITE_SERPENT.get(), "kite_serpent", SpellElement.AIR, 30));
        mobs.add(mob(ModItems.EMBER_SALAMANDER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.EMBER_SALAMANDER.get(), "ember_salamander", SpellElement.FIRE, 36));
        mobs.add(mob(ModItems.ABYSS_ANGLER_SPAWN_EGG.get().getDefaultInstance(), ModEntities.ABYSS_ANGLER.get(), "abyss_angler", SpellElement.WATER, 26));
        mobs.add(mob(ModItems.BOULDER_ARMADILLO_SPAWN_EGG.get().getDefaultInstance(), ModEntities.BOULDER_ARMADILLO.get(), "boulder_armadillo", SpellElement.EARTH, 34));
        mobs.add(mob(ModItems.THUNDER_CROW_SPAWN_EGG.get().getDefaultInstance(), ModEntities.THUNDER_CROW.get(), "thunder_crow", SpellElement.LIGHTNING, 34));
        mobs.add(mob(ModItems.FROST_BEETLE_SPAWN_EGG.get().getDefaultInstance(), ModEntities.FROST_BEETLE.get(), "frost_beetle", SpellElement.ICE, 34));
        mobs.add(mob(ModItems.VOID_SNAIL_SPAWN_EGG.get().getDefaultInstance(), ModEntities.VOID_SNAIL.get(), "void_snail", SpellElement.GRAVITY, 28));
        mobs.add(mob(ModItems.GRAVE_VULTURE_SPAWN_EGG.get().getDefaultInstance(), ModEntities.GRAVE_VULTURE.get(), "grave_vulture", SpellElement.DEATH, 30));
        mobs.add(mob(ModItems.MOSS_BOAR_SPAWN_EGG.get().getDefaultInstance(), ModEntities.MOSS_BOAR.get(), "moss_boar", SpellElement.NATURE, 28));
        mobs.add(mob(ModItems.GLASS_SENTINEL_SPAWN_EGG.get().getDefaultInstance(), ModEntities.GLASS_SENTINEL.get(), "glass_sentinel", SpellElement.LIGHT, 22));
        mobs.add(mob(ModItems.SKY_RAY_SPAWN_EGG.get().getDefaultInstance(), ModEntities.SKY_RAY.get(), "sky_ray", SpellElement.AIR, 22));
        mobs.add(mob(ModItems.VELMORATH_SPAWN_EGG.get().getDefaultInstance(), ModEntities.VELMORATH.get(), "velmorath", SpellElement.GRAVITY, 11));
        mobs.add(mob(ModItems.POMPOM_SPAWN_EGG.get().getDefaultInstance(), ModEntities.POMPOM.get(), "pompom", SpellElement.DEATH, 14));
        List<Link> mobLinks = new ArrayList<>();
        for (SpellElement element : SpellElement.values())
        {
            List<MobPage> found = mobs.stream().filter(m -> m.element() == element).toList();
            if (found.isEmpty())
                continue;
            View pages = new View(found.stream().map(MobPage::spread).toList(), element.glowColor(), 2);
            List<Link> links = new ArrayList<>();
            for (int i = 0; i < found.size(); i++)
                links.add(new Link(found.get(i).egg(), found.get(i).name(), element.glowColor(), to(pages, i)));
            View chapter = new View(List.of(elementPage(element, Component.translatable("guide.magick.tab.creatures"), links)), element.glowColor(), 2);
            mobLinks.add(new Link(ModItems.essence(element).getDefaultInstance(), element.displayName(), element.glowColor(), to(chapter, 0)));
        }
        ItemStack egg = ModItems.SOUP_GOLEM_SPAWN_EGG.get().getDefaultInstance();
        View mobIndex = new View(List.of(index("guide.magick.tab.mobs", "guide.magick.mobs.text", mobLinks)), 0xC06A3A, 2);
        topics.add(new Topic(Component.translatable("guide.magick.tab.mobs"), egg, 0xC06A3A, mobIndex));

        // Rituais: o de retorno (trazer o patrono caído de volta) e o de sacrifício (trocar de patrono),
        // cada um com o desenho da construção e as peças.
        ItemStack altar = ModItems.PATRON_ALTAR.get().getDefaultInstance(), rune = ModItems.RUNE_STONE.get().getDefaultInstance(),
                runeCorner = ModItems.RUNE_STONE_CORNER.get().getDefaultInstance(), pillar = ModItems.RUNE_PILLAR.get().getDefaultInstance(),
                dagger = ModItems.SACRIFICIAL_DAGGER.get().getDefaultInstance(), sacAltar = ModItems.SACRIFICIAL_ALTAR.get().getDefaultInstance(),
                brazier = ModItems.SOUL_BRAZIER.get().getDefaultInstance(), bloodstone = ModItems.BLOODSTONE.get().getDefaultInstance();
        ItemStack dragonEgg = new ItemStack(Items.DRAGON_EGG), netherStar = new ItemStack(Items.NETHER_STAR), ticket = ModItems.THEATER_TICKET.get().getDefaultInstance(),
                obsidian = new ItemStack(Items.CRYING_OBSIDIAN), rod = new ItemStack(Items.END_ROD);
        List<Spread> rPages = new ArrayList<>();
        List<Link> rLinks = new ArrayList<>();
        Object[][] ritualEntries = {
                {ritual("patron_ritual", altar, patronPieces(), altar, rune, runeCorner, pillar), altar, Component.translatable("guide.magick.patron_ritual.title"), 0xE0601C},
                {textAndRecipe("patron_altar", "patron_altar", altar), altar, altar.getHoverName(), 0xE0601C},
                {textAndRecipe("rune_stone", "rune_stone", rune), rune, rune.getHoverName(), 0x5C5668},
                {textAndRecipe("rune_stone_corner", "rune_stone_corner", runeCorner), runeCorner, runeCorner.getHoverName(), 0x5C5668},
                {textAndRecipe("rune_pillar", "rune_pillar", pillar), pillar, pillar.getHoverName(), 0x5C5668},
                {ritual("sacrifice_ritual", sacAltar, sacrificePieces(), sacAltar, brazier, bloodstone, dagger), sacAltar, Component.translatable("guide.magick.sacrifice_ritual.title"), 0xB0242E},
                {textAndRecipe("sacrificial_altar", "sacrificial_altar", sacAltar), sacAltar, sacAltar.getHoverName(), 0xB0242E},
                {textAndRecipe("soul_brazier", "soul_brazier", brazier), brazier, brazier.getHoverName(), 0x3AC8E0},
                {textAndRecipe("bloodstone", "bloodstone", bloodstone), bloodstone, bloodstone.getHoverName(), 0x8A1018},
                {textAndRecipe("sacrificial_dagger", "sacrificial_dagger", dagger), dagger, dagger.getHoverName(), 0x8A5AC8},
                {ritual("velmorath_ritual", dragonEgg, velmorathPieces(), sacAltar, brazier, bloodstone, obsidian, rod, dragonEgg), dragonEgg, Component.translatable("guide.magick.velmorath_ritual.title"), 0x5A2BD0},
                {ritual("quorvath_ritual", netherStar, quorvathPieces(), sacAltar, brazier, bloodstone, netherStar), netherStar, Component.translatable("guide.magick.quorvath_ritual.title"), 0xB0122A},
                {textAndRecipe("theater_ticket", "theater_ticket", ticket), ticket, Component.translatable("guide.magick.theater_ticket.title"), 0xB0182C}};
        View ritualPages = new View(rPages, 0xB0242E, 3);
        for (int i = 0; i < ritualEntries.length; i++)
        {
            rPages.add((Spread) ritualEntries[i][0]);
            rLinks.add(new Link((ItemStack) ritualEntries[i][1], (Component) ritualEntries[i][2], (int) ritualEntries[i][3], to(ritualPages, i)));
        }
        View rituals = new View(List.of(index("guide.magick.tab.rituals", "guide.magick.rituals.text", rLinks)), 0xB0242E, 3);
        topics.add(new Topic(Component.translatable("guide.magick.tab.rituals"), altar, 0xB0242E, rituals));

        // Patronos: como conquistá-los e uma página para cada um (com o fragmento como ícone).
        List<Spread> patronPages = new ArrayList<>();
        List<Link> patronLinks = new ArrayList<>();
        ItemStack fireFragment = ModItems.FIRE_PATRON_FRAGMENT.get().getDefaultInstance();
        patronPages.add(textPage(fireFragment, "patron_conquest"));
        patronPages.add(textPage(new ItemStack(ModItems.SPELLBOOK.get()), "skill_trees"));
        patronLinks.add(new Link(fireFragment, Component.translatable("guide.magick.patron_conquest.title"), 0xE8B830, to(null, 0)));
        // A Bússola de Patronos (logo depois da conquista e das árvores; os links contam com isso).
        ItemStack compass = ModItems.PATRON_COMPASS.get().getDefaultInstance();
        patronPages.add(textPage(compass, "patron_compass"));
        patronLinks.add(new Link(compass, Component.translatable("guide.magick.patron_compass.title"), 0xE0B050, null));
        Object[][] patrons = {
                {ModEntities.FIRE_PATRON.get(), "fire_patron", SpellElement.FIRE, ModItems.FIRE_PATRON_FRAGMENT.get()},
                {ModEntities.WATER_PATRON.get(), "water_patron", SpellElement.WATER, ModItems.WATER_PATRON_FRAGMENT.get()},
                {ModEntities.EARTH_PATRON.get(), "earth_patron", SpellElement.EARTH, ModItems.EARTH_PATRON_FRAGMENT.get()},
                {ModEntities.LIGHTNING_PATRON.get(), "lightning_patron", SpellElement.LIGHTNING, ModItems.LIGHTNING_PATRON_FRAGMENT.get()},
                {ModEntities.ICE_PATRON.get(), "ice_patron", SpellElement.ICE, ModItems.ICE_PATRON_FRAGMENT.get()},
                {ModEntities.GRAVITY_PATRON.get(), "gravity_patron", SpellElement.GRAVITY, ModItems.GRAVITY_PATRON_FRAGMENT.get()},
                {ModEntities.DEATH_PATRON.get(), "death_patron", SpellElement.DEATH, ModItems.DEATH_PATRON_FRAGMENT.get()},
                {ModEntities.NATURE_PATRON.get(), "nature_patron", SpellElement.NATURE, ModItems.NATURE_PATRON_FRAGMENT.get()},
                {ModEntities.LIGHT_PATRON.get(), "light_patron", SpellElement.LIGHT, ModItems.LIGHT_PATRON_FRAGMENT.get()},
                {ModEntities.AIR_PATRON.get(), "air_patron", SpellElement.AIR, ModItems.AIR_PATRON_FRAGMENT.get()}};
        for (Object[] p : patrons)
        {
            @SuppressWarnings("unchecked")
            EntityType<? extends LivingEntity> type = (EntityType<? extends LivingEntity>) p[0];
            SpellElement element = (SpellElement) p[2];
            patronPages.add(creature(type, (String) p[1], element, 36, 35f, 0));
            patronLinks.add(new Link(((net.minecraft.world.item.Item) p[3]).getDefaultInstance(), type.getDescription(), element.glowColor(), null));
        }
        // Quorvath, o Devorador: o pacto dos dez fragmentos e o grimório dos mortos.
        ItemStack star = new ItemStack(net.minecraft.world.item.Items.NETHER_STAR);
        patronPages.add(textPage(star, "quorvath"));
        patronLinks.add(new Link(star, ModEntities.QUORVATH.get().getDescription(), 0xB0122A, null));
        View patronView = new View(patronPages, 0xE8B830, 4);
        for (int i = 0; i < patronLinks.size(); i++)
        {
            Link l = patronLinks.get(i);
            patronLinks.set(i, new Link(l.icon(), l.name(), l.color(), to(patronView, i == 0 ? 0 : i + 1)));
        }
        View patronIndex = new View(List.of(index("guide.magick.tab.patrons", "guide.magick.patrons.text", patronLinks)), 0xE8B830, 4);
        topics.add(new Topic(Component.translatable("guide.magick.tab.patrons"), fireFragment, 0xE8B830, patronIndex));

        // Expansões de Domínio: a página de abertura e uma por elemento (o ícone é a essência do elemento).
        List<Spread> domainPages = new ArrayList<>();
        List<Link> domainLinks = new ArrayList<>();
        ItemStack domainIcon = new ItemStack(net.minecraft.world.item.Items.ENDER_EYE);
        domainPages.add(textPage(domainIcon, "domains"));
        domainLinks.add(new Link(domainIcon, Component.translatable("guide.magick.domains.title"), 0xB070FF, null));
        for (SpellElement element : SpellElement.values())
        {
            ItemStack icon = ModItems.essence(element).getDefaultInstance();
            domainPages.add(textPage(icon, "domain_" + element.id()));
            domainLinks.add(new Link(icon, com.yanonami.magick.domain.Domains.name(element), element.glowColor(), null));
        }
        View domainView = new View(domainPages, 0xB070FF, 7);
        for (int i = 0; i < domainLinks.size(); i++)
        {
            Link l = domainLinks.get(i);
            domainLinks.set(i, new Link(l.icon(), l.name(), l.color(), to(domainView, i)));
        }
        topics.add(new Topic(Component.translatable("guide.magick.tab.domains"), domainIcon, 0xB070FF,
                new View(List.of(index("guide.magick.tab.domains", "guide.magick.domains.index", domainLinks)), 0xB070FF, 7)));

        // Armaduras: um capítulo por elemento, com o minério (e a fundição) e o conjunto de armadura.
        List<Link> armorLinks = new ArrayList<>();
        ItemStack armorIcon = ItemStack.EMPTY;
        for (SpellElement element : SpellElement.values())
        {
            com.yanonami.magick.armor.Metal metal = com.yanonami.magick.armor.Metal.of(element);
            com.yanonami.magick.armor.ArmorSet set = com.yanonami.magick.armor.ArmorSet.of(element);
            ItemStack ore = com.yanonami.magick.registry.ModMetals.ORE_ITEMS.get(metal).get().getDefaultInstance();
            List<Spread> pages = new ArrayList<>();
            pages.add(textAndRecipe(metal.ore(), metal.ingot() + "_from_smelting_raw", ore));
            ItemStack chest = ItemStack.EMPTY;
            if (set != null)
            {
                chest = com.yanonami.magick.registry.ModMetals.ARMOR.get(set).get(net.minecraft.world.item.ArmorItem.Type.CHESTPLATE).get().getDefaultInstance();
                pages.add(textAndRecipe(set.id, set.id + "_chestplate", chest));
                if (armorIcon.isEmpty())
                    armorIcon = chest;
            }
            List<com.yanonami.magick.armor.Relic> relics = java.util.Arrays.stream(com.yanonami.magick.armor.Relic.values()).filter(r -> r.element == element).toList();
            int relicPage = pages.size();
            for (com.yanonami.magick.armor.Relic relic : relics)
                pages.add(textAndRecipe(relic.id, relic.id, com.yanonami.magick.registry.ModMetals.RELICS.get(relic).get().getDefaultInstance()));
            int jewelPage = pages.size();
            for (com.yanonami.magick.jewel.JewelKind kind : com.yanonami.magick.jewel.JewelKind.values())
            {
                String jid = metal.id + "_" + kind.id;
                pages.add(textAndRecipe(jid, jid, ModItems.jewel(kind, element).getDefaultInstance()));
            }
            View armorPages = new View(pages, element.glowColor(), 5);
            List<Link> links = new ArrayList<>();
            links.add(new Link(ore, ore.getHoverName(), element.glowColor(), to(armorPages, 0)));
            if (set != null)
                links.add(new Link(chest, Component.translatable("guide.magick." + set.id + ".title"), element.glowColor(), to(armorPages, 1)));
            for (int i = 0; i < relics.size(); i++)
            {
                ItemStack relic = com.yanonami.magick.registry.ModMetals.RELICS.get(relics.get(i)).get().getDefaultInstance();
                links.add(new Link(relic, relic.getHoverName(), element.glowColor(), to(armorPages, relicPage + i)));
            }
            for (com.yanonami.magick.jewel.JewelKind kind : com.yanonami.magick.jewel.JewelKind.values())
            {
                ItemStack jewel = ModItems.jewel(kind, element).getDefaultInstance();
                links.add(new Link(jewel, jewel.getHoverName(), element.glowColor(), to(armorPages, jewelPage + kind.ordinal())));
            }
            View chapter = new View(List.of(elementPage(element, Component.translatable("guide.magick.tab.armor"), links)), element.glowColor(), 5);
            armorLinks.add(new Link(set != null ? chest : ore, element.displayName(), element.glowColor(), to(chapter, 0)));
        }
        View armorIndex = new View(List.of(index("guide.magick.tab.armor", "guide.magick.armor.text", armorLinks)), 0x8C8AA0, 5);
        topics.add(new Topic(Component.translatable("guide.magick.tab.armor"), armorIcon, 0x8C8AA0, armorIndex));

        // Arcana: a linhagem do jogador, o espelho, o portão e o acordo com o demônio.
        ItemStack mirror = ModItems.ARCANE_MIRROR.get().getDefaultInstance(), forbidden = ModItems.VULKHAR_HAND_PAGE.get().getDefaultInstance();
        View arcanaPages = new View(List.of(arcanaPage(mirror), textAndRecipe("arcane_mirror", "arcane_mirror", mirror),
                textPage(new ItemStack(net.minecraft.world.item.Items.IRON_BARS), "inner_seal"), textPage(forbidden, "forbidden_pact")), 0x9A1A2A, 6);
        com.yanonami.magick.arcana.Arcana mine = com.yanonami.magick.client.arcana.ClientArcana.arcana();
        View arcanaIndex = new View(List.of(index("guide.magick.tab.arcana", "guide.magick.arcana.text", List.of(
                new Link(mine != null ? ModItems.essence(mine.element).getDefaultInstance() : mirror,
                        mine != null ? Component.translatable("gui.magick.arcana.badge", mine.displayName()) : Component.translatable("guide.magick.arcana_info.title"),
                        0x9A1A2A, to(arcanaPages, 0)),
                new Link(mirror, mirror.getHoverName(), 0x8A86B8, to(arcanaPages, 1)),
                new Link(new ItemStack(net.minecraft.world.item.Items.IRON_BARS), Component.translatable("guide.magick.inner_seal.title"), 0x5C5668, to(arcanaPages, 2)),
                new Link(forbidden, Component.translatable("guide.magick.forbidden_pact.title"), 0xB01010, to(arcanaPages, 3))))), 0x9A1A2A, 6);
        topics.add(new Topic(Component.translatable("guide.magick.tab.arcana"), mirror, 0x9A1A2A, arcanaIndex));

        // Armas: uma página por arma arcana, na ordem dos elementos.
        List<Spread> weaponPages = new ArrayList<>();
        List<Link> weaponLinks = new ArrayList<>();
        View weaponView = new View(weaponPages, 0xB8465A, 7);
        for (com.yanonami.magick.weapon.ArcaneWeapon weapon : com.yanonami.magick.weapon.ArcaneWeapon.values())
        {
            ItemStack stack = com.yanonami.magick.registry.ModWeapons.WEAPONS.get(weapon).get().getDefaultInstance();
            weaponLinks.add(new Link(stack, stack.getHoverName(), weapon.element.glowColor(), to(weaponView, weaponPages.size())));
            weaponPages.add(textAndRecipe(weapon.id, weapon.id, stack));
        }
        View weaponIndex = new View(List.of(index("guide.magick.tab.weapons", "guide.magick.weapons.text", weaponLinks)), 0xB8465A, 7);
        topics.add(new Topic(Component.translatable("guide.magick.tab.weapons"), weaponLinks.get(0).icon(), 0xB8465A, weaponIndex));

        // Início: o sumário com os temas.
        List<Link> contents = new ArrayList<>();
        for (int i = 0; i < topics.size(); i++)
        {
            int topic = i;
            contents.add(new Link(topics.get(i).icon(), topics.get(i).name(), topics.get(i).color(), () -> openTopic(topic)));
        }
        home = new View(List.of(index("item.magick.arcane_compendium", "guide.magick.home.text", contents)), 0x6A7FD0, -1);
        view = home;
        spread = 0;
    }

    /** Ação de um link: abre a página dupla {@code page} da vista, lembrando de onde veio. */
    private Runnable to(View target, int page)
    {
        return () -> {
            history.push(new Place(view, spread));
            view = target;
            spread = page;
            updateButtons();
        };
    }

    private void openTopic(int topic)
    {
        history.clear();
        history.push(new Place(home, 0));
        view = topics.get(topic).index();
        spread = 0;
        updateButtons();
    }

    private void back()
    {
        if (history.isEmpty())
            return;
        Place place = history.pop();
        view = place.view();
        spread = place.spread();
        updateButtons();
    }

    private MobPage mob(ItemStack egg, EntityType<? extends LivingEntity> type, String key, SpellElement element)
    {
        return new MobPage(element, egg, type.getDescription(), creature(type, key, element));
    }

    private MobPage mob(ItemStack egg, EntityType<? extends LivingEntity> type, String key, SpellElement element, int size)
    {
        return new MobPage(element, egg, type.getDescription(), creature(type, key, element, size));
    }

    private MobPage mob(ItemStack egg, EntityType<? extends LivingEntity> type, String key, SpellElement element, int size, float yaw, int lift)
    {
        return new MobPage(element, egg, type.getDescription(), creature(type, key, element, size, yaw, lift));
    }

    /** Sumário: título e texto à esquerda; à direita, a lista de links. */
    private Spread index(String titleKey, String textKey, List<Link> links)
    {
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable(titleKey), x, y);
                wrap(g, Component.translatable(textKey), x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.contents"), x, y);
                links(g, links, x, y + 20, mx, my);
            }
        };
    }

    /** Página de um elemento: o que ele é à esquerda; à direita, links para as magias ou criaturas dele. */
    private Spread elementPage(SpellElement element, Component listTitle, List<Link> links)
    {
        ItemStack essence = ModItems.essence(element).getDefaultInstance();
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, essence, x, y - 2, mx, my);
                fit(g, element.displayName().copy().withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, darken(element.glowColor()), false);
                g.fill(x, y + 17, x + PAGE_W, y + 18, 0xFF000000 | element.glowColor());
                wrap(g, Component.translatable("guide.magick.element." + element.name().toLowerCase(Locale.ROOT)), x, y + 24, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, listTitle, x, y);
                links(g, links, x, y + 20, mx, my);
            }
        };
    }

    /** Lista de links no estilo de sumário: ícone, nome, pontilhado e número; o nome muda de cor com o mouse em cima. */
    private void links(GuiGraphics g, List<Link> links, int x, int y, int mx, int my)
    {
        // Lista comprida demais para a folha: encolhe tudo por igual.
        float s = Math.min(1f, (bottom - y) / (links.size() * 12f));
        if (s < 1f)
        {
            g.pose().pushPose();
            g.pose().translate(x, y, 0);
            g.pose().scale(s, s, 1f);
            List<Hit> before = new ArrayList<>(hits);
            hits.clear();
            linkRows(g, links, 0, 0, Math.round(PAGE_W / s), (int) Math.floor((mx - x) / s), (int) Math.floor((my - y) / s));
            g.pose().popPose();
            List<Hit> mine = new ArrayList<>(hits);
            hits.clear();
            hits.addAll(before);
            for (Hit h : mine)
                hits.add(new Hit(x + Math.round(h.x0() * s), y + Math.round(h.y0() * s), x + Math.round(h.x1() * s), y + Math.round(h.y1() * s), h.open()));
            return;
        }
        linkRows(g, links, x, y, PAGE_W, mx, my);
    }

    private void linkRows(GuiGraphics g, List<Link> links, int x, int y, int pageW, int mx, int my)
    {
        for (int i = 0; i < links.size(); i++)
        {
            Link link = links.get(i);
            int ry = y + i * 12;
            boolean over = mx >= x && mx < x + pageW && my >= ry && my < ry + 12;
            int color = over ? darken(link.color()) : INK;
            String number = String.valueOf(i + 1);
            String name = font.plainSubstrByWidth(link.name().getString(), pageW - 22 - font.width(number));
            smallItem(g, link.icon(), x, ry);
            g.drawString(font, name, x + 15, ry + 2, color, false);
            int dotsEnd = x + pageW - font.width(number) - 2;
            for (int d = x + 17 + font.width(name); d < dotsEnd; d += 3)
                g.fill(d, ry + 9, d + 1, ry + 10, over ? color : INK_SOFT);
            g.drawString(font, number, x + pageW - font.width(number), ry + 2, color, false);
            if (over)
                g.fill(x + 15, ry + 11, x + 15 + font.width(name), ry + 12, color);
            hits.add(new Hit(x, ry, x + pageW, ry + 12, link.open()));
        }
    }

    /** Primeira página de cada elemento: o item do elemento (pedido em todo ritual dele) e a receita. */
    private Spread essence(SpellElement element)
    {
        ItemStack item = ModItems.essence(element).getDefaultInstance();
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, item, x, y - 2, mx, my);
                fit(g, item.getHoverName().copy().withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, darken(element.glowColor()), false);
                wrap(g, Component.translatable("guide.magick.essence.text", item.getHoverName(), element.displayName()),
                        x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.crafting"), x, y);
                craftingGrid(g, ForgeRegistries.ITEMS.getKey(item.getItem()), x + 10, y + 26, mx, my);
            }
        };
    }

    /** Página de criatura: nome, modelo 3D (segue o mouse) e onde vive à esquerda; comportamento à direita. */
    private Spread creature(EntityType<? extends LivingEntity> type, String key, SpellElement element)
    {
        return creature(type, key, element, 70, 0f, 0);
    }

    private Spread creature(EntityType<? extends LivingEntity> type, String key, SpellElement element, int size)
    {
        return creature(type, key, element, size, 0f, 0);
    }

    /**
     * Igual, com o tamanho do modelo na página (para as criaturas grandes caberem no quadro), um giro
     * extra (em graus; 90 mostra de perfil as criaturas compridas) e quanto subir o modelo no quadro.
     */
    private Spread creature(EntityType<? extends LivingEntity> type, String key, SpellElement element, int size, float yaw, int lift)
    {
        return new Spread()
        {
            private LivingEntity preview;

            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                fit(g, type.getDescription().copy().withStyle(ChatFormatting.BOLD), x, y, PAGE_W, darken(element.glowColor()), false);
                g.drawString(font, Component.translatable("tooltip.magick.element", element.displayName()), x, y + 11, INK_SOFT, false);
                if (preview == null && minecraft != null && minecraft.level != null)
                {
                    preview = type.create(minecraft.level);
                    if (preview instanceof com.yanonami.magick.entity.PaleKrakenEntity kraken)
                        kraken.setGuidePreview();
                }
                int cx = x + PAGE_W / 2, cy = y + 104 - lift;
                g.fill(x + 14, y + 26, x + PAGE_W - 14, y + 110, 0x22000000 | (element.paperColor() & 0xFFFFFF));
                if (preview != null)
                    renderFollowingMouse(g, cx, cy, size, cx - mx, cy - 50 - my, yaw, preview);
                wrap(g, Component.translatable("guide.magick." + key + ".where"), x, y + 116, PAGE_W, INK_SOFT);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.behavior"), x, y);
                wrap(g, Component.translatable("guide.magick." + key + ".text"), x, y + 22, PAGE_W, INK);
            }
        };
    }

    /** Como o InventoryScreen.renderEntityInInventoryFollowsMouse, com um giro extra do corpo. */
    private static void renderFollowingMouse(GuiGraphics g, int x, int y, int scale, float dx, float dy, float yaw, LivingEntity entity)
    {
        float ax = (float) Math.atan(dx / 40f), ay = (float) Math.atan(dy / 40f);
        org.joml.Quaternionf pose = new org.joml.Quaternionf().rotateZ(Mth.PI);
        org.joml.Quaternionf camera = new org.joml.Quaternionf().rotateX(ay * 20f * Mth.DEG_TO_RAD);
        pose.mul(camera);
        float bodyRot = entity.yBodyRot, yRot = entity.getYRot(), xRot = entity.getXRot(), headO = entity.yHeadRotO, head = entity.yHeadRot;
        entity.yBodyRot = 180f + ax * 20f + yaw;
        entity.setYRot(180f + ax * 40f + yaw);
        entity.setXRot(-ay * 20f);
        entity.yHeadRot = entity.getYRot();
        entity.yHeadRotO = entity.getYRot();
        InventoryScreen.renderEntityInInventory(g, x, y, scale, pose, camera, entity);
        entity.yBodyRot = bodyRot;
        entity.setYRot(yRot);
        entity.setXRot(xRot);
        entity.yHeadRotO = headO;
        entity.yHeadRot = head;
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
                fit(g, Component.translatable("guide.magick." + key + ".title").withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, INK, false);
                wrap(g, Component.translatable("guide.magick." + key + ".text"), x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick.crafting"), x, y);
                craftingGrid(g, ResourceLocation.fromNamespaceAndPath(Magick.MODID, recipeId), x + 10, y + 26, mx, my);
            }
        };
    }

    /** Um bloco da maquete de um ritual: posição em relação ao altar (y para cima) e o estado. */
    private record Piece(int x, int y, int z, BlockState state) {}

    /** Giro da maquete arrastada com o mouse (somado ao giro sozinho) e a inclinação. */
    private float dragYaw, dragPitch;
    private int[] modelBox = new int[4];

    private static List<Piece> sacrificePieces()
    {
        List<Piece> p = new ArrayList<>();
        p.add(new Piece(0, 0, 0, ModBlocks.SACRIFICIAL_ALTAR.get().defaultBlockState()));
        for (int[] b : com.yanonami.magick.patron.SacrificeRitual.BRAZIERS)
            p.add(new Piece(b[0], 0, b[1], ModBlocks.SOUL_BRAZIER.get().defaultBlockState().setValue(com.yanonami.magick.block.SoulBrazierBlock.LIT, true)));
        for (int[] s : com.yanonami.magick.patron.SacrificeRitual.STONES)
            p.add(new Piece(s[0], 0, s[1], ModBlocks.BLOODSTONE.get().defaultBlockState()));
        return p;
    }

    private static List<Piece> patronPieces()
    {
        List<Piece> p = new ArrayList<>();
        p.add(new Piece(0, 0, 0, ModBlocks.PATRON_ALTAR.get().defaultBlockState()));
        for (int[] r : com.yanonami.magick.patron.PatronRitual.RING)
        {
            boolean corner = com.yanonami.magick.patron.PatronRitual.isCorner(r[0], r[1]);
            BlockState s = (corner ? ModBlocks.RUNE_STONE_CORNER : ModBlocks.RUNE_STONE).get().defaultBlockState()
                    .setValue(com.yanonami.magick.block.RuneStoneBlock.TURN, com.yanonami.magick.patron.PatronRitual.expectedTurn(r[0], r[1]))
                    .setValue(com.yanonami.magick.block.RuneStoneBlock.LIT, true);
            p.add(new Piece(r[0], 0, r[1], s));
            if (corner)
                p.add(new Piece(r[0], 1, r[1], ModBlocks.RUNE_PILLAR.get().defaultBlockState()));
        }
        return p;
    }

    private static List<Piece> velmorathPieces()
    {
        List<Piece> p = sacrificePieces();
        int k = com.yanonami.magick.boss.VelmorathRitual.PILLAR;
        for (int[] c : new int[][] {{-k, -k}, {k, -k}, {k, k}, {-k, k}})
        {
            p.add(new Piece(c[0], 0, c[1], Blocks.CRYING_OBSIDIAN.defaultBlockState()));
            p.add(new Piece(c[0], 1, c[1], Blocks.CRYING_OBSIDIAN.defaultBlockState()));
            p.add(new Piece(c[0], 2, c[1], Blocks.END_ROD.defaultBlockState()));
        }
        return p;
    }

    private static List<Piece> quorvathPieces()
    {
        List<Piece> p = sacrificePieces();
        int k = com.yanonami.magick.devourer.QuorvathRitual.COLUMN;
        for (int[] c : new int[][] {{0, -k}, {k, 0}, {0, k}, {-k, 0}})
        {
            p.add(new Piece(c[0], 0, c[1], ModBlocks.BLOODSTONE.get().defaultBlockState()));
            p.add(new Piece(c[0], 1, c[1], ModBlocks.BLOODSTONE.get().defaultBlockState()));
            p.add(new Piece(c[0], 2, c[1], ModBlocks.SOUL_BRAZIER.get().defaultBlockState().setValue(com.yanonami.magick.block.SoulBrazierBlock.LIT, true)));
        }
        return p;
    }

    /**
     * Página de um ritual: explicação à esquerda; à direita, a maquete 3D da construção (gira sozinha e com o mouse
     * arrastado), as peças (nome ao passar o mouse) e uma legenda curta.
     */
    private Spread ritual(String key, ItemStack icon, List<Piece> pieces, ItemStack... parts)
    {
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, icon, x, y - 2, mx, my);
                fit(g, Component.translatable("guide.magick." + key + ".title").withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, INK, false);
                wrap(g, Component.translatable("guide.magick." + key + ".text"), x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick." + key + ".layout"), x, y);
                int bx = x + 4, by = y + 17, bw = PAGE_W - 8, bh = 86;
                g.fill(bx - 1, by - 1, bx + bw + 1, by + bh + 1, 0xFF2B1D14);
                g.fill(bx, by, bx + bw, by + bh, 0xFF3A2E28);
                modelBox = new int[] {bx, by, bx + bw, by + bh};
                g.enableScissor(bx, by, bx + bw, by + bh);
                structure(g, pieces, bx + bw / 2, by + bh / 2 + 4, Math.min(bw, bh));
                g.disableScissor();
                int sx = x + (PAGE_W - parts.length * 21 + 3) / 2;
                for (int i = 0; i < parts.length; i++)
                    drawSlot(g, parts[i], sx + i * 21, by + bh + 4, mx, my);
                wrap(g, Component.translatable("guide.magick." + key + ".legend"), x, by + bh + 25, PAGE_W, INK_SOFT);
            }
        };
    }

    /** A maquete: os blocos de verdade (com os modelos do jogo), girando, centrada em (cx, cy) dentro de "box" pixels. */
    private void structure(GuiGraphics g, List<Piece> pieces, int cx, int cy, int box)
    {
        int minX = 0, maxX = 0, minY = 0, maxY = 0, minZ = 0, maxZ = 0;
        for (Piece p : pieces)
        {
            minX = Math.min(minX, p.x()); maxX = Math.max(maxX, p.x());
            minY = Math.min(minY, p.y()); maxY = Math.max(maxY, p.y());
            minZ = Math.min(minZ, p.z()); maxZ = Math.max(maxZ, p.z());
        }
        float span = Math.max(maxX - minX, maxZ - minZ) + 1;
        float s = box / (span * 1.3f + (maxY - minY + 1) * 0.5f);
        float yaw = (System.currentTimeMillis() % 36000L) / 100f + dragYaw;
        PoseStack ps = g.pose();
        ps.pushPose();
        ps.translate(cx, cy, 150);
        ps.scale(s, -s, s);
        ps.mulPose(Axis.XP.rotationDegrees(30 + dragPitch));
        ps.mulPose(Axis.YP.rotationDegrees(yaw));
        ps.translate(-(minX + maxX + 1) / 2f, -(minY + maxY + 1) / 2f, -(minZ + maxZ + 1) / 2f);
        Lighting.setupFor3DItems();
        var blocks = Minecraft.getInstance().getBlockRenderer();
        MultiBufferSource.BufferSource buffers = g.bufferSource();
        // Um chão de lajotas escuras por baixo, para dar noção de onde cada peça fica.
        BlockState floor = Blocks.DEEPSLATE_TILES.defaultBlockState();
        for (int x = minX; x <= maxX; x++)
            for (int z = minZ; z <= maxZ; z++)
            {
                ps.pushPose();
                ps.translate(x, minY - 1, z);
                blocks.renderSingleBlock(floor, ps, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
                ps.popPose();
            }
        for (Piece p : pieces)
        {
            ps.pushPose();
            ps.translate(p.x(), p.y(), p.z());
            blocks.renderSingleBlock(p.state(), ps, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
            ps.popPose();
        }
        g.flush();
        ps.popPose();
    }

    @Override
    public boolean mouseDragged(double mx, double my, int button, double dx, double dy)
    {
        if (button == 0 && mx >= modelBox[0] && mx < modelBox[2] && my >= modelBox[1] && my < modelBox[3])
        {
            dragYaw += (float) dx * 2f;
            dragPitch = Mth.clamp(dragPitch + (float) dy * 1.5f, -25f, 55f);
            return true;
        }
        return super.mouseDragged(mx, my, button, dx, dy);
    }

    /** Página só de texto: "guide.magick.<key>.title/.text" à esquerda e ".title2/.text2" à direita. */
    /** A Arcana: o que é (esquerda) e a do jogador, com o bônus e o acordo (direita). */
    private Spread arcanaPage(ItemStack icon)
    {
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, icon, x, y - 2, mx, my);
                fit(g, Component.translatable("guide.magick.arcana_info.title").withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, INK, false);
                wrap(g, Component.translatable("guide.magick.arcana_info.text"), x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                com.yanonami.magick.arcana.Arcana a = com.yanonami.magick.client.arcana.ClientArcana.arcana();
                header(g, Component.translatable("guide.magick.arcana_info.yours"), x, y);
                if (a == null)
                    return;
                drawItem(g, ModItems.essence(a.element).getDefaultInstance(), x, y + 20, mx, my);
                fit(g, Component.translatable("arcana.magick." + a.id).withStyle(ChatFormatting.BOLD), x + 20, y + 25, PAGE_W - 20, INK, false);
                wrap(g, a.description(), x, y + 44, PAGE_W, INK);
                int ty = y + 50 + font.wordWrapHeight(a.description(), PAGE_W);
                boolean pact = com.yanonami.magick.client.arcana.ClientArcana.pact();
                wrap(g, Component.translatable("gui.magick.arcana.bonus", Math.round((com.yanonami.magick.arcana.ArcanaData.BLOOD_BONUS
                        + (pact ? com.yanonami.magick.arcana.ArcanaData.PACT_BONUS : 0)) * 100)), x, ty, PAGE_W, INK);
                ty += 22;
                wrap(g, Component.translatable("guide.magick.arcana_info.demon", Component.translatable("arcana.magick." + a.id + ".demon")), x, ty, PAGE_W, INK);
                ty += 22;
                wrap(g, pact ? Component.translatable("gui.magick.arcana.pact_yes", Component.translatable("arcana.magick." + a.id + ".demon"))
                        : Component.translatable("gui.magick.arcana.pact_no"), x, ty, PAGE_W, pact ? 0x8A1010 : INK);
            }
        };
    }

    private Spread textPage(ItemStack icon, String key)
    {
        return new Spread()
        {
            @Override
            public void left(GuiGraphics g, int x, int y, int mx, int my)
            {
                drawItem(g, icon, x, y - 2, mx, my);
                fit(g, Component.translatable("guide.magick." + key + ".title").withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, INK, false);
                wrap(g, Component.translatable("guide.magick." + key + ".text"), x, y + 22, PAGE_W, INK);
            }

            @Override
            public void right(GuiGraphics g, int x, int y, int mx, int my)
            {
                header(g, Component.translatable("guide.magick." + key + ".title2"), x, y);
                wrap(g, Component.translatable("guide.magick." + key + ".text2"), x, y + 22, PAGE_W, INK);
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
                fit(g, Component.translatable("guide.magick.mana_potion.title").withStyle(ChatFormatting.BOLD), x + 20, y + 3, PAGE_W - 20, INK, false);
                wrap(g, Component.translatable("guide.magick.mana_potion.text", ManaPotionItem.RESTORE),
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
                fit(g, result.getHoverName().copy().withStyle(ChatFormatting.BOLD), x, y, PAGE_W, darken(page.getElement().glowColor()), false);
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
                    wrap(g, Component.translatable("guide.magick.mana", spell.manaCost()), tx, ty, PAGE_W - 58, 0xFF2F55C8);
                    wrap(g, Component.translatable("guide.magick.cooldown",
                            String.format(Locale.ROOT, "%.1f", spell.cooldownTicks() / 20f)), tx, ty + 20, PAGE_W - 58, INK_SOFT);
                    if (spell.isChanneled())
                        wrap(g, Component.translatable("guide.magick.channeled"), tx, ty + 30, PAGE_W - 58,
                                darken(page.getElement().glowColor()));
                }
                String key = "guide.magick." + id;
                if (Language.getInstance().has(key))
                    wrap(g, Component.translatable(key), x, ay + 56, PAGE_W, INK);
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
                wrap(g, Component.translatable("guide.magick.ritual_hint"), x, ry + 28, PAGE_W, INK_SOFT);
            }
        };
    }

    // ---------- desenho ----------

    @Override
    public void render(GuiGraphics g, int mx, int my, float partialTick)
    {
        renderBackground(g);
        hovered = ItemStack.EMPTY;
        hits.clear();

        // Capa e as duas folhas.
        g.fill(left - 4, top - 4, left + W + 4, top + H + 4, COVER_EDGE);
        g.fill(left - 3, top - 3, left + W + 3, top + H + 3, COVER);
        g.fill(left + 4, top + 4, left + W / 2 - 1, top + H - 4, PAPER);
        g.fill(left + W / 2 + 1, top + 4, left + W - 4, top + H - 4, PAPER);
        g.fill(left + W / 2 - 4, top + 4, left + W / 2 - 1, top + H - 4, PAPER_SHADE);
        g.fill(left + W / 2 + 1, top + 4, left + W / 2 + 4, top + H - 4, PAPER_SHADE);
        // Fita da cor do que está aberto.
        g.fill(left + W / 2 - 1, top - 3, left + W / 2 + 1, top + H + 3, 0xFF000000 | view.color());
        drawTabs(g, mx, my);

        bottom = top + H - 24;
        Spread s = view.spreads().get(spread);
        s.left(g, left + 12, top + 12, mx, my);
        s.right(g, left + W / 2 + 8, top + 12, mx, my);

        if (view.spreads().size() > 1)
        {
            String pageInfo = (spread + 1) + " / " + view.spreads().size();
            g.drawString(font, pageInfo, left + W * 3 / 4 - font.width(pageInfo) / 2, top + H - 17, INK_SOFT, false);
        }

        super.render(g, mx, my, partialTick);

        if (!hovered.isEmpty())
            g.renderTooltip(font, hovered, mx, my);
        else if (topicAt(mx, my) >= 0)
            g.renderTooltip(font, topics.get(topicAt(mx, my)).name(), mx, my);
        else if (overBack(mx, my))
            g.renderTooltip(font, Component.translatable("guide.magick.back"), mx, my);
    }

    // Post-its: os temas saem da folha direita (ponta de seta); a seta de voltar sai da folha esquerda.
    private static final int TOPIC_H = 20, TOPIC_OUT = 20, BACK_H = 20, BACK_OUT = 18;

    private void drawTabs(GuiGraphics g, int mx, int my)
    {
        int hoveredTopic = topicAt(mx, my);
        for (int i = 0; i < topics.size(); i++)
        {
            Topic t = topics.get(i);
            boolean open = i == view.topic();
            int out = TOPIC_OUT + (open ? 5 : i == hoveredTopic ? 2 : 0);
            int y = topicY(i);
            ribbonSide(g, left + W - 9, left + W + out, y, TOPIC_H, true, open ? t.color() : darken(t.color()));
            g.renderItem(t.icon(), left + W + out - 17, y + 2);
        }
        if (!history.isEmpty())
        {
            int out = BACK_OUT + (overBack(mx, my) ? 3 : 0), y = top + 12;
            ribbonSide(g, left + 9, left - out, y, BACK_H, true, 0x6A7FD0);
            // Seta branca apontando para a esquerda.
            int ax = left - out + 3, ay = y + BACK_H / 2;
            for (int i = 0; i < 5; i++)
                g.fill(ax + i, ay - i, ax + i + 1, ay + i + 1, 0xFFFFFFFF);
            g.fill(ax + 2, ay - 1, ax + 12, ay + 1, 0xFFFFFFFF);
        }
    }

    /** Ícone de item a 3/4 do tamanho (12 px). */
    private static void smallItem(GuiGraphics g, ItemStack stack, float x, float y)
    {
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(0.75f, 0.75f, 1f);
        g.renderItem(stack, 0, 0);
        g.pose().popPose();
    }

    /**
     * Fita deitada: começa dentro da folha (em {@code inner}) e sai do livro até {@code outer}, com a
     * ponta em seta ({@code pointed}) ou em rabo de andorinha. Contorno escuro, sombra onde entra na folha.
     */
    private void ribbonSide(GuiGraphics g, int inner, int outer, int y, int h, boolean pointed, int color)
    {
        int dir = outer > inner ? 1 : -1;
        for (int pass = 0; pass < 2; pass++)
        {
            int inset = pass, fill = pass == 0 ? COVER_EDGE : 0xFF000000 | color;
            for (int r = inset; r < h - inset; r++)
            {
                float d = Math.abs(r - (h - 1) / 2f);
                int end = pointed ? outer + dir * (Math.round(h / 2f - d) - inset) : outer - dir * (Math.round((h / 2f - d) * 0.6f) + inset);
                int a = Math.min(inner, end), b = Math.max(inner, end);
                g.fill(a, y + r, b, y + r + 1, fill);
            }
        }
        int edgeX = dir > 0 ? left + W - 4 : left + 4;
        g.fill(Math.min(inner, outer), y + 1, Math.max(inner, outer), y + 2, 0x40FFFFFF);
        g.fill(edgeX - (dir > 0 ? 1 : 0), y + 1, edgeX + (dir > 0 ? 0 : 1), y + h - 1, 0x60000000);
    }

    private int topicY(int i)
    {
        return top + 12 + i * (TOPIC_H + 1);
    }

    private int topicAt(double mx, double my)
    {
        for (int i = 0; i < topics.size(); i++)
        {
            int y = topicY(i);
            if (mx >= left + W && mx < left + W + TOPIC_OUT + 16 && my >= y && my < y + TOPIC_H)
                return i;
        }
        return -1;
    }

    private boolean overBack(double mx, double my)
    {
        return !history.isEmpty() && mx >= left - BACK_OUT - 12 && mx < left && my >= top + 12 && my < top + 12 + BACK_H;
    }

    private void header(GuiGraphics g, Component text, int x, int y)
    {
        Component bold = text.copy().withStyle(ChatFormatting.BOLD);
        int w = Math.min(PAGE_W - 4, font.width(bold));
        fit(g, bold, x + (PAGE_W - w) / 2, y + 2, PAGE_W - 4, INK, true);
        g.fill(x + 8, y + 13, x + PAGE_W - 8, y + 14, SLOT_EDGE);
    }

    /** Uma linha que encolhe para caber na largura (nunca invade a outra página). */
    private void fit(GuiGraphics g, Component text, int x, int y, int width, int color, boolean shadow)
    {
        int w = font.width(text);
        float s = w > width ? width / (float) w : 1f;
        g.pose().pushPose();
        g.pose().translate(x, y + (1 - s) * font.lineHeight / 2f, 0);
        g.pose().scale(s, s, 1f);
        g.drawString(font, text, 0, 0, color, shadow);
        g.pose().popPose();
    }

    /** Texto com quebra de linha que encolhe até caber entre y e o fim da folha (acima das setas). */
    private void wrap(GuiGraphics g, net.minecraft.network.chat.FormattedText text, int x, int y, int width, int color)
    {
        int room = bottom - y;
        float s = 1f;
        List<net.minecraft.util.FormattedCharSequence> lines = font.split(text, width);
        while (s > 0.5f && lines.size() * font.lineHeight * s > room)
        {
            s -= 0.05f;
            lines = font.split(text, (int) (width / s));
        }
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(s, s, 1f);
        for (int i = 0; i < lines.size(); i++)
            g.drawString(font, lines.get(i), 0, i * font.lineHeight, color, false);
        g.pose().popPose();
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
        if (button == 1 && !history.isEmpty())
        {
            back();
            pageSound();
            return true;
        }
        int topic = topicAt(mx, my);
        if (topic >= 0)
        {
            openTopic(topic);
            pageSound();
            return true;
        }
        if (overBack(mx, my))
        {
            back();
            pageSound();
            return true;
        }
        for (Hit hit : List.copyOf(hits))
            if (mx >= hit.x0() && mx < hit.x1() && my >= hit.y0() && my < hit.y1())
            {
                hit.open().run();
                pageSound();
                return true;
            }
        return super.mouseClicked(mx, my, button);
    }

    private void pageSound()
    {
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1f));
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
        if (key == 259 && !history.isEmpty()) // backspace: voltar
        {
            back();
            pageSound();
            return true;
        }
        return super.keyPressed(key, scan, modifiers);
    }

    private void turn(int direction)
    {
        spread = Mth.clamp(spread + direction, 0, view.spreads().size() - 1);
        updateButtons();
    }

    private void updateButtons()
    {
        if (next == null || view == null)
            return;
        previous.visible = spread > 0;
        next.visible = spread < view.spreads().size() - 1;
    }
}

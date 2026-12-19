package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.ManaPotionItem;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.registry.ModBlockEntities;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.registry.ModMenus;
import com.yanonami.magick.registry.ModParticles;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup
{
    private ClientSetup() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event)
    {
        event.enqueueWork(() -> MenuScreens.register(ModMenus.SPELLBOOK.get(), SpellbookScreen::new));
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.SORCERY_TABLE.get(), SorceryTableRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.ARCANE_TABLE.get(), ArcaneTableRenderer::new);
        // O projétil da Decadência é só partículas, sem modelo.
        event.registerEntityRenderer(ModEntities.DECAY_BOLT.get(), NoopRenderer::new);
        event.registerEntityRenderer(ModEntities.FLORA_SEED.get(), FloraSeedRenderer::new);
        event.registerEntityRenderer(ModEntities.FLORA_TREE.get(), FloraTreeRenderer::new);
        event.registerEntityRenderer(ModEntities.FIREBOLT.get(), FireboltRenderer::new);
        event.registerEntityRenderer(ModEntities.MELTING_CANDLE.get(), MeltingCandleRenderer::new);
        event.registerEntityRenderer(ModEntities.ICE_SPIKE.get(), IceSpikeRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(SpellbookOpenModel.LAYER, SpellbookOpenModel::createLayer);
    }

    /** Põe o livro aberto na mão de jogadores e de qualquer criatura com braços (zumbis, armor stands...). */
    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onAddLayers(EntityRenderersEvent.AddLayers event)
    {
        for (String skin : event.getSkins())
            addHeldBookLayer(event.getSkin(skin));
        for (EntityType<?> type : ForgeRegistries.ENTITY_TYPES.getValues())
        {
            EntityRenderer<?> renderer;
            try
            {
                renderer = event.getRenderer((EntityType) type);
            }
            catch (ClassCastException notLiving)
            {
                continue; // entidade sem modelo de criatura (barco, flecha...)
            }
            addHeldBookLayer(renderer);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void addHeldBookLayer(EntityRenderer<?> renderer)
    {
        if (renderer instanceof LivingEntityRenderer living && living.getModel() instanceof ArmedModel)
            living.addLayer(new SpellbookHeldLayer(living));
    }

    @SubscribeEvent
    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event)
    {
        ModelResourceLocation key = new ModelResourceLocation(ModItems.SPELLBOOK.getId(), "inventory");
        BakedModel original = event.getModels().get(key);
        if (original != null)
            event.getModels().put(key, new SpellbookModelWrapper(original));
    }

    /** Pinta a capa do livro (faces com tintindex 0) com a cor do corante. As folhas não têm tint. */
    @SubscribeEvent
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event)
    {
        event.register((stack, tintIndex) -> tintIndex == 0
                        ? ((SpellbookItem) stack.getItem()).getColor(stack)
                        : -1,
                ModItems.SPELLBOOK.get());
        // Líquido da Poção de Mana (camada 0 = potion_overlay do vanilla) no azul das bolinhas.
        event.register((stack, tintIndex) -> tintIndex == 0 ? ManaPotionItem.COLOR : -1, ModItems.MANA_POTION.get());
        // Papel das páginas (camada 0) na cor do elemento da magia; a tinta (camada 1) não muda.
        event.register((stack, tintIndex) -> tintIndex == 0 && stack.getItem() instanceof SpellPageItem page
                        ? page.getElement().paperColor() : -1,
                ModItems.SIGIL_PAGE.get(), ModItems.WINGS_PAGE.get(), ModItems.GRAVITY_PAGE.get(),
                ModItems.FIRE_PAGE.get(), ModItems.ICE_PAGE.get());
    }

    /** Partículas das magias: faíscas, ondas de choque e a partícula de cada elemento (mesma classe, comportamentos diferentes). */
    @SubscribeEvent
    public static void onRegisterParticles(RegisterParticleProvidersEvent event)
    {
        event.registerSpriteSet(ModParticles.SPARK.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.SPARK));
        event.registerSpriteSet(ModParticles.LEAF.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.LEAF));
        event.registerSpriteSet(ModParticles.ASH.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.ASH));
        event.registerSpriteSet(ModParticles.DEBRIS.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.DEBRIS));
        event.registerSpriteSet(ModParticles.EMBER.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.EMBER));
        event.registerSpriteSet(ModParticles.FROST.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.FROST));
        event.registerSpriteSet(ModParticles.SHOCKWAVE.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.SHOCKWAVE));
    }
}

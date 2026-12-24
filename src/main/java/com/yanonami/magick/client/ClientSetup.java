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

    /** As teclas do mod (roda de magias e árvore de habilidades), registradas juntas num só lugar. */
    @SubscribeEvent
    public static void onRegisterKeys(net.minecraftforge.client.event.RegisterKeyMappingsEvent event)
    {
        event.register(SpellWheelInput.KEY);
        event.register(SkillTreeInput.KEY);
        event.register(com.yanonami.magick.client.domain.DomainInput.KEY);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event)
    {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenus.SPELLBOOK.get(), SpellbookScreen::new);
            MenuScreens.register(ModMenus.JEWELS.get(), JewelScreen::new);
        });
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
        event.registerEntityRenderer(ModEntities.SOUP_GOLEM.get(), SoupGolemRenderer::new);
        event.registerEntityRenderer(ModEntities.PAN_SPIDER.get(), c -> new MagickMobRenderer<>(c, new PanSpiderModel(c.bakeLayer(PanSpiderModel.LAYER)), "pan_spider", 0.6f, 1f, true));
        event.registerEntityRenderer(ModEntities.FURNACE_KNIGHT.get(), c -> new MagickMobRenderer<>(c, new FurnaceKnightModel(c.bakeLayer(FurnaceKnightModel.LAYER)), "furnace_knight", 0.6f, 1f, true));
        event.registerEntityRenderer(ModEntities.PALE_KRAKEN.get(), c -> new MagickMobRenderer<>(c, new PaleKrakenModel(c.bakeLayer(PaleKrakenModel.LAYER)), "pale_kraken", 1.2f, 1.7f, true));
        event.registerEntityRenderer(ModEntities.FROG_WANDERER.get(), FrogWandererRenderer::new);
        event.registerEntityRenderer(ModEntities.SHADOW_MAW.get(), c -> new MagickMobRenderer<>(c, new ShadowMawModel(c.bakeLayer(ShadowMawModel.LAYER)), "shadow_maw", 0.6f, 1f, true));
        event.registerEntityRenderer(ModEntities.SHADOW_ALPHA.get(), c -> new MagickMobRenderer<>(c, new ShadowAlphaModel(c.bakeLayer(ShadowAlphaModel.LAYER)), "shadow_alpha", 0.9f, 1f, true));
        event.registerEntityRenderer(ModEntities.INK_KNIGHT.get(), c -> new MagickMobRenderer<>(c, new InkKnightModel(c.bakeLayer(InkKnightModel.LAYER)), "ink_knight", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.INK_BLOB.get(), c -> new MagickMobRenderer<>(c, new InkBlobModel(c.bakeLayer(InkBlobModel.LAYER)), "ink_blob", 0.35f, 1f, true));
        event.registerEntityRenderer(ModEntities.CARNIVOROUS_DRYAD.get(), CarnivorousDryadRenderer::new);
        event.registerEntityRenderer(ModEntities.GROVE_KNIGHT.get(), c -> new MagickMobRenderer<>(c, new GroveKnightModel(c.bakeLayer(GroveKnightModel.LAYER)), "grove_knight", 1.1f, 1f, true));
        event.registerEntityRenderer(ModEntities.TOME_GOLEM.get(), c -> new MagickMobRenderer<>(c, new TomeGolemModel(c.bakeLayer(TomeGolemModel.LAYER)), "tome_golem", 1.0f, 1.25f, true));
        event.registerEntityRenderer(ModEntities.BLADE_PENITENT.get(), c -> new MagickMobRenderer<>(c, new BladePenitentModel(c.bakeLayer(BladePenitentModel.LAYER)), "blade_penitent", 0.6f, 1f, false));
        event.registerEntityRenderer(ModEntities.CANINE_SISTER.get(), c -> new MagickMobRenderer<>(c, new CanineSisterModel(c.bakeLayer(CanineSisterModel.LAYER)), "canine_sister", 0.5f, 0.9f, false));
        event.registerEntityRenderer(ModEntities.WANDERING_LANTERN.get(), c -> new MagickMobRenderer<>(c, new WanderingLanternModel(c.bakeLayer(WanderingLanternModel.LAYER)), "wandering_lantern", 0.35f, 0.6f, true));
        event.registerEntityRenderer(ModEntities.FLYING_TOME.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.FLYING_BLADE.get(), FlyingBladeRenderer::new);
        event.registerEntityRenderer(ModEntities.STILT_REAPER.get(), c -> new MagickMobRenderer<>(c, new StiltReaperModel(c.bakeLayer(StiltReaperModel.LAYER)), "stilt_reaper", 0.6f, 1f, true));
        event.registerEntityRenderer(ModEntities.APPLE_JESTER.get(), c -> new MagickMobRenderer<>(c, new AppleJesterModel(c.bakeLayer(AppleJesterModel.LAYER)), "apple_jester", 0.4f, 0.85f, true));
        event.registerEntityRenderer(ModEntities.FROST_CAT.get(), c -> new MagickMobRenderer<>(c, new FrostCatModel(c.bakeLayer(FrostCatModel.LAYER)), "frost_cat", 0.45f, 0.95f, true));
        event.registerEntityRenderer(ModEntities.THUNDER_BARD.get(), c -> new MagickMobRenderer<>(c, new ThunderBardModel(c.bakeLayer(ThunderBardModel.LAYER)), "thunder_bard", 0.8f, 1f, true));
        event.registerEntityRenderer(ModEntities.WIND_APPLE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.FIRE_PATRON.get(), c -> new PatronRenderer<>(c, new FirePatronModel(c.bakeLayer(FirePatronModel.LAYER)), "fire_patron", 0.6f, 0.75f));
        event.registerEntityRenderer(ModEntities.WATER_PATRON.get(), c -> new PatronRenderer<>(c, new WaterPatronModel(c.bakeLayer(WaterPatronModel.LAYER)), "water_patron", 0.7f, 0.8f));
        event.registerEntityRenderer(ModEntities.EARTH_PATRON.get(), c -> new PatronRenderer<>(c, new EarthPatronModel(c.bakeLayer(EarthPatronModel.LAYER)), "earth_patron", 0.8f, 0.75f));
        event.registerEntityRenderer(ModEntities.LIGHTNING_PATRON.get(), c -> new PatronRenderer<>(c, new LightningPatronModel(c.bakeLayer(LightningPatronModel.LAYER)), "lightning_patron", 0.6f, 0.75f));
        event.registerEntityRenderer(ModEntities.ICE_PATRON.get(), c -> new PatronRenderer<>(c, new IcePatronModel(c.bakeLayer(IcePatronModel.LAYER)), "ice_patron", 0.5f, 0.85f));
        event.registerEntityRenderer(ModEntities.GRAVITY_PATRON.get(), c -> new PatronRenderer<>(c, new GravityPatronModel(c.bakeLayer(GravityPatronModel.LAYER)), "gravity_patron", 0.6f, 0.8f));
        event.registerEntityRenderer(ModEntities.DEATH_PATRON.get(), c -> new PatronRenderer<>(c, new DeathPatronModel(c.bakeLayer(DeathPatronModel.LAYER)), "death_patron", 0.5f, 0.8f));
        event.registerEntityRenderer(ModEntities.NATURE_PATRON.get(), c -> new PatronRenderer<>(c, new NaturePatronModel(c.bakeLayer(NaturePatronModel.LAYER)), "nature_patron", 0.5f, 1.0f));
        event.registerEntityRenderer(ModEntities.LIGHT_PATRON.get(), c -> new PatronRenderer<>(c, new LightPatronModel(c.bakeLayer(LightPatronModel.LAYER)), "light_patron", 0.5f, 1.0f));
        event.registerEntityRenderer(ModEntities.AIR_PATRON.get(), c -> new PatronRenderer<>(c, new AirPatronModel(c.bakeLayer(AirPatronModel.LAYER)), "air_patron", 0.5f, 1.0f));
        event.registerEntityRenderer(ModEntities.DOMAIN.get(), com.yanonami.magick.client.domain.DomainRenderer::new);
        event.registerEntityRenderer(ModEntities.PATRON_BUBBLE.get(), c -> new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(c, 1.2f, true));
        event.registerEntityRenderer(ModEntities.PATRON_SHOT.get(), c -> new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(c, 1.4f, true));
        event.registerEntityRenderer(ModEntities.PATRON_FIREBALL.get(), c -> new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(c, 1.5f, true));
        event.registerEntityRenderer(ModEntities.MOSS_COLOSSUS.get(), c -> new MagickMobRenderer<>(c, new MossColossusModel(c.bakeLayer(MossColossusModel.LAYER)), "moss_colossus", 1.6f, 1.5f, true));
        event.registerEntityRenderer(ModEntities.GEODE_TORTOISE.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.GeodeTortoiseModel(c.bakeLayer(com.yanonami.magick.client.beast.GeodeTortoiseModel.LAYER)), "geode_tortoise", 0.7f, 1f, true));
        event.registerEntityRenderer(ModEntities.MOLE_SAPPER.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.MoleSapperModel(c.bakeLayer(com.yanonami.magick.client.beast.MoleSapperModel.LAYER)), "mole_sapper", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.SPARK_FERRET.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.SparkFerretModel(c.bakeLayer(com.yanonami.magick.client.beast.SparkFerretModel.LAYER)), "spark_ferret", 0.35f, 1f, true));
        event.registerEntityRenderer(ModEntities.STORM_JELLY.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.StormJellyModel(c.bakeLayer(com.yanonami.magick.client.beast.StormJellyModel.LAYER)), "storm_jelly", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.RIME_WRAITH.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.RimeWraithModel(c.bakeLayer(com.yanonami.magick.client.beast.RimeWraithModel.LAYER)), "rime_wraith", 0.4f, 1f, true));
        event.registerEntityRenderer(ModEntities.GLACIER_RAM.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.GlacierRamModel(c.bakeLayer(com.yanonami.magick.client.beast.GlacierRamModel.LAYER)), "glacier_ram", 0.7f, 1f, true));
        event.registerEntityRenderer(ModEntities.REEF_CRAB.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.ReefCrabModel(c.bakeLayer(com.yanonami.magick.client.beast.ReefCrabModel.LAYER)), "reef_crab", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.ORBIT_MOTH.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.OrbitMothModel(c.bakeLayer(com.yanonami.magick.client.beast.OrbitMothModel.LAYER)), "orbit_moth", 0.3f, 1f, true));
        event.registerEntityRenderer(ModEntities.EMBER_SALAMANDER.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.EmberSalamanderModel(c.bakeLayer(com.yanonami.magick.client.beast.EmberSalamanderModel.LAYER)), "ember_salamander", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.ABYSS_ANGLER.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.AbyssAnglerModel(c.bakeLayer(com.yanonami.magick.client.beast.AbyssAnglerModel.LAYER)), "abyss_angler", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.BOULDER_ARMADILLO.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.BoulderArmadilloModel(c.bakeLayer(com.yanonami.magick.client.beast.BoulderArmadilloModel.LAYER)), "boulder_armadillo", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.THUNDER_CROW.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.ThunderCrowModel(c.bakeLayer(com.yanonami.magick.client.beast.ThunderCrowModel.LAYER)), "thunder_crow", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.FROST_BEETLE.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.FrostBeetleModel(c.bakeLayer(com.yanonami.magick.client.beast.FrostBeetleModel.LAYER)), "frost_beetle", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.VOID_SNAIL.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.VoidSnailModel(c.bakeLayer(com.yanonami.magick.client.beast.VoidSnailModel.LAYER)), "void_snail", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.GRAVE_VULTURE.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.GraveVultureModel(c.bakeLayer(com.yanonami.magick.client.beast.GraveVultureModel.LAYER)), "grave_vulture", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.WIZARD.get(), WizardRenderer::new);
        event.registerEntityRenderer(ModEntities.MOSS_BOAR.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.MossBoarModel(c.bakeLayer(com.yanonami.magick.client.beast.MossBoarModel.LAYER)), "moss_boar", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.GLASS_SENTINEL.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.GlassSentinelModel(c.bakeLayer(com.yanonami.magick.client.beast.GlassSentinelModel.LAYER)), "glass_sentinel", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.SKY_RAY.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.SkyRayModel(c.bakeLayer(com.yanonami.magick.client.beast.SkyRayModel.LAYER)), "sky_ray", 0.5f, 1f, true));
        event.registerEntityRenderer(ModEntities.SPORE_SHAMBLER.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.SporeShamblerModel(c.bakeLayer(com.yanonami.magick.client.beast.SporeShamblerModel.LAYER)), "spore_shambler", 0.6f, 1f, true));
        event.registerEntityRenderer(ModEntities.SUN_STAG.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.SunStagModel(c.bakeLayer(com.yanonami.magick.client.beast.SunStagModel.LAYER)), "sun_stag", 0.6f, 1f, true));
        event.registerEntityRenderer(ModEntities.KITE_SERPENT.get(), c -> new MagickMobRenderer<>(c, new com.yanonami.magick.client.beast.KiteSerpentModel(c.bakeLayer(com.yanonami.magick.client.beast.KiteSerpentModel.LAYER)), "kite_serpent", 0.4f, 1.6f, true));
        event.registerEntityRenderer(ModEntities.VELMORATH.get(), com.yanonami.magick.client.boss.VelmorathRenderer::new);
        event.registerEntityRenderer(ModEntities.VELMORATH_OMEN.get(), com.yanonami.magick.client.boss.VelmorathOmenRenderer::new);
        event.registerEntityRenderer(ModEntities.POMPOM.get(), com.yanonami.magick.client.theater.PompomRenderer::new);
        event.registerEntityRenderer(ModEntities.TESSALOTH.get(), com.yanonami.magick.client.theater.TessalothRenderer::new);
        event.registerEntityRenderer(ModEntities.THEATER_PROP.get(), com.yanonami.magick.client.theater.TheaterPropRenderer::new);
        event.registerEntityRenderer(ModEntities.QUORVATH.get(), com.yanonami.magick.client.devourer.QuorvathRenderer::new);
        event.registerEntityRenderer(ModEntities.ARCANA_DEMON.get(), com.yanonami.magick.client.arcana.ArcanaDemonRenderer::new);
        event.registerEntityRenderer(ModEntities.COLOSSUS_ROCK.get(), c -> new net.minecraft.client.renderer.entity.ThrownItemRenderer<>(c, 3.0f, false));
        event.registerEntityRenderer(ModEntities.INK_GLOB.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.POISON_SEED.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.BOILING_FLAME.get(), BoilingFlameRenderer::new);
        event.registerEntityRenderer(ModEntities.BOULDER.get(), BoulderRenderer::new);
        event.registerEntityRenderer(ModEntities.STONE_SPIKE.get(), StoneSpikeRenderer::new);
        event.registerEntityRenderer(ModEntities.AVALANCHE.get(), AvalancheRenderer::new);
        event.registerEntityRenderer(ModEntities.WATER_BOLT.get(), WaterBoltRenderer::new);
        event.registerEntityRenderer(ModEntities.WATER_BUBBLE.get(), WaterBubbleRenderer::new);
        event.registerEntityRenderer(ModEntities.LIGHTNING_CRESCENT.get(), LightningCrescentRenderer::new);
        event.registerEntityRenderer(ModEntities.SEARING_SLASH.get(), SearingSlashRenderer::new);
        event.registerEntityRenderer(ModEntities.EMBER_TIGER.get(), c -> new SpellBeastRenderer<>(c, new EmberTigerModel(c.bakeLayer(EmberTigerModel.LAYER)), "ember_tiger", 0.85f, 0.9f));
        event.registerEntityRenderer(ModEntities.PHOENIX.get(), PhoenixRenderer::new);
        event.registerEntityRenderer(ModEntities.TIDE_SPEAR.get(), TideSpearRenderer::new);
        event.registerEntityRenderer(ModEntities.TIDE_SERPENT.get(), TideSerpentRenderer::new);
        event.registerEntityRenderer(ModEntities.SPEAR_DELUGE.get(), SpearDelugeRenderer::new);
        event.registerEntityRenderer(ModEntities.GLACIAL_CLAW.get(), GlacialClawRenderer::new);
        event.registerEntityRenderer(ModEntities.FROST_TREE.get(), FrostTreeRenderer::new);
        event.registerEntityRenderer(ModEntities.WINTER_DRAGON.get(), WinterDragonRenderer::new);
        event.registerEntityRenderer(ModEntities.THORN_WHIP.get(), ThornWhipRenderer::new);
        event.registerEntityRenderer(ModEntities.VERDANT_STONE.get(), VerdantStoneRenderer::new);
        event.registerEntityRenderer(ModEntities.VERDANT_WYRM.get(), VerdantWyrmRenderer::new);
        event.registerEntityRenderer(ModEntities.WING_FLARE.get(), WingFlareRenderer::new);
        event.registerEntityRenderer(ModEntities.RADIANT_FEATHER.get(), RadiantFeatherRenderer::new);
        event.registerEntityRenderer(ModEntities.JUDGMENT_BLADE.get(), JudgmentBladeRenderer::new);
        event.registerEntityRenderer(ModEntities.RISING_SUN.get(), RisingSunRenderer::new);
        event.registerEntityRenderer(ModEntities.SEISMIC_RIFT.get(), SeismicRiftRenderer::new);
        event.registerEntityRenderer(ModEntities.TITAN_FIST.get(), TitanFistRenderer::new);
        event.registerEntityRenderer(ModEntities.VULKHAR_HAND.get(), VulkharHandRenderer::new);
        event.registerEntityRenderer(ModEntities.NHALGOR_MAW.get(), ForbiddenRenderers.Maw::new);
        event.registerEntityRenderer(ModEntities.GORRUMAK_EYE.get(), ForbiddenRenderers.Eye::new);
        event.registerEntityRenderer(ModEntities.ZHAERAK_HOUND.get(), ForbiddenRenderers.Hound::new);
        event.registerEntityRenderer(ModEntities.HRIMVALD_ANTLERS.get(), ForbiddenRenderers.Antlers::new);
        event.registerEntityRenderer(ModEntities.OUBLIATH_EYE.get(), ForbiddenRenderers.VoidEye::new);
        event.registerEntityRenderer(ModEntities.MORVESSA_CHAINS.get(), ForbiddenRenderers.Chains::new);
        event.registerEntityRenderer(ModEntities.SYLMORROW_MAIDEN.get(), ForbiddenRenderers.Maiden::new);
        event.registerEntityRenderer(ModEntities.AURAEL_TEARS.get(), ForbiddenRenderers.Tears::new);
        event.registerEntityRenderer(ModEntities.KAWTHRUUN_FLOCK.get(), ForbiddenRenderers.Flock::new);
        event.registerEntityRenderer(ModEntities.EARTH_COLOSSUS.get(), EarthColossusRenderer::new);
        event.registerEntityRenderer(ModEntities.VOLT_CHAIN.get(), VoltChainRenderer::new);
        event.registerEntityRenderer(ModEntities.THUNDER_JAVELIN.get(), ThunderJavelinRenderer::new);
        event.registerEntityRenderer(ModEntities.STORM_EYE.get(), StormEyeRenderer::new);
        event.registerEntityRenderer(ModEntities.GALE_BLADE.get(), GaleBladeRenderer::new);
        event.registerEntityRenderer(ModEntities.WIND_HAWK.get(), WindHawkRenderer::new);
        event.registerEntityRenderer(ModEntities.SKY_VORTEX.get(), SkyVortexRenderer::new);
        event.registerEntityRenderer(ModEntities.VOID_SKULL.get(), VoidSkullRenderer::new);
        event.registerEntityRenderer(ModEntities.GRAVITY_WRAITH.get(), GravityWraithRenderer::new);
        event.registerEntityRenderer(ModEntities.SOUL_SINGULARITY.get(), SoulSingularityRenderer::new);
        event.registerEntityRenderer(ModEntities.CRIMSON_LASH.get(), CrimsonLashRenderer::new);
        event.registerEntityRenderer(ModEntities.BLOOD_BIND.get(), BloodBindRenderer::new);
        event.registerEntityRenderer(ModEntities.SCARLET_GARDEN.get(), ScarletGardenRenderer::new);
        event.registerEntityRenderer(ModEntities.WIND_WINGS.get(), WindWingsRenderer::new);
        event.registerEntityRenderer(ModEntities.LIGHT_BLADE.get(), LightBladeRenderer::new);
        event.registerEntityRenderer(ModEntities.LIGHT_CHAINS.get(), LightChainsRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(SpellbookOpenModel.LAYER, SpellbookOpenModel::createLayer);
        event.registerLayerDefinition(SoupGolemModel.LAYER, SoupGolemModel::createLayer);
        event.registerLayerDefinition(PanSpiderModel.LAYER, com.yanonami.magick.client.mesh.PanSpiderMesh::create);
        event.registerLayerDefinition(FurnaceKnightModel.LAYER, com.yanonami.magick.client.mesh.FurnaceKnightMesh::create);
        event.registerLayerDefinition(PaleKrakenModel.LAYER, com.yanonami.magick.client.mesh.PaleKrakenMesh::create);
        event.registerLayerDefinition(FrogWandererModel.LAYER, com.yanonami.magick.client.mesh.FrogWandererMesh::create);
        event.registerLayerDefinition(ShadowMawModel.LAYER, com.yanonami.magick.client.mesh.ShadowMawMesh::create);
        event.registerLayerDefinition(ShadowAlphaModel.LAYER, com.yanonami.magick.client.mesh.ShadowAlphaMesh::create);
        event.registerLayerDefinition(InkKnightModel.LAYER, com.yanonami.magick.client.mesh.InkKnightMesh::create);
        event.registerLayerDefinition(InkBlobModel.LAYER, com.yanonami.magick.client.mesh.InkBlobMesh::create);
        event.registerLayerDefinition(CarnivorousDryadModel.LAYER, com.yanonami.magick.client.mesh.CarnivorousDryadMesh::create);
        event.registerLayerDefinition(GroveKnightModel.LAYER, com.yanonami.magick.client.mesh.GroveKnightMesh::create);
        event.registerLayerDefinition(MossColossusModel.LAYER, com.yanonami.magick.client.mesh.MossColossusMesh::create);
        event.registerLayerDefinition(FirePatronModel.LAYER, com.yanonami.magick.client.mesh.FirePatronMesh::create);
        event.registerLayerDefinition(WaterPatronModel.LAYER, com.yanonami.magick.client.mesh.WaterPatronMesh::create);
        event.registerLayerDefinition(EarthPatronModel.LAYER, com.yanonami.magick.client.mesh.EarthPatronMesh::create);
        event.registerLayerDefinition(LightningPatronModel.LAYER, com.yanonami.magick.client.mesh.LightningPatronMesh::create);
        event.registerLayerDefinition(IcePatronModel.LAYER, com.yanonami.magick.client.mesh.IcePatronMesh::create);
        event.registerLayerDefinition(GravityPatronModel.LAYER, com.yanonami.magick.client.mesh.GravityPatronMesh::create);
        event.registerLayerDefinition(DeathPatronModel.LAYER, com.yanonami.magick.client.mesh.DeathPatronMesh::create);
        event.registerLayerDefinition(NaturePatronModel.LAYER, com.yanonami.magick.client.mesh.NaturePatronMesh::create);
        event.registerLayerDefinition(LightPatronModel.LAYER, com.yanonami.magick.client.mesh.LightPatronMesh::create);
        event.registerLayerDefinition(AirPatronModel.LAYER, com.yanonami.magick.client.mesh.AirPatronMesh::create);
        event.registerLayerDefinition(StiltReaperModel.LAYER, com.yanonami.magick.client.mesh.StiltReaperMesh::create);
        event.registerLayerDefinition(AppleJesterModel.LAYER, com.yanonami.magick.client.mesh.AppleJesterMesh::create);
        event.registerLayerDefinition(FrostCatModel.LAYER, com.yanonami.magick.client.mesh.FrostCatMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.GeodeTortoiseModel.LAYER, com.yanonami.magick.client.mesh.GeodeTortoiseMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.MoleSapperModel.LAYER, com.yanonami.magick.client.mesh.MoleSapperMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.SparkFerretModel.LAYER, com.yanonami.magick.client.mesh.SparkFerretMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.EmberSalamanderModel.LAYER, com.yanonami.magick.client.mesh.EmberSalamanderMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.AbyssAnglerModel.LAYER, com.yanonami.magick.client.mesh.AbyssAnglerMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.BoulderArmadilloModel.LAYER, com.yanonami.magick.client.mesh.BoulderArmadilloMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.ThunderCrowModel.LAYER, com.yanonami.magick.client.mesh.ThunderCrowMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.FrostBeetleModel.LAYER, com.yanonami.magick.client.mesh.FrostBeetleMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.VoidSnailModel.LAYER, com.yanonami.magick.client.mesh.VoidSnailMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.GraveVultureModel.LAYER, com.yanonami.magick.client.mesh.GraveVultureMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.MossBoarModel.LAYER, com.yanonami.magick.client.mesh.MossBoarMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.GlassSentinelModel.LAYER, com.yanonami.magick.client.mesh.GlassSentinelMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.SkyRayModel.LAYER, com.yanonami.magick.client.mesh.SkyRayMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.StormJellyModel.LAYER, com.yanonami.magick.client.mesh.StormJellyMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.RimeWraithModel.LAYER, com.yanonami.magick.client.mesh.RimeWraithMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.GlacierRamModel.LAYER, com.yanonami.magick.client.mesh.GlacierRamMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.ReefCrabModel.LAYER, com.yanonami.magick.client.mesh.ReefCrabMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.OrbitMothModel.LAYER, com.yanonami.magick.client.mesh.OrbitMothMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.SporeShamblerModel.LAYER, com.yanonami.magick.client.mesh.SporeShamblerMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.SunStagModel.LAYER, com.yanonami.magick.client.mesh.SunStagMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.beast.KiteSerpentModel.LAYER, com.yanonami.magick.client.mesh.KiteSerpentMesh::create);
        event.registerLayerDefinition(EmberTigerModel.LAYER, com.yanonami.magick.client.mesh.EmberTigerMesh::create);
        event.registerLayerDefinition(PhoenixModel.LAYER, com.yanonami.magick.client.mesh.PhoenixMesh::create);
        event.registerLayerDefinition(WinterDragonModel.LAYER, com.yanonami.magick.client.mesh.WinterDragonMesh::create);
        event.registerLayerDefinition(EarthColossusModel.LAYER, com.yanonami.magick.client.mesh.EarthColossusMesh::create);
        event.registerLayerDefinition(VulkharHandRenderer.LAYER, com.yanonami.magick.client.mesh.VulkharHandMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.Maw.HEAD, com.yanonami.magick.client.mesh.NhalgorHeadMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.EYE, com.yanonami.magick.client.mesh.GorrumakEyeMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.HOUND, com.yanonami.magick.client.mesh.ZhaerakHoundMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.SKULL, com.yanonami.magick.client.mesh.HrimvaldSkullMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.VOID_EYE, com.yanonami.magick.client.mesh.OubliathEyeMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.SPECTRE, com.yanonami.magick.client.mesh.DeathDemonMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.MASK, com.yanonami.magick.client.mesh.AuraelMaskMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.CROW, com.yanonami.magick.client.mesh.KawthruunCrowMesh::create);
        event.registerLayerDefinition(ForbiddenRenderers.MAIDEN, com.yanonami.magick.client.mesh.SylmorrowMaidenMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.EmberDemonModel.LAYER, com.yanonami.magick.client.mesh.EmberDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.WaterDemonModel.LAYER, com.yanonami.magick.client.mesh.WaterDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.EarthDemonModel.LAYER, com.yanonami.magick.client.mesh.EarthDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.LightningDemonModel.LAYER, com.yanonami.magick.client.mesh.LightningDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.IceDemonModel.LAYER, com.yanonami.magick.client.mesh.IceDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.GravityDemonModel.LAYER, com.yanonami.magick.client.mesh.GravityDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.DeathDemonModel.LAYER, com.yanonami.magick.client.mesh.DeathDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.NatureDemonModel.LAYER, com.yanonami.magick.client.mesh.NatureDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.LightDemonModel.LAYER, com.yanonami.magick.client.mesh.LightDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.arcana.AirDemonModel.LAYER, com.yanonami.magick.client.mesh.AirDemonMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.boss.VelmorathModel.LAYER, com.yanonami.magick.client.mesh.VelmorathMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.theater.PompomModel.LAYER, com.yanonami.magick.client.mesh.PompomMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.devourer.QuorvathModel.LAYER, com.yanonami.magick.client.mesh.QuorvathMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.devourer.QuorvathBookModel.LAYER, com.yanonami.magick.client.mesh.QuorvathBookMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.theater.TessalothModel.LAYER, com.yanonami.magick.client.mesh.TessalothMesh::create);
        event.registerLayerDefinition(com.yanonami.magick.client.boss.VelmorathOmenRenderer.LAYER, com.yanonami.magick.client.mesh.VelmorathRiftMesh::create);
        event.registerLayerDefinition(WindHawkModel.LAYER, com.yanonami.magick.client.mesh.WindHawkMesh::create);
        event.registerLayerDefinition(VoidSkullModel.LAYER, com.yanonami.magick.client.mesh.VoidSkullMesh::create);
        event.registerLayerDefinition(GravityWraithModel.LAYER, com.yanonami.magick.client.mesh.GravityWraithMesh::create);
        event.registerLayerDefinition(ThunderBardModel.LAYER, com.yanonami.magick.client.mesh.ThunderBardMesh::create);
        event.registerLayerDefinition(TomeGolemModel.LAYER, com.yanonami.magick.client.mesh.TomeGolemMesh::create);
        event.registerLayerDefinition(BladePenitentModel.LAYER, com.yanonami.magick.client.mesh.BladePenitentMesh::create);
        event.registerLayerDefinition(FlyingBladeRenderer.LAYER, com.yanonami.magick.client.mesh.FlyingBladeMesh::create);
        event.registerLayerDefinition(CanineSisterModel.LAYER, com.yanonami.magick.client.mesh.CanineSisterMesh::create);
        event.registerLayerDefinition(WanderingLanternModel.LAYER, com.yanonami.magick.client.mesh.WanderingLanternMesh::create);
    }

    /** Põe o livro aberto na mão de jogadores e de qualquer criatura com braços (zumbis, armor stands...). */
    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onAddLayers(EntityRenderersEvent.AddLayers event)
    {
        for (String skin : event.getSkins())
        {
            addHeldBookLayer(event.getSkin(skin));
            if (event.getSkin(skin) instanceof net.minecraft.client.renderer.entity.player.PlayerRenderer player)
            {
                player.addLayer(new StoneFistsClient.Layer(player));
                player.addLayer(new FlameStepsClient.Layer(player));
            }
        }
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
                ModItems.FIRE_PAGE.get(), ModItems.ICE_PAGE.get(), ModItems.BOULDER_PAGE.get(), ModItems.SPIKES_PAGE.get(),
                ModItems.AVALANCHE_PAGE.get(), ModItems.WALL_PAGE.get(), ModItems.FISTS_PAGE.get(),
                ModItems.FLAME_STEPS_PAGE.get(), ModItems.WATER_BOLT_PAGE.get(), ModItems.WATER_BUBBLE_PAGE.get(), ModItems.LIGHTNING_PAGE.get(),
                ModItems.HURRICANE_PAGE.get(), ModItems.LIGHT_ARSENAL_PAGE.get(), ModItems.LIGHT_CHAINS_PAGE.get(),
                ModItems.SEARING_SLASH_PAGE.get(), ModItems.EMBER_TIGER_PAGE.get(), ModItems.PHOENIX_PAGE.get(),
                ModItems.TIDE_SPEAR_PAGE.get(), ModItems.TIDE_SERPENT_PAGE.get(), ModItems.SPEAR_DELUGE_PAGE.get(),
                ModItems.GLACIAL_CLAW_PAGE.get(), ModItems.FROST_TREE_PAGE.get(), ModItems.WINTER_DRAGON_PAGE.get(),
                ModItems.THORN_WHIP_PAGE.get(), ModItems.VERDANT_STONES_PAGE.get(), ModItems.VERDANT_WYRM_PAGE.get(),
                ModItems.FEATHER_VOLLEY_PAGE.get(), ModItems.JUDGMENT_BLADE_PAGE.get(), ModItems.RISING_SUN_PAGE.get(),
                ModItems.SEISMIC_RIFT_PAGE.get(), ModItems.TITAN_FIST_PAGE.get(), ModItems.VULKHAR_HAND_PAGE.get(), ModItems.NHALGOR_MAW_PAGE.get(), ModItems.GORRUMAK_EYE_PAGE.get(), ModItems.ZHAERAK_HUNT_PAGE.get(), ModItems.HRIMVALD_ANTLERS_PAGE.get(), ModItems.OUBLIATH_EYE_PAGE.get(), ModItems.MORVESSA_CHAINS_PAGE.get(), ModItems.SYLMORROW_MAIDEN_PAGE.get(), ModItems.AURAEL_TEARS_PAGE.get(), ModItems.VELMORATH_PILLARS_PAGE.get(), ModItems.PATRON_ECHO_PAGE.get(), ModItems.KAWTHRUUN_FLOCK_PAGE.get(), ModItems.EARTH_COLOSSUS_PAGE.get(),
                ModItems.VOLT_CHAIN_PAGE.get(), ModItems.THUNDER_JAVELIN_PAGE.get(), ModItems.STORM_EYE_PAGE.get(),
                ModItems.GALE_BLADE_PAGE.get(), ModItems.WIND_HAWK_PAGE.get(), ModItems.SKY_VORTEX_PAGE.get(),
                ModItems.VOID_SKULL_PAGE.get(), ModItems.GRAVITY_WRAITH_PAGE.get(), ModItems.SOUL_SINGULARITY_PAGE.get(),
                ModItems.CRIMSON_LASH_PAGE.get(), ModItems.BLOOD_BIND_PAGE.get(), ModItems.SCARLET_GARDEN_PAGE.get(),
                ModItems.THRONE_PAGE.get(), ModItems.DECK_PAGE.get(), ModItems.SOUL_BEAST_PAGE.get(), ModItems.GEODE_PAGE.get(),
                ModItems.DRAGON_ROAR_PAGE.get(), ModItems.INK_EMBRACE_PAGE.get(),
                ModItems.EMBER_ANVIL_PAGE.get(), ModItems.GEYSER_TRAIL_PAGE.get(), ModItems.GRANITE_PENDULUM_PAGE.get(), ModItems.COIL_CAGE_PAGE.get(),
                ModItems.ROLLING_AVALANCHE_PAGE.get(), ModItems.HEAVY_MOON_PAGE.get(), ModItems.FUNERAL_BELL_PAGE.get(), ModItems.HUNGRY_GARDEN_PAGE.get(),
                ModItems.SUN_PRISM_PAGE.get(), ModItems.GALE_DISC_PAGE.get());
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
        event.registerSpriteSet(ModParticles.DROPLET.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.DROPLET));
        event.registerSpriteSet(ModParticles.BUBBLE.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.BUBBLE));
        event.registerSpriteSet(ModParticles.SHOCKWAVE.get(), sprites -> new MagicParticle.Provider(sprites, MagicParticle.Kind.SHOCKWAVE));
    }
}

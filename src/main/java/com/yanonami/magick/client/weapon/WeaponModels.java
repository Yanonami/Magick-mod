package com.yanonami.magick.client.weapon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.*;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.weapon.ArcaneWeapon;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

/**
 * Os modelos 3D das armas (gerados por tools/Weapons.java) e a animação das partes pelo nome.
 * O mesmo desenho serve para a arma na mão, no inventário e para as cópias mágicas do poder.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class WeaponModels
{
    private static final String[] ANIMATED = {"halo", "orbit", "flame", "chain", "ribbon", "finger", "petal", "tip", "string", "veil", "cord", "nock"};
    private static final String[] PAIRS = {"wing_left", "wing_right", "rib_left", "rib_right"};

    /** Força da camada de brilho: ela soma à textura já iluminada, e inteira estoura as cores para branco. */
    private static final float GLOW = 0.45f;
    /** Arco Azul: metade da corda (CORD_Y em tools/Weapons.java) e quanto ela recua, em pixels. */
    private static final float CORD = 21f, DRAW = 9f;
    static final ModelLayerLocation VERTEBRA = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "conj_vertebra"), "main");

    private record Mesh(Supplier<LayerDefinition> create, BiFunction<ModelPart, String, ModelPart> get) {}

    private record Baked(ModelPart root, Map<String, ModelPart> parts) {}

    private static final Map<ArcaneWeapon, Baked> BAKED = new EnumMap<>(ArcaneWeapon.class);

    private WeaponModels() {}

    private static Mesh mesh(ArcaneWeapon weapon)
    {
        return switch (weapon)
        {
            case STAR_SHATTERER -> new Mesh(StarShattererMesh::create, StarShattererMesh::get);
            case TIDE_CRESCENT -> new Mesh(TideCrescentMesh::create, TideCrescentMesh::get);
            case TWIN_FANGS -> new Mesh(TwinFangsMesh::create, TwinFangsMesh::get);
            case STORM_STINGER -> new Mesh(StormStingerMesh::create, StormStingerMesh::get);
            case FROZEN_BRAMBLES -> new Mesh(FrozenBramblesMesh::create, FrozenBramblesMesh::get);
            case RIFT_PRISM -> new Mesh(RiftPrismMesh::create, RiftPrismMesh::get);
            case HALO_LANCE -> new Mesh(HaloLanceMesh::create, HaloLanceMesh::get);
            case UMBRA_ROSE -> new Mesh(UmbraRoseMesh::create, UmbraRoseMesh::get);
            case PRISM_AXE -> new Mesh(PrismAxeMesh::create, PrismAxeMesh::get);
            case WIND_HARP -> new Mesh(WindHarpMesh::create, WindHarpMesh::get);
            case AZURE_BOW -> new Mesh(AzureBowMesh::create, AzureBowMesh::get);
            case SPINE_LASH -> new Mesh(SpineLashMesh::create, SpineLashMesh::get);
            case CINDER_PIKE -> new Mesh(CinderPikeMesh::create, CinderPikeMesh::get);
            case KRAKEN_TRIDENT -> new Mesh(KrakenTridentMesh::create, KrakenTridentMesh::get);
            case BEASTFANG -> new Mesh(BeastfangMesh::create, BeastfangMesh::get);
            case TWIN_VOLTS -> new Mesh(TwinVoltsMesh::create, TwinVoltsMesh::get);
            case GLACIER_GREATSWORD -> new Mesh(GlacierGreatswordMesh::create, GlacierGreatswordMesh::get);
            case VOID_GLAIVE -> new Mesh(VoidGlaiveMesh::create, VoidGlaiveMesh::get);
            case GRAVE_SCYTHE -> new Mesh(GraveScytheMesh::create, GraveScytheMesh::get);
            case THORN_SABRE -> new Mesh(ThornSabreMesh::create, ThornSabreMesh::get);
            case RUNE_RIFLE -> new Mesh(RuneRifleMesh::create, RuneRifleMesh::get);
            case FOLIO_AXE -> new Mesh(FolioAxeMesh::create, FolioAxeMesh::get);
        };
    }

    private static ModelLayerLocation layer(ArcaneWeapon weapon)
    {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "weapon_" + weapon.id), "main");
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        for (ArcaneWeapon weapon : ArcaneWeapon.values())
            event.registerLayerDefinition(layer(weapon), mesh(weapon).create());
        event.registerLayerDefinition(VERTEBRA, ConjVertebraMesh::create);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerEntityRenderer(ModEntities.WEAPON_STRIKE.get(), WeaponStrikeRenderer::new);
    }

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event)
    {
        for (ArcaneWeapon weapon : ArcaneWeapon.values())
        {
            ModelPart root = event.getEntityModels().bakeLayer(layer(weapon));
            Map<String, ModelPart> parts = new LinkedHashMap<>();
            for (String name : PAIRS)
                find(weapon, root, name, parts);
            for (String kind : ANIMATED)
                for (int i = 0; find(weapon, root, kind + i, parts); i++) {}
            BAKED.put(weapon, new Baked(root, parts));
        }
    }

    private static boolean find(ArcaneWeapon weapon, ModelPart root, String name, Map<String, ModelPart> parts)
    {
        try
        {
            parts.put(name, mesh(weapon).get().apply(root, name));
            return true;
        }
        catch (IllegalArgumentException missing)
        {
            return false;
        }
    }

    /**
     * Desenha a arma com o cabo na origem e a ponta para +Y (1 bloco = 16 pixels do modelo).
     * "time" em ticks move as partes soltas; "open" (0 a 1) abre a rosa e a harpa, fecha a garra e atiça o resto.
     */
    /** Gêmeas Voltaicas: 0 = as duas (inventário, chão), 1 = só a vermelha (mão principal), 2 = só a azul (a outra mão). */
    public static int twin;

    public static void render(ArcaneWeapon weapon, PoseStack pose, MultiBufferSource buffers, int light, int overlay, float time, float open, boolean foil)
    {
        Baked model = BAKED.get(weapon);
        if (model == null)
            return;
        animate(model.parts(), time, open);
        // O chicote em uso está esticado até o inimigo (WeaponStrikeRenderer): na mão fica só o cabo.
        if (weapon == ArcaneWeapon.SPINE_LASH)
            model.parts().get("chain0").visible = open < 0.5f;
        pose.pushPose();
        pose.scale(1f, -1f, -1f);
        String path = "textures/entity/weapon_" + weapon.id;
        ModelPart drawn = model.root();
        if (weapon == ArcaneWeapon.TWIN_VOLTS)
        {
            ModelPart sister = model.parts().get("orbit0");
            sister.visible = twin != 1;
            if (twin == 2)
            {
                // Só a azul, em pé no cabo, como se fosse a arma inteira.
                sister.x = sister.y = sister.z = 0;
                sister.xRot = sister.yRot = sister.zRot = 0;
                drawn = sister;
            }
        }
        RenderType solid = RenderType.entityCutoutNoCull(ResourceLocation.fromNamespaceAndPath(Magick.MODID, path + ".png"));
        drawn.render(pose, ItemRenderer.getFoilBufferDirect(buffers, solid, true, foil), light, overlay);
        RenderType glow = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(Magick.MODID, path + "_glow.png"));
        drawn.render(pose, buffers.getBuffer(glow), 0xF000F0, OverlayTexture.NO_OVERLAY, GLOW, GLOW, GLOW, 1f);
        pose.popPose();
    }

    private static void animate(Map<String, ModelPart> parts, float t, float open)
    {
        float ease = open * open * (3 - 2 * open);
        parts.forEach((name, p) -> {
            p.resetPose();
            p.xScale = p.yScale = p.zScale = 1f;
            int cut = name.length();
            while (cut > 0 && Character.isDigit(name.charAt(cut - 1)))
                cut--;
            int i = cut == name.length() ? 0 : Integer.parseInt(name.substring(cut));
            switch (name.substring(0, cut))
            {
                case "halo" -> p.yRot += t * 0.08f + ease * t * 0.2f;
                case "orbit" -> {
                    p.y += Mth.sin(t * 0.09f + i * 1.9f) * (0.8f + ease);
                    p.yRot += t * 0.06f + i;
                }
                case "flame" -> {
                    p.yScale = 1f + Mth.sin(t * 0.5f + i * 1.7f) * 0.2f + ease * 0.6f;
                    p.zRot += Mth.sin(t * 0.3f + i * 2.1f) * 0.12f;
                }
                case "chain" -> p.zRot += Mth.sin(t * 0.09f - i * 0.6f) * 0.1f;
                case "ribbon" -> p.zRot += Mth.sin(t * 0.13f + i * 1.3f) * 0.22f;
                case "finger" -> p.xRot += Mth.sin(t * 0.07f + i % 5 * 0.7f) * 0.06f + ease * 0.75f;
                case "petal" -> {
                    boolean inner = i >= 8;
                    p.xScale = inner ? 1f : Mth.lerp(ease, 0.55f, 1f);
                    p.xRot -= ease * (inner ? 2.35f : 1.35f) + Mth.sin(t * 0.08f + i) * 0.03f * ease;
                }
                case "tip" -> p.xRot += ease * 0.35f;
                // As cordas alcançam as duas metades: quanto mais alto, mais longe elas estão.
                case "string" -> {
                    p.visible = ease > 0.05f;
                    p.xScale = 2f / 0.3f * (1 + (5 + i * 3.2f) * Mth.sin(ease * 0.42f)) ;
                    p.y += Mth.sin(t * 2.2f + i * 2f) * 0.12f * ease;
                }
                case "veil" -> {
                    p.visible = ease > 0.05f;
                    p.zRot += Mth.sin(t * 0.22f + i * 0.9f) * 0.35f;
                }
                // A corda vai das pontas do arco até o encaixe da flecha, que recua com a puxada.
                case "cord" -> {
                    float bend = (float) Math.atan2(ease * DRAW, CORD);
                    p.zRot = i == 0 ? bend : -bend;
                    p.yScale = 1f / Mth.cos(bend);
                }
                case "nock" -> {
                    p.visible = open > 0.02f;
                    p.x -= ease * DRAW;
                }
                case "rib_left" -> p.zRot -= ease * 0.42f;
                case "rib_right" -> p.zRot += ease * 0.42f;
                case "wing_left" -> p.zRot += Mth.sin(t * 0.12f) * 0.08f - ease * 0.2f;
                case "wing_right" -> p.zRot -= Mth.sin(t * 0.12f) * 0.08f - ease * 0.2f;
                default -> {}
            }
        });
    }
}

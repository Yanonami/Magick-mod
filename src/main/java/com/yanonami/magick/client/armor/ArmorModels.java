package com.yanonami.magick.client.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.armor.ArmorSet;
import com.yanonami.magick.armor.Relic;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/** Registra e guarda os modelos 3D das armaduras, e põe a camada de brilho nos jogadores. */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ArmorModels
{
    static final String[] PARTS = {"upper", "legs", "feet"};
    private static final Map<String, ArmorModel> BAKED = new HashMap<>();

    private ArmorModels() {}

    private static ModelLayerLocation layer(ArmorSet set, String part)
    {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "armor_" + set.id + "_" + part), "main");
    }

    private static ModelLayerLocation layer(Relic relic)
    {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "armor_" + relic.id), "main");
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        for (ArmorSet set : ArmorSet.values())
            for (String part : PARTS)
                event.registerLayerDefinition(layer(set, part), ArmorMeshes.of(set, part).create());
        for (Relic relic : Relic.values())
            event.registerLayerDefinition(layer(relic), ArmorMeshes.of(relic).create());
    }

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event)
    {
        BAKED.clear();
        for (ArmorSet set : ArmorSet.values())
            for (String part : PARTS)
                BAKED.put(set.id + "_" + part, new ArmorModel(event.getEntityModels().bakeLayer(layer(set, part)), ArmorMeshes.of(set, part).get()));
        for (Relic relic : Relic.values())
            BAKED.put(relic.id, new ArmorModel(event.getEntityModels().bakeLayer(layer(relic)), ArmorMeshes.of(relic).get()));
        for (String skin : event.getSkins())
            if (event.getSkin(skin) instanceof PlayerRenderer renderer)
                renderer.addLayer(new ArmorGlowLayer<>(renderer));
    }

    /** O modelo da peça, já animado para esta criatura (nulo antes de os modelos existirem). */
    public static @Nullable ArmorModel model(ArmorSet set, ArmorItem.Type type, LivingEntity entity)
    {
        return animated(set.id + "_" + ArmorSet.part(type), entity);
    }

    public static @Nullable ArmorModel model(Relic relic, LivingEntity entity)
    {
        return animated(relic.id, entity);
    }

    private static @Nullable ArmorModel animated(String id, LivingEntity entity)
    {
        ArmorModel model = BAKED.get(id);
        if (model != null)
            model.animate(entity);
        return model;
    }
}

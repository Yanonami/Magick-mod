package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;

import java.util.Set;

/**
 * Ids que já existiram e foram removidos: o Forge é avisado para ignorá-los ao abrir mundos antigos
 * (senão ele reclama de "unidentified mappings"). Nenhum deles era salvo no mundo.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class RemovedIds
{
    /** Entidades removidas: o furacão antigo virou as Asas do Vendaval. */
    private static final Set<String> ENTITIES = Set.of("hurricane");

    private RemovedIds() {}

    @SubscribeEvent
    public static void onMissing(MissingMappingsEvent event)
    {
        for (var mapping : event.getMappings(ForgeRegistries.Keys.ENTITY_TYPES, Magick.MODID))
            if (ENTITIES.contains(mapping.getKey().getPath()))
                mapping.ignore();
    }
}

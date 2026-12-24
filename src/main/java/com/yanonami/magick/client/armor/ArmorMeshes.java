package com.yanonami.magick.client.armor;

import com.yanonami.magick.armor.ArmorSet;
import com.yanonami.magick.armor.Relic;
import com.yanonami.magick.client.mesh.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.util.function.BiFunction;
import java.util.function.Supplier;

/** Liga cada conjunto e parte (upper, legs, feet) à malha gerada por tools/Armors.java. */
final class ArmorMeshes
{
    record Entry(Supplier<LayerDefinition> create, BiFunction<ModelPart, String, ModelPart> get) {}

    private ArmorMeshes() {}

    static Entry of(Relic relic)
    {
        return switch (relic)
        {
            case VOID_MASK -> new Entry(ArmorVoidMaskMesh::create, ArmorVoidMaskMesh::get);
            case CRIMSON_VESTIGE -> new Entry(ArmorCrimsonVestigeMesh::create, ArmorCrimsonVestigeMesh::get);
            case CRYSTAL_WINGS -> new Entry(ArmorCrystalWingsMesh::create, ArmorCrystalWingsMesh::get);
            case VELMORATH_MASK -> new Entry(ArmorVelmorathMaskMesh::create, ArmorVelmorathMaskMesh::get);
            case EMBER_WINGS -> new Entry(ArmorEmberWingsMesh::create, ArmorEmberWingsMesh::get);
            case STORM_WINGS -> new Entry(ArmorStormWingsMesh::create, ArmorStormWingsMesh::get);
            case TITAN_GAUNTLETS -> new Entry(ArmorTitanGauntletsMesh::create, ArmorTitanGauntletsMesh::get);
            case FROST_GAUNTLETS -> new Entry(ArmorFrostGauntletsMesh::create, ArmorFrostGauntletsMesh::get);
            case SHADOW_CAPE -> new Entry(ArmorShadowCapeMesh::create, ArmorShadowCapeMesh::get);
            case GALE_CAPE -> new Entry(ArmorGaleCapeMesh::create, ArmorGaleCapeMesh::get);
        };
    }

    static Entry of(ArmorSet set, String part)
    {
        return switch (set)
        {
            case EMBER_FIEND -> switch (part)
            {
                case "upper" -> new Entry(ArmorEmberFiendUpperMesh::create, ArmorEmberFiendUpperMesh::get);
                case "legs" -> new Entry(ArmorEmberFiendLegsMesh::create, ArmorEmberFiendLegsMesh::get);
                default -> new Entry(ArmorEmberFiendFeetMesh::create, ArmorEmberFiendFeetMesh::get);
            };
            case BLOOD_WRAITH -> switch (part)
            {
                case "upper" -> new Entry(ArmorBloodWraithUpperMesh::create, ArmorBloodWraithUpperMesh::get);
                case "legs" -> new Entry(ArmorBloodWraithLegsMesh::create, ArmorBloodWraithLegsMesh::get);
                default -> new Entry(ArmorBloodWraithFeetMesh::create, ArmorBloodWraithFeetMesh::get);
            };
            case VOID_KNIGHT -> switch (part)
            {
                case "upper" -> new Entry(ArmorVoidKnightUpperMesh::create, ArmorVoidKnightUpperMesh::get);
                case "legs" -> new Entry(ArmorVoidKnightLegsMesh::create, ArmorVoidKnightLegsMesh::get);
                default -> new Entry(ArmorVoidKnightFeetMesh::create, ArmorVoidKnightFeetMesh::get);
            };
            case SUN_PALADIN -> switch (part)
            {
                case "upper" -> new Entry(ArmorSunPaladinUpperMesh::create, ArmorSunPaladinUpperMesh::get);
                case "legs" -> new Entry(ArmorSunPaladinLegsMesh::create, ArmorSunPaladinLegsMesh::get);
                default -> new Entry(ArmorSunPaladinFeetMesh::create, ArmorSunPaladinFeetMesh::get);
            };
            case STORM_WANDERER -> switch (part)
            {
                case "upper" -> new Entry(ArmorStormWandererUpperMesh::create, ArmorStormWandererUpperMesh::get);
                case "legs" -> new Entry(ArmorStormWandererLegsMesh::create, ArmorStormWandererLegsMesh::get);
                default -> new Entry(ArmorStormWandererFeetMesh::create, ArmorStormWandererFeetMesh::get);
            };
            case RAVEN_MANTLE -> switch (part)
            {
                case "upper" -> new Entry(ArmorRavenMantleUpperMesh::create, ArmorRavenMantleUpperMesh::get);
                case "legs" -> new Entry(ArmorRavenMantleLegsMesh::create, ArmorRavenMantleLegsMesh::get);
                default -> new Entry(ArmorRavenMantleFeetMesh::create, ArmorRavenMantleFeetMesh::get);
            };
            case FROSTFUR -> switch (part)
            {
                case "upper" -> new Entry(ArmorFrostfurUpperMesh::create, ArmorFrostfurUpperMesh::get);
                case "legs" -> new Entry(ArmorFrostfurLegsMesh::create, ArmorFrostfurLegsMesh::get);
                default -> new Entry(ArmorFrostfurFeetMesh::create, ArmorFrostfurFeetMesh::get);
            };
            case ROCKBONE -> switch (part)
            {
                case "upper" -> new Entry(ArmorRockboneUpperMesh::create, ArmorRockboneUpperMesh::get);
                case "legs" -> new Entry(ArmorRockboneLegsMesh::create, ArmorRockboneLegsMesh::get);
                default -> new Entry(ArmorRockboneFeetMesh::create, ArmorRockboneFeetMesh::get);
            };
            case TIDECREST -> switch (part)
            {
                case "upper" -> new Entry(ArmorTidecrestUpperMesh::create, ArmorTidecrestUpperMesh::get);
                case "legs" -> new Entry(ArmorTidecrestLegsMesh::create, ArmorTidecrestLegsMesh::get);
                default -> new Entry(ArmorTidecrestFeetMesh::create, ArmorTidecrestFeetMesh::get);
            };
            case THORNWARDEN -> switch (part)
            {
                case "upper" -> new Entry(ArmorThornwardenUpperMesh::create, ArmorThornwardenUpperMesh::get);
                case "legs" -> new Entry(ArmorThornwardenLegsMesh::create, ArmorThornwardenLegsMesh::get);
                default -> new Entry(ArmorThornwardenFeetMesh::create, ArmorThornwardenFeetMesh::get);
            };
        };
    }
}

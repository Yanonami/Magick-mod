package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Atributos e regras de nascimento das criaturas do mod (barramento do mod). */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntityEvents
{
    private ModEntityEvents() {}

    @SubscribeEvent
    public static void onAttributes(EntityAttributeCreationEvent event)
    {
        event.put(ModEntities.SOUP_GOLEM.get(), SoupGolemEntity.createAttributes().build());
        event.put(ModEntities.PAN_SPIDER.get(), PanSpiderEntity.createAttributes().build());
        event.put(ModEntities.FURNACE_KNIGHT.get(), FurnaceKnightEntity.createAttributes().build());
        event.put(ModEntities.PALE_KRAKEN.get(), PaleKrakenEntity.createAttributes().build());
        event.put(ModEntities.FROG_WANDERER.get(), FrogWandererEntity.createAttributes().build());
        event.put(ModEntities.SHADOW_MAW.get(), ShadowMawEntity.createAttributes().build());
        event.put(ModEntities.SHADOW_ALPHA.get(), ShadowAlphaEntity.createAttributes().build());
        event.put(ModEntities.INK_KNIGHT.get(), InkKnightEntity.createAttributes().build());
        event.put(ModEntities.INK_BLOB.get(), InkBlobEntity.createAttributes().build());
        event.put(ModEntities.CARNIVOROUS_DRYAD.get(), CarnivorousDryadEntity.createAttributes().build());
        event.put(ModEntities.GROVE_KNIGHT.get(), GroveKnightEntity.createAttributes().build());
        event.put(ModEntities.TOME_GOLEM.get(), TomeGolemEntity.createAttributes().build());
        event.put(ModEntities.BLADE_PENITENT.get(), BladePenitentEntity.createAttributes().build());
        event.put(ModEntities.CANINE_SISTER.get(), CanineSisterEntity.createAttributes().build());
        event.put(ModEntities.WANDERING_LANTERN.get(), WanderingLanternEntity.createAttributes().build());
        event.put(ModEntities.STILT_REAPER.get(), StiltReaperEntity.createAttributes().build());
        event.put(ModEntities.APPLE_JESTER.get(), AppleJesterEntity.createAttributes().build());
        event.put(ModEntities.FROST_CAT.get(), FrostCatEntity.createAttributes().build());
        event.put(ModEntities.THUNDER_BARD.get(), ThunderBardEntity.createAttributes().build());
        event.put(ModEntities.MOSS_COLOSSUS.get(), MossColossusEntity.createAttributes().build());
        event.put(ModEntities.VELMORATH.get(), com.yanonami.magick.boss.VelmorathEntity.createAttributes().build());
        event.put(ModEntities.POMPOM.get(), com.yanonami.magick.theater.PompomEntity.createAttributes().build());
        event.put(ModEntities.FIRE_PATRON.get(), FirePatronEntity.createAttributes().build());
        event.put(ModEntities.WATER_PATRON.get(), WaterPatronEntity.createAttributes().build());
        event.put(ModEntities.EARTH_PATRON.get(), com.yanonami.magick.entity.EarthPatronEntity.createAttributes().build());
        event.put(ModEntities.LIGHTNING_PATRON.get(), com.yanonami.magick.entity.LightningPatronEntity.createAttributes().build());
        event.put(ModEntities.ICE_PATRON.get(), com.yanonami.magick.entity.IcePatronEntity.createAttributes().build());
        event.put(ModEntities.GRAVITY_PATRON.get(), com.yanonami.magick.entity.GravityPatronEntity.createAttributes().build());
        event.put(ModEntities.DEATH_PATRON.get(), com.yanonami.magick.entity.DeathPatronEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onSpawnPlacements(SpawnPlacementRegisterEvent event)
    {
        event.register(ModEntities.SOUP_GOLEM.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.PAN_SPIDER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.PALE_KRAKEN.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.OCEAN_FLOOR,
                PaleKrakenEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.FROG_WANDERER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.SHADOW_MAW.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.SHADOW_ALPHA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.INK_KNIGHT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.CARNIVOROUS_DRYAD.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkAnyLightMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.TOME_GOLEM.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                TomeGolemEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.BLADE_PENITENT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.CANINE_SISTER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.WANDERING_LANTERN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                WanderingLanternEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.STILT_REAPER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.APPLE_JESTER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.FROST_CAT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.THUNDER_BARD.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                ThunderBardEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.WATER_PATRON.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.OCEAN_FLOOR,
                WaterPatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.FIRE_PATRON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                FirePatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.EARTH_PATRON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.yanonami.magick.entity.EarthPatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.LIGHTNING_PATRON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.yanonami.magick.entity.LightningPatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.ICE_PATRON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.yanonami.magick.entity.IcePatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.GRAVITY_PATRON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.yanonami.magick.entity.GravityPatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.DEATH_PATRON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                com.yanonami.magick.entity.DeathPatronEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.MOSS_COLOSSUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                MossColossusEntity::checkSpawn, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.GROVE_KNIGHT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}

package com.yanonami.magick.entity;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.gametest.framework.GameTestGenerator;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestFunction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.registries.RegistryObject;

import java.util.Collection;
import java.util.List;

/** Cada criatura da terceira leva, com um alvo, consegue feri-lo (ataques e IA rodam sem quebrar). */
@GameTestHolder(Magick.MODID)
public final class BeastGameTests
{
    private BeastGameTests() {}

    @GameTestGenerator
    public static Collection<TestFunction> hunts()
    {
        List<RegistryObject<? extends EntityType<? extends Mob>>> types = List.of(ModEntities.EMBER_SALAMANDER, ModEntities.ABYSS_ANGLER,
                ModEntities.BOULDER_ARMADILLO, ModEntities.THUNDER_CROW, ModEntities.FROST_BEETLE, ModEntities.VOID_SNAIL, ModEntities.GRAVE_VULTURE,
                ModEntities.MOSS_BOAR, ModEntities.GLASS_SENTINEL, ModEntities.SKY_RAY);
        return types.stream().map(t -> new TestFunction("beast_" + t.getId().getPath(), "beast_" + t.getId().getPath(),
                Magick.MODID + ":test_floor", Rotation.NONE, 600, 0, true, helper -> hunt(helper, t.get()))).toList();
    }

    private static void hunt(GameTestHelper helper, EntityType<? extends Mob> type)
    {
        Husk husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 8.5));
        husk.setHealth(husk.getMaxHealth());
        Mob mob = helper.spawn(type, new Vec3(5.5, 2, 2.5));
        helper.onEachTick(() -> mob.setTarget(husk));
        helper.succeedWhen(() -> helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), type.getDescriptionId() + " não feriu o alvo"));
    }
}

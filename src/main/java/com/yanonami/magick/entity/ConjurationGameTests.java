package com.yanonami.magick.entity;

import com.yanonami.magick.Magick;
import com.yanonami.magick.armor.Relic;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.weapon.WeaponGameTests;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestGenerator;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestFunction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.Arrays;
import java.util.Collection;

/** Cada conjuração fere o inimigo à frente; as relíquias fazem o que prometem e poupam bichos mansos. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class ConjurationGameTests
{
    private ConjurationGameTests() {}

    @GameTestGenerator
    public static Collection<TestFunction> conjurations()
    {
        return Arrays.stream(ConjurationEntity.Kind.values()).map(k -> new TestFunction("conjuration_" + k, "conjuration_" + k,
                Magick.MODID + ":test_floor", Rotation.NONE, 140, 0, true, helper -> {
                    ServerPlayer player = WeaponGameTests.caster(helper);
                    LivingEntity husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 6.5));
                    ConjurationEntity.conjure(player, k);
                    helper.succeedWhen(() -> {
                        helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), k + " não feriu o alvo");
                        player.discard();
                    });
                })).toList();
    }

    @GameTest(template = "test_floor", batch = "relics")
    public static void relics(GameTestHelper helper)
    {
        ServerPlayer player = WeaponGameTests.caster(helper);
        LivingEntity cow = helper.spawnWithNoFreeWill(EntityType.COW, new Vec3(5.5, 2, 3.5));
        LivingEntity husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 5.5));

        double seen = player.getVisibilityPercent(husk);
        player.setItemSlot(EquipmentSlot.HEAD, ModMetals.RELICS.get(Relic.VOID_MASK).get().getDefaultInstance());
        helper.assertTrue(player.getVisibilityPercent(husk) < seen * 0.5, "a máscara não esconde");

        ItemStack vestige = ModMetals.RELICS.get(Relic.CRIMSON_VESTIGE).get().getDefaultInstance();
        player.setHealth(10);
        vestige.onArmorTick(helper.getLevel(), player);
        helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), "o vestígio não feriu o inimigo");
        helper.assertTrue(cow.getHealth() == cow.getMaxHealth(), "o vestígio feriu a vaca");
        helper.assertTrue(player.getHealth() > 10, "o vestígio não curou");
        ItemStack wings = ModMetals.RELICS.get(Relic.CRYSTAL_WINGS).get().getDefaultInstance();
        helper.assertTrue(wings.canElytraFly(player) && wings.elytraFlightTick(player, 19) && wings.getDamageValue() == 1, "as asas não planam");
        wings.setDamageValue(wings.getMaxDamage() - 1);
        helper.assertTrue(!wings.canElytraFly(player), "asas gastas ainda planam");
        player.discard();
        helper.succeed();
    }
}

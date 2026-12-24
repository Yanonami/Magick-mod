package com.yanonami.magick.entity;

import com.yanonami.magick.Magick;
import com.yanonami.magick.weapon.WeaponGameTests;
import net.minecraft.gametest.framework.GameTestGenerator;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestFunction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;

import java.util.Arrays;
import java.util.Collection;

/** Cada magia da quarta leva fere um inimigo parado à frente do conjurador. */
@GameTestHolder(Magick.MODID)
public final class SpellworkGameTests
{
    private SpellworkGameTests() {}

    @GameTestGenerator
    public static Collection<TestFunction> spells()
    {
        return Arrays.stream(SpellworkEntity.Kind.values()).map(k -> new TestFunction("spellwork_" + k.name().toLowerCase(), "spellwork_" + k.name().toLowerCase(),
                Magick.MODID + ":test_floor", Rotation.NONE, 200, 0, true, helper -> cast(helper, k))).toList();
    }

    private static void cast(GameTestHelper helper, SpellworkEntity.Kind kind)
    {
        var player = WeaponGameTests.caster(helper);
        Husk husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 6.5));
        SpellworkEntity.cast(player, kind);
        helper.succeedWhen(() -> {
            helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), kind + " não feriu o alvo");
            player.discard();
        });
    }
}

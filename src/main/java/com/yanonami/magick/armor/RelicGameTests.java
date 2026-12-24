package com.yanonami.magick.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModMetals;
import com.yanonami.magick.weapon.WeaponGameTests;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** As Manoplas do Titã: um soco no alvo abala o chão e fere quem está perto dele. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class RelicGameTests
{
    private RelicGameTests() {}

    @GameTest(template = "test_floor", batch = "relics")
    public static void quake(GameTestHelper helper)
    {
        var player = WeaponGameTests.caster(helper);
        player.setItemSlot(EquipmentSlot.CHEST, ModMetals.RELICS.get(Relic.TITAN_GAUNTLETS).get().getDefaultInstance());
        Husk target = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 4.5));
        Husk near = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(6.5, 2, 5.5));
        // Soca a cada tick (como um jogador faria) até o abalo pegar; o abalo tem recarga de 1 s.
        helper.onEachTick(() -> target.hurt(player.damageSources().playerAttack(player), 1f));
        helper.succeedWhen(() -> {
            helper.assertTrue(near.getHealth() < near.getMaxHealth(), "a onda de choque não feriu o vizinho");
            player.discard();
        });
    }
}

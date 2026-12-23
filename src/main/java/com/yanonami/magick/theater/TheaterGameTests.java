package com.yanonami.magick.theater;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** As regras da Pompom: a virada sempre acontece na metade da vida, ela é intocável enquanto vira e cresce; morta, deixa o espólio. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class TheaterGameTests
{
    private TheaterGameTests() {}

    @GameTest(template = "test_floor", batch = "pompom", timeoutTicks = 300)
    public static void turn(GameTestHelper helper)
    {
        PompomEntity p = ModEntities.POMPOM.get().create(helper.getLevel());
        helper.assertTrue(p != null, "sem Pompom");
        Vec3 at = helper.absoluteVec(new Vec3(4.5, 2, 4.5));
        p.moveTo(at.x, at.y, at.z, 0, 0);
        helper.getLevel().addFreshEntity(p);
        float small = p.getBbWidth();
        p.hurt(p.damageSources().generic(), 100000);
        helper.assertTrue(p.isAlive() && p.getHealth() <= p.getMaxHealth() / 2 && p.getHealth() > p.getMaxHealth() / 2 - 1, "pulou a virada: " + p.getHealth());
        helper.runAfterDelay(3, () -> helper.assertTrue(p.stage() == PompomEntity.TURN && !p.hurt(p.damageSources().generic(), 50), "não virou ou apanhou virando"));
        helper.runAfterDelay(PompomEntity.TURN_TICKS + 5, () -> {
            helper.assertTrue(p.stage() == PompomEntity.BIZARRE && p.getBbWidth() > small * 1.4f, "não cresceu");
            p.hurt(p.damageSources().generic(), 100000);
        });
        helper.runAfterDelay(PompomEntity.TURN_TICKS + PompomEntity.DEATH_TICKS + 20, () -> {
            helper.assertTrue(p.isRemoved(), "não sumiu depois de morrer");
            var drops = helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(p.blockPosition()).inflate(20));
            helper.assertTrue(drops.stream().anyMatch(i -> i.getItem().is(Items.TOTEM_OF_UNDYING)), "sem espólio");
            drops.forEach(net.minecraft.world.entity.Entity::discard);
            helper.succeed();
        });
    }
}

package com.yanonami.magick.world;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.WizardEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestGenerator;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestFunction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.gametest.GameTestHolder;

import java.util.Arrays;
import java.util.Collection;

/** Constrói cada estrutura no ar, acima da área de teste (cada uma numa altura), e confere baú, gerador e magos. */
@GameTestHolder(Magick.MODID)
public final class StructureGameTests
{
    private StructureGameTests() {}

    @GameTestGenerator
    public static Collection<TestFunction> structures()
    {
        return Arrays.stream(Blueprint.values()).map(bp -> new TestFunction("structures", "structure_" + bp.id,
                Magick.MODID + ":test_floor", Rotation.NONE, 100, 0, true, h -> build(h, bp))).toList();
    }

    private static void build(GameTestHelper helper, Blueprint bp)
    {
        BlockPos o = helper.absolutePos(new BlockPos(2, 40 + bp.ordinal() * 26, 2));
        int r = bp.radius;
        BoundingBox all = new BoundingBox(o.getX() - r, o.getY() - 30, o.getZ() - r, o.getX() + r, o.getY() + 30, o.getZ() + r);
        bp.build(new Build(helper.getLevel(), all, o, 12345L));
        int chests = 0, spawners = 0;
        for (BlockPos p : BlockPos.betweenClosed(o.offset(-r, -r, -r), o.offset(r, Math.max(bp.height, r), r)))
        {
            if (helper.getLevel().getBlockState(p).is(Blocks.CHEST)) chests++;
            if (helper.getLevel().getBlockState(p).is(Blocks.SPAWNER))
            {
                spawners++;
                helper.getLevel().setBlock(p, Blocks.AIR.defaultBlockState(), 2);   // nada de criaturas caindo nos outros testes
            }
        }
        var wizards = helper.getLevel().getEntitiesOfClass(WizardEntity.class, new AABB(o).inflate(r + 2, 30, r + 2));
        int expect = switch (bp) { case MAGE_SCHOOL -> 6; case WIZARD_VILLAGE -> 9; case CHAPEL -> 1; default -> 0; };
        wizards.forEach(w -> w.discard());
        helper.assertTrue(wizards.size() == expect, bp.id + ": " + wizards.size() + " magos, esperado " + expect);
        helper.assertTrue(bp == Blueprint.WIZARD_VILLAGE || chests > 0, bp.id + ": sem baú");
        helper.assertTrue(bp != Blueprint.MONSTER_NEST || spawners == 2, bp.id + ": " + spawners + " geradores");
        helper.succeed();
    }
}

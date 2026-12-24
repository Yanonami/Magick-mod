package com.yanonami.magick.patron;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** Os dez patronos existem e nascem; a bússola aponta para a direção certa. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class PatronGameTests
{
    private PatronGameTests() {}

    @GameTest(template = "test_floor", batch = "patrons")
    public static void allTen(GameTestHelper helper)
    {
        for (SpellElement e : SpellElement.values())
        {
            EntityType<? extends PatronEntity> type = Patrons.type(e);
            helper.assertTrue(type != null, "sem patrono: " + e.id());
            helper.assertTrue(Patrons.fragment(e) != null, "sem fragmento: " + e.id());
            PatronEntity p = helper.spawn(type, 4, 2, 4);
            helper.assertTrue(p.element() == e, "elemento errado: " + e.id());
            p.discard();
        }
        helper.succeed();
    }

    @GameTest(template = "test_floor", batch = "patrons")
    public static void compassDirections(GameTestHelper helper)
    {
        helper.assertTrue(PatronLocator.direction(new Vec3(0, 0, -10)).equals("n"), "norte");
        helper.assertTrue(PatronLocator.direction(new Vec3(10, 0, 0)).equals("e"), "leste");
        helper.assertTrue(PatronLocator.direction(new Vec3(0, 0, 10)).equals("s"), "sul");
        helper.assertTrue(PatronLocator.direction(new Vec3(-10, 0, 0)).equals("w"), "oeste");
        helper.assertTrue(PatronLocator.direction(new Vec3(7, 0, -7)).equals("ne"), "nordeste");
        helper.succeed();
    }
}

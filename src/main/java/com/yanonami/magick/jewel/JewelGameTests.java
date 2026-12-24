package com.yanonami.magick.jewel;

import com.mojang.authlib.GameProfile;
import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModItems;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

/** As joias só contam no espaço do tipo certo, e os bônus entram e saem com elas. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class JewelGameTests
{
    private JewelGameTests() {}

    @GameTest(template = "test_floor", batch = "jewels")
    public static void bonuses(GameTestHelper helper)
    {
        ServerPlayer p = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "jewel_test"));
        double health = p.getAttributeValue(Attributes.MAX_HEALTH);
        JewelData.set(p, 0, ModItems.jewel(JewelKind.RING, SpellElement.FIRE).getDefaultInstance());
        JewelData.set(p, 2, ModItems.jewel(JewelKind.NECKLACE, SpellElement.NATURE).getDefaultInstance());
        JewelData.set(p, 3, ModItems.jewel(JewelKind.RING, SpellElement.AIR).getDefaultInstance());   // anel no espaço de bracelete: não conta
        JewelBonuses.refresh(p);
        helper.assertTrue(JewelData.worn(p).size() == 2, "joias contadas: " + JewelData.worn(p).size());
        helper.assertTrue(JewelBonuses.bonusMana(p) == JewelBonuses.RING_MANA, "mana: " + JewelBonuses.bonusMana(p));
        helper.assertTrue(Math.abs(JewelBonuses.spellBonus(p, SpellElement.FIRE) - 0.09) < 1e-6, "dano de fogo: " + JewelBonuses.spellBonus(p, SpellElement.FIRE));
        helper.assertTrue(Math.abs(JewelBonuses.spellBonus(p, SpellElement.ICE) - 0.03) < 1e-6, "dano de gelo: " + JewelBonuses.spellBonus(p, SpellElement.ICE));
        helper.assertTrue(p.getAttributeValue(Attributes.MAX_HEALTH) == health + JewelBonuses.NECKLACE_HEALTH + 2, "vida: " + p.getAttributeValue(Attributes.MAX_HEALTH));
        for (int i = 0; i < JewelData.SLOTS; i++)
            JewelData.set(p, i, net.minecraft.world.item.ItemStack.EMPTY);
        JewelBonuses.refresh(p);
        helper.assertTrue(p.getAttributeValue(Attributes.MAX_HEALTH) == health, "a vida não voltou");
        helper.succeed();
    }
}

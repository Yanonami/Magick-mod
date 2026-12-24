package com.yanonami.magick.domain;

import com.yanonami.magick.Magick;
import com.yanonami.magick.skill.SkillTree;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** Cada elemento tem o seu nó de domínio, depois da maestria, e a cúpula abre e fecha na linha do tempo certa. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class DomainGameTests
{
    private DomainGameTests() {}

    @GameTest(template = "test_floor", batch = "domains")
    public static void nodes(GameTestHelper helper)
    {
        for (SpellElement e : SpellElement.values())
        {
            var n = SkillTree.get(Domains.node(e));
            helper.assertTrue(n != null, "sem domínio: " + e);
            helper.assertTrue(n.requires().contains(SkillTree.elementBranch(e) + ".mastery"), "domínio sem maestria: " + e);
        }
        DomainEntity d = new DomainEntity(com.yanonami.magick.registry.ModEntities.DOMAIN.get(), helper.getLevel());
        helper.assertTrue(d.radius(0) == 0, "começa fechado");
        d.tickCount = DomainEntity.OPEN + 10;
        helper.assertTrue(d.radius(0) == DomainEntity.RADIUS, "aberto");
        d.tickCount = DomainEntity.LIFE;
        helper.assertTrue(d.radius(0) == 0, "fechou");
        helper.succeed();
    }

    /** A coreografia fica dentro do domínio e é a mesma para a mesma semente (servidor e cliente desenham igual). */
    @GameTest(template = "test_floor", batch = "domains")
    public static void hazards(GameTestHelper helper)
    {
        for (int i = 0; i < 200; i++)
        {
            helper.assertTrue(DomainHazards.meteorTarget(42, i).length() < DomainEntity.RADIUS, "meteoro fora");
            helper.assertTrue(DomainHazards.meteorTarget(42, i).equals(DomainHazards.meteorTarget(42, i)), "meteoro mudou");
            helper.assertTrue(DomainHazards.column(42, i * 3, i % 4).length() < DomainEntity.RADIUS - 1, "coluna fora");
            var path = DomainHazards.bladePath(42, i);
            helper.assertTrue(path[0].distanceTo(path[1]) > 8, "lâmina curta demais");
        }
        helper.assertTrue(DomainHazards.meteorLands(1) > DomainHazards.meteorLands(0), "ordem dos meteoros");
        helper.assertTrue(DomainHazards.flareRadius(0) > 0 && DomainHazards.flareRadius(DomainHazards.FLARE_RUN + 1) < 0, "onda de fogo");
        helper.succeed();
    }

    /** A chuva de meteoros fere um inimigo parado dentro do domínio. */
    @GameTest(template = "test_floor", batch = "domain_meteor", timeoutTicks = 500)
    public static void meteors(GameTestHelper helper)
    {
        var player = com.yanonami.magick.weapon.WeaponGameTests.caster(helper);
        com.yanonami.magick.arcana.ArcanaData.set(player, com.yanonami.magick.arcana.Arcana.values()[0]);
        DomainEntity d = com.yanonami.magick.registry.ModEntities.DOMAIN.get().create(helper.getLevel());
        d.setup(player, SpellElement.EARTH);
        helper.getLevel().addFreshEntity(d);
        net.minecraft.world.entity.monster.Husk husk = helper.spawnWithNoFreeWill(net.minecraft.world.entity.EntityType.HUSK, new net.minecraft.world.phys.Vec3(5.5, 2, 6.5));
        husk.setInvulnerable(false);
        helper.succeedWhen(() -> helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), "nenhum meteoro acertou"));
    }
}

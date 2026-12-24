package com.yanonami.magick.weapon;

import com.mojang.authlib.GameProfile;
import com.yanonami.magick.Magick;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.mana.PlayerMana;
import com.yanonami.magick.registry.ModWeapons;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestGenerator;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestFunction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;

/** Um teste por arma (gradlew runGameTestServer): o poder gasta a mana certa e fere um inimigo à frente. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class WeaponGameTests
{
    private WeaponGameTests() {}

    @GameTestGenerator
    public static Collection<TestFunction> powers()
    {
        // Um lote por arma: rodam em fila, para o poder de uma não ferir o alvo da outra.
        return Arrays.stream(ArcaneWeapon.values()).map(w -> new TestFunction("weapon_" + w.id, "weapon_" + w.id,
                Magick.MODID + ":test_floor", Rotation.NONE, 100, 0, true, helper -> power(helper, w))).toList();
    }

    /** O Chicote de Ossos ergue o inimigo para onde o dono olha, bate com ele em outro e o arremessa ao soltar. */
    @GameTest(template = "test_floor", batch = "puppet", setupTicks = 20) // espera o mapa em volta carregar
    public static void puppet(GameTestHelper helper)
    {
        ServerPlayer player = caster(helper);
        Husk husk = helper.spawn(EntityType.HUSK, new Vec3(5.5, 2, 6.5));
        Husk other = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(9.5, 2, 5.5));
        double floor = husk.getY();
        ItemStack stack = ModWeapons.WEAPONS.get(ArcaneWeapon.SPINE_LASH).get().getDefaultInstance();
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        stack.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        player.setXRot(-30);
        helper.runAfterDelay(15, () -> {
            helper.assertTrue(husk.getY() > floor + 1.5, "não ergueu: " + (husk.getY() - floor));
            player.setXRot(8);
            player.setYRot(-53); // gira a mira para cima do outro
        });
        helper.runAfterDelay(24, () -> {
            helper.assertTrue(other.getHealth() < other.getMaxHealth(), "o balanço não feriu o outro inimigo");
            other.discard();
            player.setXRot(-10);
            player.setYRot(0);
        });
        helper.runAfterDelay(34, player::stopUsingItem);
        helper.runAfterDelay(38, () -> {
            helper.assertTrue(husk.getZ() > player.getZ() + 6, "não arremessou: " + (husk.getZ() - player.getZ()));
            husk.discard();
            player.discard();
            helper.succeed();
        });
    }

    /** Uma flecha solta antes da hora custa pouca mana e não salta. */
    @GameTest(template = "test_floor", batch = "short_shot")
    public static void shortShot(GameTestHelper helper)
    {
        ServerPlayer player = caster(helper);
        Husk husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 6.5));
        ItemStack stack = ModWeapons.WEAPONS.get(ArcaneWeapon.AZURE_BOW).get().getDefaultInstance();
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        stack.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        stack.releaseUsing(helper.getLevel(), player, stack.getUseDuration() - 10);
        int left = ManaCapability.get(player).orElseThrow().getMana();
        helper.assertTrue(left == PlayerMana.MAX_MANA - WeaponItem.ARROW_MANA, "mana restante: " + left);
        helper.succeedWhen(() -> {
            helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), "a flecha não feriu o alvo");
            player.discard();
        });
    }

    /** A flecha puxada até o fim salta do primeiro alvo para outro fora da linha de tiro, mais fraca. */
    @GameTest(template = "test_floor", batch = "ricochet")
    public static void ricochet(GameTestHelper helper)
    {
        ServerPlayer player = caster(helper);
        Husk first = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 6.5));
        Husk second = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(9.5, 2, 6.5));
        WeaponStrikeEntity.unleash(player, ArcaneWeapon.AZURE_BOW);
        helper.succeedWhen(() -> {
            helper.assertTrue(second.getHealth() < second.getMaxHealth(), "a flecha não saltou");
            helper.assertTrue(first.getHealth() < second.getHealth(), "o salto não perdeu força");
            player.discard();
        });
    }

    /** Um jogador na beira do piso de teste, olhando para (5.5, 2, 6.5). */
    /** A postura da Montanha Partida anula o golpe e devolve um contra-ataque. */
    @GameTest(template = "test_floor", batch = "parry")
    public static void parry(GameTestHelper helper)
    {
        ServerPlayer player = caster(helper);
        Husk husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 4.5));
        player.setItemInHand(InteractionHand.MAIN_HAND, ModWeapons.WEAPONS.get(ArcaneWeapon.GLACIER_GREATSWORD).get().getDefaultInstance());
        player.getMainHandItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        helper.runAfterDelay(3, () -> {
            // O jogador de mentira é imune a tudo (o evento de ataque nem chega a rodar): chama o contra-ataque direto.
            helper.assertTrue(WeaponStrikeEntity.parry(player, husk), "o golpe não foi anulado");
            helper.assertTrue(!WeaponStrikeEntity.parry(player, husk), "anulou duas vezes");
            helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), "sem contra-ataque");
            player.discard();
            helper.succeed();
        });
    }

    public static ServerPlayer caster(GameTestHelper helper)
    {
        // O jogador de mentira do Minecraft não tem canal de rede e quebra com os pacotes do mod; o do Forge serve.
        ServerPlayer player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "arma"));
        Vec3 at = helper.absoluteVec(new Vec3(5.5, 2, 2.5));
        player.moveTo(at.x, at.y, at.z, 0, 20);
        helper.getLevel().addFreshEntity(player);
        return player;
    }

    private static void power(GameTestHelper helper, ArcaneWeapon weapon)
    {
        ServerPlayer player = caster(helper);
        Husk husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 6.5));
        ItemStack stack = ModWeapons.WEAPONS.get(weapon).get().getDefaultInstance();
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);

        stack.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        if (weapon == ArcaneWeapon.UMBRA_ROSE || weapon == ArcaneWeapon.AZURE_BOW)
            stack.releaseUsing(helper.getLevel(), player, stack.getUseDuration() - 20);

        int left = ManaCapability.get(player).orElseThrow().getMana();
        helper.assertTrue(left == PlayerMana.MAX_MANA - weapon.mana, "mana restante: " + left);
        helper.succeedWhen(() -> {
            helper.assertTrue(husk.getHealth() < husk.getMaxHealth(), weapon.id + " não feriu o alvo");
            player.discard();
        });
    }
}

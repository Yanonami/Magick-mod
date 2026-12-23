package com.yanonami.magick.devourer;

import com.mojang.authlib.GameProfile;
import com.yanonami.magick.Magick;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

/**
 * As regras do grimório: só o que o dono matou depois do pacto entra no livro; o livro chama no máximo
 * {@link Servants#MAX} mortos, só de perto; os mortos se recusam a mirar o dono.
 */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class QuorvathGameTests
{
    private static final ResourceLocation ZOMBIE = ResourceLocation.fromNamespaceAndPath("minecraft", "zombie");

    private QuorvathGameTests() {}

    @GameTest(template = "test_floor", batch = "quorvath")
    public static void grimoire(GameTestHelper helper)
    {
        ServerPlayer player = FakePlayerFactory.get(helper.getLevel(), new GameProfile(UUID.randomUUID(), "quorvath_test"));
        player.getAbilities().instabuild = true;
        Vec3 at = helper.absoluteVec(new Vec3(4.5, 2, 4.5));
        player.moveTo(at.x, at.y, at.z);
        Zombie before = helper.spawn(EntityType.ZOMBIE, 2, 2, 2);
        before.hurt(player.damageSources().playerAttack(player), 1000);
        helper.assertFalse(QuorvathData.knows(player, ZOMBIE), "anotou antes do pacto");
        QuorvathData.grant(player);
        Zombie after = helper.spawn(EntityType.ZOMBIE, 2, 2, 2);
        after.hurt(player.damageSources().playerAttack(player), 1000);
        helper.assertTrue(QuorvathData.knows(player, ZOMBIE), "não anotou a morte");

        // O livro fica fora do mundo: no mundo ele sumiria sem um dono de verdade na lista de jogadores.
        QuorvathEntity book = QuorvathEntity.make(helper.getLevel(), player, QuorvathEntity.BOOK);
        book.moveTo(at.x + 1, at.y, at.z);
        helper.assertTrue(Servants.summon(player, book, ResourceLocation.fromNamespaceAndPath("minecraft", "skeleton")) == Servants.Result.UNKNOWN, "chamou quem não está no livro");
        for (int i = 0; i < Servants.MAX; i++)
            helper.assertTrue(Servants.summon(player, book, ZOMBIE) == Servants.Result.SUMMONED, "não chamou o morto " + i);
        helper.assertTrue(Servants.summon(player, book, ZOMBIE) == Servants.Result.FULL, "passou do limite");
        var dead = helper.getLevel().getEntitiesOfClass(Mob.class, new AABB(player.blockPosition()).inflate(16), m -> Servants.owner(m) != null);
        helper.assertTrue(dead.size() == Servants.MAX, "mortos no mundo: " + dead.size());
        for (Mob m : dead)
        {
            m.setTarget(player);
            helper.assertTrue(m.getTarget() != player, "um morto mirou o dono");
        }
        book.moveTo(at.x + 30, at.y, at.z);
        dead.forEach(Mob::discard);
        helper.assertTrue(Servants.summon(player, book, ZOMBIE) == Servants.Result.FAR, "chamou de longe");

        // Agachado, mão vazia, clique direito no chão: o bichinho do ombro vira o grimório ali.
        QuorvathEntity shoulder = QuorvathEntity.make(helper.getLevel(), player, QuorvathEntity.SHOULDER);
        helper.getLevel().addFreshEntity(shoulder);
        QuorvathEvents.track(player, shoulder);
        player.setShiftKeyDown(true);
        net.minecraft.core.BlockPos ground = helper.absolutePos(new net.minecraft.core.BlockPos(4, 1, 4));
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(new net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock(player, net.minecraft.world.InteractionHand.MAIN_HAND, ground,
                new net.minecraft.world.phys.BlockHitResult(Vec3.atCenterOf(ground), net.minecraft.core.Direction.UP, ground, false)));
        helper.assertTrue(shoulder.mode() == QuorvathEntity.BOOK && shoulder.blockPosition().equals(ground.above()), "não virou o grimório: modo " + shoulder.mode() + " em " + shoulder.blockPosition());
        shoulder.discard();

        // Três punhaladas com a adaga perto do ritual de sacrifício completo: Quorvath morre e o pacto acaba.
        net.minecraft.core.BlockPos altar = helper.absolutePos(new net.minecraft.core.BlockPos(4, 2, 4));
        helper.getLevel().setBlockAndUpdate(altar, com.yanonami.magick.registry.ModBlocks.SACRIFICIAL_ALTAR.get().defaultBlockState());
        for (int[] b : com.yanonami.magick.patron.SacrificeRitual.BRAZIERS)
            helper.getLevel().setBlockAndUpdate(altar.offset(b[0], 0, b[1]), com.yanonami.magick.registry.ModBlocks.SOUL_BRAZIER.get().defaultBlockState().setValue(com.yanonami.magick.block.SoulBrazierBlock.LIT, true));
        for (int[] st : com.yanonami.magick.patron.SacrificeRitual.STONES)
            helper.getLevel().setBlockAndUpdate(altar.offset(st[0], 0, st[1]), com.yanonami.magick.registry.ModBlocks.BLOODSTONE.get().defaultBlockState());
        player.moveTo(altar.getX() + 0.5, altar.getY() + 1, altar.getZ() + 1.5);
        for (int i = 1; i < QuorvathRitual.STABS; i++)
            helper.assertTrue(QuorvathRitual.stab(player) && QuorvathData.has(player), "morreu cedo, na punhalada " + i);
        helper.assertTrue(QuorvathRitual.stab(player) && !QuorvathData.has(player), "não morreu na terceira punhalada");
        helper.assertFalse(QuorvathData.knows(player, ZOMBIE), "o livro não foi esquecido");
        helper.succeed();
    }
}

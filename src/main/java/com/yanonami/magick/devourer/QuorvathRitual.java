package com.yanonami.magick.devourer;

import com.yanonami.magick.block.SoulBrazierBlock;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.patron.SacrificeRitual;
import com.yanonami.magick.registry.ModBlocks;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.List;

/**
 * O pacto de Quorvath: o ritual de sacrifício completo ({@link SacrificeRitual}) com mais quatro colunas a 5 blocos
 * do altar nas direções retas (duas Pedras de Sangue e um Braseiro de Almas aceso em cima). De noite, com um
 * fragmento de cada um dos sete patronos no inventário, a Estrela do Nether usada no altar começa a cerimônia.
 */
public final class QuorvathRitual
{
    public static final int COLUMN = 5;
    private static final int[][] SIDES = {{0, -COLUMN}, {COLUMN, 0}, {0, COLUMN}, {-COLUMN, 0}};

    public enum Result { BEGUN, INCOMPLETE, DAY, FRAGMENTS, ALREADY, BUSY, HAS_PATRON }

    private QuorvathRitual() {}

    public static List<BlockPos> problems(Level level, BlockPos altar)
    {
        List<BlockPos> wrong = new ArrayList<>(SacrificeRitual.problems(level, altar));
        for (int[] s : SIDES)
            for (int y = 0; y < 3; y++)
            {
                BlockPos p = altar.offset(s[0], y, s[1]);
                BlockState st = level.getBlockState(p);
                boolean ok = y < 2 ? st.is(ModBlocks.BLOODSTONE.get()) : st.is(ModBlocks.SOUL_BRAZIER.get()) && st.getValue(SoulBrazierBlock.LIT);
                if (!ok)
                    wrong.add(p);
            }
        return wrong;
    }

    /** Punhaladas seguidas (até 5 s entre elas) que matam Quorvath. */
    public static final int STABS = 3, STAB_GAP = 100;
    private static final java.util.Map<java.util.UUID, long[]> STABBED = new java.util.HashMap<>();

    /**
     * A Adaga Sacrificial usada perto de um ritual de sacrifício completo por quem tem Quorvath: na terceira
     * punhalada ele morre e o pacto acaba (o jogador volta a poder ter um patrono). Devolve false se o jogador não
     * tem Quorvath (a adaga faz o que fazia antes).
     */
    public static boolean stab(ServerPlayer player)
    {
        if (!QuorvathData.has(player))
            return false;
        ServerLevel level = player.serverLevel();
        if (SacrificeRitual.findAltar(level, player.blockPosition(), 6) == null)
        {
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.magick.quorvath.stab_altar").withStyle(net.minecraft.ChatFormatting.RED), true);
            return true;
        }
        long now = level.getGameTime();
        long[] s = STABBED.get(player.getUUID());
        int count = s != null && now - s[1] <= STAB_GAP ? (int) s[0] + 1 : 1;
        STABBED.put(player.getUUID(), new long[] {count, now});
        double x = player.getX(), y = player.getY() + 1.6, z = player.getZ();
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(new org.joml.Vector3f(0.7f, 0.04f, 0.1f), 1.4f), x, y, z, 20 * count, 0.3, 0.3, 0.3, 0.05);
        level.playSound(null, x, y, z, net.minecraft.sounds.SoundEvents.TRIDENT_HIT, net.minecraft.sounds.SoundSource.PLAYERS, 1f, 0.6f);
        level.playSound(null, x, y, z, net.minecraft.sounds.SoundEvents.WARDEN_HURT, net.minecraft.sounds.SoundSource.PLAYERS, 0.8f, 1.4f + count * 0.1f);
        if (count < STABS)
        {
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.magick.quorvath.stab", count, STABS).withStyle(net.minecraft.ChatFormatting.DARK_RED), true);
            return true;
        }
        STABBED.remove(player.getUUID());
        QuorvathEvents.kill(player);
        player.sendSystemMessage(net.minecraft.network.chat.Component.translatable("message.magick.quorvath.killed").withStyle(net.minecraft.ChatFormatting.DARK_RED));
        return true;
    }

    /** Tenta começar; só gasta a estrela e os fragmentos se começar. */
    public static Result begin(ServerLevel level, BlockPos altar, ServerPlayer player, ItemStack star)
    {
        if (QuorvathData.has(player))
            return Result.ALREADY;
        // Ele não divide o dono: o patrono atual (mesmo caído) tem de ser sacrificado antes.
        if (com.yanonami.magick.patron.PatronData.state(player) != com.yanonami.magick.patron.PatronData.State.NONE)
            return Result.HAS_PATRON;
        if (!problems(level, altar).isEmpty())
            return Result.INCOMPLETE;
        if (!level.isNight())
            return Result.DAY;
        Inventory inv = player.getInventory();
        for (SpellElement e : QuorvathEntity.FED)
        {
            Item f = Patrons.fragment(e);
            if (f == null || inv.countItem(f) < 1)
                return Result.FRAGMENTS;
        }
        if (!level.getEntities(ModEntities.QUORVATH.get(), new AABB(altar).inflate(16), q -> q.mode() == QuorvathEntity.RITE).isEmpty())
            return Result.BUSY;
        if (!player.getAbilities().instabuild)
        {
            star.shrink(1);
            for (SpellElement e : QuorvathEntity.FED)
                inv.clearOrCountMatchingItems(s -> s.is(Patrons.fragment(e)), 1, player.inventoryMenu.getCraftSlots());
        }
        // O pacto vale desde já: se a cerimônia for interrompida, ele aparece no ombro do mesmo jeito.
        QuorvathData.grant(player);
        QuorvathEvents.track(player, QuorvathEntity.rite(level, altar, player));
        return Result.BEGUN;
    }
}

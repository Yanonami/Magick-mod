package com.yanonami.magick.spell;

import com.yanonami.magick.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

/**
 * Muralha de Pedra: ergue um muro de 5 blocos de largura e 3 de altura, de frente para o mago,
 * subindo fileira a fileira a partir do centro. Desmorona sozinho depois de ~10 s.
 */
public class EarthWallSpell implements Spell
{
    private static final int HALF_WIDTH = 2, HEIGHT = 3;
    private static final double REACH = 10;

    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 60;
    }

    /** O chão do centro do muro: onde o mago mira (até 10 blocos) ou 3 blocos à frente. */
    private static @Nullable BlockPos center(ServerLevel level, ServerPlayer caster)
    {
        HitResult hit = caster.pick(REACH, 1f, false);
        if (hit instanceof BlockHitResult block && hit.getType() == HitResult.Type.BLOCK)
        {
            BlockPos pos = block.getBlockPos();
            if (block.getDirection() == Direction.UP && EarthFx.isGround(level, pos))
                return pos;
            return EarthFx.findGround(level, pos.relative(block.getDirection()), 1, 3);
        }
        return BoulderSpell.groundAhead(level, caster, 3);
    }

    @Override
    public boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        return center(level, caster) != null || BoulderSpell.needGround(caster);
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        BlockPos center = center(level, caster);
        if (center == null)
            return;
        // O muro fica atravessado na frente do mago, alinhado à grade de blocos.
        Vec3 look = BoulderSpell.flatLook(caster);
        Direction along = Math.abs(look.x) > Math.abs(look.z) ? Direction.SOUTH : Direction.EAST;
        BlockState material = EarthFx.material(level, center);
        Vec3 top = Vec3.atBottomCenterOf(center.above());
        EarthFx.crack(level, material, top, 30, 1.5);
        level.playSound(null, top.x, top.y, top.z, SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.4f, 0.5f);
        SpellFx.castBurst(level, SpellElement.EARTH, SpellFx.handPosition(caster), new Vec3(0, -1, 0));

        for (int i = -HALF_WIDTH; i <= HALF_WIDTH; i++)
        {
            BlockPos ground = EarthFx.findGround(level, center.relative(along, i), 2, 3);
            if (ground == null)
                continue;
            BlockState columnMaterial = EarthFx.material(level, ground);
            for (int h = 1; h <= HEIGHT; h++)
            {
                BlockPos pos = ground.above(h);
                int delay = (h - 1) * 3 + Math.abs(i);
                boolean loud = h == 1 || i == 0;
                SpellScheduler.schedule(delay, () -> raise(level, caster, pos, columnMaterial, loud));
            }
        }
    }

    private static void raise(ServerLevel level, ServerPlayer caster, BlockPos pos, BlockState material, boolean loud)
    {
        BlockState there = level.getBlockState(pos);
        boolean free = (there.isAir() || there.canBeReplaced()) && there.getFluidState().isEmpty()
                && level.getEntitiesOfClass(LivingEntity.class, new AABB(pos)).isEmpty();
        if (!free || !caster.mayBuild() || !level.mayInteract(caster, pos))
            return;
        BlockState wall = ModBlocks.EARTH_WALL.get().defaultBlockState();
        BlockSnapshot snapshot = BlockSnapshot.create(level.dimension(), level, pos);
        level.setBlock(pos, wall, 3);
        if (ForgeEventFactory.onBlockPlace(caster, snapshot, Direction.UP))
        {
            snapshot.restore(true, false); // área protegida: desfaz
            return;
        }
        Vec3 c = Vec3.atCenterOf(pos);
        level.sendParticles(EarthFx.dust(material), c.x, c.y - 0.4, c.z, 10, 0.35, 0.2, 0.35, 0.1);
        if (loud)
            level.playSound(null, c.x, c.y, c.z, SoundEvents.DRIPSTONE_BLOCK_PLACE, SoundSource.PLAYERS, 1.2f, 0.6f);
    }
}

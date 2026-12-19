package com.yanonami.magick.spell;

import com.yanonami.magick.entity.BoulderEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/** Rocha Arremessada: arranca uma rocha do chão, ergue na frente do mago e arremessa para onde ele mira. */
public class BoulderSpell implements Spell
{
    @Override
    public int manaCost()
    {
        return 25;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    /** Direção horizontal para onde o jogador olha. */
    static Vec3 flatLook(ServerPlayer caster)
    {
        Vec3 look = caster.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z);
        return flat.lengthSqr() < 1e-4 ? Vec3.directionFromRotation(0, caster.getYRot()) : flat.normalize();
    }

    /** O chão "distance" blocos à frente do jogador, ou null se não houver. */
    static @Nullable BlockPos groundAhead(ServerLevel level, ServerPlayer caster, double distance)
    {
        Vec3 p = caster.position().add(flatLook(caster).scale(distance));
        return EarthFx.findGround(level, BlockPos.containing(p.x, caster.getY() - 1, p.z), 1, 3);
    }

    /** Mensagem padrão das magias de Terra quando não há chão para usar. */
    static boolean needGround(ServerPlayer caster)
    {
        caster.displayClientMessage(Component.translatable("message.magick.need_ground").withStyle(ChatFormatting.GOLD), true);
        return false;
    }

    @Override
    public boolean canCast(ServerLevel level, ServerPlayer caster)
    {
        return groundAhead(level, caster, 2) != null || needGround(caster);
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        BlockPos ground = groundAhead(level, caster, 2);
        if (ground == null)
            return;
        BlockState material = EarthFx.material(level, ground);
        Vec3 p = caster.position().add(flatLook(caster).scale(2));
        Vec3 top = new Vec3(p.x, ground.getY() + 1, p.z);
        level.addFreshEntity(new BoulderEntity(level, caster, top, material));
        EarthFx.crack(level, material, top, 25, 0.4);
        SpellFx.castBurst(level, SpellElement.EARTH, SpellFx.handPosition(caster), new Vec3(0, -1, 0));
    }
}

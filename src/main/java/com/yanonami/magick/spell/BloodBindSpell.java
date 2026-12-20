package com.yanonami.magick.spell;

import com.yanonami.magick.entity.BloodBindEntity;
import com.yanonami.magick.entity.CrimsonLashEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.Comparator;
import java.util.List;

/** Abraço Sanguíneo (Grau II): tentáculos se enrolam em até 6 inimigos por perto, prendem-nos e drenam a vida deles para quem lançou. */
public class BloodBindSpell implements Spell
{
    private static final double RANGE = 10;
    private static final int MAX = 6;

    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 240;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        List<LivingEntity> foes = level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(RANGE, 4, RANGE),
                e -> e.isAlive() && !e.isSpectator() && e != caster && !caster.isAlliedTo(e) && !(e instanceof Player p && p.isCreative())
                        && e.distanceTo(caster) <= RANGE);
        foes.sort(Comparator.comparingDouble(e -> e.distanceToSqr(caster)));
        for (int i = 0; i < Math.min(MAX, foes.size()); i++)
            level.addFreshEntity(new BloodBindEntity(level, caster, foes.get(i)));
        level.sendParticles(CrimsonLashEntity.BLOOD, caster.getX(), caster.getY() + 0.2, caster.getZ(), 40, 2, 0.1, 2, 0.05);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.PLAYERS, 1.5f, 0.8f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.SCULK_CATALYST_BLOOM, SoundSource.PLAYERS, 1.5f, 0.6f);
    }
}

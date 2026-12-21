package com.yanonami.magick.spell;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.VulkharHandEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Mão de Vulkhar (proibida, Fogo): uma fenda em brasa abre no céu sobre o ponto mirado e o braço
 * acorrentado do demônio desce, crava as garras no chão e incendeia tudo em volta. O preço: o sangue
 * de quem lança ferve (dano que a armadura não para, fogo no corpo e fraqueza).
 */
public class VulkharHandSpell implements ForbiddenSpell
{
    public static final float PRICE = 4f;

    @Override
    public Arcana arcana()
    {
        return Arcana.EMBERBLOOD;
    }

    @Override
    public int manaCost()
    {
        return 70;
    }

    @Override
    public int cooldownTicks()
    {
        return 900;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        level.addFreshEntity(new VulkharHandEntity(level, caster, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.FIRE, SpellFx.handPosition(caster), caster.getLookAngle());
        // O preço do sangue.
        caster.hurt(level.damageSources().magic(), PRICE);
        caster.setSecondsOnFire(3);
        caster.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 240, 1));
        level.playSound(null, caster.blockPosition(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.PLAYERS, 1.5f, 0.6f);
    }
}

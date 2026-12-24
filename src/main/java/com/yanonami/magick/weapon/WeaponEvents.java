package com.yanonami.magick.weapon;

import com.yanonami.magick.Magick;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** O contra-ataque da Montanha Partida: o golpe em quem está na postura é anulado. */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class WeaponEvents
{
    private WeaponEvents() {}

    @SubscribeEvent
    public static void onAttack(LivingAttackEvent event)
    {
        if (event.getSource().getEntity() != event.getEntity() && WeaponStrikeEntity.parry(event.getEntity(), event.getSource().getEntity()))
            event.setCanceled(true);
    }
}

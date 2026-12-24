package com.yanonami.magick.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ForbiddenEffectEntity;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Os golpes de mão das manoplas: o Titã solta uma onda de choque, as Glaciais congelam. */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class RelicEvents
{
    /** A onda de choque fere outros com o próprio jogador como fonte; isto evita que ela dispare de novo. */
    private static boolean shaking;

    private RelicEvents() {}

    public static Relic worn(Player p)
    {
        return p.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof RelicItem r ? r.relic : null;
    }

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event)
    {
        if (shaking || !(event.getSource().getEntity() instanceof Player p) || event.getSource().getDirectEntity() != p
                || !(p.level() instanceof ServerLevel server))
            return;
        LivingEntity target = event.getEntity();
        Relic relic = worn(p);
        if (relic == Relic.TITAN_GAUNTLETS)
        {
            event.setAmount(event.getAmount() + 2f);
            long now = server.getGameTime();
            if (now < p.getPersistentData().getLong("magick_titan_quake"))
                return;
            p.getPersistentData().putLong("magick_titan_quake", now + 20);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.STONE.defaultBlockState()), target.getX(), target.getY() + 0.1, target.getZ(), 30, 1.2, 0.1, 1.2, 0.1);
            server.playSound(null, target.blockPosition(), SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.6f, 1.4f);
            shaking = true;
            try
            {
                for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(3),
                        e -> e != p && e != target && e.isAlive() && ForbiddenEffectEntity.hostile(e, p)))
                {
                    e.hurt(p.damageSources().playerAttack(p), 4f);
                    Vec3 out = e.position().subtract(p.position()).multiply(1, 0, 1).normalize();
                    e.knockback(0.8, -out.x, -out.z);
                }
            }
            finally
            {
                shaking = false;
            }
        }
        else if (relic == Relic.FROST_GAUNTLETS)
        {
            target.setTicksFrozen(Math.min(target.getTicksFrozen() + 120, 300));
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), p);
            server.sendParticles(ParticleTypes.SNOWFLAKE, target.getX(), target.getY() + 1, target.getZ(), 12, 0.3, 0.5, 0.3, 0.05);
        }
    }
}

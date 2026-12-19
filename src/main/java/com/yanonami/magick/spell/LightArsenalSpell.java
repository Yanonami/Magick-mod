package com.yanonami.magick.spell;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.LightBladeEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Arsenal de Luz: espadas e lanças de luz saem do chão em volta do mago e ficam em leque atrás dele.
 * Toda vez que ele é atacado, uma delas voa (teleguiada, mas dá para desviar) em quem bateu.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public class LightArsenalSpell implements Spell
{
    /** Jogador → tick do último contra-ataque (um golpe por vez, mesmo levando vários danos juntos). */
    private static final Map<UUID, Integer> LAST_STRIKE = new HashMap<>();

    @Override
    public int manaCost()
    {
        return 60;
    }

    @Override
    public int cooldownTicks()
    {
        return 600;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        // Lançar de novo troca o arsenal antigo por um novo.
        for (LightBladeEntity old : level.getEntitiesOfClass(LightBladeEntity.class, caster.getBoundingBox().inflate(16),
                blade -> blade.getOwner() == caster && blade.state() != LightBladeEntity.FLYING && blade.state() != LightBladeEntity.STUCK))
            old.vanish();

        float yaw = caster.getYRot() * Mth.DEG_TO_RAD;
        for (int i = 0; i < LightBladeEntity.COUNT; i++)
        {
            // Em círculo em volta do mago, uma depois da outra.
            float a = yaw + i * Mth.TWO_PI / LightBladeEntity.COUNT;
            Vec3 at = caster.position().add(-Mth.sin(a) * 1.7, 0, Mth.cos(a) * 1.7);
            BlockPos ground = EarthFx.findGround(level, BlockPos.containing(at.x, at.y + 1, at.z), 1, 3);
            Vec3 spot = new Vec3(at.x, ground == null ? caster.getY() : ground.getY() + 1, at.z);
            int slot = i;
            SpellScheduler.schedule(i * 3, () -> {
                if (!caster.isAlive())
                    return;
                level.addFreshEntity(new LightBladeEntity(level, caster, slot, spot));
                level.playSound(null, spot.x, spot.y, spot.z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.2f, 0.9f + slot * 0.1f);
            });
        }
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, false, 3f), caster.getX(), caster.getY() + 0.1, caster.getZ(), 1, 0, 0, 0, 0);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1f, 1.6f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.PLAYERS, 0.6f, 1.5f);
    }

    /** O mago foi atacado: uma arma de luz vai atrás de quem bateu. */
    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event)
    {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || !(event.getSource().getEntity() instanceof LivingEntity attacker) || attacker == player)
            return;
        int now = player.server.getTickCount();
        Integer last = LAST_STRIKE.get(player.getUUID());
        if (last != null && now - last < 5)
            return;
        if (LightBladeEntity.retaliate(player, attacker))
            LAST_STRIKE.put(player.getUUID(), now);
    }
}

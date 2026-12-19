package com.yanonami.magick.entity;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.phys.Vec3;

/**
 * Movimento do Patrono da Água: na água nada em linha reta até o ponto desejado (subindo e descendo,
 * sem gravidade, virando suave); em terra anda como qualquer criatura, pulando degraus.
 */
public class WaterPatronMoveControl extends MoveControl
{
    public WaterPatronMoveControl(Mob mob)
    {
        super(mob);
    }

    @Override
    public void tick()
    {
        if (!mob.isInWater())
        {
            mob.setNoGravity(false);
            super.tick();
            return;
        }
        mob.setNoGravity(true);
        mob.setSpeed(0f);
        mob.setZza(0f);
        mob.setXxa(0f);
        mob.setYya(0f);
        if (operation != Operation.MOVE_TO)
            return;
        Vec3 to = new Vec3(wantedX - mob.getX(), wantedY + 0.2 - mob.getY(), wantedZ - mob.getZ());
        double dist = to.length();
        if (dist < 0.6)
        {
            operation = Operation.WAIT;
            return;
        }
        float yaw = (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90f;
        mob.setYRot(rotlerp(mob.getYRot(), yaw, 15f));
        mob.yBodyRot = mob.getYRot();
        // Empurra na direção do alvo (o travel do patrono amortece, dando uma velocidade máxima).
        float push = (float) (speedModifier * mob.getAttributeValue(Attributes.MOVEMENT_SPEED)) * 0.09f;
        mob.setDeltaMovement(mob.getDeltaMovement().add(to.scale(push / dist)));
    }
}

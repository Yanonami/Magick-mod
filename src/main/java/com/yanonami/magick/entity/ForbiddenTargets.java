package com.yanonami.magick.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

/** Lista de alvos sincronizada (ids de entidade) para as magias proibidas que o cliente desenha presas a cada alvo. */
final class ForbiddenTargets
{
    private ForbiddenTargets() {}

    @SuppressWarnings("unchecked")
    static EntityDataAccessor<Integer>[] define(Class<? extends Entity> type, int count)
    {
        EntityDataAccessor<Integer>[] out = new EntityDataAccessor[count];
        for (int i = 0; i < count; i++)
            out[i] = SynchedEntityData.defineId(type, EntityDataSerializers.INT);
        return out;
    }

    static @Nullable LivingEntity get(Entity owner, EntityDataAccessor<Integer> key)
    {
        int id = owner.getEntityData().get(key);
        return id >= 0 && owner.level().getEntity(id) instanceof LivingEntity le && le.isAlive() ? le : null;
    }
}

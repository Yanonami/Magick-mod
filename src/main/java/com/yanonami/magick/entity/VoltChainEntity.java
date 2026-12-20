package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Corrente Voltaica, só o visual: a entidade fica na mão de quem lançou e guarda os pontos por onde o
 * raio saltou (relativos a ela, sincronizados como texto). O dano já foi dado na hora pelo feitiço.
 */
public class VoltChainEntity extends Entity
{
    public static final int LIFE = 12;
    private static final EntityDataAccessor<String> POINTS = SynchedEntityData.defineId(VoltChainEntity.class, EntityDataSerializers.STRING);

    public VoltChainEntity(EntityType<? extends VoltChainEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public VoltChainEntity(Level level, Vec3 hand, List<Vec3> points)
    {
        this(ModEntities.VOLT_CHAIN.get(), level);
        setPos(hand);
        StringBuilder sb = new StringBuilder();
        for (Vec3 p : points)
        {
            Vec3 r = p.subtract(hand);
            sb.append(String.format(Locale.ROOT, "%.2f,%.2f,%.2f;", r.x, r.y, r.z));
        }
        entityData.set(POINTS, sb.toString());
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(POINTS, "");
    }

    /** Pontos relativos à entidade, na ordem dos saltos (o primeiro alvo primeiro). */
    public List<Vec3> points()
    {
        List<Vec3> out = new ArrayList<>();
        for (String s : entityData.get(POINTS).split(";"))
        {
            String[] c = s.split(",");
            if (c.length == 3)
                out.add(new Vec3(Double.parseDouble(c[0]), Double.parseDouble(c[1]), Double.parseDouble(c[2])));
        }
        return out;
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!level().isClientSide && tickCount > LIFE)
            discard();
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }
}

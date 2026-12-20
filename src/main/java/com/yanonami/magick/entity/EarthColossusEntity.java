package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Despertar do Colosso: o torso de um colosso de pedra com fendas de lava emerge do chão
 * {@link #BEHIND} blocos antes do ponto mirado, de frente para ele. Golpeia com o braço direito
 * ({@link #HIT_R}), com o esquerdo ({@link #HIT_L}) e esmaga com os dois juntos ({@link #HIT_BOTH}),
 * e então desmorona de volta na terra. O modelo anima com as mesmas fases.
 */
public class EarthColossusEntity extends Entity
{
    public static final int EMERGE = 24, RAISE_R = 24, HIT_R = 35, RAISE_L = 38, HIT_L = 49, RAISE_BOTH = 54, HIT_BOTH = 70,
            CRUMBLE = 80, LIFE = 106;
    public static final float BEHIND = 3.5f, SCALE = 2.4f;
    private static final float SLAM_DAMAGE = 11f, BOTH_DAMAGE = 20f;

    private @Nullable UUID ownerId;

    public EarthColossusEntity(EntityType<? extends EarthColossusEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public EarthColossusEntity(Level level, Player owner, Vec3 target)
    {
        this(ModEntities.EARTH_COLOSSUS.get(), level);
        ownerId = owner.getUUID();
        Vec3 flat = new Vec3(target.x - owner.getX(), 0, target.z - owner.getZ());
        if (flat.lengthSqr() < 1e-4)
            flat = Vec3.directionFromRotation(0, owner.getYRot());
        flat = flat.normalize();
        setPos(target.subtract(flat.scale(BEHIND)));
        setYRot((float) Math.toDegrees(Math.atan2(-flat.x, flat.z)));
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData() {}

    private Vec3 forward()
    {
        return Vec3.directionFromRotation(0, getYRot());
    }

    private Vec3 right()
    {
        Vec3 f = forward();
        return new Vec3(-f.z, 0, f.x);
    }

    private void slam(ServerLevel server, Vec3 at, float radius, float damage, double lift)
    {
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, new net.minecraft.world.phys.AABB(at, at).inflate(radius, 3, radius),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative())))
        {
            double d = e.position().distanceTo(at);
            if (d > radius + 0.5)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), damage * (float) (1 - 0.4 * d / radius));
            Vec3 push = e.position().subtract(at).multiply(1, 0, 1).normalize().scale(0.6);
            e.push(push.x, lift, push.z);
            e.hurtMarked = true;
        }
        var rock = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBBLED_DEEPSLATE.defaultBlockState());
        server.sendParticles(rock, at.x, at.y + 0.3, at.z, (int) (40 * radius), radius * 0.5, 0.3, radius * 0.5, 0.35);
        server.sendParticles(ParticleTypes.LAVA, at.x, at.y + 0.3, at.z, (int) (4 * radius), radius * 0.4, 0.2, radius * 0.4, 0.1);
        server.sendParticles(ParticleTypes.EXPLOSION, at.x, at.y + 0.4, at.z, 2, 0.5, 0.2, 0.5, 0);
        server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, true, radius + 1.5f), at.x, at.y + 0.1, at.z, 1, 0, 0, 0, 0);
        SpellFx.impact(server, SpellElement.EARTH, at.add(0, 0.4, 0), radius * 0.4f);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_EXPLODE, net.minecraft.sounds.SoundSource.PLAYERS, 1.5f, 0.6f);
        server.playSound(null, at.x, at.y, at.z, SoundEvents.ANVIL_LAND, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 0.35f);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        var rock = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBBLED_DEEPSLATE.defaultBlockState());
        if (tickCount < EMERGE && tickCount % 2 == 0)
        {
            server.sendParticles(rock, getX(), getY() + 0.3, getZ(), 25, 1.6, 0.3, 1.6, 0.25);
            if (tickCount % 6 == 0)
                playSound(SoundEvents.ANCIENT_DEBRIS_BREAK, 2f, 0.4f);
        }
        if (tickCount == EMERGE - 4)
            playSound(SoundEvents.RAVAGER_ROAR, 2.5f, 0.4f);
        Vec3 f = forward(), r = right();
        if (tickCount == HIT_R)
            slam(server, position().add(f.scale(BEHIND)).add(r.scale(1.6)), 3.2f, SLAM_DAMAGE, 0.35);
        if (tickCount == HIT_L)
            slam(server, position().add(f.scale(BEHIND)).add(r.scale(-1.6)), 3.2f, SLAM_DAMAGE, 0.35);
        if (tickCount == RAISE_BOTH + 2)
            playSound(SoundEvents.RAVAGER_ROAR, 2.5f, 0.55f);
        if (tickCount == HIT_BOTH)
            slam(server, position().add(f.scale(BEHIND + 0.5)), 6f, BOTH_DAMAGE, 0.8);
        if (tickCount > CRUMBLE && tickCount % 3 == 0)
        {
            server.sendParticles(rock, getX(), getY() + 1.5, getZ(), 30, 1.6, 1.5, 1.6, 0.15);
            if (tickCount % 9 == 0)
                playSound(SoundEvents.STONE_BREAK, 2f, 0.4f);
        }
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

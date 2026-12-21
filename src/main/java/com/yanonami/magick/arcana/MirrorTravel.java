package com.yanonami.magick.arcana;

import com.yanonami.magick.network.MirrorFxPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Atravessar o espelho: o jogador é puxado devagar para dentro da superfície (a tela clareia e
 * ondula no cliente), e do outro lado aparece no corredor do seu mundo interior. O espelho de lá
 * devolve ao lugar de onde ele veio.
 */
public final class MirrorTravel
{
    public static final int DURATION = 45;

    private static final class Trip
    {
        final Vec3 start, target;
        final float yaw;
        final boolean leaving;
        int age;

        Trip(Vec3 start, Vec3 target, float yaw, boolean leaving)
        {
            this.start = start;
            this.target = target;
            this.yaw = yaw;
            this.leaving = leaving;
        }
    }

    private static final Map<UUID, Trip> TRIPS = new HashMap<>();

    private MirrorTravel() {}

    public static boolean traveling(Player player)
    {
        return TRIPS.containsKey(player.getUUID());
    }

    /** O jogador tocou o espelho (lower = metade de baixo; facing = para onde o espelho olha). */
    public static void begin(ServerPlayer player, BlockPos lower, Direction facing)
    {
        if (traveling(player))
            return;
        ArcanaData.rollIfNeeded(player);
        boolean leaving = player.level().dimension() == InnerSeal.LEVEL;
        Vec3 surface = Vec3.atBottomCenterOf(lower).add(-facing.getStepX() * 0.3, 0, -facing.getStepZ() * 0.3);
        if (!leaving)
        {
            Vec3 front = Vec3.atBottomCenterOf(lower).add(facing.getStepX() * 1.2, 0, facing.getStepZ() * 1.2);
            ArcanaData.setReturn(player, player.level().dimension().location(), front, facing.toYRot());
        }
        TRIPS.put(player.getUUID(), new Trip(player.position(), surface, facing.getOpposite().toYRot(), leaving));
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new MirrorFxPacket(MirrorFxPacket.ENTER, DURATION));
        player.serverLevel().playSound(null, lower, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1.2f, 0.5f);
        player.serverLevel().playSound(null, lower, SoundEvents.PORTAL_TRIGGER, SoundSource.PLAYERS, 0.5f, 1.4f);
    }

    static void tick(MinecraftServer server)
    {
        if (TRIPS.isEmpty())
            return;
        for (UUID id : new ArrayList<>(TRIPS.keySet()))
        {
            Trip trip = TRIPS.get(id);
            ServerPlayer player = server.getPlayerList().getPlayer(id);
            if (player == null || !player.isAlive())
            {
                TRIPS.remove(id);
                continue;
            }
            trip.age++;
            float t = Mth.clamp(trip.age / (float) DURATION, 0f, 1f);
            float k = t * t * (3 - 2 * t);
            Vec3 pos = trip.start.lerp(trip.target, k);
            player.connection.teleport(pos.x, pos.y, pos.z, trip.yaw, Mth.lerp(k, player.getXRot(), 0f));
            player.fallDistance = 0;
            ServerLevel level = player.serverLevel();
            if (trip.age % 2 == 0)
            {
                level.sendParticles(ParticleTypes.REVERSE_PORTAL, trip.target.x, trip.target.y + 1, trip.target.z, 8, 0.25, 0.6, 0.25, 0.04);
                Arcana a = ArcanaData.get(player);
                if (a != null)
                    level.sendParticles(SpellFx.mote(a.element, 0.8f), pos.x, pos.y + 1, pos.z, 3, 0.3, 0.6, 0.3, 0.01);
            }
            if (trip.age >= DURATION)
            {
                TRIPS.remove(id);
                arrive(server, player, trip);
            }
        }
    }

    private static void arrive(MinecraftServer server, ServerPlayer player, Trip trip)
    {
        if (!trip.leaving)
        {
            ServerLevel inner = server.getLevel(InnerSeal.LEVEL);
            if (inner == null)
                return;
            InnerSeal.prepare(inner, player);
            Vec3 a = InnerSeal.arrival(ArcanaData.slot(player));
            player.teleportTo(inner, a.x, a.y, a.z, 0f, 0f);
        }
        else
        {
            CompoundTag r = ArcanaData.getReturn(player);
            ServerLevel level = null;
            if (r != null)
            {
                ResourceLocation dim = ResourceLocation.tryParse(r.getString("dim"));
                if (dim != null)
                    level = server.getLevel(ResourceKey.create(Registries.DIMENSION, dim));
            }
            if (level == null || r == null)
            {
                ServerLevel overworld = server.overworld();
                BlockPos spawn = overworld.getSharedSpawnPos();
                player.teleportTo(overworld, spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, 0f, 0f);
            }
            else
                player.teleportTo(level, r.getDouble("x"), r.getDouble("y"), r.getDouble("z"), r.getFloat("yaw"), 0f);
        }
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new MirrorFxPacket(MirrorFxPacket.ARRIVE, 30));
        player.serverLevel().playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.2f, 0.6f);
    }
}

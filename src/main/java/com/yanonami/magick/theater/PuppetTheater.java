package com.yanonami.magick.theater;

import com.yanonami.magick.Magick;
import com.yanonami.magick.registry.ModEntities;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * O Teatro de Tessaloth: uma dimensão só de palcos (magick:puppet_theater), um por jogador, a 1024 blocos um do outro.
 * O Convite leva o jogador ao seu palco, que é refeito a cada entrada (a luta sempre começa do zero). O palco é um
 * disco de madeira cercado de cortinas vermelhas, com a plateia ao norte e o fosso ao sul, de onde Tessaloth sobe.
 * Quem fica sem chefe vivo por perto volta, depois de um tempo, ao lugar de onde veio.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class PuppetTheater
{
    public static final ResourceKey<Level> LEVEL = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(Magick.MODID, "puppet_theater"));
    public static final int SPACING = 1024, Y = 64, STAGE = 16, WALL = 24, PIT_Z = 19, HEIGHT = 22;
    /** Ticks sem chefe vivo por perto antes de mandar o jogador de volta (dá tempo de pegar o espólio). */
    static final int GRACE = 600;
    private static final String TAG = "magick_theater";
    private static final Map<UUID, Integer> idle = new HashMap<>();

    private PuppetTheater() {}

    public static BlockPos origin(int slot)
    {
        return new BlockPos(slot * SPACING, Y, 0);
    }

    /** Onde Tessaloth fica: no fundo do fosso, de frente para o palco (para o norte). */
    public static Vec3 pit(BlockPos o)
    {
        return new Vec3(o.getX() + 0.5, o.getY() - 3, o.getZ() + PIT_Z + 2.5);
    }

    /** O jogador usou o Convite: guarda a volta, refaz o palco, leva-o para a plateia e começa o espetáculo. */
    public static void enter(ServerPlayer player)
    {
        enter(player, player.position());
    }

    /** Como acima, mas a volta é "back" (a mão do Convite já afundou o jogador quando isto é chamado). */
    public static void enter(ServerPlayer player, Vec3 back)
    {
        MinecraftServer server = player.getServer();
        ServerLevel theater = server == null ? null : server.getLevel(LEVEL);
        if (theater == null)
            return;
        CompoundTag data = player.getPersistentData().getCompound(TAG);
        if (!data.contains("slot"))
            data.putInt("slot", Slots.get(server.overworld()).take());
        data.putString("dim", player.level().dimension().location().toString());
        data.putDouble("x", back.x);
        data.putDouble("y", back.y);
        data.putDouble("z", back.z);
        data.putFloat("yaw", player.getYRot());
        player.getPersistentData().put(TAG, data);
        BlockPos o = origin(data.getInt("slot"));
        theater.getChunkSource().addRegionTicket(net.minecraft.server.level.TicketType.PORTAL, new net.minecraft.world.level.ChunkPos(o), 3, o);
        for (Entity e : theater.getEntitiesOfClass(Entity.class, new AABB(o).inflate(WALL + 8, 40, WALL + 8), e -> !(e instanceof Player)))
            e.discard();
        build(theater, o);
        idle.remove(player.getUUID());
        // Chega no corredor atrás da plateia, olhando para as cortinas fechadas.
        player.teleportTo(theater, o.getX() + 0.5, o.getY() + 1, o.getZ() - 21.5, 0f, 0f);
        TessalothEntity boss = ModEntities.TESSALOTH.get().create(theater);
        if (boss != null)
            boss.rise(theater, pit(o), o);
        theater.playSound(null, o, SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.HOSTILE, 3f, 0.5f);
    }

    /** Devolve o jogador ao lugar de onde ele veio (ou ao ponto de nascimento, se o mundo de lá sumiu). */
    public static void leave(ServerPlayer player)
    {
        MinecraftServer server = player.getServer();
        if (server == null)
            return;
        CompoundTag r = player.getPersistentData().getCompound(TAG);
        ResourceLocation dim = ResourceLocation.tryParse(r.getString("dim"));
        ServerLevel level = dim == null ? null : server.getLevel(ResourceKey.create(Registries.DIMENSION, dim));
        if (level == null || level.dimension() == LEVEL || !r.contains("x"))
        {
            ServerLevel overworld = server.overworld();
            BlockPos spawn = overworld.getSharedSpawnPos();
            player.teleportTo(overworld, spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, 0f, 0f);
        }
        else
        {
            // Se a volta ficou dentro de blocos (salva por uma versão antiga, ou o terreno mudou), sobe até a superfície.
            double x = r.getDouble("x"), y = r.getDouble("y"), z = r.getDouble("z");
            BlockPos feet = BlockPos.containing(x, y, z);
            if (!level.getBlockState(feet).getCollisionShape(level, feet).isEmpty() || !level.getBlockState(feet.above()).getCollisionShape(level, feet.above()).isEmpty())
                y = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, feet.getX(), feet.getZ());
            player.teleportTo(level, x, y, z, r.getFloat("yaw"), 0f);
        }
        player.fallDistance = 0;
        player.serverLevel().sendParticles(ParticleTypes.REVERSE_PORTAL, player.getX(), player.getY() + 1, player.getZ(), 40, 0.4, 0.8, 0.4, 0.05);
        player.serverLevel().playSound(null, player.blockPosition(), SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 1f, 0.6f);
    }

    /** Quem está no teatro sem uma Pompom viva (ou um Tessaloth subindo) por perto volta depois de GRACE ticks. */
    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END || event.getServer().getTickCount() % 20 != 0)
            return;
        ServerLevel theater = event.getServer().getLevel(LEVEL);
        if (theater == null)
            return;
        // Cópia: mandar alguém de volta tira o jogador da lista do teatro.
        for (ServerPlayer player : new java.util.ArrayList<>(theater.players()))
        {
            boolean show = !theater.getEntitiesOfClass(PompomEntity.class, player.getBoundingBox().inflate(64), PompomEntity::isAlive).isEmpty()
                    || !theater.getEntitiesOfClass(TessalothEntity.class, player.getBoundingBox().inflate(64), t -> t.isAlive() && t.stage() != TessalothEntity.FALL).isEmpty();
            int t = show ? 0 : idle.getOrDefault(player.getUUID(), 0) + 20;
            idle.put(player.getUUID(), t);
            if (t == GRACE - 200)
                player.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.magick.theater_closing"), true);
            if (t >= GRACE && !player.isSpectator())
            {
                idle.remove(player.getUUID());
                leave(player);
            }
        }
    }

    /** O palco não se quebra (fora do criativo). */
    /** Quem morre na luta perde o espetáculo: a Pompom, Tessaloth e o que estiver em cena somem sem serem derrotados (sem drops, a barra some). */
    @SubscribeEvent
    public static void onDeath(net.minecraftforge.event.entity.living.LivingDeathEvent event)
    {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().dimension() != LEVEL)
            return;
        AABB near = player.getBoundingBox().inflate(WALL + 16, 48, WALL + 16);
        for (Entity e : player.serverLevel().getEntitiesOfClass(Entity.class, near, e -> e instanceof PompomEntity || e instanceof TessalothEntity || e instanceof TheaterPropEntity))
            e.discard();
        idle.remove(player.getUUID());
    }

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event)
    {
        if (event.getLevel() instanceof Level level && level.dimension() == LEVEL && !event.getPlayer().isCreative())
            event.setCanceled(true);
    }

    // ---------- construção ----------

    private static void put(ServerLevel l, BlockPos o, int x, int y, int z, BlockState s)
    {
        l.setBlock(o.offset(x, y, z), s, Block.UPDATE_CLIENTS);
    }

    static void build(ServerLevel l, BlockPos o)
    {
        BlockState air = Blocks.AIR.defaultBlockState(), curtain = Blocks.RED_WOOL.defaultBlockState(), dark = Blocks.BLACK_CONCRETE.defaultBlockState(),
                plank = Blocks.DARK_OAK_PLANKS.defaultBlockState(), rim = Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(),
                gold = Blocks.GOLD_BLOCK.defaultBlockState(), light = Blocks.SHROOMLIGHT.defaultBlockState();
        for (int x = -WALL - 1; x <= WALL + 1; x++)
            for (int z = -WALL - 1; z <= WALL + 1; z++)
            {
                double d = Math.sqrt(x * x + z * z);
                if (d > WALL + 1.5)
                    continue;
                for (int y = -6; y <= HEIGHT + 2; y++)
                    put(l, o, x, y, z, air);
                boolean pit = z >= PIT_Z - 3 && Math.abs(x) <= 6 && d < WALL;
                if (d >= WALL)
                {
                    // Cortinas em volta, com dobras (lã vermelha e escura alternadas) e uma faixa de ouro no alto.
                    BlockState fold = Math.floorMod((int) Math.round(Math.atan2(z, x) * 30), 3) == 0 ? Blocks.BROWN_WOOL.defaultBlockState() : curtain;
                    for (int y = -6; y <= HEIGHT; y++)
                        put(l, o, x, y, z, y == HEIGHT - 2 ? gold : fold);
                    continue;
                }
                put(l, o, x, -6, z, dark);
                if (pit)
                {
                    put(l, o, x, -4, z, Blocks.SOUL_SOIL.defaultBlockState());
                    continue;
                }
                for (int y = -5; y < 0; y++)
                    put(l, o, x, y, z, dark);
                put(l, o, x, 0, z, d < STAGE ? (Math.floorMod(x, 4) == 0 ? Blocks.SPRUCE_PLANKS.defaultBlockState() : plank)
                        : d < STAGE + 1 ? rim : dark);
                // Luzes da ribalta embutidas na borda do palco.
                if (d >= STAGE && d < STAGE + 1 && Math.floorMod(x + z, 5) == 0)
                    put(l, o, x, 0, z, light);
            }
        // A beira do fosso: um degrau de ouro para ninguém cair sem querer e escada para sair.
        for (int x = -6; x <= 6; x++)
            put(l, o, x, 0, PIT_Z - 4, gold);
        for (int k = 0; k < 4; k++)
            put(l, o, -6, -3 + k, PIT_Z - k, Blocks.DARK_OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, Direction.NORTH));
        // A plateia: três fileiras de bancos em degraus ao norte, com o encosto atrás (o assento olha para o palco).
        for (int row = 0; row < 3; row++)
            for (int x = -10; x <= 10; x++)
                if (Math.abs(x) > 1)
                {
                    for (int y = 1; y <= row; y++)
                        put(l, o, x, y, -STAGE - 2 - row, plank);
                    put(l, o, x, 1 + row, -STAGE - 2 - row, Blocks.DARK_OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, Direction.NORTH));
                }
        // Arco do proscênio atrás do fosso, com lanternas.
        for (int y = 0; y <= HEIGHT - 4; y++)
            for (int s : new int[] {-9, 9})
                put(l, o, s, y, PIT_Z + 1, y % 4 == 0 ? gold : rim);
        for (int x = -9; x <= 9; x++)
            put(l, o, x, HEIGHT - 4, PIT_Z + 1, x % 3 == 0 ? gold : rim);
        for (int s : new int[] {-8, 8})
            put(l, o, s, HEIGHT - 5, PIT_Z + 1, Blocks.SOUL_LANTERN.defaultBlockState().setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true));
        for (int i = 0; i < 12; i++)
        {
            double a = Math.PI * 2 * i / 12;
            put(l, o, (int) Math.round(Math.cos(a) * (WALL - 1)), HEIGHT - 6, (int) Math.round(Math.sin(a) * (WALL - 1)), light);
        }
    }

    /** Contador dos palcos já entregues (guardado no mundo principal). */
    static class Slots extends SavedData
    {
        private int next;

        static Slots get(ServerLevel overworld)
        {
            return overworld.getDataStorage().computeIfAbsent(Slots::load, Slots::new, "magick_puppet_theater");
        }

        static Slots load(CompoundTag tag)
        {
            Slots s = new Slots();
            s.next = tag.getInt("next");
            return s;
        }

        int take()
        {
            setDirty();
            return next++;
        }

        @Override
        public CompoundTag save(CompoundTag tag)
        {
            tag.putInt("next", next);
            return tag;
        }
    }
}

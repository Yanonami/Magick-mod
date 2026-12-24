package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.domain.DomainEntity;
import com.yanonami.magick.entity.WizardEntity;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Só para divulgação: com -Dmagick.showcase=true (./gradlew runClient -Pshowcase), monta cada cena no mundo aberto,
 * posiciona a câmera, tira a foto (run/screenshots/&lt;nome&gt;.png) e fecha o jogo no fim. Desligado no jogo normal.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class Showcase
{
    private static final boolean ON = Boolean.getBoolean("magick.showcase");

    private record Shot(String name, int ticks, Consumer<ServerPlayer> setup, Supplier<Screen> screen) {}

    private static final List<Shot> SHOTS = new ArrayList<>();
    private static int index = -1, timer, oldFov;
    private static double oldGamma;
    private static volatile boolean ready;
    private static BlockPos studio;

    private Showcase() {}

    @SubscribeEvent
    public static void onTick(TickEvent.ClientTickEvent event)
    {
        if (!ON || event.phase != TickEvent.Phase.END)
            return;
        Minecraft mc = Minecraft.getInstance();
        MinecraftServer server = mc.getSingleplayerServer();
        if (mc.player == null || server == null)
            return;
        if (index < 0)
        {
            if (++timer < 100)
                return;
            plan();
            oldFov = mc.options.fov().get();
            oldGamma = mc.options.gamma().get();
            mc.options.fov().set(50);
            mc.options.gamma().set(1.0);
            index = 0;
            begin(mc, server);
            return;
        }
        if (!ready || --timer > 0)
            return;
        Screenshot.grab(mc.gameDirectory, SHOTS.get(index).name() + ".png", mc.getMainRenderTarget(), m -> {});
        if (++index >= SHOTS.size())
        {
            mc.options.fov().set(oldFov);
            mc.options.gamma().set(oldGamma);
            mc.options.save();
            mc.stop();
            return;
        }
        begin(mc, server);
    }

    /** As criaturas da sombra pegam fogo de dia; apaga depois dos ticks delas, antes do próximo envio ao cliente. */
    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event)
    {
        if (!ON || event.phase != TickEvent.Phase.END || event.level.isClientSide || studio == null)
            return;
        for (Entity e : event.level.getEntities((Entity) null, new AABB(studio).inflate(70), Entity::isOnFire))
            e.clearFire();
        // Flores e mudas que saltam quando o terreno é aplainado ficariam no chão da foto.
        for (Entity e : event.level.getEntities((Entity) null, new AABB(studio).inflate(70), e -> e instanceof net.minecraft.world.entity.item.ItemEntity))
            e.discard();
    }

    private static void begin(Minecraft mc, MinecraftServer server)
    {
        Shot s = SHOTS.get(index);
        mc.options.hideGui = true;
        mc.setScreen(null);
        ready = false;
        server.execute(() -> {
            s.setup().accept(server.getPlayerList().getPlayers().get(0));
            ready = true;
        });
        timer = s.ticks();
        if (s.screen() != null)
            mc.execute(() -> mc.setScreen(s.screen().get()));
    }

    // ---------------------------------------------------------------- cenas

    private static void plan()
    {
        String[][] groups = {
                {"soup_golem", "pan_spider", "furnace_knight", "frog_wanderer", "canine_sister", "wandering_lantern", "apple_jester", "frost_cat", "thunder_bard"},
                {"shadow_maw", "shadow_alpha", "ink_knight", "carnivorous_dryad", "grove_knight", "tome_golem", "blade_penitent", "stilt_reaper", "moss_colossus"},
                {"geode_tortoise", "mole_sapper", "spark_ferret", "storm_jelly", "rime_wraith", "glacier_ram", "reef_crab", "orbit_moth", "spore_shambler", "sun_stag", "kite_serpent"},
                {"ember_salamander", "abyss_angler", "boulder_armadillo", "thunder_crow", "frost_beetle", "void_snail", "grave_vulture", "moss_boar", "glass_sentinel", "sky_ray"}};
        String[] patrons = {"fire_patron", "water_patron", "earth_patron", "lightning_patron", "ice_patron", "gravity_patron", "death_patron", "nature_patron", "light_patron", "air_patron"};

        SHOTS.add(new Shot("00_preparo", 60, p -> {
            cmd(p, "gamemode spectator " + p.getGameProfile().getName());
            cmd(p, "gamerule doDaylightCycle false");
            cmd(p, "gamerule doWeatherCycle false");
            cmd(p, "gamerule doMobSpawning false");
            cmd(p, "weather clear");
            studio = studio(p);
        }, null));

        structure("01_capa_escola_de_magia", "mage_school", 12200, 17, 25, 0);
        structure("02_escola_de_magia", "mage_school", 3000, 17, 25, 1);
        structure("03_vila_dos_magos", "wizard_village", 2000, 26, 14, 2);
        structure("04_ossada_de_dragao", "dragon_bones", 4000, 22, 13, 3);
        structure("05_capela", "chapel", 11500, 10, 19, 4);
        structure("06_cabana_da_bruxa", "witch_hut", 2500, 7, 14, 5);
        structure("07_santuario", "shrine", 5000, 6, 11, 6);
        structure("08_ruina_de_ritual", "ritual_ruin", 13000, 8, 8, 7);

        studioShot("10_patronos", 6000, p -> lineup(p, mobs(p, patrons), 1.5));
        studioShot("11_magos", 6000, p -> {
            List<Entity> list = new ArrayList<>();
            for (SpellElement el : SpellElement.values())
            {
                WizardEntity w = ModEntities.WIZARD.get().create(p.serverLevel());
                if (w != null)
                {
                    w.setElement(el);
                    list.add(w);
                }
            }
            lineup(p, list, 1.0);
        });
        for (int i = 0; i < groups.length; i++)
        {
            String[] g = groups[i];
            studioShot("1" + (2 + i) + "_criaturas_" + (i + 1), 6000, p -> lineup(p, mobs(p, g), 1.2));
        }
        studioShot("16_armaduras", 6000, p -> {
            List<Entity> list = new ArrayList<>();
            for (String set : new String[] {"ember_fiend", "tidecrest", "rockbone", "storm_wanderer", "frostfur", "void_knight", "blood_wraith", "thornwarden", "sun_paladin", "raven_mantle"})
                list.add(stand(p, set + "_helmet", set + "_chestplate", set + "_leggings", set + "_boots"));
            lineup(p, list, 1.1);
        });
        studioShot("17_armas", 6000, p -> {
            String[] w = {"cinder_pike", "star_shatterer", "kraken_trident", "tide_crescent", "beastfang", "twin_fangs", "twin_volts", "storm_stinger",
                    "glacier_greatsword", "frozen_brambles", "void_glaive", "rift_prism", "grave_scythe", "halo_lance", "thorn_sabre", "umbra_rose",
                    "rune_rifle", "prism_axe", "folio_axe", "wind_harp", "azure_bow", "spine_lash"};
            List<Entity> list = new ArrayList<>();
            for (String id : w)
            {
                ArmorStand s = hands(p, id);
                s.setInvisible(true);
                s.setRightArmPose(new net.minecraft.core.Rotations(-90, 0, 0));   // braço para a frente: a arma fica de pé
                list.add(s);
            }
            lineup(p, list, 0.45);
        });
        studioShot("18_reliquias", 6000, p -> {
            List<Entity> list = new ArrayList<>();
            for (String r : new String[] {"void_mask", "velmorath_mask", "crimson_vestige", "crystal_wings", "ember_wings", "storm_wings", "titan_gauntlets", "frost_gauntlets", "shadow_cape", "gale_cape"})
                list.add(stand(p, r));
            lineup(p, list, 1.1);
        });
        studioShot("19_pompom", 6000, p -> lineup(p, mobs(p, "pompom"), 4));
        SHOTS.add(new Shot("20_velmorath", 200, p -> {
            clear(p);
            cmd(p, "time set 14000");
            Entity v = spawn(p, "velmorath", studio.getX() + 0.5, studio.getY(), studio.getZ() + 0.5, 180, false);
            camera(p, studio.getX() + 0.5, studio.getY() + 3, studio.getZ() - 8, studio.getX() + 0.5, studio.getY() + 3, studio.getZ() + 0.5);
        }, null));
        int n = 0;
        for (SpellElement el : new SpellElement[] {SpellElement.FIRE, SpellElement.ICE, SpellElement.LIGHT, SpellElement.GRAVITY})
            domain("2" + (1 + n++) + "_dominio_" + el.id(), el);
        SHOTS.add(new Shot("30_compendio", 40, p -> { clear(p); cmd(p, "time set 6000"); }, GuideScreen::new));
        SHOTS.add(new Shot("31_arvore_de_habilidades", 40, p -> {}, SkillTreeScreen::new));
    }

    /** Põe a estrutura num lugar plano longe do estúdio e mira a câmera na frente dela (frente = -Z). */
    private static void structure(String name, String id, int time, int radius, int height, int slot)
    {
        SHOTS.add(new Shot(name, 220, p -> {
            ServerLevel level = p.serverLevel();
            cmd(p, "time set " + time);
            BlockPos base = plains(level, studio.offset(500 * (slot + 1), 0, (slot % 2) * 500));
            // Constrói a peça direto (o /place refaz a checagem de terreno plano do mundo original e recusa quase tudo).
            int x = (base.getX() & ~15) + 8, z = (base.getZ() & ~15) + 8, y = ground(level, x, z) - 1;
            boolean drape = id.equals("ritual_ruin");
            if (!drape)
                flatten(level, x, z, (int) (radius * 1.6) + 14, y + 1);   // cobre também o lugar da câmera (sem árvore na frente)
            BlockPos origin = new BlockPos(x, y, z);
            new com.yanonami.magick.world.MagickPiece(com.yanonami.magick.world.Blueprint.byId(id), origin, x * 31L + z).postProcess(level, level.structureManager(),
                    level.getChunkSource().getGenerator(), level.random,
                    new net.minecraft.world.level.levelgen.structure.BoundingBox(x - radius - 10, y - 24, z - radius - 10, x + radius + 10, y + height + 12, z + radius + 10),
                    new net.minecraft.world.level.ChunkPos(origin), origin);
            double cx = x + radius * 0.7 + 3, cz = z - radius * 1.45 - 10, cy = y + height * 0.45 + 5;
            cy = Math.max(cy, ground(level, (int) cx, (int) cz) + 2);
            camera(p, cx, cy, cz, x, y + height * 0.25, z);
        }, null));
    }

    private static void studioShot(String name, int time, Consumer<ServerPlayer> build)
    {
        SHOTS.add(new Shot(name, 80, p -> {
            clear(p);
            cmd(p, "time set " + time);
            build.accept(p);
        }, null));
    }

    private static void domain(String name, SpellElement el)
    {
        SHOTS.add(new Shot(name, 110, p -> {
            clear(p);
            cmd(p, "time set 6000");
            List<Entity> foes = mobs(p, "shadow_maw", "ink_knight", "stilt_reaper", "shadow_maw", "blade_penitent");
            for (int i = 0; i < foes.size(); i++)
            {
                double a = i * Math.PI * 2 / foes.size();
                Entity e = foes.get(i);
                e.moveTo(studio.getX() + 0.5 + Math.cos(a) * 5, studio.getY(), studio.getZ() + 3 + Math.sin(a) * 5, 180, 0);
                p.serverLevel().addFreshEntity(e);
            }
            DomainEntity d = ModEntities.DOMAIN.get().create(p.serverLevel());
            if (d != null)
            {
                d.setup(p, el);
                d.moveTo(studio.getX() + 0.5, studio.getY(), studio.getZ() + 0.5);
                p.serverLevel().addFreshEntity(d);
            }
            camera(p, studio.getX() + 0.5, studio.getY() + 4, studio.getZ() - 7, studio.getX() + 0.5, studio.getY() + 2, studio.getZ() + 3);
        }, null));
    }

    // ---------------------------------------------------------------- ajudantes (thread do servidor)

    private static int cmd(ServerPlayer p, String command)
    {
        MinecraftServer server = p.getServer();
        return server.getCommands().performPrefixedCommand(server.createCommandSourceStack().withSuppressedOutput(), command);
    }

    private static int ground(ServerLevel level, int x, int z)
    {
        level.getChunk(x >> 4, z >> 4);
        return level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
    }

    private static BlockPos plains(ServerLevel level, BlockPos from)
    {
        var found = level.findClosestBiome3d(h -> h.is(Biomes.PLAINS) || h.is(Biomes.SUNFLOWER_PLAINS), from, 2400, 32, 64);
        return found == null ? from : found.getFirst();
    }

    /** Um palco liso de grama no meio de uma planície, com flores no fundo. */
    private static BlockPos studio(ServerPlayer p)
    {
        ServerLevel level = p.serverLevel();
        BlockPos at = plains(level, p.blockPosition());
        int y = ground(level, at.getX(), at.getZ());
        for (int x = -45; x <= 45; x++)
            for (int z = -30; z <= 45; z++)
            {
                ground(level, at.getX() + x, at.getZ() + z);
                for (int dy = -4; dy <= 30; dy++)
                {
                    BlockPos b = at.offset(x, 0, z).atY(y + dy);
                    Block block = dy < -1 ? Blocks.DIRT : dy == -1 ? Blocks.GRASS_BLOCK : Blocks.AIR;
                    if (dy == 0 && z > 6 && (((x * 73856093) ^ (z * 19349663)) >>> 4 & 15) == 0)
                        block = ((x + z) & 3) == 0 ? Blocks.POPPY : ((x + z) & 3) == 1 ? Blocks.CORNFLOWER : Blocks.GRASS;
                    level.setBlock(b, block.defaultBlockState(), 2);
                }
            }
        return new BlockPos(at.getX(), y, at.getZ());
    }

    private static void clear(ServerPlayer p)
    {
        AABB box = new AABB(studio).inflate(70);
        for (Entity e : p.serverLevel().getEntities((Entity) null, box, e -> !(e instanceof Player)))
            e.discard();
    }

    private static void camera(ServerPlayer p, double x, double y, double z, double tx, double ty, double tz)
    {
        double dx = tx - x, dy = ty - y, dz = tz - z;
        float yaw = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90f;
        float pitch = (float) -(Mth.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * Mth.RAD_TO_DEG);
        p.teleportTo(p.serverLevel(), x, y, z, yaw, pitch);
    }

    private static List<Entity> mobs(ServerPlayer p, String... ids)
    {
        List<Entity> list = new ArrayList<>();
        for (String id : ids)
        {
            Entity e = EntityType.byString(Magick.MODID + ":" + id).map(t -> t.create(p.serverLevel())).orElse(null);
            if (e != null)
                list.add(e);
        }
        return list;
    }

    private static Entity spawn(ServerPlayer p, String id, double x, double y, double z, float yaw, boolean still)
    {
        Entity e = mobs(p, id).get(0);
        e.moveTo(x, y, z, yaw, 0);
        if (still && e instanceof Mob m)
            m.setNoAi(true);
        p.serverLevel().addFreshEntity(e);
        return e;
    }

    /** Enfileira as entidades no palco, de frente para a câmera, e afasta a câmera até caber todo mundo. */
    private static void lineup(ServerPlayer p, List<Entity> list, double gap)
    {
        double width = 0, tall = 0;
        for (Entity e : list)
        {
            width += e.getBbWidth() + gap;
            tall = Math.max(tall, e.getBbHeight());
        }
        double x = studio.getX() + 0.5 - width / 2;
        for (Entity e : list)
        {
            double w = e.getBbWidth() + gap;
            e.moveTo(x + w / 2, studio.getY(), studio.getZ() + 0.5, 180, 0);
            e.setYHeadRot(180);
            e.setYBodyRot(180);
            e.setInvulnerable(true);
            e.setSilent(true);
            if (e instanceof Mob m)
            {
                m.setNoAi(true);
                m.setPersistenceRequired();
            }
            p.serverLevel().addFreshEntity(e);
            x += w;
        }
        double back = Math.max(width * 0.6 + 1.5, tall * 2.2 + 3);
        double eye = studio.getY() + Math.min(tall * 0.6 + 0.6, 6);
        camera(p, studio.getX() + 0.5, eye + back * 0.12, studio.getZ() + 0.5 - back, studio.getX() + 0.5, eye - 0.4, studio.getZ() + 0.5);
    }

    private static ArmorStand stand(ServerPlayer p, String... items)
    {
        ArmorStand s = new ArmorStand(EntityType.ARMOR_STAND, p.serverLevel());
        s.setNoBasePlate(true);
        for (String id : items)
        {
            ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.get(new ResourceLocation(Magick.MODID, id)));
            s.setItemSlot(Mob.getEquipmentSlotForItem(stack), stack);
        }
        return s;
    }

    private static ArmorStand hands(ServerPlayer p, String main)
    {
        ArmorStand s = stand(p);
        s.setShowArms(true);
        s.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new ItemStack(BuiltInRegistries.ITEM.get(new ResourceLocation(Magick.MODID, main))));
        return s;
    }

    /** Aplaina um quadrado de grama (para a estrutura caber quando o terreno em volta é torto demais). */
    private static void flatten(ServerLevel level, int cx, int cz, int r, int y)
    {
        for (int x = -r; x <= r; x++)
            for (int z = -r; z <= r; z++)
            {
                ground(level, cx + x, cz + z);
                for (int dy = -4; dy <= 32; dy++)
                    level.setBlock(new BlockPos(cx + x, y + dy, cz + z),
                            (dy < -1 ? Blocks.DIRT : dy == -1 ? Blocks.GRASS_BLOCK : Blocks.AIR).defaultBlockState(), 2);
            }
    }
}

package com.yanonami.magick.patron;

import com.mojang.datafixers.util.Pair;
import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

/**
 * Acha patronos selvagens para a Bússola de Patronos e o Eco dos Patronos: o patrono carregado mais perto (até 2000
 * blocos) ou, se não houver, a região mais perto onde ele nasce. A bússola também desperta um patrono quando o
 * jogador já está na região dele e não há nenhum por perto.
 */
public final class PatronLocator
{
    private PatronLocator() {}

    public static final int SEARCH = 2000, REGION_RADIUS = 2400, AWAKEN_FREE = 160;

    /** O que foi achado: um patrono (entity) ou só a região (biome). */
    public record Target(Vec3 at, SpellElement element, @Nullable PatronEntity entity, @Nullable Holder<Biome> biome) {}

    /** O patrono selvagem carregado mais perto (do elemento, ou de qualquer um se "element" for null). */
    public static @Nullable PatronEntity nearest(ServerPlayer player, @Nullable SpellElement element, double range)
    {
        PatronEntity best = null;
        for (PatronEntity p : player.serverLevel().getEntities(EntityTypeTest.forClass(PatronEntity.class),
                p -> p.isAlive() && !p.isBonded() && (element == null || p.element() == element)))
            if (p.distanceTo(player) < range && (best == null || p.distanceToSqr(player) < best.distanceToSqr(player)))
                best = p;
        return best;
    }

    /** Se o bioma tem algum patrono (do elemento, ou qualquer um) na lista de nascimento. */
    public static boolean spawns(Holder<Biome> biome, @Nullable SpellElement element)
    {
        for (MobCategory c : MobCategory.values())
            for (var data : biome.value().getMobSettings().getMobs(c).unwrap())
                if (element == null ? isPatron(data.type) : data.type == Patrons.type(element))
                    return true;
        return false;
    }

    private static boolean isPatron(EntityType<?> type)
    {
        for (SpellElement e : SpellElement.values())
            if (Patrons.type(e) == type)
                return true;
        return false;
    }

    private static @Nullable SpellElement elementOf(Holder<Biome> biome)
    {
        for (SpellElement e : SpellElement.values())
            if (Patrons.type(e) != null && spawns(biome, e))
                return e;
        return null;
    }

    /** O patrono carregado mais perto ou, se não houver, a região dele mais perto (nesta dimensão). */
    public static @Nullable Target find(ServerPlayer player, @Nullable SpellElement element)
    {
        PatronEntity p = nearest(player, element, SEARCH);
        if (p != null)
            return new Target(p.position(), p.element(), p, null);
        Predicate<Holder<Biome>> match = b -> spawns(b, element);
        Pair<BlockPos, Holder<Biome>> found = player.serverLevel().findClosestBiome3d(match, player.blockPosition(), REGION_RADIUS, 32, 64);
        if (found == null)
            found = player.serverLevel().findClosestBiome3d(match, player.blockPosition(), FAR_RADIUS, 96, 64);
        if (found == null)
            return null;
        SpellElement el = element != null ? element : elementOf(found.getSecond());
        return el == null ? null : new Target(Vec3.atCenterOf(found.getFirst()), el, null, found.getSecond());
    }

    /** Busca mais longa (mais espaçada) quando a primeira não acha a região. */
    public static final int FAR_RADIUS = 6000;

    /**
     * Acha e mostra; se não houver nada nesta dimensão, diz em que dimensão o patrono vive (assim sempre há uma resposta).
     */
    public static void report(ServerPlayer player, @Nullable SpellElement element)
    {
        Target t = find(player, element);
        if (t != null)
        {
            show(player, t);
            return;
        }
        Component who = element == null ? Component.translatable("message.magick.locate.any")
                : Component.translatable("entity.magick." + element.id() + "_patron");
        Component where = homeDimension(player.serverLevel(), element);
        player.displayClientMessage(where == null
                ? Component.translatable("message.magick.locate.none", who).withStyle(ChatFormatting.GRAY)
                : Component.translatable("message.magick.locate.elsewhere", who, where).withStyle(ChatFormatting.YELLOW), true);
    }

    /** Em que dimensão (Mundo Normal, Nether ou Fim) há algum bioma onde o patrono nasce, sem ser a atual. */
    public static @Nullable Component homeDimension(ServerLevel level, @Nullable SpellElement element)
    {
        var biomes = level.registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.BIOME);
        String[][] dims = {{"overworld", "minecraft:is_overworld"}, {"nether", "minecraft:is_nether"}, {"end", "minecraft:is_end"}};
        String here = level.dimension() == net.minecraft.world.level.Level.NETHER ? "nether" : level.dimension() == net.minecraft.world.level.Level.END ? "end" : "overworld";
        for (String[] d : dims)
        {
            if (d[0].equals(here))
                continue;
            var tag = net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BIOME, new net.minecraft.resources.ResourceLocation(d[1]));
            for (Holder<Biome> b : biomes.getTagOrEmpty(tag))
                if (spawns(b, element))
                    return Component.translatable("message.magick.locate.dim." + d[0]);
        }
        return null;
    }

    /** Mostra o achado: mensagem (nome, distância e direção), um rastro de luz para lá e o patrono brilhando. */
    public static void show(ServerPlayer player, Target t)
    {
        ServerLevel level = player.serverLevel();
        Vec3 eye = player.getEyePosition(), to = t.at().subtract(player.position());
        int dist = (int) Math.round(to.horizontalDistance());
        Component dir = Component.translatable("gui.magick.dir." + direction(to));
        Component name = Component.translatable("entity.magick." + t.element().id() + "_patron");
        if (t.entity() != null)
        {
            t.entity().addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0, false, false));
            player.displayClientMessage(Component.translatable("message.magick.locate.patron", name, dist, dir)
                    .withStyle(ChatFormatting.GOLD), true);
        }
        else
        {
            Component biome = Component.translatable(t.biome().unwrapKey().map(k -> "biome." + k.location().toLanguageKey()).orElse("biome.minecraft.plains"));
            player.displayClientMessage(Component.translatable(dist < 64 ? "message.magick.locate.here" : "message.magick.locate.region", name, biome, dist, dir)
                    .withStyle(ChatFormatting.YELLOW), true);
        }
        Vec3 flat = to.multiply(1, 0, 1);
        Vec3 step = flat.lengthSqr() < 0.01 ? Vec3.ZERO : flat.normalize();
        for (int i = 2; i < 24; i++)
        {
            Vec3 p = eye.add(step.scale(i * 0.8)).add(0, -0.4 + Math.sin(i * 0.6) * 0.15, 0);
            level.sendParticles(player, SpellFx.mote(t.element(), 1.1f), true, p.x, p.y, p.z, 2, 0.05, 0.05, 0.05, 0.01);
        }
        level.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1f, 1.4f);
    }

    /** Uma das oito direções (n, ne, e, se, s, sw, w, nw); norte é -Z. */
    public static String direction(Vec3 to)
    {
        double a = Math.toDegrees(Math.atan2(to.x, -to.z));
        int i = Math.floorMod((int) Math.round(a / 45), 8);
        return new String[] {"n", "ne", "e", "se", "s", "sw", "w", "nw"}[i];
    }

    /**
     * Desperta um patrono do elemento perto do jogador, se ele estiver na região dele e não houver nenhum selvagem num
     * raio de {@link #AWAKEN_FREE} blocos. Devolve o patrono, ou null.
     */
    public static @Nullable PatronEntity awaken(ServerPlayer player, SpellElement element)
    {
        ServerLevel level = player.serverLevel();
        EntityType<? extends PatronEntity> type = Patrons.type(element);
        if (type == null || !spawns(level.getBiome(player.blockPosition()), element) || nearest(player, null, AWAKEN_FREE) != null)
            return null;
        for (int attempt = 0; attempt < 24; attempt++)
        {
            double a = player.getRandom().nextDouble() * Mth.TWO_PI, r = 24 + player.getRandom().nextDouble() * 16;
            int x = Mth.floor(player.getX() + Math.cos(a) * r), z = Mth.floor(player.getZ() + Math.sin(a) * r);
            int y = level.getHeight(element == SpellElement.WATER ? Heightmap.Types.OCEAN_FLOOR : Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            BlockPos pos = new BlockPos(x, y, z);
            if (!level.getWorldBorder().isWithinBounds(pos) || !spawns(level.getBiome(pos), element))
                continue;
            if (element == SpellElement.WATER ? !level.getFluidState(pos).is(net.minecraft.tags.FluidTags.WATER)
                    : !level.getFluidState(pos).isEmpty() || !level.getBlockState(pos.below()).isSolid())
                continue;
            PatronEntity p = type.create(level);
            if (p == null)
                return null;
            p.moveTo(x + 0.5, y, z + 0.5, player.getRandom().nextFloat() * 360, 0);
            if (!level.noCollision(p))
                continue;
            p.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
            level.addFreshEntity(p);
            return p;
        }
        return null;
    }
}

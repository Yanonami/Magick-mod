package com.yanonami.magick.boss;

import com.yanonami.magick.Magick;
import com.yanonami.magick.block.SoulBrazierBlock;
import com.yanonami.magick.patron.SacrificeRitual;
import com.yanonami.magick.registry.ModBlocks;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.weapon.WeaponGameTests;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** O ritual de Velmorath e as regras da luta. */
@GameTestHolder(Magick.MODID)
@PrefixGameTestTemplate(false)
public final class VelmorathGameTests
{
    private VelmorathGameTests() {}

    /** Incompleto não gasta o ovo; completo gasta um, abre a fenda e o chefe nasce dela. */
    @GameTest(template = "test_floor", batch = "velmorath_ritual", timeoutTicks = 300)
    public static void ritual(GameTestHelper helper)
    {
        ServerPlayer player = WeaponGameTests.caster(helper);
        BlockPos altar = new BlockPos(5, 2, 5), at = helper.absolutePos(altar);
        ItemStack eggs = new ItemStack(Items.DRAGON_EGG, 2);
        // A fenda do teste anterior ainda pode estar se fechando.
        helper.getLevel().getEntities(ModEntities.VELMORATH_OMEN.get(), new AABB(at).inflate(200), e -> true).forEach(net.minecraft.world.entity.Entity::discard);
        build(helper, altar);
        helper.setBlock(altar.offset(4, 2, 4), Blocks.AIR);
        helper.assertTrue(VelmorathRitual.summon(helper.getLevel(), at, player, eggs) == VelmorathRitual.Result.INCOMPLETE && eggs.getCount() == 2, "aceitou o ritual incompleto");
        helper.setBlock(altar.offset(4, 2, 4), Blocks.END_ROD);
        // A arena fica enterrada no terreno do servidor de testes: abre um poço até o céu.
        for (BlockPos p = at.above(); p.getY() < helper.getLevel().getMaxBuildHeight(); p = p.above())
            helper.getLevel().setBlock(p, Blocks.AIR.defaultBlockState(), 2);
        helper.setBlock(altar.above(4), Blocks.STONE);
        helper.assertTrue(VelmorathRitual.summon(helper.getLevel(), at, player, eggs) == VelmorathRitual.Result.NO_SKY && eggs.getCount() == 2, "invocou debaixo de um teto");
        helper.setBlock(altar.above(4), Blocks.AIR);
        VelmorathRitual.Result result = VelmorathRitual.summon(helper.getLevel(), at, player, eggs);
        helper.assertTrue(result == VelmorathRitual.Result.SUMMONED && eggs.getCount() == 1, "não invocou: " + result);
        helper.assertTrue(VelmorathRitual.summon(helper.getLevel(), at, player, eggs) == VelmorathRitual.Result.BUSY && eggs.getCount() == 1, "invocou dois");
        player.discard();
        helper.succeedWhen(() -> {
            var born = helper.getLevel().getEntities(ModEntities.VELMORATH.get(), new AABB(at).inflate(40), e -> true);
            helper.assertTrue(born.size() == 1 && born.get(0).stage() == VelmorathEntity.DESCENT, "o chefe não nasceu");
            helper.assertTrue(!born.get(0).hurt(helper.getLevel().damageSources().generic(), 50), "apanhou enquanto descia");
            born.get(0).discard();
            helper.getLevel().getEntities(ModEntities.VELMORATH_OMEN.get(), new AABB(at).inflate(40), e -> true).forEach(net.minecraft.world.entity.Entity::discard);
        });
    }

    private static void build(GameTestHelper helper, BlockPos altar)
    {
        helper.setBlock(altar, ModBlocks.SACRIFICIAL_ALTAR.get());
        for (int[] b : SacrificeRitual.BRAZIERS)
            helper.setBlock(altar.offset(b[0], 0, b[1]), ModBlocks.SOUL_BRAZIER.get().defaultBlockState().setValue(SoulBrazierBlock.LIT, true));
        for (int[] s : SacrificeRitual.STONES)
            helper.setBlock(altar.offset(s[0], 0, s[1]), ModBlocks.BLOODSTONE.get());
        for (int x : new int[] {-4, 4})
            for (int z : new int[] {-4, 4})
            {
                helper.setBlock(altar.offset(x, 0, z), Blocks.CRYING_OBSIDIAN);
                helper.setBlock(altar.offset(x, 1, z), Blocks.CRYING_OBSIDIAN);
                helper.setBlock(altar.offset(x, 2, z), Blocks.END_ROD);
            }
    }

    private static VelmorathEntity boss(GameTestHelper helper)
    {
        VelmorathEntity boss = ModEntities.VELMORATH.get().create(helper.getLevel());
        Vec3 at = helper.absoluteVec(new Vec3(5.5, 2.4, 9.5));
        boss.moveTo(at.x, at.y, at.z, 180, 0);
        helper.getLevel().addFreshEntity(boss);
        return boss;
    }

    /** O olhar só fere quem está olhando. */
    @GameTest(template = "test_floor", batch = "velmorath_gaze", timeoutTicks = 140)
    public static void gaze(GameTestHelper helper)
    {
        VelmorathEntity boss = boss(helper);
        LivingEntity bold = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(3.5, 2, 2.5)), wise = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(7.5, 2, 2.5));
        look(bold, 0);
        look(wise, 180);
        boss.setTarget(bold);
        boss.attack(VelmorathEntity.GAZE);
        helper.runAfterDelay(VelmorathEntity.GAZE_END + 6, () -> {
            helper.assertTrue(bold.getHealth() < bold.getMaxHealth(), "não feriu quem olhou");
            helper.assertTrue(wise.getHealth() == wise.getMaxHealth(), "feriu quem virou o rosto");
            boss.discard();
            helper.succeed();
        });
    }

    /** Na chegada ele é intocável até a câmera soltar a lâmpada; depois persegue o alvo e termina atacando. */
    @GameTest(template = "test_floor", batch = "velmorath_hunt", timeoutTicks = 260, setupTicks = 20)
    public static void hunt(GameTestHelper helper)
    {
        VelmorathEntity boss = boss(helper);
        LivingEntity golem = helper.spawnWithNoFreeWill(EntityType.IRON_GOLEM, new Vec3(5.5, 2, 1.5));
        look(golem, 0);
        boss.setTarget(golem);
        boss.finalizeSpawn(helper.getLevel(), helper.getLevel().getCurrentDifficultyAt(boss.blockPosition()), net.minecraft.world.entity.MobSpawnType.SPAWN_EGG, null, null);
        double start = boss.getZ();
        helper.runAfterDelay(VelmorathEntity.HUNT_GO - 4, () ->
                helper.assertTrue(boss.getZ() == start && !boss.hurt(boss.damageSources().generic(), 5), "andou ou apanhou durante a cena"));
        helper.runAfterDelay(VelmorathEntity.HUNT_GO + 60, () -> {
            helper.assertTrue(boss.stage() == VelmorathEntity.VEILED && golem.getHealth() < golem.getMaxHealth(), "não caçou o alvo");
            boss.discard();
            golem.discard();
            helper.succeed();
        });
    }

    /** Com o véu, só anda depressa quando o alvo não olha. */
    @GameTest(template = "test_floor", batch = "velmorath_creep", timeoutTicks = 100)
    public static void creep(GameTestHelper helper)
    {
        VelmorathEntity boss = boss(helper);
        LivingEntity husk = helper.spawnWithNoFreeWill(EntityType.HUSK, new Vec3(5.5, 2, 1.5));
        look(husk, 0);
        boss.setTarget(husk);
        double start = boss.getZ();
        helper.runAfterDelay(12, () -> {
            double watched = start - boss.getZ();
            look(husk, 180);
            double from = boss.getZ();
            helper.runAfterDelay(6, () -> {
                double unseen = from - boss.getZ();
                helper.assertTrue(watched < 1 && unseen > 1.5, "olhando andou " + watched + ", sem olhar " + unseen);
                boss.discard();
                helper.succeed();
            });
        });
    }

    private static void look(LivingEntity e, float yaw)
    {
        e.setYRot(yaw);
        e.setYHeadRot(yaw);
        e.setXRot(-15);
    }

    /** Cada ataque termina sozinho e fere o alvo parado na frente; o da metade triste, justamente, poupa quem não se mexe. */
    @GameTest(template = "test_floor", batch = "velmorath_attacks", timeoutTicks = 1300)
    public static void attacks(GameTestHelper helper)
    {
        VelmorathEntity boss = boss(helper);
        LivingEntity husk = helper.spawnWithNoFreeWill(EntityType.IRON_GOLEM, new Vec3(5.5, 2, 4.5));
        look(husk, 0);
        boss.setTarget(husk);
        next(helper, boss, husk, VelmorathEntity.POINT);
    }

    private static void next(GameTestHelper helper, VelmorathEntity boss, LivingEntity husk, int kind)
    {
        if (kind >= VelmorathEntity.LENGTH.length)
        {
            boss.discard();
            helper.succeed();
            return;
        }
        husk.setHealth(husk.getMaxHealth());
        Vec3 at = helper.absoluteVec(new Vec3(5.5, 2, 4.5)), him = helper.absoluteVec(new Vec3(5.5, 2.4, 9.5));
        husk.teleportTo(at.x, at.y, at.z);
        boss.setPos(him);
        boss.attack(kind);
        helper.runAfterDelay(VelmorathEntity.LENGTH[kind] + 5, () -> {
            helper.assertTrue(husk.getHealth() < husk.getMaxHealth() == (kind != VelmorathEntity.FREEZE), "o ataque " + kind + " feriu ou poupou quem não devia: " + husk.getHealth());
            helper.assertTrue(boss.attack() != kind, "o ataque " + kind + " não terminou");
            next(helper, boss, husk, kind + 1);
        });
    }

    /** Com metade da vida o véu cai (intocável no meio da cena); morto, deixa o ovo do dragão. */
    @GameTest(template = "test_floor", batch = "velmorath_death", timeoutTicks = 400)
    public static void death(GameTestHelper helper)
    {
        VelmorathEntity boss = boss(helper);
        LivingEntity golem = helper.spawnWithNoFreeWill(EntityType.IRON_GOLEM, new Vec3(1.5, 2, 1.5));
        golem.setInvulnerable(true);
        boss.setTarget(golem);
        boss.setHealth(200);
        helper.runAfterDelay(5, () -> helper.assertTrue(boss.stage() == VelmorathEntity.UNVEILING && !boss.hurt(boss.damageSources().generic(), 50), "o véu não caiu"));
        helper.runAfterDelay(VelmorathEntity.UNVEIL_TICKS + 10, () -> {
            helper.assertTrue(boss.stage() == VelmorathEntity.SUN, "não chegou à segunda forma");
            boss.hurt(boss.damageSources().generic(), 100000);
        });
        helper.runAfterDelay(VelmorathEntity.UNVEIL_TICKS + VelmorathEntity.DEATH_TICKS + 20, () -> {
            helper.assertTrue(boss.isRemoved(), "não sumiu depois de morrer");
            var drops = helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(boss.blockPosition()).inflate(40), i -> i.getItem().is(Items.DRAGON_EGG));
            helper.assertTrue(drops.size() == 1, "ovos devolvidos: " + drops.size());
            drops.forEach(net.minecraft.world.entity.Entity::discard);
            for (String id : new String[] {"velmorath_mask", "velmorath_pillars_page"})
                helper.assertTrue(!helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(boss.blockPosition()).inflate(40),
                        i -> net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(i.getItem().getItem()).getPath().equals(id)).isEmpty(), "não deixou " + id);
            helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(boss.blockPosition()).inflate(40)).forEach(net.minecraft.world.entity.Entity::discard);
            golem.discard();
            helper.succeed();
        });
    }
}

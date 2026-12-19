package com.yanonami.magick.spell;

import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellbookItem;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.network.GravityBeamPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.registry.ModEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Gravidade: segurando o botão direito, o livro solta um raio roxo.
 * <ul>
 *   <li>Encostando numa criatura, ela fica presa (Suspensa) e flutua onde o jogador mira.</li>
 *   <li>Mirando num bloco por um instante, o raio o arranca do chão; ele vira um bloco caindo que
 *       o jogador carrega do mesmo jeito. Solto, ele cai e se coloca onde parar: serve para
 *       reposicionar blocos e arremessá-los (o dano é pequeno, é um extra).</li>
 * </ul>
 * A roda do mouse aproxima/afasta o alvo, o botão esquerdo arremessa e soltar o botão direito
 * larga o alvo com o embalo que ele tiver.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public class GravitySpell implements Spell
{
    /** Alcance do raio, em blocos. */
    public static final double RANGE = 24;
    public static final double MIN_HOLD = 2.5;
    public static final double MAX_HOLD = 22;
    /** Quanto cada clique da roda do mouse aproxima/afasta o alvo. */
    private static final double SCROLL_STEP = 1.5;
    private static final double THROW_SPEED = 2.6;
    /** Velocidade máxima com que o alvo segue a mira (blocos por tick). */
    private static final double MAX_FOLLOW_SPEED = 2.2;
    /** Mana gasta a cada meio segundo: só com o raio, e segurando algo. */
    private static final int DRAIN_IDLE = 2;
    private static final int DRAIN_HOLDING = 4;
    private static final int DRAIN_INTERVAL = 10;
    /** Por quanto tempo um alvo arremessado ainda machuca ao bater em algo. */
    private static final int THROWN_TICKS = 40;
    /** Ticks mirando no mesmo bloco até ele ser arrancado. */
    private static final int LIFT_TICKS = 12;
    /** Blocos mais duros que isto não são arrancados (obsidiana = 50, bedrock = -1). */
    private static final float MAX_LIFT_HARDNESS = 50f;
    /** Dano de um bloco arremessado ao acertar uma criatura (o foco é mover, não matar). */
    private static final float BLOCK_HIT_DAMAGE = 4f;

    public static final byte ACTION_SCROLL = 0;
    public static final byte ACTION_THROW = 1;

    /** O que cada jogador está segurando (servidor). */
    private static final Map<UUID, Grab> GRABS = new HashMap<>();
    /** Bloco que cada jogador está arrancando, e há quantos ticks. */
    private static final Map<UUID, Charge> CHARGES = new HashMap<>();
    /** Alvos e blocos arremessados que ainda podem bater em algo. */
    private static final Map<UUID, Thrown> THROWN = new HashMap<>();

    private static final class Grab
    {
        final int targetId;
        double distance;

        Grab(int targetId, double distance)
        {
            this.targetId = targetId;
            this.distance = distance;
        }
    }

    private record Charge(BlockPos pos, int ticks) {}

    private static final class Thrown
    {
        final ServerLevel level;
        final UUID owner;
        int ticksLeft = THROWN_TICKS;
        double lastSpeed;
        /** Criaturas que um bloco arremessado já acertou (cada uma só uma vez). */
        final Set<Integer> hit = new HashSet<>();

        Thrown(ServerLevel level, UUID owner)
        {
            this.level = level;
            this.owner = owner;
        }
    }

    @Override
    public int manaCost()
    {
        return 10;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    @Override
    public boolean isChanneled()
    {
        return true;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        SpellFx.castBurst(level, SpellElement.GRAVITY, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 0.8f, 1.7f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.5f, 0.6f);
    }

    @Override
    public boolean channelTick(ServerLevel level, ServerPlayer caster, int ticks)
    {
        Grab grab = GRABS.get(caster.getUUID());
        if (ticks > 0 && ticks % DRAIN_INTERVAL == 0)
        {
            int cost = grab == null ? DRAIN_IDLE : DRAIN_HOLDING;
            if (!ManaCapability.get(caster).map(mana -> mana.consume(cost)).orElse(false))
            {
                caster.displayClientMessage(Component.translatable("message.magick.not_enough_mana", cost)
                        .withStyle(ChatFormatting.BLUE), true);
                return false;
            }
        }
        if (ticks % 30 == 0)
            level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                    SoundEvents.BEACON_AMBIENT, SoundSource.PLAYERS, 0.9f, 1.8f);

        if (grab == null)
        {
            tryGrab(level, caster);
            return true;
        }
        // Perdeu o que segurava (o bloco pousou, a criatura morreu...): o feitiço acaba aqui, em vez
        // de agarrar a próxima coisa que passar na frente do raio.
        return hold(level, caster, grab, ticks);
    }

    @Override
    public void channelStop(ServerLevel level, ServerPlayer caster)
    {
        CHARGES.remove(caster.getUUID());
        release(caster);
    }

    // ---------- agarrar ----------

    /** O que o raio pode segurar: criaturas e blocos soltos (caindo, arremessados ou arrancados). */
    private static boolean canHold(Entity e)
    {
        if (isHeld(e))
            return false;
        if (e instanceof FallingBlockEntity)
            return e.isAlive();
        return e instanceof LivingEntity living && living.isAlive() && !e.isSpectator() && e.isPickable();
    }

    private static void tryGrab(ServerLevel level, ServerPlayer caster)
    {
        Vec3 eye = caster.getEyePosition();
        Vec3 look = caster.getViewVector(1f);
        Vec3 end = eye.add(look.scale(RANGE));
        BlockHitResult block = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, caster));
        if (block.getType() != HitResult.Type.MISS)
            end = block.getLocation();

        AABB area = caster.getBoundingBox().expandTowards(look.scale(RANGE)).inflate(1.0);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(level, caster, eye, end, area, GravitySpell::canHold);
        if (hit != null)
        {
            CHARGES.remove(caster.getUUID());
            grab(level, caster, hit.getEntity());
        }
        else if (block.getType() == HitResult.Type.BLOCK)
            chargeBlock(level, caster, block);
        else
            CHARGES.remove(caster.getUUID());
    }

    /** Mirando no mesmo bloco: ele treme, solta lascas e, depois de um instante, é arrancado. */
    private static void chargeBlock(ServerLevel level, ServerPlayer caster, BlockHitResult hit)
    {
        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        Vec3 at = hit.getLocation();
        if (!canLift(level, caster, pos, state))
        {
            CHARGES.remove(caster.getUUID());
            // Ponta do raio só raspando no bloco.
            if (level.random.nextInt(3) == 0)
                SpellFx.emit(level, SpellFx.spark(SpellElement.GRAVITY, false, 1.2f), at.x, at.y, at.z,
                        (level.random.nextDouble() - 0.5) * 0.2, 0.05, (level.random.nextDouble() - 0.5) * 0.2);
            return;
        }

        Charge previous = CHARGES.get(caster.getUUID());
        int ticks = previous != null && previous.pos().equals(pos) ? previous.ticks() + 1 : 1;
        CHARGES.put(caster.getUUID(), new Charge(pos, ticks));

        // O bloco racha: pedaços dele e lascas subindo.
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state), at.x, at.y, at.z, 3, 0.2, 0.2, 0.2, 0.05);
        if (ticks % 2 == 0)
            SpellFx.emit(level, SpellFx.mote(SpellElement.GRAVITY, 1f), at.x, at.y, at.z,
                    (level.random.nextDouble() - 0.5) * 0.1, 0.08, (level.random.nextDouble() - 0.5) * 0.1);
        if (ticks % 4 == 1)
            level.playSound(null, pos, state.getSoundType(level, pos, caster).getHitSound(), SoundSource.BLOCKS, 0.8f, 0.6f);
        if (ticks < LIFT_TICKS)
            return;

        // Arrancado: vira um bloco caindo, que o raio passa a segurar.
        CHARGES.remove(caster.getUUID());
        FallingBlockEntity falling = FallingBlockEntity.fall(level, pos, state);
        falling.setHurtsEntities(1.5f, 20);
        falling.setNoGravity(true);
        level.playSound(null, pos, state.getSoundType(level, pos, caster).getBreakSound(), SoundSource.BLOCKS, 1f, 0.7f);
        level.playSound(null, pos, SoundEvents.ENDER_EYE_LAUNCH, SoundSource.PLAYERS, 1f, 0.6f);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state), pos.getX() + 0.5, pos.getY() + 0.5,
                pos.getZ() + 0.5, 20, 0.3, 0.3, 0.3, 0.1);
        grab(level, caster, falling);
    }

    /**
     * Blocos que podem ser arrancados: sólidos, sem conteúdo (baús, fornalhas... ficam), sem líquido,
     * de uma parte só (portas e camas ficam) e não mais duros que a obsidiana. Respeita proteções de
     * terreno (spawn, mods de proteção) e o modo aventura.
     */
    private static boolean canLift(ServerLevel level, ServerPlayer caster, BlockPos pos, BlockState state)
    {
        if (state.isAir() || state.hasBlockEntity() || !state.getFluidState().isEmpty())
            return false;
        float hardness = state.getDestroySpeed(level, pos);
        if (hardness < 0 || hardness > MAX_LIFT_HARDNESS)
            return false;
        if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF) || state.hasProperty(BlockStateProperties.BED_PART))
            return false;
        if (!caster.mayBuild() || !level.mayInteract(caster, pos))
            return false;
        return !MinecraftForge.EVENT_BUS.post(new BlockEvent.BreakEvent(level, pos, state, caster));
    }

    private static void grab(ServerLevel level, ServerPlayer caster, Entity target)
    {
        if (target.isPassenger())
            target.stopRiding();
        Vec3 eye = caster.getEyePosition();
        double distance = Mth.clamp(eye.distanceTo(target.getBoundingBox().getCenter()), MIN_HOLD, MAX_HOLD);
        GRABS.put(caster.getUUID(), new Grab(target.getId(), distance));
        THROWN.remove(target.getUUID());
        ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> caster),
                new GravityBeamPacket(caster.getId(), target.getId()));

        SpellFx.impact(level, SpellElement.GRAVITY, target.getBoundingBox().getCenter(), 0.8f);
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                SoundEvents.RESPAWN_ANCHOR_CHARGE, SoundSource.PLAYERS, 1f, 1.5f);
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 1.2f, 0.7f);
    }

    // ---------- segurar ----------

    /** @return false se o alvo se perdeu (e o feitiço deve terminar) */
    private static boolean hold(ServerLevel level, ServerPlayer caster, Grab grab, int ticks)
    {
        Entity target = level.getEntity(grab.targetId);
        Vec3 eye = caster.getEyePosition();
        if (target == null || !target.isAlive() || eye.distanceTo(target.position()) > RANGE + 8)
        {
            // O bloco pode ter "pousado" (virou bloco de novo) ou a criatura morreu.
            release(caster);
            return false;
        }

        // O centro do alvo vai para o ponto da mira, na distância escolhida.
        Vec3 desired = eye.add(caster.getViewVector(1f).scale(grab.distance)).subtract(0, target.getBbHeight() / 2, 0);
        Vec3 velocity = desired.subtract(target.position()).scale(0.4);
        if (velocity.length() > MAX_FOLLOW_SPEED)
            velocity = velocity.normalize().scale(MAX_FOLLOW_SPEED);
        target.setDeltaMovement(velocity);
        target.hurtMarked = true; // envia a velocidade aos clientes (e ao próprio alvo, se for jogador)
        target.resetFallDistance();

        if (target instanceof FallingBlockEntity block)
        {
            block.setNoGravity(true);
            block.time = 1; // senão, depois de 30 s no ar, ele vira item
            if (ticks % 3 == 0)
                SpellFx.emit(level, SpellFx.mote(SpellElement.GRAVITY, 1f), block.getX() + (level.random.nextDouble() - 0.5),
                        block.getY() + level.random.nextDouble(), block.getZ() + (level.random.nextDouble() - 0.5), 0, 0.03, 0);
        }
        else if (target instanceof LivingEntity living)
        {
            if (living instanceof Mob mob)
                mob.getNavigation().stop();
            if (ticks % 5 == 0)
                living.addEffect(new MobEffectInstance(ModEffects.SUSPENDED.get(), 12, 0, false, false, true), caster);
            if (ticks % 2 == 0)
                SpellFx.aura(level, SpellElement.GRAVITY, living, 2);
        }
        return true;
    }

    private static boolean isHeld(Entity entity)
    {
        for (Grab grab : GRABS.values())
            if (grab.targetId == entity.getId())
                return true;
        return false;
    }

    /** Volta o alvo ao normal: criatura sem Suspenso, bloco com gravidade (cai e se coloca). */
    private static void letGo(Entity target)
    {
        if (target instanceof LivingEntity living)
            living.removeEffect(ModEffects.SUSPENDED.get());
        else if (target instanceof FallingBlockEntity block)
            block.setNoGravity(false);
    }

    /** Larga o alvo do jogador, se houver. O alvo continua com o embalo que tinha. */
    private static void release(ServerPlayer caster)
    {
        Grab grab = GRABS.remove(caster.getUUID());
        if (grab == null)
            return;
        ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> caster),
                new GravityBeamPacket(caster.getId(), -1));
        Entity target = caster.level().getEntity(grab.targetId);
        if (target != null)
        {
            letGo(target);
            caster.level().playSound(null, target.getX(), target.getY(), target.getZ(),
                    SoundEvents.BEACON_DEACTIVATE, SoundSource.PLAYERS, 0.7f, 1.6f);
        }
    }

    // ---------- controles do jogador (roda do mouse e botão esquerdo) ----------

    /** Chamado pelo pacote do cliente. */
    public static void control(ServerPlayer caster, byte action, int amount)
    {
        Grab grab = GRABS.get(caster.getUUID());
        if (grab == null || !isChanneling(caster))
            return;
        ServerLevel level = caster.serverLevel();
        if (action == ACTION_SCROLL)
        {
            grab.distance = Mth.clamp(grab.distance + Mth.clamp(amount, -3, 3) * SCROLL_STEP, MIN_HOLD, MAX_HOLD);
        }
        else if (action == ACTION_THROW && level.getEntity(grab.targetId) != null)
        {
            Entity target = level.getEntity(grab.targetId);
            Vec3 look = caster.getViewVector(1f);
            letGo(target);
            target.setDeltaMovement(look.scale(THROW_SPEED).add(0, 0.25, 0));
            target.hurtMarked = true;
            THROWN.put(target.getUUID(), new Thrown(level, caster.getUUID()));
            GRABS.remove(caster.getUUID());
            ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> caster),
                    new GravityBeamPacket(caster.getId(), -1));

            SpellFx.castBurst(level, SpellElement.GRAVITY, target.getBoundingBox().getCenter(), look);
            level.playSound(null, target.getX(), target.getY(), target.getZ(),
                    SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 1f, 1.4f);
            level.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                    SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.8f, 1.5f);
            // Arremessar encerra o feitiço (e começa a recarga).
            caster.stopUsingItem();
        }
    }

    /** Se o jogador está segurando o botão direito com a página de Gravidade selecionada. */
    public static boolean isChanneling(LivingEntity player)
    {
        return player.isUsingItem() && player.getUseItem().getItem() instanceof SpellbookItem
                && SpellbookItem.selectedSpell(player.getUseItem()) instanceof GravitySpell;
    }

    // ---------- verificação a cada tick do servidor ----------

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        MinecraftServer server = event.getServer();

        // Quem parou de canalizar por qualquer motivo (trocou de página, desconectou...) solta o alvo.
        List<ServerPlayer> stopped = new ArrayList<>();
        Iterator<UUID> casters = GRABS.keySet().iterator();
        while (casters.hasNext())
        {
            ServerPlayer caster = server.getPlayerList().getPlayer(casters.next());
            if (caster == null)
                casters.remove();
            else if (!isChanneling(caster))
                stopped.add(caster);
        }
        stopped.forEach(GravitySpell::release);
        CHARGES.keySet().removeIf(id -> {
            ServerPlayer caster = server.getPlayerList().getPlayer(id);
            return caster == null || !isChanneling(caster);
        });

        Iterator<Map.Entry<UUID, Thrown>> thrown = THROWN.entrySet().iterator();
        while (thrown.hasNext())
        {
            Map.Entry<UUID, Thrown> entry = thrown.next();
            Thrown t = entry.getValue();
            Entity entity = t.level.getEntity(entry.getKey());
            if (entity == null || !entity.isAlive() || --t.ticksLeft <= 0)
            {
                thrown.remove();
                continue;
            }
            Entity owner = t.level.getPlayerByUUID(t.owner);

            if (entity instanceof FallingBlockEntity block)
                hitWithBlock(t, block, owner);
            else if (entity instanceof LivingEntity target)
            {
                // Parede ou teto. A queda no chão já dá o dano de queda normal.
                boolean hitWall = target.horizontalCollision || (target.verticalCollision && !target.onGround());
                if (hitWall && t.lastSpeed > 0.5)
                {
                    float damage = (float) Math.min(16, 3 + t.lastSpeed * 5);
                    target.hurt(t.level.damageSources().indirectMagic(owner, owner), damage);
                    SpellFx.impact(t.level, SpellElement.GRAVITY, target.getBoundingBox().getCenter(), 1f);
                    t.level.playSound(null, target.getX(), target.getY(), target.getZ(),
                            SoundEvents.GENERIC_BIG_FALL, SoundSource.PLAYERS, 1.2f, 0.8f);
                    thrown.remove();
                    continue;
                }
            }
            t.lastSpeed = entity.getDeltaMovement().length();
            if (t.ticksLeft % 2 == 0)
                SpellFx.emit(t.level, SpellFx.spark(SpellElement.GRAVITY, true, 1.4f),
                        entity.getX(), entity.getY() + entity.getBbHeight() / 2, entity.getZ(), 0, 0, 0);
        }
    }

    /** Bloco arremessado passando por criaturas: dano pequeno e um empurrão, uma vez em cada. */
    private static void hitWithBlock(Thrown t, FallingBlockEntity block, Entity owner)
    {
        if (block.getDeltaMovement().length() < 0.4)
            return;
        for (Entity e : t.level.getEntities(block, block.getBoundingBox().inflate(0.3),
                e -> e instanceof LivingEntity && e != owner && e.isAlive() && !t.hit.contains(e.getId())))
        {
            LivingEntity victim = (LivingEntity) e;
            t.hit.add(victim.getId());
            victim.hurt(t.level.damageSources().indirectMagic(block, owner), BLOCK_HIT_DAMAGE);
            Vec3 push = block.getDeltaMovement().normalize();
            victim.knockback(0.8, -push.x, -push.z);
            t.level.playSound(null, victim.getX(), victim.getY(), victim.getZ(),
                    block.getBlockState().getSoundType().getBreakSound(), SoundSource.PLAYERS, 1f, 0.8f);
            SpellFx.impact(t.level, SpellElement.GRAVITY, victim.getBoundingBox().getCenter(), 0.6f);
        }
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event)
    {
        GRABS.clear();
        CHARGES.clear();
        THROWN.clear();
    }
}

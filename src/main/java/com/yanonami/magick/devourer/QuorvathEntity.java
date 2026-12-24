package com.yanonami.magick.devourer;

import com.yanonami.magick.network.GrimoireOpenPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.UUID;

/**
 * Quorvath, o Devorador. Uma só entidade em três formas ({@link #mode()}):
 * RITE: a cerimônia do pacto sobre o altar. Os dez fragmentos sobem e viram os patronos, ele sai da poça de tinta,
 * devora um por um e encolhe até o ombro do dono.
 * SHOULDER: minúsculo no ombro do dono (o renderizador o desenha lá; o servidor só o mantém junto do dono).
 * BOOK: o grimório escuro pousado no chão. O dono clica para abrir a lista dos mortos, ou clica agachado para
 * devolvê-lo ao ombro.
 * Não luta e nunca é salvo no mundo: {@link QuorvathEvents} o cria de novo ao lado do dono.
 */
public class QuorvathEntity extends Entity
{
    public static final int RITE = 0, SHOULDER = 1, BOOK = 2;
    /** Os dez patronos que ele devora, na ordem. */
    public static final SpellElement[] FED = {SpellElement.FIRE, SpellElement.WATER, SpellElement.EARTH, SpellElement.LIGHTNING,
            SpellElement.ICE, SpellElement.GRAVITY, SpellElement.DEATH, SpellElement.NATURE, SpellElement.LIGHT, SpellElement.AIR};
    /** A cerimônia: os fragmentos sobem (até BIRTH), cada patrono nasce (BIRTH + i * BIRTH_STEP, crescendo por GROW). */
    public static final int BIRTH = 40, BIRTH_STEP = 7, GROW = 20;
    /** Ele sobe da poça (EMERGE..EMERGE_END) e devora: o patrono i é puxado de EAT + i * EAT_STEP por DRAG ticks. */
    public static final int EMERGE = 110, EMERGE_END = 150, EAT = 160, EAT_STEP = 18, DRAG = 15;
    /** Encolhe e voa até o ombro do dono (SHRINK..RITE_TICKS). */
    public static final int SHRINK = 345, RITE_TICKS = 390;
    public static final double RING = 4.5;
    public static final float BIG = 1.8f, SMALL = 0.16f;
    private static final DustParticleOptions BLOOD = new DustParticleOptions(new Vector3f(0.7f, 0.04f, 0.1f), 1.6f);

    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(QuorvathEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(QuorvathEntity.class, EntityDataSerializers.INT);
    /** O tick de jogo (truncado) em que a cerimônia começou, para todo mundo ver o mesmo momento. */
    private static final EntityDataAccessor<Integer> START = SynchedEntityData.defineId(QuorvathEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;

    public QuorvathEntity(EntityType<? extends QuorvathEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
        noCulling = true;
    }

    /** Começa a cerimônia sobre o altar, de frente para o jogador. */
    static QuorvathEntity rite(ServerLevel level, BlockPos altar, ServerPlayer owner)
    {
        QuorvathEntity q = make(level, owner, RITE);
        Vec3 at = Vec3.atBottomCenterOf(altar.above());
        Vec3 to = owner.position().subtract(at);
        q.moveTo(at.x, at.y, at.z, (float) Math.toDegrees(Math.atan2(-to.x, to.z)), 0);
        q.entityData.set(START, (int) level.getGameTime());
        level.addFreshEntity(q);
        return q;
    }

    static QuorvathEntity make(ServerLevel level, ServerPlayer owner, int mode)
    {
        QuorvathEntity q = new QuorvathEntity(ModEntities.QUORVATH.get(), level);
        q.ownerId = owner.getUUID();
        q.entityData.set(OWNER, owner.getId());
        q.entityData.set(MODE, mode);
        q.moveTo(owner.getX(), owner.getY() + 1.4, owner.getZ(), owner.getYRot(), 0);
        return q;
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(MODE, SHOULDER);
        entityData.define(OWNER, -1);
        entityData.define(START, 0);
    }

    public int mode()
    {
        return entityData.get(MODE);
    }

    void setMode(int mode)
    {
        entityData.set(MODE, mode);
    }

    public @Nullable UUID ownerId()
    {
        return ownerId;
    }

    public @Nullable Player owner()
    {
        return level().getEntity(entityData.get(OWNER)) instanceof Player p ? p : null;
    }

    /** Ticks desde o começo da cerimônia. */
    public float riteTime(float partial)
    {
        return (int) level().getGameTime() - entityData.get(START) + partial;
    }

    /** Onde o patrono i nasce, em volta do altar (relativo à entidade). */
    public static Vec3 ring(int i)
    {
        double a = Math.PI * 2 * i / FED.length;
        return new Vec3(Math.sin(a) * RING, 1.2, Math.cos(a) * RING);
    }

    /** O quanto a bocarra está aberta na cerimônia (0..1): abre enquanto puxa cada patrono e fecha na mordida. */
    public static float jaw(float t)
    {
        if (t < EAT || t > EAT + FED.length * EAT_STEP)
            return 0;
        float k = (t - EAT) % EAT_STEP;
        return k < DRAG ? Mth.sin(k / DRAG * Mth.HALF_PI) : Math.max(0, 1 - (k - DRAG) / 2f);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        ServerPlayer owner = ownerId == null ? null : server.getServer().getPlayerList().getPlayer(ownerId);
        if (owner == null || owner.level() != server || !owner.isAlive())
        {
            discard();
            return;
        }
        entityData.set(OWNER, owner.getId());
        switch (mode())
        {
            case RITE -> rite(server, owner, (int) riteTime(0));
            case SHOULDER -> setPos(owner.getX(), owner.getY() + 1.4, owner.getZ());
            case BOOK -> {
                if (distanceToSqr(owner) > 48 * 48)
                    setMode(SHOULDER);
                else if (tickCount % 8 == 0)
                    server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.3, getZ(), 1, 0.3, 0.05, 0.3, 0.005);
            }
            default -> {}
        }
    }

    private void rite(ServerLevel server, ServerPlayer owner, int t)
    {
        Vec3 c = position();
        if (t < BIRTH && t % 5 == 0)
            server.sendParticles(ParticleTypes.SOUL, c.x, c.y + 0.5, c.z, 3, 0.2, 0.2, 0.2, 0.02);
        for (int i = 0; i < FED.length; i++)
        {
            Vec3 p = c.add(ring(i));
            if (t == BIRTH + i * BIRTH_STEP)
            {
                server.sendParticles(SpellFx.mote(FED[i], 1.6f), p.x, p.y + 1, p.z, 40, 0.6, 0.8, 0.6, 0.06);
                boom(SoundEvents.ILLUSIONER_MIRROR_MOVE, 1.5f, 0.6f + i * 0.08f);
            }
            if (t == EAT + i * EAT_STEP + DRAG)
            {
                Vec3 mouth = c.add(Vec3.directionFromRotation(0, getYRot()).scale(1.6)).add(0, 3.2, 0);
                server.sendParticles(BLOOD, mouth.x, mouth.y, mouth.z, 30, 0.5, 0.4, 0.5, 0.1);
                server.sendParticles(SpellFx.mote(FED[i], 1.4f), mouth.x, mouth.y, mouth.z, 20, 0.4, 0.4, 0.4, 0.1);
                boom(SoundEvents.PLAYER_BURP, 2f, 0.3f);
                boom(SoundEvents.EVOKER_FANGS_ATTACK, 2f, 0.5f);
            }
        }
        if (t == EMERGE)
        {
            boom(SoundEvents.WARDEN_EMERGE, 3f, 0.7f);
            server.sendParticles(ParticleTypes.SQUID_INK, c.x, c.y + 0.2, c.z, 120, 1.5, 0.1, 1.5, 0.08);
        }
        if (t > EMERGE && t < EMERGE_END && t % 4 == 0)
            server.sendParticles(ParticleTypes.SQUID_INK, c.x, c.y + 0.3, c.z, 10, 1, 0.1, 1, 0.03);
        if (t == SHRINK)
            boom(SoundEvents.WARDEN_SONIC_CHARGE, 2f, 1.4f);
        if (t >= RITE_TICKS)
        {
            setMode(SHOULDER);
            setPos(owner.getX(), owner.getY() + 1.4, owner.getZ());
            boom(SoundEvents.ALLAY_ITEM_TAKEN, 1.5f, 0.5f);
            owner.displayClientMessage(Component.translatable("message.magick.quorvath.bound").withStyle(ChatFormatting.DARK_RED), true);
        }
    }

    /** Agachado com a mão vazia no chão: ele desce do ombro e vira o grimório ali. */
    void putDown(Vec3 at, float yaw)
    {
        setMode(BOOK);
        moveTo(at.x, at.y, at.z, yaw, 0);
        if (level() instanceof ServerLevel server)
            server.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y + 0.3, at.z, 30, 0.4, 0.1, 0.4, 0.04);
        boom(SoundEvents.BOOK_PAGE_TURN, 1.5f, 0.5f);
        boom(SoundEvents.SCULK_CATALYST_BLOOM, 1f, 0.6f);
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand)
    {
        if (mode() != BOOK || hand != InteractionHand.MAIN_HAND)
            return InteractionResult.PASS;
        if (!(player instanceof ServerPlayer sp))
            return InteractionResult.SUCCESS;
        if (!sp.getUUID().equals(ownerId))
            sp.displayClientMessage(Component.translatable("message.magick.quorvath.not_yours").withStyle(ChatFormatting.GRAY), true);
        else if (sp.isShiftKeyDown())
        {
            setMode(SHOULDER);
            boom(SoundEvents.BOOK_PUT, 1.5f, 0.5f);
        }
        else
        {
            List<ResourceLocation> kills = QuorvathData.kills(sp);
            long now = sp.serverLevel().getGameTime();
            int[] wait = new int[kills.size()];
            for (int i = 0; i < wait.length; i++)
                wait[i] = (int) Math.max(0, QuorvathData.readyAt(sp, kills.get(i)) - now);
            ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> sp), new GrimoireOpenPacket(getId(), kills, wait));
            boom(SoundEvents.BOOK_PAGE_TURN, 1f, 0.7f);
        }
        return InteractionResult.CONSUME;
    }

    void boom(SoundEvent sound, float volume, float pitch)
    {
        level().playSound(null, getX(), getY() + 1, getZ(), sound, SoundSource.PLAYERS, volume, pitch);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (MODE.equals(key))
            refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose)
    {
        return mode() == BOOK ? EntityDimensions.fixed(1.3f, 0.5f) : super.getDimensions(pose);
    }

    @Override
    public boolean isPickable()
    {
        return mode() == BOOK;
    }

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 96 * 96;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}

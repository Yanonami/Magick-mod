package com.yanonami.magick.theater;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Tessaloth, o Titereiro: o demônio gigante do fosso atrás do palco, que luta com a sua marionete, a Pompom. Ele mesmo
 * é intocável (não é um mob).
 * O espetáculo: sobe atrás das cortinas fechadas (RISE); as cortinas abrem, ele se curva, tira a cartola, vira-a, enfia
 * a mão e tira a Pompom de dentro (INTRO, a coelha salta da cartola para o palco). Na luta (SHOW) segura a cruz dos
 * fios e, de tempos em tempos, ataca sozinho: agulhas do alto (círculo vermelho), um leque de cartas e um fio esticado
 * que varre o palco rente ao chão (pule). Quando a Pompom vira, ele dá um tranco nos fios (YANK); quando ela morre, os
 * fios se rompem, ele afunda no fosso e as cortinas fecham (FALL).
 */
public class TessalothEntity extends Entity
{
    public static final int RISE = 0, SHOW = 1, YANK = 2, FALL = 3, INTRO = 4;
    public static final int RISE_TICKS = 110, YANK_TICKS = 100, FALL_TICKS = 90;
    /** A cena da cartola (ticks dentro de INTRO). */
    public static final int CURTAIN_OPEN = 50, BOW_END = 75, HAT_OFF = 95, REACH = 120, POP = 125, HAT_BACK = 165, INTRO_TICKS = 185;
    public static final int NEEDLES = 1, CARDS = 2, SWEEP = 3;
    /** Duração do gesto de cada ataque; o golpe sai em GESTURE_HIT. */
    public static final int GESTURE = 40, GESTURE_HIT = 22;
    private static final int LONELY = 1200;

    private static final EntityDataAccessor<Integer> STAGE = SynchedEntityData.defineId(TessalothEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PUPPET = SynchedEntityData.defineId(TessalothEntity.class, EntityDataSerializers.INT);
    /** Qual ataque e o tick em que o gesto começou. */
    private static final EntityDataAccessor<Integer> ACTION = SynchedEntityData.defineId(TessalothEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> GESTURE_AT = SynchedEntityData.defineId(TessalothEntity.class, EntityDataSerializers.INT);

    private int age, stageStart, nextAttack = 140, lonely, lastAction;
    private @Nullable BlockPos stage;

    public TessalothEntity(EntityType<? extends TessalothEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
        noCulling = true;
    }

    /** Começa a subir do fosso, olhando para o palco (norte). */
    void rise(ServerLevel level, Vec3 at, BlockPos center)
    {
        stage = center;
        moveTo(at.x, at.y, at.z, 180f, 0f);
        level.addFreshEntity(this);
        level.playSound(null, center, SoundEvents.WARDEN_EMERGE, SoundSource.HOSTILE, 4f, 0.6f);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(STAGE, RISE);
        entityData.define(PUPPET, -1);
        entityData.define(ACTION, 0);
        entityData.define(GESTURE_AT, -1000);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (STAGE.equals(key))
            stageStart = age;
    }

    public int stage()
    {
        return entityData.get(STAGE);
    }

    public float stageTime(float partial)
    {
        return age + partial - stageStart;
    }

    public int action()
    {
        return entityData.get(ACTION);
    }

    /** Há quanto tempo começou o gesto do último ataque. */
    public float gestureTime(float partial)
    {
        return tickCount + partial - entityData.get(GESTURE_AT);
    }

    /** O quanto as cortinas estão abertas (0..1). */
    public float curtains(float partial)
    {
        float t = stageTime(partial);
        return switch (stage())
        {
            case RISE -> 0;
            case INTRO -> Math.min(1, t / CURTAIN_OPEN);
            case FALL -> Math.max(0, 1 - (t - 30) / 40f);
            default -> 1;
        };
    }

    public @Nullable PompomEntity puppet()
    {
        return level().getEntity(entityData.get(PUPPET)) instanceof PompomEntity p ? p : null;
    }

    /** O meio do palco no mundo (a posição do fosso é fixa em relação a ele, ver PuppetTheater.pit). */
    public Vec3 stageCenter()
    {
        return stage != null ? Vec3.atBottomCenterOf(stage.above()) : position().add(0, 4, -PuppetTheater.PIT_Z - 2);
    }

    /** Onde fica a cartola na mão esquerda durante o truque (de onde a Pompom sai e de onde as cartas voam). */
    public Vec3 hatInHand()
    {
        return position().add(-4, 11.5, -7.5);
    }

    private void stage(int s)
    {
        entityData.set(STAGE, s);
        stageStart = age;
    }

    void yank()
    {
        stage(YANK);
        boom(SoundEvents.WARDEN_ROAR, 4f, 0.8f);
    }

    void fall()
    {
        if (stage() == FALL)
            return;
        stage(FALL);
        boom(SoundEvents.WARDEN_DEATH, 5f, 0.6f);
        boom(SoundEvents.LEASH_KNOT_BREAK, 4f, 0.5f);
    }

    @Override
    public void tick()
    {
        super.tick();
        age++;
        if (!(level() instanceof ServerLevel server))
            return;
        if (stage == null)
            stage = BlockPos.containing(stageCenter()).below();
        int t = age - stageStart;
        if (server.getNearestPlayer(this, 48) == null)
        {
            if (++lonely > LONELY)
            {
                PompomEntity p = puppet();
                if (p != null)
                    p.discard();
                discard();
                return;
            }
        }
        else
            lonely = 0;
        // Um Tessaloth de uma luta anterior pode escapar da limpeza da entrada (chunk ainda escondido): o mais velho sai.
        if (tickCount % 10 == 0 && !server.getEntitiesOfClass(TessalothEntity.class, getBoundingBox().inflate(64), o -> o != this && o.age < age).isEmpty())
        {
            PompomEntity p = puppet();
            if (p != null)
                p.discard();
            discard();
            return;
        }
        switch (stage())
        {
            case RISE -> {
                if (t % 20 == 0)
                    boom(SoundEvents.WARDEN_HEARTBEAT, 3f, 0.5f);
                if (t >= RISE_TICKS)
                {
                    stage(INTRO);
                    boom(SoundEvents.NOTE_BLOCK_BELL.value(), 4f, 0.5f);
                }
            }
            case INTRO -> intro(server, t);
            case SHOW, YANK -> {
                if (stage() == YANK && t >= YANK_TICKS)
                    stage(SHOW);
                if (puppet() == null && age > 60)
                    fall();
                attacks(server);
            }
            case FALL -> {
                if (t % 6 == 0 && t < FALL_TICKS)
                    server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 8 - t * 0.08, getZ(), 20, 2, 3, 2, 0.02);
                // Fica afundado no fosso: as cortinas (que ele desenha) continuam fechadas até o jogador sair.
            }
        }
    }

    /** As cortinas abrem e ele tira a Pompom da cartola. */
    private void intro(ServerLevel server, int t)
    {
        switch (t)
        {
            case 5 -> boom(SoundEvents.WOOL_PLACE, 4f, 0.5f);
            case CURTAIN_OPEN -> boom(SoundEvents.NOTE_BLOCK_CHIME.value(), 4f, 0.7f);
            case BOW_END -> boom(SoundEvents.EVOKER_AMBIENT, 4f, 0.5f);
            case REACH -> boom(SoundEvents.BUNDLE_REMOVE_ONE, 4f, 0.6f);
            case POP -> {
                Vec3 hat = hatInHand();
                PompomEntity p = ModEntities.POMPOM.get().create(server);
                if (p != null)
                {
                    p.pop(server, hat, stageCenter(), this);
                    entityData.set(PUPPET, p.getId());
                }
                server.sendParticles(ParticleTypes.FIREWORK, hat.x, hat.y, hat.z, 60, 0.6, 0.6, 0.6, 0.25);
                server.sendParticles(ParticleTypes.POOF, hat.x, hat.y, hat.z, 30, 0.5, 0.5, 0.5, 0.05);
                boom(SoundEvents.FIREWORK_ROCKET_TWINKLE, 4f, 1f);
                boom(SoundEvents.PLAYER_LEVELUP, 3f, 0.5f);
            }
            default -> {}
        }
        if (t >= INTRO_TICKS)
            stage(SHOW);
    }

    /** Os ataques dele mesmo, um de cada vez, alternando. */
    private void attacks(ServerLevel server)
    {
        int g = tickCount - entityData.get(GESTURE_AT);
        if (g == GESTURE_HIT)
            strike(server, action());
        if (g < GESTURE || stage() != SHOW || --nextAttack > 0)
            return;
        List<Player> players = targets(server);
        if (players.isEmpty())
            return;
        int a;
        do a = 1 + random.nextInt(3); while (a == lastAction);
        lastAction = a;
        entityData.set(ACTION, a);
        entityData.set(GESTURE_AT, tickCount);
        PompomEntity p = puppet();
        nextAttack = (p != null && p.bizarre() ? 60 : 90) + random.nextInt(40);
        switch (a)
        {
            case NEEDLES -> {
                for (Player pl : players)
                    for (int i = 0; i < 6; i++)
                        TheaterPropEntity.make(server, TheaterPropEntity.Kind.NEEDLE,
                                pl.position().add(pl.getDeltaMovement().scale(i == 0 ? 8 : 0)).add(i == 0 ? 0 : random.nextGaussian() * 3, 0, i == 0 ? 0 : random.nextGaussian() * 3), this, Vec3.ZERO);
                boom(SoundEvents.EVOKER_PREPARE_ATTACK, 4f, 0.6f);
            }
            case CARDS -> boom(SoundEvents.BOOK_PAGE_TURN, 4f, 0.5f);
            case SWEEP -> boom(SoundEvents.CROSSBOW_LOADING_MIDDLE, 4f, 0.4f);
            default -> {}
        }
    }

    private void strike(ServerLevel server, int action)
    {
        List<Player> players = targets(server);
        switch (action)
        {
            case CARDS -> {
                // Um leque de sete cartas para cada jogador, atiradas da mão esquerda.
                Vec3 from = hatInHand();
                for (Player pl : players)
                {
                    Vec3 way = pl.getBoundingBox().getCenter().subtract(from).normalize().scale(0.95);
                    int fan = puppet() != null && puppet().bizarre() ? 6 : 4;
                        for (int i = -fan; i <= fan; i++)
                            TheaterPropEntity.make(server, TheaterPropEntity.Kind.CARD, from, this, way.yRot(i * 0.1f));
                }
                boom(SoundEvents.PLAYER_ATTACK_SWEEP, 4f, 1.4f);
            }
            case SWEEP -> {
                // O fio corre de um lado ao outro do palco, na direção de um dos jogadores.
                Vec3 c = stageCenter();
                Vec3 to = players.isEmpty() ? new Vec3(0, 0, -1) : players.get(0).position().subtract(c).multiply(1, 0, 1);
                Vec3 dir = to.lengthSqr() < 1 ? new Vec3(0, 0, -1) : to.normalize();
                TheaterPropEntity.make(server, TheaterPropEntity.Kind.STRING, c, this, dir);
                // Rasgada a Pompom, vêm dois fios cruzados.
                if (puppet() != null && puppet().bizarre())
                    TheaterPropEntity.make(server, TheaterPropEntity.Kind.STRING, c, this, new Vec3(-dir.z, 0, dir.x));
                boom(SoundEvents.CROSSBOW_SHOOT, 4f, 0.4f);
            }
            default -> {}
        }
    }

    private List<Player> targets(ServerLevel server)
    {
        return server.getEntitiesOfClass(Player.class, new AABB(blockPosition()).inflate(40), p -> p.isAlive() && !p.isSpectator() && !p.isCreative());
    }

    void boom(SoundEvent sound, float volume, float pitch)
    {
        level().playSound(null, getX(), getY() + 8, getZ(), sound, SoundSource.HOSTILE, volume, pitch);
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 160 * 160;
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

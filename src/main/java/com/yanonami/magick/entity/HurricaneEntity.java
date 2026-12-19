package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.EarthFx;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Furacão do Ar. Enquanto o mago segura o botão, o furacão gira na frente dele, crescendo; ao
 * soltar, é lançado para a frente, correndo pelo chão. Quem ele pega gira em volta dele, subindo,
 * levando dano; no fim (ou depois de um tempo girando) é arremessado para longe.
 */
public class HurricaneEntity extends Entity
{
    public static final float MIN_SIZE = 0.6f, MAX_SIZE = 3.2f;
    /** Quanto cresce por tick segurando o botão (do mínimo ao máximo em uns 5 s). */
    public static final float GROWTH = (MAX_SIZE - MIN_SIZE) / 100f;
    /** Ticks para o furacão sair dos pés do mago até o lugar à frente dele. */
    public static final float BIRTH_TICKS = 14f;
    private static final double SPEED = 0.42;
    /** Ticks que alguém fica girando antes de ser arremessado. */
    private static final int SPIN_TICKS = 60;
    private static final int DAMAGE_INTERVAL = 10;

    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(HurricaneEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> SIZE = SynchedEntityData.defineId(HurricaneEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> LAUNCHED = SynchedEntityData.defineId(HurricaneEntity.class, EntityDataSerializers.BOOLEAN);

    /** Servidor: quem está girando (id → [ângulo, altura, ticks girando]). */
    private final Map<Integer, double[]> caught = new HashMap<>();
    /** Servidor: quem já foi arremessado não é pego de novo. */
    private final Set<Integer> released = new HashSet<>();
    private Vec3 direction = Vec3.ZERO;
    private int life;
    private int launchedTicks;

    public HurricaneEntity(EntityType<? extends HurricaneEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public HurricaneEntity(Level level, Player owner)
    {
        this(ModEntities.HURRICANE.get(), level);
        entityData.set(OWNER, owner.getId());
        Vec3 pos = heldPosition(owner, MIN_SIZE, 1f, 0);
        setPos(pos.x, pos.y, pos.z);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(OWNER, -1);
        entityData.define(SIZE, MIN_SIZE);
        entityData.define(LAUNCHED, false);
    }

    public @Nullable Player owner()
    {
        return level().getEntity(entityData.get(OWNER)) instanceof Player player ? player : null;
    }

    public float size()
    {
        return entityData.get(SIZE);
    }

    public boolean isLaunched()
    {
        return entityData.get(LAUNCHED);
    }

    public static float height(float size)
    {
        return size * 2.3f;
    }

    /** Raio do funil na altura t (0 = chão, 1 = topo): fino embaixo, largo em cima. */
    public static float radius(float size, float t)
    {
        return size * (0.22f + 0.75f * (float) Math.pow(t, 1.5));
    }

    /**
     * Onde o furacão fica enquanto o mago o segura: nasce nos pés dele e, nos primeiros instantes,
     * vai saindo para a frente; depois fica à frente, mais longe quanto maior ele está.
     *  age ticks desde que o furacão nasceu
     */
    public static Vec3 heldPosition(Player owner, float size, float partialTick, float age)
    {
        float yaw = Mth.lerp(partialTick, owner.yRotO, owner.getYRot()) * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        float out = Mth.clamp(age / BIRTH_TICKS, 0f, 1f);
        out = out * out * (3 - 2 * out);
        Vec3 at = owner.getPosition(partialTick).add(forward.scale(out * (1.3 + size * 0.6)));
        return new Vec3(at.x, groundY(owner.level(), at.x, at.y + 1, at.z, owner.getY()), at.z);
    }

    /** Altura do chão embaixo de (x, y, z), procurando alguns blocos; se não houver, fica em "fallback". */
    private static double groundY(Level level, double x, double y, double z, double fallback)
    {
        BlockPos ground = EarthFx.findGround(level, BlockPos.containing(x, y, z), 1, 4);
        return ground == null ? fallback : ground.getY() + 1;
    }

    /** Servidor: o mago segurou mais um tick: o furacão cresce. */
    public void grow()
    {
        entityData.set(SIZE, Math.min(MAX_SIZE, size() + GROWTH));
    }

    /** Servidor: o mago soltou o botão. */
    public void launch(Vec3 direction)
    {
        this.direction = direction;
        // Furacão maior anda mais tempo.
        life = 50 + (int) (size() * 25);
        entityData.set(LAUNCHED, true);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 1.2f, 1.4f);
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.ELYTRA_FLYING, SoundSource.PLAYERS, 0.5f, 1.6f);
    }

    @Override
    public void tick()
    {
        super.tick();
        float size = size();
        if (!isLaunched())
        {
            Player owner = owner();
            if (owner == null || !owner.isAlive())
            {
                if (!level().isClientSide)
                    dissipate();
                return;
            }
            Vec3 pos = heldPosition(owner, size, 1f, tickCount);
            setPos(pos.x, pos.y, pos.z);
            if (!level().isClientSide)
            {
                // Já pega quem encostar enquanto está sendo conjurado.
                direction = Vec3.directionFromRotation(0, owner.getYRot());
                catchNearby(size);
            }
            // Sem ninguém segurando por muito tempo (o feitiço acabou sem lançar): some.
            if (!level().isClientSide && tickCount > 20 * 60)
                dissipate();
        }
        else if (!level().isClientSide)
        {
            launchedTicks++;
            Vec3 next = position().add(direction.scale(SPEED));
            double y = groundY(level(), next.x, getY() + 1, next.z, getY());
            setPos(next.x, y, next.z);
            catchNearby(size);
            if (launchedTicks >= life)
            {
                dissipate();
                return;
            }
        }

        if (level().isClientSide)
        {
            clientParticles(size);
            return;
        }
        spin(size);
        if (tickCount % 25 == 0)
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.PHANTOM_FLAP, SoundSource.PLAYERS, 0.4f + size * 0.2f, 0.5f);
    }

    /** Pega quem encostar no funil (menos o dono), segurado ou lançado. */
    private void catchNearby(float size)
    {
        float r = radius(size, 0.5f) + 0.3f;
        AABB box = new AABB(getX() - r, getY() - 0.5, getZ() - r, getX() + r, getY() + height(size) * 0.7, getZ() + r);
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, box, e -> e.isAlive() && !e.isSpectator()
                && e != owner() && !caught.containsKey(e.getId()) && !released.contains(e.getId())
                && !(e instanceof Player p && p.isCreative())))
        {
            Vec3 rel = victim.position().subtract(position());
            caught.put(victim.getId(), new double[]{Math.atan2(rel.z, rel.x), Math.max(0, victim.getY() - getY()), 0});
            level().playSound(null, victim.getX(), victim.getY(), victim.getZ(), SoundEvents.PHANTOM_SWOOP, SoundSource.PLAYERS, 1f, 1.3f);
        }
    }

    /** Quem foi pego gira em volta do funil, subindo, e leva dano de tempos em tempos. */
    private void spin(float size)
    {
        float height = height(size);
        caught.entrySet().removeIf(entry -> {
            Entity e = level().getEntity(entry.getKey());
            if (!(e instanceof LivingEntity victim) || !victim.isAlive() || victim.distanceToSqr(this) > 100)
                return true;
            double[] s = entry.getValue();
            s[0] += 0.5;                                  // ângulo
            s[1] = Math.min(s[1] + 0.09, height * 0.7);   // altura
            s[2]++;                                       // ticks girando
            if (s[2] > SPIN_TICKS)
            {
                fling(victim);
                return true;
            }
            float r = radius(size, (float) (s[1] / height)) * 0.75f + 0.3f;
            Vec3 goal = position().add(Math.cos(s[0]) * r, s[1], Math.sin(s[0]) * r);
            victim.setDeltaMovement(goal.subtract(victim.position()).scale(0.55));
            victim.fallDistance = 0;
            victim.hurtMarked = true;
            if (!(victim instanceof Player))
            {
                victim.setYRot(victim.getYRot() + 30);
                victim.yBodyRot = victim.getYRot();
                victim.yHeadRot = victim.getYRot();
            }
            if ((int) s[2] % DAMAGE_INTERVAL == 0)
                victim.hurt(damageSources().indirectMagic(this, owner()), 1f + size * 0.45f);
            return false;
        });
    }

    /** Arremessado para fora do funil, para cima e para longe. */
    private void fling(LivingEntity victim)
    {
        Vec3 out = victim.position().subtract(position());
        out = new Vec3(out.x, 0, out.z);
        out = out.lengthSqr() < 1e-4 ? direction : out.normalize();
        victim.setDeltaMovement(out.scale(0.9).add(direction.scale(0.4)).add(0, 0.55, 0));
        victim.fallDistance = 0;
        victim.hurtMarked = true;
        released.add(victim.getId());
    }

    /** O vento perde força: solta todo mundo e se desfaz em nuvens. */
    public void dissipate()
    {
        for (int id : caught.keySet())
            if (level().getEntity(id) instanceof LivingEntity victim && victim.isAlive())
                fling(victim);
        caught.clear();
        if (level() instanceof ServerLevel server)
        {
            float size = size();
            server.sendParticles(ParticleTypes.CLOUD, getX(), getY() + height(size) * 0.5, getZ(), 30,
                    size * 0.5, height(size) * 0.3, size * 0.5, 0.05);
            SpellFx.impact(server, SpellElement.AIR, position().add(0, 0.5, 0), 0.6f + size * 0.2f);
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.PHANTOM_FLAP, SoundSource.PLAYERS, 1f, 1.4f);
        }
        discard();
    }

    /** Cliente: nuvens girando no funil e poeira do chão sendo levantada. */
    private void clientParticles(float size)
    {
        float height = height(size);
        for (int i = 0; i < 2 + (int) size; i++)
        {
            float t = random.nextFloat();
            float a = random.nextFloat() * Mth.TWO_PI;
            float r = radius(size, t);
            double x = getX() + Mth.cos(a) * r, z = getZ() + Mth.sin(a) * r;
            // Velocidade tangente: as nuvens giram em volta do funil.
            level().addParticle(ParticleTypes.CLOUD, x, getY() + t * height, z, -Mth.sin(a) * 0.25, 0.04, Mth.cos(a) * 0.25);
        }
        if (random.nextInt(2) == 0)
            level().addParticle(SpellFx.mote(SpellElement.AIR, 1f), getX() + (random.nextDouble() - 0.5) * size,
                    getY() + random.nextDouble() * height, getZ() + (random.nextDouble() - 0.5) * size, 0, 0.05, 0);
        BlockPos below = BlockPos.containing(getX(), getY() - 0.5, getZ());
        BlockState ground = level().getBlockState(below);
        if (!ground.isAir())
            for (int i = 0; i < 2; i++)
            {
                float a = random.nextFloat() * Mth.TWO_PI;
                float r = radius(size, 0) * 1.5f;
                level().addParticle(EarthFx.dust(ground), getX() + Mth.cos(a) * r, getY() + 0.1, getZ() + Mth.sin(a) * r,
                        -Mth.sin(a) * 0.3, 0.25, Mth.cos(a) * 0.3);
            }
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    /** O funil é bem maior que a caixa da entidade: não some da tela quando só o pé sai do quadro. */
    @Override
    public AABB getBoundingBoxForCulling()
    {
        float s = size();
        return new AABB(getX() - s, getY(), getZ() - s, getX() + s, getY() + height(s), getZ() + s);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 128 * 128;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        discard();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return new ClientboundAddEntityPacket(this);
    }
}

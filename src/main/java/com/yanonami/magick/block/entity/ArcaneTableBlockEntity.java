package com.yanonami.magick.block.entity;

import com.yanonami.magick.registry.ModBlockEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Mesa Arcana: guarda os itens colocados em cima (que flutuam) e, quando eles formam uma receita
 * de {@link SpellRecipes}, faz o ritual do elemento e cria a página, que fica flutuando até ser pega.
 */
public class ArcaneTableBlockEntity extends BlockEntity
{
    public static final int MAX_ITEMS = 6;
    /** Duração do ritual em ticks (3 segundos). */
    public static final int RITUAL_TICKS = 60;
    /** Altura (em blocos, a partir do pé do bloco) onde os itens flutuam. */
    public static final double FLOAT_HEIGHT = 1.4;

    private final List<ItemStack> items = new ArrayList<>();
    private ItemStack result = ItemStack.EMPTY;
    /** Ticks desde o início do ritual; -1 sem ritual. */
    private int ritualTicks = -1;
    private @Nullable SpellElement ritualElement;
    /** Só no servidor: a receita do ritual em andamento. */
    private @Nullable SpellRecipes.Recipe ritualRecipe;
    /** Só no cliente: relógio para as animações. */
    private int clientTicks;

    public ArcaneTableBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.ARCANE_TABLE.get(), pos, state);
    }

    public List<ItemStack> getItems()
    {
        return Collections.unmodifiableList(items);
    }

    public ItemStack getResult()
    {
        return result;
    }

    public boolean isRitualActive()
    {
        return ritualTicks >= 0;
    }

    public int getRitualTicks()
    {
        return ritualTicks;
    }

    public int getClientTicks()
    {
        return clientTicks;
    }

    public boolean canAddItem()
    {
        return !isRitualActive() && result.isEmpty() && items.size() < MAX_ITEMS;
    }

    public Vec3 floatCenter()
    {
        return Vec3.atBottomCenterOf(worldPosition).add(0, FLOAT_HEIGHT, 0);
    }

    /** Coloca um item (uma unidade) na mesa e começa o ritual se os itens formarem uma receita. */
    public void addItem(ItemStack stack)
    {
        items.add(stack);
        SpellRecipes.find(items).ifPresent(recipe -> {
            ritualRecipe = recipe;
            ritualElement = recipe.element();
            ritualTicks = 0;
            if (level != null)
                ritualElement.playRitualStart(level, floatCenter());
        });
        changed();
    }

    public ItemStack removeLastItem()
    {
        if (items.isEmpty() || isRitualActive())
            return ItemStack.EMPTY;
        ItemStack removed = items.remove(items.size() - 1);
        changed();
        return removed;
    }

    public ItemStack takeResult()
    {
        ItemStack taken = result;
        result = ItemStack.EMPTY;
        changed();
        return taken;
    }

    public void dropContents()
    {
        if (level == null)
            return;
        for (ItemStack stack : items)
            Containers.dropItemStack(level, worldPosition.getX() + 0.5, worldPosition.getY() + 1.1, worldPosition.getZ() + 0.5, stack);
        if (!result.isEmpty())
            Containers.dropItemStack(level, worldPosition.getX() + 0.5, worldPosition.getY() + 1.1, worldPosition.getZ() + 0.5, result);
        items.clear();
        result = ItemStack.EMPTY;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ArcaneTableBlockEntity table)
    {
        if (!table.isRitualActive())
            return;
        if (table.ritualRecipe == null)
            table.ritualRecipe = SpellRecipes.find(table.items).orElse(null);
        if (table.ritualRecipe == null)
        {
            // Os itens não formam mais uma receita (não deveria acontecer): cancela.
            table.ritualTicks = -1;
            table.changed();
            return;
        }
        if (++table.ritualTicks >= RITUAL_TICKS)
        {
            table.items.clear();
            table.result = table.ritualRecipe.result().copy();
            SpellElement element = table.ritualRecipe.element();
            table.ritualTicks = -1;
            table.ritualRecipe = null;
            table.ritualElement = null;
            if (level instanceof ServerLevel server)
            {
                element.finishRitual(server, table.floatCenter());
                // Quem está perto ganha Afinidade por criar a página.
                for (net.minecraft.server.level.ServerPlayer p : server.getEntitiesOfClass(net.minecraft.server.level.ServerPlayer.class, new AABB(pos).inflate(8)))
                    com.yanonami.magick.skill.Skills.addAffinity(p, 15f);
            }
            table.changed();
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, ArcaneTableBlockEntity table)
    {
        table.clientTicks++;
        Vec3 center = table.floatCenter();
        if (table.isRitualActive())
        {
            table.ritualTicks = Math.min(table.ritualTicks + 1, RITUAL_TICKS);
            if (table.ritualElement != null)
                table.ritualElement.ritualParticles(level, center, table.ritualTicks / (float) RITUAL_TICKS, level.random);
        }
        else if ((!table.items.isEmpty() || !table.result.isEmpty()) && level.random.nextInt(6) == 0)
        {
            level.addParticle(ParticleTypes.ENCHANT, center.x + (level.random.nextDouble() - 0.5),
                    center.y + 0.6, center.z + (level.random.nextDouble() - 0.5), 0, -0.6, 0);
        }
    }

    private void changed()
    {
        setChanged();
        if (level != null && !level.isClientSide)
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }

    @Override
    protected void saveAdditional(CompoundTag tag)
    {
        super.saveAdditional(tag);
        ListTag list = new ListTag();
        for (ItemStack stack : items)
            list.add(stack.save(new CompoundTag()));
        tag.put("Items", list);
        tag.put("Result", result.save(new CompoundTag()));
        tag.putInt("RitualTicks", ritualTicks);
        tag.putInt("RitualElement", ritualElement == null ? -1 : ritualElement.ordinal());
    }

    @Override
    public void load(CompoundTag tag)
    {
        super.load(tag);
        items.clear();
        ListTag list = tag.getList("Items", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++)
            items.add(ItemStack.of(list.getCompound(i)));
        result = ItemStack.of(tag.getCompound("Result"));
        int ticks = tag.contains("RitualTicks") ? tag.getInt("RitualTicks") : -1;
        // No cliente, mantém a contagem local se o ritual já estava rodando.
        if (ticks < 0 || ritualTicks < 0)
            ritualTicks = ticks;
        int element = tag.getInt("RitualElement");
        ritualElement = element >= 0 && element < SpellElement.values().length ? SpellElement.values()[element] : null;
        ritualRecipe = null;
    }

    @Override
    public CompoundTag getUpdateTag()
    {
        return saveWithoutMetadata();
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket()
    {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public AABB getRenderBoundingBox()
    {
        return new AABB(worldPosition).inflate(1);
    }
}

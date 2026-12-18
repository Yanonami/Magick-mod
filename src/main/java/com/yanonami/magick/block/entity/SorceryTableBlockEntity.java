package com.yanonami.magick.block.entity;

import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.SimpleContainer;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/** Guarda o livro colocado sobre a mesa (só existe na metade MAIN). */
public class SorceryTableBlockEntity extends BlockEntity
{
    private ItemStack book = ItemStack.EMPTY;
    private @Nullable SimpleContainer pages;

    public SorceryTableBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.SORCERY_TABLE.get(), pos, state);
    }

    public ItemStack getBook()
    {
        return book;
    }

    public void setBook(ItemStack stack)
    {
        book = stack;
        pages = null;
        changed();
    }

    public ItemStack removeBook()
    {
        ItemStack removed = book;
        book = ItemStack.EMPTY;
        pages = null;
        changed();
        return removed;
    }

    /**
     * As páginas do livro como inventário, compartilhado por todos que abrirem a tela ao mesmo tempo.
     * Toda mudança é gravada de volta no NBT do livro. Trocar ou tirar o livro cria um novo,
     * e telas abertas com o antigo se fecham.
     */
    public SimpleContainer getPageContainer()
    {
        if (pages == null)
        {
            SimpleContainer container = new SimpleContainer(SpellbookData.SLOTS)
            {
                @Override
                public int getMaxStackSize()
                {
                    return 1;
                }
            };
            NonNullList<ItemStack> stored = SpellbookData.getPages(book);
            for (int i = 0; i < stored.size(); i++)
                container.setItem(i, stored.get(i));
            container.addListener(changed -> savePages(container));
            pages = container;
        }
        return pages;
    }

    private void savePages(SimpleContainer container)
    {
        if (container != pages || book.isEmpty())
            return;
        NonNullList<ItemStack> list = NonNullList.withSize(SpellbookData.SLOTS, ItemStack.EMPTY);
        for (int i = 0; i < list.size(); i++)
            list.set(i, container.getItem(i));
        SpellbookData.setPages(book, list);
        changed();
    }

    /** Chamar depois de mudar o NBT do livro diretamente, para salvar e enviar aos clientes. */
    public void markBookChanged()
    {
        changed();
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
        // Sempre grava a chave, mesmo vazia, para o cliente também saber quando o livro saiu.
        tag.put("Book", book.save(new CompoundTag()));
    }

    @Override
    public void load(CompoundTag tag)
    {
        super.load(tag);
        book = tag.contains("Book") ? ItemStack.of(tag.getCompound("Book")) : ItemStack.EMPTY;
        pages = null;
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

package com.yanonami.magick.menu;

import com.yanonami.magick.block.entity.SorceryTableBlockEntity;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.registry.ModMenus;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Tela do livro de magias aberta na mesa: 20 espaços de página em anel e o inventário do jogador.
 * Os 3 primeiros espaços são livres; os outros são desbloqueados em ordem, clicando neles,
 * por quem tiver o nível de XP exigido. Cada tipo de página só pode estar uma vez no livro.
 */
public class SpellbookMenu extends AbstractContainerMenu
{
    /** Centro e raio do anel de espaços na tela (precisa bater com a textura da GUI). */
    public static final int RING_CX = 88;
    public static final int RING_CY = 80;
    public static final int RING_RADIUS = 62;
    public static final int INVENTORY_Y = 171;

    private static final int PLAYER_START = SpellbookData.SLOTS;
    private static final int PLAYER_END = PLAYER_START + 36;

    private final Container pages;
    private final ContainerData data;
    /** Só existe no servidor. */
    private final @Nullable SorceryTableBlockEntity table;

    /** Cliente. */
    public SpellbookMenu(int id, Inventory inventory, FriendlyByteBuf buf)
    {
        this(id, inventory, new SimpleContainer(SpellbookData.SLOTS), new SimpleContainerData(1), null);
    }

    /** Servidor. */
    public SpellbookMenu(int id, Inventory inventory, SorceryTableBlockEntity table)
    {
        this(id, inventory, table.getPageContainer(), new ContainerData()
        {
            @Override
            public int get(int index)
            {
                return SpellbookData.getUnlocked(table.getBook());
            }

            @Override
            public void set(int index, int value) {}

            @Override
            public int getCount()
            {
                return 1;
            }
        }, table);
    }

    private SpellbookMenu(int id, Inventory inventory, Container pages, ContainerData data,
                          @Nullable SorceryTableBlockEntity table)
    {
        super(ModMenus.SPELLBOOK.get(), id);
        checkContainerSize(pages, SpellbookData.SLOTS);
        this.pages = pages;
        this.data = data;
        this.table = table;
        addDataSlots(data);

        for (int i = 0; i < SpellbookData.SLOTS; i++)
        {
            double angle = Math.toRadians(-90 + i * (360.0 / SpellbookData.SLOTS));
            int x = (int) Math.round(RING_CX + RING_RADIUS * Math.cos(angle)) - 8;
            int y = (int) Math.round(RING_CY + RING_RADIUS * Math.sin(angle)) - 8;
            addSlot(new PageSlot(this, pages, i, x, y));
        }
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, INVENTORY_Y + row * 18));
        for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col, 8 + col * 18, INVENTORY_Y + 58));
    }

    public int getUnlocked()
    {
        return Math.max(SpellbookData.FREE_SLOTS, data.get(0));
    }

    public boolean isLocked(int slot)
    {
        return slot >= getUnlocked();
    }

    /** O livro já tem uma página desse tipo em algum espaço diferente de exceptSlot (-1 = nenhum). */
    public boolean hasPage(Item page, int exceptSlot)
    {
        for (int i = 0; i < pages.getContainerSize(); i++)
            if (i != exceptSlot && pages.getItem(i).is(page))
                return true;
        return false;
    }

    /** No servidor: o livro continua na mesa e é o mesmo de quando a tela abriu. */
    private boolean bookPresent()
    {
        return table == null
                || (!table.isRemoved() && !table.getBook().isEmpty() && table.getPageContainer() == pages);
    }

    @Override
    public boolean stillValid(Player player)
    {
        return table == null
                || (bookPresent() && player.distanceToSqr(table.getBlockPos().getCenter()) <= 64.0);
    }

    /** Botão = clicar num espaço bloqueado. Desbloqueia se for o próximo e o jogador tiver o nível. */
    @Override
    public boolean clickMenuButton(Player player, int slot)
    {
        if (table == null || !bookPresent() || slot != getUnlocked() || slot >= SpellbookData.SLOTS)
            return false;
        if (!player.getAbilities().instabuild && player.experienceLevel < SpellbookData.requiredLevel(slot))
            return false;
        SpellbookData.setUnlocked(table.getBook(), slot + 1);
        table.markBookChanged();
        player.level().playSound(null, table.getBlockPos(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.BLOCKS, 1f, 1.2f);
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index)
    {
        Slot slot = slots.get(index);
        if (!slot.hasItem())
            return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        if (index < PLAYER_START)
        {
            if (!moveItemStackTo(stack, PLAYER_START, PLAYER_END, true))
                return ItemStack.EMPTY;
        }
        else if (!(stack.getItem() instanceof SpellPageItem) || !moveItemStackTo(stack, 0, PLAYER_START, false))
        {
            return ItemStack.EMPTY;
        }
        if (stack.isEmpty())
            slot.setByPlayer(ItemStack.EMPTY);
        else
            slot.setChanged();
        return original;
    }

    /** Espaço de página: só aceita páginas, uma por espaço, e só se estiver desbloqueado. */
    public static class PageSlot extends Slot
    {
        private final SpellbookMenu menu;

        public PageSlot(SpellbookMenu menu, Container container, int index, int x, int y)
        {
            super(container, index, x, y);
            this.menu = menu;
        }

        public boolean isLocked()
        {
            return menu.isLocked(getContainerSlot());
        }

        /** Só páginas, só em espaço desbloqueado e só se o livro ainda não tiver uma página igual. */
        @Override
        public boolean mayPlace(ItemStack stack)
        {
            return stack.getItem() instanceof SpellPageItem && !isLocked() && menu.bookPresent()
                    && !menu.hasPage(stack.getItem(), getContainerSlot());
        }

        @Override
        public boolean mayPickup(Player player)
        {
            return menu.bookPresent();
        }

        @Override
        public int getMaxStackSize()
        {
            return 1;
        }
    }
}

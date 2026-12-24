package com.yanonami.magick.menu;

import com.yanonami.magick.jewel.JewelBonuses;
import com.yanonami.magick.jewel.JewelData;
import com.yanonami.magick.jewel.JewelItem;
import com.yanonami.magick.jewel.JewelKind;
import com.yanonami.magick.registry.ModMenus;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * Tela das joias: 2 anéis, 1 colar e 2 braceletes, mais o inventário. No servidor os espaços escrevem direto no NBT
 * do jogador ({@link JewelData}) e refazem os bônus a cada mudança.
 */
public class JewelMenu extends AbstractContainerMenu
{
    /** Posição de cada espaço de joia na tela (precisa bater com {@code JewelScreen}). */
    public static final int[][] POS = {{24, 20}, {136, 20}, {80, 8}, {24, 62}, {136, 62}};
    public static final int INVENTORY_Y = 108;

    /** Cliente. */
    public JewelMenu(int id, Inventory inventory, FriendlyByteBuf buf)
    {
        this(id, inventory, new SimpleContainer(JewelData.SLOTS));
    }

    /** Servidor. */
    public JewelMenu(int id, Inventory inventory, ServerPlayer owner)
    {
        this(id, inventory, worn(owner));
    }

    private JewelMenu(int id, Inventory inventory, Container jewels)
    {
        super(ModMenus.JEWELS.get(), id);
        for (int i = 0; i < JewelData.SLOTS; i++)
        {
            JewelKind kind = JewelKind.ofSlot(i);
            addSlot(new Slot(jewels, i, POS[i][0], POS[i][1])
            {
                @Override
                public boolean mayPlace(ItemStack stack)
                {
                    return stack.getItem() instanceof JewelItem j && j.kind == kind;
                }

                @Override
                public int getMaxStackSize()
                {
                    return 1;
                }
            });
        }
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, INVENTORY_Y + row * 18));
        for (int col = 0; col < 9; col++)
            addSlot(new Slot(inventory, col, 8 + col * 18, INVENTORY_Y + 58));
    }

    /** Um contêiner que lê e grava as joias no NBT do jogador. */
    private static Container worn(ServerPlayer p)
    {
        SimpleContainer c = new SimpleContainer(JewelData.SLOTS);
        for (int i = 0; i < JewelData.SLOTS; i++)
            c.setItem(i, JewelData.get(p, i));
        c.addListener(changed -> {
            for (int i = 0; i < JewelData.SLOTS; i++)
                JewelData.set(p, i, changed.getItem(i));
            JewelBonuses.refresh(p);
        });
        return c;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index)
    {
        Slot slot = slots.get(index);
        if (!slot.hasItem())
            return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), copy = stack.copy();
        if (index < JewelData.SLOTS)
        {
            if (!moveItemStackTo(stack, JewelData.SLOTS, slots.size(), true))
                return ItemStack.EMPTY;
        }
        else
        {
            boolean moved = false;
            for (int i = 0; i < JewelData.SLOTS && !moved; i++)
                if (!slots.get(i).hasItem() && slots.get(i).mayPlace(stack))
                    moved = moveItemStackTo(stack, i, i + 1, false);
            if (!moved)
                return ItemStack.EMPTY;
        }
        if (stack.isEmpty())
            slot.setByPlayer(ItemStack.EMPTY);
        else
            slot.setChanged();
        return copy;
    }

    @Override
    public boolean stillValid(Player player)
    {
        return player.isAlive();
    }
}

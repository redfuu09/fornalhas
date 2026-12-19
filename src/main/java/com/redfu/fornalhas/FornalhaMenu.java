package com.redfu.fornalhas;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FornalhaMenu extends AbstractContainerMenu {
    public final ContainerData data;

    public FornalhaMenu(int id, Inventory inventory, Integer tier) {
        this(id, inventory, new SimpleContainer(3), new SimpleContainerData(4));
    }

    public FornalhaMenu(int id, Inventory inventory, Container container, ContainerData data) {
        super(FornalhasMod.FURNACE_MENU, id);
        this.data = data;
        addSlot(new Slot(container, 0, 56, 17) {
            @Override public boolean mayPlace(ItemStack stack) { return !isFuel(stack); }
        });
        addSlot(new Slot(container, 1, 56, 53) {
            @Override public boolean mayPlace(ItemStack stack) { return isFuel(stack); }
        });
        addSlot(new Slot(container, 2, 116, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });
        addStandardInventorySlots(inventory, 8, 84);
        addDataSlots(data);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            if (index < 3) {
                if (!moveItemStackTo(stack, 3, 39, true)) return ItemStack.EMPTY;
            } else if (isFuel(stack)) {
                if (!moveItemStackTo(stack, 1, 2, false)) return ItemStack.EMPTY;
            } else {
                if (!moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
            else slot.setChanged();
        }
        return result;
    }

    public static boolean isFuel(ItemStack stack) {
        return stack.has(net.minecraft.core.component.DataComponents.COOKING_FUEL)
                || stack.is(net.minecraft.world.item.Items.COAL)
                || stack.is(net.minecraft.world.item.Items.CHARCOAL)
                || stack.is(net.minecraft.world.item.Items.COAL_BLOCK)
                || stack.is(net.minecraft.world.item.Items.LAVA_BUCKET)
                || stack.is(net.minecraft.world.item.Items.BLAZE_ROD);
    }

    @Override
    public boolean stillValid(Player player) { return true; }
}

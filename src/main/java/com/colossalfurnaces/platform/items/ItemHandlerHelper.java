package com.colossalfurnaces.platform.items;

import net.minecraft.world.item.ItemStack;

/** Helpers over {@link IItemHandler}. */
public final class ItemHandlerHelper {
    private ItemHandlerHelper() {
    }

    /** Inserts into every slot in turn; returns what did not fit. */
    public static ItemStack insertItem(IItemHandler destination, ItemStack stack, boolean simulate) {
        if (destination == null || stack.isEmpty()) {
            return stack;
        }
        ItemStack remaining = stack;
        for (int slot = 0; slot < destination.getSlots() && !remaining.isEmpty(); slot++) {
            remaining = destination.insertItem(slot, remaining, simulate);
        }
        return remaining;
    }

    public static ItemStack copyStackWithSize(ItemStack stack, int size) {
        return size <= 0 ? ItemStack.EMPTY : stack.copyWithCount(size);
    }
}

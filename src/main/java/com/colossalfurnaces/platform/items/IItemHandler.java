package com.colossalfurnaces.platform.items;

import net.minecraft.world.item.ItemStack;

/**
 * Slot-based item access, for loaders without one of their own (Fabric, NeoForge from 26.2). Same contract as the NeoForge interface
 * of this name, so the shared code reads the same on every loader; written for this mod.
 */
public interface IItemHandler {
    int getSlots();

    ItemStack getStackInSlot(int slot);

    /** Returns what was not inserted; with {@code simulate}, nothing changes. */
    ItemStack insertItem(int slot, ItemStack stack, boolean simulate);

    /** Returns what was (or would be) taken. */
    ItemStack extractItem(int slot, int amount, boolean simulate);

    int getSlotLimit(int slot);

    boolean isItemValid(int slot, ItemStack stack);
}

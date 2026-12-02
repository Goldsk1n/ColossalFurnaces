package com.colossalfurnaces.platform.items;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
//? if >=26 && neoforge {
/*import net.neoforged.neoforge.common.util.ValueIOSerializable;
*///?}
//? if >=26 {
/*import net.minecraft.world.ItemStackWithSlot;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?} else {
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
//?}

/**
 * A fixed list of item slots for loaders without one of their own (Fabric, NeoForge from 26.2). Saved as {@code Items} (slot and stack)
 * plus {@code Size}, the layout NeoForge's handler saves, so a world keeps its furnace contents across loaders.
 */
//? if >=26 && neoforge {
/*public class ItemStackHandler implements IItemHandlerModifiable, ValueIOSerializable {
*///?} else {
public class ItemStackHandler implements IItemHandlerModifiable {
//?}
    protected NonNullList<ItemStack> stacks;

    public ItemStackHandler(int size) {
        this.stacks = NonNullList.withSize(size, ItemStack.EMPTY);
    }

    public void setSize(int size) {
        this.stacks = NonNullList.withSize(size, ItemStack.EMPTY);
    }

    @Override
    public int getSlots() {
        return this.stacks.size();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return this.stacks.get(slot);
    }

    @Override
    public void setStackInSlot(int slot, ItemStack stack) {
        this.stacks.set(slot, stack);
        this.onContentsChanged(slot);
    }

    @Override
    public int getSlotLimit(int slot) {
        return 99;
    }

    protected int getStackLimit(int slot, ItemStack stack) {
        return Math.min(this.getSlotLimit(slot), stack.getMaxStackSize());
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return true;
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (stack.isEmpty() || !this.isItemValid(slot, stack)) {
            return stack;
        }
        ItemStack existing = this.stacks.get(slot);
        int limit = this.getStackLimit(slot, stack);
        if (!existing.isEmpty()) {
            if (!ItemStack.isSameItemSameComponents(stack, existing)) {
                return stack;
            }
            limit -= existing.getCount();
        }
        if (limit <= 0) {
            return stack;
        }
        boolean tooMany = stack.getCount() > limit;
        if (!simulate) {
            if (existing.isEmpty()) {
                this.stacks.set(slot, tooMany ? stack.copyWithCount(limit) : stack.copy());
            } else {
                existing.grow(tooMany ? limit : stack.getCount());
            }
            this.onContentsChanged(slot);
        }
        return tooMany ? stack.copyWithCount(stack.getCount() - limit) : ItemStack.EMPTY;
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (amount <= 0) {
            return ItemStack.EMPTY;
        }
        ItemStack existing = this.stacks.get(slot);
        if (existing.isEmpty()) {
            return ItemStack.EMPTY;
        }
        int toExtract = Math.min(amount, existing.getMaxStackSize());
        if (existing.getCount() <= toExtract) {
            if (!simulate) {
                this.stacks.set(slot, ItemStack.EMPTY);
                this.onContentsChanged(slot);
                return existing;
            }
            return existing.copy();
        }
        if (!simulate) {
            this.stacks.set(slot, existing.copyWithCount(existing.getCount() - toExtract));
            this.onContentsChanged(slot);
        }
        return existing.copyWithCount(toExtract);
    }

    //? if >=26 {
    /*public void serialize(ValueOutput output) {
        ValueOutput.TypedOutputList<ItemStackWithSlot> items = output.list("Items", ItemStackWithSlot.CODEC);
        for (int slot = 0; slot < this.stacks.size(); slot++) {
            if (!this.stacks.get(slot).isEmpty()) {
                items.add(new ItemStackWithSlot(slot, this.stacks.get(slot)));
            }
        }
        output.putInt("Size", this.stacks.size());
    }

    public void deserialize(ValueInput input) {
        this.setSize(input.getIntOr("Size", this.stacks.size()));
        for (ItemStackWithSlot item : input.listOrEmpty("Items", ItemStackWithSlot.CODEC)) {
            if (item.isValidInContainer(this.stacks.size())) {
                this.stacks.set(item.slot(), item.stack());
            }
        }
        this.onLoad();
    }
    *///?} else {
    public CompoundTag serializeNBT(HolderLookup.Provider registries) {
        ListTag items = new ListTag();
        for (int slot = 0; slot < this.stacks.size(); slot++) {
            if (!this.stacks.get(slot).isEmpty()) {
                CompoundTag item = new CompoundTag();
                item.putInt("Slot", slot);
                items.add(this.stacks.get(slot).save(registries, item));
            }
        }
        CompoundTag tag = new CompoundTag();
        tag.put("Items", items);
        tag.putInt("Size", this.stacks.size());
        return tag;
    }

    public void deserializeNBT(HolderLookup.Provider registries, CompoundTag tag) {
        this.setSize(tag.contains("Size", Tag.TAG_INT) ? tag.getInt("Size") : this.stacks.size());
        ListTag items = tag.getList("Items", Tag.TAG_COMPOUND);
        for (int i = 0; i < items.size(); i++) {
            CompoundTag item = items.getCompound(i);
            int slot = item.getInt("Slot");
            if (slot >= 0 && slot < this.stacks.size()) {
                ItemStack.parse(registries, item).ifPresent(stack -> this.stacks.set(slot, stack));
            }
        }
        this.onLoad();
    }
    //?}

    protected void onLoad() {
    }

    protected void onContentsChanged(int slot) {
    }
}

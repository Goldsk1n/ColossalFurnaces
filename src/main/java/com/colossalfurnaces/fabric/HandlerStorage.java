package com.colossalfurnaces.fabric;

import com.colossalfurnaces.platform.items.IItemHandlerModifiable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.StoragePreconditions;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import net.minecraft.world.item.ItemStack;

/**
 * Fabric's transfer API over the mod's slot handlers (hoppers, pipes and other mods' inventories ask for this), as
 * the NeoForge 26.x port's adapter does there: every change is made at once, and an aborted transaction puts the
 * slots back as they were.
 */
public final class HandlerStorage extends SnapshotParticipant<List<ItemStack>> implements SlottedStorage<ItemVariant> {
    private final IItemHandlerModifiable handler;

    public HandlerStorage(IItemHandlerModifiable handler) {
        this.handler = handler;
    }

    private long insert(int slot, ItemVariant resource, long maxAmount, TransactionContext transaction) {
        int amount = (int) Math.min(maxAmount, Integer.MAX_VALUE);
        ItemStack offered = resource.toStack(amount);
        if (!this.handler.isItemValid(slot, offered)) {
            return 0;
        }
        int inserted = amount - this.handler.insertItem(slot, offered, true).getCount();
        if (inserted > 0) {
            this.updateSnapshots(transaction);
            this.handler.insertItem(slot, resource.toStack(inserted), false);
        }
        return inserted;
    }

    private long extract(int slot, ItemVariant resource, long maxAmount, TransactionContext transaction) {
        if (!resource.matches(this.handler.getStackInSlot(slot))) {
            return 0;
        }
        int amount = (int) Math.min(maxAmount, Integer.MAX_VALUE);
        int extracted = this.handler.extractItem(slot, amount, true).getCount();
        if (extracted > 0) {
            this.updateSnapshots(transaction);
            this.handler.extractItem(slot, extracted, false);
        }
        return extracted;
    }

    @Override
    public long insert(ItemVariant resource, long maxAmount, TransactionContext transaction) {
        StoragePreconditions.notBlankNotNegative(resource, maxAmount);
        long inserted = 0;
        for (int slot = 0; slot < this.handler.getSlots() && inserted < maxAmount; slot++) {
            inserted += this.insert(slot, resource, maxAmount - inserted, transaction);
        }
        return inserted;
    }

    @Override
    public long extract(ItemVariant resource, long maxAmount, TransactionContext transaction) {
        StoragePreconditions.notBlankNotNegative(resource, maxAmount);
        long extracted = 0;
        for (int slot = 0; slot < this.handler.getSlots() && extracted < maxAmount; slot++) {
            extracted += this.extract(slot, resource, maxAmount - extracted, transaction);
        }
        return extracted;
    }

    @Override
    public int getSlotCount() {
        return this.handler.getSlots();
    }

    @Override
    public SingleSlotStorage<ItemVariant> getSlot(int slot) {
        return new Slot(slot);
    }

    @Override
    public Iterator<net.fabricmc.fabric.api.transfer.v1.storage.StorageView<ItemVariant>> iterator() {
        List<net.fabricmc.fabric.api.transfer.v1.storage.StorageView<ItemVariant>> views = new ArrayList<>(this.handler.getSlots());
        for (int slot = 0; slot < this.handler.getSlots(); slot++) {
            views.add(new Slot(slot));
        }
        return views.iterator();
    }

    @Override
    protected List<ItemStack> createSnapshot() {
        List<ItemStack> snapshot = new ArrayList<>(this.handler.getSlots());
        for (int slot = 0; slot < this.handler.getSlots(); slot++) {
            snapshot.add(this.handler.getStackInSlot(slot).copy());
        }
        return snapshot;
    }

    @Override
    protected void readSnapshot(List<ItemStack> snapshot) {
        for (int slot = 0; slot < snapshot.size(); slot++) {
            this.handler.setStackInSlot(slot, snapshot.get(slot));
        }
    }

    private final class Slot implements SingleSlotStorage<ItemVariant> {
        private final int slot;

        private Slot(int slot) {
            this.slot = slot;
        }

        @Override
        public long insert(ItemVariant resource, long maxAmount, TransactionContext transaction) {
            StoragePreconditions.notBlankNotNegative(resource, maxAmount);
            return HandlerStorage.this.insert(this.slot, resource, maxAmount, transaction);
        }

        @Override
        public long extract(ItemVariant resource, long maxAmount, TransactionContext transaction) {
            StoragePreconditions.notBlankNotNegative(resource, maxAmount);
            return HandlerStorage.this.extract(this.slot, resource, maxAmount, transaction);
        }

        @Override
        public boolean isResourceBlank() {
            return HandlerStorage.this.handler.getStackInSlot(this.slot).isEmpty();
        }

        @Override
        public ItemVariant getResource() {
            return ItemVariant.of(HandlerStorage.this.handler.getStackInSlot(this.slot));
        }

        @Override
        public long getAmount() {
            return HandlerStorage.this.handler.getStackInSlot(this.slot).getCount();
        }

        @Override
        public long getCapacity() {
            ItemStack stack = HandlerStorage.this.handler.getStackInSlot(this.slot);
            int limit = HandlerStorage.this.handler.getSlotLimit(this.slot);
            return stack.isEmpty() ? limit : Math.min(limit, stack.getMaxStackSize());
        }
    }
}

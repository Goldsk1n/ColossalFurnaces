package com.colossalfurnaces.fabric.gametest;

import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * Game tests only: the calls the tests make on NeoForge's item resource handler, over the slotted storage a block
 * exposes through Fabric's transfer API, so the same test bodies check Fabric's item access (the Fabric build maps
 * NeoForge's transfer imports here).
 */
public final class ResourceHandler<R> {
    private final SlottedStorage<ItemVariant> storage;

    private ResourceHandler(SlottedStorage<ItemVariant> storage) {
        this.storage = storage;
    }

    /** What the block at pos offers from side (null for any side), as hoppers and pipes find it; null for none. */
    @Nullable
    public static ResourceHandler<ItemResource> find(Level level, BlockPos pos, @Nullable Direction side) {
        Storage<ItemVariant> storage = ItemStorage.SIDED.find(level, pos, side);
        if (storage == null) {
            return null;
        }
        if (!(storage instanceof SlottedStorage<ItemVariant> slotted)) {
            throw new IllegalStateException("Expected slotted item storage at " + pos + ", found " + storage);
        }
        return new ResourceHandler<>(slotted);
    }

    public int size() {
        return this.storage.getSlotCount();
    }

    public ItemResource getResource(int slot) {
        return new ItemResource(this.storage.getSlot(slot).getResource());
    }

    public int insert(int slot, ItemResource resource, int amount, Transaction transaction) {
        return (int) this.storage.getSlot(slot).insert(resource.variant(), amount, transaction.fabric());
    }

    public int extract(int slot, ItemResource resource, int amount, Transaction transaction) {
        return (int) this.storage.getSlot(slot).extract(resource.variant(), amount, transaction.fabric());
    }
}

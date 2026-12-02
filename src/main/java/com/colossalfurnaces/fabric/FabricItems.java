package com.colossalfurnaces.fabric;

import java.util.function.Predicate;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageUtil;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/** What the Interface does with its neighbours' inventories on Fabric, through Fabric's transfer API. */
public final class FabricItems {
    private FabricItems() {
    }

    @Nullable
    public static Storage<ItemVariant> find(Level level, BlockPos pos, Direction side) {
        return ItemStorage.SIDED.find(level, pos, side);
    }

    /** Inserts a stack into a storage; returns what did not fit. With {@code simulate} nothing changes. */
    public static ItemStack insert(Storage<ItemVariant> target, ItemStack stack, boolean simulate) {
        if (stack.isEmpty() || !target.supportsInsertion()) {
            return stack;
        }
        try (Transaction transaction = Transaction.openOuter()) {
            long inserted = target.insert(ItemVariant.of(stack), stack.getCount(), transaction);
            if (!simulate) {
                transaction.commit();
            }
            return inserted >= stack.getCount() ? ItemStack.EMPTY : stack.copyWithCount(stack.getCount() - (int) inserted);
        }
    }

    /** Moves up to {@code limit} items of the first kind that passes the filter; true when anything moved. */
    public static boolean moveFirst(Storage<ItemVariant> source, Storage<ItemVariant> destination, Predicate<ItemStack> filter, int limit) {
        for (var view : source.nonEmptyViews()) {
            ItemVariant resource = view.getResource();
            if (!filter.test(resource.toStack())) {
                continue;
            }
            if (StorageUtil.move(source, destination, variant -> variant.equals(resource), limit, null) > 0) {
                return true;
            }
        }
        return false;
    }
}

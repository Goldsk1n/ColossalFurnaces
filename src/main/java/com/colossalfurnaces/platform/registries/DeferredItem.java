package com.colossalfurnaces.platform.registries;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

/** A registered item (see {@link DeferredRegister.Items}). */
public final class DeferredItem<I extends Item> extends DeferredHolder<Item, I> {
    DeferredItem(ResourceKey<Item> key, I value) {
        super(key, value);
    }
}

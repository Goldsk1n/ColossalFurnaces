package com.colossalfurnaces.fabric.gametest;

import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Game tests only: NeoForge's item resource as the tests use it, over Fabric's item variant (see ResourceHandler). */
public record ItemResource(ItemVariant variant) {
    public static ItemResource of(Item item) {
        return new ItemResource(ItemVariant.of(item));
    }

    public static ItemResource of(ItemStack stack) {
        return new ItemResource(ItemVariant.of(stack));
    }

    public boolean isEmpty() {
        return this.variant.isBlank();
    }

    public ItemStack toStack() {
        return this.variant.toStack();
    }

    public ItemStack toStack(int count) {
        return this.variant.toStack(count);
    }
}

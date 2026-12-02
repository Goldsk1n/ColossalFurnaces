package com.colossalfurnaces.platform.registries;

import java.util.function.Supplier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

/**
 * A registered entry, for loaders that register at once (Fabric). Same shape as NeoForge's holder of this name, so
 * the registry classes read the same on every loader; written for this mod.
 */
public class DeferredHolder<R, T extends R> implements Supplier<T> {
    private final ResourceKey<R> key;
    private final T value;

    DeferredHolder(ResourceKey<R> key, T value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public T get() {
        return this.value;
    }

    public T value() {
        return this.value;
    }

    public ResourceKey<R> getKey() {
        return this.key;
    }

    public ResourceLocation getId() {
        //? if >=26 {
        /*return this.key.identifier();
        *///?} else {
        return this.key.location();
        //?}
    }
}

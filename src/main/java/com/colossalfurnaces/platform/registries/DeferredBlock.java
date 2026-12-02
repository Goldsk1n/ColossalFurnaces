package com.colossalfurnaces.platform.registries;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

/** A registered block (see {@link DeferredRegister.Blocks}). */
public final class DeferredBlock<B extends Block> extends DeferredHolder<Block, B> {
    DeferredBlock(ResourceKey<Block> key, B value) {
        super(key, value);
    }
}

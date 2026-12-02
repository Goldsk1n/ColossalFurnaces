package com.colossalfurnaces.platform.registries;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * Registration for loaders that register at once (Fabric): each call puts its entry in the game's registry
 * straight away. Same calls as NeoForge's register of this name, so the registry classes read the same on every
 * loader; written for this mod. Fabric's entry point loads the registry classes in order during mod init.
 */
public class DeferredRegister<T> {
    private final ResourceKey<? extends Registry<T>> registryKey;
    private final String namespace;

    protected DeferredRegister(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        this.registryKey = registryKey;
        this.namespace = namespace;
    }

    public static <T> DeferredRegister<T> create(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        return new DeferredRegister<>(registryKey, namespace);
    }

    public static Blocks createBlocks(String namespace) {
        return new Blocks(namespace);
    }

    public static Items createItems(String namespace) {
        return new Items(namespace);
    }

    @SuppressWarnings("unchecked")
    protected Registry<T> registry() {
        //? if >=26 {
        /*return (Registry<T>) BuiltInRegistries.REGISTRY.getValue(this.registryKey.identifier());
        *///?} else {
        return (Registry<T>) BuiltInRegistries.REGISTRY.get(this.registryKey.location());
        //?}
    }

    protected ResourceKey<T> key(String name) {
        return ResourceKey.create(this.registryKey, ResourceLocation.fromNamespaceAndPath(this.namespace, name));
    }

    public <I extends T> DeferredHolder<T, I> register(String name, Supplier<? extends I> factory) {
        ResourceKey<T> key = this.key(name);
        I value = factory.get();
        Registry.register(this.registry(), key, value);
        return new DeferredHolder<>(key, value);
    }

    /** Blocks, each given its properties with the block's id set (26.x blocks need it). */
    public static final class Blocks extends DeferredRegister<Block> {
        private Blocks(String namespace) {
            super(Registries.BLOCK, namespace);
        }

        public <B extends Block> DeferredBlock<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> factory,
                                                               Supplier<BlockBehaviour.Properties> properties) {
            ResourceKey<Block> key = this.key(name);
            BlockBehaviour.Properties props = properties.get();
            //? if >=26 {
            /*props.setId(key);
            *///?}
            B block = factory.apply(props);
            Registry.register(this.registry(), key, block);
            return new DeferredBlock<>(key, block);
        }
    }

    /** Items, each given its properties with the item's id set (26.x items need it). */
    public static final class Items extends DeferredRegister<Item> {
        private Items(String namespace) {
            super(Registries.ITEM, namespace);
        }

        public <I extends Item> DeferredItem<I> registerItem(String name, Function<Item.Properties, ? extends I> factory,
                                                            UnaryOperator<Item.Properties> properties) {
            ResourceKey<Item> key = this.key(name);
            Item.Properties props = properties.apply(new Item.Properties());
            //? if >=26 {
            /*props.setId(key);
            *///?}
            I item = factory.apply(props);
            Registry.register(this.registry(), key, item);
            return new DeferredItem<>(key, item);
        }

        public DeferredItem<BlockItem> registerSimpleBlockItem(DeferredBlock<? extends Block> block) {
            //? if >=26 {
            /*return this.registerItem(block.getId().getPath(), props -> new BlockItem(block.get(), props), Item.Properties::useBlockDescriptionPrefix);
            *///?} else {
            return this.registerItem(block.getId().getPath(), props -> new BlockItem(block.get(), props), props -> props);
            //?}
        }
    }
}

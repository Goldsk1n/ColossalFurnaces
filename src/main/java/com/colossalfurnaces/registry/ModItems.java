package com.colossalfurnaces.registry;

import com.colossalfurnaces.ColossalFurnacesMod;
import com.colossalfurnaces.item.ColossalFurnaceInterfaceBlockItem;
//? if forge || >=26 {
//?} else {
import net.minecraft.core.registries.Registries;
//?}
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
//? if forge {
/*import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
*///?} else if >=26 {
/*import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
*///?} else {
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
//?}

public final class ModItems {
    //? if forge {
    /*public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, ColossalFurnacesMod.MOD_ID);
    *///?} else if >=26 {
    /*public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(ColossalFurnacesMod.MOD_ID);
    *///?} else {
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(Registries.ITEM, ColossalFurnacesMod.MOD_ID);
    //?}

    //? if forge {
    /*public static final RegistryObject<Item> COLOSSAL_FURNACE_CORE = REGISTER.register("colossal_furnace_core",
            () -> new BlockItem(ModBlocks.COLOSSAL_FURNACE_CORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> COLOSSAL_FURNACE_WALL = REGISTER.register("colossal_furnace_wall",
            () -> new BlockItem(ModBlocks.COLOSSAL_FURNACE_WALL.get(), new Item.Properties()));
    public static final RegistryObject<Item> COLOSSAL_FURNACE_INTERFACE = REGISTER.register("colossal_furnace_interface",
            () -> new ColossalFurnaceInterfaceBlockItem(ModBlocks.COLOSSAL_FURNACE_INTERFACE.get(), new Item.Properties()));
    public static final RegistryObject<Item> COLOSSAL_SMOKER_CORE = REGISTER.register("colossal_smoker_core",
            () -> new BlockItem(ModBlocks.COLOSSAL_SMOKER_CORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> COLOSSAL_BLAST_FURNACE_CORE = REGISTER.register("colossal_blast_furnace_core",
            () -> new BlockItem(ModBlocks.COLOSSAL_BLAST_FURNACE_CORE.get(), new Item.Properties()));
    *///?} else if >=26 {
    /*public static final DeferredItem<BlockItem> COLOSSAL_FURNACE_CORE = REGISTER.registerSimpleBlockItem(ModBlocks.COLOSSAL_FURNACE_CORE);
    public static final DeferredItem<BlockItem> COLOSSAL_FURNACE_WALL = REGISTER.registerSimpleBlockItem(ModBlocks.COLOSSAL_FURNACE_WALL);
    public static final DeferredItem<ColossalFurnaceInterfaceBlockItem> COLOSSAL_FURNACE_INTERFACE = REGISTER.registerItem("colossal_furnace_interface",
            properties -> new ColossalFurnaceInterfaceBlockItem(ModBlocks.COLOSSAL_FURNACE_INTERFACE.get(), properties), Item.Properties::useBlockDescriptionPrefix);
    public static final DeferredItem<BlockItem> COLOSSAL_SMOKER_CORE = REGISTER.registerSimpleBlockItem(ModBlocks.COLOSSAL_SMOKER_CORE);
    public static final DeferredItem<BlockItem> COLOSSAL_BLAST_FURNACE_CORE = REGISTER.registerSimpleBlockItem(ModBlocks.COLOSSAL_BLAST_FURNACE_CORE);
    *///?} else {
    public static final DeferredHolder<Item, Item> COLOSSAL_FURNACE_CORE = REGISTER.register("colossal_furnace_core",
            () -> new BlockItem(ModBlocks.COLOSSAL_FURNACE_CORE.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> COLOSSAL_FURNACE_WALL = REGISTER.register("colossal_furnace_wall",
            () -> new BlockItem(ModBlocks.COLOSSAL_FURNACE_WALL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> COLOSSAL_FURNACE_INTERFACE = REGISTER.register("colossal_furnace_interface",
            () -> new ColossalFurnaceInterfaceBlockItem(ModBlocks.COLOSSAL_FURNACE_INTERFACE.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> COLOSSAL_SMOKER_CORE = REGISTER.register("colossal_smoker_core",
            () -> new BlockItem(ModBlocks.COLOSSAL_SMOKER_CORE.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> COLOSSAL_BLAST_FURNACE_CORE = REGISTER.register("colossal_blast_furnace_core",
            () -> new BlockItem(ModBlocks.COLOSSAL_BLAST_FURNACE_CORE.get(), new Item.Properties()));
    //?}

    private ModItems() {
    }
}

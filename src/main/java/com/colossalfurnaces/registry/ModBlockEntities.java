package com.colossalfurnaces.registry;

import com.colossalfurnaces.ColossalFurnacesMod;
import com.colossalfurnaces.blockentity.ColossalBlastFurnaceControllerBlockEntity;
import com.colossalfurnaces.blockentity.ColossalFurnaceControllerBlockEntity;
import com.colossalfurnaces.blockentity.ColossalFurnaceInterfaceBlockEntity;
import com.colossalfurnaces.blockentity.ColossalSmokerControllerBlockEntity;
//? if forge {
//?} else {
import net.minecraft.core.registries.Registries;
//?}
import net.minecraft.world.level.block.entity.BlockEntityType;
//? if forge {
/*import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
*///?} else {
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
//?}

public final class ModBlockEntities {
    //? if forge {
    /*public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ColossalFurnacesMod.MOD_ID);
    *///?} else {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ColossalFurnacesMod.MOD_ID);
    //?}

    //? if forge {
    /*public static final RegistryObject<BlockEntityType<ColossalFurnaceControllerBlockEntity>> COLOSSAL_FURNACE_CORE =
    *///?} else {
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ColossalFurnaceControllerBlockEntity>> COLOSSAL_FURNACE_CORE =
    //?}
            REGISTER.register("colossal_furnace_core",
                    //? if fabric && >=26 {
                    /*() -> new BlockEntityType<>(ColossalFurnaceControllerBlockEntity::new, java.util.Set.of(ModBlocks.COLOSSAL_FURNACE_CORE.get())));
                    *///?} else if >=26 {
                    /*() -> new BlockEntityType<>(ColossalFurnaceControllerBlockEntity::new, ModBlocks.COLOSSAL_FURNACE_CORE.get()));
                    *///?} else {
                    () -> BlockEntityType.Builder.of(ColossalFurnaceControllerBlockEntity::new, ModBlocks.COLOSSAL_FURNACE_CORE.get()).build(null));
                    //?}

    //? if forge {
    /*public static final RegistryObject<BlockEntityType<ColossalFurnaceInterfaceBlockEntity>> COLOSSAL_FURNACE_INTERFACE =
    *///?} else {
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ColossalFurnaceInterfaceBlockEntity>> COLOSSAL_FURNACE_INTERFACE =
    //?}
            REGISTER.register("colossal_furnace_interface",
                    //? if fabric && >=26 {
                    /*() -> new BlockEntityType<>(ColossalFurnaceInterfaceBlockEntity::new, java.util.Set.of(ModBlocks.COLOSSAL_FURNACE_INTERFACE.get())));
                    *///?} else if >=26 {
                    /*() -> new BlockEntityType<>(ColossalFurnaceInterfaceBlockEntity::new, ModBlocks.COLOSSAL_FURNACE_INTERFACE.get()));
                    *///?} else {
                    () -> BlockEntityType.Builder.of(ColossalFurnaceInterfaceBlockEntity::new, ModBlocks.COLOSSAL_FURNACE_INTERFACE.get()).build(null));
                    //?}

    //? if forge {
    /*public static final RegistryObject<BlockEntityType<ColossalSmokerControllerBlockEntity>> COLOSSAL_SMOKER_CORE =
    *///?} else {
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ColossalSmokerControllerBlockEntity>> COLOSSAL_SMOKER_CORE =
    //?}
            REGISTER.register("colossal_smoker_core",
                    //? if fabric && >=26 {
                    /*() -> new BlockEntityType<>(ColossalSmokerControllerBlockEntity::new, java.util.Set.of(ModBlocks.COLOSSAL_SMOKER_CORE.get())));
                    *///?} else if >=26 {
                    /*() -> new BlockEntityType<>(ColossalSmokerControllerBlockEntity::new, ModBlocks.COLOSSAL_SMOKER_CORE.get()));
                    *///?} else {
                    () -> BlockEntityType.Builder.of(ColossalSmokerControllerBlockEntity::new, ModBlocks.COLOSSAL_SMOKER_CORE.get()).build(null));
                    //?}

    //? if forge {
    /*public static final RegistryObject<BlockEntityType<ColossalBlastFurnaceControllerBlockEntity>> COLOSSAL_BLAST_FURNACE_CORE =
    *///?} else {
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ColossalBlastFurnaceControllerBlockEntity>> COLOSSAL_BLAST_FURNACE_CORE =
    //?}
            REGISTER.register("colossal_blast_furnace_core",
                    //? if fabric && >=26 {
                    /*() -> new BlockEntityType<>(ColossalBlastFurnaceControllerBlockEntity::new, java.util.Set.of(ModBlocks.COLOSSAL_BLAST_FURNACE_CORE.get())));
                    *///?} else if >=26 {
                    /*() -> new BlockEntityType<>(ColossalBlastFurnaceControllerBlockEntity::new, ModBlocks.COLOSSAL_BLAST_FURNACE_CORE.get()));
                    *///?} else {
                    () -> BlockEntityType.Builder.of(ColossalBlastFurnaceControllerBlockEntity::new, ModBlocks.COLOSSAL_BLAST_FURNACE_CORE.get()).build(null));
                    //?}

    private ModBlockEntities() {
    }
}

package com.colossalfurnaces.registry;

import com.colossalfurnaces.ColossalFurnacesMod;
import com.colossalfurnaces.block.ColossalFurnaceControllerBlock;
import com.colossalfurnaces.block.ColossalFurnaceInterfaceBlock;
import com.colossalfurnaces.block.ColossalFurnaceWallBlock;
import com.colossalfurnaces.block.ColossalBlastFurnaceControllerBlock;
import com.colossalfurnaces.block.ColossalSmokerControllerBlock;
//? if forge || >=26 {
//?} else {
import net.minecraft.core.registries.Registries;
//?}
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
//? if forge {
/*import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
*///?} else if >=26 {
/*import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
*///?} else {
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
//?}

public final class ModBlocks {
    //? if forge {
    /*public static final DeferredRegister<Block> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCKS, ColossalFurnacesMod.MOD_ID);
    *///?} else if >=26 {
    /*public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(ColossalFurnacesMod.MOD_ID);
    *///?} else {
    public static final DeferredRegister<Block> REGISTER = DeferredRegister.create(Registries.BLOCK, ColossalFurnacesMod.MOD_ID);
    //?}

    //? if forge {
    /*public static final RegistryObject<Block> COLOSSAL_FURNACE_CORE = REGISTER.register("colossal_furnace_core",
            () -> new ColossalFurnaceControllerBlock(shellProperties()));
    public static final RegistryObject<Block> COLOSSAL_FURNACE_WALL = REGISTER.register("colossal_furnace_wall",
            () -> new ColossalFurnaceWallBlock(shellProperties().lightLevel(state ->
                    state.getValue(ColossalFurnaceWallBlock.FORMED) && state.getValue(ColossalFurnaceWallBlock.LIT) ? 13 : 0)));
    public static final RegistryObject<Block> COLOSSAL_FURNACE_INTERFACE = REGISTER.register("colossal_furnace_interface",
            () -> new ColossalFurnaceInterfaceBlock(shellProperties().lightLevel(state ->
                    state.getValue(ColossalFurnaceInterfaceBlock.FORMED) && state.getValue(ColossalFurnaceInterfaceBlock.LIT) ? 13 : 0)));
    public static final RegistryObject<Block> COLOSSAL_SMOKER_CORE = REGISTER.register("colossal_smoker_core",
            () -> new ColossalSmokerControllerBlock(shellProperties()));
    public static final RegistryObject<Block> COLOSSAL_BLAST_FURNACE_CORE = REGISTER.register("colossal_blast_furnace_core",
            () -> new ColossalBlastFurnaceControllerBlock(shellProperties()));
    *///?} else if >=26 {
    /*public static final DeferredBlock<ColossalFurnaceControllerBlock> COLOSSAL_FURNACE_CORE = REGISTER.registerBlock("colossal_furnace_core",
            ColossalFurnaceControllerBlock::new, ModBlocks::shellProperties);
    public static final DeferredBlock<ColossalFurnaceWallBlock> COLOSSAL_FURNACE_WALL = REGISTER.registerBlock("colossal_furnace_wall",
            ColossalFurnaceWallBlock::new, () -> shellProperties().lightLevel(state -> state.getValue(ColossalFurnaceWallBlock.FORMED) && state.getValue(ColossalFurnaceWallBlock.LIT) ? 13 : 0));
    public static final DeferredBlock<ColossalFurnaceInterfaceBlock> COLOSSAL_FURNACE_INTERFACE = REGISTER.registerBlock("colossal_furnace_interface",
            ColossalFurnaceInterfaceBlock::new, () -> shellProperties().lightLevel(state -> state.getValue(ColossalFurnaceInterfaceBlock.FORMED) && state.getValue(ColossalFurnaceInterfaceBlock.LIT) ? 13 : 0));
    public static final DeferredBlock<ColossalSmokerControllerBlock> COLOSSAL_SMOKER_CORE = REGISTER.registerBlock("colossal_smoker_core",
            ColossalSmokerControllerBlock::new, ModBlocks::shellProperties);
    public static final DeferredBlock<ColossalBlastFurnaceControllerBlock> COLOSSAL_BLAST_FURNACE_CORE = REGISTER.registerBlock("colossal_blast_furnace_core",
            ColossalBlastFurnaceControllerBlock::new, ModBlocks::shellProperties);
    *///?} else {
    public static final DeferredHolder<Block, Block> COLOSSAL_FURNACE_CORE = REGISTER.register("colossal_furnace_core",
            () -> new ColossalFurnaceControllerBlock(shellProperties()));
    public static final DeferredHolder<Block, Block> COLOSSAL_FURNACE_WALL = REGISTER.register("colossal_furnace_wall",
            () -> new ColossalFurnaceWallBlock(shellProperties().lightLevel(state -> state.getValue(ColossalFurnaceWallBlock.FORMED) && state.getValue(ColossalFurnaceWallBlock.LIT) ? 13 : 0)));
    public static final DeferredHolder<Block, Block> COLOSSAL_FURNACE_INTERFACE = REGISTER.register("colossal_furnace_interface",
            () -> new ColossalFurnaceInterfaceBlock(shellProperties().lightLevel(state -> state.getValue(ColossalFurnaceInterfaceBlock.FORMED) && state.getValue(ColossalFurnaceInterfaceBlock.LIT) ? 13 : 0)));
    public static final DeferredHolder<Block, Block> COLOSSAL_SMOKER_CORE = REGISTER.register("colossal_smoker_core",
            () -> new ColossalSmokerControllerBlock(shellProperties()));
    public static final DeferredHolder<Block, Block> COLOSSAL_BLAST_FURNACE_CORE = REGISTER.register("colossal_blast_furnace_core",
            () -> new ColossalBlastFurnaceControllerBlock(shellProperties()));
    //?}

    private ModBlocks() {
    }

    private static BlockBehaviour.Properties shellProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(3.5F, 6.0F)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();
    }
}

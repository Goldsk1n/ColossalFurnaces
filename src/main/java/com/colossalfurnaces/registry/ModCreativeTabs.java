package com.colossalfurnaces.registry;

import com.colossalfurnaces.ColossalFurnacesMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
//? if fabric && >=26 {
/*import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
*///?} else if fabric {
/*import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
*///?}
//? if forge {
/*import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
*///?} else {
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
//?}

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ColossalFurnacesMod.MOD_ID);

    //? if forge {
    /*public static final RegistryObject<CreativeModeTab> COLOSSAL_FURNACES = REGISTER.register("colossal_furnaces",
    *///?} else {
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> COLOSSAL_FURNACES = REGISTER.register("colossal_furnaces",
    //?}
            //? if fabric && >=26 {
            /*() -> FabricCreativeModeTab.builder()
            *///?} else if fabric {
            /*() -> FabricItemGroup.builder()
            *///?} else {
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.FUNCTIONAL_BLOCKS)
            //?}
                    .icon(() -> ModItems.COLOSSAL_FURNACE_CORE.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.colossalfurnaces"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.COLOSSAL_FURNACE_CORE.get());
                        output.accept(ModItems.COLOSSAL_FURNACE_WALL.get());
                        output.accept(ModItems.COLOSSAL_FURNACE_INTERFACE.get());
                        output.accept(ModItems.COLOSSAL_SMOKER_CORE.get());
                        output.accept(ModItems.COLOSSAL_BLAST_FURNACE_CORE.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}

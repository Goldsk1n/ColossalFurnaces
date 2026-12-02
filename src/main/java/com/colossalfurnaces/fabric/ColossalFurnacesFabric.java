package com.colossalfurnaces.fabric;

import com.colossalfurnaces.config.ColossalFurnacesConfig;
//? if >=26 {
/*import com.colossalfurnaces.gametest.ColossalFurnaceGameTests;
*///?}
import com.colossalfurnaces.registry.ModBlockEntities;
import com.colossalfurnaces.registry.ModBlocks;
import com.colossalfurnaces.registry.ModCreativeTabs;
import com.colossalfurnaces.registry.ModItems;
import com.colossalfurnaces.registry.ModMenus;
import com.colossalfurnaces.registry.ModParticles;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.loader.api.FabricLoader;

/** Fabric's entry point: the config, the registries in order, and the item access other mods and hoppers use. */
public final class ColossalFurnacesFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ColossalFurnacesConfig.SPEC.load(FabricLoader.getInstance().getConfigDir().resolve("colossalfurnaces-common.toml"));
        ColossalFurnacesConfig.reload();

        // Each register puts its entries in the game's registries as its class loads
        ModBlocks.REGISTER.getClass();
        ModItems.REGISTER.getClass();
        ModBlockEntities.REGISTER.getClass();
        ModMenus.REGISTER.getClass();
        ModCreativeTabs.REGISTER.getClass();
        ModParticles.REGISTER.getClass();

        ItemStorage.SIDED.registerForBlockEntity((blockEntity, side) -> blockEntity.getFabricStorage(), ModBlockEntities.COLOSSAL_FURNACE_CORE.get());
        ItemStorage.SIDED.registerForBlockEntity((blockEntity, side) -> blockEntity.getFabricStorage(), ModBlockEntities.COLOSSAL_SMOKER_CORE.get());
        ItemStorage.SIDED.registerForBlockEntity((blockEntity, side) -> blockEntity.getFabricStorage(), ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get());
        ItemStorage.SIDED.registerForBlockEntity((blockEntity, side) -> blockEntity.getFabricStorage(), ModBlockEntities.COLOSSAL_FURNACE_INTERFACE.get());

        //? if >=26 {
        /*// Game test runs: the generated tests (Fabric 26.x looks only for annotated methods; see the test class)
        if (ColossalFurnaceGameTests.enabled()) {
            ColossalFurnaceGameTests.registerFunctions();
        }
        *///?}
        //? if >=26 && <26.3 {
        /*// The modded-fuel test's fuel: Fabric builds fuel values at start-up
        if (ColossalFurnaceGameTests.enabled()) {
            net.fabricmc.fabric.api.registry.FuelValueEvents.BUILD.register((builder, context) ->
                    builder.add(net.minecraft.world.item.Items.DIAMOND, 321));
        }
        *///?}
    }
}

package com.colossalfurnaces.fabric;

import com.colossalfurnaces.client.ColossalBlastFurnaceScreen;
import com.colossalfurnaces.client.ColossalFurnaceInterfaceHintTracker;
import com.colossalfurnaces.client.ColossalFurnaceParticles;
import com.colossalfurnaces.client.ColossalFurnaceScreen;
import com.colossalfurnaces.client.ColossalSmokerScreen;
import com.colossalfurnaces.client.render.ColossalBlastFurnaceRenderer;
import com.colossalfurnaces.client.render.ColossalFurnaceRenderer;
import com.colossalfurnaces.client.render.ColossalSmokerRenderer;
import com.colossalfurnaces.registry.ModBlockEntities;
import com.colossalfurnaces.registry.ModMenus;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//? if >=26 {
/*import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.ResourceLocation;
import com.colossalfurnaces.ColossalFurnacesMod;
import com.colossalfurnaces.client.render.ColossalFurnaceRenderTypes;
import com.colossalfurnaces.client.render.ShaderPackPipelines;
*///?} else {
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
//?}
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
*///?} else {
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
//?}

/** Fabric's client entry point: particles, screens, the formed machines' renderers and the Interface hint. */
public final class ColossalFurnacesFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ColossalFurnaceParticles.registerProviders();
        //? if >=26.4 {
        /*screen(ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
        screen(ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
        screen(ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
        renderer(ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
        renderer(ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
        renderer(ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
        *///?} else {
        MenuScreens.register(ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
        MenuScreens.register(ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
        MenuScreens.register(ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
        BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
        //?}
        ClientTickEvents.END_CLIENT_TICK.register(client -> ColossalFurnaceInterfaceHintTracker.tick());
        //? if >=26.4 {
        /*HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath(ColossalFurnacesMod.MOD_ID, "interface_hint"),
                ColossalFurnaceInterfaceHintTracker::render);
        ShaderPackPipelines.assignEntityPrograms(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE);
        *///?} else if >=26 {
        /*HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath(ColossalFurnacesMod.MOD_ID, "interface_hint"),
                (graphics, deltaTracker) -> ColossalFurnaceInterfaceHintTracker.render(graphics));
        ShaderPackPipelines.assignEntityPrograms(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE);
        *///?} else {
        HudRenderCallback.EVENT.register((graphics, deltaTracker) -> ColossalFurnaceInterfaceHintTracker.render(graphics));
        //?}
    }

    //? if >=26.4 {
    /*// 26.4 keeps screens and block entity renderers in client registries, named as their menu or block entity type
    private static <M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>> void screen(MenuType<M> type, MenuScreens.ScreenConstructor<M, S> screen) {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(type), screen);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void renderer(BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> renderer) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), renderer);
    }
    *///?}
}

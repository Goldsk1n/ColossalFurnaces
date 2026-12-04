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
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

/** Fabric's client entry point: particles, screens, the formed machines' renderers and the Interface hint. */
public final class ColossalFurnacesFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ColossalFurnaceParticles.registerProviders();
        MenuScreens.register(ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
        MenuScreens.register(ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
        MenuScreens.register(ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
        BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
        ClientTickEvents.END_CLIENT_TICK.register(client -> ColossalFurnaceInterfaceHintTracker.tick());
        //? if >=26 {
        /*HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath(ColossalFurnacesMod.MOD_ID, "interface_hint"),
                (graphics, deltaTracker) -> ColossalFurnaceInterfaceHintTracker.render(graphics));
        ShaderPackPipelines.assignEntityPrograms(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE);
        *///?} else {
        HudRenderCallback.EVENT.register((graphics, deltaTracker) -> ColossalFurnaceInterfaceHintTracker.render(graphics));
        //?}
    }
}

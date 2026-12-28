package com.colossalfurnaces;

//? if fabric {
/*/^* The mod's id; Fabric's entry points are in package fabric. ^/
public final class ColossalFurnacesMod {
    public static final String MOD_ID = "colossalfurnaces";

    private ColossalFurnacesMod() {
    }
}
*///?} else {
import com.colossalfurnaces.client.ColossalFurnaceScreen;
import com.colossalfurnaces.client.ColossalFurnaceParticles;
import com.colossalfurnaces.client.ColossalBlastFurnaceScreen;
import com.colossalfurnaces.client.ColossalSmokerScreen;
import com.colossalfurnaces.client.render.ColossalBlastFurnaceRenderer;
import com.colossalfurnaces.client.render.ColossalFurnaceRenderer;
//? if >=26 {
/*import com.colossalfurnaces.client.render.ColossalFurnaceRenderTypes;
import com.colossalfurnaces.client.render.ShaderPackPipelines;
*///?}
import com.colossalfurnaces.client.render.ColossalSmokerRenderer;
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
//? if forge {
/*import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
*///?} else if >=26.4 {
/*import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
*///?} else if >=26 {
/*import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
*///?} else {
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
//?}

@Mod(ColossalFurnacesMod.MOD_ID)
public final class ColossalFurnacesMod {
    public static final String MOD_ID = "colossalfurnaces";

    //? if forge {
    /*public ColossalFurnacesMod(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
    *///?} else {
    public ColossalFurnacesMod(IEventBus modBus, ModContainer modContainer) {
    //?}
        ModBlocks.REGISTER.register(modBus);
        ModItems.REGISTER.register(modBus);
        ModBlockEntities.REGISTER.register(modBus);
        ModMenus.REGISTER.register(modBus);
        ModCreativeTabs.REGISTER.register(modBus);
        ModParticles.REGISTER.register(modBus);
        //? if forge {
        /*MinecraftForge.EVENT_BUS.register(this);
        context.registerConfig(ModConfig.Type.COMMON, ColossalFurnacesConfig.SPEC);
        *///?} else if >=26.3 {
        /*modBus.addListener(this::registerCapabilities);
        ColossalFurnaceGameTests.registerFunctions(modBus);
        modBus.addListener(ColossalFurnaceGameTests::registerTests);
        modContainer.registerConfig(ModConfig.Type.LOCAL, ColossalFurnacesConfig.SPEC);
        *///?} else if >=26 {
        /*modBus.addListener(this::registerCapabilities);
        ColossalFurnaceGameTests.registerFunctions(modBus);
        modBus.addListener(ColossalFurnaceGameTests::registerTests);
        modContainer.registerConfig(ModConfig.Type.COMMON, ColossalFurnacesConfig.SPEC);
        *///?} else {
        modBus.addListener(this::registerCapabilities);
        modContainer.registerConfig(ModConfig.Type.COMMON, ColossalFurnacesConfig.SPEC);
        //?}
    }

    //? if forge {
    /*@Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    *///?} else if >=26 {
    /*private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.COLOSSAL_FURNACE_CORE.get(),
                (blockEntity, side) -> blockEntity.getAutomationTransferHandler());
        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.COLOSSAL_SMOKER_CORE.get(),
                (blockEntity, side) -> blockEntity.getAutomationTransferHandler());
        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(),
                (blockEntity, side) -> blockEntity.getAutomationTransferHandler());
        event.registerBlockEntity(Capabilities.Item.BLOCK, ModBlockEntities.COLOSSAL_FURNACE_INTERFACE.get(),
                (blockEntity, side) -> blockEntity.getTransferHandler());
    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    *///?} else {
    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.COLOSSAL_FURNACE_CORE.get(),
                (blockEntity, side) -> blockEntity.getAutomationHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.COLOSSAL_SMOKER_CORE.get(),
                (blockEntity, side) -> blockEntity.getAutomationHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(),
                (blockEntity, side) -> blockEntity.getAutomationHandler());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.COLOSSAL_FURNACE_INTERFACE.get(),
                (blockEntity, side) -> blockEntity.getItemHandler());
    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    //?}
    public static final class ClientEvents {
        private ClientEvents() {
        }

        //? if >=26.4 {
        /*// 26.4 keeps particle providers, screens and block entity renderers in client registries, named as their type
        @SubscribeEvent
        public static void registerClientObjects(RegisterEvent event) {
            if (event.getRegistryKey() == ClientRegistries.PARTICLE_PROVIDER) {
                ColossalFurnaceParticles.registerProviders(event);
            } else if (event.getRegistryKey() == ClientRegistries.MENU_SCREEN) {
                screen(event, ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
                screen(event, ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
                screen(event, ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
            } else if (event.getRegistryKey() == ClientRegistries.BLOCK_ENTITY_RENDERER) {
                renderer(event, ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
                renderer(event, ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
                renderer(event, ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
            }
        }

        private static <M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>> void screen(RegisterEvent event, MenuType<M> type, MenuScreens.ScreenConstructor<M, S> screen) {
            event.register(ClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(type), () -> screen);
        }

        private static <T extends BlockEntity, S extends BlockEntityRenderState> void renderer(RegisterEvent event, BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> renderer) {
            event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), () -> renderer);
        }

        *///?} else {
        @SubscribeEvent
        public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
            ColossalFurnaceParticles.registerProviders(event);
        }

        //?}
        @SubscribeEvent
        //? if forge {
        /*public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                MenuScreens.register(ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
                BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
                MenuScreens.register(ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
                BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
                MenuScreens.register(ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
                BlockEntityRenderers.register(ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
            });
        *///?} else if >=26.4 {
        /*public static void registerRenderPipelines(RegisterRenderPipelinesEvent event) {
            event.registerStaticPipeline(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE, RenderPassLayouts.COLOR_DEPTH);
            ShaderPackPipelines.assignEntityPrograms(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE);
        *///?} else if >=26 {
        /*public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
            event.register(ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
            event.register(ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
        }

        @SubscribeEvent
        public static void registerRenderPipelines(RegisterRenderPipelinesEvent event) {
            event.registerPipeline(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE);
            ShaderPackPipelines.assignEntityPrograms(ColossalFurnaceRenderTypes.BLOCK_SHADED_CUTOUT_PIPELINE);
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
        *///?} else {
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(ModMenus.COLOSSAL_FURNACE.get(), ColossalFurnaceScreen::new);
            event.register(ModMenus.COLOSSAL_SMOKER.get(), ColossalSmokerScreen::new);
            event.register(ModMenus.COLOSSAL_BLAST_FURNACE.get(), ColossalBlastFurnaceScreen::new);
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(ModBlockEntities.COLOSSAL_FURNACE_CORE.get(), ColossalFurnaceRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.COLOSSAL_SMOKER_CORE.get(), ColossalSmokerRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.COLOSSAL_BLAST_FURNACE_CORE.get(), ColossalBlastFurnaceRenderer::new);
        //?}
        }

    }
}
//?}

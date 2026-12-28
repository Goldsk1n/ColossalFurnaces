package com.colossalfurnaces.client.render;

//? if >=26.4 {
/*import com.colossalfurnaces.ColossalFurnacesMod;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.BindGroupLayouts;
*///?} else if >=26.3 {
/*import com.colossalfurnaces.ColossalFurnacesMod;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
*///?} else if >=26.2 {
/*import com.colossalfurnaces.ColossalFurnacesMod;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
*///?} else if >=26 {
/*import com.colossalfurnaces.ColossalFurnacesMod;
import com.mojang.blaze3d.pipeline.RenderPipeline;
*///?} else {
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
//?}
import java.util.function.Function;
//? if forge {
/*import net.minecraft.Util;
import net.minecraft.client.renderer.RenderType;
*///?} else if >=26 {
/*import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
*///?} else {
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
//?}
import net.minecraft.resources.ResourceLocation;
//? if fabric && >=26 {
/*import net.minecraft.util.Util;
*///?} else if fabric {
//?} else if forge {
/*import net.minecraftforge.client.ForgeHooksClient;
*///?} else if >=26 {
/*import net.minecraft.util.Util;
*///?} else {
import net.neoforged.neoforge.client.ClientHooks;
//?}

//? if forge {
/*public final class ColossalFurnaceRenderTypes extends RenderType {
    private static final Function<ResourceLocation, RenderType> BLOCK_SHADED_CUTOUT = Util.memoize(texture -> {
        // The loader's unlit shader still samples the lightmap; only entity diffuse shading is omitted.
        CompositeState state = CompositeState.builder()
                .setShaderState(new ShaderStateShard(ForgeHooksClient.ClientEvents::getEntityTranslucentUnlitShader))
                .setTextureState(new TextureStateShard(texture, false, false))
                .setTransparencyState(NO_TRANSPARENCY)
                .setCullState(NO_CULL)
                .setLightmapState(LIGHTMAP)
                .setOverlayState(OVERLAY)
                .createCompositeState(true);
        return create("colossalfurnaces_block_shaded_cutout", DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS, 256, true, false, state);
    });
*///?} else if >=26.4 {
/*public final class ColossalFurnaceRenderTypes {
    // Vanilla's entity cutout, spelled out since 26.4 has no entity snippet any more, but with block face shading only in
    // vertex colors.
    public static final RenderPipeline BLOCK_SHADED_CUTOUT_PIPELINE = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
            .withLocation(ResourceLocation.fromNamespaceAndPath(ColossalFurnacesMod.MOD_ID, "pipeline/block_shaded_cutout"))
            .withVertexShader("core/entity")
            .withFragmentShader("core/entity")
            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withShaderDefine("NO_CARDINAL_LIGHTING")
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
            .withCull(false)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();
    private static final Function<ResourceLocation, RenderType> BLOCK_SHADED_CUTOUT = Util.memoize(texture ->
            RenderType.create("colossalfurnaces_block_shaded_cutout",
                    RenderSetup.nonOitBuilder(BLOCK_SHADED_CUTOUT_PIPELINE)
                            .withTexture("Sampler0", texture)
                            .useLightmap()
                            .useOverlay()
                            .affectsCrumbling()
                            .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                            .createRenderSetup()));
*///?} else if >=26.2 {
/*public final class ColossalFurnaceRenderTypes {
    // Keep cutout/depth/lightmap behavior, but apply block face shading only in vertex colors.
    public static final RenderPipeline BLOCK_SHADED_CUTOUT_PIPELINE = RenderPipeline.builder(RenderPipelines.ENTITY_SNIPPET)
            .withLocation(ResourceLocation.fromNamespaceAndPath(ColossalFurnacesMod.MOD_ID, "pipeline/block_shaded_cutout"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withShaderDefine("NO_CARDINAL_LIGHTING")
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withCull(false)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .build();
    private static final Function<ResourceLocation, RenderType> BLOCK_SHADED_CUTOUT = Util.memoize(texture ->
            RenderType.create("colossalfurnaces_block_shaded_cutout",
                    RenderSetup.builder(BLOCK_SHADED_CUTOUT_PIPELINE)
                            .withTexture("Sampler0", texture)
                            .useLightmap()
                            .useOverlay()
                            .affectsCrumbling()
                            .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                            .createRenderSetup()));
*///?} else if >=26 {
/*public final class ColossalFurnaceRenderTypes {
    // Keep cutout/depth/lightmap behavior, but apply block face shading only in vertex colors.
    public static final RenderPipeline BLOCK_SHADED_CUTOUT_PIPELINE = RenderPipeline.builder(RenderPipelines.ENTITY_SNIPPET)
            .withLocation(ResourceLocation.fromNamespaceAndPath(ColossalFurnacesMod.MOD_ID, "pipeline/block_shaded_cutout"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withShaderDefine("NO_CARDINAL_LIGHTING")
            .withSampler("Sampler1")
            .withCull(false)
            .build();
    private static final Function<ResourceLocation, RenderType> BLOCK_SHADED_CUTOUT = Util.memoize(texture ->
            RenderType.create("colossalfurnaces_block_shaded_cutout",
                    RenderSetup.builder(BLOCK_SHADED_CUTOUT_PIPELINE)
                            .withTexture("Sampler0", texture)
                            .useLightmap()
                            .useOverlay()
                            .affectsCrumbling()
                            .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                            .createRenderSetup()));
*///?} else if fabric {
/*public final class ColossalFurnaceRenderTypes {
    // Fabric has no unlit entity shader: vanilla's cutout type, and the renderer gives every vertex an upward normal so
    // the shader adds no shading of its own (the face shading is in the vertex colour)
    private static final Function<ResourceLocation, RenderType> BLOCK_SHADED_CUTOUT = Util.memoize(texture -> RenderType.entityCutoutNoCull(texture));
*///?} else {
public final class ColossalFurnaceRenderTypes {
    private static final Function<ResourceLocation, RenderType> BLOCK_SHADED_CUTOUT = Util.memoize(texture -> {
        // The loader's unlit shader still samples the lightmap; only entity diffuse shading is omitted.
        RenderType.CompositeState state = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(ClientHooks.ClientEvents::getEntityTranslucentUnlitShader))
                .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                .setTransparencyState(RenderType.NO_TRANSPARENCY)
                .setCullState(RenderType.NO_CULL)
                .setLightmapState(RenderType.LIGHTMAP)
                .setOverlayState(RenderType.OVERLAY)
                .createCompositeState(true);
        return RenderType.create("colossalfurnaces_block_shaded_cutout", DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS, 256, true, false, state);
    });
//?}

    private ColossalFurnaceRenderTypes() {
        //? if forge {
        /*super("colossalfurnaces_render_types", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS,
                256, false, false, () -> {}, () -> {});
        *///?}
    }

    public static RenderType blockShadedCutout(ResourceLocation texture) {
        //? if !fabric && <26 {
        // Iris and Oculus draw nothing with the loader's unlit shader; under a pack its own lighting replaces it anyway
        if (ShaderPackPipelines.shaderPackInUse()) {
            return RenderType.entityCutoutNoCull(texture);
        }
        //?}
        return BLOCK_SHADED_CUTOUT.apply(texture);
    }
}

package com.colossalfurnaces.client;

import com.colossalfurnaces.registry.ModParticles;
import net.minecraft.client.multiplayer.ClientLevel;
//? if forge {
/*import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.RisingParticle;
*///?} else {
import net.minecraft.client.particle.FlameParticle;
//?}
import net.minecraft.client.particle.SmokeParticle;
import net.minecraft.client.particle.SpriteSet;
//? if fabric && >=26 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
*///?} else if fabric {
/*import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
*///?} else if forge {
/*import net.minecraft.util.Mth;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
*///?} else if >=26.4 {
/*import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
*///?} else if >=26 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
*///?} else {
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
//?}

public final class ColossalFurnaceParticles {
    private ColossalFurnaceParticles() {
    }

    //? if fabric {
    /*public static void registerProviders() {
    *///?} else if >=26.4 {
    /*private static <T extends ParticleOptions> void register(RegisterEvent event, ParticleType<T> type, ParticleResources.SpriteParticleRegistration<T> provider) {
        event.register(ClientRegistries.PARTICLE_PROVIDER, BuiltInRegistries.PARTICLE_TYPE.getKey(type),
                () -> ParticleResources.instantiateSpriteParticleRegistration(type, provider));
    }

    public static void registerProviders(RegisterEvent event) {
    *///?} else {
    public static void registerProviders(RegisterParticleProvidersEvent event) {
    //?}
        for (ModParticles.Entry entry : ModParticles.ENTRIES) {
            //? if fabric && >=26 {
            /*ParticleProviderRegistry.getInstance().register(entry.type().get(), sprites -> {
            *///?} else if fabric {
            /*ParticleFactoryRegistry.getInstance().register(entry.type().get(), sprites -> {
            *///?} else if >=26.4 {
            /*register(event, entry.type().get(), sprites -> {
            *///?} else {
            event.registerSpriteSet(entry.type().get(), sprites -> {
            //?}
                if (entry.flame()) {
                    //? if >=26 {
                    /*return (options, level, x, y, z, vx, vy, vz, random) ->
                        new ScaledFlameParticle(level, x, y, z, vx, vy, vz, sprites.get(random), entry.scale());
                    *///?} else {
                    return (options, level, x, y, z, vx, vy, vz) ->
                        new ScaledFlameParticle(level, x, y, z, vx, vy, vz, sprites, entry.scale());
                    //?}
                }
                //? if >=26 {
                /*return (options, level, x, y, z, vx, vy, vz, random) ->
                *///?} else {
                return (options, level, x, y, z, vx, vy, vz) ->
                //?}
                        new ScaledSmokeParticle(level, x, y, z, vx, vy, vz, sprites, entry.scale());
            });
        }
    }

    //? if forge {
    /*// Forge 1.20.1 has a package-private flame constructor; preserve its vanilla behavior here.
    private static final class ScaledFlameParticle extends RisingParticle {
    *///?} else {
    private static final class ScaledFlameParticle extends FlameParticle {
    //?}
        private ScaledFlameParticle(ClientLevel level, double x, double y, double z,
                                    //? if >=26 {
                                    /*double vx, double vy, double vz, TextureAtlasSprite sprite, float scale) {
            super(level, x, y, z, vx, vy, vz, sprite);
                                    *///?} else {
                                    double vx, double vy, double vz, SpriteSet sprites, float scale) {
            super(level, x, y, z, vx, vy, vz);
            this.pickSprite(sprites);
                                    //?}
            this.quadSize *= scale;
        //? if forge {
        /*}

        @Override
        public ParticleRenderType getRenderType() {
            return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
        }

        @Override
        public void move(double x, double y, double z) {
            this.setBoundingBox(this.getBoundingBox().move(x, y, z));
            this.setLocationFromBoundingbox();
        }

        @Override
        public float getQuadSize(float partialTick) {
            float ageRatio = (this.age + partialTick) / this.lifetime;
            return this.quadSize * (1.0F - ageRatio * ageRatio * 0.5F);
        }

        @Override
        public int getLightColor(float partialTick) {
            float ageRatio = Mth.clamp((this.age + partialTick) / this.lifetime, 0.0F, 1.0F);
            int light = super.getLightColor(partialTick);
            int blockLight = Math.min(240, (light & 255) + (int) (ageRatio * 15.0F * 16.0F));
            return blockLight | ((light >> 16 & 255) << 16);
        *///?}
        }
    }

    private static final class ScaledSmokeParticle extends SmokeParticle {
        private ScaledSmokeParticle(ClientLevel level, double x, double y, double z,
                                    double vx, double vy, double vz, SpriteSet sprites, float scale) {
            super(level, x, y, z, vx, vy, vz, 1.0F, sprites);
            // Keep vanilla lifetime and collision bounds; scale the quad and all motion equally.
            this.quadSize *= scale;
            this.xd *= scale;
            this.yd *= scale;
            this.zd *= scale;
            this.gravity *= scale;
        }
    }
}

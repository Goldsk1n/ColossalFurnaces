package com.colossalfurnaces.fabric.mixin;

import com.colossalfurnaces.gametest.ColossalFurnaceGameTests;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Fabric 26.x, game test runs only: the generated game tests go into the test registry just before it freezes, as
 * NeoForge's test registration event puts them there (Fabric's own API only registers annotated methods).
 */
@Mixin(MappedRegistry.class)
abstract class MappedRegistryMixin<T> {
    @Shadow
    public abstract ResourceKey<? extends Registry<T>> key();

    @SuppressWarnings("unchecked")
    @Inject(method = "freeze", at = @At("HEAD"))
    private void colossalfurnaces$addGameTests(CallbackInfoReturnable<Registry<T>> callback) {
        if (Registries.TEST_INSTANCE.equals(this.key()) && ColossalFurnaceGameTests.enabled()) {
            ColossalFurnaceGameTests.registerTests((Registry<GameTestInstance>) (Object) this);
        }
    }
}

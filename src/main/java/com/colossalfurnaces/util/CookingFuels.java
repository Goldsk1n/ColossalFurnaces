package com.colossalfurnaces.util;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

/**
 * Fuel from 26.3 on, where it is an item component ({@code cooking_fuel}) whose burn time and cooking speed depend on
 * the block burning it: vanilla's smoker and blast furnace cook twice as fast (before 26.3 their recipes were twice as
 * short instead) and, as on every version, burn a fuel half as long as a furnace. As in 1.0, every Core gets a fuel's
 * full furnace burn time, and Colossal Smokers and Blast Furnaces cook at their vanilla machine's speed, so the mod
 * keeps its 2x specialists and equal fuel value per family; datapack changes to fuels still apply.
 */
public final class CookingFuels {
    private CookingFuels() {
    }

    public static boolean isFuel(ItemStack stack) {
        return stack.has(DataComponents.COOKING_FUEL);
    }

    /** The burn time a vanilla furnace gets from this fuel, for every family. */
    public static int burnTime(ServerLevel level, BlockEntity core, ItemStack fuel) {
        return ResolvableInt.getFromItem(fuel, DataComponents.COOKING_FUEL, CookingFuel::burnTime, context(level, core, RecipeType.SMELTING, fuel), 0);
    }

    /** The cooking speed this fuel gives the family's vanilla machine (2 in smokers and blast furnaces). */
    public static float speedMultiplier(ServerLevel level, BlockEntity core, RecipeType<?> type, ItemStack fuel) {
        if (!isFuel(fuel)) {
            return 1.0F;
        }
        return ResolvableFloat.getFromItem(fuel, DataComponents.COOKING_FUEL, CookingFuel::speedMultiplier, context(level, core, type, fuel), 1.0F);
    }

    /** The vanilla machine a Core cooks as. */
    public static BlockState vanillaMachine(RecipeType<?> type) {
        if (type == RecipeType.SMOKING) {
            return Blocks.SMOKER.defaultBlockState();
        }
        if (type == RecipeType.BLASTING) {
            return Blocks.BLAST_FURNACE.defaultBlockState();
        }
        return Blocks.FURNACE.defaultBlockState();
    }

    private static LootContext context(ServerLevel level, BlockEntity core, RecipeType<?> type, ItemStack fuel) {
        BlockPos pos = core.getBlockPos();
        LootParams.Builder params = new LootParams.Builder(level)
                .withParameter(LootContextParams.BLOCK_STATE, vanillaMachine(type))
                .withParameter(LootContextParams.BLOCK_ENTITY, core)
                .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                .withParameter(LootContextParams.CONTAINER, new SimpleContainer(fuel.copy()));
        //? if neoforge {
        /*params.withOptionalParameter(net.neoforged.neoforge.common.loot.NeoForgeLootContextParams.QUERIED_STACK, fuel);
        *///?}
        return new LootContext.Builder(params.create(LootContextParamSets.CONTAINER_PROCESS)).create(Optional.empty());
    }
}

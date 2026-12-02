package com.colossalfurnaces.block;

//? if forge || >=26.3 {
//?} else {
import com.mojang.serialization.MapCodec;
//?}
import com.colossalfurnaces.blockentity.ColossalFurnaceControllerBlockEntity;
import com.colossalfurnaces.blockentity.ColossalSmokerControllerBlockEntity;
import com.colossalfurnaces.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ColossalSmokerControllerBlock extends ColossalFurnaceControllerBlock {
    //? if forge || >=26.3 {
    //?} else {
    public static final MapCodec<ColossalSmokerControllerBlock> CODEC = simpleCodec(ColossalSmokerControllerBlock::new);

    //?}
    public ColossalSmokerControllerBlock(Properties properties) {
        super(properties);
    //? if forge || >=26.3 {
    //?} else {
    }

    @Override
    protected MapCodec<? extends ColossalFurnaceControllerBlock> codec() {
        return CODEC;
    //?}
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ColossalSmokerControllerBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return createTickerHelper(
                blockEntityType,
                ModBlockEntities.COLOSSAL_SMOKER_CORE.get(),
                //? if >=26 {
                /*level.isClientSide()
                *///?} else {
                level.isClientSide
                //?}
                        ? (tickLevel, tickPos, tickState, blockEntity) -> ColossalFurnaceControllerBlockEntity.clientTick(tickLevel, tickPos, tickState, blockEntity)
                        : (tickLevel, tickPos, tickState, blockEntity) -> ColossalFurnaceControllerBlockEntity.serverTick(tickLevel, tickPos, tickState, blockEntity)
        );
    }
}

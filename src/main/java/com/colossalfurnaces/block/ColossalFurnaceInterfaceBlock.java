package com.colossalfurnaces.block;

//? if forge || >=26.3 {
//?} else {
import com.mojang.serialization.MapCodec;
//?}
import com.colossalfurnaces.blockentity.ColossalFurnaceInterfaceBlockEntity;
import com.colossalfurnaces.blockentity.ColossalFurnaceInterfaceMode;
import com.colossalfurnaces.registry.ModBlockEntities;
import com.colossalfurnaces.util.ColossalFurnaceInteractionHelper;
import com.colossalfurnaces.util.ShellUpdateHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
//? if forge {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
//? if >=26 {
/*import net.minecraft.server.level.ServerLevel;
*///?}
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
//? if >=26 {
/*import net.minecraft.world.level.block.state.properties.EnumProperty;
*///?} else {
import net.minecraft.world.level.block.state.properties.DirectionProperty;
//?}
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
//? if fabric {
/*import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
*///?} else if forge {
/*import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
*///?} else {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
//?}
import org.jetbrains.annotations.Nullable;

public class ColossalFurnaceInterfaceBlock extends BaseEntityBlock implements EntityBlock {
    //? if forge {
    /*public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    *///?} else if >=26.3 {
    /*public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    *///?} else if >=26 {
    /*public static final MapCodec<ColossalFurnaceInterfaceBlock> CODEC = simpleCodec(ColossalFurnaceInterfaceBlock::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    *///?} else {
    public static final MapCodec<ColossalFurnaceInterfaceBlock> CODEC = simpleCodec(ColossalFurnaceInterfaceBlock::new);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    //?}
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty FORMED = BooleanProperty.create("formed");

    public ColossalFurnaceInterfaceBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(LIT, false).setValue(FORMED, false));
    //? if forge || >=26.3 {
    //?} else {
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    //?}
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return state.getValue(FORMED) ? RenderShape.INVISIBLE : RenderShape.MODEL;
    }

    @Override
    //? if >=26 {
    /*protected VoxelShape getOcclusionShape(BlockState state) {
        return state.getValue(FORMED) ? Shapes.empty() : super.getOcclusionShape(state);
    *///?} else {
    public VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getValue(FORMED) ? Shapes.empty() : super.getOcclusionShape(state, level, pos);
    //?}
    }

    @Override
    public VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(FORMED) ? Shapes.empty() : super.getVisualShape(state, level, pos, context);
    }

    @Override
    //? if >=26 {
    /*protected boolean propagatesSkylightDown(BlockState state) {
        return state.getValue(FORMED) || super.propagatesSkylightDown(state);
    *///?} else {
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getValue(FORMED) || super.propagatesSkylightDown(state, level, pos);
    //?}
    }

    @Override
    public float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getValue(FORMED) ? 1.0F : super.getShadeBrightness(state, level, pos);
    }

    @Override
    public boolean useShapeForLightOcclusion(BlockState state) {
        return !state.getValue(FORMED) && super.useShapeForLightOcclusion(state);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, LIT, FORMED);
    }

    @Override
    //? if forge {
    /*public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
    *///?} else {
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
    //?}
        if (state.getValue(FORMED)) {
            //? if forge {
            /*if (player.isShiftKeyDown() && player.getItemInHand(hand).isEmpty()) {
                if (level.isClientSide) {
            *///?} else if >=26 {
            /*if (player.isShiftKeyDown()) {
                if (level.isClientSide()) {
            *///?} else {
            if (player.isShiftKeyDown()) {
                if (level.isClientSide) {
            //?}
                    if (level.getBlockEntity(pos) instanceof ColossalFurnaceInterfaceBlockEntity interfaceBlockEntity) {
                        ColossalFurnaceInterfaceMode previewMode = interfaceBlockEntity.getMode().next();
                        //? if fabric {
                        /*if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
                        *///?} else if forge {
                        /*DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
                        *///?} else if >=26 {
                        /*if (FMLEnvironment.getDist() == Dist.CLIENT) {
                        *///?} else {
                        if (FMLEnvironment.dist == Dist.CLIENT) {
                        //?}
                            try {
                                Class<?> trackerClass = Class.forName("com.colossalfurnaces.client.ColossalFurnaceInterfaceHintTracker");
                                trackerClass.getMethod("showModeChanged", String.class, long.class).invoke(null, previewMode.getSerializedName(), 40L);
                                trackerClass.getMethod("suppressForTicks", long.class).invoke(null, 40L);
                            } catch (ReflectiveOperationException ignored) {
                            }
                        //? if forge {
                        /*});
                        *///?} else {
                        }
                        //?}
                    }
                }
                //? if >=26 {
                /*if (!level.isClientSide() && level.getBlockEntity(pos) instanceof ColossalFurnaceInterfaceBlockEntity interfaceBlockEntity) {
                *///?} else {
                if (!level.isClientSide && level.getBlockEntity(pos) instanceof ColossalFurnaceInterfaceBlockEntity interfaceBlockEntity) {
                //?}
                    interfaceBlockEntity.cycleMode();
                }
                //? if >=26 {
                /*return level.isClientSide() ? InteractionResult.SUCCESS : InteractionResult.SUCCESS_SERVER;
                *///?} else {
                return InteractionResult.sidedSuccess(level.isClientSide);
                //?}
            }
            return ColossalFurnaceInteractionHelper.tryOpenAssembledMenu(level, pos, player);
        }
        if (level.getBlockEntity(pos) instanceof ColossalFurnaceInterfaceBlockEntity) {
            //? if >=26 {
            /*return level.isClientSide() ? InteractionResult.SUCCESS : InteractionResult.SUCCESS_SERVER;
            *///?} else {
            return InteractionResult.sidedSuccess(level.isClientSide);
            //?}
        }
        return InteractionResult.PASS;
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);
        if (!state.is(oldState.getBlock())) {
            ShellUpdateHelper.notifyNearbyControllers(level, pos);
        }
    }

    @Override
    //? if >=26 {
    /*protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston) {
        super.affectNeighborsAfterRemoval(state, level, pos, movedByPiston);
        ShellUpdateHelper.notifyNearbyControllers(level, pos);
    *///?} else {
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            super.onRemove(state, level, pos, newState, isMoving);
            ShellUpdateHelper.notifyNearbyControllers(level, pos);
            return;
        }
        super.onRemove(state, level, pos, newState, isMoving);
    //?}
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, net.minecraft.world.item.ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        ShellUpdateHelper.notifyNearbyControllers(level, pos);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ColossalFurnaceInterfaceBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        //? if >=26 {
        /*if (level.isClientSide()) {
        *///?} else {
        if (level.isClientSide) {
        //?}
            return null;
        }
        return createTickerHelper(blockEntityType, ModBlockEntities.COLOSSAL_FURNACE_INTERFACE.get(), ColossalFurnaceInterfaceBlockEntity::serverTick);
    }

    @Override
    //? if forge {
    /*public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, net.minecraft.world.level.pathfinder.PathComputationType type) {
    *///?} else {
    protected boolean isPathfindable(BlockState state, net.minecraft.world.level.pathfinder.PathComputationType type) {
    //?}
        return false;
    }
}

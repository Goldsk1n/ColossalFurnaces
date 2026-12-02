package com.colossalfurnaces.blockentity;

import com.colossalfurnaces.registry.ModBlockEntities;
//? if fabric {
/*import com.colossalfurnaces.fabric.FabricItems;
import com.colossalfurnaces.fabric.HandlerStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
*///?} else if >=26 {
/*import com.colossalfurnaces.util.LegacyItemHandlerAdapter;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
//? if forge {
//?} else {
import net.minecraft.core.HolderLookup;
//?}
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
//? if >=26 {
//?} else {
import net.minecraft.world.Containers;
//?}
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
//? if fabric && >=26 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
*///?} else if fabric {
/*import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
*///?} else if forge {
/*import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
*///?} else if >=26 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemUtil;
*///?} else {
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
//?}
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class ColossalFurnaceInterfaceBlockEntity extends BlockEntity {
    private static final String TAG_MODE = "Mode";
    private static final long AUTO_TRANSFER_INTERVAL = 8L;
    private static final int AUTO_IMPORT_LIMIT = 64;
    private BlockPos controllerPos;
    private boolean formed;
    private ColossalFurnaceInterfaceMode mode = ColossalFurnaceInterfaceMode.UNIVERSAL;
    //? if fabric {
    /*private final IItemHandlerModifiable proxyHandler;
    private final Storage<ItemVariant> fabricStorage;
    *///?} else if forge {
    /*private LazyOptional<IItemHandler> proxyHandler = LazyOptional.empty();
    *///?} else if >=26 {
    /*private final IItemHandlerModifiable proxyHandler;
    private final ResourceHandler<ItemResource> transferHandler;
    *///?} else {
    private final IItemHandler proxyHandler;
    //?}

    public ColossalFurnaceInterfaceBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.COLOSSAL_FURNACE_INTERFACE.get(), pos, state);
    }

    protected ColossalFurnaceInterfaceBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state) {
        super(blockEntityType, pos, state);
        //? if fabric {
        /*this.proxyHandler = this.resolveItemHandler();
        this.fabricStorage = new HandlerStorage(this.proxyHandler);
        *///?} else if forge {
        /*this.proxyHandler = LazyOptional.of(this::resolveItemHandler);
        *///?} else if >=26 {
        /*this.proxyHandler = this.resolveItemHandler();
        this.transferHandler = new LegacyItemHandlerAdapter(this.proxyHandler);
        *///?} else {
        this.proxyHandler = this.resolveItemHandler();
        //?}
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ColossalFurnaceInterfaceBlockEntity blockEntity) {
        //? if >=26 {
        /*if (level.isClientSide() || !blockEntity.formed) {
        *///?} else {
        if (level.isClientSide || !blockEntity.formed) {
        //?}
            return;
        }

        ColossalFurnaceControllerBlockEntity controller = blockEntity.getLinkedController();
        if (controller == null) {
            blockEntity.setController(null, false);
            return;
        }

        if (Math.floorMod(level.getGameTime() + pos.asLong(), AUTO_TRANSFER_INTERVAL) == 0) {
            switch (blockEntity.mode) {
                case INPUT, FUEL -> blockEntity.tryAutoPull(controller);
                case OUTPUT -> blockEntity.tryAutoPushOutput(controller);
                case UNIVERSAL -> {
                }
            }
        }
    }

    public void setController(@Nullable BlockPos controllerPos, boolean formed) {
        this.controllerPos = controllerPos;
        this.formed = formed;
        this.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    public ColossalFurnaceInterfaceMode getMode() {
        return this.mode;
    }

    public void setMode(ColossalFurnaceInterfaceMode mode) {
        if (this.mode == mode) {
            return;
        }
        this.mode = mode;
        this.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    public ColossalFurnaceInterfaceMode cycleMode() {
        ColossalFurnaceInterfaceMode nextMode = this.mode.next();
        this.setMode(nextMode);
        return nextMode;
    }

    @Nullable
    public ColossalFurnaceControllerBlockEntity getLinkedController() {
        if (this.level == null || this.controllerPos == null) {
            return null;
        }
        if (this.level.getBlockEntity(this.controllerPos) instanceof ColossalFurnaceControllerBlockEntity controller && controller.isFormed()) {
            return controller;
        }
        return null;
    }

    public void openLinkedMenu(Player player) {
        ColossalFurnaceControllerBlockEntity controller = this.getLinkedController();
        if (controller != null) {
            controller.openMenu(player);
            return;
        }
        //? if >=26 {
        /*player.sendOverlayMessage(Component.translatable("message.colossalfurnaces.structure.interface_unlinked"));
        *///?} else {
        player.displayClientMessage(Component.translatable("message.colossalfurnaces.structure.interface_unlinked"), true);
        //?}
    }

    private void tryAutoPushOutput(ColossalFurnaceControllerBlockEntity controller) {
        for (Direction direction : this.getExternalDirections(controller)) {
            //? if fabric {
            /*if (this.level == null) {
            *///?} else if forge {
            /*BlockEntity targetBlockEntity = this.level != null ? this.level.getBlockEntity(this.worldPosition.relative(direction)) : null;
            if (targetBlockEntity == null) {
            *///?} else {
            if (this.level == null) {
            //?}
                continue;
            }
            //? if fabric {
            /*BlockPos targetPos = this.worldPosition.relative(direction);
            Storage<ItemVariant> targetHandler = FabricItems.find(this.level, targetPos, direction.getOpposite());
            *///?} else if forge {
/*
            LazyOptional<IItemHandler> targetCapability = targetBlockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, direction.getOpposite());
            if (!targetCapability.isPresent()) {
                continue;
            }

            IItemHandler targetHandler = targetCapability.orElse(null);
            *///?} else if >=26 {
            /*BlockPos targetPos = this.worldPosition.relative(direction);
            ResourceHandler<ItemResource> targetHandler = this.level.getCapability(Capabilities.Item.BLOCK, targetPos, direction.getOpposite());
            *///?} else {
            BlockPos targetPos = this.worldPosition.relative(direction);
            IItemHandler targetHandler = this.level.getCapability(Capabilities.ItemHandler.BLOCK, targetPos, direction.getOpposite());
            //?}
            if (targetHandler == null) {
                continue;
            }
            if (this.pushOneOutputStack(controller, targetHandler)) {
                return;
            }
        }
    }

    //? if fabric {
    /*private boolean pushOneOutputStack(ColossalFurnaceControllerBlockEntity controller, Storage<ItemVariant> targetHandler) {
    *///?} else if >=26 {
    /*private boolean pushOneOutputStack(ColossalFurnaceControllerBlockEntity controller, ResourceHandler<ItemResource> targetHandler) {
    *///?} else {
    private boolean pushOneOutputStack(ColossalFurnaceControllerBlockEntity controller, IItemHandler targetHandler) {
    //?}
        for (int slot = 0; slot < controller.getOutputSlotCount(); slot++) {
            ItemStack simulatedExtract = controller.getOutputHandler().extractItem(slot, controller.getOutputHandler().getSlotLimit(slot), true);
            if (simulatedExtract.isEmpty()) {
                continue;
            }

            //? if fabric {
            /*ItemStack simulatedRemainder = FabricItems.insert(targetHandler, simulatedExtract, true);
            *///?} else if >=26 {
            /*ItemStack simulatedRemainder = ItemUtil.insertItemReturnRemaining(targetHandler, simulatedExtract, true, null);
            *///?} else {
            ItemStack simulatedRemainder = ItemHandlerHelper.insertItem(targetHandler, simulatedExtract, true);
            //?}
            int movedAmount = simulatedExtract.getCount() - simulatedRemainder.getCount();
            if (movedAmount <= 0) {
                continue;
            }

            ItemStack extracted = controller.getOutputHandler().extractItem(slot, movedAmount, false);
            //? if fabric {
            /*ItemStack remainder = FabricItems.insert(targetHandler, extracted, false);
            *///?} else if >=26 {
            /*ItemStack remainder = ItemUtil.insertItemReturnRemaining(targetHandler, extracted, false, null);
            *///?} else {
            ItemStack remainder = ItemHandlerHelper.insertItem(targetHandler, extracted, false);
            //?}
            if (!remainder.isEmpty()) {
                controller.getOutputHandler().insertItem(slot, remainder, false);
            }
            return true;
        }
        return false;
    }

    private void tryAutoPull(ColossalFurnaceControllerBlockEntity controller) {
        if (this.level == null) {
            return;
        }
        //? if >=26 || fabric {
        //?} else {
        IItemHandler destination = this.mode == ColossalFurnaceInterfaceMode.INPUT
                ? controller.getInputHandler() : controller.getFuelHandler();
        //?}
        for (Direction direction : this.getExternalDirections(controller)) {
            BlockPos sourcePos = this.worldPosition.relative(direction);
            if (!this.level.hasChunkAt(sourcePos)) {
                continue;
            }
            //? if fabric {
            /*Storage<ItemVariant> source = FabricItems.find(this.level, sourcePos, direction.getOpposite());
            // Fabric's transactions roll both inventories back if extraction or insertion fails.
            if (source != null && FabricItems.moveFirst(source, this.fabricStorage,
                    stack -> this.mode == ColossalFurnaceInterfaceMode.INPUT ? controller.isSmeltable(stack) : controller.isFuel(stack),
                    AUTO_IMPORT_LIMIT)) {
            *///?} else if forge {
            /*BlockEntity source = this.level.getBlockEntity(sourcePos);
            IItemHandler sourceHandler = source == null ? null
                    : source.getCapability(ForgeCapabilities.ITEM_HANDLER, direction.getOpposite()).orElse(null);
            if (sourceHandler != null && this.pullOneStack(controller, sourceHandler, destination)) {
            *///?} else if >=26 {
            /*ResourceHandler<ItemResource> source = this.level.getCapability(
                    Capabilities.Item.BLOCK, sourcePos, direction.getOpposite());
            // Native transfer transactions roll both inventories back if extraction or insertion fails.
            if (ResourceHandlerUtil.moveFirst(source, this.transferHandler,
                    resource -> this.mode == ColossalFurnaceInterfaceMode.INPUT
                            ? controller.isSmeltable(resource.toStack()) : controller.isFuel(resource.toStack()),
                    AUTO_IMPORT_LIMIT, null) != null) {
            *///?} else {
            IItemHandler sourceHandler = this.level.getCapability(
                    Capabilities.ItemHandler.BLOCK, sourcePos, direction.getOpposite());
            if (sourceHandler != null && this.pullOneStack(controller, sourceHandler, destination)) {
            //?}
                return;
            }
        }
    //? if >=26 || fabric {
    //?} else {
    }

    private boolean isAutoImportCandidate(ColossalFurnaceControllerBlockEntity controller, ItemStack stack) {
        return !stack.isEmpty() && (this.mode == ColossalFurnaceInterfaceMode.INPUT
                ? controller.isSmeltable(stack) : controller.isFuel(stack));
    }

    private boolean pullOneStack(ColossalFurnaceControllerBlockEntity controller,
                                 IItemHandler source, IItemHandler destination) {
        for (int slot = 0; slot < source.getSlots(); slot++) {
            ItemStack offered = source.extractItem(slot, AUTO_IMPORT_LIMIT, true);
            if (!this.isAutoImportCandidate(controller, offered)) {
                continue;
            }
            int accepted = offered.getCount() - ItemHandlerHelper.insertItem(destination, offered, true).getCount();
            if (accepted <= 0) {
                continue;
            }
            ItemStack extracted = source.extractItem(slot, accepted, false);
            if (extracted.isEmpty()) {
                continue;
            }
            ItemStack remainder = this.isAutoImportCandidate(controller, extracted)
                    ? ItemHandlerHelper.insertItem(destination, extracted, false) : extracted;
            int moved = extracted.getCount() - remainder.getCount();
            if (!remainder.isEmpty()) {
                ItemStack unrestored = source.insertItem(slot, remainder, false);
                if (!unrestored.isEmpty()) {
                    // A nonstandard source may reject rollback; preserve those items rather than discard them.
                    Containers.dropItemStack(this.level, this.worldPosition.getX() + 0.5D,
                            this.worldPosition.getY() + 0.5D, this.worldPosition.getZ() + 0.5D, unrestored);
                }
            }
            if (moved > 0) {
                return true;
            }
        }
        return false;
    //?}
    }

    private List<Direction> getExternalDirections(ColossalFurnaceControllerBlockEntity controller) {
        List<Direction> directions = new ArrayList<>(3);
        BlockPos minPos = controller.getMinPos();
        BlockPos maxPos = controller.getMaxPos();
        BlockPos pos = this.worldPosition;

        if (pos.getX() == minPos.getX()) {
            directions.add(Direction.WEST);
        }
        if (pos.getX() == maxPos.getX()) {
            directions.add(Direction.EAST);
        }
        if (pos.getY() == minPos.getY()) {
            directions.add(Direction.DOWN);
        }
        if (pos.getY() == maxPos.getY()) {
            directions.add(Direction.UP);
        }
        if (pos.getZ() == minPos.getZ()) {
            directions.add(Direction.NORTH);
        }
        if (pos.getZ() == maxPos.getZ()) {
            directions.add(Direction.SOUTH);
        }

        Direction facing = this.getBlockState().getOptionalValue(com.colossalfurnaces.block.ColossalFurnaceInterfaceBlock.FACING).orElse(null);
        if (facing != null) {
            int index = directions.indexOf(facing);
            if (index > 0) {
                directions.remove(index);
                directions.add(0, facing);
            }
        }

        return directions;
    }

    //? if >=26 || fabric {
    /*private IItemHandlerModifiable resolveItemHandler() {
        return new IItemHandlerModifiable() {
    *///?} else {
    private IItemHandler resolveItemHandler() {
        return new IItemHandler() {
    //?}
            @Override
            public int getSlots() {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return 0;
                }
                return switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    //? if forge {
                    /*case UNIVERSAL -> controller.getCapability(ForgeCapabilities.ITEM_HANDLER).map(IItemHandler::getSlots).orElse(0);
                    *///?} else {
                    case UNIVERSAL -> controller.getAutomationHandler().getSlots();
                    //?}
                    case INPUT -> controller.getInputSlotCount();
                    case FUEL -> controller.getFuelSlotCount();
                    case OUTPUT -> controller.getOutputSlotCount();
                };
            }

            @Override
            public @NotNull net.minecraft.world.item.ItemStack getStackInSlot(int slot) {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return net.minecraft.world.item.ItemStack.EMPTY;
                }
                return switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    //? if forge {
                    /*case UNIVERSAL -> controller.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> handler.getStackInSlot(slot)).orElse(net.minecraft.world.item.ItemStack.EMPTY);
                    *///?} else {
                    case UNIVERSAL -> controller.getAutomationHandler().getStackInSlot(slot);
                    //?}
                    case INPUT -> slot >= 0 && slot < controller.getInputSlotCount() ? controller.getInputHandler().getStackInSlot(slot) : net.minecraft.world.item.ItemStack.EMPTY;
                    case FUEL -> slot >= 0 && slot < controller.getFuelSlotCount() ? controller.getFuelHandler().getStackInSlot(slot) : net.minecraft.world.item.ItemStack.EMPTY;
                    case OUTPUT -> slot >= 0 && slot < controller.getOutputSlotCount() ? controller.getOutputHandler().getStackInSlot(slot) : net.minecraft.world.item.ItemStack.EMPTY;
                };
            //? if >=26 || fabric {
            /*}

            @Override
            public void setStackInSlot(int slot, @NotNull ItemStack stack) {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return;
                }
                switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    case UNIVERSAL -> ((IItemHandlerModifiable) controller.getAutomationHandler()).setStackInSlot(slot, stack);
                    case INPUT -> {
                        if (slot >= 0 && slot < controller.getInputSlotCount()) {
                            controller.getInputHandler().setStackInSlot(slot, stack);
                        }
                    }
                    case FUEL -> {
                        if (slot >= 0 && slot < controller.getFuelSlotCount()) {
                            controller.getFuelHandler().setStackInSlot(slot, stack);
                        }
                    }
                    case OUTPUT -> {
                        if (slot >= 0 && slot < controller.getOutputSlotCount()) {
                            controller.getOutputHandler().setStackInSlot(slot, stack);
                        }
                    }
                }
            *///?}
            }

            @Override
            public @NotNull net.minecraft.world.item.ItemStack insertItem(int slot, @NotNull net.minecraft.world.item.ItemStack stack, boolean simulate) {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return stack;
                }
                return switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    //? if forge {
                    /*case UNIVERSAL -> controller.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> handler.insertItem(slot, stack, simulate)).orElse(stack);
                    *///?} else {
                    case UNIVERSAL -> controller.getAutomationHandler().insertItem(slot, stack, simulate);
                    //?}
                    case INPUT -> controller.isSmeltable(stack) && slot >= 0 && slot < controller.getInputSlotCount()
                            ? controller.getInputHandler().insertItem(slot, stack, simulate) : stack;
                    case FUEL -> controller.isFuel(stack) && slot >= 0 && slot < controller.getFuelSlotCount()
                            ? controller.getFuelHandler().insertItem(slot, stack, simulate) : stack;
                    case OUTPUT -> stack;
                };
            }

            @Override
            public @NotNull net.minecraft.world.item.ItemStack extractItem(int slot, int amount, boolean simulate) {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return net.minecraft.world.item.ItemStack.EMPTY;
                }
                return switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    //? if forge {
                    /*case UNIVERSAL -> controller.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> handler.extractItem(slot, amount, simulate)).orElse(net.minecraft.world.item.ItemStack.EMPTY);
                    *///?} else {
                    case UNIVERSAL -> controller.getAutomationHandler().extractItem(slot, amount, simulate);
                    //?}
                    case INPUT, FUEL -> net.minecraft.world.item.ItemStack.EMPTY;
                    case OUTPUT -> slot >= 0 && slot < controller.getOutputSlotCount()
                            ? controller.getOutputHandler().extractItem(slot, amount, simulate)
                            : net.minecraft.world.item.ItemStack.EMPTY;
                };
            }

            @Override
            public int getSlotLimit(int slot) {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return 0;
                }
                return switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    //? if forge {
                    /*case UNIVERSAL -> controller.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> handler.getSlotLimit(slot)).orElse(0);
                    *///?} else {
                    case UNIVERSAL -> controller.getAutomationHandler().getSlotLimit(slot);
                    //?}
                    case INPUT -> slot >= 0 && slot < controller.getInputSlotCount() ? controller.getInputHandler().getSlotLimit(slot) : 0;
                    case FUEL -> slot >= 0 && slot < controller.getFuelSlotCount() ? controller.getFuelHandler().getSlotLimit(slot) : 0;
                    case OUTPUT -> slot >= 0 && slot < controller.getOutputSlotCount() ? controller.getOutputHandler().getSlotLimit(slot) : 0;
                };
            }

            @Override
            public boolean isItemValid(int slot, @NotNull net.minecraft.world.item.ItemStack stack) {
                ColossalFurnaceControllerBlockEntity controller = ColossalFurnaceInterfaceBlockEntity.this.getLinkedController();
                if (controller == null) {
                    return false;
                }
                return switch (ColossalFurnaceInterfaceBlockEntity.this.mode) {
                    //? if forge {
                    /*case UNIVERSAL -> controller.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> handler.isItemValid(slot, stack)).orElse(false);
                    *///?} else {
                    case UNIVERSAL -> controller.getAutomationHandler().isItemValid(slot, stack);
                    //?}
                    case INPUT -> controller.isSmeltable(stack) && slot >= 0 && slot < controller.getInputSlotCount();
                    case FUEL -> controller.isFuel(stack) && slot >= 0 && slot < controller.getFuelSlotCount();
                    case OUTPUT -> false;
                };
            }
        };
    }

    @Override
    //? if forge {
    /*public void load(CompoundTag tag) {
        super.load(tag);
        this.formed = tag.getBoolean("Formed");
        this.mode = ColossalFurnaceInterfaceMode.byName(tag.getString(TAG_MODE));
        if (tag.contains("ControllerX")) {
            this.controllerPos = new BlockPos(tag.getInt("ControllerX"), tag.getInt("ControllerY"), tag.getInt("ControllerZ"));
        } else {
            this.controllerPos = null;
        }
    *///?} else if >=26 {
    /*protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.formed = input.getBooleanOr("Formed", false);
        this.mode = ColossalFurnaceInterfaceMode.byName(input.getStringOr(TAG_MODE, "universal"));
        this.controllerPos = input.read("ControllerPos", BlockPos.CODEC).orElse(null);
    *///?} else {
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.formed = tag.getBoolean("Formed");
        this.mode = ColossalFurnaceInterfaceMode.byName(tag.getString(TAG_MODE));
        if (tag.contains("ControllerX")) {
            this.controllerPos = new BlockPos(tag.getInt("ControllerX"), tag.getInt("ControllerY"), tag.getInt("ControllerZ"));
        } else {
            this.controllerPos = null;
        }
    //?}
    }

    @Override
    //? if forge {
    /*protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putBoolean("Formed", this.formed);
        tag.putString(TAG_MODE, this.mode.getSerializedName());
    *///?} else if >=26 {
    /*protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putBoolean("Formed", this.formed);
        output.putString(TAG_MODE, this.mode.getSerializedName());
    *///?} else {
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("Formed", this.formed);
        tag.putString(TAG_MODE, this.mode.getSerializedName());
    //?}
        if (this.controllerPos != null) {
            //? if >=26 {
            /*output.store("ControllerPos", BlockPos.CODEC, this.controllerPos);
            *///?} else {
            tag.putInt("ControllerX", this.controllerPos.getX());
            tag.putInt("ControllerY", this.controllerPos.getY());
            tag.putInt("ControllerZ", this.controllerPos.getZ());
            //?}
        }
    }

    @Override
    //? if forge {
    /*public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    *///?} else {
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    //?}
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    //? if forge {
    /*@Override
    public void invalidateCaps() {
        super.invalidateCaps();
        this.proxyHandler.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        this.proxyHandler = LazyOptional.of(this::resolveItemHandler);
    }

    @Override
    public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction side) {
        if (capability == ForgeCapabilities.ITEM_HANDLER) {
            return this.proxyHandler.cast();
        }
        return super.getCapability(capability, side);
    *///?} else {
    public IItemHandler getItemHandler() {
        return this.proxyHandler;
    //?}
    }
    //? if fabric {
    /*
    /^* What hoppers, pipes and other mods see through Fabric's transfer API. ^/
    public Storage<ItemVariant> getFabricStorage() {
        return this.fabricStorage;
    }
    *///?} else if >=26 {
/*
    public ResourceHandler<ItemResource> getTransferHandler() {
        return this.transferHandler;
    }
    *///?}
}

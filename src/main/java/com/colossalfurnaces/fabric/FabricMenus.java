package com.colossalfurnaces.fabric;

import io.netty.buffer.Unpooled;
//? if >=26 {
/*import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
*///?} else {
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

/**
 * Menus that carry their machine's position to the client, as NeoForge's menu types with extra data do: the
 * menus' own buffer constructors are reused, with the position written into a buffer on arrival.
 */
public final class FabricMenus {
    private FabricMenus() {
    }

    public interface BufferFactory<T extends AbstractContainerMenu> {
        T create(int containerId, Inventory inventory, FriendlyByteBuf buffer);
    }

    public static <T extends AbstractContainerMenu> MenuType<T> create(BufferFactory<T> factory) {
        //? if >=26 {
        /*return new ExtendedMenuType<>((containerId, inventory, pos) -> factory.create(containerId, inventory, buffer(pos)), BlockPos.STREAM_CODEC);
        *///?} else {
        return new ExtendedScreenHandlerType<>((containerId, inventory, pos) -> factory.create(containerId, inventory, buffer(pos)), BlockPos.STREAM_CODEC);
        //?}
    }

    private static FriendlyByteBuf buffer(BlockPos pos) {
        FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer());
        buffer.writeBlockPos(pos);
        return buffer;
    }

    public static void open(ServerPlayer player, MenuProvider provider, BlockPos pos) {
        //? if >=26 {
        /*player.openMenu(new ExtendedMenuProvider<BlockPos>() {
        *///?} else {
        player.openMenu(new ExtendedScreenHandlerFactory<BlockPos>() {
        //?}
            @Override
            //? if >=26 {
            /*public BlockPos getScreenOpeningData(ServerPlayer opening) {
            *///?} else {
            public BlockPos getScreenOpeningData(ServerPlayer opening) {
            //?}
                return pos;
            }

            @Override
            public Component getDisplayName() {
                return provider.getDisplayName();
            }

            @Override
            public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player opening) {
                return provider.createMenu(containerId, inventory, opening);
            }
        });
    }
}

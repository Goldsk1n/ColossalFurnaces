package com.colossalfurnaces.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
//? if forge {
//?} else {
import net.minecraft.world.item.Item;
//?}
import net.minecraft.world.item.TooltipFlag;
//? if forge {
/*import net.minecraft.world.level.Level;
*///?} else if >=26 {
/*import net.minecraft.world.item.component.TooltipDisplay;
*///?}
import net.minecraft.world.level.block.Block;
//? if forge {
/*import org.jetbrains.annotations.Nullable;
*///?}

import java.util.List;
//? if >=26 {
/*import java.util.function.Consumer;
*///?}

public class ColossalFurnaceInterfaceBlockItem extends BlockItem {
    public ColossalFurnaceInterfaceBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    //? if forge {
    /*public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.colossalfurnaces.interface.configure").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, level, tooltip, flag);
    *///?} else if >=26 {
    /*public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.colossalfurnaces.interface.configure").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, display, tooltip, flag);
    *///?} else {
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.colossalfurnaces.interface.configure").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, tooltip, flag);
    //?}
    }
}

package com.colossalfurnaces.registry;

import com.colossalfurnaces.ColossalFurnacesMod;
import com.colossalfurnaces.menu.ColossalBlastFurnaceMenu;
import com.colossalfurnaces.menu.ColossalFurnaceMenu;
import com.colossalfurnaces.menu.ColossalSmokerMenu;
//? if forge {
//?} else {
import net.minecraft.core.registries.Registries;
//?}
import net.minecraft.world.inventory.MenuType;
//? if forge {
/*import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
*///?} else {
//? if fabric {
/*import com.colossalfurnaces.fabric.FabricMenus;
*///?} else {
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
//?}
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
//?}

public final class ModMenus {
    //? if forge {
    /*public static final DeferredRegister<MenuType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ColossalFurnacesMod.MOD_ID);
    *///?} else {
    public static final DeferredRegister<MenuType<?>> REGISTER = DeferredRegister.create(Registries.MENU, ColossalFurnacesMod.MOD_ID);
    //?}

    //? if forge {
    /*public static final RegistryObject<MenuType<ColossalFurnaceMenu>> COLOSSAL_FURNACE =
            REGISTER.register("colossal_furnace", () -> IForgeMenuType.create(ColossalFurnaceMenu::new));
    public static final RegistryObject<MenuType<ColossalSmokerMenu>> COLOSSAL_SMOKER =
            REGISTER.register("colossal_smoker", () -> IForgeMenuType.create(ColossalSmokerMenu::new));
    public static final RegistryObject<MenuType<ColossalBlastFurnaceMenu>> COLOSSAL_BLAST_FURNACE =
            REGISTER.register("colossal_blast_furnace", () -> IForgeMenuType.create(ColossalBlastFurnaceMenu::new));
    *///?} else if fabric {
    /*public static final DeferredHolder<MenuType<?>, MenuType<ColossalFurnaceMenu>> COLOSSAL_FURNACE =
            REGISTER.register("colossal_furnace", () -> FabricMenus.create(ColossalFurnaceMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ColossalSmokerMenu>> COLOSSAL_SMOKER =
            REGISTER.register("colossal_smoker", () -> FabricMenus.create(ColossalSmokerMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ColossalBlastFurnaceMenu>> COLOSSAL_BLAST_FURNACE =
            REGISTER.register("colossal_blast_furnace", () -> FabricMenus.create(ColossalBlastFurnaceMenu::new));
    *///?} else {
    public static final DeferredHolder<MenuType<?>, MenuType<ColossalFurnaceMenu>> COLOSSAL_FURNACE =
            REGISTER.register("colossal_furnace", () -> IMenuTypeExtension.create(ColossalFurnaceMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ColossalSmokerMenu>> COLOSSAL_SMOKER =
            REGISTER.register("colossal_smoker", () -> IMenuTypeExtension.create(ColossalSmokerMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ColossalBlastFurnaceMenu>> COLOSSAL_BLAST_FURNACE =
            REGISTER.register("colossal_blast_furnace", () -> IMenuTypeExtension.create(ColossalBlastFurnaceMenu::new));
    //?}

    private ModMenus() {
    }
}

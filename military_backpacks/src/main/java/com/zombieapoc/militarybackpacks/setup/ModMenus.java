package com.zombieapoc.militarybackpacks.setup;

import com.zombieapoc.militarybackpacks.MilitaryBackpacks;
import com.zombieapoc.militarybackpacks.inventory.BackpackMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, MilitaryBackpacks.MOD_ID);

    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_MENU = MENUS.register("backpack_menu",
            () -> IForgeMenuType.create((windowId, inv, data) -> new BackpackMenu(windowId, inv, data.readInt())));
}
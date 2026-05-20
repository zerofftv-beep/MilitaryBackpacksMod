package com.zombieapoc.militarybackpacks.setup;

import com.zombieapoc.militarybackpacks.MilitaryBackpacks;
import com.zombieapoc.militarybackpacks.item.BackpackItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MilitaryBackpacks.MOD_ID);

    public static final RegistryObject<Item> RECRUIT_BACKPACK = ITEMS.register("recruit_backpack", 
            () -> new BackpackItem(9, new Item.Properties().stacksTo(1)));
            
    public static final RegistryObject<Item> INFANTRY_BACKPACK = ITEMS.register("infantry_backpack", 
            () -> new BackpackItem(18, new Item.Properties().stacksTo(1)));
            
    public static final RegistryObject<Item> TACTICAL_BACKPACK = ITEMS.register("tactical_backpack", 
            () -> new BackpackItem(27, new Item.Properties().stacksTo(1)));
            
    public static final RegistryObject<Item> SPETSNAZ_BACKPACK = ITEMS.register("spetsnaz_backpack", 
            () -> new BackpackItem(36, new Item.Properties().stacksTo(1)));
}

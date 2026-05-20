package com.zombieapoc.militarybackpacks;

import com.zombieapoc.militarybackpacks.setup.ModItems;
import com.zombieapoc.militarybackpacks.setup.ModMenus;
import com.zombieapoc.militarybackpacks.client.BackpackScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MilitaryBackpacks.MOD_ID)
public class MilitaryBackpacks {
    public static final String MOD_ID = "militarybackpacks";

    public MilitaryBackpacks() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);

        modEventBus.addListener(this::addCreative);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.RECRUIT_BACKPACK);
            event.accept(ModItems.INFANTRY_BACKPACK);
            event.accept(ModItems.TACTICAL_BACKPACK);
            event.accept(ModItems.SPETSNAZ_BACKPACK);
        }
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                MenuScreens.register(ModMenus.BACKPACK_MENU.get(), BackpackScreen::new);
            });
        }
    }
}

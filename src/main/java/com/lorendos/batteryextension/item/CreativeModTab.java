package com.lorendos.batteryextension.item;

import com.lorendos.batteryextension.BatteryExtension;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CreativeModTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS= DeferredRegister.create(
            Registries.CREATIVE_MODE_TAB, BatteryExtension.MODID
    );

    public static final Supplier<CreativeModeTab> ItemsTab = CREATIVE_MODE_TABS.register("batteryextension", () -> CreativeModeTab.builder()
            //Set the title of the tab. Don't forget to add a translation!
            .title(Component.translatable("itemGroup." + BatteryExtension.MODID+".items"))
            .icon(()->new ItemStack(ModItems.BATTERY_NORMAL.get()))
            //Add your items to the tab.
            .displayItems((params, output) -> {
                output.accept(ModItems.BATTERY_NORMAL);
            })
            .build()
    );

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);


    }


}

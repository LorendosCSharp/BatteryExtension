package com.lorendos.batteryextension.item;

import com.lorendos.batteryextension.BatteryExtension;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BatteryExtension.MODID);

    public static final DeferredItem<Item> BATTERY_NORMAL = ITEMS.register("battery_normal",
            ()-> new BatteryItem(new Item.Properties().stacksTo(1))
    );

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}

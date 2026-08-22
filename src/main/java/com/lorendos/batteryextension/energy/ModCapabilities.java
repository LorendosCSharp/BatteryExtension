package com.lorendos.batteryextension.energy;

import com.lorendos.batteryextension.item.ModItems;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class ModCapabilities {

    public static void register(RegisterCapabilitiesEvent event) {

        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, context) -> new BatteryEnergyHandler(stack),
                ModItems.BATTERY_NORMAL.get()
        );
    }
}
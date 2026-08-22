package com.lorendos.batteryextension.client;

import com.lorendos.batteryextension.component.EnergyRecord;
import com.lorendos.batteryextension.item.BatteryItem;
import com.lorendos.batteryextension.item.ModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class ModItemProperties {

    public static void register() {

        ItemProperties.register(
                ModItems.BATTERY_NORMAL.get(),
                ResourceLocation.fromNamespaceAndPath(
                        "batteryextension",
                        "charge"
                ),
                (stack, level, entity, seed) -> {

                    float energy = BatteryItem.getEnergy(stack).energy();

                    return energy / EnergyRecord.MAX_ENERGY;
                }
        );
    }
}
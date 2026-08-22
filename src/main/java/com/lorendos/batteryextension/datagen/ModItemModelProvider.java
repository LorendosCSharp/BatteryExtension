package com.lorendos.batteryextension.datagen;

import com.lorendos.batteryextension.BatteryExtension;
import com.lorendos.batteryextension.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {


    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, BatteryExtension.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        basicItem(ModItems.BATTERY_NORMAL.get());

    }
}

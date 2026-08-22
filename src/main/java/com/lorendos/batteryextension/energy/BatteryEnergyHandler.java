package com.lorendos.batteryextension.energy;

import com.lorendos.batteryextension.component.EnergyRecord;
import com.lorendos.batteryextension.item.BatteryItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class BatteryEnergyHandler implements IEnergyStorage {

    private final ItemStack stack;

    public BatteryEnergyHandler(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        int received = Math.min(
                toReceive,
                EnergyRecord.MAX_ENERGY - BatteryItem.getEnergy(stack).energy()
        );

        if (!simulate) {
            BatteryItem.addEnergy(stack, received);
        }

        return received;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        int extracted = Math.min(
                toExtract,
                BatteryItem.getEnergy(stack).energy()
        );

        if (!simulate) {
            BatteryItem.removeEnergy(stack, extracted);
        }

        return extracted;
    }

    @Override
    public int getEnergyStored() {
        return BatteryItem.getEnergy(stack).energy();
    }

    @Override
    public int getMaxEnergyStored() {
        return EnergyRecord.MAX_ENERGY;
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }
}
package com.lorendos.batteryextension.energy;

import com.lorendos.batteryextension.item.BatteryItem;
import com.lorendos.batteryextension.item.ModItems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.bus.api.SubscribeEvent;

public class BatteryChargingHandler {

    private static final int TRANSFER_PER_TICK = 1_000;

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        Player player = event.getEntity();

        // Only run on the server.
        if (player.level().isClientSide()) {
            return;
        }

        ItemStack battery = findBattery(player);

        if (battery.isEmpty()) {
            return;
        }

        if (BatteryItem.getEnergy(battery).energy() <= 0) {
            return;
        }

        int remainingTransfer = TRANSFER_PER_TICK;

        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {

            ItemStack target = player.getInventory().getItem(slot);

            if (target.isEmpty()) {
                continue;
            }

            // Don't charge the battery itself.
            if (target == battery) {
                continue;
            }

            var energy = target.getCapability(
                    Capabilities.EnergyStorage.ITEM,
                    null
            );

            if (energy == null || !energy.canReceive()) {
                continue;
            }

            int available = Math.min(
                    remainingTransfer,
                    BatteryItem.getEnergy(battery).energy()
            );

            if (available <= 0) {
                break;
            }

            int accepted = energy.receiveEnergy(available, false);

            if (accepted > 0) {
                BatteryItem.removeEnergy(battery, accepted);

                remainingTransfer -= accepted;
            }

            if (remainingTransfer <= 0) {
                break;
            }
        }
    }

    private static ItemStack findBattery(Player player) {

        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {

            ItemStack stack = player.getInventory().getItem(slot);

            if (stack.is(ModItems.BATTERY_NORMAL.get())) {
                return stack;
            }
        }

        return ItemStack.EMPTY;
    }
}
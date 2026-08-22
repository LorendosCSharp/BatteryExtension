package com.lorendos.batteryextension.item;

import com.lorendos.batteryextension.component.EnergyRecord;
import com.lorendos.batteryextension.component.ModDataComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class BatteryItem  extends Item {

    public BatteryItem(Properties properties) {
        super(properties);
    }
    public static EnergyRecord getEnergy(ItemStack stack){
        return stack.getOrDefault(ModDataComponent.ENERGY.get(),new EnergyRecord(0));
    }

    public static void setEnergy(ItemStack stack, EnergyRecord record){
        stack.set(ModDataComponent.ENERGY.get(),record);
    }
    public static void addEnergy(ItemStack stack, int amount){
        EnergyRecord current= getEnergy(stack);
        setEnergy(stack,current.add(amount));
    }

    public static void removeEnergy(ItemStack stack,int amount){
        EnergyRecord current= getEnergy(stack);
        setEnergy(stack,current.remove(amount));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag){

        EnergyRecord energy = getEnergy(stack);

        tooltip.add(
            Component.literal(
                    energy.energy()+" / "+EnergyRecord.MAX_ENERGY+ "E"
            )
        );

        super.appendHoverText(stack,context,tooltip,flag);
    }


}

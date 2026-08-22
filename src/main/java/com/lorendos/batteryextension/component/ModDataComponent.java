package com.lorendos.batteryextension.component;

import com.lorendos.batteryextension.BatteryExtension;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.minecraft.core.registries.Registries.DATA_COMPONENT_TYPE;

public class ModDataComponent {

    public static final Codec<EnergyRecord> ENERGY_CODEC = RecordCodecBuilder.create(
            energyRecordInstance -> energyRecordInstance.group(
                    Codec.INT.fieldOf("energy").forGetter(EnergyRecord::energy)
            ).apply(
                    energyRecordInstance, EnergyRecord::new
            )
    );
    public static final StreamCodec<ByteBuf, EnergyRecord> ENERGY_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, EnergyRecord::energy,
            EnergyRecord::new
    );


    public static final DeferredRegister.DataComponents COMPONENTS= DeferredRegister.createDataComponents(
            DATA_COMPONENT_TYPE, BatteryExtension.MODID
    );

    public static final DeferredHolder < DataComponentType <?>, DataComponentType<EnergyRecord>> ENERGY=
            COMPONENTS.registerComponentType(
                    "energy",
                    objectBuilder ->
                            objectBuilder
                                    .persistent(ENERGY_CODEC)
                                    .networkSynchronized(ENERGY_STREAM_CODEC)
    );

    public static void register(IEventBus eventBus){
        COMPONENTS.register(eventBus);
    }

}

package com.lorendos.batteryextension.component;

public record EnergyRecord(int energy) {
    public static final int MAX_ENERGY=1_000_000;

    public EnergyRecord{
        if (energy<0 || energy >MAX_ENERGY){
            throw new IllegalArgumentException("Invalid Energy: "+energy);
        }
    }

    public EnergyRecord add(int amount){
        return new EnergyRecord(Math.min(MAX_ENERGY,energy+amount));
    }
    public EnergyRecord remove(int amount){
        return new EnergyRecord(Math.max(0,energy-amount));
    }
}

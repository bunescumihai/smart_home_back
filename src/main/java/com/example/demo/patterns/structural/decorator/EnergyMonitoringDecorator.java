package com.example.demo.patterns.structural.decorator;

import com.example.demo.model.SmartDevice;

public class EnergyMonitoringDecorator extends SmartDeviceDecorator {

    private double energyConsumption;
    private double currentPowerDraw;
    private long startTime;
    private boolean monitoring;

    public EnergyMonitoringDecorator(SmartDevice device) {
        super(device);
        this.energyConsumption = 0.0;
        this.currentPowerDraw = 0.0;
        this.monitoring = false;
    }

    @Override
    public void turnOn() {
        super.turnOn();
        startMonitoring();
        currentPowerDraw = estimatePowerDraw();
        System.out.println("[ENERGY] Started monitoring " + wrappedDevice.getName() +
                          " - Estimated power draw: " + currentPowerDraw + "W");
    }

    @Override
    public void turnOff() {
        stopMonitoring();
        super.turnOff();
        currentPowerDraw = 0.0;
        System.out.println("[ENERGY] Stopped monitoring " + wrappedDevice.getName() +
                          " - Total consumption: " + String.format("%.3f", energyConsumption) + " kWh");
    }

    @Override
    public String getStatus() {
        String status = super.getStatus();
        return String.format("[ENERGY MONITORED - Current: %.1fW, Total: %.3f kWh] %s",
                           currentPowerDraw, energyConsumption, status);
    }

    private void startMonitoring() {
        monitoring = true;
        startTime = System.currentTimeMillis();
    }

    private void stopMonitoring() {
        if (monitoring) {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            double hours = duration / (1000.0 * 60.0 * 60.0);
            energyConsumption += (currentPowerDraw / 1000.0) * hours;
            monitoring = false;
        }
    }

    private double estimatePowerDraw() {
        return switch (wrappedDevice.getDeviceType()) {
            case LIGHT -> 60.0;
            case THERMOSTAT -> 1500.0;
            case SECURITY_CAMERA -> 15.0;
            case SMART_PLUG -> 5.0;
        };
    }

    public double getEnergyConsumption() {
        return energyConsumption;
    }

    public double getCurrentPowerDraw() {
        return currentPowerDraw;
    }

    public void resetEnergyConsumption() {
        energyConsumption = 0.0;
        System.out.println("[ENERGY] Reset energy consumption for " + wrappedDevice.getName());
    }
}


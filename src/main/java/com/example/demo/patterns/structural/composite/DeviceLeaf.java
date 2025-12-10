package com.example.demo.patterns.structural.composite;

import com.example.demo.model.SmartDevice;

public class DeviceLeaf implements DeviceComponent {

    private final SmartDevice device;

    public DeviceLeaf(SmartDevice device) {
        this.device = device;
    }

    @Override
    public void turnOn() {
        device.turnOn();
        System.out.println("  → Turned ON: " + device.getName());
    }

    @Override
    public void turnOff() {
        device.turnOff();
        System.out.println("  → Turned OFF: " + device.getName());
    }

    @Override
    public String getStatus() {
        return device.getStatus();
    }

    @Override
    public String getName() {
        return device.getName();
    }

    @Override
    public boolean isPowerOn() {
        return device.isPowerOn();
    }

    public SmartDevice getDevice() {
        return device;
    }
}


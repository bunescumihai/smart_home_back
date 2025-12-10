package com.example.demo.patterns.creational.factory;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.SmartDevice;

public abstract class SmartDeviceFactory {

    public abstract SmartDevice createDevice(String name, DeviceBrand brand, String location);

    public SmartDevice createAndInitialize(String name, DeviceBrand brand, String location) {
        SmartDevice device = createDevice(name, brand, location);
        initializeDevice(device);
        return device;
    }

    protected void initializeDevice(SmartDevice device) {
        device.setPowerOn(false);
        System.out.println("Initialized device: " + device.getName() + " (" + device.getDeviceType() + ")");
    }
}


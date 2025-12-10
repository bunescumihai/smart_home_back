package com.example.demo.patterns.structural.decorator;

import com.example.demo.model.SmartDevice;

public abstract class SmartDeviceDecorator extends SmartDevice {

    protected SmartDevice wrappedDevice;

    public SmartDeviceDecorator(SmartDevice device) {
        this.wrappedDevice = device;
        setId(device.getId());
        setName(device.getName());
        setDeviceType(device.getDeviceType());
        setBrand(device.getBrand());
        setLocation(device.getLocation());
        setPowerOn(device.isPowerOn());
    }

    @Override
    public void turnOn() {
        wrappedDevice.turnOn();
        setPowerOn(true);
    }

    @Override
    public void turnOff() {
        wrappedDevice.turnOff();
        setPowerOn(false);
    }

    @Override
    public String getStatus() {
        return wrappedDevice.getStatus();
    }

    public SmartDevice getWrappedDevice() {
        return wrappedDevice;
    }
}


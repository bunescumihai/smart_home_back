package com.example.demo.patterns.structural.adapter;

public class LegacyDevice {

    private final String deviceId;
    private final String deviceName;
    private boolean isActive;

    public LegacyDevice(String deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.isActive = false;
    }

    public void powerUp() {
        isActive = true;
        System.out.println("Legacy device '" + deviceName + "' powered up");
    }

    public void powerDown() {
        isActive = false;
        System.out.println("Legacy device '" + deviceName + "' powered down");
    }

    public boolean checkStatus() {
        return isActive;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setActiveState(boolean active) {
        this.isActive = active;
    }
}


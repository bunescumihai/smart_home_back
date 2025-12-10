package com.example.demo.patterns.structural.adapter;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.DeviceType;
import com.example.demo.model.SmartDevice;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "legacy_device_adapters")
public class LegacyDeviceAdapter extends SmartDevice {

    @Column(name = "legacy_device_id", nullable = false)
    private String legacyDeviceId;

    @Column(name = "legacy_device_name", nullable = false)
    private String legacyDeviceName;

    public LegacyDeviceAdapter() {
        super();
    }

    public LegacyDeviceAdapter(LegacyDevice legacyDevice, String location) {
        super();
        this.legacyDeviceId = legacyDevice.getDeviceId();
        this.legacyDeviceName = legacyDevice.getDeviceName();
        setName(legacyDevice.getDeviceName());
        setDeviceType(DeviceType.SMART_PLUG);
        setBrand(DeviceBrand.GOOGLE_HOME);
        setLocation(location);
        setPowerOn(legacyDevice.checkStatus());
    }

    private LegacyDevice recreateLegacyDevice() {
        LegacyDevice device = new LegacyDevice(legacyDeviceId, legacyDeviceName);
        device.setActiveState(isPowerOn());
        return device;
    }

    @Override
    public void turnOn() {
        LegacyDevice legacyDevice = recreateLegacyDevice();
        legacyDevice.powerUp();
        setPowerOn(true);
    }

    @Override
    public void turnOff() {
        LegacyDevice legacyDevice = recreateLegacyDevice();
        legacyDevice.powerDown();
        setPowerOn(false);
    }

    @Override
    public String getStatus() {
        return String.format("Legacy Device '%s' (ID: %s) is %s [Adapted to Smart System]",
                legacyDeviceName,
                legacyDeviceId,
                isPowerOn() ? "ON" : "OFF");
    }

    public LegacyDevice getLegacyDevice() {
        return recreateLegacyDevice();
    }

    public String getLegacyDeviceId() {
        return legacyDeviceId;
    }

    public String getLegacyDeviceName() {
        return legacyDeviceName;
    }
}


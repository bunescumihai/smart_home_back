package com.example.demo.patterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class DeviceGroup implements DeviceComponent {

    private final String name;
    private final List<DeviceComponent> devices;
    private String description;

    public DeviceGroup(String name) {
        this.name = name;
        this.devices = new ArrayList<>();
    }

    public DeviceGroup(String name, String description) {
        this.name = name;
        this.description = description;
        this.devices = new ArrayList<>();
    }

    @Override
    public void add(DeviceComponent component) {
        devices.add(component);
        System.out.println("Added '" + component.getName() + "' to group '" + name + "'");
    }

    @Override
    public void remove(DeviceComponent component) {
        devices.remove(component);
        System.out.println("Removed '" + component.getName() + "' from group '" + name + "'");
    }

    @Override
    public DeviceComponent getChild(int index) {
        return devices.get(index);
    }

    public List<DeviceComponent> getDevices() {
        return new ArrayList<>(devices);
    }

    @Override
    public void turnOn() {
        System.out.println("▶ Turning ON group: " + name);
        devices.forEach(DeviceComponent::turnOn);
    }

    @Override
    public void turnOff() {
        System.out.println("▶ Turning OFF group: " + name);
        devices.forEach(DeviceComponent::turnOff);
    }

    @Override
    public String getStatus() {
        StringBuilder status = new StringBuilder();
        status.append("Group: ").append(name);
        if (description != null) {
            status.append(" (").append(description).append(")");
        }
        status.append("\n");
        status.append("Devices: ").append(devices.size()).append("\n");

        long onCount = devices.stream().filter(DeviceComponent::isPowerOn).count();
        status.append("Active: ").append(onCount).append("/").append(devices.size()).append("\n");

        for (DeviceComponent device : devices) {
            status.append("  - ").append(device.getStatus()).append("\n");
        }

        return status.toString();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isPowerOn() {
        return devices.stream().anyMatch(DeviceComponent::isPowerOn);
    }

    public int getDeviceCount() {
        return devices.size();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}


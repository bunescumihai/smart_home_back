package com.example.demo.service;

import com.example.demo.model.SmartDevice;
import com.example.demo.patterns.structural.decorator.EnergyMonitoringDecorator;
import com.example.demo.patterns.structural.decorator.LoggingDecorator;
import com.example.demo.patterns.structural.decorator.SmartDeviceDecorator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DeviceDecoratorService {

    private final SmartDeviceService deviceService;
    private final Map<Long, SmartDevice> decoratedDevices = new HashMap<>();

    public SmartDevice addLogging(Long deviceId) {
        SmartDevice device = getOrFetchDevice(deviceId);
        LoggingDecorator decorated = new LoggingDecorator(device);
        decoratedDevices.put(deviceId, decorated);
        System.out.println("Added logging decorator to device: " + device.getName());
        return decorated;
    }

    public SmartDevice addEnergyMonitoring(Long deviceId) {
        SmartDevice device = getOrFetchDevice(deviceId);
        EnergyMonitoringDecorator decorated = new EnergyMonitoringDecorator(device);
        decoratedDevices.put(deviceId, decorated);
        System.out.println("Added energy monitoring decorator to device: " + device.getName());
        return decorated;
    }

    public SmartDevice addBothFeatures(Long deviceId) {
        SmartDevice device = getOrFetchDevice(deviceId);

        EnergyMonitoringDecorator withEnergy = new EnergyMonitoringDecorator(device);
        LoggingDecorator fullyDecorated = new LoggingDecorator(withEnergy);

        decoratedDevices.put(deviceId, fullyDecorated);
        System.out.println("Added BOTH decorators (Logging + Energy) to device: " + device.getName());
        return fullyDecorated;
    }

    public SmartDevice getDecoratedDevice(Long deviceId) {
        return decoratedDevices.getOrDefault(deviceId, deviceService.getDeviceById(deviceId));
    }

    public SmartDevice removeDecorators(Long deviceId) {
        decoratedDevices.remove(deviceId);
        SmartDevice original = deviceService.getDeviceById(deviceId);
        System.out.println("Removed all decorators from device: " + original.getName());
        return original;
    }

    public void turnOnDecorated(Long deviceId) {
        SmartDevice device = getDecoratedDevice(deviceId);
        device.turnOn();
    }

    public void turnOffDecorated(Long deviceId) {
        SmartDevice device = getDecoratedDevice(deviceId);
        device.turnOff();
    }

    public String getDecoratedStatus(Long deviceId) {
        SmartDevice device = getDecoratedDevice(deviceId);
        return device.getStatus();
    }

    public Double getEnergyConsumption(Long deviceId) {
        SmartDevice device = decoratedDevices.get(deviceId);
        return unwrapEnergyDecorator(device);
    }

    private Double unwrapEnergyDecorator(SmartDevice device) {
        if (device == null) return null;
        if (device instanceof EnergyMonitoringDecorator energyDecorator) {
            return energyDecorator.getEnergyConsumption();
        }
        if (device instanceof SmartDeviceDecorator decorator) {
            return unwrapEnergyDecorator(decorator.getWrappedDevice());
        }
        return null;
    }

    public Map<Long, SmartDevice> getAllDecoratedDevices() {
        return new HashMap<>(decoratedDevices);
    }

    private SmartDevice getOrFetchDevice(Long deviceId) {
        return decoratedDevices.getOrDefault(deviceId, deviceService.getDeviceById(deviceId));
    }
}

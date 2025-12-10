package com.example.demo.service;

import com.example.demo.patterns.creational.abstractfactory.SmartHomeEcosystemFactory;
import com.example.demo.patterns.creational.factory.*;
import com.example.demo.model.*;
import com.example.demo.repository.SmartDeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SmartDeviceService {

    private final SmartDeviceRepository deviceRepository;
    private final LightFactory lightFactory;
    private final ThermostatFactory thermostatFactory;
    private final SecurityCameraFactory securityCameraFactory;

    @Transactional
    public SmartDevice createDevice(DeviceType deviceType, String name, DeviceBrand brand, String location) {
        SmartDeviceFactory factory = getFactory(deviceType);
        SmartDevice device = factory.createAndInitialize(name, brand, location);
        return deviceRepository.save(device);
    }

    private SmartDeviceFactory getFactory(DeviceType deviceType) {
        return switch (deviceType) {
            case LIGHT -> lightFactory;
            case THERMOSTAT -> thermostatFactory;
            case SECURITY_CAMERA -> securityCameraFactory;
            default -> throw new IllegalArgumentException("Unsupported device type: " + deviceType);
        };
    }

    @Transactional
    public SmartDevice createDeviceFromEcosystem(SmartHomeEcosystemFactory ecosystemFactory,
                                                  DeviceType deviceType, String name, String location) {
        SmartDevice device = switch (deviceType) {
            case LIGHT -> ecosystemFactory.createLight(name, location);
            case THERMOSTAT -> ecosystemFactory.createThermostat(name, location);
            case SECURITY_CAMERA -> ecosystemFactory.createSecurityCamera(name, location);
            case SMART_PLUG -> ecosystemFactory.createSmartPlug(name, location);
        };
        return deviceRepository.save(device);
    }

    public List<SmartDevice> getAllDevices() {
        return deviceRepository.findAll();
    }

    public SmartDevice getDeviceById(Long id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id: " + id));
    }

    public List<SmartDevice> getDevicesByType(DeviceType deviceType) {
        return deviceRepository.findByDeviceType(deviceType);
    }

    public List<SmartDevice> getDevicesByBrand(DeviceBrand brand) {
        return deviceRepository.findByBrand(brand);
    }

    public List<SmartDevice> getDevicesByLocation(String location) {
        return deviceRepository.findByLocation(location);
    }

    @Transactional
    public SmartDevice toggleDevice(Long id) {
        SmartDevice device = getDeviceById(id);
        if (device.isPowerOn()) {
            device.turnOff();
        } else {
            device.turnOn();
        }
        return deviceRepository.save(device);
    }

    @Transactional
    public void deleteDevice(Long id) {
        deviceRepository.deleteById(id);
    }
}


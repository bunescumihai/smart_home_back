package com.example.demo.service;

import com.example.demo.model.SmartDevice;
import com.example.demo.patterns.structural.adapter.LegacyDevice;
import com.example.demo.patterns.structural.adapter.LegacyDeviceAdapter;
import com.example.demo.repository.SmartDeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LegacyDeviceService {

    private final SmartDeviceRepository deviceRepository;
    private final List<SmartDevice> adaptedDevices = new ArrayList<>();

    @Transactional
    public SmartDevice adaptLegacyDevice(String deviceId, String deviceName, String location) {
        LegacyDevice legacyDevice = new LegacyDevice(deviceId, deviceName);
        LegacyDeviceAdapter adapter = new LegacyDeviceAdapter(legacyDevice, location);

        SmartDevice savedDevice = deviceRepository.save(adapter);
        adaptedDevices.add(savedDevice);

        System.out.println("Adapted legacy device: " + deviceName);
        return savedDevice;
    }

    public List<SmartDevice> getAllAdaptedDevices() {
        return new ArrayList<>(adaptedDevices);
    }

    public void testLegacyDevice(Long deviceId) {
        SmartDevice device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found: " + deviceId));

        if (device instanceof LegacyDeviceAdapter adapter) {
            System.out.println("Testing legacy device adapter...");
            adapter.turnOn();
            System.out.println("Status: " + adapter.getStatus());
            adapter.turnOff();
        } else {
            throw new RuntimeException("Device is not a legacy device adapter");
        }
    }
}


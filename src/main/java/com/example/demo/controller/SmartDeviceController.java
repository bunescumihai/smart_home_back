package com.example.demo.controller;

import com.example.demo.patterns.creational.abstractfactory.*;
import com.example.demo.dto.CreateDeviceRequest;
import com.example.demo.dto.CreateEcosystemDeviceRequest;
import com.example.demo.model.*;
import com.example.demo.service.SmartDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@RequiredArgsConstructor
public class SmartDeviceController {

    private final SmartDeviceService deviceService;
    private final GoogleHomeFactory googleHomeFactory;
    private final AmazonAlexaFactory amazonAlexaFactory;

    @PostMapping
    public ResponseEntity<SmartDevice> createDevice(@RequestBody CreateDeviceRequest request) {
        SmartDevice device = deviceService.createDevice(
                request.getDeviceType(),
                request.getName(),
                request.getBrand(),
                request.getLocation()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(device);
    }

    @PostMapping("/ecosystem")
    public ResponseEntity<SmartDevice> createEcosystemDevice(@RequestBody CreateEcosystemDeviceRequest request) {
        SmartHomeEcosystemFactory factory = getEcosystemFactory(request.getEcosystem());

        SmartDevice device = deviceService.createDeviceFromEcosystem(
                factory,
                request.getDeviceType(),
                request.getName(),
                request.getLocation()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(device);
    }

    private SmartHomeEcosystemFactory getEcosystemFactory(DeviceBrand brand) {
        return switch (brand) {
            case GOOGLE_HOME -> googleHomeFactory;
            case AMAZON_ALEXA -> amazonAlexaFactory;
            default -> throw new IllegalArgumentException("Unsupported ecosystem: " + brand);
        };
    }


    @GetMapping
    public ResponseEntity<List<SmartDevice>> getAllDevices() {
        return ResponseEntity.ok(deviceService.getAllDevices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SmartDevice> getDevice(@PathVariable Long id) {
        return ResponseEntity.ok(deviceService.getDeviceById(id));
    }

    @GetMapping("/type/{deviceType}")
    public ResponseEntity<List<SmartDevice>> getDevicesByType(@PathVariable DeviceType deviceType) {
        return ResponseEntity.ok(deviceService.getDevicesByType(deviceType));
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<SmartDevice>> getDevicesByBrand(@PathVariable DeviceBrand brand) {
        return ResponseEntity.ok(deviceService.getDevicesByBrand(brand));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<SmartDevice>> getDevicesByLocation(@PathVariable String location) {
        return ResponseEntity.ok(deviceService.getDevicesByLocation(location));
    }

    @PostMapping("/{id}/toggle")
    public ResponseEntity<SmartDevice> toggleDevice(@PathVariable Long id) {
        SmartDevice device = deviceService.toggleDevice(id);
        return ResponseEntity.ok(device);
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<String> getDeviceStatus(@PathVariable Long id) {
        SmartDevice device = deviceService.getDeviceById(id);
        return ResponseEntity.ok(device.getStatus());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable Long id) {
        deviceService.deleteDevice(id);
        return ResponseEntity.noContent().build();
    }
}


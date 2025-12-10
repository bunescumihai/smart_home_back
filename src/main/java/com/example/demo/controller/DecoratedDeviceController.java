package com.example.demo.controller;

import com.example.demo.dto.DecorateDeviceRequest;
import com.example.demo.model.SmartDevice;
import com.example.demo.service.DeviceDecoratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/decorated-devices")
@RequiredArgsConstructor
public class DecoratedDeviceController {

    private final DeviceDecoratorService decoratorService;

    @PostMapping("/decorate")
    public ResponseEntity<SmartDevice> decorateDevice(@RequestBody DecorateDeviceRequest request) {
        SmartDevice decorated = switch (request.getDecoratorType().toUpperCase()) {
            case "LOGGING" -> decoratorService.addLogging(request.getDeviceId());
            case "ENERGY" -> decoratorService.addEnergyMonitoring(request.getDeviceId());
            case "BOTH" -> decoratorService.addBothFeatures(request.getDeviceId());
            default -> throw new IllegalArgumentException("Unknown decorator type: " + request.getDecoratorType());
        };
        return ResponseEntity.ok(decorated);
    }

    @PostMapping("/{deviceId}/add-logging")
    public ResponseEntity<SmartDevice> addLogging(@PathVariable Long deviceId) {
        SmartDevice decorated = decoratorService.addLogging(deviceId);
        return ResponseEntity.ok(decorated);
    }

    @PostMapping("/{deviceId}/add-energy-monitoring")
    public ResponseEntity<SmartDevice> addEnergyMonitoring(@PathVariable Long deviceId) {
        SmartDevice decorated = decoratorService.addEnergyMonitoring(deviceId);
        return ResponseEntity.ok(decorated);
    }

    /**
     * Stack both decorators
     */
    @PostMapping("/{deviceId}/add-both-features")
    public ResponseEntity<SmartDevice> addBothFeatures(@PathVariable Long deviceId) {
        SmartDevice decorated = decoratorService.addBothFeatures(deviceId);
        return ResponseEntity.ok(decorated);
    }

    @DeleteMapping("/{deviceId}/decorators")
    public ResponseEntity<SmartDevice> removeDecorators(@PathVariable Long deviceId) {
        SmartDevice original = decoratorService.removeDecorators(deviceId);
        return ResponseEntity.ok(original);
    }

    @PostMapping("/{deviceId}/turn-on")
    public ResponseEntity<String> turnOn(@PathVariable Long deviceId) {
        decoratorService.turnOnDecorated(deviceId);
        return ResponseEntity.ok("Device turned on");
    }

    @PostMapping("/{deviceId}/turn-off")
    public ResponseEntity<String> turnOff(@PathVariable Long deviceId) {
        decoratorService.turnOffDecorated(deviceId);
        return ResponseEntity.ok("Device turned off");
    }

    @GetMapping("/{deviceId}/status")
    public ResponseEntity<String> getStatus(@PathVariable Long deviceId) {
        String status = decoratorService.getDecoratedStatus(deviceId);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/{deviceId}/energy-consumption")
    public ResponseEntity<Double> getEnergyConsumption(@PathVariable Long deviceId) {
        Double consumption = decoratorService.getEnergyConsumption(deviceId);
        if (consumption == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(consumption);
    }

    @GetMapping
    public ResponseEntity<Map<Long, SmartDevice>> getAllDecoratedDevices() {
        return ResponseEntity.ok(decoratorService.getAllDecoratedDevices());
    }
}


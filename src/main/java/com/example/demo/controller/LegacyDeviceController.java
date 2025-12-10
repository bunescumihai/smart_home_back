package com.example.demo.controller;

import com.example.demo.dto.AdaptLegacyDeviceRequest;
import com.example.demo.model.SmartDevice;
import com.example.demo.service.LegacyDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for Adapter Pattern - Legacy Device Integration
 */
@RestController
@RequestMapping("/api/legacy-devices")
@RequiredArgsConstructor
public class LegacyDeviceController {

    private final LegacyDeviceService legacyDeviceService;

    @PostMapping("/adapt")
    public ResponseEntity<SmartDevice> adaptLegacyDevice(@RequestBody AdaptLegacyDeviceRequest request) {
        SmartDevice adapted = legacyDeviceService.adaptLegacyDevice(
                request.getDeviceId(),
                request.getDeviceName(),
                request.getLocation()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(adapted);
    }


    @GetMapping
    public ResponseEntity<List<SmartDevice>> getAllAdaptedDevices() {
        return ResponseEntity.ok(legacyDeviceService.getAllAdaptedDevices());
    }

    @PostMapping("/{deviceId}/test")
    public ResponseEntity<String> testLegacyDevice(@PathVariable Long deviceId) {
        legacyDeviceService.testLegacyDevice(deviceId);
        return ResponseEntity.ok("Legacy device tested successfully");
    }
}


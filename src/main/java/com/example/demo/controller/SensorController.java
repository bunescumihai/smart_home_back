package com.example.demo.controller;

import com.example.demo.patterns.behavioral.observer.*;
import com.example.demo.service.SensorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/sensors")
@RequiredArgsConstructor
public class SensorController {

    private final SensorService sensorService;

    @PostMapping("/temperature")
    public ResponseEntity<String> createTemperatureSensor(
            @RequestParam String name,
            @RequestParam String location) {
        sensorService.createTemperatureSensor(name, location);
        return ResponseEntity.status(HttpStatus.CREATED).body("Temperature sensor created: " + name);
    }

    @PostMapping("/motion")
    public ResponseEntity<String> createMotionSensor(
            @RequestParam String name,
            @RequestParam String location) {
        sensorService.createMotionSensor(name, location);
        return ResponseEntity.status(HttpStatus.CREATED).body("Motion sensor created: " + name);
    }

    @PostMapping("/{sensorName}/subscribe")
    public ResponseEntity<String> subscribeDevice(
            @PathVariable String sensorName,
            @RequestParam Long deviceId,
            @RequestParam String observerType) {
        sensorService.subscribeDeviceToSensor(sensorName, deviceId, observerType);
        return ResponseEntity.ok("Device subscribed to sensor");
    }

    @PostMapping("/temperature/{sensorName}/update")
    public ResponseEntity<String> updateTemperature(
            @PathVariable String sensorName,
            @RequestParam double temperature) {
        sensorService.updateTemperature(sensorName, temperature);
        return ResponseEntity.ok("Temperature updated and observers notified");
    }

    @PostMapping("/motion/{sensorName}/trigger")
    public ResponseEntity<String> triggerMotion(@PathVariable String sensorName) {
        sensorService.triggerMotion(sensorName);
        return ResponseEntity.ok("Motion detected and observers notified");
    }

    @PostMapping("/motion/{sensorName}/clear")
    public ResponseEntity<String> clearMotion(@PathVariable String sensorName) {
        sensorService.clearMotion(sensorName);
        return ResponseEntity.ok("Motion cleared and observers notified");
    }

    @GetMapping
    public ResponseEntity<Map<String, Sensor>> getAllSensors() {
        return ResponseEntity.ok(sensorService.getAllSensors());
    }
}


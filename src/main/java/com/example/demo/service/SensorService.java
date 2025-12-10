package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.patterns.behavioral.observer.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SensorService {

    private final SmartDeviceService deviceService;
    private final Map<String, Sensor> sensors = new HashMap<>();

    public TemperatureSensor createTemperatureSensor(String name, String location) {
        TemperatureSensor sensor = new TemperatureSensor(name, location);
        sensors.put(name, sensor);
        System.out.println("Created temperature sensor: " + name);
        return sensor;
    }

    public MotionSensor createMotionSensor(String name, String location) {
        MotionSensor sensor = new MotionSensor(name, location);
        sensors.put(name, sensor);
        System.out.println("Created motion sensor: " + name);
        return sensor;
    }

    public void subscribeDeviceToSensor(String sensorName, Long deviceId, String observerType) {
        Sensor sensor = sensors.get(sensorName);
        if (sensor == null) {
            throw new RuntimeException("Sensor not found: " + sensorName);
        }

        SmartDevice device = deviceService.getDeviceById(deviceId);
        SensorObserver observer = createObserver(device, observerType);
        sensor.attach(observer);
    }

    public void updateTemperature(String sensorName, double temperature) {
        Sensor sensor = sensors.get(sensorName);
        if (sensor instanceof TemperatureSensor tempSensor) {
            tempSensor.setTemperature(temperature);
        } else {
            throw new RuntimeException("Not a temperature sensor: " + sensorName);
        }
    }

    public void triggerMotion(String sensorName) {
        Sensor sensor = sensors.get(sensorName);
        if (sensor instanceof MotionSensor motionSensor) {
            motionSensor.detectMotion();
        } else {
            throw new RuntimeException("Not a motion sensor: " + sensorName);
        }
    }

    public void clearMotion(String sensorName) {
        Sensor sensor = sensors.get(sensorName);
        if (sensor instanceof MotionSensor motionSensor) {
            motionSensor.clearMotion();
        } else {
            throw new RuntimeException("Not a motion sensor: " + sensorName);
        }
    }

    public Map<String, Sensor> getAllSensors() {
        return new HashMap<>(sensors);
    }

    private SensorObserver createObserver(SmartDevice device, String type) {
        return switch (type.toUpperCase()) {
            case "THERMOSTAT" -> new ThermostatObserver((Thermostat) device);
            case "LIGHT" -> new LightObserver((Light) device);
            case "CAMERA" -> new SecurityCameraObserver((SecurityCamera) device);
            default -> throw new IllegalArgumentException("Unknown observer type: " + type);
        };
    }
}

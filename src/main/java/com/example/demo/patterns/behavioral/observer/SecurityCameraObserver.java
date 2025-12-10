package com.example.demo.patterns.behavioral.observer;

import com.example.demo.model.SecurityCamera;

public class SecurityCameraObserver implements SensorObserver {

    private final SecurityCamera camera;

    public SecurityCameraObserver(SecurityCamera camera) {
        this.camera = camera;
    }

    @Override
    public void update(String sensorName, String eventType, Object data) {
        if ("MOTION_DETECTED".equals(eventType)) {
            System.out.println("  → [CAMERA] Starting recording on " + camera.getName());
            camera.setRecording(true);
            camera.turnOn();
        } else if ("MOTION_CLEARED".equals(eventType)) {
            System.out.println("  → [CAMERA] Stopping recording on " + camera.getName());
            camera.setRecording(false);
        }
    }

    @Override
    public String getObserverName() {
        return "SecurityCamera-" + camera.getName();
    }
}


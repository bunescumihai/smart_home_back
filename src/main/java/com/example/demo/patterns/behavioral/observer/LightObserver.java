package com.example.demo.patterns.behavioral.observer;

import com.example.demo.model.Light;

public class LightObserver implements SensorObserver {

    private final Light light;

    public LightObserver(Light light) {
        this.light = light;
    }

    @Override
    public void update(String sensorName, String eventType, Object data) {
        if ("MOTION_DETECTED".equals(eventType)) {
            System.out.println("  → [LIGHT] Turning on " + light.getName() + " due to motion");
            light.turnOn();
            light.setBrightness(100);
        } else if ("MOTION_CLEARED".equals(eventType)) {
            System.out.println("  → [LIGHT] Dimming " + light.getName() + " as motion cleared");
            light.setBrightness(30);
        }
    }

    @Override
    public String getObserverName() {
        return "Light-" + light.getName();
    }
}


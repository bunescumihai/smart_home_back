package com.example.demo.patterns.behavioral.observer;


public class MotionSensor extends Sensor {

    private boolean motionDetected;

    public MotionSensor(String sensorName, String location) {
        super(sensorName, location);
        this.motionDetected = false;
    }

    public void detectMotion() {
        this.motionDetected = true;
        notifyObservers("MOTION_DETECTED", getLocation());
    }

    public void clearMotion() {
        this.motionDetected = false;
        notifyObservers("MOTION_CLEARED", getLocation());
    }

    public boolean isMotionDetected() {
        return motionDetected;
    }
}


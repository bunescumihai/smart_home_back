package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "security_cameras")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class SecurityCamera extends SmartDevice {

    private boolean recording;
    private boolean motionDetectionEnabled;
    private int resolution;
    private boolean nightVisionEnabled;

    @Override
    public void turnOn() {
        setPowerOn(true);
        recording = true;
    }

    @Override
    public void turnOff() {
        setPowerOn(false);
        recording = false;
    }

    @Override
    public String getStatus() {
        return String.format("Camera '%s' (%s) is %s, recording: %s, motion detection: %s, resolution: %dp",
                getName(), getBrand(), isPowerOn() ? "ON" : "OFF",
                recording ? "YES" : "NO", motionDetectionEnabled ? "ON" : "OFF", resolution);
    }
}


package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "smart_plugs")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class SmartPlug extends SmartDevice {

    private double powerConsumption;
    private boolean scheduleEnabled;
    private String scheduledOnTime;
    private String scheduledOffTime;

    @Override
    public void turnOn() {
        setPowerOn(true);
    }

    @Override
    public void turnOff() {
        setPowerOn(false);
        powerConsumption = 0.0;
    }

    @Override
    public String getStatus() {
        return String.format("Smart Plug '%s' (%s) is %s, power consumption: %.2fW, scheduled: %s",
                getName(), getBrand(), isPowerOn() ? "ON" : "OFF",
                powerConsumption, scheduleEnabled ? "YES" : "NO");
    }
}


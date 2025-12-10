package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "thermostats")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Thermostat extends SmartDevice {

    private double targetTemperature;
    private double currentTemperature;
    private String mode;

    @Override
    public void turnOn() {
        setPowerOn(true);
        if (mode == null || mode.equals("OFF")) {
            mode = "AUTO";
        }
    }

    @Override
    public void turnOff() {
        setPowerOn(false);
        mode = "OFF";
    }

    @Override
    public String getStatus() {
        return String.format("Thermostat '%s' (%s) is %s, mode: %s, target: %.1f°C, current: %.1f°C",
                getName(), getBrand(), isPowerOn() ? "ON" : "OFF", mode, targetTemperature, currentTemperature);
    }
}


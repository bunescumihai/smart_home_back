package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lights")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Light extends SmartDevice {

    private int brightness;
    private String color;

    @Override
    public void turnOn() {
        setPowerOn(true);
        if (brightness == 0) {
            brightness = 100;
        }
    }

    @Override
    public void turnOff() {
        setPowerOn(false);
    }

    @Override
    public String getStatus() {
        return String.format("Light '%s' (%s) is %s, brightness: %d%%, color: %s",
                getName(), getBrand(), isPowerOn() ? "ON" : "OFF", brightness, color);
    }
}


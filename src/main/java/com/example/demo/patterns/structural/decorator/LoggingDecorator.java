package com.example.demo.patterns.structural.decorator;

import com.example.demo.model.SmartDevice;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggingDecorator extends SmartDeviceDecorator {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public LoggingDecorator(SmartDevice device) {
        super(device);
    }

    @Override
    public void turnOn() {
        log("TURNING ON device: " + wrappedDevice.getName());
        super.turnOn();
        log("Device " + wrappedDevice.getName() + " is now ON");
    }

    @Override
    public void turnOff() {
        log("TURNING OFF device: " + wrappedDevice.getName());
        super.turnOff();
        log("Device " + wrappedDevice.getName() + " is now OFF");
    }

    @Override
    public String getStatus() {
        log("STATUS CHECK requested for: " + wrappedDevice.getName());
        String status = super.getStatus();
        return "[LOGGED] " + status;
    }

    private void log(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[LOG " + timestamp + "] " + message);
    }
}


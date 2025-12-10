package com.example.demo.patterns.creational.builder;

import com.example.demo.model.AutomationRoutine;
import com.example.demo.model.DeviceAction;
import com.example.demo.model.SmartDevice;

import java.util.ArrayList;
import java.util.List;

public class AutomationRoutineBuilder {

    private String name;
    private String description;
    private boolean enabled = true;
    private List<DeviceAction> deviceActions = new ArrayList<>();
    private int actionCounter = 0;

    public AutomationRoutineBuilder setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Routine name cannot be empty");
        }
        this.name = name;
        return this;
    }

    public AutomationRoutineBuilder setDescription(String description) {
        this.description = description;
        return this;
    }

    public AutomationRoutineBuilder setEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public AutomationRoutineBuilder addDeviceAction(SmartDevice device, String action, String actionValue, int delaySeconds) {
        if (device == null) {
            throw new IllegalArgumentException("Device cannot be null");
        }
        if (action == null || action.trim().isEmpty()) {
            throw new IllegalArgumentException("Action cannot be empty");
        }

        DeviceAction deviceAction = new DeviceAction();
        deviceAction.setDevice(device);
        deviceAction.setAction(action);
        deviceAction.setActionValue(actionValue);
        deviceAction.setExecutionOrder(actionCounter++);
        deviceAction.setDelaySeconds(delaySeconds);

        deviceActions.add(deviceAction);
        return this;
    }

    public AutomationRoutineBuilder addDeviceAction(SmartDevice device, String action) {
        return addDeviceAction(device, action, null, 0);
    }

    public AutomationRoutineBuilder addDeviceAction(SmartDevice device, String action, String actionValue) {
        return addDeviceAction(device, action, actionValue, 0);
    }

    public AutomationRoutineBuilder turnOnDevice(SmartDevice device) {
        return addDeviceAction(device, "TURN_ON");
    }

    public AutomationRoutineBuilder turnOffDevice(SmartDevice device) {
        return addDeviceAction(device, "TURN_OFF");
    }

    public AutomationRoutineBuilder setBrightness(SmartDevice device, int brightness) {
        if (brightness < 0 || brightness > 100) {
            throw new IllegalArgumentException("Brightness must be between 0 and 100");
        }
        return addDeviceAction(device, "SET_BRIGHTNESS", String.valueOf(brightness));
    }

    public AutomationRoutineBuilder setTemperature(SmartDevice device, double temperature) {
        if (temperature < 10 || temperature > 35) {
            throw new IllegalArgumentException("Temperature must be between 10 and 35 degrees");
        }
        return addDeviceAction(device, "SET_TEMPERATURE", String.valueOf(temperature));
    }

    public AutomationRoutineBuilder setColor(SmartDevice device, String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Color cannot be empty");
        }
        return addDeviceAction(device, "SET_COLOR", color);
    }

    public AutomationRoutineBuilder addDelay(int seconds) {
        if (seconds <= 0) {
            throw new IllegalArgumentException("Delay must be positive");
        }
        if (!deviceActions.isEmpty()) {
            deviceActions.get(deviceActions.size() - 1).setDelaySeconds(seconds);
        }
        return this;
    }

    public AutomationRoutine build() {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalStateException("Routine name is required");
        }
        if (deviceActions.isEmpty()) {
            throw new IllegalStateException("At least one device action is required");
        }

        AutomationRoutine routine = new AutomationRoutine();
        routine.setName(name);
        routine.setDescription(description);
        routine.setEnabled(enabled);

        for (DeviceAction action : deviceActions) {
            routine.addDeviceAction(action);
        }

        return routine;
    }

    public AutomationRoutineBuilder reset() {
        this.name = null;
        this.description = null;
        this.enabled = true;
        this.deviceActions = new ArrayList<>();
        this.actionCounter = 0;
        return this;
    }
}


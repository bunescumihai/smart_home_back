package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.patterns.behavioral.command.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandService {

    private final SmartDeviceService deviceService;
    private final RemoteControl remoteControl = new RemoteControl();

    public void executeCommand(Long deviceId, String commandType, Object parameter) {
        SmartDevice device = deviceService.getDeviceById(deviceId);
        Command command = createCommand(device, commandType, parameter);
        remoteControl.executeCommand(command);
    }

    public void queueCommand(Long deviceId, String commandType, Object parameter) {
        SmartDevice device = deviceService.getDeviceById(deviceId);
        Command command = createCommand(device, commandType, parameter);
        remoteControl.queueCommand(command);
    }

    public void executeQueuedCommands() {
        remoteControl.executeQueue();
    }

    public void undo() {
        remoteControl.undo();
    }

    public void redo() {
        remoteControl.redo();
    }

    public void clearQueue() {
        remoteControl.clearQueue();
    }

    public List<String> getCommandHistory() {
        return remoteControl.getCommandHistory();
    }

    public int getQueueSize() {
        return remoteControl.getQueueSize();
    }

    private Command createCommand(SmartDevice device, String commandType, Object parameter) {
        return switch (commandType.toUpperCase()) {
            case "TURN_ON" -> new TurnOnCommand(device);
            case "TURN_OFF" -> new TurnOffCommand(device);
            case "SET_BRIGHTNESS" -> {
                if (!(device instanceof Light light)) {
                    throw new IllegalArgumentException("Device is not a light");
                }
                if (parameter == null) {
                    throw new IllegalArgumentException("Brightness parameter is required for SET_BRIGHTNESS command");
                }
                if (!(parameter instanceof Integer)) {
                    throw new IllegalArgumentException("Brightness parameter must be an integer");
                }
                yield new SetBrightnessCommand(light, (Integer) parameter);
            }
            case "SET_COLOR" -> {
                if (!(device instanceof Light light)) {
                    throw new IllegalArgumentException("Device is not a light");
                }
                if (parameter == null) {
                    throw new IllegalArgumentException("Color parameter is required for SET_COLOR command");
                }
                if (!(parameter instanceof String)) {
                    throw new IllegalArgumentException("Color parameter must be a string");
                }
                yield new SetColorCommand(light, (String) parameter);
            }
            default -> throw new IllegalArgumentException("Unknown command type: " + commandType);
        };
    }
}

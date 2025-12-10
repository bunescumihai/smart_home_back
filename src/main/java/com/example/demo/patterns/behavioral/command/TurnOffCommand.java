package com.example.demo.patterns.behavioral.command;

import com.example.demo.model.SmartDevice;

public class TurnOffCommand implements Command {

    private final SmartDevice device;

    public TurnOffCommand(SmartDevice device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOff();
        System.out.println("[COMMAND] Executed: Turn OFF " + device.getName());
    }

    @Override
    public void undo() {
        device.turnOn();
        System.out.println("[COMMAND] Undone: Turn OFF " + device.getName() + " (turned ON)");
    }

    @Override
    public String getDescription() {
        return "Turn OFF " + device.getName();
    }
}


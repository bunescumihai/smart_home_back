package com.example.demo.patterns.behavioral.command;

import com.example.demo.model.SmartDevice;

public class TurnOnCommand implements Command {

    private final SmartDevice device;

    public TurnOnCommand(SmartDevice device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.turnOn();
        System.out.println("[COMMAND] Executed: Turn ON " + device.getName());
    }

    @Override
    public void undo() {
        device.turnOff();
        System.out.println("[COMMAND] Undone: Turn ON " + device.getName() + " (turned OFF)");
    }

    @Override
    public String getDescription() {
        return "Turn ON " + device.getName();
    }
}


package com.example.demo.patterns.behavioral.command;

import com.example.demo.model.Light;

public class SetBrightnessCommand implements Command {

    private final Light light;
    private final int newBrightness;
    private int previousBrightness;

    public SetBrightnessCommand(Light light, int brightness) {
        this.light = light;
        this.newBrightness = brightness;
    }

    @Override
    public void execute() {
        previousBrightness = light.getBrightness();
        light.setBrightness(newBrightness);
        System.out.println("[COMMAND] Executed: Set brightness of " + light.getName() + " to " + newBrightness + "%");
    }

    @Override
    public void undo() {
        light.setBrightness(previousBrightness);
        System.out.println("[COMMAND] Undone: Restored brightness of " + light.getName() + " to " + previousBrightness + "%");
    }

    @Override
    public String getDescription() {
        return "Set brightness of " + light.getName() + " to " + newBrightness + "%";
    }
}


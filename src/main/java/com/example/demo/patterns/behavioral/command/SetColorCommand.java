package com.example.demo.patterns.behavioral.command;

import com.example.demo.model.Light;


public class SetColorCommand implements Command {

    private final Light light;
    private final String newColor;
    private String previousColor;

    public SetColorCommand(Light light, String color) {
        this.light = light;
        this.newColor = color;
    }

    @Override
    public void execute() {
        previousColor = light.getColor();
        light.setColor(newColor);
        System.out.println("[COMMAND] Executed: Set color of " + light.getName() + " to " + newColor);
    }

    @Override
    public void undo() {
        light.setColor(previousColor);
        System.out.println("[COMMAND] Undone: Restored color of " + light.getName() + " to " + previousColor);
    }

    @Override
    public String getDescription() {
        return "Set color of " + light.getName() + " to " + newColor;
    }
}

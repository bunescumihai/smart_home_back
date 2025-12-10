package com.example.demo.patterns.behavioral.command;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RemoteControl {

    private final List<Command> commandHistory = new ArrayList<>();
    private final Queue<Command> commandQueue = new LinkedList<>();
    private int currentPosition = -1;

    public void executeCommand(Command command) {
        command.execute();

        while (commandHistory.size() > currentPosition + 1) {
            commandHistory.remove(commandHistory.size() - 1);
        }

        commandHistory.add(command);
        currentPosition++;
    }

    public void undo() {
        if (currentPosition < 0) {
            System.out.println("[REMOTE] Nothing to undo");
            return;
        }

        Command command = commandHistory.get(currentPosition);
        command.undo();
        currentPosition--;
    }

    public void redo() {
        if (currentPosition >= commandHistory.size() - 1) {
            System.out.println("[REMOTE] Nothing to redo");
            return;
        }

        currentPosition++;
        Command command = commandHistory.get(currentPosition);
        command.execute();
    }

    public void queueCommand(Command command) {
        commandQueue.add(command);
        System.out.println("[REMOTE] Queued: " + command.getDescription());
    }

    public void executeQueue() {
        System.out.println("[REMOTE] Executing queued commands (" + commandQueue.size() + " commands)");
        while (!commandQueue.isEmpty()) {
            Command command = commandQueue.poll();
            executeCommand(command);
        }
    }

    public void clearQueue() {
        commandQueue.clear();
        System.out.println("[REMOTE] Command queue cleared");
    }

    public List<String> getCommandHistory() {
        List<String> history = new ArrayList<>();
        for (int i = 0; i <= currentPosition; i++) {
            history.add(commandHistory.get(i).getDescription());
        }
        return history;
    }

    public int getQueueSize() {
        return commandQueue.size();
    }
}


package com.example.demo.patterns.behavioral.command;

public interface Command {

    void execute();

    void undo();

    String getDescription();
}


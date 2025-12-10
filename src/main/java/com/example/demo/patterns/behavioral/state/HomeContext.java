package com.example.demo.patterns.behavioral.state;

import java.util.ArrayList;
import java.util.List;

public class HomeContext {

    private HomeState currentState;
    private final List<String> stateHistory = new ArrayList<>();

    public HomeContext() {
        setState(new HomeMode());
    }

    public void setState(HomeState newState) {
        if (currentState != null) {
            currentState.exit(this);
        }

        currentState = newState;
        stateHistory.add(newState.getStateName());
        currentState.enter(this);
    }

    public void handleEvent(String event) {
        currentState.handleDeviceEvent(this, event);
    }

    public HomeState getCurrentState() {
        return currentState;
    }

    public String getCurrentStateName() {
        return currentState.getStateName();
    }

    public List<String> getStateHistory() {
        return new ArrayList<>(stateHistory);
    }
}


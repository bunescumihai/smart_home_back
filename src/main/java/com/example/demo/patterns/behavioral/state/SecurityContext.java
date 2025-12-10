package com.example.demo.patterns.behavioral.state;

public class SecurityContext {

    private SecurityState currentState;

    public SecurityContext() {
        currentState = new DisarmedState();
    }

    public void setState(SecurityState newState) {
        currentState = newState;
        System.out.println("[SECURITY] State changed to: " + newState.getStateName());
    }

    public void arm() {
        currentState.arm(this);
    }

    public void disarm() {
        currentState.disarm(this);
    }

    public void triggerAlarm() {
        currentState.triggerAlarm(this);
    }

    public String getCurrentStateName() {
        return currentState.getStateName();
    }
}


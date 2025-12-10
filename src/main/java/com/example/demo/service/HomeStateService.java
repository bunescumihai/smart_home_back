package com.example.demo.service;

import com.example.demo.patterns.behavioral.state.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeStateService {

    private final HomeContext homeContext = new HomeContext();
    private final SecurityContext securityContext = new SecurityContext();

    public void changeHomeMode(String mode) {
        HomeState newState = switch (mode.toUpperCase()) {
            case "HOME" -> new HomeMode();
            case "AWAY" -> new AwayMode();
            case "SLEEP" -> new SleepMode();
            default -> throw new IllegalArgumentException("Unknown mode: " + mode);
        };
        homeContext.setState(newState);
    }

    public void handleHomeEvent(String event) {
        homeContext.handleEvent(event);
    }

    public String getCurrentHomeMode() {
        return homeContext.getCurrentStateName();
    }

    public List<String> getHomeModeHistory() {
        return homeContext.getStateHistory();
    }

    public void armSecurity() {
        securityContext.arm();
    }

    public void disarmSecurity() {
        securityContext.disarm();
    }

    public void triggerSecurityAlarm() {
        securityContext.triggerAlarm();
    }

    public String getSecurityState() {
        return securityContext.getCurrentStateName();
    }
}


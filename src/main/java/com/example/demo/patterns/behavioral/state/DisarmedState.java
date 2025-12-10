package com.example.demo.patterns.behavioral.state;

public class DisarmedState implements SecurityState {

    @Override
    public void arm(SecurityContext context) {
        System.out.println("[SECURITY] 🛡️ Arming security system...");
        System.out.println("  → All sensors activated");
        System.out.println("  → Cameras in recording mode");
        context.setState(new ArmedState());
    }

    @Override
    public void disarm(SecurityContext context) {
        System.out.println("[SECURITY] Already disarmed");
    }

    @Override
    public void triggerAlarm(SecurityContext context) {
        System.out.println("[SECURITY] Cannot trigger - system is disarmed");
    }

    @Override
    public String getStateName() {
        return "DISARMED";
    }
}


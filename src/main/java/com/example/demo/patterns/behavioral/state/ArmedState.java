package com.example.demo.patterns.behavioral.state;

public class ArmedState implements SecurityState {

    @Override
    public void arm(SecurityContext context) {
        System.out.println("[SECURITY] Already armed");
    }

    @Override
    public void disarm(SecurityContext context) {
        System.out.println("[SECURITY] ✓ Disarming security system");
        context.setState(new DisarmedState());
    }

    @Override
    public void triggerAlarm(SecurityContext context) {
        System.out.println("[SECURITY] 🚨 ALARM TRIGGERED!");
        System.out.println("  → Sounding siren");
        System.out.println("  → Sending alerts to authorities");
        System.out.println("  → Recording video");
    }

    @Override
    public String getStateName() {
        return "ARMED";
    }
}


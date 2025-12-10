package com.example.demo.patterns.behavioral.state;


public class SleepMode implements HomeState {

    @Override
    public void enter(HomeContext context) {
        System.out.println("[STATE] 🌙 Entering SLEEP mode");
        System.out.println("  → Lights: Dimmed or OFF");
        System.out.println("  → Thermostat: Sleep temperature (19°C)");
        System.out.println("  → Security: Armed (Night)");
        System.out.println("  → Notifications: Muted");
    }

    @Override
    public void exit(HomeContext context) {
        System.out.println("[STATE] Exiting SLEEP mode - Good morning!");
    }

    @Override
    public void handleDeviceEvent(HomeContext context, String event) {
        switch (event) {
            case "WAKE_UP":
                context.setState(new HomeMode());
                break;
            case "MOTION_DETECTED":
                System.out.println("[SLEEP MODE] Motion detected - turning on night lights (10% brightness)");
                break;
            default:
                System.out.println("[SLEEP MODE] Handling event quietly: " + event);
        }
    }

    @Override
    public String getStateName() {
        return "SLEEP";
    }

    @Override
    public String getDescription() {
        return "Night mode - residents are sleeping";
    }
}


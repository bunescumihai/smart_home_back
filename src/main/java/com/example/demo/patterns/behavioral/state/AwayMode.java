package com.example.demo.patterns.behavioral.state;

public class AwayMode implements HomeState {

    @Override
    public void enter(HomeContext context) {
        System.out.println("[STATE] 🚪 Entering AWAY mode");
        System.out.println("  → Lights: All OFF");
        System.out.println("  → Thermostat: Energy-saving (18°C)");
        System.out.println("  → Security: Armed (Home)");
        System.out.println("  → Motion sensors: Active");
    }

    @Override
    public void exit(HomeContext context) {
        System.out.println("[STATE] Exiting AWAY mode");
    }

    @Override
    public void handleDeviceEvent(HomeContext context, String event) {
        switch (event) {
            case "ARRIVE_HOME":
                context.setState(new HomeMode());
                break;
            case "MOTION_DETECTED":
                System.out.println("[AWAY MODE] ⚠️ Motion detected while away! Sending alert...");
                break;
            default:
                System.out.println("[AWAY MODE] Handling event: " + event);
        }
    }

    @Override
    public String getStateName() {
        return "AWAY";
    }

    @Override
    public String getDescription() {
        return "Energy-saving mode - residents are away";
    }
}


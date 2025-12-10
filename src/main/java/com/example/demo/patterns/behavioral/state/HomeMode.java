package com.example.demo.patterns.behavioral.state;

public class HomeMode implements HomeState {

    @Override
    public void enter(HomeContext context) {
        System.out.println("[STATE] ✅ Entering HOME mode");
        System.out.println("  → Lights: Normal brightness");
        System.out.println("  → Thermostat: Comfort temperature (22°C)");
        System.out.println("  → Security: Disarmed");
    }

    @Override
    public void exit(HomeContext context) {
        System.out.println("[STATE] Exiting HOME mode");
    }

    @Override
    public void handleDeviceEvent(HomeContext context, String event) {
        switch (event) {
            case "LEAVE_HOME":
                context.setState(new AwayMode());
                break;
            case "GO_TO_SLEEP":
                context.setState(new SleepMode());
                break;
            default:
                System.out.println("[HOME MODE] Handling event: " + event);
        }
    }

    @Override
    public String getStateName() {
        return "HOME";
    }

    @Override
    public String getDescription() {
        return "Normal mode - residents are home";
    }
}


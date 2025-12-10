package com.example.demo.patterns.behavioral.observer;

import com.example.demo.model.Thermostat;


public class ThermostatObserver implements SensorObserver {

    private final Thermostat thermostat;

    public ThermostatObserver(Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    @Override
    public void update(String sensorName, String eventType, Object data) {
        switch (eventType) {
            case "TEMPERATURE_HIGH":
                double temp = (Double) data;
                System.out.println("  → [THERMOSTAT] Temperature too high (" + temp + "°C), switching to COOL mode");
                thermostat.setMode("COOL");
                thermostat.turnOn();
                break;

            case "TEMPERATURE_LOW":
                temp = (Double) data;
                System.out.println("  → [THERMOSTAT] Temperature too low (" + temp + "°C), switching to HEAT mode");
                thermostat.setMode("HEAT");
                thermostat.turnOn();
                break;

            case "TEMPERATURE_NORMAL":
                System.out.println("  → [THERMOSTAT] Temperature normal, maintaining AUTO mode");
                thermostat.setMode("AUTO");
                break;
        }
    }

    @Override
    public String getObserverName() {
        return "Thermostat-" + thermostat.getName();
    }
}


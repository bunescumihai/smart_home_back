package com.example.demo.patterns.behavioral.observer;

public class TemperatureSensor extends Sensor {

    private double currentTemperature;
    private double threshold = 25.0;

    public TemperatureSensor(String sensorName, String location) {
        super(sensorName, location);
        this.currentTemperature = 20.0;
    }

    public void setTemperature(double temperature) {
        this.currentTemperature = temperature;

        if (temperature > threshold) {
            notifyObservers("TEMPERATURE_HIGH", temperature);
        } else if (temperature < 15.0) {
            notifyObservers("TEMPERATURE_LOW", temperature);
        } else {
            notifyObservers("TEMPERATURE_NORMAL", temperature);
        }
    }

    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }
}


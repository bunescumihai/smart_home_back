package com.example.demo.patterns.behavioral.observer;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public abstract class Sensor {

    @Getter
    private final String sensorName;
    @Getter
    private final String location;
    private final List<SensorObserver> observers = new ArrayList<>();

    public Sensor(String sensorName, String location) {
        this.sensorName = sensorName;
        this.location = location;
    }

    public void attach(SensorObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("[SENSOR] " + observer.getObserverName() + " subscribed to " + sensorName);
        }
    }

    public void detach(SensorObserver observer) {
        observers.remove(observer);
        System.out.println("[SENSOR] " + observer.getObserverName() + " unsubscribed from " + sensorName);
    }

    protected void notifyObservers(String eventType, Object data) {
        System.out.println("[SENSOR] " + sensorName + " detected: " + eventType);
        for (SensorObserver observer : observers) {
            observer.update(sensorName, eventType, data);
        }
    }

    public int getObserverCount() {
        return observers.size();
    }
}


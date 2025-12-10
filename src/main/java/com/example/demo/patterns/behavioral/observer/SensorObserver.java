package com.example.demo.patterns.behavioral.observer;


public interface SensorObserver {

    void update(String sensorName, String eventType, Object data);

    String getObserverName();
}


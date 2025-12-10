package com.example.demo.patterns.structural.composite;

public interface DeviceComponent {

    void turnOn();

    void turnOff();

    String getStatus();

    String getName();

    boolean isPowerOn();

    default void add(DeviceComponent component) {
        throw new UnsupportedOperationException("Cannot add to a leaf device");
    }

    default void remove(DeviceComponent component) {
        throw new UnsupportedOperationException("Cannot remove from a leaf device");
    }

    default DeviceComponent getChild(int index) {
        throw new UnsupportedOperationException("Leaf device has no children");
    }
}


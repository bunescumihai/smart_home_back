package com.example.demo.patterns.behavioral.state;

public interface HomeState {

    void enter(HomeContext context);

    void exit(HomeContext context);

    void handleDeviceEvent(HomeContext context, String event);

    String getStateName();

    String getDescription();
}


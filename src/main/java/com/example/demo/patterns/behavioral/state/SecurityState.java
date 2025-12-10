package com.example.demo.patterns.behavioral.state;

public interface SecurityState {

    void arm(SecurityContext context);

    void disarm(SecurityContext context);

    void triggerAlarm(SecurityContext context);

    String getStateName();
}


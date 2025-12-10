package com.example.demo.patterns.creational.builder;

import com.example.demo.model.SmartDevice;
import org.springframework.stereotype.Component;

@Component
public class RoutineDirector {

    public AutomationRoutineBuilder constructGoodMorningRoutine() {
        return new AutomationRoutineBuilder()
                .setName("Good Morning")
                .setDescription("Wake up routine with gradual lighting and comfortable temperature")
                .setEnabled(true);
    }

    public AutomationRoutineBuilder constructGoodNightRoutine() {
        return new AutomationRoutineBuilder()
                .setName("Good Night")
                .setDescription("Sleep routine with all lights off and security enabled")
                .setEnabled(true);
    }
}


package com.example.demo.service;

import com.example.demo.patterns.creational.builder.AutomationRoutineBuilder;
import com.example.demo.patterns.creational.builder.RoutineDirector;
import com.example.demo.model.*;
import com.example.demo.repository.AutomationRoutineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutomationRoutineService {

    private final AutomationRoutineRepository routineRepository;
    private final SmartDeviceService deviceService;
    private final RoutineDirector routineDirector;

    @Transactional
    public AutomationRoutine createRoutine(AutomationRoutineBuilder builder) {
        AutomationRoutine routine = builder.build();
        return routineRepository.save(routine);
    }

    @Transactional
    public AutomationRoutine createGoodMorningRoutine(List<Long> deviceIds) {
        AutomationRoutineBuilder builder = routineDirector.constructGoodMorningRoutine();

        for (Long deviceId : deviceIds) {
            SmartDevice device = deviceService.getDeviceById(deviceId);

            if (device instanceof Light) {
                builder.setBrightness(device, 30)
                       .addDelay(2)
                       .setBrightness(device, 60)
                       .addDelay(2)
                       .setBrightness(device, 100);
            } else if (device instanceof Thermostat) {
                builder.turnOnDevice(device)
                       .setTemperature(device, 22.0);
            } else {
                builder.turnOnDevice(device);
            }
        }

        return routineRepository.save(builder.build());
    }

    @Transactional
    public AutomationRoutine createGoodNightRoutine(List<Long> deviceIds) {
        AutomationRoutineBuilder builder = routineDirector.constructGoodNightRoutine();

        for (Long deviceId : deviceIds) {
            SmartDevice device = deviceService.getDeviceById(deviceId);

            if (device instanceof Light) {
                builder.setBrightness(device, 10)
                       .addDelay(5)
                       .turnOffDevice(device);
            } else if (device instanceof SecurityCamera) {
                builder.turnOnDevice(device);
            } else if (device instanceof Thermostat) {
                builder.setTemperature(device, 18.0);
            } else {
                builder.turnOffDevice(device);
            }
        }

        return routineRepository.save(builder.build());
    }

    @Transactional
    public void executeRoutine(Long routineId) {
        AutomationRoutine routine = routineRepository.findById(routineId)
                .orElseThrow(() -> new RuntimeException("Routine not found with id: " + routineId));

        if (!routine.isEnabled()) {
            throw new RuntimeException("Routine is disabled");
        }

        routine.getDeviceActions().stream()
                .sorted((a, b) -> Integer.compare(a.getExecutionOrder(), b.getExecutionOrder()))
                .forEach(this::executeDeviceAction);
    }

    private void executeDeviceAction(DeviceAction action) {
        SmartDevice device = action.getDevice();
        String actionType = action.getAction();
        String actionValue = action.getActionValue();

        if (action.getDelaySeconds() > 0) {
            System.out.println("Waiting " + action.getDelaySeconds() + " seconds...");
        }

        switch (actionType) {
            case "TURN_ON" -> device.turnOn();
            case "TURN_OFF" -> device.turnOff();
            case "SET_BRIGHTNESS" -> {
                if (device instanceof Light light) {
                    light.setBrightness(Integer.parseInt(actionValue));
                }
            }
            case "SET_TEMPERATURE" -> {
                if (device instanceof Thermostat thermostat) {
                    thermostat.setTargetTemperature(Double.parseDouble(actionValue));
                }
            }
            case "SET_COLOR" -> {
                if (device instanceof Light light) {
                    light.setColor(actionValue);
                }
            }
        }

        deviceService.getDeviceById(device.getId());
        System.out.println("Executed: " + actionType + " on " + device.getName());
    }

    public List<AutomationRoutine> getAllRoutines() {
        return routineRepository.findAll();
    }

    public AutomationRoutine getRoutineById(Long id) {
        return routineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Routine not found with id: " + id));
    }

    public List<AutomationRoutine> getEnabledRoutines() {
        return routineRepository.findByEnabled(true);
    }

    @Transactional
    public void deleteRoutine(Long id) {
        routineRepository.deleteById(id);
    }
}


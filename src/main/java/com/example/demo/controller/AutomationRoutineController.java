package com.example.demo.controller;

import com.example.demo.patterns.creational.builder.AutomationRoutineBuilder;
import com.example.demo.dto.CreateRoutineRequest;
import com.example.demo.model.AutomationRoutine;
import com.example.demo.service.AutomationRoutineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routines")
@RequiredArgsConstructor
public class AutomationRoutineController {

    private final AutomationRoutineService routineService;

    @PostMapping
    public ResponseEntity<AutomationRoutine> createRoutine(@RequestBody CreateRoutineRequest request) {
        AutomationRoutine routine = switch (request.getRoutineType()) {
            case "GOOD_MORNING" -> routineService.createGoodMorningRoutine(request.getDeviceIds());
            case "GOOD_NIGHT" -> routineService.createGoodNightRoutine(request.getDeviceIds());
            default -> throw new IllegalArgumentException("Unknown routine type: " + request.getRoutineType());
        };

        return ResponseEntity.status(HttpStatus.CREATED).body(routine);
    }

    @PostMapping("/custom")
    public ResponseEntity<AutomationRoutine> createCustomRoutine(@RequestBody CreateRoutineRequest request) {
        AutomationRoutineBuilder builder = new AutomationRoutineBuilder()
                .setName(request.getName())
                .setDescription(request.getDescription());


        AutomationRoutine routine = routineService.createRoutine(builder);
        return ResponseEntity.status(HttpStatus.CREATED).body(routine);
    }

    @GetMapping
    public ResponseEntity<List<AutomationRoutine>> getAllRoutines() {
        return ResponseEntity.ok(routineService.getAllRoutines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutomationRoutine> getRoutine(@PathVariable Long id) {
        return ResponseEntity.ok(routineService.getRoutineById(id));
    }

    @GetMapping("/enabled")
    public ResponseEntity<List<AutomationRoutine>> getEnabledRoutines() {
        return ResponseEntity.ok(routineService.getEnabledRoutines());
    }

    @PostMapping("/{id}/execute")
    public ResponseEntity<String> executeRoutine(@PathVariable Long id) {
        routineService.executeRoutine(id);
        return ResponseEntity.ok("Routine executed successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoutine(@PathVariable Long id) {
        routineService.deleteRoutine(id);
        return ResponseEntity.noContent().build();
    }
}


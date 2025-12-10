package com.example.demo.controller;

import com.example.demo.service.HomeStateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/home-state")
@RequiredArgsConstructor
public class HomeStateController {

    private final HomeStateService homeStateService;

    @PostMapping("/mode")
    public ResponseEntity<String> changeMode(@RequestParam String mode) {
        homeStateService.changeHomeMode(mode);
        return ResponseEntity.ok("Mode changed to: " + mode);
    }

    @PostMapping("/event")
    public ResponseEntity<String> handleEvent(@RequestParam String event) {
        homeStateService.handleHomeEvent(event);
        return ResponseEntity.ok("Event handled: " + event);
    }

    @GetMapping("/mode")
    public ResponseEntity<String> getCurrentMode() {
        return ResponseEntity.ok(homeStateService.getCurrentHomeMode());
    }

    @GetMapping("/mode/history")
    public ResponseEntity<List<String>> getModeHistory() {
        return ResponseEntity.ok(homeStateService.getHomeModeHistory());
    }

    @PostMapping("/security/arm")
    public ResponseEntity<String> armSecurity() {
        homeStateService.armSecurity();
        return ResponseEntity.ok("Security armed");
    }

    @PostMapping("/security/disarm")
    public ResponseEntity<String> disarmSecurity() {
        homeStateService.disarmSecurity();
        return ResponseEntity.ok("Security disarmed");
    }

    @PostMapping("/security/trigger")
    public ResponseEntity<String> triggerAlarm() {
        homeStateService.triggerSecurityAlarm();
        return ResponseEntity.ok("Alarm triggered");
    }

    @GetMapping("/security/state")
    public ResponseEntity<String> getSecurityState() {
        return ResponseEntity.ok(homeStateService.getSecurityState());
    }
}


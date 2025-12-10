package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "device_actions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "routine_id")
    private AutomationRoutine routine;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "device_id")
    private SmartDevice device;

    @Column(nullable = false)
    private String action; // e.g., "TURN_ON", "TURN_OFF", "SET_BRIGHTNESS", "SET_TEMPERATURE"

    private String actionValue; // e.g., "80" for brightness, "22.5" for temperature

    @Column(nullable = false)
    private int executionOrder;

    private int delaySeconds;
}


package com.example.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateRoutineRequest {
    private String routineType; // "GOOD_MORNING", "GOOD_NIGHT", "CUSTOM"
    private String name;
    private String description;
    private List<Long> deviceIds;
}


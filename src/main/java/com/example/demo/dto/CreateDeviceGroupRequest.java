package com.example.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateDeviceGroupRequest {
    private String name;
    private String description;
    private List<Long> deviceIds;
}


package com.example.demo.dto;

import lombok.Data;

@Data
public class DecorateDeviceRequest {
    private Long deviceId;
    private String decoratorType; // "LOGGING", "SECURITY", "ENERGY", "ALL"
    private String authorizedUser;
}


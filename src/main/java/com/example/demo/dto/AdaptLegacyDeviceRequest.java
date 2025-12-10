package com.example.demo.dto;

import lombok.Data;

@Data
public class AdaptLegacyDeviceRequest {
    private String deviceId;
    private String deviceName;
    private String location;
}


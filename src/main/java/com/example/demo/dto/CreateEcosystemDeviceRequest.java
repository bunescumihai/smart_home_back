package com.example.demo.dto;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.DeviceType;
import lombok.Data;

@Data
public class CreateEcosystemDeviceRequest {
    private DeviceBrand ecosystem;
    private DeviceType deviceType;
    private String name;
    private String location;
}


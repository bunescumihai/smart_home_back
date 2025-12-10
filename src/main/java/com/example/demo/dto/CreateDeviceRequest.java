package com.example.demo.dto;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.DeviceType;
import lombok.Data;

@Data
public class CreateDeviceRequest {
    private DeviceType deviceType;
    private String name;
    private DeviceBrand brand;
    private String location;
}


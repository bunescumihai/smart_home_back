package com.example.demo.dto;

import lombok.Data;

@Data
public class ExecuteCommandRequest {
    private Long deviceId;
    private String commandType;
    private Object parameter;
}


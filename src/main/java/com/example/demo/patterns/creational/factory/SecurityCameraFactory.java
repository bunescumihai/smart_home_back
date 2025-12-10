package com.example.demo.patterns.creational.factory;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.DeviceType;
import com.example.demo.model.SecurityCamera;
import com.example.demo.model.SmartDevice;
import org.springframework.stereotype.Component;

@Component
public class SecurityCameraFactory extends SmartDeviceFactory {

    @Override
    public SmartDevice createDevice(String name, DeviceBrand brand, String location) {
        SecurityCamera camera = new SecurityCamera();
        camera.setName(name);
        camera.setDeviceType(DeviceType.SECURITY_CAMERA);
        camera.setBrand(brand);
        camera.setLocation(location);
        camera.setResolution(1080);
        camera.setMotionDetectionEnabled(true);
        camera.setNightVisionEnabled(true);
        camera.setRecording(false);
        return camera;
    }
}


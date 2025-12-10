package com.example.demo.patterns.creational.factory;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.DeviceType;
import com.example.demo.model.Light;
import com.example.demo.model.SmartDevice;
import org.springframework.stereotype.Component;

@Component
public class LightFactory extends SmartDeviceFactory {

    @Override
    public SmartDevice createDevice(String name, DeviceBrand brand, String location) {
        Light light = new Light();
        light.setName(name);
        light.setDeviceType(DeviceType.LIGHT);
        light.setBrand(brand);
        light.setLocation(location);

        light.setBrightness(100);
        light.setColor("white");

        return light;
    }

    @Override
    protected void initializeDevice(SmartDevice device) {
        super.initializeDevice(device);
        System.out.println("Light-specific initialization completed");
    }
}


package com.example.demo.patterns.creational.abstractfactory;

import com.example.demo.model.*;
import org.springframework.stereotype.Component;

@Component
public class GoogleHomeFactory implements SmartHomeEcosystemFactory {

    @Override
    public Light createLight(String name, String location) {
        Light light = new Light();
        light.setName(name);
        light.setDeviceType(DeviceType.LIGHT);
        light.setBrand(DeviceBrand.GOOGLE_HOME);
        light.setLocation(location);
        light.setBrightness(100);
        light.setColor("warm white");
        light.setPowerOn(false);
        return light;
    }

    @Override
    public Thermostat createThermostat(String name, String location) {
        Thermostat thermostat = new Thermostat();
        thermostat.setName(name);
        thermostat.setDeviceType(DeviceType.THERMOSTAT);
        thermostat.setBrand(DeviceBrand.GOOGLE_HOME);
        thermostat.setLocation(location);
        thermostat.setTargetTemperature(21.0);
        thermostat.setCurrentTemperature(20.0);
        thermostat.setMode("ECO");
        thermostat.setPowerOn(false);
        return thermostat;
    }

    @Override
    public SecurityCamera createSecurityCamera(String name, String location) {
        SecurityCamera camera = new SecurityCamera();
        camera.setName(name);
        camera.setDeviceType(DeviceType.SECURITY_CAMERA);
        camera.setBrand(DeviceBrand.GOOGLE_HOME);
        camera.setLocation(location);
        camera.setRecording(false);
        camera.setMotionDetectionEnabled(true);
        camera.setResolution(1080);
        camera.setNightVisionEnabled(true);
        camera.setPowerOn(false);
        return camera;
    }

    @Override
    public SmartPlug createSmartPlug(String name, String location) {
        SmartPlug plug = new SmartPlug();
        plug.setName(name);
        plug.setDeviceType(DeviceType.SMART_PLUG);
        plug.setBrand(DeviceBrand.GOOGLE_HOME);
        plug.setLocation(location);
        plug.setPowerConsumption(0.0);
        plug.setScheduleEnabled(false);
        plug.setPowerOn(false);
        return plug;
    }

    @Override
    public String getEcosystemName() {
        return "Google Home";
    }
}


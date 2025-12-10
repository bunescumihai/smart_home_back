package com.example.demo.patterns.creational.abstractfactory;

import com.example.demo.model.*;
import org.springframework.stereotype.Component;

@Component
public class AmazonAlexaFactory implements SmartHomeEcosystemFactory {

    @Override
    public Light createLight(String name, String location) {
        Light light = new Light();
        light.setName(name);
        light.setDeviceType(DeviceType.LIGHT);
        light.setBrand(DeviceBrand.AMAZON_ALEXA);
        light.setLocation(location);
        light.setBrightness(100);
        light.setColor("warm white");
        System.out.println("Created Amazon Alexa Light with warm white default");
        return light;
    }

    @Override
    public Thermostat createThermostat(String name, String location) {
        Thermostat thermostat = new Thermostat();
        thermostat.setName(name);
        thermostat.setDeviceType(DeviceType.THERMOSTAT);
        thermostat.setBrand(DeviceBrand.AMAZON_ALEXA);
        thermostat.setLocation(location);
        thermostat.setTargetTemperature(21.0);
        thermostat.setCurrentTemperature(20.0);
        thermostat.setMode("ECO");
        System.out.println("Created Amazon Alexa Thermostat with ECO mode");
        return thermostat;
    }

    @Override
    public SecurityCamera createSecurityCamera(String name, String location) {
        SecurityCamera camera = new SecurityCamera();
        camera.setName(name);
        camera.setDeviceType(DeviceType.SECURITY_CAMERA);
        camera.setBrand(DeviceBrand.AMAZON_ALEXA);
        camera.setLocation(location);
        camera.setResolution(1080);
        camera.setMotionDetectionEnabled(true);
        camera.setNightVisionEnabled(true);
        System.out.println("Created Amazon Alexa Security Camera with Ring integration");
        return camera;
    }

    @Override
    public SmartPlug createSmartPlug(String name, String location) {
        SmartPlug plug = new SmartPlug();
        plug.setName(name);
        plug.setDeviceType(DeviceType.SMART_PLUG);
        plug.setBrand(DeviceBrand.AMAZON_ALEXA);
        plug.setLocation(location);
        plug.setScheduleEnabled(true);
        System.out.println("Created Amazon Alexa Smart Plug with schedule enabled");
        return plug;
    }

    @Override
    public String getEcosystemName() {
        return "Amazon Alexa";
    }
}

package com.example.demo.patterns.creational.factory;

import com.example.demo.model.DeviceBrand;
import com.example.demo.model.DeviceType;
import com.example.demo.model.SmartDevice;
import com.example.demo.model.Thermostat;
import org.springframework.stereotype.Component;

@Component
public class ThermostatFactory extends SmartDeviceFactory {

    @Override
    public SmartDevice createDevice(String name, DeviceBrand brand, String location) {
        Thermostat thermostat = new Thermostat();
        thermostat.setName(name);
        thermostat.setDeviceType(DeviceType.THERMOSTAT);
        thermostat.setBrand(brand);
        thermostat.setLocation(location);
        thermostat.setTargetTemperature(22.0);
        thermostat.setCurrentTemperature(20.0);
        thermostat.setMode("AUTO");
        return thermostat;
    }
}


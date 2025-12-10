package com.example.demo.patterns.creational.abstractfactory;

import com.example.demo.model.Light;
import com.example.demo.model.SecurityCamera;
import com.example.demo.model.SmartPlug;
import com.example.demo.model.Thermostat;

public interface SmartHomeEcosystemFactory {

    Light createLight(String name, String location);

    Thermostat createThermostat(String name, String location);

    SecurityCamera createSecurityCamera(String name, String location);

    SmartPlug createSmartPlug(String name, String location);

    String getEcosystemName();
}


package com.example.demo.repository;

import com.example.demo.model.SmartDevice;
import com.example.demo.model.DeviceType;
import com.example.demo.model.DeviceBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SmartDeviceRepository extends JpaRepository<SmartDevice, Long> {

    List<SmartDevice> findByDeviceType(DeviceType deviceType);

    List<SmartDevice> findByBrand(DeviceBrand brand);

    List<SmartDevice> findByLocation(String location);

    List<SmartDevice> findByPowerOn(boolean powerOn);
}


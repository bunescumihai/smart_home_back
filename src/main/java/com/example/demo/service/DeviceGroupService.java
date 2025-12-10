package com.example.demo.service;

import com.example.demo.model.SmartDevice;
import com.example.demo.patterns.structural.composite.DeviceComponent;
import com.example.demo.patterns.structural.composite.DeviceGroup;
import com.example.demo.patterns.structural.composite.DeviceLeaf;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DeviceGroupService {

    private final SmartDeviceService deviceService;
    private final Map<String, DeviceGroup> deviceGroups = new HashMap<>();

    public DeviceGroup createGroup(String name, String description) {
        DeviceGroup group = new DeviceGroup(name, description);
        deviceGroups.put(name, group);
        System.out.println("Created device group: " + name);
        return group;
    }

    public void addDeviceToGroup(String groupName, Long deviceId) {
        DeviceGroup group = deviceGroups.get(groupName);
        if (group == null) {
            throw new RuntimeException("Group not found: " + groupName);
        }

        SmartDevice device = deviceService.getDeviceById(deviceId);
        DeviceLeaf leaf = new DeviceLeaf(device);
        group.add(leaf);
    }

    public void addDevicesToGroup(String groupName, List<Long> deviceIds) {
        for (Long deviceId : deviceIds) {
            addDeviceToGroup(groupName, deviceId);
        }
    }

    public void addGroupToGroup(String parentGroupName, DeviceGroup childGroup) {
        DeviceGroup parentGroup = deviceGroups.get(parentGroupName);
        if (parentGroup == null) {
            throw new RuntimeException("Parent group not found: " + parentGroupName);
        }
        parentGroup.add(childGroup);
    }

    @Transactional
    public void turnOnGroup(String groupName) {
        DeviceGroup group = deviceGroups.get(groupName);
        if (group == null) {
            throw new RuntimeException("Group not found: " + groupName);
        }
        group.turnOn();
    }

    @Transactional
    public void turnOffGroup(String groupName) {
        DeviceGroup group = deviceGroups.get(groupName);
        if (group == null) {
            throw new RuntimeException("Group not found: " + groupName);
        }
        group.turnOff();
    }

    public String getGroupStatus(String groupName) {
        DeviceGroup group = deviceGroups.get(groupName);
        if (group == null) {
            throw new RuntimeException("Group not found: " + groupName);
        }
        return group.getStatus();
    }

    public Map<String, DeviceGroup> getAllGroups() {
        return new HashMap<>(deviceGroups);
    }

    public void removeGroup(String groupName) {
        deviceGroups.remove(groupName);
        System.out.println("Removed group: " + groupName);
    }

    public void createPredefinedGroups() {
        DeviceGroup livingRoom = createGroup("Living Room Devices", "All devices in the living room");

        DeviceGroup security = createGroup("Security System", "All security-related devices");

        DeviceGroup bedroom = createGroup("Bedroom Devices", "All devices in the bedroom");

        System.out.println("Predefined groups created");
    }
}


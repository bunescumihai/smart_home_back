package com.example.demo.controller;

import com.example.demo.dto.CreateDeviceGroupRequest;
import com.example.demo.patterns.structural.composite.DeviceGroup;
import com.example.demo.service.DeviceGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller for Composite Pattern - Device Groups
 */
@RestController
@RequestMapping("/api/device-groups")
@RequiredArgsConstructor
public class DeviceGroupController {

    private final DeviceGroupService deviceGroupService;

    @PostMapping
    public ResponseEntity<DeviceGroup> createGroup(@RequestBody CreateDeviceGroupRequest request) {
        DeviceGroup group = deviceGroupService.createGroup(request.getName(), request.getDescription());

        if (request.getDeviceIds() != null && !request.getDeviceIds().isEmpty()) {
            deviceGroupService.addDevicesToGroup(request.getName(), request.getDeviceIds());
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(group);
    }

    @PostMapping("/{groupName}/devices/{deviceId}")
    public ResponseEntity<String> addDeviceToGroup(
            @PathVariable String groupName,
            @PathVariable Long deviceId) {
        deviceGroupService.addDeviceToGroup(groupName, deviceId);
        return ResponseEntity.ok("Device added to group");
    }

    @PostMapping("/{groupName}/turn-on")
    public ResponseEntity<String> turnOnGroup(@PathVariable String groupName) {
        deviceGroupService.turnOnGroup(groupName);
        return ResponseEntity.ok("Group turned on: " + groupName);
    }

    @PostMapping("/{groupName}/turn-off")
    public ResponseEntity<String> turnOffGroup(@PathVariable String groupName) {
        deviceGroupService.turnOffGroup(groupName);
        return ResponseEntity.ok("Group turned off: " + groupName);
    }

    @GetMapping("/{groupName}/status")
    public ResponseEntity<String> getGroupStatus(@PathVariable String groupName) {
        String status = deviceGroupService.getGroupStatus(groupName);
        return ResponseEntity.ok(status);
    }

    @GetMapping
    public ResponseEntity<Map<String, DeviceGroup>> getAllGroups() {
        return ResponseEntity.ok(deviceGroupService.getAllGroups());
    }

    @PostMapping("/predefined")
    public ResponseEntity<String> createPredefinedGroups() {
        deviceGroupService.createPredefinedGroups();
        return ResponseEntity.ok("Predefined groups created");
    }

    @DeleteMapping("/{groupName}")
    public ResponseEntity<Void> deleteGroup(@PathVariable String groupName) {
        deviceGroupService.removeGroup(groupName);
        return ResponseEntity.noContent().build();
    }
}


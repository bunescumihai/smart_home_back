package com.example.demo.controller;

import com.example.demo.dto.ExecuteCommandRequest;
import com.example.demo.service.CommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commands")
@RequiredArgsConstructor
public class CommandController {

    private final CommandService commandService;

    @PostMapping("/execute")
    public ResponseEntity<String> executeCommand(@RequestBody ExecuteCommandRequest request) {
        commandService.executeCommand(request.getDeviceId(), request.getCommandType(), request.getParameter());
        return ResponseEntity.ok("Command executed");
    }

    @PostMapping("/queue")
    public ResponseEntity<String> queueCommand(@RequestBody ExecuteCommandRequest request) {
        commandService.queueCommand(request.getDeviceId(), request.getCommandType(), request.getParameter());
        return ResponseEntity.ok("Command queued");
    }

    @PostMapping("/execute-queue")
    public ResponseEntity<String> executeQueue() {
        commandService.executeQueuedCommands();
        return ResponseEntity.ok("Queue executed");
    }

    @PostMapping("/undo")
    public ResponseEntity<String> undo() {
        commandService.undo();
        return ResponseEntity.ok("Command undone");
    }

    @PostMapping("/redo")
    public ResponseEntity<String> redo() {
        commandService.redo();
        return ResponseEntity.ok("Command redone");
    }

    @DeleteMapping("/queue")
    public ResponseEntity<String> clearQueue() {
        commandService.clearQueue();
        return ResponseEntity.ok("Queue cleared");
    }

    @GetMapping("/history")
    public ResponseEntity<List<String>> getHistory() {
        return ResponseEntity.ok(commandService.getCommandHistory());
    }

    @GetMapping("/queue/size")
    public ResponseEntity<Integer> getQueueSize() {
        return ResponseEntity.ok(commandService.getQueueSize());
    }
}


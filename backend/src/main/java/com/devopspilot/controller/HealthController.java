package com.devopspilot.controller;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class HealthController {
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("application", "DevOpsPilot", "status", "UP", "message", "Backend is running");
    }
}

package com.portfolio.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * HealthController - A simple endpoint to verify the application is running.
 *
 * In real-world apps, health checks are used by:
 * - Kubernetes to know if a pod is alive
 * - Load balancers to route traffic
 * - Monitoring tools like Prometheus/Grafana
 */

@RestController                    // = @Controller + @ResponseBody (returns JSON automatically)
@RequestMapping("/api/v1")         // Base URL for all endpoints in this controller
public class HealthController {

    @GetMapping("/health")         // Handles GET /api/v1/health
    public Map<String, Object> healthCheck() {

        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Portfolio Backend is running!");
        response.put("timestamp", LocalDateTime.now());
        response.put("version", "1.0.0");

        return response;   // Spring automatically converts this Map to JSON
    }

    @GetMapping("/info")
    public Map<String, String> getInfo(){
        Map<String, String> response = new HashMap<>();
        response.put("Developer Name", "Boss");
        response.put("Project", "Full Stack Portfolio");
        response.put("Java Version", System.getProperty("java.version"));

        return response;
    }

    @GetMapping("/ping")
    public String replyPing(){
        return "Pong !!!";
    }
}
package com.smarthealth.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import com.smarthealth.service.HealthService;
import com.smarthealth.model.*;
import java.util.List;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthController {

    @Autowired
    private HealthService healthService;

    // Auto-generate new data every 1 minute (for demo)
    @Scheduled(fixedRate = 60000)
    public void autoUpdate() {
        healthService.generateHealthData();
    }

    // Manual generation endpoint
    @GetMapping("/generate")
    public String manualGenerate() {
        healthService.generateHealthData();
        return "✅ Health data generated successfully!";
    }

    // Get recent health data
    @GetMapping("/data")
    public List<HealthData> getHealthData() {
        List<HealthData> data = healthService.getRecentHealthData();
        data.forEach(d -> {
            if (d.getCommunity() != null) {
                // Force-load community name to avoid lazy serialization issues
                d.getCommunity().getName();
            }
        });
        return data;
    }

    // Get recent alerts
    @GetMapping("/alerts")
    public List<Alert> getAlerts() {
        List<Alert> alerts = healthService.getRecentAlerts();
        alerts.forEach(a -> {
            if (a.getCommunity() != null) {
                a.getCommunity().getName();
            }
        });
        return alerts;
    }
}

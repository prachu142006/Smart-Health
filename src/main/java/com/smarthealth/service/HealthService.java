package com.smarthealth.service;

import com.smarthealth.model.*;
import com.smarthealth.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HealthService {

    @Autowired
    private HealthRepository healthRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private CommunityRepository communityRepository;

    // ✅ Generate random realistic health data for Navi Mumbai villages
    public void generateHealthData() {

        // Navi Mumbai villages
        String[] villages = {"Kharghar", "Belapur", "Nerul", "Ghansoli", "Airoli", "Turbhe"};

        for (String name : villages) {

            Community community = communityRepository.findByName(name);
            if (community == null) {
                community = new Community(name);
                communityRepository.save(community);
            }

            // Random realistic values
            double temperature = 25 + Math.random() * 10; // 25°C to 35°C
            double humidity = 40 + Math.random() * 60;    // 40% to 100%
            double ph = 5 + Math.random() * 3;             // 5 to 8

            String risk = "Low";
            String disease = "Safe";

            // Disease detection logic
            if (ph < 6.5) {
                risk = "High";
                disease = "Cholera";
            } else if (humidity > 80) {
                risk = "Moderate";
                disease = "Typhoid";
            } else if (temperature > 33) {
                risk = "Moderate";
                disease = "Dengue";
            }

            // ✅ Create HealthData with proper community reference
            HealthData data = new HealthData(
                    community,
                    temperature,
                    humidity,
                    ph,
                    risk,
                    disease,
                    (int) (Math.random() * 10), // random cases
                    LocalDateTime.now()
            );

            data.setCommunity(community);
            healthRepository.save(data);

            // ✅ Create Alert if disease exists
            if (!"Safe".equalsIgnoreCase(disease)) {
                String msg = disease + " risk detected in " + community.getName() + " area!";
                Alert alert = new Alert(community, msg, risk, LocalDateTime.now());
                alert.setCommunity(community);
                alertRepository.save(alert);
            }
        }
    }

    // ✅ Fetch latest health data with community names pre-loaded
    public List<HealthData> getRecentHealthData() {
        List<HealthData> dataList = healthRepository.findTop10ByOrderByTimestampDesc();
        dataList.forEach(d -> {
            if (d.getCommunity() != null) {
                d.getCommunity().getName(); // ensures it's fetched before JSON serialization
            }
        });
        return dataList;
    }

    // ✅ Fetch latest alerts with community names pre-loaded
    public List<Alert> getRecentAlerts() {
        List<Alert> alerts = alertRepository.findTop10ByOrderByTimestampDesc();
        alerts.forEach(a -> {
            if (a.getCommunity() != null) {
                a.getCommunity().getName();
            }
        });
        return alerts;
    }
}

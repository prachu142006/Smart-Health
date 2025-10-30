package com.smarthealth.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "health_data")
public class HealthData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "community_id")
    @JsonBackReference
    private Community community;

    private double temperature = 0;
    private double humidity = 0;
    private double ph = 0;
    private String risk;
    private String disease;
    private int cases = 0;
    private LocalDateTime timestamp;

    public HealthData() {}

    public HealthData(Community community, double temperature, double humidity, double ph, String risk, String disease, int cases, LocalDateTime timestamp) {
        this.community = community;
        this.temperature = temperature;
        this.humidity = humidity;
        this.ph = ph;
        this.risk = risk;
        this.disease = disease;
        this.cases = cases;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Community getCommunity() { return community; }
    public void setCommunity(Community community) { this.community = community; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }

    public double getPh() { return ph; }
    public void setPh(double ph) { this.ph = ph; }

    public String getRisk() { return risk; }
    public void setRisk(String risk) { this.risk = risk; }

    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }

    public int getCases() { return cases; }
    public void setCases(int cases) { this.cases = cases; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getCommunityName() { return community != null ? community.getName() : "-"; }
}

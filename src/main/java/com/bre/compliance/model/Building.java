package com.bre.compliance.model;

import java.util.Set;

public class Building {

    private String name;
    private int energyEfficiencyScore;
    private double co2Emissions;
    private Set<String> safetyCertificates;

    // ✅ Default constructor for Jackson
    public Building() {}

    public Building(String name, int energyEfficiencyScore, double co2Emissions, Set<String> safetyCertificates) {
        this.name = name;
        this.energyEfficiencyScore = energyEfficiencyScore;
        this.co2Emissions = co2Emissions;
        this.safetyCertificates = safetyCertificates;
    }

    // ✅ Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getEnergyEfficiencyScore() { return energyEfficiencyScore; }
    public void setEnergyEfficiencyScore(int energyEfficiencyScore) { this.energyEfficiencyScore = energyEfficiencyScore; }

    public double getCo2Emissions() { return co2Emissions; }
    public void setCo2Emissions(double co2Emissions) { this.co2Emissions = co2Emissions; }

    public Set<String> getSafetyCertificates() { return safetyCertificates; }
    public void setSafetyCertificates(Set<String> safetyCertificates) { this.safetyCertificates = safetyCertificates; }
}

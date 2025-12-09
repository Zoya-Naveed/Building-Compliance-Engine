package com.bre.compliance;

import com.bre.compliance.model.Building;
import com.bre.compliance.model.ComplianceResult;
import com.bre.compliance.rules.*;
import com.bre.compliance.service.ComplianceEvaluator;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Create ObjectMapper for JSON parsing
        ObjectMapper mapper = new ObjectMapper();
        List<Building> buildings;

        try {
            // Read buildings.json from project root
            buildings = mapper.readValue(new File("buildings.json"), new TypeReference<List<Building>>() {});
        } catch (IOException e) {
            System.out.println("Failed to read buildings.json: " + e.getMessage());
            return;
        }

        // Initialize evaluator and add rules
        ComplianceEvaluator evaluator = new ComplianceEvaluator();
        evaluator.addRule(new EnergyEfficiencyRule());
        evaluator.addRule(new CarbonEmissionRule());
        evaluator.addRule(new SafetyCertificationRule());

        // Evaluate each building from JSON
        for (Building building : buildings) {
            System.out.println("Evaluating: " + building.getName());
            List<ComplianceResult> results = evaluator.evaluate(building);
            results.forEach(result ->
                    System.out.println(result.getRuleName() + ": " +
                            (result.isPassed() ? "PASS" : "FAIL") +
                            " - " + result.getMessage())
            );
            System.out.println("-------------------------------------------------");
        }
    }
}

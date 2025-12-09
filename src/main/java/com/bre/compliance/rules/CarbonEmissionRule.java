package com.bre.compliance.rules;

import com.bre.compliance.model.Building;
import com.bre.compliance.model.ComplianceResult;

public class CarbonEmissionRule implements ComplianceRule {
    private static final double MAX_CO2 = 50.0;

    @Override
    public ComplianceResult evaluate(Building building) {
        boolean passed = building.getCo2Emissions() <= MAX_CO2;
        String message = passed ? "CO2 emission levels acceptable."
                                : "CO2 emissions exceed allowed threshold.";
        return new ComplianceResult("Carbon Emission Rule", passed, message);
    }
}

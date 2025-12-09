package com.bre.compliance.rules;

import com.bre.compliance.model.Building;
import com.bre.compliance.model.ComplianceResult;

public class EnergyEfficiencyRule implements ComplianceRule {
    private static final int MIN_SCORE = 75;

    @Override
    public ComplianceResult evaluate(Building building) {
        boolean passed = building.getEnergyEfficiencyScore() >= MIN_SCORE;
        String message = passed ? "Energy efficiency requirement met."
                                : "Energy efficiency score below minimum threshold.";
        return new ComplianceResult("Energy Efficiency Rule", passed, message);
    }
}

package com.bre.compliance.rules;

import com.bre.compliance.model.Building;
import com.bre.compliance.model.ComplianceResult;

public class SafetyCertificationRule implements ComplianceRule {
    private static final String REQUIRED_CERT = "FireSafety";

    @Override
    public ComplianceResult evaluate(Building building) {
        boolean passed = building.getSafetyCertificates().contains(REQUIRED_CERT);
        String message = passed ? "Required safety certification present."
                                : "Missing mandatory safety certification.";
        return new ComplianceResult("Safety Certification Rule", passed, message);
    }
}

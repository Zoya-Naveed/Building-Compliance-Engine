package com.bre.compliance.rules;

import com.bre.compliance.model.Building;
import com.bre.compliance.model.ComplianceResult;

public interface ComplianceRule {
    ComplianceResult evaluate(Building building);
}

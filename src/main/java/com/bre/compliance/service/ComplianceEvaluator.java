package com.bre.compliance.service;

import com.bre.compliance.model.Building;
import com.bre.compliance.model.ComplianceResult;
import com.bre.compliance.rules.ComplianceRule;

import java.util.ArrayList;
import java.util.List;

public class ComplianceEvaluator {
    private final List<ComplianceRule> rules = new ArrayList<>();

    public void addRule(ComplianceRule rule) { rules.add(rule); }

    public List<ComplianceResult> evaluate(Building building) {
        List<ComplianceResult> results = new ArrayList<>();
        for (ComplianceRule rule : rules) { results.add(rule.evaluate(building)); }
        return results;
    }
}

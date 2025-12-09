package com.bre.compliance.model;

public class ComplianceResult {
    private final String ruleName;
    private final boolean passed;
    private final String message;

    public ComplianceResult(String ruleName, boolean passed, String message) {
        this.ruleName = ruleName;
        this.passed = passed;
        this.message = message;
    }

    public String getRuleName() { return ruleName; }
    public boolean isPassed() { return passed; }
    public String getMessage() { return message; }
}

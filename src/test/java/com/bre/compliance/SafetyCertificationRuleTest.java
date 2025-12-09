package com.bre.compliance;

import com.bre.compliance.model.Building;
import com.bre.compliance.rules.SafetyCertificationRule;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class SafetyCertificationRuleTest {

    @Test
    void shouldPassWhenRequiredCertificationPresent() {
        Building building = new Building(
                "Test Building",
                80,
                40,
                Set.of("FireSafety", "StructuralSafety")
        );

        SafetyCertificationRule rule = new SafetyCertificationRule();
        assertTrue(rule.evaluate(building).isPassed(), "Building has required FireSafety certification");
    }

    @Test
    void shouldFailWhenRequiredCertificationMissing() {
        Building building = new Building(
                "Test Building",
                80,
                40,
                Set.of("StructuralSafety")  // Missing FireSafety
        );

        SafetyCertificationRule rule = new SafetyCertificationRule();
        assertFalse(rule.evaluate(building).isPassed(), "Building is missing required FireSafety certification");
    }
}

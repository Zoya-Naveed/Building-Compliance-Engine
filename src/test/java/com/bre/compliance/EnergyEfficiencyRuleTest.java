package com.bre.compliance;

import com.bre.compliance.model.Building;
import com.bre.compliance.rules.EnergyEfficiencyRule;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EnergyEfficiencyRuleTest {

    @Test
    void shouldPassWhenEnergyScoreIsAboveThreshold() {
        Building building = new Building("Test", 85, 40, Set.of());
        EnergyEfficiencyRule rule = new EnergyEfficiencyRule();

        assertTrue(rule.evaluate(building).isPassed());
    }
}

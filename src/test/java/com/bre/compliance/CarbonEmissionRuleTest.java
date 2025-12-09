package com.bre.compliance;

import com.bre.compliance.model.Building;
import com.bre.compliance.rules.CarbonEmissionRule;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class CarbonEmissionRuleTest {

    @Test
    void shouldFailWhenCO2ExceedsThreshold() {
        Building building = new Building("Test", 80, 60, Set.of());
        CarbonEmissionRule rule = new CarbonEmissionRule();

        assertFalse(rule.evaluate(building).isPassed());
    }
}

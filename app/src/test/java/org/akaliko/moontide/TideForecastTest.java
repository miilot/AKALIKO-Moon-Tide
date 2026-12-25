package org.akaliko.moontide;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TideForecastTest {
    @Test
    public void calculatesCurrentHighAndLow() {
        TideForecast.Result result = TideForecast.fromValues(
                new double[]{0.42, 1.23, -0.31}, 0);

        assertEquals("0.42 m", result.currentText());
        assertEquals("HIGH 1.23 m", result.highText());
        assertEquals("LOW -0.31 m", result.lowText());
    }

    @Test
    public void rejectsInvalidValueIndex() {
        try {
            TideForecast.fromValues(new double[]{0.42, 1.23}, 2);
            throw new AssertionError("Expected invalid series to be rejected");
        } catch (IllegalArgumentException expected) {
            assertEquals("Invalid forecast values", expected.getMessage());
        }
    }
}

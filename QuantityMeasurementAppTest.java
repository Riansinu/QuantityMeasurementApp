package com.qm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    void testFeetToFeetEqual(){
        assertTrue(
                new QuantityMeasurementApp.QuantityLength(
                        1, QuantityMeasurementApp.LengthUnit.FEET
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                1, QuantityMeasurementApp.LengthUnit.FEET
                        ))
        );
    }

    @Test
    void testInchToInchEqual(){
        assertTrue(
                new QuantityMeasurementApp.QuantityLength(
                        1, QuantityMeasurementApp.LengthUnit.INCH
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                1, QuantityMeasurementApp.LengthUnit.INCH
                        ))
        );
    }

    @Test
    void testFeetToInchConversion(){
        assertTrue(
                new QuantityMeasurementApp.QuantityLength(
                        1, QuantityMeasurementApp.LengthUnit.FEET
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                12, QuantityMeasurementApp.LengthUnit.INCH
                        ))
        );
    }

    @Test
    void testDifferentValues(){
        assertFalse(
                new QuantityMeasurementApp.QuantityLength(
                        2, QuantityMeasurementApp.LengthUnit.FEET
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                1, QuantityMeasurementApp.LengthUnit.FEET
                        ))
        );
    }

    @Test
    void testNullComparison(){
        assertFalse(
                new QuantityMeasurementApp.QuantityLength(
                        1,
                        QuantityMeasurementApp.LengthUnit.FEET
                ).equals(null)
        );
    }

    @Test
    void testSameReference(){
        var q =
                new QuantityMeasurementApp.QuantityLength(
                        1,
                        QuantityMeasurementApp.LengthUnit.FEET
                );

        assertTrue(q.equals(q));
    }
}
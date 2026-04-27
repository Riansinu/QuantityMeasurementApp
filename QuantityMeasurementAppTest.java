import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    void testYardToFeet(){
        assertTrue(
                new QuantityMeasurementApp.QuantityLength(
                        1,
                        QuantityMeasurementApp.LengthUnit.YARD
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                3,
                                QuantityMeasurementApp.LengthUnit.FEET
                        ))
        );
    }

    @Test
    void testYardToInch(){
        assertTrue(
                new QuantityMeasurementApp.QuantityLength(
                        1,
                        QuantityMeasurementApp.LengthUnit.YARD
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                36,
                                QuantityMeasurementApp.LengthUnit.INCH
                        ))
        );
    }

    @Test
    void testCmToInch(){
        assertTrue(
                new QuantityMeasurementApp.QuantityLength(
                        1,
                        QuantityMeasurementApp.LengthUnit.CENTIMETER
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                0.393701,
                                QuantityMeasurementApp.LengthUnit.INCH
                        ))
        );
    }

    @Test
    void testDifferentValues(){
        assertFalse(
                new QuantityMeasurementApp.QuantityLength(
                        1,
                        QuantityMeasurementApp.LengthUnit.YARD
                ).equals(
                        new QuantityMeasurementApp.QuantityLength(
                                2,
                                QuantityMeasurementApp.LengthUnit.FEET
                        ))
        );
    }

    @Test
    void testTransitive(){
        var a = new QuantityMeasurementApp.QuantityLength(
                1,
                QuantityMeasurementApp.LengthUnit.YARD
        );

        var b = new QuantityMeasurementApp.QuantityLength(
                3,
                QuantityMeasurementApp.LengthUnit.FEET
        );

        var c = new QuantityMeasurementApp.QuantityLength(
                36,
                QuantityMeasurementApp.LengthUnit.INCH
        );

        assertTrue(a.equals(b));
        assertTrue(b.equals(c));
        assertTrue(a.equals(c));
    }
}
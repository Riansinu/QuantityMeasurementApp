import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class QuantityMeasurementAppTest {

    double EPS = 0.0001;

    @Test
    void feetToInches(){
        assertEquals(
                12.0,
                QuantityMeasurementApp
                        .QuantityLength.convert(
                                1,
                                QuantityMeasurementApp.LengthUnit.FEET,
                                QuantityMeasurementApp.LengthUnit.INCH
                        ),
                EPS
        );
    }

    @Test
    void inchesToFeet(){
        assertEquals(
                2.0,
                QuantityMeasurementApp
                        .QuantityLength.convert(
                                24,
                                QuantityMeasurementApp.LengthUnit.INCH,
                                QuantityMeasurementApp.LengthUnit.FEET
                        ),
                EPS
        );
    }

    @Test
    void yardsToInches(){
        assertEquals(
                36.0,
                QuantityMeasurementApp
                        .QuantityLength.convert(
                                1,
                                QuantityMeasurementApp.LengthUnit.YARD,
                                QuantityMeasurementApp.LengthUnit.INCH
                        ),
                EPS
        );
    }

    @Test
    void roundTrip(){
        double v=5;

        double inches=
                QuantityMeasurementApp.QuantityLength
                        .convert(
                                v,
                                QuantityMeasurementApp.LengthUnit.FEET,
                                QuantityMeasurementApp.LengthUnit.INCH
                        );

        double back=
                QuantityMeasurementApp.QuantityLength
                        .convert(
                                inches,
                                QuantityMeasurementApp.LengthUnit.INCH,
                                QuantityMeasurementApp.LengthUnit.FEET
                        );

        assertEquals(v,back,EPS);
    }

    @Test
    void zeroConversion(){
        assertEquals(
                0,
                QuantityMeasurementApp
                        .QuantityLength.convert(
                                0,
                                QuantityMeasurementApp.LengthUnit.FEET,
                                QuantityMeasurementApp.LengthUnit.INCH
                        ),
                EPS
        );
    }

    @Test
    void invalidUnitThrows(){
        assertThrows(
                IllegalArgumentException.class,
                () -> QuantityMeasurementApp
                        .QuantityLength.convert(
                                1,
                                null,
                                QuantityMeasurementApp.LengthUnit.INCH
                        )
        );
    }
}
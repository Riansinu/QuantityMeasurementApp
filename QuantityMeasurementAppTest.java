import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class QuantityMeasurementAppTest {

    double EPS=0.001;

    @Test
    void feetPlusFeet(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                )
                        .add(
                                new QuantityMeasurementApp
                                        .QuantityLength(
                                        2,
                                        QuantityMeasurementApp
                                                .LengthUnit.FEET
                                )
                        );

        assertEquals(
                3,
                result.getValue(),
                EPS
        );
    }

    @Test
    void feetPlusInches(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                )
                        .add(
                                new QuantityMeasurementApp
                                        .QuantityLength(
                                        12,
                                        QuantityMeasurementApp
                                                .LengthUnit.INCH
                                )
                        );

        assertEquals(
                2,
                result.getValue(),
                EPS
        );
    }

    @Test
    void inchPlusFeet(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        12,
                        QuantityMeasurementApp
                                .LengthUnit.INCH
                )
                        .add(
                                new QuantityMeasurementApp
                                        .QuantityLength(
                                        1,
                                        QuantityMeasurementApp
                                                .LengthUnit.FEET
                                )
                        );

        assertEquals(
                24,
                result.getValue(),
                EPS
        );
    }

    @Test
    void yardPlusFeet(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.YARD
                )
                        .add(
                                new QuantityMeasurementApp
                                        .QuantityLength(
                                        3,
                                        QuantityMeasurementApp
                                                .LengthUnit.FEET
                                )
                        );

        assertEquals(
                2,
                result.getValue(),
                EPS
        );
    }

    @Test
    void addZero(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        5,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                )
                        .add(
                                new QuantityMeasurementApp
                                        .QuantityLength(
                                        0,
                                        QuantityMeasurementApp
                                                .LengthUnit.INCH
                                )
                        );

        assertEquals(
                5,
                result.getValue(),
                EPS
        );
    }

    @Test
    void nullThrows(){
        assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                ).add(null)
        );
    }
}
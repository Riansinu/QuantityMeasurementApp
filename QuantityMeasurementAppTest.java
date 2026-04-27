import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class QuantityMeasurementAppTest {

    double EPS=.001;

    @Test
    void addTargetFeet(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                ).add(
                        new QuantityMeasurementApp
                                .QuantityLength(
                                12,
                                QuantityMeasurementApp
                                        .LengthUnit.INCH
                        ),
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                );

        assertEquals(
                2,
                result.getValue(),
                EPS
        );
    }

    @Test
    void addTargetInches(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                ).add(
                        new QuantityMeasurementApp
                                .QuantityLength(
                                12,
                                QuantityMeasurementApp
                                        .LengthUnit.INCH
                        ),
                        QuantityMeasurementApp
                                .LengthUnit.INCH
                );

        assertEquals(
                24,
                result.getValue(),
                EPS
        );
    }

    @Test
    void addTargetYards(){

        var result=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                ).add(
                        new QuantityMeasurementApp
                                .QuantityLength(
                                12,
                                QuantityMeasurementApp
                                        .LengthUnit.INCH
                        ),
                        QuantityMeasurementApp
                                .LengthUnit.YARD
                );

        assertEquals(
                0.6667,
                result.getValue(),
                0.01
        );
    }

    @Test
    void commutative(){

        var a=
                new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                );

        var b=
                new QuantityMeasurementApp
                        .QuantityLength(
                        12,
                        QuantityMeasurementApp
                                .LengthUnit.INCH
                );

        assertEquals(
                a.add(
                        b,
                        QuantityMeasurementApp
                                .LengthUnit.YARD
                ).getValue(),

                b.add(
                        a,
                        QuantityMeasurementApp
                                .LengthUnit.YARD
                ).getValue(),

                0.01
        );
    }

    @Test
    void nullTargetThrows(){

        assertThrows(
                IllegalArgumentException.class,
                ()-> new QuantityMeasurementApp
                        .QuantityLength(
                        1,
                        QuantityMeasurementApp
                                .LengthUnit.FEET
                ).add(
                        new QuantityMeasurementApp
                                .QuantityLength(
                                12,
                                QuantityMeasurementApp
                                        .LengthUnit.INCH
                        ),
                        null
                )
        );
    }
}
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class QuantityLengthTest {

    double EPS=.001;

    @Test
    void inchToFeet(){
        assertEquals(
                1.0,
                LengthUnit.INCHES
                        .convertToBaseUnit(12),
                EPS
        );
    }

    @Test
    void feetToInches(){
        assertEquals(
                12.0,
                LengthUnit.INCHES
                        .convertFromBaseUnit(1),
                EPS
        );
    }

    @Test
    void equalityStillWorks(){
        assertTrue(
                new QuantityLength(
                        1,
                        LengthUnit.FEET
                ).equals(
                        new QuantityLength(
                                12,
                                LengthUnit.INCHES
                        ))
        );
    }

    @Test
    void conversionStillWorks(){

        var q=
                new QuantityLength(
                        1,
                        LengthUnit.FEET
                ).convertTo(
                        LengthUnit.INCHES
                );

        assertEquals(
                12,
                q.getValue(),
                EPS
        );
    }

    @Test
    void addStillWorks(){

        var result=
                new QuantityLength(
                        1,
                        LengthUnit.FEET
                ).add(
                        new QuantityLength(
                                12,
                                LengthUnit.INCHES
                        ),
                        LengthUnit.FEET
                );

        assertEquals(
                2,
                result.getValue(),
                EPS
        );
    }
}
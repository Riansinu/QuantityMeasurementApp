import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class QuantityWeightTest {

    double EPS=.001;

    @Test
    void kgEqualsGram(){

        assertTrue(
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).equals(
                        new QuantityWeight(
                                1000,
                                WeightUnit.GRAM
                        ))
        );
    }

    @Test
    void kgEqualsPound(){

        assertTrue(
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).equals(
                        new QuantityWeight(
                                2.20462,
                                WeightUnit.POUND
                        ))
        );
    }

    @Test
    void convertKgToGram(){

        assertEquals(
                1000,
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).convertTo(
                        WeightUnit.GRAM
                ).getValue(),
                EPS
        );
    }

    @Test
    void convertPoundToKg(){

        assertEquals(
                1,
                new QuantityWeight(
                        2.20462,
                        WeightUnit.POUND
                ).convertTo(
                        WeightUnit.KILOGRAM
                ).getValue(),
                0.01
        );
    }

    @Test
    void addKgAndGram(){

        assertEquals(
                2,
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).add(
                        new QuantityWeight(
                                1000,
                                WeightUnit.GRAM
                        )
                ).getValue(),
                EPS
        );
    }

    @Test
    void addExplicitTargetGram(){

        assertEquals(
                2000,
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).add(
                        new QuantityWeight(
                                1000,
                                WeightUnit.GRAM
                        ),
                        WeightUnit.GRAM
                ).getValue(),
                EPS
        );
    }

    @Test
    void nullThrows(){
        assertThrows(
                IllegalArgumentException.class,
                ()->new QuantityWeight(
                        1,
                        null
                )
        );
    }
}
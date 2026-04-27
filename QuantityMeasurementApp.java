package com.qm;

public class QuantityMeasurementApp {

    static class Feet {
        private final double value;

        public Feet(double value){
            this.value = value;
        }

        @Override
        public boolean equals(Object obj){
            if(this == obj)
                return true;

            if(obj == null || getClass() != obj.getClass())
                return false;

            Feet other = (Feet) obj;

            return Double.compare(this.value, other.value) == 0;
        }

        @Override
        public int hashCode(){
            return Double.hashCode(value);
        }
    }

    static class Inches {
        private final double value;

        public Inches(double value){
            this.value = value;
        }

        @Override
        public boolean equals(Object obj){
            if(this == obj)
                return true;

            if(obj == null || getClass() != obj.getClass())
                return false;

            Inches other = (Inches) obj;

            return Double.compare(this.value, other.value) == 0;
        }

        @Override
        public int hashCode(){
            return Double.hashCode(value);
        }
    }

    // Separate methods (per UC2 requirement)
    public static boolean compareFeet(double a, double b){
        return new Feet(a).equals(new Feet(b));
    }

    public static boolean compareInches(double a, double b){
        return new Inches(a).equals(new Inches(b));
    }
package com.qm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class QuantityMeasurementAppTest {

        // FEET TESTS
        @Test
        void testFeetEquality_SameValue(){
            assertTrue(
                    new QuantityMeasurementApp.Feet(1.0)
                            .equals(new QuantityMeasurementApp.Feet(1.0))
            );
        }

        @Test
        void testFeetEquality_DifferentValue(){
            assertFalse(
                    new QuantityMeasurementApp.Feet(1.0)
                            .equals(new QuantityMeasurementApp.Feet(2.0))
            );
        }

        @Test
        void testFeet_NullComparison(){
            assertFalse(
                    new QuantityMeasurementApp.Feet(1.0)
                            .equals(null)
            );
        }


        // INCH TESTS
        @Test
        void testInchesEquality_SameValue(){
            assertTrue(
                    new QuantityMeasurementApp.Inches(1.0)
                            .equals(new QuantityMeasurementApp.Inches(1.0))
            );
        }

        @Test
        void testInchesEquality_DifferentValue(){
            assertFalse(
                    new QuantityMeasurementApp.Inches(1.0)
                            .equals(new QuantityMeasurementApp.Inches(2.0))
            );
        }

        @Test
        void testInches_NullComparison(){
            assertFalse(
                    new QuantityMeasurementApp.Inches(1.0)
                            .equals(null)
            );
        }
    }
                "Inches Equal: " +
                        compareInches(1.0,1.0)
        );
    }
}
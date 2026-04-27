package com.qm;

public class QuantityMeasurementApp {

    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0); // base unit = feet

        private final double conversionFactor;

        LengthUnit(double conversionFactor){
            this.conversionFactor = conversionFactor;
        }

        public double toBaseUnit(double value){
            return value * conversionFactor;
        }
    }

    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit){
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj){

            if(this == obj)
                return true;

            if(obj == null || getClass()!=obj.getClass())
                return false;

            QuantityLength other = (QuantityLength) obj;

            double thisValue =
                    unit.toBaseUnit(value);

            double otherValue =
                    other.unit.toBaseUnit(other.value);

            return Double.compare(
                    thisValue,
                    otherValue
            ) == 0;
        }

        @Override
        public int hashCode(){
            return Double.hashCode(
                    unit.toBaseUnit(value)
            );
        }
    }

    public static void main(String[] args){

        QuantityLength q1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.FEET
                );

        QuantityLength q2 =
                new QuantityLength(
                        12.0,
                        LengthUnit.INCH
                );

        System.out.println(
                "1 foot == 12 inches ? "
                        + q1.equals(q2)
        );
    }
}
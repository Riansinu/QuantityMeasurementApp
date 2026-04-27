package com.qm;

public class QuantityMeasurementApp {

    enum LengthUnit {

        INCH(1.0),
        FEET(12.0),          // 1 ft = 12 in
        YARD(36.0),          // 1 yd = 36 in
        CENTIMETER(0.393701);// 1 cm = 0.393701 in

        private final double factor;

        LengthUnit(double factor){
            this.factor = factor;
        }

        public double toBase(double value){
            return value * factor;
        }
    }

    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value,
                              LengthUnit unit){
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj){

            if(this == obj)
                return true;

            if(obj == null ||
                    getClass()!=obj.getClass())
                return false;

            QuantityLength other =
                    (QuantityLength) obj;

            return Double.compare(
                    unit.toBase(value),
                    other.unit.toBase(other.value)
            ) == 0;
        }

        @Override
        public int hashCode(){
            return Double.hashCode(
                    unit.toBase(value)
            );
        }
    }

    public static void main(String[] args){

        System.out.println(
                new QuantityLength(1,YARD)
                        .equals(
                                new QuantityLength(3,FEET))
        );

        System.out.println(
                new QuantityLength(1,YARD)
                        .equals(
                                new QuantityLength(36,INCH))
        );

        System.out.println(
                new QuantityLength(1,CENTIMETER)
                        .equals(
                                new QuantityLength(
                                        0.393701, INCH))
        );
    }
}
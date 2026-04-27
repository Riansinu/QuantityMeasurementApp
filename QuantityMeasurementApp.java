package com.qm;

public class QuantityMeasurementApp {

    enum LengthUnit {

        INCH(1.0),
        FEET(12.0),
        YARD(36.0),
        CENTIMETER(0.393701);

        private final double factor;

        LengthUnit(double factor){
            this.factor = factor;
        }

        public double toBase(double value){
            return value * factor;
        }

        public double getFactor(){
            return factor;
        }
    }

    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(
                double value,
                LengthUnit unit){

            if(!Double.isFinite(value))
                throw new IllegalArgumentException(
                        "Invalid value"
                );

            if(unit == null)
                throw new IllegalArgumentException(
                        "Unit cannot be null"
                );

            this.value=value;
            this.unit=unit;
        }

        // instance conversion
        public QuantityLength convertTo(
                LengthUnit targetUnit){

            double converted =
                    convert(
                            value,
                            unit,
                            targetUnit
                    );

            return new QuantityLength(
                    converted,
                    targetUnit
            );
        }

        // static conversion API
        public static double convert(
                double value,
                LengthUnit source,
                LengthUnit target){

            if(!Double.isFinite(value))
                throw new IllegalArgumentException();

            if(source==null || target==null)
                throw new IllegalArgumentException();

            return value *
                    source.getFactor()
                    / target.getFactor();
        }

        @Override
        public boolean equals(Object obj){

            if(this==obj) return true;

            if(obj==null ||
                    getClass()!=obj.getClass())
                return false;

            QuantityLength other =
                    (QuantityLength)obj;

            return Double.compare(
                    unit.toBase(value),
                    other.unit.toBase(
                            other.value)
            ) == 0;
        }

        @Override
        public String toString(){
            return value + " " + unit;
        }
    }

    // overloaded demo methods

    public static void demonstrateLengthConversion(
            double value,
            LengthUnit from,
            LengthUnit to){

        System.out.println(
                QuantityLength.convert(
                        value,from,to
                )
        );
    }

    public static void demonstrateLengthConversion(
            QuantityLength q,
            LengthUnit to){

        System.out.println(
                q.convertTo(to)
        );
    }


    public static void main(String[] args){

        demonstrateLengthConversion(
                1,
                LengthUnit.FEET,
                LengthUnit.INCH
        ); //12

        demonstrateLengthConversion(
                3,
                LengthUnit.YARD,
                LengthUnit.FEET
        ); //9

        demonstrateLengthConversion(
                36,
                LengthUnit.INCH,
                LengthUnit.YARD
        ); //1
    }
}
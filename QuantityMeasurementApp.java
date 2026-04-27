package com.qm;

public class QuantityMeasurementApp {

    enum LengthUnit{
        INCH(1.0),
        FEET(12.0),
        YARD(36.0),
        CENTIMETER(0.393701);

        private final double factor;

        LengthUnit(double factor){
            this.factor=factor;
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

            if(unit==null ||
                    !Double.isFinite(value))
                throw new IllegalArgumentException();

            this.value=value;
            this.unit=unit;
        }

        // conversion
        public static double convert(
                double value,
                LengthUnit from,
                LengthUnit to){

            return value*
                    from.getFactor()/
                    to.getFactor();
        }

        // UC6 Addition
        public QuantityLength add(
                QuantityLength other){

            if(other==null)
                throw new IllegalArgumentException();

            // result in first operand unit
            double otherConverted =
                    convert(
                            other.value,
                            other.unit,
                            this.unit
                    );

            return new QuantityLength(
                    this.value +
                            otherConverted,
                    this.unit
            );
        }

        public double getValue(){
            return value;
        }

        public LengthUnit getUnit(){
            return unit;
        }

        @Override
        public boolean equals(Object obj){

            if(this==obj)
                return true;

            if(obj==null ||
                    getClass()!=obj.getClass())
                return false;

            QuantityLength other=
                    (QuantityLength)obj;

            return Double.compare(
                    value*unit.getFactor(),
                    other.value*
                            other.unit.getFactor()
            )==0;
        }

        @Override
        public String toString(){
            return value+" "+unit;
        }
    }

    public static void main(String[] args){

        QuantityLength a=
                new QuantityLength(
                        1,LengthUnit.FEET);

        QuantityLength b=
                new QuantityLength(
                        12,LengthUnit.INCH);

        System.out.println(
                a.add(b)
        ); //2 FEET

        System.out.println(
                b.add(a)
        ); //24 INCH
    }
}
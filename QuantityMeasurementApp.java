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

    static class QuantityLength{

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

        public double getValue(){
            return value;
        }

        public LengthUnit getUnit(){
            return unit;
        }

        public static double convert(
                double value,
                LengthUnit from,
                LengthUnit to){

            return value*
                    from.getFactor()
                    /to.getFactor();
        }

        // UC6 old add()
        public QuantityLength add(
                QuantityLength other){

            return add(other,this.unit);
        }

        // UC7 explicit target unit add()
        public QuantityLength add(
                QuantityLength other,
                LengthUnit targetUnit){

            if(other==null ||
                    targetUnit==null)
                throw new IllegalArgumentException();

            double baseSum=
                    this.value*this.unit.getFactor()
                            +
                            other.value*other.unit.getFactor();

            double result=
                    baseSum/
                            targetUnit.getFactor();

            return new QuantityLength(
                    result,
                    targetUnit
            );
        }

        @Override
        public boolean equals(Object obj){

            if(this==obj) return true;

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
                a.add(b,LengthUnit.FEET)
        );

        System.out.println(
                a.add(b,LengthUnit.INCH)
        );

        System.out.println(
                a.add(b,LengthUnit.YARD)
        );
    }
}
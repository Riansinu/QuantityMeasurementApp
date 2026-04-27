package com.qm;

public class QuantityWeight {

    private final double value;
    private final WeightUnit unit;

    public QuantityWeight(
            double value,
            WeightUnit unit){

        if(unit==null ||
                !Double.isFinite(value))
            throw new IllegalArgumentException();

        this.value=value;
        this.unit=unit;
    }

    public double getValue(){
        return value;
    }

    public WeightUnit getUnit(){
        return unit;
    }

    // conversion
    public QuantityWeight convertTo(
            WeightUnit target){

        double kg=
                unit.convertToBaseUnit(value);

        double result=
                target.convertFromBaseUnit(kg);

        return new QuantityWeight(
                result,
                target
        );
    }

    // add default first unit
    public QuantityWeight add(
            QuantityWeight other){

        return add(other,this.unit);
    }

    // add explicit target
    public QuantityWeight add(
            QuantityWeight other,
            WeightUnit target){

        if(other==null ||
                target==null)
            throw new IllegalArgumentException();

        double totalKg=
                unit.convertToBaseUnit(value)
                        +
                        other.unit.convertToBaseUnit(
                                other.value
                        );

        return new QuantityWeight(
                target.convertFromBaseUnit(
                        totalKg
                ),
                target
        );
    }

    @Override
    public boolean equals(Object obj){

        if(this==obj)
            return true;

        if(obj==null ||
                getClass()!=obj.getClass())
            return false;

        QuantityWeight other=
                (QuantityWeight)obj;

        return Math.abs(
                unit.convertToBaseUnit(value)
                        -
                        other.unit.convertToBaseUnit(
                                other.value
                        )
        ) < 0.0001;
    }

    @Override
    public int hashCode(){
        return Double.hashCode(
                unit.convertToBaseUnit(value)
        );
    }

    @Override
    public String toString(){
        return value+" "+unit;
    }
}
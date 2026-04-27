package com.qm;

public class QuantityLength {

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

    // UC5 conversion
    public QuantityLength convertTo(
            LengthUnit target){

        double base=
                unit.convertToBaseUnit(value);

        double converted=
                target.convertFromBaseUnit(
                        base
                );

        return new QuantityLength(
                converted,
                target
        );
    }

    // UC6 add
    public QuantityLength add(
            QuantityLength other){

        return add(other,this.unit);
    }

    // UC7 add with target unit
    public QuantityLength add(
            QuantityLength other,
            LengthUnit target){

        if(other==null || target==null)
            throw new IllegalArgumentException();

        double sumInFeet=
                this.unit.convertToBaseUnit(
                        this.value
                )
                        +
                        other.unit.convertToBaseUnit(
                                other.value
                        );

        double result=
                target.convertFromBaseUnit(
                        sumInFeet
                );

        return new QuantityLength(
                result,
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

        QuantityLength other=
                (QuantityLength)obj;

        return Double.compare(
                unit.convertToBaseUnit(value),
                other.unit.convertToBaseUnit(
                        other.value
                )
        )==0;
    }

    @Override
    public String toString(){
        return value+" "+unit;
    }
}
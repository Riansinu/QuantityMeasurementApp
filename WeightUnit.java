package com.qm;

public enum WeightUnit {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double factorToKg;

    WeightUnit(double factor){
        this.factorToKg=factor;
    }

    public double convertToBaseUnit(
            double value){

        return value*factorToKg;
    }

    public double convertFromBaseUnit(
            double kg){

        return kg/factorToKg;
    }
}
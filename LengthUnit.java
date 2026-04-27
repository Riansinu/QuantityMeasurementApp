package com.qm;

public enum LengthUnit {

    FEET(1.0),               // base unit
    INCHES(1.0/12.0),
    YARDS(3.0),
    CENTIMETERS(1.0/30.48);

    private final double factorToFeet;

    LengthUnit(double factor){
        this.factorToFeet=factor;
    }

    public double getFactor(){
        return factorToFeet;
    }

    // convert this unit -> feet
    public double convertToBaseUnit(
            double value){

        return value*factorToFeet;
    }

    // feet -> this unit
    public double convertFromBaseUnit(
            double feetValue){

        return feetValue/factorToFeet;
    }
}
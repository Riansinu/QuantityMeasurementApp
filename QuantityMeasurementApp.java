package com.qm;

public class QuantityMeasurementApp {

    public static void main(String[] args){

        // Equality
        System.out.println(
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).equals(
                        new QuantityWeight(
                                1000,
                                WeightUnit.GRAM
                        ))
        );

        // Conversion
        System.out.println(
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).convertTo(
                        WeightUnit.POUND
                )
        );

        // Addition
        System.out.println(
                new QuantityWeight(
                        1,
                        WeightUnit.KILOGRAM
                ).add(
                        new QuantityWeight(
                                1000,
                                WeightUnit.GRAM
                        )
                )
        );
    }
}
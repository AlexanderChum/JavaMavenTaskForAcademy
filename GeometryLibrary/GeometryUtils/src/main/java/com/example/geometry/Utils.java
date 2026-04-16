package com.example.geometry;

public class Utils {
    public static double centimetersToDecimeters(double centi) {
        return centi / 10;
    }

    public static double centimeterToMeters(double centi) {
        return centi / 100;
    }

    public static double MetersToCentimeters(double meters) {
        return meters * 100;
    }

    public static double DecimetersToCentimeters(double decimeters) {
        return decimeters * 10;
    }

    public static void whoHasBiggerArea(Figure figure1, Figure figure2) {
        if (figure1.getArea() > figure2.getArea()) {
            System.out.println(figure1.getClass().getSimpleName() + " is bigger than "
                    + figure2.getClass().getSimpleName());
        }
        if (figure1.getArea() < figure2.getArea()) {
            System.out.println(figure2.getClass().getSimpleName() + " is bigger than "
                    + figure1.getClass().getSimpleName());
        }
        if (figure1.getArea() == figure2.getArea()) {
            System.out.println(figure1.getClass().getSimpleName() + " and " + figure2.getClass().getSimpleName()
                    + " both equal");
        }
    }
}

package com.example.geometry;

public class Triangle extends Figure{

    public Triangle(double side1, double side2, double side3) {
        this.perimeter = calculatePerimeter(side1, side2, side3);
        this.area = calculateArea(side1, side2, side3);
    }

    private double calculatePerimeter(double side1, double side2, double side3) {
        return side1 + side2 + side3;
    }

    private double calculateArea(double side1, double side2, double side3) {
        double semiP = calculatePerimeter(side1, side2, side3) / 2;
        return Math.sqrt(semiP * (semiP - side1) * (semiP - side2) * (semiP - side3));
    }
}

package com.example.geometry;

public class Rectangle extends Figure{

    public Rectangle(double side1, double side2) {
        this.perimeter = calculatePerimeter(side1, side2);
        this.area = calculateArea(side1, side2);
    }

    private double calculatePerimeter(double side1, double side2) {
        return 2 * (side1 + side2);
    }

    private double calculateArea(double side1, double side2) {
        return side1 * side2;
    }
}

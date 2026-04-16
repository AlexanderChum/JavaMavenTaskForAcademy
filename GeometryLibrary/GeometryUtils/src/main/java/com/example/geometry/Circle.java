package com.example.geometry;

public class Circle extends Figure {

    public Circle(double radius) {
        this.perimeter = calculatePerimeter(radius);
        this.area = calculateArea(radius);
    }

    private double calculatePerimeter(double radius) {
        return 2 * Math.PI * radius;
    }

    protected double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
}

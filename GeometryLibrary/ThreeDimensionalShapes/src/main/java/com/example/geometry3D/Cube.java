package com.example.geometry3D;

public class Cube {
    private double volume;
    private double surface;

    public Cube(double side) {
        this.volume = volume(side);
        this.surface = surfaceArea(side);
    }

    public double volume(double side) {
        return Math.pow(side, 3);
    }

    public double surfaceArea(double side) {
        return 6 * side * side;
    }

    public double getVolume() {
        return volume;
    }

    public double getSurface() {
        return surface;
    }
}

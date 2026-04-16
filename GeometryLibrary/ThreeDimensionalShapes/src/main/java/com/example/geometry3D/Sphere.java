package com.example.geometry3D;

public class Sphere {
    private double volume;
    private double surface;

    public Sphere(double radius) {
        this.volume = volume(radius);
        this.surface = surfaceArea(radius);
    }

    public double volume(double radius) {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    public double surfaceArea(double radius) {
        return 4 * Math.PI * radius * radius;
    }

    public double getVolume() {
        return volume;
    }

    public double getSurface() {
        return surface;
    }
}

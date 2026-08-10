package com.example.geometry.library;

public class Circle implements Shape2D {
    private final double radius;

    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0, but was: " + radius);
        }
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {  // было gerPerimeter() — исправляем опечатку
        return 2 * Math.PI * radius;
    }

    public double getRadius() {
        return radius;
    }
}
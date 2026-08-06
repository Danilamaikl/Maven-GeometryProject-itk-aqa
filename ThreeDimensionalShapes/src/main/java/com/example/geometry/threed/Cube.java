package com.example.geometry.threed;

public class Cube {
    private final double side;

    public Cube(double side) {
        if (side <= 0) throw new IllegalArgumentException("side > 0");
        this.side = side;
    }

    public double getVolume() {
        return side * side * side;
    }

    public double getSurfaceArea() {
        return 6 * side * side;
    }

    // Новый метод: геттер для стороны
    public double getSide() {
        return side;
    }
}
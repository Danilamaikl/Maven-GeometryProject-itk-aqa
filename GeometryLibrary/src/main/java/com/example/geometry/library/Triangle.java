package com.example.geometry.library;

public class Triangle implements Shape2D {

    private final double a;
    private final double b;
    private final double c;

    public Triangle (double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) throw new IllegalArgumentException("All sides must be positive. Got: a = " + a + ", b = " + b + ", c = " + c);
        if (!isValidTriangle(a, b, c)) throw new IllegalArgumentException("Invalid triangle: sides do not satisfy triangle inequality. Got: a = " + a + ", b = " + b + ", c = " + c);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    private static boolean isValidTriangle(double a, double b, double c) {
        return a + b > c && a + c > b && b + c > a;
    }

    @Override
    public double getArea() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }
}

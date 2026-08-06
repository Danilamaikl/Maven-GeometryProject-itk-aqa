package com.example.geometry.library;

public class Rectangle implements Shape2D {
    private final double width;
    private final double height;

    public Rectangle (double width, double height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException(
                "Width and height must be positive. Got: width = " + width + ", height = " + height
        );
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
}

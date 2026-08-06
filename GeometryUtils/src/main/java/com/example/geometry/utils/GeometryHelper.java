package com.example.geometry.utils;

public class GeometryHelper {
    // конвертация см² -> м²
    public static double cm2ToM2(double cm2) {
        return cm2 / 10000.0;
    }

    // сравнение площадей двух фигур
    public static boolean isFirstLarger(double area1, double area2) {
        return area1 > area2;
    }

    /**
     * Переводит площадь из квадратных метров в квадратные сантиметры.
     * 1 м² = 10 000 см²
     */
    public static double m2ToCm2(double squareMeters) {
        if (squareMeters < 0) {
            throw new IllegalArgumentException("Площадь не может быть отрицательной: " + squareMeters);
        }
        return squareMeters * 10_000.0;
    }
}

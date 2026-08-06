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
}

import com.example.geometry.library.Circle;
import com.example.geometry.library.Rectangle;
import com.example.geometry.library.Triangle;

import com.example.geometry.utils.GeometryHelper;

import com.example.geometry.threed.Sphere;
import com.example.geometry.threed.Cube;



public class Main {
    public static void main(String[] args) {
        var circle = new Circle(5.0);
        var rectangle = new Rectangle(4.0, 6.0);
        var triangle = new Triangle(3.0, 4.0, 5.0);

        printShape("Circle", circle);
        printShape("Rectangle", rectangle);
        printShape("Triangle", triangle);

        double areaM2 = GeometryHelper.cm2ToM2(circle.getArea() * 10000);

        var sphere = new Sphere(3.0);
        var cube = new Cube(2.0);
        System.out.printf("Sphere: volume=%.2f, surface=%.2f%n", sphere.getVolume(), sphere.getSurfaceArea());
        System.out.printf("Cube: volume=%.2f, surface=%.2f%n", cube.getVolume(), cube.getSurfaceArea());
    }

    private static void printShape(String name, com.example.geometry.library.Shape2D shape) {
        System.out.printf("%s: area=%.2f, perimeter=%.2f%n",
                name, shape.getArea(), shape.getPerimeter());
    }
}

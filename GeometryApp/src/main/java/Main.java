import com.example.geometry.Circle;
import com.example.geometry.Rectangle;
import com.example.geometry.Triangle;
import com.example.geometry.Utils;
import com.example.geometry3D.Sphere;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        Triangle triangle = new Triangle(3, 4, 5);

        System.out.printf("Circle: perimeter=%.2f, area=%.2f%n", circle.getPerimeter(), circle.getArea());
        System.out.printf("Rectangle: perimeter=%.2f, area=%.2f%n", rectangle.getPerimeter(), rectangle.getArea());
        System.out.printf("Triangle: perimeter=%.2f, area=%.2f%n", triangle.getPerimeter(), triangle.getArea());

        Utils.whoHasBiggerArea(circle, rectangle);

        Sphere sphere = new Sphere(3);
        System.out.printf("Sphere: volume=%.2f, surface area=%.2f%n", sphere.getVolume(), sphere.getSurface());
    }
}

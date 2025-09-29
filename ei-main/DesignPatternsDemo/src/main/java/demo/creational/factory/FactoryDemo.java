package demo.creational.factory;

import java.util.Scanner;

public class FactoryDemo {
    public static void run(Scanner sc) {
        System.out.print("Enter shape (circle/rectangle/square): ");
        String type = sc.nextLine().toLowerCase();
        Shape shape = ShapeFactory.createShape(type);
        shape.draw();
    }
}

interface Shape { void draw(); }

class Circle implements Shape { public void draw() { System.out.println("Drawing Circle"); } }
class Rectangle implements Shape { public void draw() { System.out.println("Drawing Rectangle"); } }
class Square implements Shape { public void draw() { System.out.println("Drawing Square"); } }

class ShapeFactory {
    static Shape createShape(String type) {
    switch (type) {
        case "circle":    return new Circle();
        case "rectangle": return new Rectangle();
        case "square":    return new Square();
        default: throw new IllegalArgumentException("Unknown shape");
    }
}

}

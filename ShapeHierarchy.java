/* Create an abstract class Shape with methods getArea() and getPerimeter().
Implement concrete classes Circle, Rectangle, and Triangle*/

package LabPractice;

abstract class Shape {
    abstract double getArea();

    abstract double getPerimeter();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {
    double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double getPerimeter() {
        return a + b + c;
    }
}

public class ShapeHierarchy {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);
        Triangle t = new Triangle(3, 4, 5);

        System.out.printf("Circle Area: %.2f\nCircle Perimeter: %.2f\n\n", c.getArea(), c.getPerimeter());
        System.out.printf("Rectangle Area: %.2f\nRectangle Perimeter: %.2f\n\n", r.getArea(), r.getPerimeter());
        System.out.printf("Triangle Area: %.2f\nTriangle Perimeter: %.2f\n\n", t.getArea(), t.getPerimeter());
    }
}

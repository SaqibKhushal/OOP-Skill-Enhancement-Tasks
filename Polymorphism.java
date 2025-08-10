// Parent class
class Shape {
    public double getArea() {
        return 0;
    }
}

// Child class 1
class Circle extends Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

// Child class 2
class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l;
        width = w;
    }
    public double getArea() {
        return length * width;
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4, 6);

        System.out.println("Circle Area: " + s1.getArea());
        System.out.println("Rectangle Area: " + s2.getArea());
    }
}
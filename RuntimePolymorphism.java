// Demonstrating Virtual Functions in Java (Runtime Polymorphism)

// Base class
class Shape {
    // Virtual function (all non-static methods in Java are virtual by default)
    public void draw() {
        System.out.println("Drawing a generic shape.");
    }
}

// Derived class Circle
class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle.");
    }
}

// Derived class Rectangle
class Rectangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle.");
    }
}

// Derived class Triangle
class Triangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Triangle.");
    }
}

// Main class
public class VirtualFunctionExample {
    public static void main(String[] args) {
        // Base class reference pointing to different objects
        Shape s1 = new Shape();
        Shape s2 = new Circle();
        Shape s3 = new Rectangle();
        Shape s4 = new Triangle();

        // Runtime polymorphism: actual method depends on object type
        s1.draw();  // Base class method
        s2.draw();  // Circle's overridden method
        s3.draw();  // Rectangle's overridden method
        s4.draw();  // Triangle's overridden method
    }
}
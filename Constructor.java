// Demonstration of Constructors in Java

class Student {
    private String name;
    private int age;

    // Default constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        System.out.println("Default constructor called.");
    }

    // Parameterized constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Parameterized constructor called.");
    }

    // Constructor overloading (only name provided)
    public Student(String name) {
        this.name = name;
        this.age = 18; // default age
        System.out.println("Overloaded constructor called (name only).");
    }

    // Display method
    public void displayInfo() {
        System.out.println("Student Name: " + name + ", Age: " + age);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        // Using default constructor
        Student s1 = new Student();
        s1.displayInfo();

        // Using parameterized constructor
        Student s2 = new Student("Alice", 21);
        s2.displayInfo();

        // Using overloaded constructor
        Student s3 = new Student("Bob");
        s3.displayInfo();
    }
}
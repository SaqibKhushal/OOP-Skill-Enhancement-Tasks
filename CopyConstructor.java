// Demonstration of Copy Constructor in Java

class Student {
    private String name;
    private int age;

    // Default Constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized Constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy Constructor
    public Student(Student other) {
        this.name = other.name;
        this.age = other.age;
    }

    // Display method
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class CopyConstructorExample {
    public static void main(String[] args) {
        // Creating object with parameterized constructor
        Student s1 = new Student("Ali", 21);
        System.out.println("Original Object:");
        s1.display();

        // Creating copy using Copy Constructor
        Student s2 = new Student(s1);
        System.out.println("Copied Object:");
        s2.display();
    }
}
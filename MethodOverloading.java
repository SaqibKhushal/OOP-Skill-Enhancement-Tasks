// File: MethodOverloadingExample.java

public class MethodOverloadingExample {

    // Method 1: Add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method 2: Add three integers (overloaded with different number of parameters)
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: Add two double values (overloaded with different parameter types)
    public double add(double a, double b) {
        return a + b;
    }

    // Method 4: Concatenate two strings (overloaded with different parameter type)
    public String add(String a, String b) {
        return a + b;
    }

    // Main method to test method overloading
    public static void main(String[] args) {
        MethodOverloadingExample obj = new MethodOverloadingExample();

        System.out.println("Add two integers: " + obj.add(10, 20));
        System.out.println("Add three integers: " + obj.add(10, 20, 30));
        System.out.println("Add two doubles: " + obj.add(5.5, 6.7));
        System.out.println("Concatenate two strings: " + obj.add("Hello, ", "World!"));
    }
}
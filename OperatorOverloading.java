// File: OperatorOverloadingExample.java

class Complex {
    double real, imag;

    // Constructor
    Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    // Method to "simulate" operator overloading for addition
    public Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imag + other.imag);
    }

    // Method to "simulate" operator overloading for subtraction
    public Complex subtract(Complex other) {
        return new Complex(this.real - other.real, this.imag - other.imag);
    }

    // Method to "simulate" operator overloading for multiplication
    public Complex multiply(Complex other) {
        double realPart = (this.real * other.real) - (this.imag * other.imag);
        double imagPart = (this.real * other.imag) + (this.imag * other.real);
        return new Complex(realPart, imagPart);
    }

    // Overriding toString() for easy printing
    @Override
    public String toString() {
        return real + " + " + imag + "i";
    }
}

public class OperatorOverloadingExample {
    public static void main(String[] args) {
        Complex c1 = new Complex(2, 3);
        Complex c2 = new Complex(4, 5);

        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);
        Complex product = c1.multiply(c2);

        System.out.println("First Complex Number: " + c1);
        System.out.println("Second Complex Number: " + c2);
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + diff);
        System.out.println("Product: " + product);
    }
}
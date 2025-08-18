// Demonstrating Method Overriding in Java

// Parent class
class Animal {
    // Method to be overridden
    public void sound() {
        System.out.println("Animals make different sounds.");
    }

    // Method that is not overridden
    public void sleep() {
        System.out.println("Animal is sleeping...");
    }
}

// Child class Dog
class Dog extends Animal {
    // Overriding the sound() method
    @Override
    public void sound() {
        System.out.println("Dog barks: Woof Woof!");
    }
}

// Child class Cat
class Cat extends Animal {
    // Overriding the sound() method
    @Override
    public void sound() {
        System.out.println("Cat meows: Meow Meow!");
    }
}

// Main class
public class MethodOverridingExample {
    public static void main(String[] args) {
        Animal a1 = new Animal(); // Object of parent class
        Animal a2 = new Dog();    // Upcasting Dog to Animal
        Animal a3 = new Cat();    // Upcasting Cat to Animal

        // Calls based on actual object, not reference type
        a1.sound();  // Parent class method
        a2.sound();  // Overridden method in Dog
        a3.sound();  // Overridden method in Cat

        // sleep() method is not overridden, so parent method runs
        a2.sleep();
        a3.sleep();
    }
}
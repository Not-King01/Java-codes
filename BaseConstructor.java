// Base class
class Animal {
    // Constructor of the base class
    Animal(String name) {
        System.out.println("Animal constructor called. Name: " + name);
    }
}

// Derived class
class Dog extends Animal {
    // Constructor of the derived class
    Dog(String name) {
        // Calling the base class constructor using super
        super(name);
        System.out.println("Dog constructor called.");
    }
}

public class BaseConstructor {
    public static void main(String[] args) {
        // Creating an object of the derived class
        Dog myDog = new Dog("Buddy");
    }
}
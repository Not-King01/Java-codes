// Base class
class Animal {
    // Method in the base class
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class
class Dog extends Animal {
    // Overriding the method in the derived class
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    // Method in the derived class to call the base class method
    void makeSound() {
        // Call the base class method using super
        super.sound();
        
        // Call the overridden method in the derived class
        sound();
    }
}

public class BaseMethod {
    public static void main(String[] args) {
        // Creating an object of the derived class
        Dog myDog = new Dog();
        
        // Calling the method that demonstrates the use of super
        myDog.makeSound();
    }
}
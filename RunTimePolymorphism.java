// Base class
class Animal {
    // Method in the base class
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class 1
class Dog extends Animal {
    // Overriding the method in the derived class
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Derived class 2
class Cat extends Animal {
    // Overriding the method in the derived class
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class RunTimePolymorphism {
    public static void main(String[] args) {
        // Creating objects of base class reference type
        Animal myAnimal;
        
        // Assigning derived class object to base class reference
        myAnimal = new Dog();
        myAnimal.sound(); // Output: Dog barks
        
        // Assigning another derived class object to base class reference
        myAnimal = new Cat();
        myAnimal.sound(); // Output: Cat meows
    }
}
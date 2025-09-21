// Base class
class Animal {
    // Method in the superclass
    void sound() {
        System.out.println("The animal makes a sound");
    }
}

// Derived class
class Dog extends Animal {
    // Overriding the sound method
    @Override
    void sound() {
        System.out.println("The dog barks");
    }
}

class Cat extends Animal {
    // Overriding the sound method
    @Override
    void sound() {
        System.out.println("The cat meows");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        // Creating objects of subclasses
        Animal myDog = new Dog();
        Animal myCat = new Cat();

        // Calling the overridden method
        myDog.sound();  // Output: The dog barks
        myCat.sound();  // Output: The cat meows
    }
}
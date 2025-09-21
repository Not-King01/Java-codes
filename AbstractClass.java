// Abstract class
abstract class Shape {
    // Abstract method (no implementation)
    abstract void draw();

    // Concrete method
    void description() {
        System.out.println("This is a shape.");
    }
}

// Derived class 1
class Circle extends Shape {
    // Implementing the abstract method
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

// Derived class 2
class Rectangle extends Shape {
    // Implementing the abstract method
    @Override
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        // Creating objects of the derived classes
        Shape circle = new Circle();
        Shape rectangle = new Rectangle();

        // Calling the abstract method
        circle.draw();        // Output: Drawing a Circle
        rectangle.draw();     // Output: Drawing a Rectangle

        // Calling the concrete method from the abstract class
        circle.description(); // Output: This is a shape.
        rectangle.description(); // Output: This is a shape.
    }
}

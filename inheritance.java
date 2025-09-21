/**
 * This is the parent class.
 */
class Parent {
    void display() {
        System.out.println("This is the parent class");
    }
}

/**
 * This is the child class inheriting from Parent class.
 */
class inheritance extends Parent {
    void show() {
        System.out.println("This is the child class");
    }

    public static void main(String[] args) {
        inheritance obj = new inheritance();
        obj.display();
        obj.show();
    }
}

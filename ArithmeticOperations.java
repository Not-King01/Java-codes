class ArithmeticOperations {
    int a, b;

    ArithmeticOperations(int a, int b) {
        this.a = a;
        this.b = b;
    }

    int add() {
        return a + b;
    }

    int subtract() {
        return a - b;
    }

    int multiply() {
        return a * b;
    }

    int divide() {
        return a / b;
    }

    public static void main(String[] args) {
        ArithmeticOperations op = new ArithmeticOperations(10, 5);
        System.out.println("Addition: " + op.add());
        System.out.println("Subtraction: " + op.subtract());
        System.out.println("Multiplication: " + op.multiply());
        System.out.println("Division: " + op.divide());
    }
}

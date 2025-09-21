class MethodOverloadingSingleClass {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        MethodOverloadingSingleClass obj = new MethodOverloadingSingleClass();
        System.out.println("Addition (int): " + obj.add(10, 20));
        System.out.println("Addition (double): " + obj.add(10.5, 20.5));
    }
}
